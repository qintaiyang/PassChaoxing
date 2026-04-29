package com.xiaomi.push;

import com.xiaomi.push.C32080hw;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ig */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32091ig extends C32080hw {

    /* renamed from: b */
    private static int f123777b = 10000;

    /* renamed from: c */
    private static int f123778c = 10000;

    /* renamed from: d */
    private static int f123779d = 10000;

    /* renamed from: e */
    private static int f123780e = 10485760;

    /* renamed from: f */
    private static int f123781f = 104857600;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ig$a */
    public static class a extends C32080hw.a {
        public a() {
            super(false, true);
        }

        public a(boolean z11, boolean z12, int i11) {
            super(z11, z12, i11);
        }

        @Override // com.xiaomi.push.C32080hw.a, com.xiaomi.push.InterfaceC32087ic
        /* renamed from: a */
        public AbstractC32085ia mo130508a(AbstractC32095ik abstractC32095ik) {
            C32091ig c32091ig = new C32091ig(abstractC32095ik, ((C32080hw.a) this).f123752a, this.f123753b);
            int i11 = ((C32080hw.a) this).f123751a;
            if (i11 != 0) {
                c32091ig.m130498b(i11);
            }
            return c32091ig;
        }
    }

    @Override // com.xiaomi.push.C32080hw, com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32083hz mo130477a() throws C32078hu {
        byte bMo130471a = mo130471a();
        byte bMo130471a2 = mo130471a();
        int iMo130473a = mo130473a();
        if (iMo130473a <= f123777b) {
            return new C32083hz(bMo130471a, bMo130471a2, iMo130473a);
        }
        throw new C32086ib(3, "Thrift map size " + iMo130473a + " out of range!");
    }

    public C32091ig(AbstractC32095ik abstractC32095ik, boolean z11, boolean z12) {
        super(abstractC32095ik, z11, z12);
    }

    @Override // com.xiaomi.push.C32080hw, com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32082hy mo130476a() throws C32078hu {
        byte bMo130471a = mo130471a();
        int iMo130473a = mo130473a();
        if (iMo130473a <= f123778c) {
            return new C32082hy(bMo130471a, iMo130473a);
        }
        throw new C32086ib(3, "Thrift list size " + iMo130473a + " out of range!");
    }

    @Override // com.xiaomi.push.C32080hw, com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public C32089ie mo130478a() throws C32078hu {
        byte bMo130471a = mo130471a();
        int iMo130473a = mo130473a();
        if (iMo130473a <= f123779d) {
            return new C32089ie(bMo130471a, iMo130473a);
        }
        throw new C32086ib(3, "Thrift set size " + iMo130473a + " out of range!");
    }

    @Override // com.xiaomi.push.C32080hw, com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public String mo130480a() throws C32078hu {
        int iMo130473a = mo130473a();
        if (iMo130473a <= f123780e) {
            if (((AbstractC32085ia) this).f123771a.mo130550b() >= iMo130473a) {
                try {
                    String str = new String(((AbstractC32085ia) this).f123771a.mo130548a(), ((AbstractC32085ia) this).f123771a.mo130549a_(), iMo130473a, "UTF-8");
                    ((AbstractC32085ia) this).f123771a.mo130546a(iMo130473a);
                    return str;
                } catch (UnsupportedEncodingException unused) {
                    throw new C32078hu("JVM DOES NOT SUPPORT UTF-8");
                }
            }
            return m130481a(iMo130473a);
        }
        throw new C32086ib(3, "Thrift string size " + iMo130473a + " out of range!");
    }

    @Override // com.xiaomi.push.C32080hw, com.xiaomi.push.AbstractC32085ia
    /* renamed from: a */
    public ByteBuffer mo130482a() throws C32078hu {
        int iMo130473a = mo130473a();
        if (iMo130473a <= f123781f) {
            m130500c(iMo130473a);
            if (((AbstractC32085ia) this).f123771a.mo130550b() >= iMo130473a) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(((AbstractC32085ia) this).f123771a.mo130548a(), ((AbstractC32085ia) this).f123771a.mo130549a_(), iMo130473a);
                ((AbstractC32085ia) this).f123771a.mo130546a(iMo130473a);
                return byteBufferWrap;
            }
            byte[] bArr = new byte[iMo130473a];
            ((AbstractC32085ia) this).f123771a.m130552b(bArr, 0, iMo130473a);
            return ByteBuffer.wrap(bArr);
        }
        throw new C32086ib(3, "Thrift binary size " + iMo130473a + " out of range!");
    }
}
