import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle2 {
    public static long nCr(int n, int r) {
        long res = 1;
        for (int i = 0; i < r; i++) {
            res = res * (n - i) / (i + 1);
        }
        return res;
    }
    // In Pascal's triangle the element at nth row and rth column = nCr; in 0 based indexing.
    // O(n * r) time
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        for (int i = 0; i <= rowIndex; i++) {
            row.add((int) nCr(rowIndex, i));
        }
        return row;
    }
}
