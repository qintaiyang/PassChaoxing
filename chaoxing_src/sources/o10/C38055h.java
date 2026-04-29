package o10;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38055h implements InterfaceC38067t {

    /* renamed from: a */
    public final String f140556a;

    /* renamed from: b */
    public final int f140557b;

    /* renamed from: c */
    public final int f140558c;

    public C38055h(String consumerId, int i11, int i12) {
        C35645f0.m144276p(consumerId, "consumerId");
        this.f140556a = consumerId;
        this.f140557b = i11;
        this.f140558c = i12;
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: a */
    public String mo156740a() {
        return "setConsumerPreferredLayers";
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: b */
    public String mo156741b() {
        return C36707z.m150560v("{\"consumerId\":\"" + this.f140556a + "\",\"spatialLayer\":" + this.f140557b + ",\"temporalLayer\":" + this.f140558c + C37850f.f139769d);
    }
}
