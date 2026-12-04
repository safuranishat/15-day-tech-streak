public class LoopsDemo {
    public static void main(String[] args) {

        // 1. FOR loop
        System.out.println("For Loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // 2. WHILE loop
        System.out.println("While Loop:");
        int count = 1;
        while (count <= 3) {
            System.out.println(count);
            count++;
        }

        // 3. DO-WHILE loop
        System.out.println("Do-While Loop:");
        int num = 1;
        do {
            System.out.println(num);
            num++;
        } while (num <= 3);

        // 4. BREAK and CONTINUE
        System.out.println("Break and Continue:");

        for (int i = 1; i <= 5; i++) {

            if (i == 2) {
                continue;
            }

            if (i == 4) {
                break;
            }

            System.out.println(i);
        }
    }
}
