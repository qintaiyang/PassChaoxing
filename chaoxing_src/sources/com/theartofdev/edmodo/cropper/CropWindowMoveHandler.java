package com.theartofdev.edmodo.cropper;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class CropWindowMoveHandler {

    /* renamed from: g */
    public static final Matrix f115932g = new Matrix();

    /* renamed from: a */
    public final float f115933a;

    /* renamed from: b */
    public final float f115934b;

    /* renamed from: c */
    public final float f115935c;

    /* renamed from: d */
    public final float f115936d;

    /* renamed from: e */
    public final Type f115937e;

    /* renamed from: f */
    public final PointF f115938f = new PointF();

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
    public static float m123486k(float f11, float f12, float f13, float f14) {
        return (f13 - f11) / (f14 - f12);
    }

    /* renamed from: a */
    public final void m123487a(RectF rectF, float f11, RectF rectF2, int i11, float f12, float f13, boolean z11, boolean z12) {
        float f14 = i11;
        if (f11 > f14) {
            f11 = ((f11 - f14) / 1.05f) + f14;
            this.f115938f.y -= (f11 - f14) / 1.1f;
        }
        float f15 = rectF2.bottom;
        if (f11 > f15) {
            this.f115938f.y -= (f11 - f15) / 2.0f;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        float f16 = rectF.top;
        float f17 = f11 - f16;
        float f18 = this.f115934b;
        if (f17 < f18) {
            f11 = f16 + f18;
        }
        float f19 = f11 - f16;
        float f21 = this.f115936d;
        if (f19 > f21) {
            f11 = f16 + f21;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        if (f13 > 0.0f) {
            float f22 = (f11 - f16) * f13;
            float f23 = this.f115933a;
            if (f22 < f23) {
                f11 = Math.min(f15, f16 + (f23 / f13));
                f22 = (f11 - rectF.top) * f13;
            }
            float f24 = this.f115935c;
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
    public final void m123489c(RectF rectF, float f11, RectF rectF2, float f12, float f13, boolean z11, boolean z12) {
        if (f11 < 0.0f) {
            f11 /= 1.05f;
            this.f115938f.x -= f11 / 1.1f;
        }
        float f14 = rectF2.left;
        if (f11 < f14) {
            this.f115938f.x -= (f11 - f14) / 2.0f;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        float f15 = rectF.right;
        float f16 = f15 - f11;
        float f17 = this.f115933a;
        if (f16 < f17) {
            f11 = f15 - f17;
        }
        float f18 = f15 - f11;
        float f19 = this.f115935c;
        if (f18 > f19) {
            f11 = f15 - f19;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        if (f13 > 0.0f) {
            float f21 = (f15 - f11) / f13;
            float f22 = this.f115934b;
            if (f21 < f22) {
                f11 = Math.max(f14, f15 - (f22 * f13));
                f21 = (rectF.right - f11) / f13;
            }
            float f23 = this.f115936d;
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
    public final void m123492f(RectF rectF, float f11, RectF rectF2, int i11, float f12, float f13, boolean z11, boolean z12) {
        float f14 = i11;
        if (f11 > f14) {
            f11 = ((f11 - f14) / 1.05f) + f14;
            this.f115938f.x -= (f11 - f14) / 1.1f;
        }
        float f15 = rectF2.right;
        if (f11 > f15) {
            this.f115938f.x -= (f11 - f15) / 2.0f;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        float f16 = rectF.left;
        float f17 = f11 - f16;
        float f18 = this.f115933a;
        if (f17 < f18) {
            f11 = f16 + f18;
        }
        float f19 = f11 - f16;
        float f21 = this.f115935c;
        if (f19 > f21) {
            f11 = f16 + f21;
        }
        if (f15 - f11 < f12) {
            f11 = f15;
        }
        if (f13 > 0.0f) {
            float f22 = (f11 - f16) / f13;
            float f23 = this.f115934b;
            if (f22 < f23) {
                f11 = Math.min(f15, f16 + (f23 * f13));
                f22 = (f11 - rectF.left) / f13;
            }
            float f24 = this.f115936d;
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
    public final void m123494h(RectF rectF, float f11, RectF rectF2, float f12, float f13, boolean z11, boolean z12) {
        if (f11 < 0.0f) {
            f11 /= 1.05f;
            this.f115938f.y -= f11 / 1.1f;
        }
        float f14 = rectF2.top;
        if (f11 < f14) {
            this.f115938f.y -= (f11 - f14) / 2.0f;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        float f15 = rectF.bottom;
        float f16 = f15 - f11;
        float f17 = this.f115934b;
        if (f16 < f17) {
            f11 = f15 - f17;
        }
        float f18 = f15 - f11;
        float f19 = this.f115936d;
        if (f18 > f19) {
            f11 = f15 - f19;
        }
        if (f11 - f14 < f12) {
            f11 = f14;
        }
        if (f13 > 0.0f) {
            float f21 = (f15 - f11) * f13;
            float f22 = this.f115933a;
            if (f21 < f22) {
                f11 = Math.max(f14, f15 - (f22 / f13));
                f21 = (rectF.bottom - f11) * f13;
            }
            float f23 = this.f115935c;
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
    /* renamed from: com.theartofdev.edmodo.cropper.CropWindowMoveHandler$a */
    public static /* synthetic */ class C30448a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f115939a;

        static {
            int[] iArr = new int[Type.values().length];
            f115939a = iArr;
            try {
                iArr[Type.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f115939a[Type.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f115939a[Type.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f115939a[Type.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f115939a[Type.LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f115939a[Type.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f115939a[Type.RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f115939a[Type.BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f115939a[Type.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: b */
    public final void m123488b(RectF rectF, float f11) {
        rectF.bottom = rectF.top + (rectF.width() / f11);
    }

    /* renamed from: d */
    public final void m123490d(RectF rectF, float f11) {
        rectF.left = rectF.right - (rectF.height() * f11);
    }

    /* renamed from: g */
    public final void m123493g(RectF rectF, float f11) {
        rectF.right = rectF.left + (rectF.height() * f11);
    }

    /* renamed from: j */
    public final void m123496j(RectF rectF, float f11) {
        rectF.top = rectF.bottom - (rectF.width() / f11);
    }

    /* renamed from: l */
    public final void m123497l(RectF rectF, float f11, float f12) {
        float fCenterY;
        float f13;
        float f14;
        float fCenterX = 0.0f;
        switch (C30448a.f115939a[this.f115937e.ordinal()]) {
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
        PointF pointF = this.f115938f;
        pointF.x = fCenterX;
        pointF.y = f14;
    }

    /* renamed from: m */
    public void m123498m(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13, boolean z11, float f14) {
        PointF pointF = this.f115938f;
        float f15 = pointF.x + f11;
        float f16 = f12 + pointF.y;
        if (this.f115937e == Type.CENTER) {
            m123499n(rectF, f15, f16, rectF2, i11, i12, f13);
        } else if (z11) {
            m123500o(rectF, f15, f16, rectF2, i11, i12, f13, f14);
        } else {
            m123501p(rectF, f15, f16, rectF2, i11, i12, f13);
        }
    }

    /* renamed from: o */
    public final void m123500o(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13, float f14) {
        switch (C30448a.f115939a[this.f115937e.ordinal()]) {
            case 1:
                if (m123486k(f11, f12, rectF.right, rectF.bottom) >= f14) {
                    m123489c(rectF, f11, rectF2, f13, f14, true, false);
                    m123496j(rectF, f14);
                    break;
                } else {
                    m123494h(rectF, f12, rectF2, f13, f14, true, false);
                    m123490d(rectF, f14);
                    break;
                }
            case 2:
                if (m123486k(rectF.left, f12, f11, rectF.bottom) >= f14) {
                    m123492f(rectF, f11, rectF2, i11, f13, f14, true, false);
                    m123496j(rectF, f14);
                    break;
                } else {
                    m123494h(rectF, f12, rectF2, f13, f14, false, true);
                    m123493g(rectF, f14);
                    break;
                }
            case 3:
                if (m123486k(f11, rectF.top, rectF.right, f12) >= f14) {
                    m123489c(rectF, f11, rectF2, f13, f14, false, true);
                    m123488b(rectF, f14);
                    break;
                } else {
                    m123487a(rectF, f12, rectF2, i12, f13, f14, true, false);
                    m123490d(rectF, f14);
                    break;
                }
            case 4:
                if (m123486k(rectF.left, rectF.top, f11, f12) >= f14) {
                    m123492f(rectF, f11, rectF2, i11, f13, f14, false, true);
                    m123488b(rectF, f14);
                    break;
                } else {
                    m123487a(rectF, f12, rectF2, i12, f13, f14, false, true);
                    m123493g(rectF, f14);
                    break;
                }
            case 5:
                m123489c(rectF, f11, rectF2, f13, f14, true, true);
                m123495i(rectF, rectF2, f14);
                break;
            case 6:
                m123494h(rectF, f12, rectF2, f13, f14, true, true);
                m123491e(rectF, rectF2, f14);
                break;
            case 7:
                m123492f(rectF, f11, rectF2, i11, f13, f14, true, true);
                m123495i(rectF, rectF2, f14);
                break;
            case 8:
                m123487a(rectF, f12, rectF2, i12, f13, f14, true, true);
                m123491e(rectF, rectF2, f14);
                break;
        }
    }

    /* renamed from: p */
    public final void m123501p(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13) {
        switch (C30448a.f115939a[this.f115937e.ordinal()]) {
            case 1:
                m123494h(rectF, f12, rectF2, f13, 0.0f, false, false);
                m123489c(rectF, f11, rectF2, f13, 0.0f, false, false);
                break;
            case 2:
                m123494h(rectF, f12, rectF2, f13, 0.0f, false, false);
                m123492f(rectF, f11, rectF2, i11, f13, 0.0f, false, false);
                break;
            case 3:
                m123487a(rectF, f12, rectF2, i12, f13, 0.0f, false, false);
                m123489c(rectF, f11, rectF2, f13, 0.0f, false, false);
                break;
            case 4:
                m123487a(rectF, f12, rectF2, i12, f13, 0.0f, false, false);
                m123492f(rectF, f11, rectF2, i11, f13, 0.0f, false, false);
                break;
            case 5:
                m123489c(rectF, f11, rectF2, f13, 0.0f, false, false);
                break;
            case 6:
                m123494h(rectF, f12, rectF2, f13, 0.0f, false, false);
                break;
            case 7:
                m123492f(rectF, f11, rectF2, i11, f13, 0.0f, false, false);
                break;
            case 8:
                m123487a(rectF, f12, rectF2, i12, f13, 0.0f, false, false);
                break;
        }
    }

    /* renamed from: q */
    public final void m123502q(RectF rectF, RectF rectF2, float f11) {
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

    public CropWindowMoveHandler(Type type, C30453d c30453d, float f11, float f12) {
        this.f115937e = type;
        this.f115933a = c30453d.m123541e();
        this.f115934b = c30453d.m123540d();
        this.f115935c = c30453d.m123539c();
        this.f115936d = c30453d.m123538b();
        m123497l(c30453d.m123544h(), f11, f12);
    }

    /* renamed from: e */
    public final void m123491e(RectF rectF, RectF rectF2, float f11) {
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
    public final void m123495i(RectF rectF, RectF rectF2, float f11) {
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
    public final void m123499n(RectF rectF, float f11, float f12, RectF rectF2, int i11, int i12, float f13) {
        float fCenterX = f11 - rectF.centerX();
        float fCenterY = f12 - rectF.centerY();
        float f14 = rectF.left;
        if (f14 + fCenterX >= 0.0f) {
            float f15 = rectF.right;
            if (f15 + fCenterX > i11 || f14 + fCenterX < rectF2.left || f15 + fCenterX > rectF2.right) {
                fCenterX /= 1.05f;
                this.f115938f.x -= fCenterX / 2.0f;
            }
        }
        float f16 = rectF.top;
        if (f16 + fCenterY >= 0.0f) {
            float f17 = rectF.bottom;
            if (f17 + fCenterY > i12 || f16 + fCenterY < rectF2.top || f17 + fCenterY > rectF2.bottom) {
                fCenterY /= 1.05f;
                this.f115938f.y -= fCenterY / 2.0f;
            }
        }
        rectF.offset(fCenterX, fCenterY);
        m123502q(rectF, rectF2, f13);
    }
}
