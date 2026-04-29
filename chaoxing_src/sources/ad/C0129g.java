package ad;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1152zc.C41924e;
import p682jd.C35135a;
import p682jd.C35136b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ad.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0129g implements InterfaceC0123a {

    /* renamed from: a */
    public static final String f396a = "version_dict";

    /* renamed from: b */
    public static final List<String> f397b;

    /* renamed from: c */
    public static final String f398c = "dict.zip";

    /* renamed from: d */
    public static final List<String> f399d;

    static {
        ArrayList arrayList = new ArrayList();
        f397b = arrayList;
        arrayList.add("essay.txt");
        ArrayList arrayList2 = new ArrayList();
        f399d = arrayList2;
        arrayList2.add("luna_pinyin.extended.prism.bin");
        arrayList2.add("luna_pinyin.extended.reverse.bin");
        arrayList2.add("luna_pinyin.extended.table.bin");
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: a */
    public int mo620a() {
        return C35136b.m139316c(f396a, 0);
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: b */
    public boolean mo621b(Context context, boolean z11) throws IOException {
        File file = new File(C41924e.m169615b().m169625j());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(C41924e.m169615b().m169625j(), "build");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        boolean zM139312e = true;
        if (z11 || mo620a() != 2) {
            boolean zM139309b = C35135a.m139309b(context, C0128f.f380f, f397b, file.getAbsolutePath());
            boolean zM139312e2 = C35135a.m139312e(context, "rime/dict/dict.zip", file2.getAbsolutePath());
            if (!zM139309b || !zM139312e2) {
                return false;
            }
            C35136b.m139321h(f396a, 2);
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : f397b) {
            if (!new File(file, str).exists()) {
                arrayList.add(str);
            }
        }
        boolean zM139309b2 = C35135a.m139309b(context, C0128f.f380f, arrayList, file.getAbsolutePath());
        Iterator<String> it = f399d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!new File(file2, it.next()).exists()) {
                zM139312e = C35135a.m139312e(context, "rime/dict/dict.zip", file2.getAbsolutePath());
                break;
            }
        }
        return zM139309b2 & zM139312e;
    }

    @Override // ad.InterfaceC0123a
    /* renamed from: c */
    public boolean mo622c() {
        String strM169625j = C41924e.m169615b().m169625j();
        Iterator<String> it = f397b.iterator();
        boolean zExists = true;
        while (it.hasNext()) {
            zExists &= new File(strM169625j, it.next()).exists();
        }
        String str = C41924e.m169615b().m169625j() + File.separator + "build";
        Iterator<String> it2 = f399d.iterator();
        while (it2.hasNext()) {
            zExists &= new File(str, it2.next()).exists();
        }
        return zExists;
    }
}
