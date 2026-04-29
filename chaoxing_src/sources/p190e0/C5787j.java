package p190e0;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import p178d0.C5655a;
import p178d0.C5658d;
import p407z.C7846g;
import p407z.InterfaceC7842c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5787j implements InterfaceC5780c {

    /* renamed from: a */
    public final boolean f18101a;

    /* renamed from: b */
    public final Path.FillType f18102b;

    /* renamed from: c */
    public final String f18103c;

    /* renamed from: d */
    @Nullable
    public final C5655a f18104d;

    /* renamed from: e */
    @Nullable
    public final C5658d f18105e;

    /* renamed from: f */
    public final boolean f18106f;

    @Override // p190e0.InterfaceC5780c
    /* renamed from: a */
    public InterfaceC7842c mo6122a(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a) {
        return new C7846g(lottieDrawable, abstractC3160a, this);
    }

    @Nullable
    /* renamed from: b */
    public C5655a m19391b() {
        return this.f18104d;
    }

    /* renamed from: c */
    public Path.FillType m19392c() {
        return this.f18102b;
    }

    /* renamed from: d */
    public String m19393d() {
        return this.f18103c;
    }

    @Nullable
    /* renamed from: e */
    public C5658d m19394e() {
        return this.f18105e;
    }

    /* renamed from: f */
    public boolean m19395f() {
        return this.f18106f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f18101a + '}';
    }

    public C5787j(String str, boolean z9, Path.FillType fillType, @Nullable C5655a c5655a, @Nullable C5658d c5658d, boolean z10) {
        this.f18103c = str;
        this.f18101a = z9;
        this.f18102b = fillType;
        this.f18104d = c5655a;
        this.f18105e = c5658d;
        this.f18106f = z10;
    }
}
