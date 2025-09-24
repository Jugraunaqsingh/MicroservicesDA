package com.fooddelivery.restaurant.event;

public class RestaurantCreatedEvent extends DomainEvent {
    private final String name;
    private final String address;
    private final String phone;
    private final String email;
    
    public RestaurantCreatedEvent(String aggregateId, String name, String address, String phone, String email, String correlationId) {
        super(aggregateId, correlationId);
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }
    
    @Override
    public String getEventType() {
        return "RestaurantCreated";
    }
    
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
}
