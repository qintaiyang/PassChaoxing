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
/* renamed from: ad.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0131i implements InterfaceC0123a {

    /* renamed from: a */
    public static final String f401a = "version_schema";

    /* renamed from: b */
    public static final List<String> f402b;

    /* renamed from: c */
    public static final List<String> f403c;

    static {
        ArrayList arrayList = new ArrayList();
        f402b = arrayList;
        arrayList.add("default.yaml");
        arrayList.add("symbols.yaml");
        arrayList.add("luna_pinyin.schema.yaml");
        arrayList.add("pinyin.yaml");
        ArrayList arrayList2 = new ArrayList();
        f403c = arrayList2;
        arrayList2.add("default.yaml");
        arrayList2.add("luna_pinyin.schema.yaml");
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: a */
    public int mo620a() {
        return C35136b.m139316c(f401a, 0);
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: b */
    public boolean mo621b(Context context, boolean z11) {
        File file = new File(C41924e.m169615b().m169625j());
        if (!file.exists()) {
            file.mkdirs();
        }
        if (z11 || mo620a() != 1) {
            boolean zM139309b = C35135a.m139309b(context, C0128f.f382h, f402b, file.getAbsolutePath());
            if (zM139309b) {
                C35136b.m139321h(f401a, 1);
            }
            return zM139309b;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : f402b) {
            if (!new File(file.getAbsolutePath(), str).exists()) {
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
        String str = C41924e.m169615b().m169625j() + File.separator + "build";
        Iterator<String> it = f403c.iterator();
        boolean zExists = true;
        while (it.hasNext()) {
            zExists &= new File(str, it.next()).exists();
        }
        return zExists;
    }
}
