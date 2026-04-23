package com.risingtide.demo.model.enums;

public enum AccountTypeEnum {
    S("Savings"),C("Checking");

    String typeName;
    AccountTypeEnum(String typeName){
        this.typeName = typeName;
    }

    public String getTypeName(){
        return this.typeName;
    }
}
