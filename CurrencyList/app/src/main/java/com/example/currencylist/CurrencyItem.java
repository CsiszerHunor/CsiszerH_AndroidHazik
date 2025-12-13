package com.example.currencylist;

public class CurrencyItem {
    private int flagResId;
    private String code;
    private String name;
    private String buyPrice;
    private String sellPrice;

    public CurrencyItem(int flagResId, String code, String name, String buyPrice, String sellPrice) {
        this.flagResId = flagResId;
        this.code = code;
        this.name = name;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
    }

    public int getFlagResId() { return flagResId; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getBuyPrice() { return buyPrice; }
    public String getSellPrice() { return sellPrice; }
}