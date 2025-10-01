
class Students
{
    String name;
    static String college;
    void f1(){
        System.out.println(name);
        System.out.println(college);
    }
    static void  f2(){
       
        System.out.println(college);
    }
}
class A4{
    public static void main(String ar[])
    {
       
        Students.college="and";
      
        Students.f2();
        System.out.println();
        Students s1,s2,s3;
        s1=new Students();
        s2=new Students();
        s3=new Students();
        s1.name="ankit";
        s2.name="ankita";
        s3.name="ankit2";
        s1.f1();
        s2.f1();
        s3.f1();
        s1.name="anuu";
        s1.college="xxx";
        System.out.println();
        System.out.println(s1.name);
        System.out.println(s1.college);
        System.out.println();
        System.out.println();


    }
}