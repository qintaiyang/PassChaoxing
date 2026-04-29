package com.xiaomi.push;

import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bf */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31901bf extends JSONArray implements InterfaceC31900be {

    /* renamed from: a */
    private int f122041a = 2;

    @Override // com.xiaomi.push.InterfaceC31900be
    /* renamed from: a */
    public int mo128785a() {
        return this.f122041a + (length() - 1);
    }

    @Override // org.json.JSONArray
    public JSONArray put(Object obj) {
        if (obj instanceof InterfaceC31900be) {
            this.f122041a += ((InterfaceC31900be) obj).mo128785a();
        }
        return super.put(obj);
    }
}
