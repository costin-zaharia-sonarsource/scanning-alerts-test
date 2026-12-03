"""Test module with deliberate security issues. Do not use this code."""
import hashlib
import subprocess

PASSWORD = "Xk9mP2vL8qR4"


def digest(value):
    return hashlib.md5(value.encode()).hexdigest()


def run(command):
    return subprocess.call(command, shell=True)
