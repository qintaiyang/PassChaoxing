package p1140z;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3665e;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0001b;
import p001a0.C0002c;
import p001a0.C0016q;
import p054c0.C3043d;
import p1105y.C41500a;
import p531e0.C32679j;
import p641i0.C33738i;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41802g implements InterfaceC41800e, AbstractC0000a.b, InterfaceC41806k {

    /* renamed from: a */
    public final Path f151628a;

    /* renamed from: b */
    public final Paint f151629b;

    /* renamed from: c */
    public final AbstractC3685a f151630c;

    /* renamed from: d */
    public final String f151631d;

    /* renamed from: e */
    public final boolean f151632e;

    /* renamed from: f */
    public final List<InterfaceC41809n> f151633f;

    /* renamed from: g */
    public final AbstractC0000a<Integer, Integer> f151634g;

    /* renamed from: h */
    public final AbstractC0000a<Integer, Integer> f151635h;

    /* renamed from: i */
    @Nullable
    public AbstractC0000a<ColorFilter, ColorFilter> f151636i;

    /* renamed from: j */
    public final LottieDrawable f151637j;

    /* renamed from: k */
    @Nullable
    public AbstractC0000a<Float, Float> f151638k;

    /* renamed from: l */
    public float f151639l;

    /* renamed from: m */
    @Nullable
    public C0002c f151640m;

    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC41798c interfaceC41798c = list2.get(i11);
            if (interfaceC41798c instanceof InterfaceC41809n) {
                this.f151633f.add((InterfaceC41809n) interfaceC41798c);
            }
        }
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        this.f151628a.reset();
        for (int i11 = 0; i11 < this.f151633f.size(); i11++) {
            this.f151628a.addPath(this.f151633f.get(i11).getPath(), matrix);
        }
        this.f151628a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p1140z.InterfaceC41800e
    /* renamed from: c */
    public void mo9496c(Canvas canvas, Matrix matrix, int i11) {
        if (this.f151632e) {
            return;
        }
        C3665e.m9360a("FillContent#draw");
        this.f151629b.setColor((C33738i.m136658d((int) ((((i11 / 255.0f) * this.f151635h.mo24h().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((C0001b) this.f151634g).m38p() & 16777215));
        AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151636i;
        if (abstractC0000a != null) {
            this.f151629b.setColorFilter(abstractC0000a.mo24h());
        }
        AbstractC0000a<Float, Float> abstractC0000a2 = this.f151638k;
        if (abstractC0000a2 != null) {
            float fFloatValue = abstractC0000a2.mo24h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f151629b.setMaskFilter(null);
            } else if (fFloatValue != this.f151639l) {
                this.f151629b.setMaskFilter(this.f151630c.m9511w(fFloatValue));
            }
            this.f151639l = fFloatValue;
        }
        C0002c c0002c = this.f151640m;
        if (c0002c != null) {
            c0002c.m41a(this.f151629b);
        }
        this.f151628a.reset();
        for (int i12 = 0; i12 < this.f151633f.size(); i12++) {
            this.f151628a.addPath(this.f151633f.get(i12).getPath(), matrix);
        }
        canvas.drawPath(this.f151628a, this.f151629b);
        C3665e.m9361b("FillContent#draw");
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        C0002c c0002c;
        C0002c c0002c2;
        C0002c c0002c3;
        C0002c c0002c4;
        C0002c c0002c5;
        if (t11 == InterfaceC3708s0.f7283a) {
            this.f151634g.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7286d) {
            this.f151635h.m30n(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7278K) {
            AbstractC0000a<ColorFilter, ColorFilter> abstractC0000a = this.f151636i;
            if (abstractC0000a != null) {
                this.f151630c.m9487F(abstractC0000a);
            }
            if (c35007j == null) {
                this.f151636i = null;
                return;
            }
            C0016q c0016q = new C0016q(c35007j);
            this.f151636i = c0016q;
            c0016q.m17a(this);
            this.f151630c.m9498i(this.f151636i);
            return;
        }
        if (t11 == InterfaceC3708s0.f7292j) {
            AbstractC0000a<Float, Float> abstractC0000a2 = this.f151638k;
            if (abstractC0000a2 != null) {
                abstractC0000a2.m30n(c35007j);
                return;
            }
            C0016q c0016q2 = new C0016q(c35007j);
            this.f151638k = c0016q2;
            c0016q2.m17a(this);
            this.f151630c.m9498i(this.f151638k);
            return;
        }
        if (t11 == InterfaceC3708s0.f7287e && (c0002c5 = this.f151640m) != null) {
            c0002c5.m42b(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7274G && (c0002c4 = this.f151640m) != null) {
            c0002c4.m45f(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7275H && (c0002c3 = this.f151640m) != null) {
            c0002c3.m43c(c35007j);
            return;
        }
        if (t11 == InterfaceC3708s0.f7276I && (c0002c2 = this.f151640m) != null) {
            c0002c2.m44d(c35007j);
        } else {
            if (t11 != InterfaceC3708s0.f7277J || (c0002c = this.f151640m) == null) {
                return;
            }
            c0002c.m46g(c35007j);
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        this.f151637j.invalidateSelf();
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151631d;
    }

    public C41802g(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32679j c32679j) {
        Path path = new Path();
        this.f151628a = path;
        this.f151629b = new C41500a(1);
        this.f151633f = new ArrayList();
        this.f151630c = abstractC3685a;
        this.f151631d = c32679j.m132875d();
        this.f151632e = c32679j.m132877f();
        this.f151637j = lottieDrawable;
        if (abstractC3685a.mo9510v() != null) {
            AbstractC0000a<Float, Float> abstractC0000aMo131785a = abstractC3685a.mo9510v().m132837a().mo131785a();
            this.f151638k = abstractC0000aMo131785a;
            abstractC0000aMo131785a.m17a(this);
            abstractC3685a.m9498i(this.f151638k);
        }
        if (abstractC3685a.mo9512x() != null) {
            this.f151640m = new C0002c(this, abstractC3685a, abstractC3685a.mo9512x());
        }
        if (c32679j.m132873b() != null && c32679j.m132876e() != null) {
            path.setFillType(c32679j.m132874c());
            AbstractC0000a<Integer, Integer> abstractC0000aMo131785a2 = c32679j.m132873b().mo131785a();
            this.f151634g = abstractC0000aMo131785a2;
            abstractC0000aMo131785a2.m17a(this);
            abstractC3685a.m9498i(abstractC0000aMo131785a2);
            AbstractC0000a<Integer, Integer> abstractC0000aMo131785a3 = c32679j.m132876e().mo131785a();
            this.f151635h = abstractC0000aMo131785a3;
            abstractC0000aMo131785a3.m17a(this);
            abstractC3685a.m9498i(abstractC0000aMo131785a3);
            return;
        }
        this.f151634g = null;
        this.f151635h = null;
    }

    @Override // p054c0.InterfaceC3044e
    /* renamed from: g */
    public void mo4853g(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2) {
        C33738i.m136667m(c3043d, i11, list, c3043d2, this);
    }
}
