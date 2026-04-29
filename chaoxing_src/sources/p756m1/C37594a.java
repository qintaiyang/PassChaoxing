package p756m1;

import java.util.LinkedHashMap;
import java.util.Map;
import me.C37737b;
import p1106y0.InterfaceC41506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC41506e(orders = {"type", "id", "bbox", "coordinates", C37737b.f139187u}, typeName = "Feature")
/* renamed from: m1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37594a extends AbstractC37596c {

    /* renamed from: c */
    public String f138590c;

    /* renamed from: d */
    public AbstractC37596c f138591d;

    /* renamed from: e */
    public Map<String, String> f138592e;

    public C37594a() {
        super("Feature");
        this.f138592e = new LinkedHashMap();
    }

    /* renamed from: d */
    public AbstractC37596c m154520d() {
        return this.f138591d;
    }

    /* renamed from: e */
    public String m154521e() {
        return this.f138590c;
    }

    /* renamed from: f */
    public Map<String, String> m154522f() {
        return this.f138592e;
    }

    /* renamed from: g */
    public void m154523g(AbstractC37596c abstractC37596c) {
        this.f138591d = abstractC37596c;
    }

    /* renamed from: h */
    public void m154524h(String str) {
        this.f138590c = str;
    }

    /* renamed from: i */
    public void m154525i(Map<String, String> map) {
        this.f138592e = map;
    }
}
