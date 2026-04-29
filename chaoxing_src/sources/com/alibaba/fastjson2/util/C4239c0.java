package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.InterfaceC4233u2;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import p1035w1.C41018p2;
import p501d1.InterfaceC32369r;
import p774n2.C37850f;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4239c0 {

    /* renamed from: l */
    public static Charset f8815l;

    /* renamed from: a */
    public final byte[] f8816a;

    /* renamed from: b */
    public final boolean f8817b;

    /* renamed from: c */
    public int f8818c;

    /* renamed from: d */
    public byte f8819d;

    /* renamed from: e */
    public int f8820e;

    /* renamed from: f */
    public byte f8821f;

    /* renamed from: g */
    public int f8822g;

    /* renamed from: h */
    public String f8823h;

    /* renamed from: j */
    public InterfaceC4233u2 f8825j;

    /* renamed from: k */
    public Map<Integer, String> f8826k = new HashMap();

    /* renamed from: i */
    public JSONWriter f8824i = JSONWriter.m10213R0();

    public C4239c0(byte[] bArr, boolean z11) {
        this.f8816a = bArr;
        this.f8817b = z11;
        m11118c();
    }

    /* renamed from: a */
    public static void m11116a(byte[] bArr) {
        System.out.println(new C4239c0(bArr, true).toString());
    }

    /* renamed from: b */
    public static void m11117b(byte[] bArr, InterfaceC4233u2 interfaceC4233u2) {
        System.out.println(new C4239c0(bArr, interfaceC4233u2, true).toString());
    }

    /* renamed from: c */
    public final void m11118c() {
        int iM11127l;
        int i11 = this.f8818c;
        byte[] bArr = this.f8816a;
        if (i11 >= bArr.length) {
            return;
        }
        int i12 = i11 + 1;
        this.f8818c = i12;
        byte b11 = bArr[i11];
        this.f8819d = b11;
        String strM11131p = null;
        if (b11 == -90) {
            m11120e(null);
            return;
        }
        if (b11 != 72) {
            if (b11 == -88) {
                int i13 = i11 + 2;
                this.f8818c = i13;
                int i14 = bArr[i12] << 8;
                int i15 = i11 + 3;
                this.f8818c = i15;
                int i16 = i14 + (bArr[i13] & 255);
                int i17 = i11 + 4;
                this.f8818c = i17;
                byte b12 = bArr[i15];
                int i18 = i11 + 5;
                this.f8818c = i18;
                byte b13 = bArr[i17];
                int i19 = i11 + 6;
                this.f8818c = i19;
                byte b14 = bArr[i18];
                int i21 = i11 + 7;
                this.f8818c = i21;
                byte b15 = bArr[i19];
                this.f8818c = i11 + 8;
                this.f8824i.mo10250U1(LocalDateTime.of(i16, b12, b13, b14, b15, bArr[i21], m11127l()));
                return;
            }
            if (b11 == -87) {
                int i22 = i11 + 2;
                this.f8818c = i22;
                int i23 = bArr[i12] << 8;
                int i24 = i11 + 3;
                this.f8818c = i24;
                int i25 = i23 + (bArr[i22] & 255);
                int i26 = i11 + 4;
                this.f8818c = i26;
                byte b16 = bArr[i24];
                this.f8818c = i11 + 5;
                this.f8824i.mo10249T1(LocalDate.of(i25, b16, bArr[i26]));
                return;
            }
            switch (b11) {
                case -112:
                    this.f8824i.mo10320u1((char) m11127l());
                    return;
                case -111:
                    int iM11127l2 = m11127l();
                    byte[] bArr2 = new byte[iM11127l2];
                    System.arraycopy(this.f8816a, this.f8818c, bArr2, 0, iM11127l2);
                    this.f8818c += iM11127l2;
                    this.f8824i.mo10308q1(bArr2);
                    return;
                case -110:
                    if (m11123h()) {
                        iM11127l = m11127l();
                    } else {
                        strM11131p = m11131p();
                        iM11127l = m11127l();
                        this.f8826k.put(Integer.valueOf(iM11127l), strM11131p);
                    }
                    if (!this.f8817b && this.f8816a[this.f8818c] == -90) {
                        if (strM11131p == null) {
                            strM11131p = m11122g(iM11127l);
                        }
                        this.f8818c++;
                        m11120e(strM11131p);
                        return;
                    }
                    this.f8824i.mo10276g1();
                    this.f8824i.mo10258Z1(C41018p2.f149107x);
                    this.f8824i.mo10324v1();
                    if (strM11131p == null) {
                        if (iM11127l >= 0) {
                            this.f8824i.mo10305p2("#" + iM11127l);
                        } else if (this.f8817b) {
                            this.f8824i.mo10305p2("#" + iM11127l);
                        } else {
                            this.f8824i.mo10305p2(this.f8825j.getName(-iM11127l));
                        }
                    } else if (this.f8817b) {
                        this.f8824i.mo10305p2(strM11131p + "#" + iM11127l);
                    } else {
                        this.f8824i.mo10305p2(strM11131p);
                    }
                    this.f8824i.mo10258Z1("@value");
                    this.f8824i.mo10324v1();
                    m11118c();
                    this.f8824i.mo10281i();
                    return;
                case -109:
                    m11121f();
                    return;
                default:
                    switch (b11) {
                        case -85:
                            break;
                        case -84:
                        case -83:
                            break;
                        default:
                            switch (b11) {
                                case -81:
                                    this.f8824i.mo10277g2();
                                    return;
                                case -80:
                                    this.f8824i.mo10311r1(false);
                                    return;
                                case -79:
                                    this.f8824i.mo10311r1(true);
                                    return;
                                case -78:
                                    this.f8824i.mo10229E1(0.0d);
                                    return;
                                case -77:
                                    this.f8824i.mo10229E1(1.0d);
                                    return;
                                case -76:
                                    this.f8824i.mo10229E1(m11128m());
                                    return;
                                case -75:
                                    this.f8818c = i11 + 9;
                                    this.f8824i.mo10229E1(Double.longBitsToDouble((bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56)));
                                    return;
                                case -74:
                                    this.f8824i.mo10237I1(m11127l());
                                    return;
                                case -73:
                                    int i27 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                                    this.f8818c = i11 + 5;
                                    this.f8824i.mo10237I1(Float.intBitsToFloat(i27));
                                    return;
                                case -72:
                                    this.f8824i.mo10224C1(BigDecimal.valueOf(m11128m()));
                                    return;
                                case -71:
                                    int iM11127l3 = m11127l();
                                    BigInteger bigIntegerM11126k = m11126k();
                                    this.f8824i.mo10224C1(iM11127l3 == 0 ? new BigDecimal(bigIntegerM11126k) : new BigDecimal(bigIntegerM11126k, iM11127l3));
                                    return;
                                case -70:
                                    this.f8824i.mo10246Q1(m11128m());
                                    return;
                                case -69:
                                    int iM11127l4 = m11127l();
                                    byte[] bArr3 = new byte[iM11127l4];
                                    System.arraycopy(this.f8816a, this.f8818c, bArr3, 0, iM11127l4);
                                    this.f8818c += iM11127l4;
                                    this.f8824i.m10300o1(new BigInteger(bArr3));
                                    return;
                                case -68:
                                    JSONWriter jSONWriter = this.f8824i;
                                    int i28 = i11 + 2;
                                    this.f8818c = i28;
                                    int i29 = bArr[i12] << 8;
                                    this.f8818c = i11 + 3;
                                    jSONWriter.mo10242M1((short) (i29 + (bArr[i28] & 255)));
                                    return;
                                case -67:
                                    JSONWriter jSONWriter2 = this.f8824i;
                                    this.f8818c = i11 + 2;
                                    jSONWriter2.mo10248S1(bArr[i12]);
                                    return;
                                case -66:
                                    break;
                                case -65:
                                    int i31 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                                    this.f8818c = i11 + 5;
                                    this.f8824i.mo10246Q1(i31);
                                    return;
                                default:
                                    switch (b11) {
                                        case 122:
                                            int iM11129n = m11129n();
                                            String str = new String(this.f8816a, this.f8818c, iM11129n, StandardCharsets.UTF_8);
                                            this.f8818c += iM11129n;
                                            this.f8824i.mo10305p2(str);
                                            return;
                                        case 123:
                                            int iM11129n2 = m11129n();
                                            String str2 = new String(this.f8816a, this.f8818c, iM11129n2, StandardCharsets.UTF_16);
                                            this.f8818c += iM11129n2;
                                            this.f8824i.mo10305p2(str2);
                                            return;
                                        case InterfaceC32369r.f125218l0 /* 124 */:
                                            int iM11129n3 = m11129n();
                                            String str3 = new String(this.f8816a, this.f8818c, iM11129n3, StandardCharsets.UTF_16LE);
                                            this.f8818c += iM11129n3;
                                            this.f8824i.mo10305p2(str3);
                                            return;
                                        case 125:
                                            int iM11129n4 = m11129n();
                                            String str4 = new String(this.f8816a, this.f8818c, iM11129n4, StandardCharsets.UTF_16BE);
                                            this.f8818c += iM11129n4;
                                            this.f8824i.mo10305p2(str4);
                                            return;
                                        case 126:
                                            if (f8815l == null) {
                                                f8815l = Charset.forName("GB18030");
                                            }
                                            int iM11129n5 = m11129n();
                                            String str5 = new String(this.f8816a, this.f8818c, iM11129n5, f8815l);
                                            this.f8818c += iM11129n5;
                                            this.f8824i.mo10305p2(str5);
                                            return;
                                        case Byte.MAX_VALUE:
                                            if (m11123h()) {
                                                int iM11127l5 = m11127l();
                                                if (!this.f8817b) {
                                                    this.f8824i.mo10305p2(m11122g(iM11127l5));
                                                    return;
                                                }
                                                this.f8824i.mo10305p2("#" + iM11127l5);
                                                return;
                                            }
                                            String strM11131p2 = m11131p();
                                            int iM11127l6 = m11127l();
                                            this.f8826k.put(Integer.valueOf(iM11127l6), strM11131p2);
                                            if (!this.f8817b) {
                                                this.f8824i.mo10305p2(strM11131p2);
                                                return;
                                            }
                                            this.f8824i.mo10305p2(strM11131p2 + "#" + iM11127l6);
                                            return;
                                        default:
                                            if (b11 >= -16 && b11 <= 47) {
                                                this.f8824i.mo10244O1(b11);
                                                return;
                                            }
                                            if (b11 >= -40 && b11 <= -17) {
                                                this.f8824i.mo10246Q1(b11 + ISO7816.INS_VERIFY_20);
                                                return;
                                            }
                                            if (b11 >= 48 && b11 <= 63) {
                                                this.f8818c = i11 + 2;
                                                this.f8824i.mo10244O1(((b11 - 56) << 8) + (bArr[i12] & 255));
                                                return;
                                            }
                                            if (b11 >= 64 && b11 <= 71) {
                                                int i32 = (b11 + InterfaceC3877j.a.f7799G) << 16;
                                                int i33 = i11 + 2;
                                                this.f8818c = i33;
                                                int i34 = i32 + ((bArr[i12] & 255) << 8);
                                                this.f8818c = i11 + 3;
                                                this.f8824i.mo10244O1(i34 + (bArr[i33] & 255));
                                                return;
                                            }
                                            if (b11 >= -56 && b11 <= -41) {
                                                this.f8818c = i11 + 2;
                                                this.f8824i.mo10244O1(((b11 + 48) << 8) + (bArr[i12] & 255));
                                                return;
                                            }
                                            if (b11 >= -64 && b11 <= -57) {
                                                this.f8818c = i11 + 2;
                                                int i35 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
                                                this.f8818c = i11 + 3;
                                                this.f8824i.mo10246Q1(i35 + (bArr[r5] & 255));
                                                return;
                                            }
                                            if (b11 >= -108 && b11 <= -92) {
                                                m11119d();
                                                return;
                                            }
                                            if (b11 < 73 || b11 > 121) {
                                                throw new JSONException("not support type : " + C3873i.m10555M(this.f8819d) + ", offset " + this.f8818c);
                                            }
                                            int iM11129n6 = b11 == 121 ? m11129n() : b11 + InterfaceC3877j.a.f7791B;
                                            this.f8820e = iM11129n6;
                                            if (iM11129n6 < 0) {
                                                this.f8824i.mo10289k2("{\"$symbol\":");
                                                this.f8824i.mo10244O1(this.f8820e);
                                                this.f8824i.mo10289k2(C37850f.f139769d);
                                                return;
                                            } else {
                                                String str6 = new String(this.f8816a, this.f8818c, iM11129n6, StandardCharsets.US_ASCII);
                                                this.f8818c += this.f8820e;
                                                this.f8824i.mo10305p2(str6);
                                                return;
                                            }
                                    }
                            }
                    }
                    long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                    this.f8818c = i11 + 9;
                    this.f8824i.mo10246Q1(j11);
                    this.f8824i.mo10246Q1(j11);
                    return;
            }
        }
        int i36 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
        this.f8818c = i11 + 5;
        this.f8824i.mo10244O1(i36);
    }

    /* renamed from: d */
    public final void m11119d() {
        byte b11;
        byte b12 = this.f8819d;
        int iM11129n = b12 == -92 ? m11129n() : b12 + 108;
        if (iM11129n == 0) {
            this.f8824i.mo10289k2(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        if (iM11129n == 1) {
            this.f8819d = this.f8816a[this.f8818c];
            if (m11123h() || (b11 = this.f8819d) == -81 || (b11 >= 73 && b11 <= 120)) {
                this.f8824i.mo10289k2("[");
                m11118c();
                this.f8824i.mo10289k2("]");
                return;
            }
        }
        this.f8824i.mo10268d1();
        for (int i11 = 0; i11 < iM11129n; i11++) {
            if (i11 != 0) {
                this.f8824i.mo10327w1();
            }
            if (m11124i()) {
                m11121f();
            } else {
                m11118c();
            }
        }
        this.f8824i.mo10278h();
    }

    /* renamed from: e */
    public final void m11120e(String str) {
        if (str != null) {
            this.f8824i.mo10276g1();
            this.f8824i.mo10258Z1(C41018p2.f149107x);
            this.f8824i.mo10324v1();
            this.f8824i.mo10305p2(str);
        } else {
            if (this.f8816a[this.f8818c] == -91) {
                this.f8824i.mo10289k2("{}");
                this.f8818c++;
                return;
            }
            this.f8824i.mo10276g1();
        }
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f8816a;
            int i12 = this.f8818c;
            byte b11 = bArr[i12];
            if (b11 == -109) {
                m11121f();
            } else {
                if (b11 == -91) {
                    this.f8818c = i12 + 1;
                    this.f8824i.mo10281i();
                    return;
                }
                if (b11 != Byte.MAX_VALUE) {
                    switch (b11) {
                        case -81:
                            this.f8824i.mo10271e2("null".toCharArray());
                            this.f8818c++;
                            break;
                        case -80:
                            this.f8818c = i12 + 1;
                            this.f8824i.mo10258Z1("false");
                            break;
                        case -79:
                            this.f8818c = i12 + 1;
                            this.f8824i.mo10258Z1(C40111a.f146200j);
                            break;
                        default:
                            if (!m11125j()) {
                                if (b11 >= -16 && b11 <= 72) {
                                    int iM11127l = m11127l();
                                    int iM11266l = iM11127l < 0 ? C4281z.m11266l(-iM11127l) + 1 : C4281z.m11266l(iM11127l);
                                    if (!this.f8824i.mo10335z0()) {
                                        byte[] bArr2 = new byte[iM11266l];
                                        C4281z.m11260f(iM11127l, iM11266l, bArr2);
                                        this.f8824i.mo10264b2(bArr2);
                                        break;
                                    } else {
                                        char[] cArr = new char[iM11266l];
                                        C4281z.m11261g(iM11127l, iM11266l, cArr);
                                        this.f8824i.mo10271e2(cArr);
                                        break;
                                    }
                                } else if ((b11 >= -40 && b11 <= -17) || b11 == -66) {
                                    long jM11128m = m11128m();
                                    int iM11267m = jM11128m < 0 ? C4281z.m11267m(-jM11128m) + 1 : C4281z.m11267m(jM11128m);
                                    char[] cArr2 = new char[iM11267m];
                                    C4281z.m11263i(jM11128m, iM11267m, cArr2);
                                    this.f8824i.mo10271e2(cArr2);
                                    break;
                                } else {
                                    if (i11 != 0) {
                                        this.f8824i.mo10327w1();
                                    }
                                    m11118c();
                                    break;
                                }
                            } else {
                                this.f8824i.mo10258Z1(m11131p());
                                break;
                            }
                            break;
                    }
                } else {
                    this.f8818c = i12 + 1;
                    if (m11123h()) {
                        int iM11127l2 = m11127l();
                        if (this.f8817b) {
                            this.f8824i.mo10258Z1("#" + iM11127l2);
                        } else {
                            String str2 = this.f8826k.get(Integer.valueOf(iM11127l2));
                            if (str2 == null) {
                                throw new JSONException("symbol not found " + iM11127l2);
                            }
                            this.f8824i.mo10258Z1(str2);
                        }
                    } else {
                        String strM11131p = m11131p();
                        int iM11127l3 = m11127l();
                        this.f8826k.put(Integer.valueOf(iM11127l3), strM11131p);
                        if (this.f8817b) {
                            this.f8824i.mo10258Z1(strM11131p + "#" + iM11127l3);
                        } else {
                            this.f8824i.mo10258Z1(strM11131p);
                        }
                    }
                }
            }
            i11++;
            this.f8824i.mo10324v1();
            if (m11124i()) {
                m11121f();
            } else {
                m11118c();
            }
        }
    }

    /* renamed from: f */
    public final void m11121f() {
        this.f8824i.mo10289k2("{\"$ref\":");
        String strM11130o = m11130o();
        this.f8824i.mo10305p2(strM11130o);
        if (!"#-1".equals(strM11130o)) {
            this.f8823h = strM11130o;
        }
        this.f8824i.mo10289k2(C37850f.f139769d);
    }

    /* renamed from: g */
    public String m11122g(int i11) {
        String name = i11 < 0 ? this.f8825j.getName(-i11) : this.f8826k.get(Integer.valueOf(i11));
        if (name != null) {
            return name;
        }
        throw new JSONException("symbol not found : " + i11);
    }

    /* renamed from: h */
    public boolean m11123h() {
        byte b11 = this.f8816a[this.f8818c];
        return (b11 >= -70 && b11 <= 72) || b11 == -83 || b11 == -84 || b11 == -85;
    }

    /* renamed from: i */
    public boolean m11124i() {
        int i11 = this.f8818c;
        byte[] bArr = this.f8816a;
        return i11 < bArr.length && bArr[i11] == -109;
    }

    /* renamed from: j */
    public boolean m11125j() {
        byte b11 = this.f8816a[this.f8818c];
        return b11 >= 73 && b11 <= 125;
    }

    /* renamed from: k */
    public BigInteger m11126k() {
        byte[] bArr = this.f8816a;
        int i11 = this.f8818c;
        int i12 = i11 + 1;
        this.f8818c = i12;
        byte b11 = bArr[i11];
        if (b11 >= -16 && b11 <= 47) {
            return BigInteger.valueOf(b11);
        }
        if (b11 >= 48 && b11 <= 63) {
            this.f8818c = i11 + 2;
            return BigInteger.valueOf(((b11 - 56) << 8) + (bArr[i12] & 255));
        }
        if (b11 >= 64 && b11 <= 71) {
            int i13 = (b11 + InterfaceC3877j.a.f7799G) << 16;
            this.f8818c = i11 + 2;
            int i14 = i13 + ((bArr[i12] & 255) << 8);
            this.f8818c = i11 + 3;
            return BigInteger.valueOf(i14 + (bArr[r5] & 255));
        }
        if (b11 != -111) {
            if (b11 == -66) {
                long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                this.f8818c = i11 + 9;
                return BigInteger.valueOf(j11);
            }
            if (b11 == 72) {
                int i15 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                this.f8818c = i11 + 5;
                return BigInteger.valueOf(i15);
            }
            switch (b11) {
                case -81:
                    return null;
                case -80:
                    return BigInteger.ZERO;
                case -79:
                    return BigInteger.ONE;
                default:
                    switch (b11) {
                        case -71:
                            int iM11127l = m11127l();
                            BigInteger bigIntegerM11126k = m11126k();
                            return (iM11127l == 0 ? new BigDecimal(bigIntegerM11126k) : new BigDecimal(bigIntegerM11126k, iM11127l)).toBigInteger();
                        case -70:
                            return BigInteger.valueOf(m11128m());
                        case -69:
                            break;
                        default:
                            throw new JSONException("not support type :" + ((int) b11));
                    }
            }
        }
        int iM11127l2 = m11127l();
        byte[] bArr2 = new byte[iM11127l2];
        System.arraycopy(this.f8816a, this.f8818c, bArr2, 0, iM11127l2);
        this.f8818c += iM11127l2;
        return new BigInteger(bArr2);
    }

    /* renamed from: l */
    public int m11127l() {
        byte[] bArr = this.f8816a;
        int i11 = this.f8818c;
        int i12 = i11 + 1;
        this.f8818c = i12;
        byte b11 = bArr[i11];
        if (b11 >= -16 && b11 <= 47) {
            return b11;
        }
        if (b11 >= 48 && b11 <= 63) {
            int i13 = (b11 + InterfaceC3877j.a.f7810R) << 8;
            this.f8818c = i11 + 2;
            return i13 + (bArr[i12] & 255);
        }
        if (b11 >= 64 && b11 <= 71) {
            int i14 = (b11 + InterfaceC3877j.a.f7799G) << 16;
            int i15 = i11 + 2;
            this.f8818c = i15;
            int i16 = i14 + ((bArr[i12] & 255) << 8);
            this.f8818c = i11 + 3;
            return i16 + (bArr[i15] & 255);
        }
        if (b11 == -84 || b11 == -83 || b11 == 72) {
            int i17 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
            this.f8818c = i11 + 5;
            return i17;
        }
        throw new JSONException("readInt32Value not support " + C3873i.m10555M(b11) + ", offset " + this.f8818c + "/" + this.f8816a.length);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0113  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long m11128m() {
        long j11;
        long j12;
        byte[] bArr = this.f8816a;
        int i11 = this.f8818c;
        int i12 = i11 + 1;
        this.f8818c = i12;
        byte b11 = bArr[i11];
        if (b11 >= -16 && b11 <= 47) {
            return b11;
        }
        if (b11 >= -40 && b11 <= -17) {
            return (b11 - InterfaceC3877j.a.f7813U) - 8;
        }
        if (b11 >= 48 && b11 <= 63) {
            this.f8818c = i11 + 2;
            return ((b11 - 56) << 8) + (bArr[i12] & 255);
        }
        if (b11 >= -56 && b11 <= -41) {
            this.f8818c = i11 + 2;
            return ((b11 + 48) << 8) + (bArr[i12] & 255);
        }
        if (b11 >= -64 && b11 <= -57) {
            this.f8818c = i11 + 2;
            int i13 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
            this.f8818c = i11 + 3;
            return i13 + (bArr[r5] & 255);
        }
        if (b11 != 72) {
            switch (b11) {
                case -85:
                    long j13 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                    this.f8818c = i11 + 9;
                    return j13;
                case -84:
                    j11 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                    this.f8818c = i11 + 5;
                    j12 = 1000;
                    return j11 * j12;
                case -83:
                    j11 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                    this.f8818c = i11 + 5;
                    j12 = 60000;
                    return j11 * j12;
                default:
                    switch (b11) {
                        case -68:
                            int i14 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                            this.f8818c = i11 + 3;
                            return i14;
                        case -67:
                            this.f8818c = i11 + 2;
                            return bArr[i12];
                        case -66:
                            break;
                        case -65:
                            break;
                        default:
                            throw new JSONException("readInt64Value not support " + C3873i.m10555M(b11) + ", offset " + this.f8818c + "/" + this.f8816a.length);
                    }
            }
        }
        int i15 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
        this.f8818c = i11 + 5;
        return i15;
    }

    /* renamed from: n */
    public int m11129n() {
        byte[] bArr = this.f8816a;
        int i11 = this.f8818c;
        int i12 = i11 + 1;
        this.f8818c = i12;
        byte b11 = bArr[i11];
        if (b11 >= -16 && b11 <= 47) {
            return b11;
        }
        if (b11 >= 64 && b11 <= 71) {
            int i13 = (b11 + InterfaceC3877j.a.f7799G) << 16;
            int i14 = i11 + 2;
            this.f8818c = i14;
            int i15 = i13 + ((bArr[i12] & 255) << 8);
            this.f8818c = i11 + 3;
            return i15 + (bArr[i14] & 255);
        }
        if (b11 >= -40 && b11 <= -17) {
            return b11 + ISO7816.INS_VERIFY_20;
        }
        if (b11 >= 48 && b11 <= 63) {
            int i16 = (b11 + InterfaceC3877j.a.f7810R) << 8;
            this.f8818c = i11 + 2;
            return i16 + (bArr[i12] & 255);
        }
        if (b11 != 72) {
            throw new JSONException("not support length type : " + ((int) b11));
        }
        int i17 = i11 + 2;
        this.f8818c = i17;
        int i18 = bArr[i12] << 24;
        int i19 = i11 + 3;
        this.f8818c = i19;
        int i21 = i18 + ((bArr[i17] & 255) << 16);
        int i22 = i11 + 4;
        this.f8818c = i22;
        int i23 = i21 + ((bArr[i19] & 255) << 8);
        this.f8818c = i11 + 5;
        return i23 + (bArr[i22] & 255);
    }

    /* renamed from: o */
    public String m11130o() {
        byte[] bArr = this.f8816a;
        int i11 = this.f8818c;
        if (bArr[i11] != -109) {
            return null;
        }
        this.f8818c = i11 + 1;
        if (m11125j()) {
            return m11131p();
        }
        throw new JSONException("reference not support input " + C3873i.m10555M(this.f8819d));
    }

    /* renamed from: p */
    public String m11131p() {
        Charset charset;
        byte[] bArr = this.f8816a;
        int i11 = this.f8818c;
        int i12 = i11 + 1;
        this.f8818c = i12;
        byte b11 = bArr[i11];
        this.f8821f = b11;
        if (b11 == -81) {
            return null;
        }
        this.f8822g = i12;
        if (b11 >= 73 && b11 <= 121) {
            if (b11 == 121) {
                this.f8820e = m11129n();
                this.f8822g = this.f8818c;
            } else {
                this.f8820e = b11 - 73;
            }
            charset = StandardCharsets.US_ASCII;
        } else if (b11 == 122) {
            this.f8820e = m11129n();
            this.f8822g = this.f8818c;
            charset = StandardCharsets.UTF_8;
        } else if (b11 == 123) {
            this.f8820e = m11129n();
            this.f8822g = this.f8818c;
            charset = StandardCharsets.UTF_16;
        } else if (b11 == 124) {
            this.f8820e = m11129n();
            this.f8822g = this.f8818c;
            charset = StandardCharsets.UTF_16LE;
        } else {
            if (b11 != 125) {
                if (b11 >= -16 && b11 <= 47) {
                    return Byte.toString(b11);
                }
                throw new JSONException("readString not support type " + C3873i.m10555M(this.f8821f) + ", offset " + this.f8818c + "/" + this.f8816a.length);
            }
            this.f8820e = m11129n();
            this.f8822g = this.f8818c;
            charset = StandardCharsets.UTF_16BE;
        }
        int i13 = this.f8820e;
        if (i13 < 0) {
            return this.f8825j.getName(-i13);
        }
        String str = new String(this.f8816a, this.f8818c, i13, charset);
        this.f8818c += this.f8820e;
        return str;
    }

    public String toString() {
        return this.f8824i.toString();
    }

    public C4239c0(byte[] bArr, InterfaceC4233u2 interfaceC4233u2, boolean z11) {
        this.f8816a = bArr;
        this.f8817b = z11;
        this.f8825j = interfaceC4233u2;
        m11118c();
    }
}
