package com.chaoxing.imageeditlibrary.coper;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class CropWindowMoveHandler {

    /* renamed from: g */
    public static final Matrix f23907g = new Matrix();

    /* renamed from: a */
    public final float f23908a;

    /* renamed from: b */
    public final float f23909b;

    /* renamed from: c */
    public final float f23910c;

    /* renamed from: d */
    public final float f23911d;

    /* renamed from: e */
    public final Type f23912e;

    /* renamed from: f */
    public final PointF f23913f = new PointF();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        CENTER
    }

    /* renamed from: k */
    public static float m28019k(float f11, float f12, float f13, float f14) {
        return (f13 - f11) / (f14 - f12);
    }

    /* renamed from: a */
    public final void m28020a(RectF rectF, float f11, RectF rectF2, int i11, float f12, float f13, boolean z11, boolean z12) {
        float f14 = i11;
        if (f11 > f14) {
            f11 = ((f11 - f14) / 1.05f) + f14;
            this.f23913f.y -= (f11 - f14) / 1.1f;
        }
        float f15 = rectF2.bottom;
        if (f11 > f15) {
            this.f23913f.y -= (f11 - f15) / 2.0f;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        float f16 = rectF.top;
        float f17 = f11 - f16;
        float f18 = this.f23909b;
        if (f17 < f18) {
            f11 = f16 + f18;
        }
        float f19 = f11 - f16;
        float f21 = this.f23911d;
        if (f19 > f21) {
            f11 = f16 + f21;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        if (f13 > 0.0f) {
            float f22 = (f11 - f16) * f13;
            float f23 = this.f23908a;
            if (f22 < f23) {
                f11 = Math.min(f15, f16 + (f23 / f13));
                f22 = (f11 - rectF.top) * f13;
            }
            float f24 = this.f23910c;
            if (f22 > f24) {
                f11 = Math.min(rectF2.bottom, rectF.top + (f24 / f13));
                f22 = (f11 - rectF.top) * f13;
            }
            if (z11 && z12) {
                f11 = Math.min(f11, Math.min(rectF2.bottom, rectF.top + (rectF2.width() / f13)));
            } else {
                if (z11) {
                    float f25 = rectF.right;
                    float f26 = f25 - f22;
                    float f27 = rectF2.left;
                    if (f26 < f27) {
                        f11 = Math.min(rectF2.bottom, rectF.top + ((f25 - f27) / f13));
                        f22 = (f11 - rectF.top) * f13;
                    }
                }
                if (z12) {
                    float f28 = rectF.left;
                    float f29 = f22 + f28;
                    float f31 = rectF2.right;
                    if (f29 > f31) {
                        f11 = Math.min(f11, Math.min(rectF2.bottom, rectF.top + ((f31 - f28) / f13)));
                    }
                }
            }
        }
        rectF.bottom = f11;
    }

    /* renamed from: c */
    public final void m28022c(RectF rectF, float f11, RectF rectF2, float f12, float f13, boolean z11, boolean z12) {
        if (f11 < 0.0f) {
            f11 /= 1.05f;
            this.f23913f.x -= f11 / 1.1f;
        }
        float f14 = rectF2.left;
        if (f11 < f14) {
            this.f23913f.x -= (f11 - f14) / 2.0f;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        float f15 = rectF.right;
        float f16 = f15 - f11;
        float f17 = this.f23908a;
        if (f16 < f17) {
            f11 = f15 - f17;
        }
        float f18 = f15 - f11;
        float f19 = this.f23910c;
        if (f18 > f19) {
            f11 = f15 - f19;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        if (f13 > 0.0f) {
            float f21 = (f15 - f11) / f13;
            float f22 = this.f23909b;
            if (f21 < f22) {
                f11 = Math.max(f14, f15 - (f22 * f13));
                f21 = (rectF.right - f11) / f13;
            }
            float f23 = this.f23911d;
            if (f21 > f23) {
                f11 = Math.max(rectF2.left, rectF.right - (f23 * f13));
                f21 = (rectF.right - f11) / f13;
            }
            if (z11 && z12) {
                f11 = Math.max(f11, Math.max(rectF2.left, rectF.right - (rectF2.height() * f13)));
            } else {
                if (z11) {
                    float f24 = rectF.bottom;
                    float f25 = f24 - f21;
                    float f26 = rectF2.top;
                    if (f25 < f26) {
                        f11 = Math.max(rectF2.left, rectF.right - ((f24 - f26) * f13));
                        f21 = (rectF.right - f11) / f13;
                    }
                }
                if (z12) {
                    float f27 = rectF.top;
                    float f28 = f21 + f27;
                    float f29 = rectF2.bottom;
                    if (f28 > f29) {
                        f11 = Math.max(f11, Math.max(rectF2.left, rectF.right - ((f29 - f27) * f13)));
                    }
                }
            }
        }
        rectF.left = f11;
    }

    /* renamed from: f */
    public final void m28025f(RectF rectF, float f11, RectF rectF2, int i11, float f12, float f13, boolean z11, boolean z12) {
        float f14 = i11;
        if (f11 > f14) {
            f11 = ((f11 - f14) / 1.05f) + f14;
            this.f23913f.x -= (f11 - f14) / 1.1f;
        }
        float f15 = rectF2.right;
        if (f11 > f15) {
            this.f23913f.x -= (f11 - f15) / 2.0f;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        float f16 = rectF.left;
        float f17 = f11 - f16;
        float f18 = this.f23908a;
        if (f17 < f18) {
            f11 = f16 + f18;
        }
        float f19 = f11 - f16;
        float f21 = this.f23910c;
        if (f19 > f21) {
            f11 = f16 + f21;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        if (f13 > 0.0f) {
            float f22 = (f11 - f16) / f13;
            float f23 = this.f23909b;
            if (f22 < f23) {
                f11 = Math.min(f15, f16 + (f23 * f13));
                f22 = (f11 - rectF.left) / f13;
            }
            float f24 = this.f23911d;
            if (f22 > f24) {
                f11 = Math.min(rectF2.right, rectF.left + (f24 * f13));
                f22 = (f11 - rectF.left) / f13;
            }
            if (z11 && z12) {
                f11 = Math.min(f11, Math.min(rectF2.right, rectF.left + (rectF2.height() * f13)));
            } else {
                if (z11) {
                    float f25 = rectF.bottom;
                    float f26 = f25 - f22;
                    float f27 = rectF2.top;
                    if (f26 < f27) {
                        f11 = Math.min(rectF2.right, rectF.left + ((f25 - f27) * f13));
                        f22 = (f11 - rectF.left) / f13;
                    }
                }
                if (z12) {
                    float f28 = rectF.top;
                    float f29 = f22 + f28;
                    float f31 = rectF2.bottom;
                    if (f29 > f31) {
                        f11 = Math.min(f11, Math.min(rectF2.right, rectF.left + ((f31 - f28) * f13)));
                    }
                }
            }
        }
        rectF.right = f11;
    }

    /* renamed from: h */
    public final void m28027h(RectF rectF, float f11, RectF rectF2, float f12, float f13, boolean z11, boolean z12) {
        if (f11 < 0.0f) {
            f11 /= 1.05f;
            this.f23913f.y -= f11 / 1.1f;
        }
        float f14 = rectF2.top;
        if (f11 < f14) {
            this.f23913f.y -= (f11 - f14) / 2.0f;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        float f15 = rectF.bottom;
        float f16 = f15 - f11;
        float f17 = this.f23909b;
        if (f16 < f17) {
            f11 = f15 - f17;
        }
        float f18 = f15 - f11;
        float f19 = this.f23911d;
        if (f18 > f19) {
            f11 = f15 - f19;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        if (f13 > 0.0f) {
            float f21 = (f15 - f11) * f13;
            float f22 = this.f23908a;
            if (f21 < f22) {
                f11 = Math.max(f14, f15 - (f22 / f13));
                f21 = (rectF.bottom - f11) * f13;
            }
            float f23 = this.f23910c;
            if (f21 > f23) {
                f11 = Math.max(rectF2.top, rectF.bottom - (f23 / f13));
                f21 = (rectF.bottom - f11) * f13;
            }
            if (z11 && z12) {
                f11 = Math.max(f11, Math.max(rectF2.top, rectF.bottom - (rectF2.width() / f13)));
            } else {
                if (z11) {
                    float f24 = rectF.right;
                    float f25 = f24 - f21;
                    float f26 = rectF2.left;
                    if (f25 < f26) {
                        f11 = Math.max(rectF2.top, rectF.bottom - ((f24 - f26) / f13));
                        f21 = (rectF.bottom - f11) * f13;
                    }
                }
                if (z12) {
                    float f27 = rectF.left;
                    float f28 = f21 + f27;
                    float f29 = rectF2.right;
                    if (f28 > f29) {
                        f11 = Math.max(f11, Math.max(rectF2.top, rectF.bottom - ((f29 - f27) / f13)));
                    }
                }
            }
        }
        rectF.top = f11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropWindowMoveHandler$a */
    public static /* synthetic */ class C7507a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23914a;

        static {
            int[] iArr = new int[Type.values().length];
            f23914a = iArr;
            try {
                iArr[Type.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23914a[Type.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23914a[Type.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23914a[Type.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23914a[Type.LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23914a[Type.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23914a[Type.RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23914a[Type.BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23914a[Type.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: b */
    public final void m28021b(RectF rectF, float f11) {
        rectF.bottom = rectF.top + (rectF.width() / f11);
    }

    /* renamed from: d */
    public final void m28023d(RectF rectF, float f11) {
        rectF.left = rectF.right - (rectF.height() * f11);
    }

    /* renamed from: g */
    public final void m28026g(RectF rectF, float f11) {
        rectF.right = rectF.left + (rectF.height() * f11);
    }

    /* renamed from: j */
    public final void m28029j(RectF rectF, float f11) {
        rectF.top = rectF.bottom - (rectF.width() / f11);
    }

    /* renamed from: l */
    public final void m28030l(RectF rectF, float f11, float f12) {
        float fCenterY;
        float f13;
        float f14;
        float fCenterX = 0.0f;
        switch (C7507a.f23914a[this.f23912e.ordinal()]) {
            case 1:
                fCenterX = rectF.left - f11;
                fCenterY = rectF.top;
                f14 = fCenterY - f12;
                break;
            case 2:
                fCenterX = rectF.right - f11;
                fCenterY = rectF.top;
                f14 = fCenterY - f12;
                break;
            case 3:
                fCenterX = rectF.left - f11;
                fCenterY = rectF.bottom;
                f14 = fCenterY - f12;
                break;
            case 4:
                fCenterX = rectF.right - f11;
                fCenterY = rectF.bottom;
                f14 = fCenterY - f12;
                break;
            case 5:
                f13 = rectF.left;
                fCenterX = f13 - f11;
                f14 = 0.0f;
                break;
            case 6:
                fCenterY = rectF.top;
                f14 = fCenterY - f12;
                break;
            case 7:
                f13 = rectF.right;
                fCenterX = f13 - f11;
                f14 = 0.0f;
                break;
            case 8:
                fCenterY = rectF.bottom;
                f14 = fCenterY - f12;
                break;
            case 9:
                fCenterX = rectF.centerX() - f11;
                fCenterY = rectF.centerY();
                f14 = fCenterY - f12;
                break;
            default:
                f14 = 0.0f;
                break;
        }
        PointF pointF = this.f23913f;
        pointF.x = fCenterX;
        pointF.y = f14;
    }

    /* renamed from: m */
    public void m28031m(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13, boolean z11, float f14) {
        PointF pointF = this.f23913f;
        float f15 = pointF.x + f11;
        float f16 = f12 + pointF.y;
        if (this.f23912e == Type.CENTER) {
            m28032n(rectF, f15, f16, rectF2, i11, i12, f13);
        } else if (z11) {
            m28033o(rectF, f15, f16, rectF2, i11, i12, f13, f14);
        } else {
            m28034p(rectF, f15, f16, rectF2, i11, i12, f13);
        }
    }

    /* renamed from: o */
    public final void m28033o(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13, float f14) {
        switch (C7507a.f23914a[this.f23912e.ordinal()]) {
            case 1:
                if (m28019k(f11, f12, rectF.right, rectF.bottom) >= f14) {
                    m28022c(rectF, f11, rectF2, f13, f14, true, false);
                    m28029j(rectF, f14);
                    break;
                } else {
                    m28027h(rectF, f12, rectF2, f13, f14, true, false);
                    m28023d(rectF, f14);
                    break;
                }
            case 2:
                if (m28019k(rectF.left, f12, f11, rectF.bottom) >= f14) {
                    m28025f(rectF, f11, rectF2, i11, f13, f14, true, false);
                    m28029j(rectF, f14);
                    break;
                } else {
                    m28027h(rectF, f12, rectF2, f13, f14, false, true);
                    m28026g(rectF, f14);
                    break;
                }
            case 3:
                if (m28019k(f11, rectF.top, rectF.right, f12) >= f14) {
                    m28022c(rectF, f11, rectF2, f13, f14, false, true);
                    m28021b(rectF, f14);
                    break;
                } else {
                    m28020a(rectF, f12, rectF2, i12, f13, f14, true, false);
                    m28023d(rectF, f14);
                    break;
                }
            case 4:
                if (m28019k(rectF.left, rectF.top, f11, f12) >= f14) {
                    m28025f(rectF, f11, rectF2, i11, f13, f14, false, true);
                    m28021b(rectF, f14);
                    break;
                } else {
                    m28020a(rectF, f12, rectF2, i12, f13, f14, false, true);
                    m28026g(rectF, f14);
                    break;
                }
            case 5:
                m28022c(rectF, f11, rectF2, f13, f14, true, true);
                m28028i(rectF, rectF2, f14);
                break;
            case 6:
                m28027h(rectF, f12, rectF2, f13, f14, true, true);
                m28024e(rectF, rectF2, f14);
                break;
            case 7:
                m28025f(rectF, f11, rectF2, i11, f13, f14, true, true);
                m28028i(rectF, rectF2, f14);
                break;
            case 8:
                m28020a(rectF, f12, rectF2, i12, f13, f14, true, true);
                m28024e(rectF, rectF2, f14);
                break;
        }
    }

    /* renamed from: p */
    public final void m28034p(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13) {
        switch (C7507a.f23914a[this.f23912e.ordinal()]) {
            case 1:
                m28027h(rectF, f12, rectF2, f13, 0.0f, false, false);
                m28022c(rectF, f11, rectF2, f13, 0.0f, false, false);
                break;
            case 2:
                m28027h(rectF, f12, rectF2, f13, 0.0f, false, false);
                m28025f(rectF, f11, rectF2, i11, f13, 0.0f, false, false);
                break;
            case 3:
                m28020a(rectF, f12, rectF2, i12, f13, 0.0f, false, false);
                m28022c(rectF, f11, rectF2, f13, 0.0f, false, false);
                break;
            case 4:
                m28020a(rectF, f12, rectF2, i12, f13, 0.0f, false, false);
                m28025f(rectF, f11, rectF2, i11, f13, 0.0f, false, false);
                break;
            case 5:
                m28022c(rectF, f11, rectF2, f13, 0.0f, false, false);
                break;
            case 6:
                m28027h(rectF, f12, rectF2, f13, 0.0f, false, false);
                break;
            case 7:
                m28025f(rectF, f11, rectF2, i11, f13, 0.0f, false, false);
                break;
            case 8:
                m28020a(rectF, f12, rectF2, i12, f13, 0.0f, false, false);
                break;
        }
    }

    /* renamed from: q */
    public final void m28035q(RectF rectF, RectF rectF2, float f11) {
        float f12 = rectF.left;
        float f13 = rectF2.left;
        if (f12 < f13 + f11) {
            rectF.offset(f13 - f12, 0.0f);
        }
        float f14 = rectF.top;
        float f15 = rectF2.top;
        if (f14 < f15 + f11) {
            rectF.offset(0.0f, f15 - f14);
        }
        float f16 = rectF.right;
        float f17 = rectF2.right;
        if (f16 > f17 - f11) {
            rectF.offset(f17 - f16, 0.0f);
        }
        float f18 = rectF.bottom;
        float f19 = rectF2.bottom;
        if (f18 > f19 - f11) {
            rectF.offset(0.0f, f19 - f18);
        }
    }

    public CropWindowMoveHandler(Type type, C7511d c7511d, float f11, float f12) {
        this.f23912e = type;
        this.f23908a = c7511d.m28074e();
        this.f23909b = c7511d.m28073d();
        this.f23910c = c7511d.m28072c();
        this.f23911d = c7511d.m28071b();
        m28030l(c7511d.m28077h(), f11, f12);
    }

    /* renamed from: e */
    public final void m28024e(RectF rectF, RectF rectF2, float f11) {
        rectF.inset((rectF.width() - (rectF.height() * f11)) / 2.0f, 0.0f);
        float f12 = rectF.left;
        float f13 = rectF2.left;
        if (f12 < f13) {
            rectF.offset(f13 - f12, 0.0f);
        }
        float f14 = rectF.right;
        float f15 = rectF2.right;
        if (f14 > f15) {
            rectF.offset(f15 - f14, 0.0f);
        }
    }

    /* renamed from: i */
    public final void m28028i(RectF rectF, RectF rectF2, float f11) {
        rectF.inset(0.0f, (rectF.height() - (rectF.width() / f11)) / 2.0f);
        float f12 = rectF.top;
        float f13 = rectF2.top;
        if (f12 < f13) {
            rectF.offset(0.0f, f13 - f12);
        }
        float f14 = rectF.bottom;
        float f15 = rectF2.bottom;
        if (f14 > f15) {
            rectF.offset(0.0f, f15 - f14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m28032n(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13) {
        float fCenterX = f11 - rectF.centerX();
        float fCenterY = f12 - rectF.centerY();
        float f14 = rectF.left;
        if (f14 + fCenterX >= 0.0f) {
            float f15 = rectF.right;
            if (f15 + fCenterX > i11 || f14 + fCenterX < rectF2.left || f15 + fCenterX > rectF2.right) {
                fCenterX /= 1.05f;
                this.f23913f.x -= fCenterX / 2.0f;
            }
        }
        float f16 = rectF.top;
        if (f16 + fCenterY >= 0.0f) {
            float f17 = rectF.bottom;
            if (f17 + fCenterY > i12 || f16 + fCenterY < rectF2.top || f17 + fCenterY > rectF2.bottom) {
                fCenterY /= 1.05f;
                this.f23913f.y -= fCenterY / 2.0f;
            }
        }
        rectF.offset(fCenterX, fCenterY);
        m28035q(rectF, rectF2, f13);
    }
}
