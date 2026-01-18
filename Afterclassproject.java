class Student {
    String name;
    int rank;
    double marks;

    Student(String n, int r, double m){
        name = n;
        rank = r;
        marks = m;
    }
void DisplayDetails(){
    System.out.println(rank + ". " + name + " - " + marks);
}

}
class Afterclassproject{
    public static void main(String[] args) {
       Student s1 = new Student("Sam", 1, 99.6);
        Student s2 = new Student("Tom", 2, 99.3);
        Student s3 = new Student("Bob", 3, 98.7);
        Student s4 = new Student("Joe", 4, 98.6);
        Student s5 = new Student("Lucas", 5, 98.1);
        Student s6 = new Student("Liam", 6, 98.0);
        Student s7 = new Student("Henry", 7, 97.9);
        Student s8 = new Student("Oliver", 8, 97.6);
        Student s9 = new Student("William", 9, 97.4);
        Student s10 = new Student("Eric", 10, 96.5);
        s1.DisplayDetails();
        s2.DisplayDetails();
        s3.DisplayDetails();
        s4.DisplayDetails();
        s5.DisplayDetails();
        s6.DisplayDetails();
        s7.DisplayDetails();
        s8.DisplayDetails();
        s9.DisplayDetails();
        s10.DisplayDetails();
        
    }
}
