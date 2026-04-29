package com.alipay.android.phone.mrpc.core.p077a;

import com.alipay.android.phone.mrpc.core.RpcException;
import java.util.ArrayList;
import java.util.Objects;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;
import p389x1.C7731f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3907e extends AbstractC3904b {

    /* renamed from: c */
    public int f7784c;

    /* renamed from: d */
    public Object f7785d;

    @Override // com.alipay.android.phone.mrpc.core.p077a.InterfaceC3908f
    /* renamed from: a */
    public final void mo8510a(Object obj) {
        this.f7785d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p077a.InterfaceC3908f
    /* renamed from: a */
    public final byte[] mo8511a() {
        try {
            ArrayList arrayList = new ArrayList();
            Object obj = this.f7785d;
            if (obj != null) {
                arrayList.add(new BasicNameValuePair("extParam", C7731f.m25345a(obj)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f7782a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f7784c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            Objects.toString(this.f7783b);
            Object obj2 = this.f7783b;
            arrayList.add(new BasicNameValuePair("requestData", obj2 == null ? "[]" : C7731f.m25345a(obj2)));
            return URLEncodedUtils.format(arrayList, "utf-8").getBytes();
        } catch (Exception e10) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f7783b);
            sb2.append(":");
            sb2.append(e10);
            throw new RpcException(9, sb2.toString() == null ? "" : e10.getMessage(), e10);
        }
    }

    public C3907e(int i9, String str, Object obj) {
        super(str, obj);
        this.f7784c = i9;
    }
}
