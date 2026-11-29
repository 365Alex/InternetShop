package org.skypro.skyshop.simpleProduct;

import org.skypro.skyshop.product.Product;

public class SimpleProduct extends Product {
    private int price;

    public SimpleProduct(String name, int price) {
        super(name);
        if (price > 0) {
            this.price = price;
        }else {
            throw new IllegalArgumentException("цена должна быть положительной и больше ноля");
        }
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean isSpecial() {
        return false;
    }
    @Override
    public String toString(){
        return getNameProduct() + " : " + getPrice() + " руб.";
    }

}
