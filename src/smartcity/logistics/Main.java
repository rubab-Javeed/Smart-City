package smartcity.logistics;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LogisticsSystem sys = new LogisticsSystem(2);

        System.out.println(" 1. Testing Fleet Resizing and Shifts\n");
        Truck t1 = new Truck("TRK-01", 120.5);
        Truck t2 = new Truck("TRK-02", 85.2);
        Truck t3 = new Truck("TRK-03", 210.0);

        sys.addTruck(t1);
        sys.addTruck(t2);
        sys.addTruck(t3);
        sys.displayFleet();
        sys.rotateFleet(1);
        sys.displayFleet();
        
        System.out.println("__________________________________________________________________________________________________________________________________________________________________________________________________________________________");


        System.out.println("\n2. Testing Package Insertions (Priority Sorting)");
        sys.insertPackagePriority(t1, new Package("PKG-C", 3, "Zone-South", 1.5));
        sys.insertPackagePriority(t1, new Package("PKG-A", 1, "Zone-North", 0.5));
        sys.insertPackagePriority(t1, new Package("PKG-B", 2, "Zone-East", 2.2));
        sys.displayPackages(t1);
        
        System.out.println("__________________________________________________________________________________________________________________________________________________________________________________________________________________________");


        System.out.println("\n 3. Testing Recursion vs Iteration Performance");
        long start = System.nanoTime();
        double timeIter = sys.getTotalTimeIterative(t1);
        long end = System.nanoTime();
        System.out.println("Iterative Total Time: " + timeIter + " hours (Took " + (end - start) + " ns)");

        start = System.nanoTime();
        double timeRec = sys.getTotalTimeRecursive(t1.packageHead);
        end = System.nanoTime();
        System.out.println("Recursive Total Time: " + timeRec + " hours (Took " + (end - start) + " ns)");
        
        System.out.println("__________________________________________________________________________________________________________________________________________________________________________________________________________________________");


        System.out.println("\n 4. Testing Reversing Linked Lists");
        System.out.println("Original before inversion:");
        sys.displayPackages(t1);
        sys.reverseListRecursive(t1);
        System.out.println("After Recursive Inversion:");
        sys.displayPackages(t1);
        
        System.out.println("__________________________________________________________________________________________________________________________________________________________________________________________________________________________");


        System.out.println("\n5. Sorting and Optimization Algorithms");
        Package[] sortData = {
            new Package("PKG-10", 3, "West-Zone", 4.5),
            new Package("PKG-02", 1, "Central-Zone", 1.2),
            new Package("PKG-45", 2, "Airport-Zone", 3.0)
        };
        
        System.out.println("Running QuickSort by Delivery Time...");
        sys.quickSortByTime(sortData, 0, sortData.length - 1);
        for(Package p : sortData) System.out.println(p);
        
        System.out.println("__________________________________________________________________________________________________________________________________________________________________________________________________________________________");


        System.out.println("\n6. Testing Cycle Route Detection");
        System.out.println("Checking pristine Truck 2 cycle state: " + sys.hasCyclicRoute(t2));
        sys.insertPackagePriority(t2, new Package("PKG-Loop1", 1, "Zone-X", 1.0));
        sys.insertPackagePriority(t2, new Package("PKG-Loop2", 2, "Zone-Y", 1.5));
        sys.createArtificialBugCycle(t2);
        System.out.println("Checking compromised Truck 2 cycle state: " + sys.hasCyclicRoute(t2));
        
        System.out.println("__________________________________________________________________________________________________________________________________________________________________________________________________________________________");


        System.out.println("\n7. Generation of Delivery Sequence Configurations (Backtracking)");
        List<Package> list = new ArrayList<>();
        list.add(new Package("P1", 1, "Z1", 0.5));
        list.add(new Package("P2", 2, "Z2", 1.0));
        list.add(new Package("P3", 3, "Z3", 1.5));
        sys.generateDeliverySequences(list, 0);
    }
}