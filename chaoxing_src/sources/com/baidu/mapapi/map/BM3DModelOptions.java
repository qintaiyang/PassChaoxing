package com.baidu.mapapi.map;

import android.text.TextUtils;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BM3DModelOptions extends OverlayOptions {

    /* renamed from: a */
    private String f12404a;

    /* renamed from: b */
    private String f12405b;

    /* renamed from: c */
    private LatLng f12406c;

    /* renamed from: f */
    private float f12409f;

    /* renamed from: g */
    private float f12410g;

    /* renamed from: h */
    private float f12411h;

    /* renamed from: i */
    private float f12412i;

    /* renamed from: j */
    private float f12413j;

    /* renamed from: k */
    private float f12414k;

    /* renamed from: p */
    private int f12419p;

    /* renamed from: d */
    private float f12407d = 1.0f;

    /* renamed from: e */
    private boolean f12408e = false;

    /* renamed from: l */
    private boolean f12415l = true;
    public ModelYawAxis yawAxis = ModelYawAxis.Z;

    /* renamed from: m */
    private BM3DModelType f12416m = BM3DModelType.BM3DModelTypeObj;

    /* renamed from: n */
    private boolean f12417n = false;

    /* renamed from: o */
    private int f12418o = 0;

    /* renamed from: q */
    private float f12420q = 1.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum BM3DModelType {
        BM3DModelTypeObj,
        BM3DModelTypeglTF
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ModelYawAxis {
        Z,
        X,
        Y
    }

    public BM3DModelOptions animationIndex(int i11) {
        this.f12419p = i11;
        return this;
    }

    public BM3DModelOptions animationRepeatCount(int i11) {
        this.f12418o = i11;
        return this;
    }

    public BM3DModelOptions animationSpeed(float f11) {
        this.f12420q = f11;
        return this;
    }

    public int getAnimationIndex() {
        return this.f12419p;
    }

    public int getAnimationRepeatCount() {
        return this.f12418o;
    }

    public float getAnimationSpeed() {
        return this.f12420q;
    }

    public BM3DModelType getBM3DModelType() {
        return this.f12416m;
    }

    public String getModelName() {
        return this.f12405b;
    }

    public String getModelPath() {
        return this.f12404a;
    }

    public float getOffsetX() {
        return this.f12412i;
    }

    public float getOffsetY() {
        return this.f12413j;
    }

    public float getOffsetZ() {
        return this.f12414k;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        BM3DModel bM3DModel = new BM3DModel();
        if (TextUtils.isEmpty(this.f12404a)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
        }
        bM3DModel.f12387g = this.f12404a;
        if (TextUtils.isEmpty(this.f12405b)) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mModelName can not be null");
        }
        bM3DModel.f12388h = this.f12405b;
        LatLng latLng = this.f12406c;
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel mPosition can not be null");
        }
        bM3DModel.f12389i = latLng;
        bM3DModel.f12390j = this.f12407d;
        bM3DModel.f12391k = this.f12408e;
        bM3DModel.f12392l = this.f12409f;
        bM3DModel.f12393m = this.f12410g;
        bM3DModel.f12394n = this.f12411h;
        bM3DModel.f12395o = this.f12412i;
        bM3DModel.f12396p = this.f12413j;
        bM3DModel.f12397q = this.f12414k;
        bM3DModel.f12969d = this.f12415l;
        bM3DModel.f12398r = this.f12416m;
        bM3DModel.f12401u = this.f12419p;
        bM3DModel.f12399s = this.f12417n;
        bM3DModel.f12400t = this.f12418o;
        bM3DModel.f12402v = this.f12420q;
        return bM3DModel;
    }

    public LatLng getPosition() {
        return this.f12406c;
    }

    public float getRotateX() {
        return this.f12409f;
    }

    public float getRotateY() {
        return this.f12410g;
    }

    public float getRotateZ() {
        return this.f12411h;
    }

    public float getScale() {
        return this.f12407d;
    }

    public int getYawAxis() {
        return this.yawAxis.ordinal();
    }

    public boolean isSkeletonAnimationEnable() {
        return this.f12417n;
    }

    public boolean isVisible() {
        return this.f12415l;
    }

    public boolean isZoomFixed() {
        return this.f12408e;
    }

    public BM3DModelOptions setBM3DModelType(BM3DModelType bM3DModelType) {
        this.f12416m = bM3DModelType;
        return this;
    }

    public BM3DModelOptions setOffset(float f11, float f12, float f13) {
        this.f12412i = f11;
        this.f12413j = f12;
        this.f12414k = f13;
        return this;
    }

    public BM3DModelOptions setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: BM3DModel position can not be null");
        }
        this.f12406c = latLng;
        return this;
    }

    public BM3DModelOptions setRotate(float f11, float f12, float f13) {
        this.f12409f = f11;
        this.f12410g = f12;
        this.f12411h = f13;
        return this;
    }

    public BM3DModelOptions setScale(float f11) {
        this.f12407d = f11;
        return this;
    }

    public BM3DModelOptions setSkeletonAnimationEnable(boolean z11) {
        this.f12417n = z11;
        return this;
    }

    public BM3DModelOptions setYawAxis(ModelYawAxis modelYawAxis) {
        this.yawAxis = modelYawAxis;
        return this;
    }

    public BM3DModelOptions setZoomFixed(boolean z11) {
        this.f12408e = z11;
        return this;
    }

    public BM3DModelOptions visible(boolean z11) {
        this.f12415l = z11;
        return this;
    }

    public BM3DModelOptions setModelName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f12405b = str;
            return this;
        }
        throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelName can not be null");
    }

    public BM3DModelOptions setModelPath(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f12404a = str;
            return this;
        }
        throw new IllegalArgumentException("BDMapSDKException: BM3DModel modelPath can not be null");
    }
}
