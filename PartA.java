public class PartA {
    public static void main(String[] args) {
String name = "Harry";
System.out.println("The last letter of the name is " +
name.charAt(name.length()-1));

    }
        //This is a runtime error. the name harry only contains 5 characters but using charAt(name.length) tries to access the 6th character which does not exist. 