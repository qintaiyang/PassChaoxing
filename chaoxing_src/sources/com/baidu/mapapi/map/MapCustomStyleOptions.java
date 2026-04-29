package com.baidu.mapapi.map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MapCustomStyleOptions {

    /* renamed from: a */
    private String f12755a;

    /* renamed from: b */
    private String f12756b;

    public MapCustomStyleOptions customStyleId(String str) {
        this.f12756b = str;
        return this;
    }

    public String getCustomMapStyleId() {
        return this.f12756b;
    }

    public String getLocalCustomStyleFilePath() {
        return this.f12755a;
    }

    public MapCustomStyleOptions localCustomStylePath(String str) {
        this.f12755a = str;
        return this;
    }
}
