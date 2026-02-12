import java.util.*;

public class MatrixOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter rows: ");
        int rows = sc.nextInt(); 

        System.out.print("Enter columns: ");
        int cols = sc.nextInt(); 

        int A[][] = new int[rows][cols]; 
        int B[][] = new int[rows][cols]; 
        int sum[][] = new int[rows][cols]; 
        int diff[][] = new int[rows][cols]; 
        int product[][] = new int[rows][cols]; 

        // Input Matrix A
        System.out.println("Enter Matrix A:");
        for(int i=0;i<rows;i++) 
            for(int j=0;j<cols;j++) 
                A[i][j] = sc.nextInt(); 

        // Input Matrix B
        System.out.println("Enter Matrix B:");
        for(int i=0;i<rows;i++)
            for(int j=0;j<cols;j++)
                B[i][j] = sc.nextInt();

        // Addition & Subtraction
        for(int i=0;i<rows;i++)
            for(int j=0;j<cols;j++){
                sum[i][j] = A[i][j] + B[i][j]; 
                diff[i][j] = A[i][j] - B[i][j]; /
            }

        for(int i=0;i<rows;i++) // row of A
            for(int j=0;j<cols;j++){ // column of B
                product[i][j] = 0; // initialize
                for(int k=0;k<cols;k++) // common index
                    product[i][j] += A[i][k] * B[k][j]; // multiply & add
            }

        // Display Addition
        System.out.println("\nAddition:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++)
                System.out.print(sum[i][j] + " ");
            System.out.println();
        }

        // Display Subtraction
        System.out.println("\nSubtraction:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++)
                System.out.print(diff[i][j] + " ");
            System.out.println();
        }

        // Display Multiplication
        System.out.println("\nMultiplication:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++)
                System.out.print(product[i][j] + " ");
            System.out.println();
        }
    }
}
