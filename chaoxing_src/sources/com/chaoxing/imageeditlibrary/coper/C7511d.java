package com.chaoxing.imageeditlibrary.coper;

import android.graphics.RectF;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import com.chaoxing.imageeditlibrary.coper.CropWindowMoveHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.imageeditlibrary.coper.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C7511d {

    /* renamed from: c */
    public float f23938c;

    /* renamed from: d */
    public float f23939d;

    /* renamed from: e */
    public float f23940e;

    /* renamed from: f */
    public float f23941f;

    /* renamed from: g */
    public float f23942g;

    /* renamed from: h */
    public float f23943h;

    /* renamed from: i */
    public float f23944i;

    /* renamed from: j */
    public float f23945j;

    /* renamed from: a */
    public final RectF f23936a = new RectF();

    /* renamed from: b */
    public final RectF f23937b = new RectF();

    /* renamed from: k */
    public float f23946k = 1.0f;

    /* renamed from: l */
    public float f23947l = 1.0f;

    /* renamed from: m */
    public static boolean m28067m(float f11, float f12, float f13, float f14, float f15) {
        return Math.abs(f11 - f13) <= f15 && Math.abs(f12 - f14) <= f15;
    }

    /* renamed from: o */
    public static boolean m28069o(float f11, float f12, float f13, float f14, float f15, float f16) {
        return Math.abs(f11 - f13) <= f16 && f12 > f14 && f12 < f15;
    }

    /* renamed from: r */
    public void m28083r(int i11, int i12) {
        this.f23944i = i11;
        this.f23945j = i12;
    }

    /* renamed from: s */
    public void m28084s(int i11, int i12) {
        this.f23942g = i11;
        this.f23943h = i12;
    }

    /* renamed from: l */
    public static boolean m28066l(float f11, float f12, float f13, float f14, float f15, float f16) {
        return f11 > f13 && f11 < f15 && f12 > f14 && f12 < f16;
    }

    /* renamed from: n */
    public static boolean m28068n(float f11, float f12, float f13, float f14, float f15, float f16) {
        return f11 > f13 && f11 < f14 && Math.abs(f12 - f15) <= f16;
    }

    /* renamed from: b */
    public float m28071b() {
        return Math.min(this.f23941f, this.f23945j / this.f23947l);
    }

    /* renamed from: c */
    public float m28072c() {
        return Math.min(this.f23940e, this.f23944i / this.f23946k);
    }

    /* renamed from: d */
    public float m28073d() {
        return Math.max(this.f23939d, this.f23943h / this.f23947l);
    }

    /* renamed from: e */
    public float m28074e() {
        return Math.max(this.f23938c, this.f23942g / this.f23946k);
    }

    /* renamed from: f */
    public CropWindowMoveHandler m28075f(float f11, float f12, float f13, CropImageView.CropShape cropShape) {
        CropWindowMoveHandler.Type typeM28076g = cropShape == CropImageView.CropShape.OVAL ? m28076g(f11, f12) : m28078i(f11, f12, f13);
        if (typeM28076g != null) {
            return new CropWindowMoveHandler(typeM28076g, this, f11, f12);
        }
        return null;
    }

    /* renamed from: g */
    public final CropWindowMoveHandler.Type m28076g(float f11, float f12) {
        float fWidth = this.f23936a.width() / 6.0f;
        RectF rectF = this.f23936a;
        float f13 = rectF.left;
        float f14 = f13 + fWidth;
        float f15 = f13 + (fWidth * 5.0f);
        float fHeight = rectF.height() / 6.0f;
        float f16 = this.f23936a.top;
        float f17 = f16 + fHeight;
        float f18 = f16 + (fHeight * 5.0f);
        return f11 < f14 ? f12 < f17 ? CropWindowMoveHandler.Type.TOP_LEFT : f12 < f18 ? CropWindowMoveHandler.Type.LEFT : CropWindowMoveHandler.Type.BOTTOM_LEFT : f11 < f15 ? f12 < f17 ? CropWindowMoveHandler.Type.TOP : f12 < f18 ? CropWindowMoveHandler.Type.CENTER : CropWindowMoveHandler.Type.BOTTOM : f12 < f17 ? CropWindowMoveHandler.Type.TOP_RIGHT : f12 < f18 ? CropWindowMoveHandler.Type.RIGHT : CropWindowMoveHandler.Type.BOTTOM_RIGHT;
    }

    /* renamed from: h */
    public RectF m28077h() {
        this.f23937b.set(this.f23936a);
        return this.f23937b;
    }

    /* renamed from: i */
    public final CropWindowMoveHandler.Type m28078i(float f11, float f12, float f13) {
        RectF rectF = this.f23936a;
        if (m28067m(f11, f12, rectF.left, rectF.top, f13)) {
            return CropWindowMoveHandler.Type.TOP_LEFT;
        }
        RectF rectF2 = this.f23936a;
        if (m28067m(f11, f12, rectF2.right, rectF2.top, f13)) {
            return CropWindowMoveHandler.Type.TOP_RIGHT;
        }
        RectF rectF3 = this.f23936a;
        if (m28067m(f11, f12, rectF3.left, rectF3.bottom, f13)) {
            return CropWindowMoveHandler.Type.BOTTOM_LEFT;
        }
        RectF rectF4 = this.f23936a;
        if (m28067m(f11, f12, rectF4.right, rectF4.bottom, f13)) {
            return CropWindowMoveHandler.Type.BOTTOM_RIGHT;
        }
        RectF rectF5 = this.f23936a;
        if (m28066l(f11, f12, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom) && m28070a()) {
            return CropWindowMoveHandler.Type.CENTER;
        }
        RectF rectF6 = this.f23936a;
        if (m28068n(f11, f12, rectF6.left, rectF6.right, rectF6.top, f13)) {
            return CropWindowMoveHandler.Type.TOP;
        }
        RectF rectF7 = this.f23936a;
        if (m28068n(f11, f12, rectF7.left, rectF7.right, rectF7.bottom, f13)) {
            return CropWindowMoveHandler.Type.BOTTOM;
        }
        RectF rectF8 = this.f23936a;
        if (m28069o(f11, f12, rectF8.left, rectF8.top, rectF8.bottom, f13)) {
            return CropWindowMoveHandler.Type.LEFT;
        }
        RectF rectF9 = this.f23936a;
        if (m28069o(f11, f12, rectF9.right, rectF9.top, rectF9.bottom, f13)) {
            return CropWindowMoveHandler.Type.RIGHT;
        }
        RectF rectF10 = this.f23936a;
        if (!m28066l(f11, f12, rectF10.left, rectF10.top, rectF10.right, rectF10.bottom) || m28070a()) {
            return null;
        }
        return CropWindowMoveHandler.Type.CENTER;
    }

    /* renamed from: j */
    public float m28079j() {
        return this.f23947l;
    }

    /* renamed from: k */
    public float m28080k() {
        return this.f23946k;
    }

    /* renamed from: p */
    public void m28081p(float f11, float f12, float f13, float f14) {
        this.f23940e = f11;
        this.f23941f = f12;
        this.f23946k = f13;
        this.f23947l = f14;
    }

    /* renamed from: q */
    public void m28082q(CropImageOptions cropImageOptions) {
        this.f23938c = cropImageOptions.minCropWindowWidth;
        this.f23939d = cropImageOptions.minCropWindowHeight;
        this.f23942g = cropImageOptions.minCropResultWidth;
        this.f23943h = cropImageOptions.minCropResultHeight;
        this.f23944i = cropImageOptions.maxCropResultWidth;
        this.f23945j = cropImageOptions.maxCropResultHeight;
    }

    /* renamed from: t */
    public void m28085t(RectF rectF) {
        this.f23936a.set(rectF);
    }

    /* renamed from: u */
    public boolean m28086u() {
        return this.f23936a.width() >= 100.0f && this.f23936a.height() >= 100.0f;
    }

    /* renamed from: a */
    public final boolean m28070a() {
        return !m28086u();
    }
}
