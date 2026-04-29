package com.chaoxing.mobile.unit;

import com.chaoxing.mobile.INamedInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CityInfo implements INamedInfo {

    /* renamed from: id */
    private String f83865id;
    private String name;

    @Override // com.chaoxing.mobile.INamedInfo
    public String getId() {
        return this.f83865id;
    }

    @Override // com.chaoxing.mobile.INamedInfo
    public String getName() {
        return this.name;
    }

    @Override // com.chaoxing.mobile.INamedInfo
    public void setId(String id2) {
        this.f83865id = id2;
    }

    @Override // com.chaoxing.mobile.INamedInfo
    public void setName(String name) {
        this.name = name;
    }
}
