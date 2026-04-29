package com.alipay.android.phone.mrpc.core.p077a;

import com.alipay.android.phone.mrpc.core.RpcException;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;
import p389x1.C7730e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3906d extends AbstractC3903a {
    @Override // com.alipay.android.phone.mrpc.core.p077a.InterfaceC3905c
    /* renamed from: a */
    public final Object mo8509a() throws JSONException {
        try {
            String str = new String(this.f7781b);
            Thread.currentThread().getId();
            JSONObject jSONObject = new JSONObject(str);
            int i9 = jSONObject.getInt(C6276i.f19318a);
            if (i9 == 1000) {
                return this.f7780a == String.class ? jSONObject.optString(C6276i.f19320c) : C7730e.m25344b(jSONObject.optString(C6276i.f19320c), this.f7780a);
            }
            throw new RpcException(Integer.valueOf(i9), jSONObject.optString("tips"));
        } catch (Exception e10) {
            StringBuilder sb = new StringBuilder("response  =");
            sb.append(new String(this.f7781b));
            sb.append(":");
            sb.append(e10);
            throw new RpcException((Integer) 10, sb.toString() == null ? "" : e10.getMessage());
        }
    }

    public C3906d(Type type, byte[] bArr) {
        super(type, bArr);
    }
}
