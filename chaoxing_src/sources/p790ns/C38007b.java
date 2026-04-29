package p790ns;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ns.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38007b {

    /* renamed from: b */
    public static C38007b f140418b = null;

    /* renamed from: c */
    public static final String f140419c = "searchPickUnitListCache";

    /* renamed from: a */
    public Map<String, Object> f140420a = new HashMap();

    /* renamed from: b */
    public static C38007b m156584b() {
        if (f140418b == null) {
            f140418b = new C38007b();
        }
        return f140418b;
    }

    /* renamed from: a */
    public void m156585a() {
        this.f140420a.clear();
        f140418b = null;
    }

    /* renamed from: c */
    public Object m156586c(String id2) {
        Map<String, Object> map = this.f140420a;
        if (map == null) {
            return null;
        }
        return map.remove(id2);
    }

    /* renamed from: d */
    public Object m156587d(String id2) {
        Map<String, Object> map = this.f140420a;
        if (map == null) {
            return null;
        }
        return map.get(id2);
    }

    /* renamed from: e */
    public void m156588e(String id2, Object object) {
        this.f140420a.put(id2, object);
    }
}
