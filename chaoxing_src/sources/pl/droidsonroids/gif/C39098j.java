package pl.droidsonroids.gif;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39098j {

    /* renamed from: a */
    public final GifInfoHandle f142189a;

    /* renamed from: a */
    public int m159205a() {
        return this.f142189a.m159081d();
    }

    /* renamed from: b */
    public int m159206b() {
        return this.f142189a.m159084g();
    }

    /* renamed from: c */
    public int m159207c(@IntRange(from = 0) int i11) {
        return this.f142189a.m159085h(i11);
    }

    /* renamed from: d */
    public int m159208d() {
        return this.f142189a.m159086i();
    }

    /* renamed from: e */
    public int m159209e() {
        return this.f142189a.m159090n();
    }

    /* renamed from: f */
    public int m159210f() {
        return this.f142189a.m159093q();
    }

    /* renamed from: g */
    public void m159211g(int i11, int i12) {
        this.f142189a.m159094r(i11, i12);
    }

    /* renamed from: h */
    public void m159212h(int i11, int i12) {
        this.f142189a.m159095s(i11, i12);
    }

    /* renamed from: i */
    public void m159213i() {
        GifInfoHandle gifInfoHandle = this.f142189a;
        if (gifInfoHandle != null) {
            gifInfoHandle.m159063A();
        }
    }

    /* renamed from: j */
    public void m159214j(@IntRange(from = 0) int i11) {
        this.f142189a.m159070H(i11);
    }

    /* renamed from: k */
    public void m159215k(@FloatRange(from = 0.0d, fromInclusive = false) float f11) {
        this.f142189a.m159074L(f11);
    }

    /* renamed from: l */
    public void m159216l() {
        this.f142189a.m159075M();
    }

    /* renamed from: m */
    public void m159217m() {
        this.f142189a.m159076N();
    }

    public C39098j(AbstractC39100l abstractC39100l, @Nullable C39096h c39096h) throws IOException {
        c39096h = c39096h == null ? new C39096h() : c39096h;
        GifInfoHandle gifInfoHandleMo159226c = abstractC39100l.mo159226c();
        this.f142189a = gifInfoHandleMo159226c;
        gifInfoHandleMo159226c.m159073K(c39096h.f142186a, c39096h.f142187b);
        gifInfoHandleMo159226c.m159096t();
    }

    public final void finalize() throws Throwable {
        try {
            m159213i();
        } finally {
            super.finalize();
        }
    }
}
