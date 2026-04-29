package com.tencent.open.p451b;

import android.os.Bundle;
import java.io.Serializable;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30391c implements Serializable {

    /* renamed from: a */
    public final HashMap<String, String> f115685a;

    public C30391c(Bundle bundle) {
        this.f115685a = new HashMap<>();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                this.f115685a.put(str, bundle.getString(str));
            }
        }
    }

    public String toString() {
        return "BaseData{time=" + this.f115685a.get("time") + ", name=" + this.f115685a.get("interface_name") + '}';
    }

    public C30391c(HashMap<String, String> map) {
        this.f115685a = new HashMap<>(map);
    }
}
