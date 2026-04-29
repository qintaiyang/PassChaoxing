package com.alipay.android.phone.mrpc.core.p110a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Type;
import org.json.JSONObject;
import p1070x1.C41269e;
import p774n2.C37853i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4432d extends AbstractC4429a {
    @Override // com.alipay.android.phone.mrpc.core.p110a.InterfaceC4431c
    /* renamed from: a */
    public final Object mo11791a() {
        try {
            String str = new String(this.f9508b);
            Thread.currentThread().getId();
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt(C37853i.f139777a);
            if (i11 == 1000) {
                return this.f9507a == String.class ? jSONObject.optString("result") : C41269e.m167040b(jSONObject.optString("result"), this.f9507a);
            }
            throw new RpcException(Integer.valueOf(i11), jSONObject.optString("tips"));
        } catch (Exception e11) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f9508b));
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(e11);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e11.getMessage());
        }
    }

    public C4432d(Type type, byte[] bArr) {
        super(type, bArr);
    }
}
