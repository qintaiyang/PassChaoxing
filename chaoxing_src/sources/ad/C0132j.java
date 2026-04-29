package ad;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1152zc.C41924e;
import p682jd.C35135a;
import p682jd.C35136b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ad.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0132j implements InterfaceC0123a {

    /* renamed from: a */
    public static final String f404a = "version_theme";

    /* renamed from: b */
    public static final List<String> f405b;

    static {
        ArrayList arrayList = new ArrayList();
        f405b = arrayList;
        arrayList.add("trime.yaml");
        arrayList.add("trime_keyboards.yaml");
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: a */
    public int mo620a() {
        return C35136b.m139316c(f404a, 0);
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: b */
    public boolean mo621b(Context context, boolean z11) {
        File file = new File(C41924e.m169615b().m169625j());
        if (!file.exists()) {
            file.mkdirs();
        }
        if (z11 || mo620a() != 2) {
            boolean zM139309b = C35135a.m139309b(context, C0128f.f382h, f405b, file.getAbsolutePath());
            if (zM139309b) {
                m635d();
                C35136b.m139321h(f404a, 2);
            }
            return zM139309b;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : f405b) {
            if (!new File(file, str).exists()) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        return C35135a.m139309b(context, C0128f.f382h, arrayList, file.getAbsolutePath());
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: c */
    public boolean mo622c() {
        String str = C41924e.m169615b().m169625j() + "/build";
        Iterator<String> it = f405b.iterator();
        boolean zExists = true;
        while (it.hasNext()) {
            zExists &= new File(str, it.next()).exists();
        }
        return zExists;
    }

    /* renamed from: d */
    public final void m635d() {
        String str = C41924e.m169615b().m169625j() + "/build";
        Iterator<String> it = f405b.iterator();
        while (it.hasNext()) {
            File file = new File(str, it.next());
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
