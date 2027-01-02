package model;

public enum Currency {

    XAF, USD, EUR, NGN;

    public int getDecimales() {
        return this == XAF ? 0 : 2;
    }
}
