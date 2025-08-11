import java.util.*;

public class Main {
    public static void main(String[] args) {
Employee emps = new Employee();
emps.hashSetExample();
        //ArrayList

        ArrayList<String> stud = new ArrayList<>();
        stud.add("Dipesh");
        stud.add("Deepesh");
        stud.add("dipeshh");

        System.out.println(stud);
        System.out.println(stud.get(2));

        //LinkedList

        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Wake up");
        tasks.add("Do collections examples");
        tasks.add("Go to sleep");


        System.out.println(tasks);


        //HashSet

        HashSet<String> countries = new HashSet<>();
        countries.add("India");
        countries.add("Brazil");
        countries.add("Austria");
        System.out.println(countries);


        //PriorityQueue

        PriorityQueue<Integer> pq =new PriorityQueue<>();
        pq.add(31);
        pq.add(32);
        pq.add(11);
        pq.add(4);

        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }


    }


    }
