
import java.util.Scanner;

class MatrixSpiral
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int a[][] = new int[rows][cols];

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;

        while(top <= bottom && left <= right)
        {
            // Print top row
            for(int i = left; i <= right; i++)
                System.out.print(a[top][i] + " ");
            top++;

            // Print right column
            for(int i = top; i <= bottom; i++)
                System.out.print(a[i][right] + " ");
            right--;

            // Print bottom row
            if(top <= bottom)
            {
                for(int i = right; i >= left; i--)
                    System.out.print(a[bottom][i] + " ");
                bottom--;
            }

            // Print left column
            if(left <= right)
            {
                for(int i = bottom; i >= top; i--)
                    System.out.print(a[i][left] + " ");
                left++;
            }
        }

        sc.close();
    }
}
