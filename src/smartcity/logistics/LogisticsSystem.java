package smartcity.logistics;

import java.util.List;

class LogisticsSystem {
    private Truck[] fleet;
    private int size;
    private int capacity;

    public LogisticsSystem(int initialCapacity) {
        this.capacity = initialCapacity;
        this.fleet = new Truck[capacity];
        this.size = 0;
    }

    public void addTruck(Truck truck) {
        if (size == capacity) {
            resizeFleet();
        }
        fleet[size++] = truck;
        System.out.println("Truck " + truck.truckId + " successfully added to the fleet.");
    }

    private void resizeFleet() {
        capacity *= 2;
        Truck[] newFleet = new Truck[capacity];
        System.arraycopy(fleet, 0, newFleet, 0, size);
        fleet = newFleet;
        System.out.println("\n=> Fleet array dynamically resized to capacity: " + capacity);
    }

    public void rotateFleet(int k) {
        if (size <= 1) return;
        k = k % size;
        if (k == 0) return;

        Truck[] temp = new Truck[k];
        System.arraycopy(fleet, 0, temp, 0, k);
        System.arraycopy(fleet, k, fleet, 0, size - k);
        System.arraycopy(temp, 0, fleet, size - k, k);
        System.out.println("\n=> Fleet shifted/rotated for the next shift change.");
    }

    public void insertPackagePriority(Truck truck, Package newPkg) {
        truck.packageCount++;
        if (truck.packageHead == null || newPkg.priority < truck.packageHead.priority) {
            newPkg.next = truck.packageHead;
            truck.packageHead = newPkg;
            return;
        }
        Package current = truck.packageHead;
        while (current.next != null && current.next.priority <= newPkg.priority) {
            current = current.next;
        }
        newPkg.next = current.next;
        current.next = newPkg;
    }

    public boolean cancelPackage(Truck truck, String packageId) {
        if (truck.packageHead == null) return false;

        if (truck.packageHead.packageId.equals(packageId)) {
            truck.packageHead = truck.packageHead.next;
            truck.packageCount--;
            return true;
        }

        Package current = truck.packageHead;
        while (current.next != null) {
            if (current.next.packageId.equals(packageId)) {
                current.next = current.next.next;
                truck.packageCount--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void mergeTruckPackages(Truck activeTruck, Truck brokenTruck) {
        System.out.println("Merging packages from broken " + brokenTruck.truckId + " into " + activeTruck.truckId);
        Package current = brokenTruck.packageHead;
        while (current != null) {
            Package nextNode = current.next; 
            current.next = null; 
            insertPackagePriority(activeTruck, current);
            current = nextNode;
        }
        brokenTruck.packageHead = null;
        brokenTruck.packageCount = 0;
    }

    public boolean hasCyclicRoute(Truck truck) {
        if (truck.packageHead == null) return false;
        Package tortoise = truck.packageHead;
        Package hare = truck.packageHead;

        while (hare != null && hare.next != null) {
            tortoise = tortoise.next;
            hare = hare.next.next;
            if (tortoise == hare) {
                return true; 
            }
        }
        return false;
    }

    public void createArtificialBugCycle(Truck truck) {
        if (truck.packageHead == null || truck.packageHead.next == null) return;
        Package current = truck.packageHead;
        while (current.next != null) {
            current = current.next;
        }
        current.next = truck.packageHead; 
    }


    public void insertionSortByZone(Package[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            Package key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].destinationZone.compareTo(key.destinationZone) > 0) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public void quickSortByTime(Package[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortByTime(arr, low, pi - 1);
            quickSortByTime(arr, pi + 1, high);
        }
    }

    private int partition(Package[] arr, int low, int high) {
        double pivot = arr[high].estimatedDeliveryTime;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].estimatedDeliveryTime < pivot) {
                i++;
                Package temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Package temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }


    public int linearSearchByZone(Package[] arr, String targetZone) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].destinationZone.equalsIgnoreCase(targetZone)) {
                return i;
            }
        }
        return -1;
    }

    public int binarySearchById(Package[] arr, String targetId) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int res = targetId.compareTo(arr[mid].packageId);
            if (res == 0) return mid;
            if (res > 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }



    public double getTotalTimeIterative(Truck truck) {
        double total = 0;
        Package current = truck.packageHead;
        while (current != null) {
            total += current.estimatedDeliveryTime;
            current = current.next;
        }
        return total;
    }

    public double getTotalTimeRecursive(Package node) {
        if (node == null) return 0;
        return node.estimatedDeliveryTime + getTotalTimeRecursive(node.next);
    }

    public void reverseListIterative(Truck truck) {
        Package prev = null;
        Package current = truck.packageHead;
        Package next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        truck.packageHead = prev;
    }

    public void reverseListRecursive(Truck truck) {
        truck.packageHead = reverseListRecursiveHelper(truck.packageHead);
    }

    private Package reverseListRecursiveHelper(Package head) {
        if (head == null || head.next == null) return head;
        Package rest = reverseListRecursiveHelper(head.next);
        head.next.next = head;
        head.next = null;
        return rest;
    }

    public boolean searchPackageIterative(Truck truck, String targetId) {
        Package current = truck.packageHead;
        while (current != null) {
            if (current.packageId.equals(targetId)) return true;
            current = current.next;
        }
        return false;
    }

    public boolean searchPackageRecursive(Package node, String targetId) {
        if (node == null) return false;
        if (node.packageId.equals(targetId)) return true;
        return searchPackageRecursive(node.next, targetId);
    }

    public void generateDeliverySequences(List<Package> list, int index) {
        if (index == list.size()) {
            System.out.println(list);
            return;
        }
        for (int i = index; i < list.size(); i++) {
            swap(list, i, index);
            generateDeliverySequences(list, index + 1);
            swap(list, i, index); 
        }
    }

    private void swap(List<Package> list, int i, int j) {
        Package temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public void displayFleet() {
        System.out.print("\nCurrent Fleet Layout: ");
        for (int i = 0; i < size; i++) {
            System.out.print(fleet[i] + " -> ");
        }
        System.out.println("End");
    }

    public void displayPackages(Truck truck) {
        System.out.print("Packages in " + truck.truckId + ": ");
        Package current = truck.packageHead;
        while (current != null) {
            System.out.print(current + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }
}

