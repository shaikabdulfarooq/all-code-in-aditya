import re
password = input("Enter Passwrod:")
pattern = r'^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=!]).{8,}$'

if re.fullmatch(pattern, password):
 print("Strong Password")
else:
 print("Weak Password")