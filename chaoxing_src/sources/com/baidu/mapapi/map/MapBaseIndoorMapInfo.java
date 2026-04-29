package com.baidu.mapapi.map;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MapBaseIndoorMapInfo {

    /* renamed from: a */
    String f12751a;

    /* renamed from: b */
    String f12752b;

    /* renamed from: c */
    ArrayList<String> f12753c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SwitchFloorError {
        SWITCH_OK,
        FLOOR_INFO_ERROR,
        FLOOR_OVERLFLOW,
        FOCUSED_ID_ERROR,
        SWITCH_ERROR
    }

    public MapBaseIndoorMapInfo() {
    }

    public MapBaseIndoorMapInfo(String str, String str2, ArrayList<String> arrayList) {
        this.f12751a = str;
        this.f12752b = str2;
        this.f12753c = arrayList;
    }

    public String getCurFloor() {
        return this.f12752b;
    }

    public ArrayList<String> getFloors() {
        return this.f12753c;
    }

    public String getID() {
        return this.f12751a;
    }

    public MapBaseIndoorMapInfo(MapBaseIndoorMapInfo mapBaseIndoorMapInfo) {
        this.f12751a = mapBaseIndoorMapInfo.f12751a;
        this.f12752b = mapBaseIndoorMapInfo.f12752b;
        this.f12753c = mapBaseIndoorMapInfo.f12753c;
    }
}
