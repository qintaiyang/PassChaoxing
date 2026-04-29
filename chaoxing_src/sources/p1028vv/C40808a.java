package p1028vv;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40808a {

    /* renamed from: a */
    public String f148578a;

    /* renamed from: b */
    public List<a> f148579b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vv.a$a */
    public static abstract class a {

        /* renamed from: a */
        public static final int f148580a = 0;

        /* renamed from: b */
        public static final int f148581b = 1;

        /* renamed from: c */
        public static final int f148582c = 2;

        /* renamed from: a */
        public abstract int mo165756a();
    }

    /* renamed from: f */
    public static C40808a m165747f(String attachment) {
        C40808a c40808a = new C40808a();
        c40808a.m165750a(new C40810c(attachment));
        return c40808a;
    }

    /* renamed from: g */
    public static C40808a m165748g(String text) {
        C40808a c40808a = new C40808a();
        c40808a.m165750a(new C40811d(text));
        return c40808a;
    }

    /* renamed from: h */
    public static C40808a m165749h(String text) {
        C40808a c40808a = new C40808a();
        c40808a.m165750a(new C40812e(text));
        return c40808a;
    }

    /* renamed from: a */
    public void m165750a(a item) {
        this.f148579b.add(item);
    }

    /* renamed from: b */
    public void m165751b() {
        List<a> list = this.f148579b;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f148579b.clear();
    }

    /* renamed from: c */
    public a m165752c(int index) {
        return this.f148579b.get(index);
    }

    /* renamed from: d */
    public int m165753d() {
        return this.f148579b.size();
    }

    /* renamed from: e */
    public String m165754e() {
        return this.f148578a;
    }

    /* renamed from: i */
    public void m165755i(String label) {
        this.f148578a = label;
    }
}
