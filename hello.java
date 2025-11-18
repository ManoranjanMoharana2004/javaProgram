public class hello {
    public static void main(String[] args) {
        System.out.println("Hello from hello.java!");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter your name (or press Enter to use 'World'): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = "World";

        System.out.println("Hi, " + name + "!");
        System.out.println("Program arguments: " + java.util.Arrays.toString(args));
        System.out.println("Current time: " + java.time.ZonedDateTime.now());

        scanner.close();
    }
}