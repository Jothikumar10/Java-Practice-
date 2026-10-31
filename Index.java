// class Index{
//     public static void main(String[] args){
//         for(int i= 1; i<=5; i=i+1){
//             for(int j = 1; j<=i; j=j+1){
//                 System.out.print("*");
                
//             }
//             System.out.println();
//         }
//     }
// }
// class Demo{
//     public static void main(String[] args){
//         for(int i= 1; i<=5; i=i+1){
//             for(int j = 1; j<=i; j=j+1){
//                 System.out.print("*");
                
//             }
//             System.out.println();
//         }
//     }
// }
// class Index{
//     public static void main(String []args){
//         for (int i =1; i<=5; i=i+1){
//             for(int j =1; j<=i; j=j+1){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }
// class Index {
//     String name = "";
//     int age = 0;
//     String email = "";
//     String address = "";

//     public static void main(String[] args) {

//         Index obj = new Index();

//         obj.name = "John Doe";
//         obj.age = 30;
//         obj.email = "ABC@gmail.com";
//         obj.address = "123 Main St";

//         System.out.println("Name: " + obj.name);
//         System.out.println("Age: " + obj.age);
//         System.out.println("Email: " + obj.email);
//         System.out.println("Address: " + obj.address);
//     }
// }

// class Student {
//     String name;
//     int age;
//     String email;
//     String address;

//     Student construct(String name, int age, String email, String address) {
//         this.name = name;
//         this.age = age;
//         this.email = email;
//         this.address = address;
//         return this;
//     }
// }

// class Index {
//     public static void main(String[] args) {

//         Student student1 = new Student(
//             "John Doe",
//             30,
//             "ABC@gmail.com",
//             "123 Main St"
//         );

//         System.out.println("Name: " + student1.name);
//         System.out.println("Age: " + student1.age);
//         System.out.println("Email: " + student1.email);
//         System.out.println("Address: " + student1.address);
//     }
// }


import java.util.Scanner;

class Index{
    
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = scan.nextLine();
        System.out.println("Enter your age: ");
        int age = scan.nextInt();
        System.out.println("Enter your email: ");
        String email = scan.next();
        System.out.println("Enter your address: ");
        String address = scan.next();
    }
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);      
    System.out.println("Email: " + email);
    System.out.println("Address: " + address);
    
}