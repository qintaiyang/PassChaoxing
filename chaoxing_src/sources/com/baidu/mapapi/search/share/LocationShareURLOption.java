package com.baidu.mapapi.search.share;

import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LocationShareURLOption {
    public LatLng mLocation = null;
    public String mName = null;
    public String mSnippet = null;

    public LocationShareURLOption location(LatLng latLng) {
        this.mLocation = latLng;
        return this;
    }

    public LocationShareURLOption name(String str) {
        this.mName = str;
        return this;
    }

    public LocationShareURLOption snippet(String str) {
        this.mSnippet = str;
        return this;
    }
}
