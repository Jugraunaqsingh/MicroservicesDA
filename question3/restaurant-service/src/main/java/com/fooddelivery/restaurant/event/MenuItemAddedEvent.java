package com.fooddelivery.restaurant.event;

import java.math.BigDecimal;

public class MenuItemAddedEvent extends DomainEvent {
    private final String menuItemId;
    private final String name;
    private final String description;
    private final BigDecimal price;
    private final Integer preparationTime;
    
    public MenuItemAddedEvent(String aggregateId, String menuItemId, String name, String description, 
                             BigDecimal price, Integer preparationTime, String correlationId) {
        super(aggregateId, correlationId);
        this.menuItemId = menuItemId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
    }
    
    @Override
    public String getEventType() {
        return "MenuItemAdded";
    }
    
    public String getMenuItemId() { return menuItemId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public Integer getPreparationTime() { return preparationTime; }
}
