public class HomeMakeoverReport {
    public static void main(String[] args) {

        String[] months = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN"};
        int[][] makeovers = {
                {8, 2, 5},
                {7, 4, 5},
                {5, 5, 2},
                {2, 2, 3},
                {7, 7, 9},
                {7, 8, 5}
        };
        System.out.println("-----------------------------------------------------------");
        System.out.println("HOME MAKEOVER REPORT");
        System.out.println("-----------------------------------------------------------");
        System.out.println("                    Bathroom    Kitchen     Garden");

        int[] columnTotals = {0, 0, 0};

        for (int i = 0; i < months.length; i++) {
            System.out.printf("%-10s", months[i]);

            int monthlyTotal = 0;
            for (int j = 0; j < makeovers[i].length; j++) {
                System.out.printf("%10d", makeovers[i][j]);
                monthlyTotal += makeovers[i][j];
                columnTotals[j] += makeovers[i][j];
            }

            if (monthlyTotal > 15) {
                System.out.println("     ***");
            } else {
                System.out.println();
            }
        }

        System.out.println("-----------------------------------------------------------");

        System.out.println("MONTHLY TOTALS");

        System.out.println("-----------------------------------------------------------");
        for (int i = 0; i < months.length; i++) {
            int monthlyTotal = 0;
            for (int j = 0; j < makeovers[i].length; j++) {
                monthlyTotal += makeovers[i][j];
            }
            System.out.printf("%-10s%10d", months[i], monthlyTotal);

            if (monthlyTotal > 15) {
                System.out.println("     ***");
            } else {
                System.out.println();
            }
        }

        System.out.println();
        System.out.println("-----------------------------------------------------------");
        System.out.print("TOTALS    ");
        int grandTotal = 0;
        for (int total : columnTotals) {
            System.out.printf("%10d", total);
            grandTotal += total;
        }
        System.out.println();

        System.out.println("GRAND TOTAL: " + grandTotal);
        System.out.println("-----------------------------------------------------------");
    }
}