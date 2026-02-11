class MatrixChainMultiplication {

    // Function to find minimum multiplication cost
    static int matrixChainOrder(int[] p) {
        int n = p.length - 1; // Number of matrices
        int[][] m = new int[n][n]; // DP table

        // m[i][i] = 0 because multiplying one matrix costs 0
        for (int i = 0; i < n; i++) {
            m[i][i] = 0;
        
            

        // L = chain length
        for (int L = 2; L <= n; L++) {
            for (int i = 0; i <= n - L; i++) {
                int j = i + L - 1;
                m[i][j] = Integer.MAX_VALUE;

                // Try all possible splits
                for (int k = i; k < j; k++) {
                    int cost = m[i][k] + m[k + 1][j] + p[i] * p[k + 1] * p[j + 1];
                    if (cost < m[i][j]) {
                        m[i][j] = cost;
                    }
                }
            }
        }

        return m[0][n - 1]; // Minimum cost to multiply all matrices
    }

    public static void main(String[] args) {
        int[] p = {10, 20, 30, 40}; // Dimensions: A1(10x20), A2(20x30), A3(30x40)
        int minMultiplications = matrixChainOrder(p);
        System.out.println("Minimum number of multiplications: " + minMultiplications);
    }
}
