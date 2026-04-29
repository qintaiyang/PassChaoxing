package p1140z;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0012m;
import p531e0.C32681l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41814s implements InterfaceC41809n, AbstractC0000a.b {

    /* renamed from: b */
    public final String f151727b;

    /* renamed from: c */
    public final boolean f151728c;

    /* renamed from: d */
    public final LottieDrawable f151729d;

    /* renamed from: e */
    public final C0012m f151730e;

    /* renamed from: f */
    @Nullable
    public List<InterfaceC41815t> f151731f;

    /* renamed from: g */
    public boolean f151732g;

    /* renamed from: a */
    public final Path f151726a = new Path();

    /* renamed from: h */
    public final C41797b f151733h = new C41797b();

    /* renamed from: b */
    private void m169098b() {
        this.f151732g = false;
        this.f151729d.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // p1140z.InterfaceC41798c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9497f(List<InterfaceC41798c> list, List<InterfaceC41798c> list2) {
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC41798c interfaceC41798c = list.get(i11);
            if (interfaceC41798c instanceof C41817v) {
                C41817v c41817v = (C41817v) interfaceC41798c;
                if (c41817v.m169103j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f151733h.m169070a(c41817v);
                    c41817v.m169099b(this);
                } else if (interfaceC41798c instanceof InterfaceC41815t) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((InterfaceC41815t) interfaceC41798c);
                }
            }
        }
        this.f151730e.m66q(arrayList);
    }

    @Override // p1140z.InterfaceC41798c
    public String getName() {
        return this.f151727b;
    }

    @Override // p1140z.InterfaceC41809n
    public Path getPath() {
        if (this.f151732g) {
            return this.f151726a;
        }
        this.f151726a.reset();
        if (this.f151728c) {
            this.f151732g = true;
            return this.f151726a;
        }
        Path pathMo24h = this.f151730e.mo24h();
        if (pathMo24h == null) {
            return this.f151726a;
        }
        this.f151726a.set(pathMo24h);
        this.f151726a.setFillType(Path.FillType.EVEN_ODD);
        this.f151733h.m169071b(this.f151726a);
        this.f151732g = true;
        return this.f151726a;
    }

    public C41814s(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a, C32681l c32681l) {
        this.f151727b = c32681l.m132881b();
        this.f151728c = c32681l.m132883d();
        this.f151729d = lottieDrawable;
        C0012m c0012mMo131785a = c32681l.m132882c().mo131785a();
        this.f151730e = c0012mMo131785a;
        abstractC3685a.m9498i(c0012mMo131785a);
        c0012mMo131785a.m17a(this);
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        m169098b();
    }
}
