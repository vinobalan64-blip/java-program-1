
import java.util.Scanner;

class PythagoreanTriplets
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter limit: ");
        int limit = sc.nextInt();

        for(int m = 2; m * m + 1 <= limit; m++)
        {
            for(int n = 1; n < m; n++)
            {
                int a = m * m - n * n;
                int b = 2 * m * n;
                int c = m * m + n * n;

                // Generate multiples of each triplet
                int k = 1;

                while(k * c <= limit)
                {
                    System.out.println(
                        (k * a) + " " +
                        (k * b) + " " +
                        (k * c)
                    );

                    k++;
                }
            }
        }

        sc.close();
    }
}
