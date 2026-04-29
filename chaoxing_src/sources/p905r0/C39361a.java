package p905r0;

import java.util.LinkedHashMap;
import java.util.Map;
import me.C37737b;
import p755m0.InterfaceC37589d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37589d(orders = {"type", "id", "bbox", "coordinates", C37737b.f139187u}, typeName = "Feature")
/* renamed from: r0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39361a extends AbstractC39363c {

    /* renamed from: c */
    public String f143099c;

    /* renamed from: d */
    public AbstractC39363c f143100d;

    /* renamed from: e */
    public Map<String, String> f143101e;

    public C39361a() {
        super("Feature");
        this.f143101e = new LinkedHashMap();
    }

    /* renamed from: d */
    public AbstractC39363c m160113d() {
        return this.f143100d;
    }

    /* renamed from: e */
    public String m160114e() {
        return this.f143099c;
    }

    /* renamed from: f */
    public Map<String, String> m160115f() {
        return this.f143101e;
    }

    /* renamed from: g */
    public void m160116g(AbstractC39363c abstractC39363c) {
        this.f143100d = abstractC39363c;
    }

    /* renamed from: h */
    public void m160117h(String str) {
        this.f143099c = str;
    }

    /* renamed from: i */
    public void m160118i(Map<String, String> map) {
        this.f143101e = map;
    }
}
