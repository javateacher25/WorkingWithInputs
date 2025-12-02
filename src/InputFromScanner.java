/*
    Inputs From Scanner
 */
void main() {
    Scanner input = new Scanner(System.in);

//    System.out.print("Enter salam: ");
//    String string = input.nextLine();
//    System.out.println("The String input from Scanner is : " + string);
    System.out.print("Please enter a Number :");
    short firstValue = input.nextShort();

    System.out.print("Please enter a Number :");
//    short secondValue = Short.parseShort(input.nextLine());
    short secondValue = input.nextShort();

    int sum = firstValue + secondValue;

    System.out.println(firstValue + " + " + secondValue + " = " + sum);


    input.close();
}