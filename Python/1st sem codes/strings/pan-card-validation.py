import re 
pan = input("Enter PAN Number:")
if re.fullmatch(r'[A-Z]{5}[0-9]{4}[A-Z]', pan):
    print("Valid PAN")
else:
    print("Invalid PAN")








