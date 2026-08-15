import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //System.out.println("Мне "+ getAge());
        //try...catch
        boolean flag=true;
        while(flag){
            try{
                int age=getAge();
                System.out.println("Мне "+ age);
                flag=false;
            }
            catch (AgeException te) {
                te.printStackTrace();
            }
            catch (Exception e){
                e.printStackTrace();
                System.out.println("Введите цифры");
            }


        }
    }

    public static int getAge(){
        Scanner scr = new Scanner(System.in);
        int age = scr.nextInt();
        if(age<0 || age>130){
            throw new AgeException("возвраст должен быть между 0 и 130", age);
        }
        return age;
    }
    public static void testException(boolean isThrow)throws testException{
        if (isThrow){throw new testException();}
        else
            return;
    }
}