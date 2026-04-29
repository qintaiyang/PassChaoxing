package o10;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38063p implements InterfaceC38067t {

    /* renamed from: a */
    public final String f140576a;

    @Override // o10.InterfaceC38067t
    /* renamed from: a */
    public String mo156740a() {
        return "restartIce";
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: b */
    public String mo156741b() {
        return C36707z.m150560v("{\"transportId\":\"" + this.f140576a + "\"}");
    }

    public C38063p(String transportId) {
        C35645f0.m144276p(transportId, "transportId");
        this.f140576a = transportId;
    }
}
