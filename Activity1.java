class Employee{
int empno;
String name;
float sal;

Employee(){
    empno = 102;
    name = "Aashish";
    sal = 5000f;
}

void DisplayDetails(){
    System.out.println(empno + "|" + name + "|" + sal);
}
}
class Activity1{
    public static void main(String[] args) {
        Employee empno1 = new Employee();
        Employee empno2 = new Employee();
        Employee empno3 = new Employee();
        empno1.DisplayDetails();
        empno2.DisplayDetails();
        empno3.DisplayDetails();


    }
}