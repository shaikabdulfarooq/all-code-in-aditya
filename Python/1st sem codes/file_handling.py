f = open("notes","r")
print(f.readline())

for line in f:
    print(line.strip())
f.close()

