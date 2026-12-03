package org.skypro.skyshop.discountedProduct;
import org.skypro.skyshop.product.Product;

public class DiscountedProduct extends Product {
    private final int basisPrice;
    private final int percent;

    public DiscountedProduct(String name, int basisPrice, int percent) {
        super(name);
        if (basisPrice < 0){
            throw new IllegalArgumentException("цена должна быть положительной");
        }else {
            this.basisPrice = basisPrice;
        }

        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("процент должен быть в диапазоне от 0 до 100");
        }else { this.percent = percent;}
    }

    @Override
    public int getPrice() {
        return basisPrice - (basisPrice*percent/100);
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
    @Override
    public String toString(){
        return getNameProduct() + "(цена со скидкой) : " + getPrice() + " руб. ("
                + basisPrice + "руб.)" + "(скидка: " + percent + "%)";
    }
}
