package p1131yq;

import android.graphics.Paint;
import p1165zq.InterfaceC41968a;
import p1165zq.InterfaceC41969b;
import p1165zq.InterfaceC41970c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41758e implements InterfaceC41970c {

    /* renamed from: e */
    public static final int f151418e = 0;

    /* renamed from: f */
    public static final int f151419f = 1;

    /* renamed from: g */
    public static final int f151420g = 2;

    /* renamed from: h */
    public static final int f151421h = 3;

    /* renamed from: i */
    public static final int f151422i = 4;

    /* renamed from: j */
    public static final int f151423j = 5;

    /* renamed from: k */
    public static final int f151424k = 6;

    /* renamed from: l */
    public static final int f151425l = 1;

    /* renamed from: m */
    public static final int f151426m = 2;

    /* renamed from: n */
    public static final int f151427n = 5;

    /* renamed from: o */
    public static final int f151428o = 10;

    /* renamed from: p */
    public static final int f151429p = 20;

    /* renamed from: q */
    public static final int f151430q = 25;

    /* renamed from: r */
    public static final int f151431r = 30;

    /* renamed from: s */
    public static final int f151432s = 35;

    /* renamed from: t */
    public static final int f151433t = 40;

    /* renamed from: a */
    public int f151434a;

    /* renamed from: b */
    public float f151435b;

    /* renamed from: c */
    public InterfaceC41969b f151436c;

    /* renamed from: d */
    public Paint f151437d = new Paint();

    @Override // p1165zq.InterfaceC41970c
    /* renamed from: a */
    public InterfaceC41969b mo168860a() {
        if (this.f151434a == 2) {
            this.f151436c = new C41754a(0);
        }
        return this.f151436c;
    }

    @Override // p1165zq.InterfaceC41970c
    /* renamed from: b */
    public InterfaceC41970c mo168861b(float size) {
        this.f151435b = size;
        int i11 = this.f151434a;
        if (i11 != 5 && i11 != 3) {
            return this;
        }
        this.f151437d.setStrokeWidth(size);
        return this;
    }

    @Override // p1165zq.InterfaceC41970c
    /* renamed from: c */
    public int mo168862c() {
        return this.f151434a;
    }

    @Override // p1165zq.InterfaceC41970c
    /* renamed from: d */
    public InterfaceC41970c mo168863d(InterfaceC41969b color) {
        this.f151436c = color;
        this.f151437d.setColor(color.mo168850a());
        return this;
    }

    @Override // p1165zq.InterfaceC41970c
    /* renamed from: e */
    public InterfaceC41970c mo168864e(InterfaceC41968a note) {
        this.f151437d.setAntiAlias(true);
        this.f151437d.setDither(false);
        this.f151437d.setStrokeJoin(Paint.Join.ROUND);
        int i11 = this.f151434a;
        if (i11 != 0) {
            if (i11 == 1) {
                this.f151437d.setStyle(Paint.Style.STROKE);
                this.f151437d.setStrokeCap(Paint.Cap.BUTT);
                this.f151437d.setStrokeWidth(20.0f);
                return this;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        this.f151437d.setStyle(Paint.Style.FILL);
                        this.f151437d.setStrokeCap(Paint.Cap.ROUND);
                        this.f151437d.setStrokeWidth(10.0f);
                        return this;
                    }
                    if (i11 != 5) {
                        return this;
                    }
                }
                this.f151437d.setStyle(Paint.Style.STROKE);
                this.f151437d.setStrokeCap(Paint.Cap.ROUND);
                return this;
            }
        }
        this.f151437d.setStyle(Paint.Style.FILL);
        this.f151437d.setStrokeCap(Paint.Cap.BUTT);
        return this;
    }

    @Override // p1165zq.InterfaceC41970c
    /* renamed from: f */
    public InterfaceC41970c mo168865f(boolean withShadow) {
        if (withShadow) {
            this.f151437d.setShadowLayer(5.0f, 3.0f, 3.0f, -1608573153);
            return this;
        }
        this.f151437d.clearShadowLayer();
        return this;
    }

    @Override // p1165zq.InterfaceC41970c
    /* renamed from: g */
    public Paint mo168866g() {
        return this.f151437d;
    }

    @Override // p1165zq.InterfaceC41970c
    public float getSize() {
        int i11 = this.f151434a;
        if (i11 == 1) {
            return 20.0f;
        }
        if (i11 == 4) {
            return 10.0f;
        }
        return this.f151435b;
    }

    public C41758e(int shape) {
        this.f151434a = shape;
    }
}
