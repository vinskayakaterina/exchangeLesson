public class AgeException extends RuntimeException {
    private int age;

    public int getAge() {
        return age;
    }


    public  AgeException(int age){
        this.age = age;
    }
    public AgeException(String massage, int age){
        super(massage);
        this.age=age;

    }
}
