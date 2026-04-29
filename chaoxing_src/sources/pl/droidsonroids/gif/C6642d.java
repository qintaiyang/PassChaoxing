package pl.droidsonroids.gif;

import android.graphics.Bitmap;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6642d {

    /* renamed from: a */
    public final GifInfoHandle f20033a;

    public C6642d(@NonNull AbstractC6650l abstractC6650l) throws IOException {
        this(abstractC6650l, null);
    }

    public C6642d(@NonNull AbstractC6650l abstractC6650l, @Nullable C6646h c6646h) throws IOException {
        GifInfoHandle gifInfoHandleMo21962c = abstractC6650l.mo21962c();
        this.f20033a = gifInfoHandleMo21962c;
        if (c6646h != null) {
            gifInfoHandleMo21962c.m21809K(c6646h.f20058a, c6646h.f20059b);
        }
    }

    /* renamed from: b */
    public long m21860b() {
        return this.f20033a.m21815b();
    }

    /* renamed from: c */
    public String m21861c() {
        return this.f20033a.m21816c();
    }

    /* renamed from: d */
    public int m21862d() {
        return this.f20033a.m21820g();
    }

    /* renamed from: e */
    public int m21863e(@IntRange(from = 0) int i9) {
        return this.f20033a.m21821h(i9);
    }

    /* renamed from: f */
    public int m21864f() {
        return this.f20033a.m21822i();
    }

    /* renamed from: g */
    public int m21865g() {
        return this.f20033a.m21823j();
    }

    /* renamed from: h */
    public int m21866h() {
        return this.f20033a.m21826n();
    }

    /* renamed from: i */
    public long m21867i() {
        return this.f20033a.m21828p();
    }

    /* renamed from: j */
    public int m21868j() {
        return this.f20033a.m21829q();
    }

    /* renamed from: k */
    public boolean m21869k() {
        return this.f20033a.m21826n() > 1 && m21862d() > 0;
    }

    /* renamed from: l */
    public void m21870l() {
        this.f20033a.m21799A();
    }

    /* renamed from: a */
    public final void m21859a(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            if (bitmap.getWidth() >= this.f20033a.m21829q() && bitmap.getHeight() >= this.f20033a.m21822i()) {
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
    public void m21871m(@IntRange(from = 0, m34to = 2147483647L) int i9, @NonNull Bitmap bitmap) {
        m21859a(bitmap);
        this.f20033a.m21805G(i9, bitmap);
    }

    /* renamed from: n */
    public void m21872n(@IntRange(from = 0, m34to = 2147483647L) int i9, @NonNull Bitmap bitmap) {
        m21859a(bitmap);
        this.f20033a.m21807I(i9, bitmap);
    }
}
