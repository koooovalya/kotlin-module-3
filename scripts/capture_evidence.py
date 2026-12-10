"""Capture real Android screens and lifecycle logs after the UI test run."""
import re
import subprocess
import time
from pathlib import Path
from xml.etree import ElementTree as ET

OUT = Path("build/device-evidence")
OUT.mkdir(parents=True, exist_ok=True)
PACKAGE = "com.example.todolist"


def adb(*args, binary=False):
    result = subprocess.run(["adb", *args], check=True, capture_output=True, timeout=60)
    return result.stdout if binary else result.stdout.decode(errors="replace")


def tree():
    adb("shell", "uiautomator", "dump", "/sdcard/module3-evidence.xml")
    return ET.fromstring(adb("exec-out", "cat", "/sdcard/module3-evidence.xml"))


def wait_text(text):
    deadline = time.monotonic() + 40
    while time.monotonic() < deadline:
        root = tree()
        if any(n.get("text") == text for n in root.iter("node")):
            return root
        time.sleep(1)
    raise AssertionError("Expected text not visible: " + text)


def swipe(up=True):
    root_node = next(tree().iter("node"))
    x1, y1, w, h = map(int, re.findall(r"\d+", root_node.get("bounds", "")))
    y1, y2 = (int(h * .8), int(h * .3)) if up else (int(h * .3), int(h * .8))
    adb("shell", "input", "swipe", str(w // 2), str(y1), str(w // 2), str(y2), "400")


def tap(text):
    for _ in range(5):
        for node in tree().iter("node"):
            if node.get("text") == text:
                x1, y1, x2, y2 = map(int, re.findall(r"\d+", node.get("bounds", "")))
                if x2 > x1 and y2 > y1:
                    adb("shell", "input", "tap", str((x1+x2)//2), str((y1+y2)//2))
                    time.sleep(.8)
                    return
        swipe()
    raise AssertionError("Cannot tap: " + text)


def shot(name, expected):
    root = wait_text(expected)
    assert any(n.get("package") == PACKAGE for n in root.iter("node"))
    (OUT / (name + ".xml")).write_text(ET.tostring(root, encoding="unicode"))
    data = adb("exec-out", "screencap", "-p", binary=True)
    assert data.startswith(b"\x89PNG")
    (OUT / (name + ".png")).write_bytes(data)
    print("Captured", name, flush=True)


# Connected Android tests uninstall the APK when they finish.
adb("install", "-r", "app/build/outputs/apk/debug/app-debug.apk")
adb("logcat", "-c")
adb("shell", "am", "force-stop", PACKAGE)
adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
try:
    shot("01-home", "Мои задачи")
    for _ in range(5):
        tap("Ещё шаг +1")
    shot("02-counter-portrait", "5")
    adb("shell", "settings", "put", "system", "accelerometer_rotation", "0")
    adb("shell", "settings", "put", "system", "user_rotation", "1")
    time.sleep(2)
    swipe()
    shot("03-counter-landscape", "5")
    adb("shell", "settings", "put", "system", "user_rotation", "0")
    time.sleep(2)
    tap("Небольшие привычки")
    shot("04-gallery", "Небольшие привычки")
    swipe()
    shot("05-gallery-scrolled", "Небольшие привычки")
    tap("Назад")
    swipe(up=False)
    tap("Подробнее о приложении")
    shot("10-about", "Каждому делу — своё время")
    tap("Назад")
    swipe(up=False)
    tap("Мои задачи")
    shot("06-todo-list", "Купить молоко")
    tap("Купить молоко")
    shot("07-todo-detail", "Отметить выполненной")
    tap("Отметить выполненной")
    shot("11-todo-completed", "Вернуть в работу")
    tap("Назад")
    tap("Тема")
    shot("08-dark-theme", "Купить молоко")
    tap("Тема")
    adb("shell", "wm", "density", "320")
    adb("shell", "wm", "size", "1800x1280")
    time.sleep(2)
    shot("09-expanded-layout", "ЗАДАЧА 01")
    adb("shell", "am", "start", "-W", "-a", "android.settings.SETTINGS")
    adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
    wait_text("Купить молоко")
    (OUT / "checks.txt").write_text("Counter remained 5 after rotation. Gallery scrolled. Home/Details and Todo navigation checked. Task status toggled. Compact and expanded screenshots captured. Activity background/resume exercised.\n")
finally:
    (OUT / "lifecycle.txt").write_text(adb("logcat", "-d", "-s", "Module3Lifecycle:D", "*:S"))
    adb("shell", "wm", "size", "reset")
    adb("shell", "wm", "density", "reset")
