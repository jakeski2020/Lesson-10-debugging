public class PartB {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.print("Enter number of cookies: ");
    int num = in.nextInt();
    double discount;

    if (num > 12) {
        discount = 0.10;
    } else if (num > 6) {
        discount = 0.05;
    } else {
        discount = 0.0;
    }

    System.out.println("Discount = " + discount);
}

//this code was an example of a compile time error. this is becasue discount was not established in all paths of the if else statement. if the user entered 6 or less the variable discount would not have been initialized and would cause a compile time error. 
}