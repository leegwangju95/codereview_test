import os

def run_command(user_input):
    # Security Risk: Command Injection
    os.system("echo " + user_input)

def calculate(a, b):
    # Potential Division by Zero
    return a / b

def unused_variable():
    x = 10
    y = 20
    # x and y are unused
    return "done"
