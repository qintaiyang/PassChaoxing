package com.baidu.location;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BDAbstractLocationListener {
    public abstract void onReceiveLocation(BDLocation bDLocation);

    public void onReceiveLocString(String str) {
    }

    public void onReceiveVdrLocation(BDLocation bDLocation) {
    }

    public void onConnectHotSpotMessage(String str, int i11) {
    }

    public void onLocDiagnosticMessage(int i11, int i12, String str) {
    }
}
