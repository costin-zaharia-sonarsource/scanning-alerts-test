// Test file with deliberate security issues. Do not use this code.
const crypto = require("crypto");
const password = "Xk9mP2vL8qR4";

function digest(value) {
  return crypto.createHash("md5").update(value).digest("hex");
}

function evaluate(input) {
  return eval(input);
}

module.exports = { digest, evaluate, password };
