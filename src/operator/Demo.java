package operator;

public class Demo {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
//        a = a + b;//30
        a += b;// a = a+b
        a -=b; //a = a - b
        a *=b;// a = a * b
        a /=b; // a = a/b;
        a %= b; // a = a%b;
        a++; //tăng 1 đơn vị
        a--; //giảm 1 đơn vị
        int number1 = 5;
        int number2 = number1++;//6
        /*
        *   number2 = number1;//5
        *   number1++;
        * */
        int number3 = ++number2;//7
        /*
        *   ++number2;//6
        *   number3 = number2;//6
        * */
        /*
        *
        * Condition: a>10 --> true | false
        * Expression: condition1 && condition2 || condition3 --> true | false
        * true && true --> true
        * true && false --> false
        * false && false --> false
        * true || true --> true
        * true || false --> true
        * flase || false --> false
        * !true --> false
        * !false --> true
        * */
        /*
        *   Toán tử 3 ngôi:
        *       exp1 = codition ? exp2 : exp3
        *       condtion = true --> exp1 = exp2
        *       condition = false --> exp1 = exp3
        * */
    }
}
