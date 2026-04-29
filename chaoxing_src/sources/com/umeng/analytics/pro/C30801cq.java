package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C30812da;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30801cq {

    /* renamed from: a */
    private final ByteArrayOutputStream f118179a;

    /* renamed from: b */
    private final C30830ds f118180b;

    /* renamed from: c */
    private AbstractC30818dg f118181c;

    public C30801cq() {
        this(new C30812da.a());
    }

    /* renamed from: a */
    public byte[] m125480a(InterfaceC30792ch interfaceC30792ch) throws C30798cn {
        this.f118179a.reset();
        interfaceC30792ch.write(this.f118181c);
        return this.f118179a.toByteArray();
    }

    public C30801cq(InterfaceC30820di interfaceC30820di) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f118179a = byteArrayOutputStream;
        C30830ds c30830ds = new C30830ds(byteArrayOutputStream);
        this.f118180b = c30830ds;
        this.f118181c = interfaceC30820di.mo125561a(c30830ds);
    }

    /* renamed from: b */
    public String m125481b(InterfaceC30792ch interfaceC30792ch) throws C30798cn {
        return new String(m125480a(interfaceC30792ch));
    }

    /* renamed from: a */
    public String m125479a(InterfaceC30792ch interfaceC30792ch, String str) throws C30798cn {
        try {
            return new String(m125480a(interfaceC30792ch), str);
        } catch (UnsupportedEncodingException unused) {
            throw new C30798cn("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }
}
