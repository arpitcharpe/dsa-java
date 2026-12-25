import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle2 {
    public static int nCr(int n, int r) {
        int res = 1;
        for(int i=0; i<r; i++) {
            res = res * (n-i);
            res = res/(i+1);
        }
        return res;
    }
    // In Pascal's triangle the element at nth row and rth column = nCr; in 0 based indexing.
    // O(n * r) time
    public List<Integer> getRow(int rowNum) {
        List<Integer> row = new ArrayList<>();
        for(int i=0; i<rowNum; i++) {
            row.add(nCr(rowNum-1, i));
        }
        return row;
    }
    void main() {
        System.out.println(getRow(4));
    }
}
