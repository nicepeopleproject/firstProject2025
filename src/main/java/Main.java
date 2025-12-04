public class Main {
    public static void main(String[] args){
        // Примитвные типы данных
        int a = 1;
        float b = 2.0f;
        double c = 2.0;
        long d = 1;
        char e = 'e';
        char e2 = 222;
        boolean f = true;
        byte g = 1;
        short h = 1;
        System.out.println(d);
        System.out.println(e2);
        // ссылочный тип данных
        String s = "123";

        System.out.println(s + 1 + 2);
        System.out.println(1 + (2 + s));

        Student student = new Student("Иван", "***");// создание экземпляра класса


        System.out.println(student.getName());
    }
}
