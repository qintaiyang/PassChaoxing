package p1058wp;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C41222a {

    /* renamed from: a */
    public WeakReference<View> f149655a;

    /* renamed from: b */
    public int f149656b;

    /* renamed from: c */
    public int f149657c;

    /* renamed from: d */
    public int f149658d;

    /* renamed from: e */
    public int f149659e;

    /* renamed from: f */
    public int f149660f;

    /* renamed from: g */
    public int f149661g;

    /* renamed from: h */
    public int f149662h;

    /* renamed from: i */
    public int f149663i = 0;

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m166649a(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        float f11;
        int i12;
        int i13 = this.f149660f;
        if (i13 == 90 || i13 == 270) {
            heightMeasureSpec = widthMeasureSpec;
            widthMeasureSpec = heightMeasureSpec;
        }
        int defaultSize = View.getDefaultSize(this.f149656b, widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(this.f149657c, heightMeasureSpec);
        if (this.f149663i != 3) {
            if (this.f149656b <= 0 || this.f149657c <= 0) {
                widthMeasureSpec = defaultSize;
                heightMeasureSpec = defaultSize2;
            } else {
                int mode = View.MeasureSpec.getMode(widthMeasureSpec);
                widthMeasureSpec = View.MeasureSpec.getSize(widthMeasureSpec);
                int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
                heightMeasureSpec = View.MeasureSpec.getSize(heightMeasureSpec);
                if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                    float f12 = widthMeasureSpec;
                    float f13 = heightMeasureSpec;
                    float f14 = f12 / f13;
                    int i14 = this.f149663i;
                    if (i14 == 4) {
                        int i15 = this.f149660f;
                        f11 = (i15 == 90 || i15 == 270) ? 0.5625f : 1.7777778f;
                    } else if (i14 != 5) {
                        f11 = this.f149656b / this.f149657c;
                        int i16 = this.f149658d;
                        if (i16 > 0 && (i12 = this.f149659e) > 0) {
                            f11 = (f11 * i16) / i12;
                        }
                    } else {
                        int i17 = this.f149660f;
                        f11 = (i17 == 90 || i17 == 270) ? 0.75f : 1.3333334f;
                    }
                    boolean z11 = f11 > f14;
                    if (i14 == 0) {
                        if (z11) {
                            widthMeasureSpec = (int) (f13 * f11);
                        } else {
                            heightMeasureSpec = (int) (f12 / f11);
                        }
                    } else if (i14 != 1) {
                        if (i14 != 4 && i14 != 5) {
                            if (z11) {
                                widthMeasureSpec = Math.min(this.f149656b, widthMeasureSpec);
                                heightMeasureSpec = (int) (widthMeasureSpec / f11);
                            } else {
                                int iMin = Math.min(this.f149657c, heightMeasureSpec);
                                heightMeasureSpec = iMin;
                                widthMeasureSpec = (int) (iMin * f11);
                            }
                        }
                        if (z11) {
                        }
                    } else if (z11) {
                    }
                } else if (mode == 1073741824 && mode2 == 1073741824) {
                    int i18 = this.f149656b;
                    int i19 = i18 * heightMeasureSpec;
                    int i21 = this.f149657c;
                    if (i19 < widthMeasureSpec * i21) {
                        widthMeasureSpec = (i18 * heightMeasureSpec) / i21;
                    } else if (i18 * heightMeasureSpec > widthMeasureSpec * i21) {
                        heightMeasureSpec = (i21 * widthMeasureSpec) / i18;
                    }
                } else if (mode == 1073741824) {
                    int i22 = (this.f149657c * widthMeasureSpec) / this.f149656b;
                    if (mode2 != Integer.MIN_VALUE || i22 <= heightMeasureSpec) {
                        heightMeasureSpec = i22;
                    }
                } else if (mode2 == 1073741824) {
                    int i23 = (this.f149656b * heightMeasureSpec) / this.f149657c;
                    if (mode != Integer.MIN_VALUE || i23 <= widthMeasureSpec) {
                        widthMeasureSpec = i23;
                    }
                } else {
                    int i24 = this.f149656b;
                    int i25 = this.f149657c;
                    if (mode2 != Integer.MIN_VALUE || i25 <= heightMeasureSpec) {
                        i11 = i24;
                        heightMeasureSpec = i25;
                    } else {
                        i11 = (heightMeasureSpec * i24) / i25;
                    }
                    if (mode != Integer.MIN_VALUE || i11 <= widthMeasureSpec) {
                        widthMeasureSpec = i11;
                    } else {
                        heightMeasureSpec = (i25 * widthMeasureSpec) / i24;
                    }
                }
            }
        }
        this.f149661g = widthMeasureSpec;
        this.f149662h = heightMeasureSpec;
    }

    /* renamed from: b */
    public int m166650b() {
        return this.f149662h;
    }

    /* renamed from: c */
    public int m166651c() {
        return this.f149661g;
    }

    /* renamed from: d */
    public View m166652d() {
        WeakReference<View> weakReference = this.f149655a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: e */
    public void m166653e(int aspectRatio) {
        this.f149663i = aspectRatio;
    }

    /* renamed from: f */
    public void m166654f(int videoRotationDegree) {
        this.f149660f = videoRotationDegree;
    }

    /* renamed from: g */
    public void m166655g(int videoSarNum, int videoSarDen) {
        this.f149658d = videoSarNum;
        this.f149659e = videoSarDen;
    }

    /* renamed from: h */
    public void m166656h(int videoWidth, int videoHeight) {
        this.f149656b = videoWidth;
        this.f149657c = videoHeight;
    }

    public C41222a(View view) {
        this.f149655a = new WeakReference<>(view);
    }
}
