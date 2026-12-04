def calculate_net_salary():

  sno = int(input("Enter Employee S.No: "))
  basic = float(input("Enter Basic Salary: "))
  loan = float(input("Enter Loan Deduction amount (0 if none): "))


  hra = 0.20 * basic  
  ta = 0.10 * basic 
  da = 0.15 * basic 
  pt = 200.0  


  gross_salary = basic + hra + ta + da
  total_deductions = pt + loan
  net_salary = gross_salary - total_deductions

  print("\n" + "=" * 45)
  print(f"{'EMPLOYEE SALARY SLIP':^45}")
  print("=" * 45)
  print(f"S.No           : {sno}")
  print(f"Basic Salary   : {basic:,.2f}")
  print("-" * 45)
  print("ALLOWANCES (+)")
  print(f"HRA (20%)      : {hra:,.2f}")
  print(f"TA  (10%)      : {ta:,.2f}")
  print(f"DA  (15%)      : {da:,.2f}")
  print(f"Gross Salary   : {gross_salary:,.2f}")
  print("-" * 45)
  print("DEDUCTIONS (-)")
  print(f"PT (Prof. Tax) : {pt:,.2f}")
  print(f"Loan           : {loan:,.2f}")
  print("=" * 45)
  print(f"NET SALARY     : {net_salary:,.2f}")
  print("=" * 45)

if __name__ == "__main__":
  calculate_net_salary()