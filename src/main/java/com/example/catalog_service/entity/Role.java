package com.example.catalog_service.entity;

import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permissions.ORDER_READ,Permissions.ORDER_WRITE, Permissions.ORDER_DELETE)),
    USER(Set.of(Permissions.ORDER_READ));

    private final Set<Permissions> permissionsSet;

    Role(Set<Permissions> permissionsSet) {
        this.permissionsSet = permissionsSet;
    }

    public Set<Permissions> getPermissionsSet(){
        return  permissionsSet;
    }
}
