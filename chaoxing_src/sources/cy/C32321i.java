package cy;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cy.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32321i extends Drawable.ConstantState {

    /* renamed from: A */
    public float f124907A;

    /* renamed from: B */
    public float f124908B;

    /* renamed from: C */
    public float f124909C;

    /* renamed from: D */
    public boolean f124910D;

    /* renamed from: E */
    public boolean f124911E;

    /* renamed from: F */
    public boolean f124912F;

    /* renamed from: G */
    public int f124913G;

    /* renamed from: H */
    public int f124914H;

    /* renamed from: I */
    public int f124915I;

    /* renamed from: J */
    public int f124916J;

    /* renamed from: K */
    public int f124917K;

    /* renamed from: a */
    public int f124918a;

    /* renamed from: b */
    public int f124919b;

    /* renamed from: c */
    public int f124920c;

    /* renamed from: d */
    public int f124921d;

    /* renamed from: e */
    public int[] f124922e;

    /* renamed from: f */
    public int[] f124923f;

    /* renamed from: g */
    public int[] f124924g;

    /* renamed from: h */
    public float[] f124925h;

    /* renamed from: i */
    public float[] f124926i;

    /* renamed from: j */
    public boolean f124927j;

    /* renamed from: k */
    public boolean f124928k;

    /* renamed from: l */
    public int f124929l;

    /* renamed from: m */
    public int f124930m;

    /* renamed from: n */
    public int f124931n;

    /* renamed from: o */
    public int f124932o;

    /* renamed from: p */
    public float f124933p;

    /* renamed from: q */
    public float f124934q;

    /* renamed from: r */
    public float f124935r;

    /* renamed from: s */
    public float[] f124936s;

    /* renamed from: t */
    public Rect f124937t;

    /* renamed from: u */
    public int f124938u;

    /* renamed from: v */
    public int f124939v;

    /* renamed from: w */
    public float f124940w;

    /* renamed from: x */
    public float f124941x;

    /* renamed from: y */
    public int f124942y;

    /* renamed from: z */
    public int f124943z;

    public C32321i() {
        this.f124919b = 0;
        this.f124920c = 0;
        this.f124921d = 270;
        this.f124930m = -1;
        this.f124931n = 270;
        this.f124938u = -1;
        this.f124939v = -1;
        this.f124942y = -1;
        this.f124943z = -1;
        this.f124907A = 0.5f;
        this.f124908B = 0.5f;
        this.f124909C = 0.5f;
        this.f124917K = 17;
    }

    /* renamed from: d */
    public void m131778d(float f11) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        this.f124935r = f11;
        this.f124936s = null;
    }

    /* renamed from: e */
    public void m131779e(int i11) {
        this.f124927j = true;
        this.f124929l = i11;
        this.f124922e = null;
        m131776a();
    }

    /* renamed from: f */
    public void m131780f(int... iArr) {
        if (iArr == null) {
            this.f124929l = 0;
            this.f124927j = true;
            m131776a();
            return;
        }
        if (iArr.length == 1) {
            this.f124927j = true;
            this.f124929l = iArr[0];
            this.f124922e = null;
        } else {
            this.f124927j = false;
            this.f124929l = 0;
            this.f124922e = iArr;
        }
        m131776a();
    }

    /* renamed from: h */
    public void m131782h(int... iArr) {
        if (iArr == null) {
            this.f124932o = 0;
            this.f124928k = true;
            m131776a();
            return;
        }
        if (iArr.length == 1) {
            this.f124928k = true;
            this.f124932o = iArr[0];
            this.f124923f = null;
        } else {
            this.f124928k = false;
            this.f124932o = 0;
            this.f124923f = iArr;
        }
        m131776a();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C32315c(this);
    }

    /* renamed from: b */
    public static boolean m131775b(int i11) {
        return ((i11 >> 24) & 255) == 255;
    }

    /* renamed from: a */
    public final void m131776a() {
        if (this.f124919b != 0) {
            this.f124912F = false;
            return;
        }
        if (this.f124935r > 0.0f || this.f124936s != null) {
            this.f124912F = false;
            return;
        }
        if (this.f124913G > 0) {
            this.f124912F = false;
            return;
        }
        if (this.f124930m > 0 && !m131775b(this.f124932o)) {
            this.f124912F = false;
            return;
        }
        if (this.f124927j) {
            this.f124912F = m131775b(this.f124929l);
            return;
        }
        int[] iArr = this.f124922e;
        if (iArr != null) {
            for (int i11 : iArr) {
                if (!m131775b(i11)) {
                    this.f124912F = false;
                    return;
                }
            }
        }
        if (this.f124928k) {
            this.f124912F = m131775b(this.f124932o);
            return;
        }
        int[] iArr2 = this.f124923f;
        if (iArr2 != null) {
            for (int i12 : iArr2) {
                if (!m131775b(i12)) {
                    this.f124912F = false;
                    return;
                }
            }
        }
        this.f124912F = true;
    }

    /* renamed from: c */
    public void m131777c(float[] fArr) {
        this.f124936s = fArr;
        if (fArr == null) {
            this.f124935r = 0.0f;
        }
    }

    /* renamed from: g */
    public void m131781g(int i11) {
        this.f124920c = i11;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f124918a;
    }

    /* renamed from: i */
    public void m131783i(int i11) {
        this.f124930m = i11;
        m131776a();
    }

    /* renamed from: j */
    public void m131784j(int i11) {
        this.f124919b = i11;
        m131776a();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new C32315c(this);
    }

    public C32321i(C32321i c32321i) {
        this.f124919b = 0;
        this.f124920c = 0;
        this.f124921d = 270;
        this.f124930m = -1;
        this.f124931n = 270;
        this.f124938u = -1;
        this.f124939v = -1;
        this.f124942y = -1;
        this.f124943z = -1;
        this.f124907A = 0.5f;
        this.f124908B = 0.5f;
        this.f124909C = 0.5f;
        this.f124917K = 17;
        this.f124918a = c32321i.f124918a;
        this.f124919b = c32321i.f124919b;
        this.f124920c = c32321i.f124920c;
        this.f124921d = c32321i.f124921d;
        int[] iArr = c32321i.f124922e;
        if (iArr != null) {
            this.f124922e = (int[]) iArr.clone();
        }
        int[] iArr2 = c32321i.f124923f;
        if (iArr2 != null) {
            this.f124923f = (int[]) iArr2.clone();
        }
        float[] fArr = c32321i.f124926i;
        if (fArr != null) {
            this.f124926i = (float[]) fArr.clone();
        }
        this.f124927j = c32321i.f124927j;
        this.f124928k = c32321i.f124928k;
        this.f124929l = c32321i.f124929l;
        this.f124930m = c32321i.f124930m;
        this.f124932o = c32321i.f124932o;
        this.f124933p = c32321i.f124933p;
        this.f124934q = c32321i.f124934q;
        this.f124935r = c32321i.f124935r;
        float[] fArr2 = c32321i.f124936s;
        if (fArr2 != null) {
            this.f124936s = (float[]) fArr2.clone();
        }
        if (c32321i.f124937t != null) {
            this.f124937t = new Rect(c32321i.f124937t);
        }
        this.f124938u = c32321i.f124938u;
        this.f124939v = c32321i.f124939v;
        this.f124940w = c32321i.f124940w;
        this.f124941x = c32321i.f124941x;
        this.f124942y = c32321i.f124942y;
        this.f124943z = c32321i.f124943z;
        this.f124907A = c32321i.f124907A;
        this.f124908B = c32321i.f124908B;
        this.f124909C = c32321i.f124909C;
        this.f124910D = c32321i.f124910D;
        this.f124911E = c32321i.f124911E;
        this.f124912F = c32321i.f124912F;
        this.f124913G = c32321i.f124913G;
        this.f124914H = c32321i.f124914H;
        this.f124915I = c32321i.f124915I;
        this.f124916J = c32321i.f124916J;
        this.f124917K = c32321i.f124917K;
    }
}
