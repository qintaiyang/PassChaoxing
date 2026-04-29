package p519dn;

import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dn.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32633a {

    /* renamed from: a */
    public List<ResourceLog> f126025a = new ArrayList(0);

    /* renamed from: b */
    public List<ResourceLog> f126026b = new ArrayList(0);

    /* renamed from: c */
    public int f126027c;

    /* renamed from: a */
    public List<ResourceLog> m132628a() {
        ArrayList arrayList = new ArrayList();
        List<ResourceLog> list = this.f126025a;
        if (list != null) {
            arrayList.addAll(list);
        }
        List<ResourceLog> list2 = this.f126026b;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    /* renamed from: b */
    public List<ResourceLog> m132629b() {
        return this.f126025a;
    }

    /* renamed from: c */
    public int m132630c() {
        return this.f126027c;
    }

    /* renamed from: d */
    public List<ResourceLog> m132631d() {
        return this.f126026b;
    }

    /* renamed from: e */
    public void m132632e(List<ResourceLog> commonList) {
        this.f126025a = commonList;
    }

    /* renamed from: f */
    public void m132633f(int commonTotalCount) {
        this.f126027c = commonTotalCount;
    }

    /* renamed from: g */
    public void m132634g(List<ResourceLog> recentList) {
        this.f126026b = recentList;
    }
}
