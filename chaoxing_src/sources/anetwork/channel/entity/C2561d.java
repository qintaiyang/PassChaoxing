package anetwork.channel.entity;

import p271m.InterfaceC6202g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2561d implements InterfaceC6202g {

    /* renamed from: a */
    public String f1886a;

    /* renamed from: b */
    public String f1887b;

    @Override // p271m.InterfaceC6202g
    public String getKey() {
        return this.f1886a;
    }

    @Override // p271m.InterfaceC6202g
    public String getValue() {
        return this.f1887b;
    }

    public C2561d(String str, String str2) {
        this.f1886a = str;
        this.f1887b = str2;
    }
}
