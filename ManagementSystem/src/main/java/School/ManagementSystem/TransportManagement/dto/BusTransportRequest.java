package School.ManagementSystem.TransportManagement.dto;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.Validation.OnCreate;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BusTransportRequest {

    @NotBlank(message = "Bus ID is required", groups = OnCreate.class)
    private String busId;

    @NotBlank(message = "Registration is required", groups = OnCreate.class)
    private String registration;

    @NotBlank(message = "Route is required", groups = OnCreate.class)
    private String route;

    @NotBlank(message = "Driver name is required", groups = OnCreate.class)
    private String driverName;

    @Min(value = 1, message = "Capacity must be at least 1", groups = OnCreate.class)
    private int capacity;

    @NotNull(message = "Status is required" , groups = OnCreate.class)
    private RequestStatus status;

    public @NotBlank(message = "Bus ID is required", groups = OnCreate.class) String getBusId() {
        return busId;
    }

    public void setBusId(@NotBlank(message = "Bus ID is required", groups = OnCreate.class) String busId) {
        this.busId = busId;
    }

    public @NotBlank(message = "Registration is required") String getRegistration() {
        return registration;
    }

    public void setRegistration(@NotBlank(message = "Registration is required") String registration) {
        this.registration = registration;
    }

    public @NotBlank(message = "Route is required") String getRoute() {
        return route;
    }

    public void setRoute(@NotBlank(message = "Route is required") String route) {
        this.route = route;
    }

    public @NotBlank(message = "Driver name is required") String getDriverName() {
        return driverName;
    }

    public void setDriverName(@NotBlank(message = "Driver name is required") String driverName) {
        this.driverName = driverName;
    }

    @Min(value = 1, message = "Capacity must be at least 1")
    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(@Min(value = 1, message = "Capacity must be at least 1") int capacity) {
        this.capacity = capacity;
    }

    public @NotNull(message = "Status is required") RequestStatus getStatus() {
        return status;
    }

    public void setStatus(@NotNull(message = "Status is required") RequestStatus status) {
        this.status = status;
    }
}
