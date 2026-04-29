package com.baidu.mapapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.Bm3DModel;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.C5147b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BM3DModel extends Overlay {

    /* renamed from: g */
    String f12387g;

    /* renamed from: h */
    String f12388h;

    /* renamed from: i */
    LatLng f12389i;

    /* renamed from: l */
    float f12392l;

    /* renamed from: m */
    float f12393m;

    /* renamed from: n */
    float f12394n;

    /* renamed from: o */
    float f12395o;

    /* renamed from: p */
    float f12396p;

    /* renamed from: q */
    float f12397q;

    /* renamed from: s */
    boolean f12399s;

    /* renamed from: t */
    int f12400t;

    /* renamed from: u */
    int f12401u;

    /* renamed from: v */
    float f12402v;

    /* renamed from: w */
    private Bm3DModel f12403w;

    /* renamed from: j */
    float f12390j = 1.0f;

    /* renamed from: k */
    boolean f12391k = false;

    /* renamed from: r */
    BM3DModelOptions.BM3DModelType f12398r = BM3DModelOptions.BM3DModelType.BM3DModelTypeObj;

    public int getAnimationIndex() {
        return this.f12401u;
    }

    public int getAnimationRepeatCount() {
        return this.f12400t;
    }

    public float getAnimationSpeed() {
        return this.f12402v;
    }

    public BM3DModelOptions.BM3DModelType getBM3DModelType() {
        return this.f12398r;
    }

    public String getModelName() {
        return this.f12388h;
    }

    public String getModelPath() {
        return this.f12387g;
    }

    public float getOffsetX() {
        return this.f12395o;
    }

    public float getOffsetY() {
        return this.f12396p;
    }

    public float getOffsetZ() {
        return this.f12397q;
    }

    public LatLng getPosition() {
        return this.f12389i;
    }

    public float getRotateX() {
        return this.f12392l;
    }

    public float getRotateY() {
        return this.f12393m;
    }

    public float getRotateZ() {
        return this.f12394n;
    }

    public float getScale() {
        return this.f12390j;
    }

    public boolean isSkeletonAnimationEnable() {
        return this.f12399s;
    }

    public boolean isZoomFixed() {
        return this.f12391k;
    }

    public void setAnimationIndex(int i11) {
        this.f12401u = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16047d(i11);
        this.f12971f.m16146b();
    }

    public void setAnimationRepeatCount(int i11) {
        this.f12400t = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16049e(i11);
        this.f12971f.m16146b();
    }

    public void setAnimationSpeed(float f11) {
        this.f12402v = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16044b(f11);
        this.f12971f.m16146b();
    }

    public void setBM3DModelType(BM3DModelOptions.BM3DModelType bM3DModelType) {
        this.f12398r = bM3DModelType;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16042a(this.f12387g, this.f12388h, this.f12398r.ordinal());
        this.f12971f.m16146b();
    }

    public void setOffset(float f11, float f12, float f13) {
        this.f12395o = f11;
        this.f12396p = f12;
        this.f12397q = f13;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16039a(this.f12395o, this.f12396p, this.f12397q);
        this.f12971f.m16146b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel position can not be null");
        }
        this.f12389i = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
        } else {
            if (this.f12403w == null || this.f12971f == null) {
                return;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12389i);
            this.f12403w.m16041a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f12971f.m16146b();
        }
    }

    public void setRotate(float f11, float f12, float f13) {
        this.f12392l = f11;
        this.f12393m = f12;
        this.f12394n = f13;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16040a(this.f12392l, this.f12393m, this.f12394n);
        this.f12971f.m16146b();
    }

    public void setScale(float f11) {
        this.f12390j = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16045c(this.f12390j);
        this.f12971f.m16146b();
    }

    public void setSkeletonAnimationEnable(boolean z11) {
        this.f12399s = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16046c(this.f12399s);
        this.f12971f.m16146b();
    }

    public void setZoomFixed(boolean z11) {
        this.f12391k = z11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo14302c(this);
            return;
        }
        Bm3DModel bm3DModel = this.f12403w;
        if (bm3DModel == null || this.f12971f == null) {
            return;
        }
        bm3DModel.m16048d(!this.f12391k);
        this.f12971f.m16146b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        Bm3DModel bm3DModel = new Bm3DModel();
        this.f12403w = bm3DModel;
        bm3DModel.m16038a(this);
        setDrawItem(this.f12403w);
        super.toDrawItem();
        this.f12403w.m16042a(this.f12387g, this.f12388h, this.f12398r.ordinal());
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f12389i);
        this.f12403w.m16041a(new C5147b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        this.f12403w.m16048d(!this.f12391k);
        this.f12403w.m16045c(this.f12390j);
        this.f12403w.m16040a(this.f12392l, this.f12393m, this.f12394n);
        this.f12403w.m16039a(this.f12395o, this.f12396p, this.f12397q);
        this.f12403w.m16046c(this.f12399s);
        this.f12403w.m16044b(this.f12402v);
        this.f12403w.m16049e(this.f12400t);
        this.f12403w.m16047d(this.f12401u);
        return this.f12403w;
    }

    public BM3DModel() {
        this.type = EnumC4987d.BM3DModel;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* renamed from: a */
    public Bundle mo14229a(Bundle bundle) {
        super.mo14229a(bundle);
        if (!TextUtils.isEmpty(this.f12387g)) {
            bundle.putString("modelPath", this.f12387g);
            if (!TextUtils.isEmpty(this.f12388h)) {
                bundle.putString("modelName", this.f12388h);
                LatLng latLng = this.f12389i;
                if (latLng != null) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
                    bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                    bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
                    bundle.putInt("modelType", this.f12398r.ordinal());
                    bundle.putFloat("scale", this.f12390j);
                    bundle.putInt("zoomFixed", this.f12391k ? 1 : 0);
                    bundle.putFloat("rotateX", this.f12392l);
                    bundle.putFloat("rotateY", this.f12393m);
                    bundle.putFloat("rotateZ", this.f12394n);
                    bundle.putFloat("offsetX", this.f12395o);
                    bundle.putFloat("offsetY", this.f12396p);
                    bundle.putFloat("offsetZ", this.f12397q);
                    bundle.putInt("animationIndex", this.f12401u);
                    bundle.putBoolean("animationIsEnable", this.f12399s);
                    bundle.putInt("animationRepeatCount", this.f12400t);
                    bundle.putFloat("animationSpeed", this.f12402v);
                    return bundle;
                }
                throw new IllegalArgumentException("BDMapSDKException: BM3DModel mPosition can not be null");
            }
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mModelName can not be null");
        }
        throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
    }

    public void setModelName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f12388h = str;
            if (OverlayUtil.isOverlayUpgrade()) {
                Bm3DModel bm3DModel = this.f12403w;
                if (bm3DModel != null && this.f12971f != null) {
                    bm3DModel.m16042a(this.f12387g, this.f12388h, this.f12398r.ordinal());
                    this.f12971f.m16146b();
                    return;
                }
                return;
            }
            this.listener.mo14302c(this);
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelName can not be null");
    }

    public void setModelPath(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f12387g = str;
            if (OverlayUtil.isOverlayUpgrade()) {
                Bm3DModel bm3DModel = this.f12403w;
                if (bm3DModel != null && this.f12971f != null) {
                    bm3DModel.m16042a(this.f12387g, this.f12388h, this.f12398r.ordinal());
                    this.f12971f.m16146b();
                    return;
                }
                return;
            }
            this.listener.mo14302c(this);
            return;
        }
        throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
    }
}
