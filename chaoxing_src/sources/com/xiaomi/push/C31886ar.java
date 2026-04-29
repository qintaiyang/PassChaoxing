package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ar */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31886ar implements InterfaceC31888at {

    /* renamed from: a */
    private final String f121990a;

    /* renamed from: b */
    private final String f121991b;

    @Override // com.xiaomi.push.InterfaceC31888at
    /* renamed from: a */
    public String mo128658a() {
        return this.f121990a;
    }

    @Override // com.xiaomi.push.InterfaceC31888at
    /* renamed from: b */
    public String mo128659b() {
        return this.f121991b;
    }

    public C31886ar(String str, String str2) {
        if (str != null) {
            this.f121990a = str;
            this.f121991b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
