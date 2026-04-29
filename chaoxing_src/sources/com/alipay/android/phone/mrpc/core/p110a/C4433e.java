package com.alipay.android.phone.mrpc.core.p110a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Objects;
import okhttp3.HttpUrl;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;
import p1070x1.C41270f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4433e extends AbstractC4430b {

    /* renamed from: c */
    public int f9511c;

    /* renamed from: d */
    public Object f9512d;

    @Override // com.alipay.android.phone.mrpc.core.p110a.InterfaceC4434f
    /* renamed from: a */
    public final void mo11792a(Object obj) {
        this.f9512d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p110a.InterfaceC4434f
    /* renamed from: a */
    public final byte[] mo11793a() {
        try {
            ArrayList arrayList = new ArrayList();
            Object obj = this.f9512d;
            if (obj != null) {
                arrayList.add(new BasicNameValuePair("extParam", C41270f.m167041a(obj)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f9509a));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f9511c);
            arrayList.add(new BasicNameValuePair("id", sb2.toString()));
            Objects.toString(this.f9510b);
            Object obj2 = this.f9510b;
            arrayList.add(new BasicNameValuePair("requestData", obj2 == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : C41270f.m167041a(obj2)));
            return URLEncodedUtils.format(arrayList, "utf-8").getBytes();
        } catch (Exception e11) {
            StringBuilder sb3 = new StringBuilder("request  =");
            sb3.append(this.f9510b);
            sb3.append(Constants.COLON_SEPARATOR);
            sb3.append(e11);
            throw new RpcException(9, sb3.toString() == null ? "" : e11.getMessage(), e11);
        }
    }

    public C4433e(int i11, String str, Object obj) {
        super(str, obj);
        this.f9511c = i11;
    }
}
