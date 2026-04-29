package anetwork.channel.entity;

import p754m.InterfaceC37577a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2753a implements InterfaceC37577a {

    /* renamed from: a */
    public final String f2599a;

    /* renamed from: b */
    public final String f2600b;

    @Override // p754m.InterfaceC37577a
    public String getName() {
        return this.f2599a;
    }

    @Override // p754m.InterfaceC37577a
    public String getValue() {
        return this.f2600b;
    }

    public C2753a(String str, String str2) {
        if (str != null) {
            this.f2599a = str;
            this.f2600b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
