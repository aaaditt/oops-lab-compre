// Lab 5 · Demo 3: 2D arrays — rows/cols, transpose, row sums, 1D->2D index, jagged arrays
public class Lab5D3Matrix {
    public static void main(String[] args) {
        int[][] m = { {1, 2, 3}, {4, 5, 6} };
        System.out.println("rows = m.length = " + m.length + ", cols = m[0].length = " + m[0].length);
        print(m);

        int[][] t = new int[m[0].length][m.length];      // 3 x 2
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[0].length; j++)
                t[j][i] = m[i][j];
        System.out.println("transpose:");
        print(t);

        for (int i = 0; i < m.length; i++) {
            int sum = 0;
            for (int v : m[i]) sum += v;
            System.out.println("row " + i + " sum = " + sum);
        }

        System.out.println("\n1D index k -> (k / cols, k % cols) with cols = 4:");
        for (int k = 0; k < 8; k++) System.out.print(k + "->(" + k / 4 + "," + k % 4 + ")  ");
        System.out.println();

        int[][] jag = new int[3][];                      // rows of DIFFERENT lengths
        for (int i = 0; i < 3; i++) {
            jag[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) jag[i][j] = j + 1;
        }
        System.out.println("\njagged:");
        print(jag);
    }

    static void print(int[][] a) {
        for (int[] row : a) {
            for (int v : row) System.out.print(v + " ");
            System.out.println();
        }
    }
}
