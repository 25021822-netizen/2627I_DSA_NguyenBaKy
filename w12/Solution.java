import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'shortestReach' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. 2D_INTEGER_ARRAY edges
     *  3. INTEGER s
     */

    public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
    List<Integer> ds = new ArrayList<>();
    List<Integer> quangduong = new ArrayList<>(Collections.nCopies(n, Integer.MAX_VALUE));
    quangduong.set(s - 1, 0);

    
    for (int i = 1; i <= n; i++) {
        ds.add(i);
    }

    while (!ds.isEmpty()) {
        int u = -1;
        int minDist = Integer.MAX_VALUE;
        for (int dinh : ds) {
            if (quangduong.get(dinh - 1) < minDist) {
                minDist = quangduong.get(dinh - 1);
                u = dinh;
            }
        }

        if (u == -1) {
            break;
        }

        ds.remove(Integer.valueOf(u));

        for (List<Integer> e : edges) {
            int dinhDau = e.get(0);
            int dinhCuoi = e.get(1);
            int trongSo = e.get(2);

            if (dinhDau == u && ds.contains(dinhCuoi)) {
                int quangDuongMoi = quangduong.get(u - 1) + trongSo;
                if (quangDuongMoi < quangduong.get(dinhCuoi - 1)) {
                    quangduong.set(dinhCuoi - 1, quangDuongMoi);
                }
            } else if (dinhCuoi == u && ds.contains(dinhDau)) {
                int quangDuongMoi = quangduong.get(u - 1) + trongSo;
                if (quangDuongMoi < quangduong.get(dinhDau - 1)) {
                    quangduong.set(dinhDau - 1, quangDuongMoi);
                }
            }
        }
    }

    List<Integer> ketQua = new ArrayList<>();
    for (int i = 1; i <= n; i++) {
        if (i == s) {
            continue;
        }
        int dist = quangduong.get(i - 1);
        if (dist == Integer.MAX_VALUE) {
            ketQua.add(-1);
        } else {
            ketQua.add(dist);
        }
    }

    return ketQua;
}

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
                String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                int n = Integer.parseInt(firstMultipleInput[0]);

                int m = Integer.parseInt(firstMultipleInput[1]);

                List<List<Integer>> edges = new ArrayList<>();

                IntStream.range(0, m).forEach(i -> {
                    try {
                        edges.add(
                            Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                        );
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                });

                int s = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> result = Result.shortestReach(n, edges, s);

                bufferedWriter.write(
                    result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                    + "\n"
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}
