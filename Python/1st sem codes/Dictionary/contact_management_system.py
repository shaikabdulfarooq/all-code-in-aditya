student={}
while True:
    print("\nSTUDENT MANAGMENT")
    print("1.ADD CONTACT")
    print("2.SEARCH CONTACT")
    print("3.UPDATE CONTACT")
    print("4.DELETE CONTACT")
    print("5.DISPLAY CONTACT")
    print("6.EXIT")
    choice = int(input("Enter Choice:"))
    if choice==1:
        name=input("Enter Name: ")
        phone=input("ENter Phone:")
        student[name]=phone
        print("Contact Added Successfullly")
    elif choice==2:
        name=input("Enter name:")
        if name in student:
           print("Phone:",student[name])
        else:
          print("Contact Not Found")
    elif choice==3:
       name=input("Enter Name:")
       if name in student:
          phone=input("Enter New Phone:")
          student[name]=phone
          print("U[pdate Successfully")
       else:
          print("student Not Found")
    elif choice==4:
       name=input("Enter name")
       if name in student:
          del student[name]
          print("Deleted Successfully")
       else:
          print("Contact Not Found")
    elif choice==5:
       print("\n CONTACT LIST")
       for name,phone in student.items():
          print(name,"\t",phone)
    elif choice==6:
       print("thank you")
       break
    else:
       print("Invalid Choice")  
