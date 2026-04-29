package p327r0;

import java.util.LinkedHashMap;
import java.util.Map;
import p272m0.InterfaceC6208d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC6208d(orders = {"type", "id", "bbox", "coordinates", "properties"}, typeName = "Feature")
/* renamed from: r0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6728a extends AbstractC6730c {

    /* renamed from: c */
    public String f20286c;

    /* renamed from: d */
    public AbstractC6730c f20287d;

    /* renamed from: e */
    public Map<String, String> f20288e;

    public C6728a() {
        super("Feature");
        this.f20288e = new LinkedHashMap();
    }

    /* renamed from: d */
    public AbstractC6730c m22138d() {
        return this.f20287d;
    }

    /* renamed from: e */
    public String m22139e() {
        return this.f20286c;
    }

    /* renamed from: f */
    public Map<String, String> m22140f() {
        return this.f20288e;
    }

    /* renamed from: g */
    public void m22141g(AbstractC6730c abstractC6730c) {
        this.f20287d = abstractC6730c;
    }

    /* renamed from: h */
    public void m22142h(String str) {
        this.f20286c = str;
    }

    /* renamed from: i */
    public void m22143i(Map<String, String> map) {
        this.f20288e = map;
    }
}
