import java.io.*;
import java.util.*;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
class Student{
    int i;
    String name,branch;
    Student(String name,int id,String branch){
        
        this.i=id;
        this.name=name;
        this.branch=branch;
    }
    void display(){
        System.out.println("Student details are:");
        System.out.print(i+" ");
        System.out.print(name +" ");
        System.out.print(branch+" ");
    }
}
class Main{
    public static void addStudent(){
    System.out.println("Adding student:");
    Scanner sc=new Scanner(System.in);
    System.out.println("enter details of students: id,name,branch:");
    int id=sc.nextInt();
    String name=sc.next();
    String branch=sc.next();
    Student s1=new Student(name,id,branch);
    s1.display();
    System.out.println("");
    //writing the deatils of student into txt file!!
    try{
    FileWriter fw=new FileWriter("student_details.txt",true);
    fw.write("Student details are:"); 
    fw.write(id+" "+name+" "+branch+"\n");
    System.out.println("Student details saved.");
    fw.close();
    }
    catch(Exception e){
        System.out.println(e);
    }
}
public static void readStudent(){
    //Reading studentails from  a file and storing data into file (text)
    try(BufferedReader br=new BufferedReader(new FileReader("student_details.txt")))
    {
        String line=br.readLine();
        while(line!=null){
        System.out.println(line);
        break;
    }
    }
    catch(Exception e){
        System.out.println("error");
    }
 }
public static void exit(){
    System.out.println("exited!!!");
}

public  static void main(String args[]){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter choice to select the operation:");
        System.out.println("1.add student"+"\n 2.read student"+"\n 3.exit");
        while(true){
            int ch=sc.nextInt();
            switch(ch){
            case 1:
                addStudent();
                break;
            case 2:
                readStudent();
                break;
             case 3:
                exit();
                return;
            default :
                System.out.println("invalid choice");
                break;
        }
        }
        
    }
}