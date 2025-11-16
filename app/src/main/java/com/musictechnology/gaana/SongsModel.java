package com.musictechnology.gaana;

public class SongsModel {
    String name;
    int icon_String;

    public SongsModel(String name,int soong) {
        this.name = name;
        icon_String=soong;
    }

    public String getName() {
        return name;
    }

    public int getIcon_String() {
        return icon_String;
    }

    public void setIcon_String(int icon_String) {
        this.icon_String = icon_String;
    }
}
