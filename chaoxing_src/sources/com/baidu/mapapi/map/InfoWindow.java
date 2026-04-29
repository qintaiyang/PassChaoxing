package com.baidu.mapapi.map;

import android.view.View;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class InfoWindow {

    /* renamed from: a */
    String f12737a;

    /* renamed from: b */
    BitmapDescriptor f12738b;

    /* renamed from: c */
    View f12739c;

    /* renamed from: d */
    LatLng f12740d;

    /* renamed from: e */
    OnInfoWindowClickListener f12741e;

    /* renamed from: f */
    InterfaceC4853a f12742f;

    /* renamed from: g */
    int f12743g;

    /* renamed from: h */
    boolean f12744h;

    /* renamed from: i */
    int f12745i;

    /* renamed from: j */
    boolean f12746j;

    /* renamed from: k */
    boolean f12747k;

    /* renamed from: l */
    boolean f12748l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnInfoWindowClickListener {
        void onInfoWindowClick();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.InfoWindow$a */
    public interface InterfaceC4853a {
        /* renamed from: a */
        void mo14304a(InfoWindow infoWindow);

        /* renamed from: b */
        void mo14305b(InfoWindow infoWindow);
    }

    public InfoWindow(View view, LatLng latLng, int i11) {
        this.f12737a = "";
        this.f12744h = false;
        this.f12745i = SysOSUtil.getDensityDpi();
        this.f12746j = false;
        this.f12747k = false;
        this.f12748l = false;
        if (view == null || latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: view and position can not be null");
        }
        this.f12739c = view;
        this.f12740d = latLng;
        this.f12743g = i11;
        this.f12747k = true;
    }

    public BitmapDescriptor getBitmapDescriptor() {
        return this.f12738b;
    }

    public LatLng getPosition() {
        return this.f12740d;
    }

    public String getTag() {
        return this.f12737a;
    }

    public View getView() {
        return this.f12739c;
    }

    public int getYOffset() {
        return this.f12743g;
    }

    public void setBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        InterfaceC4853a interfaceC4853a;
        if (bitmapDescriptor == null || (interfaceC4853a = this.f12742f) == null) {
            return;
        }
        this.f12738b = bitmapDescriptor;
        interfaceC4853a.mo14305b(this);
    }

    public void setPosition(LatLng latLng) {
        InterfaceC4853a interfaceC4853a;
        if (latLng == null || (interfaceC4853a = this.f12742f) == null) {
            return;
        }
        this.f12740d = latLng;
        interfaceC4853a.mo14305b(this);
    }

    public void setTag(String str) {
        this.f12737a = str;
    }

    public void setView(View view) {
        InterfaceC4853a interfaceC4853a;
        if (view == null || (interfaceC4853a = this.f12742f) == null) {
            return;
        }
        this.f12739c = view;
        interfaceC4853a.mo14305b(this);
    }

    public void setYOffset(int i11) {
        InterfaceC4853a interfaceC4853a = this.f12742f;
        if (interfaceC4853a == null) {
            return;
        }
        this.f12743g = i11;
        interfaceC4853a.mo14305b(this);
    }

    public InfoWindow(BitmapDescriptor bitmapDescriptor, LatLng latLng, int i11, OnInfoWindowClickListener onInfoWindowClickListener) {
        this.f12737a = "";
        this.f12744h = false;
        this.f12745i = SysOSUtil.getDensityDpi();
        this.f12746j = false;
        this.f12747k = false;
        this.f12748l = false;
        if (bitmapDescriptor != null && latLng != null) {
            this.f12738b = bitmapDescriptor;
            this.f12740d = latLng;
            this.f12741e = onInfoWindowClickListener;
            this.f12743g = i11;
            this.f12748l = true;
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: bitmapDescriptor and position can not be null");
    }

    public InfoWindow(View view, LatLng latLng, int i11, boolean z11, int i12) {
        this.f12737a = "";
        this.f12744h = false;
        this.f12745i = SysOSUtil.getDensityDpi();
        this.f12746j = false;
        this.f12747k = false;
        this.f12748l = false;
        if (view != null && latLng != null) {
            this.f12739c = view;
            this.f12740d = latLng;
            this.f12743g = i11;
            this.f12744h = z11;
            this.f12745i = i12;
            this.f12747k = true;
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: view and position can not be null");
    }
}
