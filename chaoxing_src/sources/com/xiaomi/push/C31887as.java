package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.as */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31887as {

    /* renamed from: a */
    public int f121992a;

    /* renamed from: a */
    public String f121993a;

    /* renamed from: a */
    public Map<String, String> f121994a = new HashMap();

    /* renamed from: a */
    public String m128660a() {
        return this.f121993a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f121992a), this.f121994a.toString(), this.f121993a);
    }
}
