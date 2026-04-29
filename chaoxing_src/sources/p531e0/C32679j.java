package p531e0;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p1140z.C41802g;
import p1140z.InterfaceC41798c;
import p500d0.C32329a;
import p500d0.C32332d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32679j implements InterfaceC32672c {

    /* renamed from: a */
    public final boolean f126188a;

    /* renamed from: b */
    public final Path.FillType f126189b;

    /* renamed from: c */
    public final String f126190c;

    /* renamed from: d */
    @Nullable
    public final C32329a f126191d;

    /* renamed from: e */
    @Nullable
    public final C32332d f126192e;

    /* renamed from: f */
    public final boolean f126193f;

    @Override // p531e0.InterfaceC32672c
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        return new C41802g(lottieDrawable, abstractC3685a, this);
    }

    @Nullable
    /* renamed from: b */
    public C32329a m132873b() {
        return this.f126191d;
    }

    /* renamed from: c */
    public Path.FillType m132874c() {
        return this.f126189b;
    }

    /* renamed from: d */
    public String m132875d() {
        return this.f126190c;
    }

    @Nullable
    /* renamed from: e */
    public C32332d m132876e() {
        return this.f126192e;
    }

    /* renamed from: f */
    public boolean m132877f() {
        return this.f126193f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f126188a + '}';
    }

    public C32679j(String str, boolean z11, Path.FillType fillType, @Nullable C32329a c32329a, @Nullable C32332d c32332d, boolean z12) {
        this.f126190c = str;
        this.f126188a = z11;
        this.f126189b = fillType;
        this.f126191d = c32329a;
        this.f126192e = c32332d;
        this.f126193f = z12;
    }
}
