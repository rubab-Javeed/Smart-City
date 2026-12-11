package smartcity.logistics;

class Package {
    String packageId;
    int priority; 
    String destinationZone;
    double estimatedDeliveryTime; 
    Package next; 

    public Package(String packageId, int priority, String destinationZone, double estimatedDeliveryTime) {
        this.packageId = packageId;
        this.priority = priority;
        this.destinationZone = destinationZone;
        this.estimatedDeliveryTime = estimatedDeliveryTime;
        this.next = null;
    }

    @Override
    public String toString() {
        return "Pkg[ID=" + packageId + ", Pri=" + priority + ", Zone=" + destinationZone + ", Time=" + estimatedDeliveryTime + "hr]";
    }
}