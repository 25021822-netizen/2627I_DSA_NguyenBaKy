 package w7;
import java.util.*;

public class b3 { 

    static class Student {
        private int id;
        private String name;
        private double cpa;

        public Student(int id, String name, double cpa) {
            this.id = id;
            this.name = name;
            this.cpa = cpa;
        }

        public int getID() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getCPA() {
            return cpa; 
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Queue<Student> q = new PriorityQueue<>(
            Comparator.comparing(Student::getCPA).reversed()
                      .thenComparing(Student::getName)
                      .thenComparing(Student::getID)
        );

        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            String type = sc.next();

            if (type.equals("ENTER")) {
                String name = sc.next();
                double CPA = sc.nextDouble();
                int id = sc.nextInt();
                q.add(new Student(id, name, CPA));
            } 
        
            else if (type.equals("SERVED")) {
                if (!q.isEmpty()) {
                    q.poll();
                }
            }
        }

        if (q.isEmpty()) {
            System.out.println("EMPTY");
        } else {
            while (!q.isEmpty()) {
                System.out.println(q.poll().getName());
            }
        }

        sc.close();
    }
}