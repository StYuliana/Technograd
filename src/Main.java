import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //При выполнении закоментировать код, не относящийся к задаче (задачам).

        // Задача №1. Дано число. Проверьте, отрицательное оно или нет. Выведите об этом информацию в консоль.
        //Задача №4. Дано число. Проверьте, четное оно или нет.

//        Scanner s = new Scanner(System.in);
//        System.out.println("Please, enter the number");
//        int a = s.nextInt();
//        if (a < 0  ) {
//            System.out.println("Negative number");
//        }else if (a>0){
//            System.out.println("Positive number");
//        }else {
//            System.out.println("zerro");
//        }
//        //Считаем остаток от деления
//        int b= a%2;
//        if (b==0){
//            System.out.println("An even number");
//        }else {
//            System.out.println("Not an even number");
//        }

        //Задача №2: Дана строка. Выведите в консоль длину этой строки.
        //Задача №3: Дана строка. Выведите в консоль последний символ строки.

//        Scanner s = new Scanner(System.in);
//        System.out.println("Please, enter the string");
//        String ss = s.nextLine();
//        //считаем длину строки
//        int l = ss.length();
//        //Выводим длину строки
//        System.out.println("The length is " + l);
//        //Выводим последний символ строки
//        System.out.println("The last symbol is "+ ss.substring(ss.length()-1));

        //Задача №5. Даны два слова. Проверьте, что первые буквы этих слов совпадают.
//        Scanner s = new Scanner(System.in);
//        System.out.println("enter string");
//        //Считываем 2 строки
//        String s1 = s.nextLine();
//        String s2 = s.nextLine();
//        //Определяем первые 2 символа строки
//        String s12 = s1.substring(0,2);
//        String s22 = s2.substring(0,2);
//        //Сравнение строк
//        if (s12.equals(s22)){
//            System.out.println("Strings have the same first symbols");
//        }else {
//            System.out.println("First symbols are not the same");
//        }



        //Задачи с METANIT

        //Задача №1: Напишите консольную программу, в которой пользователь с клавиатуры вводит два числа.
        // А программа сранивает два введенных числа и выводит на консоль результат сравнения
        // (два числа равны, первое число больше второго или первое число меньше второго).


//        Scanner s = new Scanner(System.in);
//        System.out.println("Please enter 2 numbers");
//        int a1 = s.nextInt();
//        int a2 = s.nextInt();
//        if (a1 == a2 ){
//            System.out.println("Numbers are the same");
//        }else if (a1 > a2 ){
//            System.out.println("The first number is bigger then the second");
//        } else System.out.println("The first number is less then the second");


        //Задача №2: Напишите консольную программу, в которой пользователь вводит с клавиатуры число.
        // Если число одновременно меньше 9 и больше 2, то программа выводит "Число больше 5 и меньше 10".
        // Иначе программа выводит сообщение "Неизвестное число".

        // Текст согласно условию, которое не верно!!!

//        Scanner s = new Scanner(System.in);
//        System.out.println("Please enter a number");
//        int a = s.nextInt();
//        if (a<9 && a>2){
//            System.out.println("The number is bigger than 5 and less than 10");
//        } else {
//            System.out.println("The number is unknown");
//        }

        //Задача №3: В банке в зависимости от суммы вклада начисляемый процент по вкладу может отличаться.
        // Напишите консольную программу, в которую пользователь вводит сумму вклада.
        // Если сумма вклада меньше 100, то начисляется 5%. Если сумма вклада от 100 до 200, то начисляется 7%.
        // Если сумма вклада больше 200, то начисляется 10%. В конце программа должна выводить сумму вклада с начисленными процентами.

        Scanner s = new Scanner(System.in);
        System.out.println("Please enter a deposit amount");
        int da = s.nextInt();
        double da_new;
        float p;
        //определяем процентную ставку
        if (da < 100){
            p = 0.05f;
        }else if (da > 200){
            p = 0.10f;
        } else {
            p = 0.07f;
        }
        System.out.print("Final deposit amount is ");
        System.out.printf("%.2f",da*(1+p));
    }
}