package com.alipay.android.phone.mrpc.core;

import anet.channel.util.HttpConstant;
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
public final class C3921j extends AbstractC3902a {

    /* renamed from: g */
    public InterfaceC3918g f7806g;

    public C3921j(InterfaceC3918g interfaceC3918g, Method method, int i9, String str, byte[] bArr, boolean z9) {
        super(method, i9, str, bArr, "application/x-www-form-urlencoded", z9);
        this.f7806g = interfaceC3918g;
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3933v
    /* renamed from: a */
    public final Object mo8536a() throws ExecutionException, InterruptedException {
        C3926o c3926o = new C3926o(this.f7806g.mo8530a());
        c3926o.m8553a(this.f7775b);
        c3926o.m8549a(this.f7778e);
        c3926o.m8552a(this.f7779f);
        c3926o.m8550a("id", String.valueOf(this.f7777d));
        c3926o.m8550a("operationType", this.f7776c);
        c3926o.m8550a(HttpConstant.GZIP, String.valueOf(this.f7806g.mo8533d()));
        c3926o.m8551a(new BasicHeader("uuid", UUID.randomUUID().toString()));
        List<Header> listM8514b = this.f7806g.mo8532c().m8514b();
        if (listM8514b != null && !listM8514b.isEmpty()) {
            Iterator<Header> it = listM8514b.iterator();
            while (it.hasNext()) {
                c3926o.m8551a(it.next());
            }
        }
        Thread.currentThread().getId();
        c3926o.toString();
        try {
            C3932u c3932u = this.f7806g.mo8531b().mo8516a(c3926o).get();
            if (c3932u != null) {
                return c3932u.m8584b();
            }
            throw new RpcException((Integer) 9, "response is null");
        } catch (InterruptedException e10) {
            throw new RpcException(13, "", e10);
        } catch (CancellationException e11) {
            throw new RpcException(13, "", e11);
        } catch (ExecutionException e12) {
            Throwable cause = e12.getCause();
            if (cause == null || !(cause instanceof HttpException)) {
                throw new RpcException(9, "", e12);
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
