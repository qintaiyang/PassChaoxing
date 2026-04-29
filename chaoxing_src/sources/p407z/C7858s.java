package p407z;

import a0.a;
import a0.m;
import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import java.util.ArrayList;
import java.util.List;
import p190e0.C5789l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7858s implements InterfaceC7853n, a.b {

    /* renamed from: b */
    public final String f24467b;

    /* renamed from: c */
    public final boolean f24468c;

    /* renamed from: d */
    public final LottieDrawable f24469d;

    /* renamed from: e */
    public final m f24470e;

    /* renamed from: f */
    @Nullable
    public List<InterfaceC7859t> f24471f;

    /* renamed from: g */
    public boolean f24472g;

    /* renamed from: a */
    public final Path f24466a = new Path();

    /* renamed from: h */
    public final C7841b f24473h = new C7841b();

    /* renamed from: b */
    private void m25925b() {
        this.f24472g = false;
        this.f24469d.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // p407z.InterfaceC7842c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6209f(List<InterfaceC7842c> list, List<InterfaceC7842c> list2) {
        ArrayList arrayList = null;
        for (int i9 = 0; i9 < list.size(); i9++) {
            InterfaceC7842c interfaceC7842c = list.get(i9);
            if (interfaceC7842c instanceof C7861v) {
                C7861v c7861v = (C7861v) interfaceC7842c;
                if (c7861v.m25932j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f24473h.m25889a(c7861v);
                    c7861v.m25927b(this);
                } else if (interfaceC7842c instanceof InterfaceC7859t) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((InterfaceC7859t) interfaceC7842c);
                }
            }
        }
        this.f24470e.q(arrayList);
    }

    @Override // p407z.InterfaceC7842c
    public String getName() {
        return this.f24467b;
    }

    @Override // p407z.InterfaceC7853n
    public Path getPath() {
        if (this.f24472g) {
            return this.f24466a;
        }
        this.f24466a.reset();
        if (this.f24468c) {
            this.f24472g = true;
            return this.f24466a;
        }
        Path path = (Path) this.f24470e.h();
        if (path == null) {
            return this.f24466a;
        }
        this.f24466a.set(path);
        this.f24466a.setFillType(Path.FillType.EVEN_ODD);
        this.f24473h.m25890b(this.f24466a);
        this.f24472g = true;
        return this.f24466a;
    }

    public C7858s(LottieDrawable lottieDrawable, AbstractC3160a abstractC3160a, C5789l c5789l) {
        this.f24467b = c5789l.m19399b();
        this.f24468c = c5789l.m19401d();
        this.f24469d = lottieDrawable;
        m mVarMo19064a = c5789l.m19400c().mo19064a();
        this.f24470e = mVarMo19064a;
        abstractC3160a.m6210i(mVarMo19064a);
        mVarMo19064a.a(this);
    }

    /* renamed from: e */
    public void m25926e() {
        m25925b();
    }
}
