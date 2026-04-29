package com.vivo.push.restructure.request;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.request.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31757b<I extends InterfaceC31752b, O extends InterfaceC31752b> {

    /* renamed from: a */
    private AbstractC31749a<I, O> f121585a;

    /* renamed from: b */
    private InterfaceC31758c<O> f121586b;

    /* renamed from: c */
    private long f121587c;

    private C31757b(AbstractC31749a<I, O> abstractC31749a) {
        this.f121587c = 5000L;
        this.f121585a = abstractC31749a;
        if (abstractC31749a == null) {
            C31802u.m128138a(JosStatusCodes.RTN_CODE_PARAMS_ERROR, "Command object is null, please construct command first");
        }
    }

    /* renamed from: a */
    public final AbstractC31749a m127992a() {
        return this.f121585a;
    }

    /* renamed from: b */
    public final InterfaceC31758c m127993b() {
        return this.f121586b;
    }

    /* renamed from: c */
    public final long m127994c() {
        return this.f121587c;
    }

    private C31757b(AbstractC31749a<I, O> abstractC31749a, InterfaceC31758c<O> interfaceC31758c) {
        this(abstractC31749a);
        this.f121586b = interfaceC31758c;
    }

    public C31757b(AbstractC31749a<I, O> abstractC31749a, InterfaceC31758c<O> interfaceC31758c, byte b11) {
        this(abstractC31749a, interfaceC31758c);
        this.f121587c = 20000L;
    }
}
