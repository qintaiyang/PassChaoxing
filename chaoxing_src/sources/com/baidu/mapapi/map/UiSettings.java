package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4985b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class UiSettings {

    /* renamed from: a */
    private C4985b f13252a;

    public boolean isCompassEnabled() {
        return this.f13252a.m15012k();
    }

    public boolean isOverlookingGesturesEnabled() {
        return this.f13252a.m14932L();
    }

    public boolean isRotateGesturesEnabled() {
        return this.f13252a.m14933M();
    }

    public boolean isScrollGesturesEnabled() {
        return this.f13252a.m14935O();
    }

    public boolean isZoomGesturesEnabled() {
        return this.f13252a.m14937Q();
    }

    public void setCompassEnabled(boolean z11) {
        this.f13252a.m14998f(z11);
    }

    public void setDoubleClickMoveZoomEnable(boolean z11) {
        this.f13252a.m15003h(z11);
    }

    public void setDoubleClickZoomEnabled(boolean z11) {
        this.f13252a.m15006i(z11);
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z11) {
        this.f13252a.m15008j(z11);
    }

    public void setFlingEnable(boolean z11) {
        this.f13252a.m15011k(z11);
    }

    public void setInertialAnimation(boolean z11) {
        this.f13252a.m15019n(z11);
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f13252a.m14957a(latLng);
    }

    public void setOverlookingGesturesEnabled(boolean z11) {
        this.f13252a.m15029s(z11);
    }

    public void setPointGesturesCenter(Point point) {
        this.f13252a.m14978b(point);
    }

    public void setRotateGesturesEnabled(boolean z11) {
        this.f13252a.m15031t(z11);
    }

    public void setScrollGesturesEnabled(boolean z11) {
        this.f13252a.m15037w(z11);
    }

    public void setTwoTouchClickZoomEnabled(boolean z11) {
        this.f13252a.m15041y(z11);
    }

    public void setZoomGesturesEnabled(boolean z11) {
        this.f13252a.m15042z(z11);
    }

    public UiSettings(C4985b c4985b) {
        this.f13252a = c4985b;
    }

    public void setAllGesturesEnabled(boolean z11) {
        setRotateGesturesEnabled(z11);
        setScrollGesturesEnabled(z11);
        setOverlookingGesturesEnabled(z11);
        setZoomGesturesEnabled(z11);
        setDoubleClickZoomEnabled(z11);
        setTwoTouchClickZoomEnabled(z11);
        setDoubleClickMoveZoomEnable(z11);
    }
}
