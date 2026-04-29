package com.baidu.mapapi.map.track;

import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.p153z.InterfaceC5010b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TraceOverlay {

    /* renamed from: c */
    List<LatLng> f13346c;

    /* renamed from: d */
    int[] f13347d;

    /* renamed from: g */
    boolean f13350g;

    /* renamed from: h */
    boolean f13351h;

    /* renamed from: i */
    int f13352i;

    /* renamed from: j */
    boolean f13353j;
    public InterfaceC5010b mListener;

    /* renamed from: o */
    BitmapDescriptor f13358o;

    /* renamed from: p */
    BM3DModelOptions f13359p;

    /* renamed from: a */
    int f13344a = -265058817;

    /* renamed from: b */
    int f13345b = 14;

    /* renamed from: e */
    int f13348e = 300;

    /* renamed from: f */
    int f13349f = 0;

    /* renamed from: k */
    boolean f13354k = true;

    /* renamed from: l */
    boolean f13355l = false;

    /* renamed from: m */
    boolean f13356m = true;

    /* renamed from: n */
    boolean f13357n = true;

    /* renamed from: q */
    boolean f13360q = false;

    /* renamed from: r */
    float f13361r = 5.0f;

    /* renamed from: s */
    boolean f13362s = false;

    /* renamed from: t */
    boolean f13363t = false;

    public void pause() {
        this.f13362s = true;
        this.f13363t = true;
        this.mListener.mo15135a(this);
    }

    public void resume() {
        this.f13363t = false;
        this.f13362s = true;
        this.mListener.mo15135a(this);
        this.f13362s = false;
    }

    public void clear() {
        this.mListener.mo15136b(this);
    }

    public int getAnimationDuration() {
        return this.f13349f;
    }

    public int getAnimationTime() {
        return this.f13348e;
    }

    public int getAnimationType() {
        return this.f13352i;
    }

    public float getBloomSpeed() {
        return this.f13361r;
    }

    public int getColor() {
        return this.f13344a;
    }

    public int[] getColors() {
        return this.f13347d;
    }

    public BitmapDescriptor getIcon() {
        return this.f13358o;
    }

    public BM3DModelOptions getIcon3D() {
        return this.f13359p;
    }

    public LatLngBounds getLatLngBounds() {
        List<LatLng> list = this.f13346c;
        if (list == null || list.size() == 0) {
            return null;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(this.f13346c);
        return builder.build();
    }

    public List<LatLng> getPoints() {
        return this.f13346c;
    }

    public int getWidth() {
        return this.f13345b;
    }

    public void icon(BitmapDescriptor bitmapDescriptor) {
        this.f13358o = bitmapDescriptor;
    }

    public void icon3D(BM3DModelOptions bM3DModelOptions) {
        this.f13359p = bM3DModelOptions;
    }

    public boolean isAnimate() {
        return this.f13351h;
    }

    public boolean isDataReduction() {
        return this.f13356m;
    }

    public boolean isDataSmooth() {
        return this.f13357n;
    }

    public boolean isOnPause() {
        return this.f13363t;
    }

    public boolean isPointMove() {
        return this.f13355l;
    }

    public boolean isRotateWhenTrack() {
        return this.f13354k;
    }

    public boolean isStatusChanged() {
        return this.f13362s;
    }

    public boolean isTrackBloom() {
        return this.f13360q;
    }

    public boolean isTrackMove() {
        return this.f13353j;
    }

    public boolean isUseColorArray() {
        return this.f13350g;
    }

    public void remove() {
        this.mListener.mo15137c(this);
    }

    public void setAnimate(boolean z11) {
        this.f13351h = z11;
    }

    public void setAnimationDuration(int i11) {
        this.f13349f = i11;
    }

    public void setAnimationTime(int i11) {
        if (i11 < 300) {
            throw new IllegalArgumentException("BDMapSDKException: Not less than 300 milliseconds");
        }
        this.f13348e = i11;
    }

    public void setBloomSpeed(float f11) {
        this.f13361r = f11;
    }

    public void setColor(int i11) {
        this.f13344a = i11;
    }

    public void setDataReduction(boolean z11) {
        this.f13356m = z11;
    }

    public void setDataSmooth(boolean z11) {
        this.f13357n = z11;
    }

    public void setPointMove(boolean z11) {
        this.f13355l = z11;
    }

    public void setRotateWhenTrack(boolean z11) {
        this.f13354k = z11;
    }

    public void setTraceAnimationType(TraceOptions.TraceAnimateType traceAnimateType) {
        if (traceAnimateType == null) {
            traceAnimateType = TraceOptions.TraceAnimateType.TraceOverlayAnimationEasingCurveLinear;
        }
        this.f13352i = traceAnimateType.ordinal();
    }

    public void setTraceColors(int[] iArr) {
        this.f13347d = iArr;
    }

    public void setTracePoints(List<LatLng> list) {
        this.f13346c = list;
    }

    public void setTrackBloom(boolean z11) {
        this.f13360q = z11;
    }

    public void setTrackMove(boolean z11) {
        this.f13353j = z11;
    }

    public void setWidth(int i11) {
        this.f13345b = i11;
    }

    public void update() {
        this.mListener.mo15135a(this);
    }

    public void useColorArray(boolean z11) {
        this.f13350g = z11;
    }
}
