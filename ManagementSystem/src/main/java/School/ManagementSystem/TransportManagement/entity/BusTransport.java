package School.ManagementSystem.TransportManagement.entity;

import School.ManagementSystem.Enums.RequestStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "Bus_transport")
public class BusTransport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bus_ID")
    private String busId;

    @Column(name = "registration")
    private String registration;

    @Column(name = "route_name")
    private String route;

    @Column(name = "driver_name")
    private String driverName;

    @Column(name = "capacity")
    private int capacity;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    public BusTransport(Long id, String busId, String registration, String route, String driverName, int capacity, RequestStatus status) {
        this.id = id;
        this.busId = busId;
        this.registration = registration;
        this.route = route;
        this.driverName = driverName;
        this.capacity = capacity;
        this.status = status;
    }

    public BusTransport(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusId() {
        return busId;
    }

    public void setBusId(String busId) {
        this.busId = busId;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }
}
