package anetwork.channel.entity;

import p754m.InterfaceC37583g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2756d implements InterfaceC37583g {

    /* renamed from: a */
    public String f2616a;

    /* renamed from: b */
    public String f2617b;

    @Override // p754m.InterfaceC37583g
    public String getKey() {
        return this.f2616a;
    }

    @Override // p754m.InterfaceC37583g
    public String getValue() {
        return this.f2617b;
    }

    public C2756d(String str, String str2) {
        this.f2616a = str;
        this.f2617b = str2;
    }
}
