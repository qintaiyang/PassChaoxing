package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C30812da;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ck */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30795ck {

    /* renamed from: a */
    private final AbstractC30818dg f118173a;

    /* renamed from: b */
    private final C30831dt f118174b;

    public C30795ck() {
        this(new C30812da.a());
    }

    /* renamed from: a */
    public void m125468a(InterfaceC30792ch interfaceC30792ch, byte[] bArr) throws C30798cn {
        try {
            this.f118174b.m125610a(bArr);
            interfaceC30792ch.read(this.f118173a);
        } finally {
            this.f118174b.m125612e();
            this.f118173a.mo125588B();
        }
    }

    /* renamed from: b */
    public Byte m125470b(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (Byte) m125463a((byte) 3, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    /* renamed from: c */
    public Double m125471c(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (Double) m125463a((byte) 4, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    /* renamed from: d */
    public Short m125472d(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (Short) m125463a((byte) 6, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    public C30795ck(InterfaceC30820di interfaceC30820di) {
        C30831dt c30831dt = new C30831dt();
        this.f118174b = c30831dt;
        this.f118173a = interfaceC30820di.mo125561a(c30831dt);
    }

    /* renamed from: j */
    private C30813db m125464j(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        this.f118174b.m125610a(bArr);
        int length = interfaceC30799coArr.length + 1;
        InterfaceC30799co[] interfaceC30799coArr2 = new InterfaceC30799co[length];
        int i11 = 0;
        interfaceC30799coArr2[0] = interfaceC30799co;
        int i12 = 0;
        while (i12 < interfaceC30799coArr.length) {
            int i13 = i12 + 1;
            interfaceC30799coArr2[i13] = interfaceC30799coArr[i12];
            i12 = i13;
        }
        this.f118173a.mo125544j();
        C30813db c30813dbMo125546l = null;
        while (i11 < length) {
            c30813dbMo125546l = this.f118173a.mo125546l();
            if (c30813dbMo125546l.f118254b == 0 || c30813dbMo125546l.f118255c > interfaceC30799coArr2[i11].mo125366a()) {
                return null;
            }
            if (c30813dbMo125546l.f118255c != interfaceC30799coArr2[i11].mo125366a()) {
                C30821dj.m125597a(this.f118173a, c30813dbMo125546l.f118254b);
                this.f118173a.mo125547m();
            } else {
                i11++;
                if (i11 < length) {
                    this.f118173a.mo125544j();
                }
            }
        }
        return c30813dbMo125546l;
    }

    /* renamed from: e */
    public Integer m125473e(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (Integer) m125463a((byte) 8, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    /* renamed from: f */
    public Long m125474f(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (Long) m125463a((byte) 10, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    /* renamed from: g */
    public String m125475g(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (String) m125463a((byte) 11, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    /* renamed from: h */
    public ByteBuffer m125476h(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (ByteBuffer) m125463a((byte) 100, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    /* renamed from: i */
    public Short m125477i(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        try {
            try {
                if (m125464j(bArr, interfaceC30799co, interfaceC30799coArr) != null) {
                    this.f118173a.mo125544j();
                    return Short.valueOf(this.f118173a.mo125546l().f118255c);
                }
                this.f118174b.m125612e();
                this.f118173a.mo125588B();
                return null;
            } catch (Exception e11) {
                throw new C30798cn(e11);
            }
        } finally {
            this.f118174b.m125612e();
            this.f118173a.mo125588B();
        }
    }

    /* renamed from: a */
    public void m125467a(InterfaceC30792ch interfaceC30792ch, String str, String str2) throws C30798cn {
        try {
            try {
                m125468a(interfaceC30792ch, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new C30798cn("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f118173a.mo125588B();
        }
    }

    /* renamed from: a */
    public void m125469a(InterfaceC30792ch interfaceC30792ch, byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        try {
            try {
                if (m125464j(bArr, interfaceC30799co, interfaceC30799coArr) != null) {
                    interfaceC30792ch.read(this.f118173a);
                }
            } catch (Exception e11) {
                throw new C30798cn(e11);
            }
        } finally {
            this.f118174b.m125612e();
            this.f118173a.mo125588B();
        }
    }

    /* renamed from: a */
    public Boolean m125465a(byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        return (Boolean) m125463a((byte) 2, bArr, interfaceC30799co, interfaceC30799coArr);
    }

    /* renamed from: a */
    private Object m125463a(byte b11, byte[] bArr, InterfaceC30799co interfaceC30799co, InterfaceC30799co... interfaceC30799coArr) throws C30798cn {
        try {
            try {
                C30813db c30813dbM125464j = m125464j(bArr, interfaceC30799co, interfaceC30799coArr);
                if (c30813dbM125464j != null) {
                    if (b11 != 2) {
                        if (b11 != 3) {
                            if (b11 != 4) {
                                if (b11 != 6) {
                                    if (b11 != 8) {
                                        if (b11 != 100) {
                                            if (b11 != 10) {
                                                if (b11 == 11 && c30813dbM125464j.f118254b == 11) {
                                                    return this.f118173a.mo125560z();
                                                }
                                            } else if (c30813dbM125464j.f118254b == 10) {
                                                return Long.valueOf(this.f118173a.mo125558x());
                                            }
                                        } else if (c30813dbM125464j.f118254b == 11) {
                                            return this.f118173a.mo125517A();
                                        }
                                    } else if (c30813dbM125464j.f118254b == 8) {
                                        return Integer.valueOf(this.f118173a.mo125557w());
                                    }
                                } else if (c30813dbM125464j.f118254b == 6) {
                                    return Short.valueOf(this.f118173a.mo125556v());
                                }
                            } else if (c30813dbM125464j.f118254b == 4) {
                                return Double.valueOf(this.f118173a.mo125559y());
                            }
                        } else if (c30813dbM125464j.f118254b == 3) {
                            return Byte.valueOf(this.f118173a.mo125555u());
                        }
                    } else if (c30813dbM125464j.f118254b == 2) {
                        return Boolean.valueOf(this.f118173a.mo125554t());
                    }
                }
                this.f118174b.m125612e();
                this.f118173a.mo125588B();
                return null;
            } catch (Exception e11) {
                throw new C30798cn(e11);
            }
        } finally {
            this.f118174b.m125612e();
            this.f118173a.mo125588B();
        }
    }

    /* renamed from: a */
    public void m125466a(InterfaceC30792ch interfaceC30792ch, String str) throws C30798cn {
        m125468a(interfaceC30792ch, str.getBytes());
    }
}
