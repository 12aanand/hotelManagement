package School.ManagementSystem.TransportManagement.dto;

public class BusSummaryResponse {
    private long activeBusCount;
    private long maintenanceBusCount;
    private int activeBusCapacity;
    private int maintenanceBusCapacity;
    private int totalCapacity;

    public BusSummaryResponse(long activeBusCount, long maintenanceBusCount, int activeBusCapacity, int maintenanceBusCapacity, int totalCapacity) {
        this.activeBusCount = activeBusCount;
        this.maintenanceBusCount = maintenanceBusCount;
        this.activeBusCapacity = activeBusCapacity;
        this.maintenanceBusCapacity = maintenanceBusCapacity;
        this.totalCapacity = totalCapacity;
    }

    public long getActiveBusCount() {
        return activeBusCount;
    }

    public void setActiveBusCount(long activeBusCount) {
        this.activeBusCount = activeBusCount;
    }

    public long getMaintenanceBusCount() {
        return maintenanceBusCount;
    }

    public void setMaintenanceBusCount(long maintenanceBusCount) {
        this.maintenanceBusCount = maintenanceBusCount;
    }

    public int getActiveBusCapacity() {
        return activeBusCapacity;
    }

    public void setActiveBusCapacity(int activeBusCapacity) {
        this.activeBusCapacity = activeBusCapacity;
    }

    public int getMaintenanceBusCapacity() {
        return maintenanceBusCapacity;
    }

    public void setMaintenanceBusCapacity(int maintenanceBusCapacity) {
        this.maintenanceBusCapacity = maintenanceBusCapacity;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }
}
