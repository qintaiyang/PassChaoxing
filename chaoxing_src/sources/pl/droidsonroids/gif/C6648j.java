package pl.droidsonroids.gif;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6648j {

    /* renamed from: a */
    public final GifInfoHandle f20061a;

    /* renamed from: a */
    public int m21941a() {
        return this.f20061a.m21817d();
    }

    /* renamed from: b */
    public int m21942b() {
        return this.f20061a.m21820g();
    }

    /* renamed from: c */
    public int m21943c(@IntRange(from = 0) int i9) {
        return this.f20061a.m21821h(i9);
    }

    /* renamed from: d */
    public int m21944d() {
        return this.f20061a.m21822i();
    }

    /* renamed from: e */
    public int m21945e() {
        return this.f20061a.m21826n();
    }

    /* renamed from: f */
    public int m21946f() {
        return this.f20061a.m21829q();
    }

    /* renamed from: g */
    public void m21947g(int i9, int i10) {
        this.f20061a.m21830r(i9, i10);
    }

    /* renamed from: h */
    public void m21948h(int i9, int i10) {
        this.f20061a.m21831s(i9, i10);
    }

    /* renamed from: i */
    public void m21949i() {
        GifInfoHandle gifInfoHandle = this.f20061a;
        if (gifInfoHandle != null) {
            gifInfoHandle.m21799A();
        }
    }

    /* renamed from: j */
    public void m21950j(@IntRange(from = 0) int i9) {
        this.f20061a.m21806H(i9);
    }

    /* renamed from: k */
    public void m21951k(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this.f20061a.m21810L(f10);
    }

    /* renamed from: l */
    public void m21952l() {
        this.f20061a.m21811M();
    }

    /* renamed from: m */
    public void m21953m() {
        this.f20061a.m21812N();
    }

    public C6648j(AbstractC6650l abstractC6650l, @Nullable C6646h c6646h) throws IOException {
        c6646h = c6646h == null ? new C6646h() : c6646h;
        GifInfoHandle gifInfoHandleMo21962c = abstractC6650l.mo21962c();
        this.f20061a = gifInfoHandleMo21962c;
        gifInfoHandleMo21962c.m21809K(c6646h.f20058a, c6646h.f20059b);
        gifInfoHandleMo21962c.m21832t();
    }

    public final void finalize() throws Throwable {
        try {
            m21949i();
        } finally {
            super.finalize();
        }
    }
}
