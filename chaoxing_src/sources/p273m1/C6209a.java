package p273m1;

import java.util.LinkedHashMap;
import java.util.Map;
import p398y0.InterfaceC7799e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7799e(orders = {"type", "id", "bbox", "coordinates", "properties"}, typeName = "Feature")
/* renamed from: m1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6209a extends AbstractC6211c {

    /* renamed from: c */
    public String f19106c;

    /* renamed from: d */
    public AbstractC6211c f19107d;

    /* renamed from: e */
    public Map<String, String> f19108e;

    public C6209a() {
        super("Feature");
        this.f19108e = new LinkedHashMap();
    }

    /* renamed from: d */
    public AbstractC6211c m20627d() {
        return this.f19107d;
    }

    /* renamed from: e */
    public String m20628e() {
        return this.f19106c;
    }

    /* renamed from: f */
    public Map<String, String> m20629f() {
        return this.f19108e;
    }

    /* renamed from: g */
    public void m20630g(AbstractC6211c abstractC6211c) {
        this.f19107d = abstractC6211c;
    }

    /* renamed from: h */
    public void m20631h(String str) {
        this.f19106c = str;
    }

    /* renamed from: i */
    public void m20632i(Map<String, String> map) {
        this.f19108e = map;
    }
}
