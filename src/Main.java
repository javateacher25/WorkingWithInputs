void main() {
    IO.print(" Please enter a file name: ");
    String str = IO.readln("Please enter a file name: ");
    IO.println(str);
    int firstValue = Integer.parseInt(IO.readln("Please Enter A Number: "));
    int secondValue = Integer.parseInt(IO.readln("Please Enter A Number: "));


    int sum = firstValue + secondValue;

    IO.println("Sum is : " + sum);




}