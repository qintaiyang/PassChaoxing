package md;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: md.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37732b {

    /* renamed from: b */
    public static C37732b f139161b;

    /* renamed from: a */
    public Map<String, Object> f139162a = new HashMap();

    /* renamed from: b */
    public static C37732b m155205b() {
        if (f139161b == null) {
            f139161b = new C37732b();
        }
        return f139161b;
    }

    /* renamed from: a */
    public void m155206a() {
        this.f139162a.clear();
        f139161b = null;
    }

    /* renamed from: c */
    public Object m155207c(String str) {
        Map<String, Object> map = this.f139162a;
        if (map == null) {
            return null;
        }
        return map.remove(str);
    }

    /* renamed from: d */
    public Object m155208d(String str) {
        Map<String, Object> map = this.f139162a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: e */
    public void m155209e(String str, Object obj) {
        this.f139162a.put(str, obj);
    }
}
