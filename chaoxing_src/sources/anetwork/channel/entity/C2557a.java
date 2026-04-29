package anetwork.channel.entity;

import p050m.InterfaceC2884a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2557a implements InterfaceC2884a {

    /* renamed from: a */
    public final String f1869a;

    /* renamed from: b */
    public final String f1870b;

    @Override // p050m.InterfaceC2884a
    public String getName() {
        return this.f1869a;
    }

    @Override // p050m.InterfaceC2884a
    public String getValue() {
        return this.f1870b;
    }

    public C2557a(String str, String str2) {
        if (str != null) {
            this.f1869a = str;
            this.f1870b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
