package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.InterfaceC3707u2;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import p179d1.InterfaceC5687r;
import p284n2.C6273f;
import p347t.C7227a;
import p379w1.C7585p2;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3713c0 {

    /* renamed from: l */
    public static Charset f7088l;

    /* renamed from: a */
    public final byte[] f7089a;

    /* renamed from: b */
    public final boolean f7090b;

    /* renamed from: c */
    public int f7091c;

    /* renamed from: d */
    public byte f7092d;

    /* renamed from: e */
    public int f7093e;

    /* renamed from: f */
    public byte f7094f;

    /* renamed from: g */
    public int f7095g;

    /* renamed from: h */
    public String f7096h;

    /* renamed from: j */
    public InterfaceC3707u2 f7098j;

    /* renamed from: k */
    public Map<Integer, String> f7099k = new HashMap();

    /* renamed from: i */
    public JSONWriter f7097i = JSONWriter.m6931R0();

    public C3713c0(byte[] bArr, boolean z9) {
        this.f7089a = bArr;
        this.f7090b = z9;
        m7836c();
    }

    /* renamed from: a */
    public static void m7834a(byte[] bArr) {
        System.out.println(new C3713c0(bArr, true).toString());
    }

    /* renamed from: b */
    public static void m7835b(byte[] bArr, InterfaceC3707u2 interfaceC3707u2) {
        System.out.println(new C3713c0(bArr, interfaceC3707u2, true).toString());
    }

    /* renamed from: c */
    public final void m7836c() {
        int iM7845l;
        int i9 = this.f7091c;
        byte[] bArr = this.f7089a;
        if (i9 >= bArr.length) {
            return;
        }
        int i10 = i9 + 1;
        this.f7091c = i10;
        byte b2 = bArr[i9];
        this.f7092d = b2;
        String strM7849p = null;
        if (b2 == -90) {
            m7838e(null);
            return;
        }
        if (b2 != 72) {
            if (b2 == -88) {
                int i11 = i9 + 2;
                this.f7091c = i11;
                int i12 = bArr[i10] << 8;
                int i13 = i9 + 3;
                this.f7091c = i13;
                int i14 = i12 + (bArr[i11] & 255);
                int i15 = i9 + 4;
                this.f7091c = i15;
                byte b10 = bArr[i13];
                int i16 = i9 + 5;
                this.f7091c = i16;
                byte b11 = bArr[i15];
                int i17 = i9 + 6;
                this.f7091c = i17;
                byte b12 = bArr[i16];
                int i18 = i9 + 7;
                this.f7091c = i18;
                byte b13 = bArr[i17];
                this.f7091c = i9 + 8;
                this.f7097i.mo6968U1(LocalDateTime.of(i14, b10, b11, b12, b13, bArr[i18], m7845l()));
                return;
            }
            if (b2 == -87) {
                int i19 = i9 + 2;
                this.f7091c = i19;
                int i20 = bArr[i10] << 8;
                int i21 = i9 + 3;
                this.f7091c = i21;
                int i22 = i20 + (bArr[i19] & 255);
                int i23 = i9 + 4;
                this.f7091c = i23;
                byte b14 = bArr[i21];
                this.f7091c = i9 + 5;
                this.f7097i.mo6967T1(LocalDate.of(i22, b14, bArr[i23]));
                return;
            }
            switch (b2) {
                case -112:
                    this.f7097i.mo7038u1((char) m7845l());
                    return;
                case -111:
                    int iM7845l2 = m7845l();
                    byte[] bArr2 = new byte[iM7845l2];
                    System.arraycopy(this.f7089a, this.f7091c, bArr2, 0, iM7845l2);
                    this.f7091c += iM7845l2;
                    this.f7097i.mo7026q1(bArr2);
                    return;
                case IMediaPlayer.MEDIA_ERROR_TIMED_OUT /* -110 */:
                    if (m7841h()) {
                        iM7845l = m7845l();
                    } else {
                        strM7849p = m7849p();
                        iM7845l = m7845l();
                        this.f7099k.put(Integer.valueOf(iM7845l), strM7849p);
                    }
                    if (!this.f7090b && this.f7089a[this.f7091c] == -90) {
                        if (strM7849p == null) {
                            strM7849p = m7840g(iM7845l);
                        }
                        this.f7091c++;
                        m7838e(strM7849p);
                        return;
                    }
                    this.f7097i.mo6994g1();
                    this.f7097i.mo6976Z1(C7585p2.f23450x);
                    this.f7097i.mo7042v1();
                    if (strM7849p == null) {
                        if (iM7845l >= 0) {
                            this.f7097i.mo7023p2("#" + iM7845l);
                        } else if (this.f7090b) {
                            this.f7097i.mo7023p2("#" + iM7845l);
                        } else {
                            this.f7097i.mo7023p2(this.f7098j.getName(-iM7845l));
                        }
                    } else if (this.f7090b) {
                        this.f7097i.mo7023p2(strM7849p + "#" + iM7845l);
                    } else {
                        this.f7097i.mo7023p2(strM7849p);
                    }
                    this.f7097i.mo6976Z1("@value");
                    this.f7097i.mo7042v1();
                    m7836c();
                    this.f7097i.mo6999i();
                    return;
                case -109:
                    m7839f();
                    return;
                default:
                    switch (b2) {
                        case -85:
                            break;
                        case -84:
                        case -83:
                            break;
                        default:
                            switch (b2) {
                                case -81:
                                    this.f7097i.mo6995g2();
                                    return;
                                case -80:
                                    this.f7097i.mo7029r1(false);
                                    return;
                                case -79:
                                    this.f7097i.mo7029r1(true);
                                    return;
                                case -78:
                                    this.f7097i.mo6947E1(0.0d);
                                    return;
                                case -77:
                                    this.f7097i.mo6947E1(1.0d);
                                    return;
                                case -76:
                                    this.f7097i.mo6947E1(m7846m());
                                    return;
                                case -75:
                                    this.f7091c = i9 + 9;
                                    this.f7097i.mo6947E1(Double.longBitsToDouble((bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56)));
                                    return;
                                case -74:
                                    this.f7097i.mo6955I1(m7845l());
                                    return;
                                case -73:
                                    int i24 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                                    this.f7091c = i9 + 5;
                                    this.f7097i.mo6955I1(Float.intBitsToFloat(i24));
                                    return;
                                case -72:
                                    this.f7097i.mo6942C1(BigDecimal.valueOf(m7846m()));
                                    return;
                                case -71:
                                    int iM7845l3 = m7845l();
                                    BigInteger bigIntegerM7844k = m7844k();
                                    this.f7097i.mo6942C1(iM7845l3 == 0 ? new BigDecimal(bigIntegerM7844k) : new BigDecimal(bigIntegerM7844k, iM7845l3));
                                    return;
                                case -70:
                                    this.f7097i.mo6964Q1(m7846m());
                                    return;
                                case -69:
                                    int iM7845l4 = m7845l();
                                    byte[] bArr3 = new byte[iM7845l4];
                                    System.arraycopy(this.f7089a, this.f7091c, bArr3, 0, iM7845l4);
                                    this.f7091c += iM7845l4;
                                    this.f7097i.m7018o1(new BigInteger(bArr3));
                                    return;
                                case -68:
                                    JSONWriter jSONWriter = this.f7097i;
                                    int i25 = i9 + 2;
                                    this.f7091c = i25;
                                    int i26 = bArr[i10] << 8;
                                    this.f7091c = i9 + 3;
                                    jSONWriter.mo6960M1((short) (i26 + (bArr[i25] & 255)));
                                    return;
                                case -67:
                                    JSONWriter jSONWriter2 = this.f7097i;
                                    this.f7091c = i9 + 2;
                                    jSONWriter2.mo6966S1(bArr[i10]);
                                    return;
                                case -66:
                                    break;
                                case -65:
                                    int i27 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                                    this.f7091c = i9 + 5;
                                    this.f7097i.mo6964Q1(i27);
                                    return;
                                default:
                                    switch (b2) {
                                        case 122:
                                            int iM7847n = m7847n();
                                            String str = new String(this.f7089a, this.f7091c, iM7847n, StandardCharsets.UTF_8);
                                            this.f7091c += iM7847n;
                                            this.f7097i.mo7023p2(str);
                                            return;
                                        case InterfaceC5687r.f17558k0 /* 123 */:
                                            int iM7847n2 = m7847n();
                                            String str2 = new String(this.f7089a, this.f7091c, iM7847n2, StandardCharsets.UTF_16);
                                            this.f7091c += iM7847n2;
                                            this.f7097i.mo7023p2(str2);
                                            return;
                                        case InterfaceC5687r.f17561l0 /* 124 */:
                                            int iM7847n3 = m7847n();
                                            String str3 = new String(this.f7089a, this.f7091c, iM7847n3, StandardCharsets.UTF_16LE);
                                            this.f7091c += iM7847n3;
                                            this.f7097i.mo7023p2(str3);
                                            return;
                                        case 125:
                                            int iM7847n4 = m7847n();
                                            String str4 = new String(this.f7089a, this.f7091c, iM7847n4, StandardCharsets.UTF_16BE);
                                            this.f7091c += iM7847n4;
                                            this.f7097i.mo7023p2(str4);
                                            return;
                                        case InterfaceC5687r.f17567n0 /* 126 */:
                                            if (f7088l == null) {
                                                f7088l = Charset.forName("GB18030");
                                            }
                                            int iM7847n5 = m7847n();
                                            String str5 = new String(this.f7089a, this.f7091c, iM7847n5, f7088l);
                                            this.f7091c += iM7847n5;
                                            this.f7097i.mo7023p2(str5);
                                            return;
                                        case Byte.MAX_VALUE:
                                            if (m7841h()) {
                                                int iM7845l5 = m7845l();
                                                if (!this.f7090b) {
                                                    this.f7097i.mo7023p2(m7840g(iM7845l5));
                                                    return;
                                                }
                                                this.f7097i.mo7023p2("#" + iM7845l5);
                                                return;
                                            }
                                            String strM7849p2 = m7849p();
                                            int iM7845l6 = m7845l();
                                            this.f7099k.put(Integer.valueOf(iM7845l6), strM7849p2);
                                            if (!this.f7090b) {
                                                this.f7097i.mo7023p2(strM7849p2);
                                                return;
                                            }
                                            this.f7097i.mo7023p2(strM7849p2 + "#" + iM7845l6);
                                            return;
                                        default:
                                            if (b2 >= -16 && b2 <= 47) {
                                                this.f7097i.mo6962O1(b2);
                                                return;
                                            }
                                            if (b2 >= -40 && b2 <= -17) {
                                                this.f7097i.mo6964Q1(b2 + 32);
                                                return;
                                            }
                                            if (b2 >= 48 && b2 <= 63) {
                                                int i28 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                                                this.f7091c = i9 + 2;
                                                this.f7097i.mo6962O1(i28 + (bArr[i10] & 255));
                                                return;
                                            }
                                            if (b2 >= 64 && b2 <= 71) {
                                                int i29 = (b2 + InterfaceC3351j.a.f6072G) << 16;
                                                int i30 = i9 + 2;
                                                this.f7091c = i30;
                                                int i31 = i29 + ((bArr[i10] & 255) << 8);
                                                this.f7091c = i9 + 3;
                                                this.f7097i.mo6962O1(i31 + (bArr[i30] & 255));
                                                return;
                                            }
                                            if (b2 >= -56 && b2 <= -41) {
                                                int i32 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
                                                this.f7091c = i9 + 2;
                                                this.f7097i.mo6962O1(i32 + (bArr[i10] & 255));
                                                return;
                                            }
                                            if (b2 >= -64 && b2 <= -57) {
                                                this.f7091c = i9 + 2;
                                                int i33 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
                                                this.f7091c = i9 + 3;
                                                this.f7097i.mo6964Q1(i33 + (bArr[r5] & 255));
                                                return;
                                            }
                                            if (b2 >= -108 && b2 <= -92) {
                                                m7837d();
                                                return;
                                            }
                                            if (b2 < 73 || b2 > 121) {
                                                throw new JSONException("not support type : " + C3347i.m7273M(this.f7092d) + ", offset " + this.f7091c);
                                            }
                                            int iM7847n6 = b2 == 121 ? m7847n() : b2 + InterfaceC3351j.a.f6064B;
                                            this.f7093e = iM7847n6;
                                            if (iM7847n6 < 0) {
                                                this.f7097i.mo7007k2("{\"$symbol\":");
                                                this.f7097i.mo6962O1(this.f7093e);
                                                this.f7097i.mo7007k2(C6273f.f19310d);
                                                return;
                                            } else {
                                                String str6 = new String(this.f7089a, this.f7091c, iM7847n6, StandardCharsets.US_ASCII);
                                                this.f7091c += this.f7093e;
                                                this.f7097i.mo7023p2(str6);
                                                return;
                                            }
                                    }
                            }
                    }
                    long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                    this.f7091c = i9 + 9;
                    this.f7097i.mo6964Q1(j9);
                    this.f7097i.mo6964Q1(j9);
                    return;
            }
        }
        int i34 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
        this.f7091c = i9 + 5;
        this.f7097i.mo6962O1(i34);
    }

    /* renamed from: d */
    public final void m7837d() {
        byte b2;
        byte b10 = this.f7092d;
        int iM7847n = b10 == -92 ? m7847n() : b10 + 108;
        if (iM7847n == 0) {
            this.f7097i.mo7007k2("[]");
            return;
        }
        if (iM7847n == 1) {
            this.f7092d = this.f7089a[this.f7091c];
            if (m7841h() || (b2 = this.f7092d) == -81 || (b2 >= 73 && b2 <= 120)) {
                this.f7097i.mo7007k2("[");
                m7836c();
                this.f7097i.mo7007k2("]");
                return;
            }
        }
        this.f7097i.mo6986d1();
        for (int i9 = 0; i9 < iM7847n; i9++) {
            if (i9 != 0) {
                this.f7097i.mo7045w1();
            }
            if (m7842i()) {
                m7839f();
            } else {
                m7836c();
            }
        }
        this.f7097i.mo6996h();
    }

    /* renamed from: e */
    public final void m7838e(String str) {
        if (str != null) {
            this.f7097i.mo6994g1();
            this.f7097i.mo6976Z1(C7585p2.f23450x);
            this.f7097i.mo7042v1();
            this.f7097i.mo7023p2(str);
        } else {
            if (this.f7089a[this.f7091c] == -91) {
                this.f7097i.mo7007k2("{}");
                this.f7091c++;
                return;
            }
            this.f7097i.mo6994g1();
        }
        int i9 = 0;
        while (true) {
            byte[] bArr = this.f7089a;
            int i10 = this.f7091c;
            byte b2 = bArr[i10];
            if (b2 == -109) {
                m7839f();
            } else {
                if (b2 == -91) {
                    this.f7091c = i10 + 1;
                    this.f7097i.mo6999i();
                    return;
                }
                if (b2 != Byte.MAX_VALUE) {
                    switch (b2) {
                        case -81:
                            this.f7097i.mo6989e2("null".toCharArray());
                            this.f7091c++;
                            break;
                        case -80:
                            this.f7091c = i10 + 1;
                            this.f7097i.mo6976Z1(C7227a.f22671k);
                            break;
                        case -79:
                            this.f7091c = i10 + 1;
                            this.f7097i.mo6976Z1(C7227a.f22670j);
                            break;
                        default:
                            if (!m7843j()) {
                                if (b2 >= -16 && b2 <= 72) {
                                    int iM7845l = m7845l();
                                    int iM7984l = iM7845l < 0 ? C3755z.m7984l(-iM7845l) + 1 : C3755z.m7984l(iM7845l);
                                    if (!this.f7097i.mo7053z0()) {
                                        byte[] bArr2 = new byte[iM7984l];
                                        C3755z.m7978f(iM7845l, iM7984l, bArr2);
                                        this.f7097i.mo6982b2(bArr2);
                                        break;
                                    } else {
                                        char[] cArr = new char[iM7984l];
                                        C3755z.m7979g(iM7845l, iM7984l, cArr);
                                        this.f7097i.mo6989e2(cArr);
                                        break;
                                    }
                                } else if ((b2 >= -40 && b2 <= -17) || b2 == -66) {
                                    long jM7846m = m7846m();
                                    int iM7985m = jM7846m < 0 ? C3755z.m7985m(-jM7846m) + 1 : C3755z.m7985m(jM7846m);
                                    char[] cArr2 = new char[iM7985m];
                                    C3755z.m7981i(jM7846m, iM7985m, cArr2);
                                    this.f7097i.mo6989e2(cArr2);
                                    break;
                                } else {
                                    if (i9 != 0) {
                                        this.f7097i.mo7045w1();
                                    }
                                    m7836c();
                                    break;
                                }
                            } else {
                                this.f7097i.mo6976Z1(m7849p());
                                break;
                            }
                            break;
                    }
                } else {
                    this.f7091c = i10 + 1;
                    if (m7841h()) {
                        int iM7845l2 = m7845l();
                        if (this.f7090b) {
                            this.f7097i.mo6976Z1("#" + iM7845l2);
                        } else {
                            String str2 = this.f7099k.get(Integer.valueOf(iM7845l2));
                            if (str2 == null) {
                                throw new JSONException("symbol not found " + iM7845l2);
                            }
                            this.f7097i.mo6976Z1(str2);
                        }
                    } else {
                        String strM7849p = m7849p();
                        int iM7845l3 = m7845l();
                        this.f7099k.put(Integer.valueOf(iM7845l3), strM7849p);
                        if (this.f7090b) {
                            this.f7097i.mo6976Z1(strM7849p + "#" + iM7845l3);
                        } else {
                            this.f7097i.mo6976Z1(strM7849p);
                        }
                    }
                }
            }
            i9++;
            this.f7097i.mo7042v1();
            if (m7842i()) {
                m7839f();
            } else {
                m7836c();
            }
        }
    }

    /* renamed from: f */
    public final void m7839f() {
        this.f7097i.mo7007k2("{\"$ref\":");
        String strM7848o = m7848o();
        this.f7097i.mo7023p2(strM7848o);
        if (!"#-1".equals(strM7848o)) {
            this.f7096h = strM7848o;
        }
        this.f7097i.mo7007k2(C6273f.f19310d);
    }

    /* renamed from: g */
    public String m7840g(int i9) {
        String name = i9 < 0 ? this.f7098j.getName(-i9) : this.f7099k.get(Integer.valueOf(i9));
        if (name != null) {
            return name;
        }
        throw new JSONException("symbol not found : " + i9);
    }

    /* renamed from: h */
    public boolean m7841h() {
        byte b2 = this.f7089a[this.f7091c];
        return (b2 >= -70 && b2 <= 72) || b2 == -83 || b2 == -84 || b2 == -85;
    }

    /* renamed from: i */
    public boolean m7842i() {
        int i9 = this.f7091c;
        byte[] bArr = this.f7089a;
        return i9 < bArr.length && bArr[i9] == -109;
    }

    /* renamed from: j */
    public boolean m7843j() {
        byte b2 = this.f7089a[this.f7091c];
        return b2 >= 73 && b2 <= 125;
    }

    /* renamed from: k */
    public BigInteger m7844k() {
        byte[] bArr = this.f7089a;
        int i9 = this.f7091c;
        int i10 = i9 + 1;
        this.f7091c = i10;
        byte b2 = bArr[i9];
        if (b2 >= -16 && b2 <= 47) {
            return BigInteger.valueOf(b2);
        }
        if (b2 >= 48 && b2 <= 63) {
            int i11 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
            this.f7091c = i9 + 2;
            return BigInteger.valueOf(i11 + (bArr[i10] & 255));
        }
        if (b2 >= 64 && b2 <= 71) {
            int i12 = (b2 + InterfaceC3351j.a.f6072G) << 16;
            this.f7091c = i9 + 2;
            int i13 = i12 + ((bArr[i10] & 255) << 8);
            this.f7091c = i9 + 3;
            return BigInteger.valueOf(i13 + (bArr[r5] & 255));
        }
        if (b2 != -111) {
            if (b2 == -66) {
                long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                this.f7091c = i9 + 9;
                return BigInteger.valueOf(j9);
            }
            if (b2 == 72) {
                int i14 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                this.f7091c = i9 + 5;
                return BigInteger.valueOf(i14);
            }
            switch (b2) {
                case -81:
                    return null;
                case -80:
                    return BigInteger.ZERO;
                case -79:
                    return BigInteger.ONE;
                default:
                    switch (b2) {
                        case -71:
                            int iM7845l = m7845l();
                            BigInteger bigIntegerM7844k = m7844k();
                            return (iM7845l == 0 ? new BigDecimal(bigIntegerM7844k) : new BigDecimal(bigIntegerM7844k, iM7845l)).toBigInteger();
                        case -70:
                            return BigInteger.valueOf(m7846m());
                        case -69:
                            break;
                        default:
                            throw new JSONException("not support type :" + ((int) b2));
                    }
            }
        }
        int iM7845l2 = m7845l();
        byte[] bArr2 = new byte[iM7845l2];
        System.arraycopy(this.f7089a, this.f7091c, bArr2, 0, iM7845l2);
        this.f7091c += iM7845l2;
        return new BigInteger(bArr2);
    }

    /* renamed from: l */
    public int m7845l() {
        byte[] bArr = this.f7089a;
        int i9 = this.f7091c;
        int i10 = i9 + 1;
        this.f7091c = i10;
        byte b2 = bArr[i9];
        if (b2 >= -16 && b2 <= 47) {
            return b2;
        }
        if (b2 >= 48 && b2 <= 63) {
            int i11 = (b2 + InterfaceC3351j.a.f6083R) << 8;
            this.f7091c = i9 + 2;
            return i11 + (bArr[i10] & 255);
        }
        if (b2 >= 64 && b2 <= 71) {
            int i12 = (b2 + InterfaceC3351j.a.f6072G) << 16;
            int i13 = i9 + 2;
            this.f7091c = i13;
            int i14 = i12 + ((bArr[i10] & 255) << 8);
            this.f7091c = i9 + 3;
            return i14 + (bArr[i13] & 255);
        }
        if (b2 == -84 || b2 == -83 || b2 == 72) {
            int i15 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
            this.f7091c = i9 + 5;
            return i15;
        }
        throw new JSONException("readInt32Value not support " + C3347i.m7273M(b2) + ", offset " + this.f7091c + "/" + this.f7089a.length);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0113  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long m7846m() {
        long j9;
        long j10;
        byte[] bArr = this.f7089a;
        int i9 = this.f7091c;
        int i10 = i9 + 1;
        this.f7091c = i10;
        byte b2 = bArr[i9];
        if (b2 >= -16 && b2 <= 47) {
            return b2;
        }
        if (b2 >= -40 && b2 <= -17) {
            return (b2 - InterfaceC3351j.a.f6086U) - 8;
        }
        if (b2 >= 48 && b2 <= 63) {
            int i11 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
            this.f7091c = i9 + 2;
            return i11 + (bArr[i10] & 255);
        }
        if (b2 >= -56 && b2 <= -41) {
            int i12 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
            this.f7091c = i9 + 2;
            return i12 + (bArr[i10] & 255);
        }
        if (b2 >= -64 && b2 <= -57) {
            this.f7091c = i9 + 2;
            int i13 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
            this.f7091c = i9 + 3;
            return i13 + (bArr[r5] & 255);
        }
        if (b2 != 72) {
            switch (b2) {
                case -85:
                    long j11 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                    this.f7091c = i9 + 9;
                    return j11;
                case -84:
                    j9 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                    this.f7091c = i9 + 5;
                    j10 = 1000;
                    return j9 * j10;
                case -83:
                    j9 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                    this.f7091c = i9 + 5;
                    j10 = 60000;
                    return j9 * j10;
                default:
                    switch (b2) {
                        case -68:
                            int i14 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                            this.f7091c = i9 + 3;
                            return i14;
                        case -67:
                            this.f7091c = i9 + 2;
                            return bArr[i10];
                        case -66:
                            break;
                        case -65:
                            break;
                        default:
                            throw new JSONException("readInt64Value not support " + C3347i.m7273M(b2) + ", offset " + this.f7091c + "/" + this.f7089a.length);
                    }
            }
        }
        int i15 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
        this.f7091c = i9 + 5;
        return i15;
    }

    /* renamed from: n */
    public int m7847n() {
        byte[] bArr = this.f7089a;
        int i9 = this.f7091c;
        int i10 = i9 + 1;
        this.f7091c = i10;
        byte b2 = bArr[i9];
        if (b2 >= -16 && b2 <= 47) {
            return b2;
        }
        if (b2 >= 64 && b2 <= 71) {
            int i11 = (b2 + InterfaceC3351j.a.f6072G) << 16;
            int i12 = i9 + 2;
            this.f7091c = i12;
            int i13 = i11 + ((bArr[i10] & 255) << 8);
            this.f7091c = i9 + 3;
            return i13 + (bArr[i12] & 255);
        }
        if (b2 >= -40 && b2 <= -17) {
            return b2 + 32;
        }
        if (b2 >= 48 && b2 <= 63) {
            int i14 = (b2 + InterfaceC3351j.a.f6083R) << 8;
            this.f7091c = i9 + 2;
            return i14 + (bArr[i10] & 255);
        }
        if (b2 != 72) {
            throw new JSONException("not support length type : " + ((int) b2));
        }
        int i15 = i9 + 2;
        this.f7091c = i15;
        int i16 = bArr[i10] << 24;
        int i17 = i9 + 3;
        this.f7091c = i17;
        int i18 = i16 + ((bArr[i15] & 255) << 16);
        int i19 = i9 + 4;
        this.f7091c = i19;
        int i20 = i18 + ((bArr[i17] & 255) << 8);
        this.f7091c = i9 + 5;
        return i20 + (bArr[i19] & 255);
    }

    /* renamed from: o */
    public String m7848o() {
        byte[] bArr = this.f7089a;
        int i9 = this.f7091c;
        if (bArr[i9] != -109) {
            return null;
        }
        this.f7091c = i9 + 1;
        if (m7843j()) {
            return m7849p();
        }
        throw new JSONException("reference not support input " + C3347i.m7273M(this.f7092d));
    }

    /* renamed from: p */
    public String m7849p() {
        Charset charset;
        byte[] bArr = this.f7089a;
        int i9 = this.f7091c;
        int i10 = i9 + 1;
        this.f7091c = i10;
        byte b2 = bArr[i9];
        this.f7094f = b2;
        if (b2 == -81) {
            return null;
        }
        this.f7095g = i10;
        if (b2 >= 73 && b2 <= 121) {
            if (b2 == 121) {
                this.f7093e = m7847n();
                this.f7095g = this.f7091c;
            } else {
                this.f7093e = b2 - 73;
            }
            charset = StandardCharsets.US_ASCII;
        } else if (b2 == 122) {
            this.f7093e = m7847n();
            this.f7095g = this.f7091c;
            charset = StandardCharsets.UTF_8;
        } else if (b2 == 123) {
            this.f7093e = m7847n();
            this.f7095g = this.f7091c;
            charset = StandardCharsets.UTF_16;
        } else if (b2 == 124) {
            this.f7093e = m7847n();
            this.f7095g = this.f7091c;
            charset = StandardCharsets.UTF_16LE;
        } else {
            if (b2 != 125) {
                if (b2 >= -16 && b2 <= 47) {
                    return Byte.toString(b2);
                }
                throw new JSONException("readString not support type " + C3347i.m7273M(this.f7094f) + ", offset " + this.f7091c + "/" + this.f7089a.length);
            }
            this.f7093e = m7847n();
            this.f7095g = this.f7091c;
            charset = StandardCharsets.UTF_16BE;
        }
        int i11 = this.f7093e;
        if (i11 < 0) {
            return this.f7098j.getName(-i11);
        }
        String str = new String(this.f7089a, this.f7091c, i11, charset);
        this.f7091c += this.f7093e;
        return str;
    }

    public String toString() {
        return this.f7097i.toString();
    }

    public C3713c0(byte[] bArr, InterfaceC3707u2 interfaceC3707u2, boolean z9) {
        this.f7089a = bArr;
        this.f7090b = z9;
        this.f7098j = interfaceC3707u2;
        m7836c();
    }
}
