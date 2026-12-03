package org.skypro.skyshop.product;

import org.skypro.skyshop.searchable.Searchable;

import java.io.IOException;

public abstract class Product extends IOException implements Searchable{
    private final String name;

    public Product(String name) {
        if(name == null || name.isBlank()){
           throw new IllegalArgumentException("Имя не может быть null");
        }else {
            this.name = name;
        }

    }

    private void nameProductVerification(){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException();
        }
    }

    public String getNameProduct() {
        return name;
    }
    public abstract int getPrice();
    public abstract boolean isSpecial();

    @Override
    public String searchTerm() {
        return getName();
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public String getName() {
        return getNameProduct();
    }
}
