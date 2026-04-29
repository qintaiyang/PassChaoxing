package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4447j extends AbstractC4428a {

    /* renamed from: g */
    public InterfaceC4444g f9533g;

    public C4447j(InterfaceC4444g interfaceC4444g, Method method, int i11, String str, byte[] bArr, boolean z11) {
        super(method, i11, str, bArr, "application/x-www-form-urlencoded", z11);
        this.f9533g = interfaceC4444g;
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC4459v
    /* renamed from: a */
    public final Object mo11818a() throws ExecutionException, InterruptedException {
        C4452o c4452o = new C4452o(this.f9533g.mo11812a());
        c4452o.m11835a(this.f9502b);
        c4452o.m11831a(this.f9505e);
        c4452o.m11834a(this.f9506f);
        c4452o.m11832a("id", String.valueOf(this.f9504d));
        c4452o.m11832a("operationType", this.f9503c);
        c4452o.m11832a("gzip", String.valueOf(this.f9533g.mo11815d()));
        c4452o.m11833a(new BasicHeader("uuid", UUID.randomUUID().toString()));
        List<Header> listM11796b = this.f9533g.mo11814c().m11796b();
        if (listM11796b != null && !listM11796b.isEmpty()) {
            Iterator<Header> it = listM11796b.iterator();
            while (it.hasNext()) {
                c4452o.m11833a(it.next());
            }
        }
        Thread.currentThread().getId();
        c4452o.toString();
        try {
            C4458u c4458u = this.f9533g.mo11813b().mo11798a(c4452o).get();
            if (c4458u != null) {
                return c4458u.m11866b();
            }
            throw new RpcException((Integer) 9, "response is null");
        } catch (InterruptedException e11) {
            throw new RpcException(13, "", e11);
        } catch (CancellationException e12) {
            throw new RpcException(13, "", e12);
        } catch (ExecutionException e13) {
            Throwable cause = e13.getCause();
            if (cause == null || !(cause instanceof HttpException)) {
                throw new RpcException(9, "", e13);
            }
            HttpException httpException = (HttpException) cause;
            int code = httpException.getCode();
            switch (code) {
                case 1:
                    code = 2;
                    break;
                case 2:
                    code = 3;
                    break;
                case 3:
                    code = 4;
                    break;
                case 4:
                    code = 5;
                    break;
                case 5:
                    code = 6;
                    break;
                case 6:
                    code = 7;
                    break;
                case 7:
                    code = 8;
                    break;
                case 8:
                    code = 15;
                    break;
                case 9:
                    code = 16;
                    break;
            }
            throw new RpcException(Integer.valueOf(code), httpException.getMsg());
        }
    }
}
