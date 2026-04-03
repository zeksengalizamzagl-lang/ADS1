public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Task 1");
    Ass1.printDig(5481);

    System.out.println("\nTask 2");
    int[] arr = {3, 2, 4, 1};
    int sum = Ass1.sumArray(arr, arr.length);
    System.out.println("Average: " + (double) sum / arr.length);

    System.out.println("\nTask 3");
    System.out.println(Ass1.Prime(7, 2) ? "Prime" : "Composite");

    System.out.println("\nTask 4");
    System.out.println(Ass1.factorial(5));

    System.out.println("\nTask 5");
    System.out.println(Ass1.fibonacci(5));

    System.out.println("\nTask 6");
    System.out.println(Ass1.power(2, 10));

    System.out.println("\nTask 7");
    Ass1.reverse(4, sc);

    System.out.println("\nTask 8");
    System.out.println(Ass1.onlyNum("123456789", 0) ? "Yes" : "No");

    System.out.println("\nTask 9");
    System.out.println(Ass1.countChars("hello"));

    System.out.println("\nTask 10");
    System.out.println(Ass1.gcd(32, 48));
}