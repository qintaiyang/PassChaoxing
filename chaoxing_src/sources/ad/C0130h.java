package ad;

import android.content.Context;
import java.io.File;
import p1152zc.C41924e;
import p682jd.C35135a;
import p682jd.C35136b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ad.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0130h implements InterfaceC0123a {

    /* renamed from: a */
    public static final String f400a = "version_opencc";

    @Override // ad.InterfaceC0123a
    /* renamed from: c */
    public boolean mo622c() {
        return true;
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: a */
    public int mo620a() {
        return C35136b.m139316c(f400a, 0);
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: b */
    public boolean mo621b(Context context, boolean z11) {
        File file = new File(C41924e.m169615b().m169625j(), "opencc");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!z11 && mo620a() == 1) {
            return true;
        }
        boolean zM139310c = C35135a.m139310c(context, C0128f.f381g, file.getAbsolutePath());
        if (zM139310c) {
            C35136b.m139321h(f400a, 1);
        }
        return zM139310c;
    }
}
