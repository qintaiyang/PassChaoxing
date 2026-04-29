package pl.droidsonroids.gif;

import android.graphics.Bitmap;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39092d {

    /* renamed from: a */
    public final GifInfoHandle f142161a;

    public C39092d(@NonNull AbstractC39100l abstractC39100l) throws IOException {
        this(abstractC39100l, null);
    }

    public C39092d(@NonNull AbstractC39100l abstractC39100l, @Nullable C39096h c39096h) throws IOException {
        GifInfoHandle gifInfoHandleMo159226c = abstractC39100l.mo159226c();
        this.f142161a = gifInfoHandleMo159226c;
        if (c39096h != null) {
            gifInfoHandleMo159226c.m159073K(c39096h.f142186a, c39096h.f142187b);
        }
    }

    /* renamed from: b */
    public long m159124b() {
        return this.f142161a.m159079b();
    }

    /* renamed from: c */
    public String m159125c() {
        return this.f142161a.m159080c();
    }

    /* renamed from: d */
    public int m159126d() {
        return this.f142161a.m159084g();
    }

    /* renamed from: e */
    public int m159127e(@IntRange(from = 0) int i11) {
        return this.f142161a.m159085h(i11);
    }

    /* renamed from: f */
    public int m159128f() {
        return this.f142161a.m159086i();
    }

    /* renamed from: g */
    public int m159129g() {
        return this.f142161a.m159087j();
    }

    /* renamed from: h */
    public int m159130h() {
        return this.f142161a.m159090n();
    }

    /* renamed from: i */
    public long m159131i() {
        return this.f142161a.m159092p();
    }

    /* renamed from: j */
    public int m159132j() {
        return this.f142161a.m159093q();
    }

    /* renamed from: k */
    public boolean m159133k() {
        return this.f142161a.m159090n() > 1 && m159126d() > 0;
    }

    /* renamed from: l */
    public void m159134l() {
        this.f142161a.m159063A();
    }

    /* renamed from: a */
    public final void m159123a(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            if (bitmap.getWidth() >= this.f142161a.m159093q() && bitmap.getHeight() >= this.f142161a.m159086i()) {
                if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                    return;
                }
                throw new IllegalArgumentException("Only Config.ARGB_8888 is supported. Current bitmap config: " + bitmap.getConfig());
            }
            throw new IllegalArgumentException("Bitmap ia too small, size must be greater than or equal to GIF size");
        }
        throw new IllegalArgumentException("Bitmap is recycled");
    }

    /* renamed from: m */
    public void m159135m(@IntRange(from = 0, m970to = 2147483647L) int i11, @NonNull Bitmap bitmap) {
        m159123a(bitmap);
        this.f142161a.m159069G(i11, bitmap);
    }

    /* renamed from: n */
    public void m159136n(@IntRange(from = 0, m970to = 2147483647L) int i11, @NonNull Bitmap bitmap) {
        m159123a(bitmap);
        this.f142161a.m159071I(i11, bitmap);
    }
}
