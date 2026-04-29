package com.theartofdev.edmodo.cropper;

import android.graphics.RectF;
import com.theartofdev.edmodo.cropper.CropImageView;
import com.theartofdev.edmodo.cropper.CropWindowMoveHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.theartofdev.edmodo.cropper.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30453d {

    /* renamed from: c */
    public float f115965c;

    /* renamed from: d */
    public float f115966d;

    /* renamed from: e */
    public float f115967e;

    /* renamed from: f */
    public float f115968f;

    /* renamed from: g */
    public float f115969g;

    /* renamed from: h */
    public float f115970h;

    /* renamed from: i */
    public float f115971i;

    /* renamed from: j */
    public float f115972j;

    /* renamed from: a */
    public final RectF f115963a = new RectF();

    /* renamed from: b */
    public final RectF f115964b = new RectF();

    /* renamed from: k */
    public float f115973k = 1.0f;

    /* renamed from: l */
    public float f115974l = 1.0f;

    /* renamed from: m */
    public static boolean m123534m(float f11, float f12, float f13, float f14, float f15) {
        return Math.abs(f11 - f13) <= f15 && Math.abs(f12 - f14) <= f15;
    }

    /* renamed from: o */
    public static boolean m123536o(float f11, float f12, float f13, float f14, float f15, float f16) {
        return Math.abs(f11 - f13) <= f16 && f12 > f14 && f12 < f15;
    }

    /* renamed from: r */
    public void m123550r(int i11, int i12) {
        this.f115971i = i11;
        this.f115972j = i12;
    }

    /* renamed from: s */
    public void m123551s(int i11, int i12) {
        this.f115969g = i11;
        this.f115970h = i12;
    }

    /* renamed from: l */
    public static boolean m123533l(float f11, float f12, float f13, float f14, float f15, float f16) {
        return f11 > f13 && f11 < f15 && f12 > f14 && f12 < f16;
    }

    /* renamed from: n */
    public static boolean m123535n(float f11, float f12, float f13, float f14, float f15, float f16) {
        return f11 > f13 && f11 < f14 && Math.abs(f12 - f15) <= f16;
    }

    /* renamed from: b */
    public float m123538b() {
        return Math.min(this.f115968f, this.f115972j / this.f115974l);
    }

    /* renamed from: c */
    public float m123539c() {
        return Math.min(this.f115967e, this.f115971i / this.f115973k);
    }

    /* renamed from: d */
    public float m123540d() {
        return Math.max(this.f115966d, this.f115970h / this.f115974l);
    }

    /* renamed from: e */
    public float m123541e() {
        return Math.max(this.f115965c, this.f115969g / this.f115973k);
    }

    /* renamed from: f */
    public CropWindowMoveHandler m123542f(float f11, float f12, float f13, CropImageView.CropShape cropShape) {
        CropWindowMoveHandler.Type typeM123543g = cropShape == CropImageView.CropShape.OVAL ? m123543g(f11, f12) : m123545i(f11, f12, f13);
        if (typeM123543g != null) {
            return new CropWindowMoveHandler(typeM123543g, this, f11, f12);
        }
        return null;
    }

    /* renamed from: g */
    public final CropWindowMoveHandler.Type m123543g(float f11, float f12) {
        float fWidth = this.f115963a.width() / 6.0f;
        RectF rectF = this.f115963a;
        float f13 = rectF.left;
        float f14 = f13 + fWidth;
        float f15 = f13 + (fWidth * 5.0f);
        float fHeight = rectF.height() / 6.0f;
        float f16 = this.f115963a.top;
        float f17 = f16 + fHeight;
        float f18 = f16 + (fHeight * 5.0f);
        return f11 < f14 ? f12 < f17 ? CropWindowMoveHandler.Type.TOP_LEFT : f12 < f18 ? CropWindowMoveHandler.Type.LEFT : CropWindowMoveHandler.Type.BOTTOM_LEFT : f11 < f15 ? f12 < f17 ? CropWindowMoveHandler.Type.TOP : f12 < f18 ? CropWindowMoveHandler.Type.CENTER : CropWindowMoveHandler.Type.BOTTOM : f12 < f17 ? CropWindowMoveHandler.Type.TOP_RIGHT : f12 < f18 ? CropWindowMoveHandler.Type.RIGHT : CropWindowMoveHandler.Type.BOTTOM_RIGHT;
    }

    /* renamed from: h */
    public RectF m123544h() {
        this.f115964b.set(this.f115963a);
        return this.f115964b;
    }

    /* renamed from: i */
    public final CropWindowMoveHandler.Type m123545i(float f11, float f12, float f13) {
        RectF rectF = this.f115963a;
        if (m123534m(f11, f12, rectF.left, rectF.top, f13)) {
            return CropWindowMoveHandler.Type.TOP_LEFT;
        }
        RectF rectF2 = this.f115963a;
        if (m123534m(f11, f12, rectF2.right, rectF2.top, f13)) {
            return CropWindowMoveHandler.Type.TOP_RIGHT;
        }
        RectF rectF3 = this.f115963a;
        if (m123534m(f11, f12, rectF3.left, rectF3.bottom, f13)) {
            return CropWindowMoveHandler.Type.BOTTOM_LEFT;
        }
        RectF rectF4 = this.f115963a;
        if (m123534m(f11, f12, rectF4.right, rectF4.bottom, f13)) {
            return CropWindowMoveHandler.Type.BOTTOM_RIGHT;
        }
        RectF rectF5 = this.f115963a;
        if (m123533l(f11, f12, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom) && m123537a()) {
            return CropWindowMoveHandler.Type.CENTER;
        }
        RectF rectF6 = this.f115963a;
        if (m123535n(f11, f12, rectF6.left, rectF6.right, rectF6.top, f13)) {
            return CropWindowMoveHandler.Type.TOP;
        }
        RectF rectF7 = this.f115963a;
        if (m123535n(f11, f12, rectF7.left, rectF7.right, rectF7.bottom, f13)) {
            return CropWindowMoveHandler.Type.BOTTOM;
        }
        RectF rectF8 = this.f115963a;
        if (m123536o(f11, f12, rectF8.left, rectF8.top, rectF8.bottom, f13)) {
            return CropWindowMoveHandler.Type.LEFT;
        }
        RectF rectF9 = this.f115963a;
        if (m123536o(f11, f12, rectF9.right, rectF9.top, rectF9.bottom, f13)) {
            return CropWindowMoveHandler.Type.RIGHT;
        }
        RectF rectF10 = this.f115963a;
        if (!m123533l(f11, f12, rectF10.left, rectF10.top, rectF10.right, rectF10.bottom) || m123537a()) {
            return null;
        }
        return CropWindowMoveHandler.Type.CENTER;
    }

    /* renamed from: j */
    public float m123546j() {
        return this.f115974l;
    }

    /* renamed from: k */
    public float m123547k() {
        return this.f115973k;
    }

    /* renamed from: p */
    public void m123548p(float f11, float f12, float f13, float f14) {
        this.f115967e = f11;
        this.f115968f = f12;
        this.f115973k = f13;
        this.f115974l = f14;
    }

    /* renamed from: q */
    public void m123549q(CropImageOptions cropImageOptions) {
        this.f115965c = cropImageOptions.minCropWindowWidth;
        this.f115966d = cropImageOptions.minCropWindowHeight;
        this.f115969g = cropImageOptions.minCropResultWidth;
        this.f115970h = cropImageOptions.minCropResultHeight;
        this.f115971i = cropImageOptions.maxCropResultWidth;
        this.f115972j = cropImageOptions.maxCropResultHeight;
    }

    /* renamed from: t */
    public void m123552t(RectF rectF) {
        this.f115963a.set(rectF);
    }

    /* renamed from: u */
    public boolean m123553u() {
        return this.f115963a.width() >= 100.0f && this.f115963a.height() >= 100.0f;
    }

    /* renamed from: a */
    public final boolean m123537a() {
        return !m123553u();
    }
}
