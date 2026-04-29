package p1133ys;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ys.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41762c {

    /* renamed from: a */
    public C41760a f151466a;

    /* renamed from: b */
    public List<C41761b> f151467b;

    /* renamed from: c */
    public String f151468c;

    public C41762c(C41760a c41760a) {
        this(c41760a, null, null);
    }

    public C41762c(C41760a c41760a, List<C41761b> list) {
        this(c41760a, list, null);
    }

    /* renamed from: a */
    public String m168871a() {
        return this.f151468c;
    }

    /* renamed from: b */
    public C41760a m168872b() {
        return this.f151466a;
    }

    /* renamed from: c */
    public C41761b m168873c(String str) {
        List<C41761b> list = this.f151467b;
        if (list == null) {
            return null;
        }
        for (C41761b c41761b : list) {
            if (str.equals(c41761b.m168869a())) {
                return c41761b;
            }
        }
        return null;
    }

    /* renamed from: d */
    public List<C41761b> m168874d() {
        return this.f151467b;
    }

    public C41762c(C41760a c41760a, List<C41761b> list, String str) {
        this.f151466a = c41760a;
        this.f151467b = list;
        this.f151468c = str;
    }

    public C41762c(String str, String str2) {
        this.f151466a = C41760a.f151441b;
        this.f151467b = new ArrayList();
        this.f151467b.add(new C41761b(C41761b.f151458f, str));
        this.f151468c = str2;
    }
}
