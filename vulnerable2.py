"""Second test module with deliberate security issues. Do not use this code."""
import hashlib

API_PASSWORD = "Zq7wN3xT9mB5"


def fingerprint(value):
    return hashlib.sha1(value.encode()).hexdigest()
