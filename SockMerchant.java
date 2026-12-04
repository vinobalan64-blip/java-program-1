
import java.util.Scanner;

class SockMerchant
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of socks:");
        int n = sc.nextInt();

        int ar[] = new int[n];

        System.out.println("Enter sock colors:");

        for(int i = 0; i < n; i++)
        {
            ar[i] = sc.nextInt();
        }

        int pairs = 0;

        for(int i = 0; i < n; i++)
        {
            if(ar[i] == -1)
                continue;

            int count = 1;

            for(int j = i + 1; j < n; j++)
            {
                if(ar[i] == ar[j])
                {
                    count++;
                    ar[j] = -1;
                }
            }

            pairs = pairs + count / 2;
        }

        System.out.println("Total matching pairs: " + pairs);

        sc.close();
    }
}
