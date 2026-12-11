package smartcity.logistics;

class Truck {
    String truckId;
    int packageCount;
    double distanceCovered;
    Package packageHead;

    public Truck(String truckId, double distanceCovered) {
        this.truckId = truckId;
        this.distanceCovered = distanceCovered;
        this.packageCount = 0;
        this.packageHead = null;
    }

    @Override
    public String toString() {
        return "Truck[ID=" + truckId + ", Pkgs=" + packageCount + ", Dist=" + distanceCovered + "km]";
    }
}


