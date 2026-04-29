package com.alibaba.fastjson2;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3955d5;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4018i9;
import com.alibaba.fastjson2.reader.InterfaceC3996ga;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4253j0;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import com.alibaba.fastjson2.util.InterfaceC4277v0;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Closeable;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;
import org.easydarwin.util.C38398C;
import p002a1.C0035j;
import p002a1.InterfaceC0039n;
import p002a1.InterfaceC0040o;
import p1035w1.C41018p2;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class JSONReader implements Closeable {

    /* renamed from: A */
    public static final byte f7625A = 3;

    /* renamed from: B */
    public static final byte f7626B = 4;

    /* renamed from: C */
    public static final byte f7627C = 5;

    /* renamed from: D */
    public static final byte f7628D = 6;

    /* renamed from: E */
    public static final byte f7629E = 7;

    /* renamed from: F */
    public static final byte f7630F = 8;

    /* renamed from: G */
    public static final byte f7631G = 9;

    /* renamed from: H */
    public static final byte f7632H = 10;

    /* renamed from: I */
    public static final byte f7633I = 11;

    /* renamed from: J */
    public static final byte f7634J = 12;

    /* renamed from: K */
    public static final byte f7635K = 13;

    /* renamed from: L */
    public static final char f7636L = 26;

    /* renamed from: M */
    public static final long f7637M = 4294981376L;

    /* renamed from: v */
    public static final int f7638v = 1023;

    /* renamed from: w */
    public static final long f7639w = C4279x.m11246a(C4281z.f8982g);

    /* renamed from: x */
    public static final long f7640x = 4294967295L;

    /* renamed from: y */
    public static final byte f7641y = 1;

    /* renamed from: z */
    public static final byte f7642z = 2;

    /* renamed from: a */
    public final C3837b f7643a;

    /* renamed from: b */
    public List<C3838c> f7644b;

    /* renamed from: c */
    public int f7645c;

    /* renamed from: d */
    public char f7646d;

    /* renamed from: e */
    public boolean f7647e;

    /* renamed from: f */
    public boolean f7648f;

    /* renamed from: g */
    public boolean f7649g;

    /* renamed from: h */
    public boolean f7650h;

    /* renamed from: i */
    public boolean f7651i;

    /* renamed from: j */
    public boolean f7652j;

    /* renamed from: k */
    public byte f7653k;

    /* renamed from: l */
    public short f7654l;

    /* renamed from: m */
    public byte f7655m;

    /* renamed from: n */
    public int f7656n;

    /* renamed from: o */
    public int f7657o;

    /* renamed from: p */
    public int f7658p;

    /* renamed from: q */
    public int f7659q;

    /* renamed from: r */
    public String f7660r;

    /* renamed from: s */
    public Object f7661s;

    /* renamed from: t */
    public boolean f7662t;

    /* renamed from: u */
    public char[] f7663u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONReader$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface InterfaceC3836a extends InterfaceC0040o {
        /* renamed from: c */
        Class<?> mo121c(String str, Class<?> cls, long j11);

        /* renamed from: e */
        Class<?> mo122e(long j11, Class<?> cls, long j12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONReader$b */
    public static class C3837b {

        /* renamed from: a */
        public String f7664a;

        /* renamed from: b */
        public boolean f7665b;

        /* renamed from: c */
        public boolean f7666c;

        /* renamed from: d */
        public boolean f7667d;

        /* renamed from: e */
        public boolean f7668e;

        /* renamed from: f */
        public boolean f7669f;

        /* renamed from: g */
        public boolean f7670g;

        /* renamed from: h */
        public boolean f7671h;

        /* renamed from: i */
        public boolean f7672i;

        /* renamed from: j */
        public boolean f7673j;

        /* renamed from: k */
        public DateTimeFormatter f7674k;

        /* renamed from: l */
        public ZoneId f7675l;

        /* renamed from: m */
        public long f7676m;

        /* renamed from: n */
        public Locale f7677n;

        /* renamed from: o */
        public TimeZone f7678o;

        /* renamed from: p */
        public Supplier<Map> f7679p;

        /* renamed from: q */
        public Supplier<List> f7680q;

        /* renamed from: r */
        public InterfaceC3836a f7681r;

        /* renamed from: s */
        public InterfaceC0039n f7682s;

        /* renamed from: t */
        public final ObjectReaderProvider f7683t;

        /* renamed from: u */
        public final InterfaceC4233u2 f7684u;

        public C3837b(ObjectReaderProvider objectReaderProvider) {
            this.f7676m = C3885l.f7890h;
            this.f7683t = objectReaderProvider;
            this.f7679p = C3885l.f7892j;
            this.f7680q = C3885l.f7893k;
            this.f7684u = null;
        }

        /* renamed from: c */
        public void m10177c(InterfaceC0040o[] interfaceC0040oArr, Feature... featureArr) {
            for (InterfaceC0040o interfaceC0040o : interfaceC0040oArr) {
                if (interfaceC0040o instanceof InterfaceC3836a) {
                    this.f7681r = (InterfaceC3836a) interfaceC0040o;
                }
                if (interfaceC0040o instanceof InterfaceC0039n) {
                    this.f7682s = (InterfaceC0039n) interfaceC0040o;
                }
            }
            for (Feature feature : featureArr) {
                this.f7676m |= feature.mask;
            }
        }

        /* renamed from: d */
        public void m10178d(Feature... featureArr) {
            for (Feature feature : featureArr) {
                this.f7676m |= feature.mask;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:44:0x0078. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
        /* renamed from: v */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m10196v(String str) {
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            if (str != null && str.isEmpty()) {
                str = null;
            }
            boolean z17 = false;
            if (str != null) {
                z13 = true;
                switch (str) {
                    case "millis":
                        z11 = true;
                        z12 = false;
                        z13 = false;
                        z14 = false;
                        z15 = false;
                        break;
                    case "yyyyMMddHHmmssSSSZ":
                        z16 = true;
                        this.f7665b = true;
                        z15 = z16;
                        z11 = false;
                        z12 = true;
                        z13 = false;
                        z14 = true;
                        break;
                    case "unixtime":
                        z17 = true;
                        z11 = false;
                        z12 = false;
                        z13 = false;
                        z14 = false;
                        z15 = false;
                        break;
                    case "yyyy-MM-dd":
                        this.f7667d = true;
                        z11 = false;
                        z12 = true;
                        z13 = false;
                        z14 = false;
                        z15 = false;
                        break;
                    case "yyyy-MM-dd HH:mm:ss":
                    case "yyyy-MM-ddTHH:mm:ss":
                        z16 = false;
                        this.f7665b = true;
                        z15 = z16;
                        z11 = false;
                        z12 = true;
                        z13 = false;
                        z14 = true;
                        break;
                    case "yyyy-MM-dd'T'HH:mm:ss":
                        this.f7666c = true;
                        z11 = false;
                        z12 = true;
                        z13 = false;
                        z14 = true;
                        z15 = false;
                        break;
                    case "iso8601":
                        z11 = false;
                        z12 = false;
                        z14 = false;
                        z15 = false;
                        break;
                    default:
                        boolean z18 = str.indexOf(100) != -1;
                        if (str.indexOf(72) == -1 && str.indexOf(104) == -1 && str.indexOf(75) == -1 && str.indexOf(107) == -1) {
                            z13 = false;
                        }
                        z12 = z18;
                        z14 = z13;
                        z11 = false;
                        z13 = false;
                        z15 = false;
                        break;
                }
            } else {
                z11 = false;
                z12 = false;
                z13 = false;
                z14 = false;
                z15 = false;
            }
            if (!Objects.equals(this.f7664a, str)) {
                this.f7674k = null;
            }
            this.f7664a = str;
            this.f7669f = z17;
            this.f7668e = z11;
            this.f7670g = z13;
            this.f7671h = z12;
            this.f7672i = z14;
            this.f7673j = z15;
        }

        /* renamed from: A */
        public void m10173A(TimeZone timeZone) {
            this.f7678o = timeZone;
        }

        /* renamed from: B */
        public void m10174B(ZoneId zoneId) {
            this.f7675l = zoneId;
        }

        /* renamed from: a */
        public void m10175a(InterfaceC0040o interfaceC0040o, Feature... featureArr) {
            if (interfaceC0040o instanceof InterfaceC3836a) {
                this.f7681r = (InterfaceC3836a) interfaceC0040o;
            }
            if (interfaceC0040o instanceof InterfaceC0039n) {
                this.f7682s = (InterfaceC0039n) interfaceC0040o;
            }
            for (Feature feature : featureArr) {
                this.f7676m |= feature.mask;
            }
        }

        /* renamed from: b */
        public void m10176b(Feature feature, boolean z11) {
            if (z11) {
                this.f7676m = feature.mask | this.f7676m;
            } else {
                this.f7676m = (~feature.mask) & this.f7676m;
            }
        }

        /* renamed from: e */
        public Supplier<List> m10179e() {
            return this.f7680q;
        }

        /* renamed from: f */
        public InterfaceC3836a m10180f() {
            return this.f7681r;
        }

        /* renamed from: g */
        public String m10181g() {
            return this.f7664a;
        }

        /* renamed from: h */
        public DateTimeFormatter m10182h() {
            String str;
            if (this.f7674k == null && (str = this.f7664a) != null && !this.f7668e && !this.f7670g && !this.f7669f) {
                Locale locale = this.f7677n;
                this.f7674k = locale == null ? DateTimeFormatter.ofPattern(str) : DateTimeFormatter.ofPattern(str, locale);
            }
            return this.f7674k;
        }

        /* renamed from: i */
        public InterfaceC0039n m10183i() {
            return this.f7682s;
        }

        /* renamed from: j */
        public long m10184j() {
            return this.f7676m;
        }

        /* renamed from: k */
        public Locale m10185k() {
            return this.f7677n;
        }

        /* renamed from: l */
        public InterfaceC4144u3 m10186l(Type type) {
            return this.f7683t.m10676q(type, (this.f7676m & Feature.FieldBased.mask) != 0);
        }

        /* renamed from: m */
        public InterfaceC4144u3 m10187m(long j11) {
            return this.f7683t.m10673n(j11);
        }

        /* renamed from: n */
        public InterfaceC4144u3 m10188n(String str, Class cls) {
            Class<?> clsMo121c;
            InterfaceC3836a interfaceC3836a = this.f7681r;
            if (interfaceC3836a == null || ObjectReaderProvider.f7954n || (clsMo121c = interfaceC3836a.mo121c(str, cls, this.f7676m)) == null) {
                return this.f7683t.m10674o(str, cls, this.f7676m);
            }
            return this.f7683t.m10676q(clsMo121c, (this.f7676m & Feature.FieldBased.mask) != 0);
        }

        /* renamed from: o */
        public InterfaceC4144u3 m10189o(String str, Class cls, long j11) {
            Class<?> clsMo121c;
            InterfaceC3836a interfaceC3836a = this.f7681r;
            if (interfaceC3836a == null || ObjectReaderProvider.f7954n || (clsMo121c = interfaceC3836a.mo121c(str, cls, j11)) == null) {
                return this.f7683t.m10674o(str, cls, j11 | this.f7676m);
            }
            return this.f7683t.m10676q(clsMo121c, (Feature.FieldBased.mask & j11) != 0);
        }

        /* renamed from: p */
        public Supplier<Map> m10190p() {
            return this.f7679p;
        }

        /* renamed from: q */
        public ObjectReaderProvider m10191q() {
            return this.f7683t;
        }

        /* renamed from: r */
        public TimeZone m10192r() {
            return this.f7678o;
        }

        /* renamed from: s */
        public ZoneId m10193s() {
            if (this.f7675l == null) {
                this.f7675l = C4281z.f8981f;
            }
            return this.f7675l;
        }

        /* renamed from: t */
        public boolean m10194t(Feature feature) {
            return (this.f7676m & feature.mask) != 0;
        }

        /* renamed from: u */
        public void m10195u(Supplier<List> supplier) {
            this.f7680q = supplier;
        }

        /* renamed from: w */
        public void m10197w(DateTimeFormatter dateTimeFormatter) {
            this.f7674k = dateTimeFormatter;
        }

        /* renamed from: x */
        public void m10198x(InterfaceC0039n interfaceC0039n) {
            this.f7682s = interfaceC0039n;
        }

        /* renamed from: y */
        public void m10199y(Locale locale) {
            this.f7677n = locale;
        }

        /* renamed from: z */
        public void m10200z(Supplier<Map> supplier) {
            this.f7679p = supplier;
        }

        public C3837b(ObjectReaderProvider objectReaderProvider, InterfaceC4233u2 interfaceC4233u2) {
            this.f7676m = C3885l.f7890h;
            this.f7683t = objectReaderProvider;
            this.f7684u = interfaceC4233u2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONReader$c */
    public static class C3838c {

        /* renamed from: a */
        public final AbstractC4030k f7685a;

        /* renamed from: b */
        public final Object f7686b;

        /* renamed from: c */
        public final Object f7687c;

        /* renamed from: d */
        public final JSONPath f7688d;

        public String toString() {
            return this.f7688d.toString();
        }

        public C3838c(AbstractC4030k abstractC4030k, Object obj, Object obj2, JSONPath jSONPath) {
            this.f7685a = abstractC4030k;
            this.f7686b = obj;
            this.f7687c = obj2;
            this.f7688d = jSONPath;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0052  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BigInteger m10018r0(boolean z11, int[] iArr) {
        int length;
        char c11 = iArr.length == 0 ? (char) 0 : z11 ? (char) 65535 : (char) 1;
        if (iArr.length == 0) {
            length = 0;
        } else {
            length = ((iArr.length - 1) << 5) + (32 - Integer.numberOfLeadingZeros(iArr[0]));
            if (c11 < 0) {
                boolean z12 = Integer.bitCount(iArr[0]) == 1;
                for (int i11 = 1; i11 < iArr.length && z12; i11++) {
                    z12 = iArr[i11] == 0;
                }
                if (z12) {
                    length--;
                }
            }
        }
        int i12 = length / 8;
        byte[] bArr = new byte[i12 + 1];
        int i13 = 4;
        int i14 = 0;
        int i15 = 0;
        while (i12 >= 0) {
            if (i13 == 4) {
                int i16 = i15 + 1;
                if (i15 >= 0) {
                    if (i15 >= iArr.length) {
                        i14 = c11 < 0 ? -1 : 0;
                    } else {
                        i14 = iArr[(iArr.length - i15) - 1];
                        if (c11 < 0) {
                            int length2 = iArr.length;
                            int i17 = length2 - 1;
                            while (i17 >= 0 && iArr[i17] == 0) {
                                i17--;
                            }
                            i14 = i15 <= (length2 - i17) - 1 ? -i14 : ~i14;
                        }
                    }
                    i15 = i16;
                    i13 = 1;
                }
            } else {
                i14 >>>= 8;
                i13++;
            }
            bArr[i12] = (byte) i14;
            i12--;
        }
        return new BigInteger(bArr);
    }

    /* renamed from: B2 */
    public abstract LocalDate mo10029B2();

    /* renamed from: C2 */
    public abstract LocalDate mo10031C2();

    /* renamed from: D0 */
    public abstract String mo10033D0();

    /* renamed from: D2 */
    public abstract LocalDate mo10034D2();

    /* renamed from: E0 */
    public abstract int mo10035E0();

    /* renamed from: E2 */
    public abstract LocalDate mo10036E2();

    /* renamed from: G2 */
    public abstract LocalDateTime mo10040G2();

    /* renamed from: H2 */
    public abstract LocalDateTime mo10042H2();

    /* renamed from: I2 */
    public abstract LocalDateTime mo10044I2();

    /* renamed from: J0 */
    public String m10045J0() {
        return mo10047K0(null);
    }

    /* renamed from: J2 */
    public abstract LocalDateTime mo10046J2();

    /* renamed from: K2 */
    public abstract LocalDateTime mo10048K2(int i11);

    /* renamed from: M0 */
    public boolean mo10051M0() {
        return false;
    }

    /* renamed from: M2 */
    public abstract LocalTime mo10052M2();

    /* renamed from: N2 */
    public abstract LocalTime mo10054N2();

    /* renamed from: O2 */
    public abstract LocalTime mo10056O2();

    /* renamed from: P2 */
    public abstract LocalTime mo10057P2();

    /* renamed from: Q2 */
    public abstract LocalTime mo10059Q2();

    /* renamed from: R2 */
    public abstract LocalTime mo10061R2();

    /* renamed from: S0 */
    public boolean mo10062S0() {
        return false;
    }

    /* renamed from: S2 */
    public abstract long mo10063S2();

    /* renamed from: U2 */
    public abstract void mo10069U2();

    /* renamed from: V0 */
    public abstract boolean mo10070V0();

    /* renamed from: V2 */
    public abstract Date mo10072V2();

    /* renamed from: Y0 */
    public abstract boolean mo10079Y0();

    /* renamed from: Y2 */
    public abstract void mo10081Y2();

    /* renamed from: b3 */
    public void m10092b3(Object obj, Feature... featureArr) {
        long j11 = 0;
        for (Feature feature : featureArr) {
            j11 |= feature.mask;
        }
        m10088a3(obj, j11);
    }

    /* renamed from: c3 */
    public abstract String mo10095c3();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    /* renamed from: d3 */
    public abstract String mo10098d3();

    /* renamed from: e3 */
    public abstract String mo10101e3();

    /* renamed from: g1 */
    public abstract void mo10106g1();

    /* renamed from: h1 */
    public abstract boolean mo10110h1();

    /* renamed from: h3 */
    public abstract UUID mo10112h3();

    /* renamed from: i1 */
    public boolean mo10113i1() {
        return false;
    }

    /* renamed from: i3 */
    public abstract long mo10115i3();

    /* renamed from: j2 */
    public boolean mo10117j2() {
        boolean z11 = false;
        this.f7650h = false;
        char c11 = this.f7646d;
        if (c11 == 't') {
            mo10106g1();
            char c12 = this.f7646d;
            mo10106g1();
            char c13 = this.f7646d;
            mo10106g1();
            char c14 = this.f7646d;
            if ((c12 != 'r' || c13 != 'u') && c14 != 'e') {
                throw new JSONException("syntax error : " + this.f7646d);
            }
            z11 = true;
        } else {
            if (c11 != 'f') {
                if (c11 == '-' || (c11 >= '0' && c11 <= '9')) {
                    mo10075W2();
                    return this.f7653k == 1 && this.f7657o == 0 && this.f7658p == 0 && this.f7659q == 1;
                }
                if (c11 == 'n') {
                    this.f7650h = true;
                    mo10069U2();
                    return false;
                }
                if (c11 != '\"') {
                    throw new JSONException("syntax error : " + this.f7646d);
                }
                if (mo10035E0() != 1) {
                    String strMo10101e3 = mo10101e3();
                    if (C40111a.f146200j.equalsIgnoreCase(strMo10101e3)) {
                        return true;
                    }
                    if ("false".equalsIgnoreCase(strMo10101e3)) {
                        return false;
                    }
                    if (strMo10101e3.isEmpty() || "null".equalsIgnoreCase(strMo10101e3)) {
                        this.f7650h = true;
                        return false;
                    }
                    throw new JSONException("can not convert to boolean : " + strMo10101e3);
                }
                mo10106g1();
                char c15 = this.f7646d;
                if (c15 == '0' || c15 == 'N') {
                    mo10106g1();
                    mo10106g1();
                    mo10119k1(',');
                    return false;
                }
                if (c15 == '1' || c15 == 'Y') {
                    mo10106g1();
                    mo10106g1();
                    mo10119k1(',');
                    return true;
                }
                throw new JSONException("can not convert to boolean : " + this.f7646d);
            }
            mo10106g1();
            char c16 = this.f7646d;
            mo10106g1();
            char c17 = this.f7646d;
            mo10106g1();
            char c18 = this.f7646d;
            mo10106g1();
            char c19 = this.f7646d;
            if ((c16 != 'a' || c17 != 'l') && c18 != 's' && c19 != 'e') {
                throw new JSONException("syntax error : " + this.f7646d);
            }
        }
        mo10106g1();
        mo10119k1(',');
        return z11;
    }

    /* renamed from: k1 */
    public abstract boolean mo10119k1(char c11);

    /* renamed from: k3 */
    public abstract ZonedDateTime mo10121k3(int i11);

    /* renamed from: l0 */
    public InterfaceC4144u3 mo10122l0(Class cls, long j11, long j12) {
        return null;
    }

    /* renamed from: l1 */
    public abstract boolean mo10123l1(char c11, char c12, char c13);

    /* renamed from: l2 */
    public Double m10124l2() {
        this.f7650h = false;
        double dMo10128m2 = mo10128m2();
        if (this.f7650h) {
            return null;
        }
        return Double.valueOf(dMo10128m2);
    }

    /* renamed from: m1 */
    public abstract boolean mo10127m1(char c11, char c12, char c13, char c14);

    /* renamed from: m2 */
    public abstract double mo10128m2();

    /* renamed from: m3 */
    public abstract void mo10129m3();

    /* renamed from: n1 */
    public abstract boolean mo10131n1(char c11, char c12, char c13, char c14, char c15);

    /* renamed from: n2 */
    public abstract String mo10132n2();

    /* renamed from: n3 */
    public abstract boolean mo10133n3();

    /* renamed from: o1 */
    public abstract boolean mo10135o1(char c11, char c12, char c13, char c14, char c15, char c16);

    /* renamed from: o2 */
    public abstract long mo10136o2();

    /* renamed from: o3 */
    public abstract void mo10137o3();

    /* renamed from: p1 */
    public abstract boolean mo10139p1();

    /* renamed from: p2 */
    public abstract long mo10140p2();

    /* renamed from: r2 */
    public Float m10147r2() {
        this.f7650h = false;
        float fMo10151s2 = mo10151s2();
        if (this.f7650h) {
            return null;
        }
        return Float.valueOf(fMo10151s2);
    }

    /* renamed from: s1 */
    public abstract boolean mo10150s1();

    /* renamed from: s2 */
    public abstract float mo10151s2();

    /* renamed from: t2 */
    public abstract byte[] mo10154t2();

    /* renamed from: u0 */
    public abstract String mo10156u0();

    /* renamed from: u2 */
    public abstract boolean mo10157u2();

    /* renamed from: w2 */
    public abstract Integer mo10164w2();

    /* renamed from: x2 */
    public abstract int mo10167x2();

    /* renamed from: y2 */
    public abstract Long mo10170y2();

    /* renamed from: z0 */
    public abstract long mo10171z0();

    /* renamed from: z2 */
    public abstract long mo10172z2();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Feature {
        FieldBased(1),
        IgnoreNoneSerializable(2),
        ErrorOnNoneSerializable(4),
        SupportArrayToBean(8),
        InitStringFieldAsEmpty(16),
        SupportAutoType(32),
        SupportSmartMatch(64),
        UseNativeObject(128),
        SupportClassForName(256),
        IgnoreSetNullValue(512),
        UseDefaultConstructorAsPossible(1024),
        UseBigDecimalForFloats(2048),
        UseBigDecimalForDoubles(4096),
        ErrorOnEnumNotMatch(8192),
        TrimString(16384),
        ErrorOnNotSupportAutoType(32768),
        DuplicateKeyValueAsArray(65536),
        AllowUnQuotedFieldNames(131072),
        NonStringKeyAsString(PlaybackStateCompat.ACTION_SET_REPEAT_MODE),
        Base64StringAsByteArray(524288),
        IgnoreCheckClose(1048576);

        public final long mask;

        Feature(long j11) {
            this.mask = j11;
        }
    }

    /* renamed from: F1 */
    public static JSONReader m9996F1(byte[] bArr, int i11, int i12) {
        return new C3899o1(C3885l.m10600d(), bArr, i11, i12);
    }

    /* renamed from: H1 */
    public static JSONReader m9998H1(byte[] bArr, int i11, int i12, Charset charset, C3837b c3837b) {
        if (charset == StandardCharsets.UTF_8) {
            return new C3899o1(c3837b, bArr, i11, i12);
        }
        if (charset == StandardCharsets.UTF_16) {
            return new C3895n1(c3837b, bArr, i11, i12);
        }
        if (charset == StandardCharsets.US_ASCII || charset == StandardCharsets.ISO_8859_1) {
            return new C4290x0(c3837b, null, bArr, i11, i12);
        }
        throw new JSONException("not support charset " + charset);
    }

    /* renamed from: I1 */
    public static JSONReader m9999I1(byte[] bArr, C3837b c3837b) {
        return new C3899o1(c3837b, bArr, 0, bArr.length);
    }

    /* renamed from: J1 */
    public static JSONReader m10000J1(char[] cArr) {
        return new C3895n1(C3885l.m10600d(), null, cArr, 0, cArr.length);
    }

    /* renamed from: K1 */
    public static JSONReader m10001K1(char[] cArr, int i11, int i12) {
        return new C3895n1(C3885l.m10600d(), null, cArr, i11, i12);
    }

    /* renamed from: L1 */
    public static JSONReader m10002L1(char[] cArr, int i11, int i12, C3837b c3837b) {
        return new C3895n1(c3837b, null, cArr, i11, i12);
    }

    /* renamed from: M1 */
    public static JSONReader m10003M1(char[] cArr, C3837b c3837b) {
        return new C3895n1(c3837b, null, cArr, 0, cArr.length);
    }

    @Deprecated
    /* renamed from: N1 */
    public static JSONReader m10004N1(C3837b c3837b, byte[] bArr) {
        return new C3875i1(c3837b, bArr, 0, bArr.length);
    }

    /* renamed from: O1 */
    public static JSONReader m10005O1(byte[] bArr) {
        return new C3875i1(C3885l.m10600d(), bArr, 0, bArr.length);
    }

    /* renamed from: P0 */
    public static boolean m10006P0(char c11) {
        if (c11 >= 'A' && c11 <= 'Z') {
            return true;
        }
        if ((c11 >= 'a' && c11 <= 'z') || c11 == '_' || c11 == '$') {
            return true;
        }
        return (c11 >= '0' && c11 <= '9') || c11 > 127;
    }

    /* renamed from: P1 */
    public static JSONReader m10007P1(byte[] bArr, int i11, int i12) {
        return new C3875i1(C3885l.m10600d(), bArr, i11, i12);
    }

    /* renamed from: Q1 */
    public static JSONReader m10008Q1(byte[] bArr, int i11, int i12, InterfaceC4233u2 interfaceC4233u2) {
        return new C3875i1(C3885l.m10601e(interfaceC4233u2), bArr, i11, i12);
    }

    /* renamed from: R1 */
    public static JSONReader m10009R1(byte[] bArr, C3837b c3837b) {
        return new C3875i1(c3837b, bArr, 0, bArr.length);
    }

    /* renamed from: c0 */
    public static char m10011c0(int i11) {
        if (i11 != 34 && i11 != 35 && i11 != 64) {
            if (i11 == 70) {
                return '\f';
            }
            if (i11 == 98) {
                return '\b';
            }
            if (i11 == 102) {
                return '\f';
            }
            if (i11 == 110) {
                return '\n';
            }
            if (i11 == 114) {
                return '\r';
            }
            if (i11 == 116) {
                return '\t';
            }
            if (i11 == 118) {
                return (char) 11;
            }
            switch (i11) {
                case 38:
                case 39:
                case 40:
                case 41:
                    break;
                default:
                    switch (i11) {
                        case 46:
                        case 47:
                            break;
                        case 48:
                            return (char) 0;
                        case 49:
                            return (char) 1;
                        case 50:
                            return (char) 2;
                        case 51:
                            return (char) 3;
                        case 52:
                            return (char) 4;
                        case 53:
                            return (char) 5;
                        case 54:
                            return (char) 6;
                        case 55:
                            return (char) 7;
                        default:
                            switch (i11) {
                                case 91:
                                case 92:
                                case 93:
                                    break;
                                default:
                                    throw new JSONException("unclosed.str.lit " + ((char) i11));
                            }
                    }
            }
        }
        return (char) i11;
    }

    /* renamed from: f0 */
    public static char m10012f0(int i11, int i12) {
        int[] iArr = C3885l.f7901s;
        return (char) ((iArr[i11] * 16) + iArr[i12]);
    }

    /* renamed from: i */
    public static InterfaceC3836a m10013i(boolean z11, Class... clsArr) {
        return new C0035j(z11, clsArr);
    }

    /* renamed from: i0 */
    public static char m10014i0(int i11, int i12, int i13, int i14) {
        int[] iArr = C3885l.f7901s;
        return (char) ((iArr[i11] * 4096) + (iArr[i12] * 256) + (iArr[i13] * 16) + iArr[i14]);
    }

    /* renamed from: j */
    public static InterfaceC3836a m10015j(boolean z11, String... strArr) {
        return new C0035j(z11, strArr);
    }

    /* renamed from: p */
    public static InterfaceC3836a m10016p(Class... clsArr) {
        return new C0035j(clsArr);
    }

    /* renamed from: q */
    public static InterfaceC3836a m10017q(String... strArr) {
        return new C0035j(strArr);
    }

    @Deprecated
    /* renamed from: u1 */
    public static JSONReader m10020u1(C3837b c3837b, byte[] bArr) {
        return new C3899o1(c3837b, bArr, 0, bArr.length);
    }

    @Deprecated
    /* renamed from: v1 */
    public static JSONReader m10021v1(C3837b c3837b, char[] cArr) {
        return new C3895n1(c3837b, null, cArr, 0, cArr.length);
    }

    /* renamed from: x1 */
    public static JSONReader m10023x1(InputStream inputStream, Charset charset, C3837b c3837b) {
        if (charset == StandardCharsets.UTF_8 || charset == null) {
            return new C3899o1(c3837b, inputStream);
        }
        if (charset == StandardCharsets.UTF_16) {
            return new C3895n1(c3837b, inputStream);
        }
        throw new JSONException("not support charset " + charset);
    }

    /* renamed from: y1 */
    public static JSONReader m10024y1(Reader reader) {
        return new C3895n1(C3885l.m10600d(), reader);
    }

    /* renamed from: z1 */
    public static JSONReader m10025z1(Reader reader, C3837b c3837b) {
        return new C3895n1(c3837b, reader);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Number m10026A0() {
        int[] iArr;
        int i11;
        BigDecimal bigDecimal;
        int[] iArr2;
        int[] iArr3;
        long j11;
        long j12;
        int i12;
        int i13;
        int i14;
        int[] iArr4;
        int[] iArr5;
        if (this.f7650h) {
            return null;
        }
        byte b11 = this.f7653k;
        boolean z11 = false;
        switch (b11) {
            case 1:
            case 11:
                int i15 = this.f7656n;
                if (i15 == 0 && this.f7657o == 0 && this.f7658p == 0 && (i11 = this.f7659q) != Integer.MIN_VALUE) {
                    if (this.f7652j) {
                        if (i11 < 0) {
                            return Long.valueOf(-(i11 & 4294967295L));
                        }
                        i11 = -i11;
                    } else if (i11 < 0) {
                        return Long.valueOf(i11 & 4294967295L);
                    }
                    return b11 == 11 ? Long.valueOf(i11) : Integer.valueOf(i11);
                }
                if (i15 == 0) {
                    int i16 = this.f7657o;
                    if (i16 == 0) {
                        int i17 = this.f7659q;
                        long j13 = i17 & 4294967295L;
                        int i18 = this.f7658p;
                        long j14 = i18 & 4294967295L;
                        if (j14 >= -2147483648L && j14 <= 2147483647L) {
                            long j15 = (j14 << 32) + j13;
                            if (this.f7652j) {
                                j15 = -j15;
                            }
                            return Long.valueOf(j15);
                        }
                        iArr = new int[]{i18, i17};
                    } else {
                        iArr = new int[]{i16, this.f7658p, this.f7659q};
                    }
                } else {
                    iArr = new int[]{i15, this.f7657o, this.f7658p, this.f7659q};
                }
                return m10018r0(this.f7652j, iArr);
            case 2:
                if (this.f7656n == 0 && this.f7657o == 0) {
                    int i19 = this.f7658p;
                    if (i19 != 0 || (i12 = this.f7659q) < 0) {
                        long j16 = this.f7659q & 4294967295L;
                        long j17 = i19 & 4294967295L;
                        if (j17 >= -2147483648L && j17 <= 2147483647L) {
                            long j18 = (j17 << 32) + j16;
                            if (this.f7652j) {
                                j18 = -j18;
                            }
                            if (this.f7654l == 0) {
                                long j19 = this.f7643a.f7676m;
                                if ((Feature.UseBigDecimalForFloats.mask & j19) != 0) {
                                    if (j18 < 0) {
                                        j12 = -j18;
                                        z11 = true;
                                    } else {
                                        j12 = j18;
                                    }
                                    if (j18 != Long.MIN_VALUE && j12 < 4194304) {
                                        byte b12 = this.f7655m;
                                        if (b12 > 0) {
                                            float[] fArr = C3885l.f7904v;
                                            if (b12 < fArr.length) {
                                                return Float.valueOf(j18 / fArr[b12]);
                                            }
                                        }
                                        if (b12 < 0) {
                                            float[] fArr2 = C3885l.f7904v;
                                            if (b12 > (-fArr2.length)) {
                                                return Float.valueOf(j18 * fArr2[-b12]);
                                            }
                                        }
                                    }
                                    int iM11267m = C4281z.m11267m(j12);
                                    if (this.f7663u == null) {
                                        this.f7663u = new char[20];
                                    }
                                    C4281z.m11263i(j12, iM11267m, this.f7663u);
                                    return Float.valueOf(C3845b.m10399b(z11, iM11267m - this.f7655m, this.f7663u, iM11267m));
                                }
                                if ((j19 & Feature.UseBigDecimalForDoubles.mask) != 0) {
                                    if (j18 < 0) {
                                        j11 = -j18;
                                        z11 = true;
                                    } else {
                                        j11 = j18;
                                    }
                                    if (j18 != Long.MIN_VALUE && j11 < 4503599627370496L) {
                                        byte b13 = this.f7655m;
                                        if (b13 > 0) {
                                            double[] dArr = C3885l.f7905w;
                                            if (b13 < dArr.length) {
                                                return Double.valueOf(j18 / dArr[b13]);
                                            }
                                        }
                                        if (b13 < 0) {
                                            double[] dArr2 = C3885l.f7905w;
                                            if (b13 > (-dArr2.length)) {
                                                return Double.valueOf(j18 * dArr2[-b13]);
                                            }
                                        }
                                    }
                                    byte b14 = j11 < 10000000000000000L ? (byte) 16 : j11 < 100000000000000000L ? (byte) 17 : j11 < 1000000000000000000L ? (byte) 18 : (byte) 19;
                                    if (this.f7663u == null) {
                                        this.f7663u = new char[20];
                                    }
                                    C4281z.m11263i(j11, b14, this.f7663u);
                                    return Double.valueOf(C3845b.m10398a(z11, b14 - this.f7655m, this.f7663u, b14));
                                }
                            }
                            bigDecimal = BigDecimal.valueOf(j18, this.f7655m);
                        }
                    } else {
                        if (this.f7652j) {
                            i12 = -i12;
                        }
                        if (this.f7654l == 0) {
                            long j21 = this.f7643a.f7676m;
                            if ((Feature.UseBigDecimalForFloats.mask & j21) != 0) {
                                byte b15 = this.f7655m;
                                switch (b15) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                        return Float.valueOf((float) (i12 / C3885l.f7903u[b15]));
                                }
                            }
                            if ((j21 & Feature.UseBigDecimalForDoubles.mask) != 0) {
                                byte b16 = this.f7655m;
                                switch (b16) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                        return Double.valueOf(i12 / C3885l.f7903u[b16]);
                                }
                            }
                        }
                        bigDecimal = BigDecimal.valueOf(i12, this.f7655m);
                    }
                } else {
                    bigDecimal = null;
                }
                if (bigDecimal == null) {
                    int i21 = this.f7656n;
                    if (i21 == 0) {
                        int i22 = this.f7657o;
                        if (i22 == 0) {
                            int i23 = this.f7658p;
                            if (i23 == 0) {
                                iArr3 = new int[]{this.f7659q};
                                bigDecimal = new BigDecimal(m10018r0(this.f7652j, iArr3), this.f7655m - this.f7654l);
                            } else {
                                iArr2 = new int[]{i23, this.f7659q};
                            }
                        } else {
                            iArr2 = new int[]{i22, this.f7658p, this.f7659q};
                        }
                    } else {
                        iArr2 = new int[]{i21, this.f7657o, this.f7658p, this.f7659q};
                    }
                    iArr3 = iArr2;
                    bigDecimal = new BigDecimal(m10018r0(this.f7652j, iArr3), this.f7655m - this.f7654l);
                }
                if (this.f7654l == 0) {
                    long j22 = this.f7643a.f7676m;
                    return (Feature.UseBigDecimalForFloats.mask & j22) != 0 ? Float.valueOf(bigDecimal.floatValue()) : (j22 & Feature.UseBigDecimalForDoubles.mask) != 0 ? Double.valueOf(bigDecimal.doubleValue()) : bigDecimal;
                }
                return Double.valueOf(Double.parseDouble(bigDecimal + ExifInterface.LONGITUDE_EAST + ((int) this.f7654l)));
            case 3:
                return Long.valueOf(m10152s3(this.f7660r));
            case 4:
                return Integer.valueOf(this.f7651i ? 1 : 0);
            case 5:
                return null;
            case 6:
                return m10162v3((Map) this.f7661s);
            case 7:
                return m10158u3((List) this.f7661s);
            case 8:
                return this.f7655m > 0 ? new BigDecimal(this.f7660r) : new BigInteger(this.f7660r);
            case 9:
                if (this.f7656n != 0 || this.f7657o != 0 || this.f7658p != 0 || (i13 = this.f7659q) < 0) {
                    throw new JSONException(mo10047K0("shortValue overflow"));
                }
                if (this.f7652j) {
                    i13 = -i13;
                }
                return Byte.valueOf((byte) i13);
            case 10:
                if (this.f7656n != 0 || this.f7657o != 0 || this.f7658p != 0 || (i14 = this.f7659q) < 0) {
                    throw new JSONException(mo10047K0("shortValue overflow"));
                }
                if (this.f7652j) {
                    i14 = -i14;
                }
                return Short.valueOf((short) i14);
            case 12:
            case 13:
                int i24 = this.f7656n;
                if (i24 == 0) {
                    int i25 = this.f7657o;
                    if (i25 == 0) {
                        int i26 = this.f7658p;
                        if (i26 == 0) {
                            iArr5 = new int[]{this.f7659q};
                            BigDecimal bigDecimal2 = new BigDecimal(m10018r0(this.f7652j, iArr5), this.f7655m);
                            if (this.f7653k != 12) {
                                if (this.f7654l == 0) {
                                    return Float.valueOf(bigDecimal2.floatValue());
                                }
                                return Float.valueOf(Float.parseFloat(bigDecimal2 + ExifInterface.LONGITUDE_EAST + ((int) this.f7654l)));
                            }
                            if (this.f7654l == 0) {
                                return Double.valueOf(bigDecimal2.doubleValue());
                            }
                            return Double.valueOf(Double.parseDouble(bigDecimal2 + ExifInterface.LONGITUDE_EAST + ((int) this.f7654l)));
                        }
                        iArr4 = new int[]{i26, this.f7659q};
                    } else {
                        iArr4 = new int[]{i25, this.f7658p, this.f7659q};
                    }
                } else {
                    iArr4 = new int[]{i24, this.f7657o, this.f7658p, this.f7659q};
                }
                iArr5 = iArr4;
                BigDecimal bigDecimal22 = new BigDecimal(m10018r0(this.f7652j, iArr5), this.f7655m);
                if (this.f7653k != 12) {
                }
            default:
                throw new JSONException("TODO : " + ((int) this.f7653k));
        }
    }

    /* renamed from: B0 */
    public InterfaceC4144u3 m10028B0(Type type) {
        C3837b c3837b = this.f7643a;
        return c3837b.f7683t.m10676q(type, (c3837b.f7676m & Feature.FieldBased.mask) != 0);
    }

    /* renamed from: C0 */
    public final int m10030C0() {
        return this.f7645c;
    }

    /* renamed from: D */
    public void m10032D(char[] cArr, int i11, int i12) {
        int i13;
        long j11;
        char c11;
        long j12;
        int i14 = i12 - i11;
        if (this.f7655m > 0) {
            i14--;
        }
        if (i14 > 38) {
            throw new JSONException("number too large : " + new String(cArr, i11, i14));
        }
        int i15 = i14 % 9;
        int i16 = i11 + (i15 != 0 ? i15 : 9);
        int i17 = i11 + 1;
        char c12 = cArr[i11];
        if (c12 == '.') {
            c12 = cArr[i17];
            i17 = i11 + 2;
            i13 = i16 + 1;
        } else {
            i13 = i16;
        }
        int i18 = c12 - '0';
        while (i17 < i16) {
            char c13 = cArr[i17];
            if (c13 == '.') {
                i17++;
                c13 = cArr[i17];
                i13++;
                if (i16 < i12) {
                    i16++;
                }
            }
            i18 = (i18 * 10) + (c13 - '0');
            i17++;
        }
        this.f7659q = i18;
        while (i13 < i12) {
            int i19 = i13 + 9;
            int i21 = i13 + 1;
            char c14 = cArr[i13];
            if (c14 == '.') {
                int i22 = i13 + 2;
                c14 = cArr[i21];
                i13 += 10;
                i21 = i22;
                i19 = i13;
            } else {
                i13 = i19;
            }
            int i23 = c14 - '0';
            while (i21 < i19) {
                char c15 = cArr[i21];
                if (c15 == '.') {
                    i21++;
                    c15 = cArr[i21];
                    i13++;
                    i19++;
                }
                i23 = (i23 * 10) + (c15 - '0');
                i21++;
            }
            long j13 = 0;
            for (int i24 = 3; i24 >= 0; i24--) {
                if (i24 == 0) {
                    c11 = C34207e.f129636e;
                    j12 = j13 + (C38398C.NANOS_PER_SECOND * (this.f7656n & 4294967295L));
                    this.f7656n = (int) j12;
                } else if (i24 == 1) {
                    c11 = C34207e.f129636e;
                    j12 = j13 + (C38398C.NANOS_PER_SECOND * (this.f7657o & 4294967295L));
                    this.f7657o = (int) j12;
                } else if (i24 == 2) {
                    c11 = C34207e.f129636e;
                    j12 = j13 + (C38398C.NANOS_PER_SECOND * (this.f7658p & 4294967295L));
                    this.f7658p = (int) j12;
                } else {
                    if (i24 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    int i25 = this.f7659q;
                    c11 = C34207e.f129636e;
                    j12 = j13 + (C38398C.NANOS_PER_SECOND * (i25 & 4294967295L));
                    this.f7659q = (int) j12;
                }
                j13 = j12 >>> c11;
            }
            long j14 = (this.f7659q & 4294967295L) + (i23 & 4294967295L);
            this.f7659q = (int) j14;
            long j15 = j14 >>> 32;
            for (int i26 = 2; i26 >= 0; i26--) {
                if (i26 == 0) {
                    j11 = (this.f7656n & 4294967295L) + j15;
                    this.f7656n = (int) j11;
                } else if (i26 == 1) {
                    j11 = (this.f7657o & 4294967295L) + j15;
                    this.f7657o = (int) j11;
                } else if (i26 == 2) {
                    j11 = (this.f7658p & 4294967295L) + j15;
                    this.f7658p = (int) j11;
                } else {
                    if (i26 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    j11 = (this.f7659q & 4294967295L) + j15;
                    this.f7659q = (int) j11;
                }
                j15 = j11 >>> 32;
            }
        }
    }

    /* renamed from: F0 */
    public byte mo10037F0() {
        return Byte.MIN_VALUE;
    }

    /* renamed from: G0 */
    public ZoneId m10039G0() {
        return this.f7643a.m10193s();
    }

    /* renamed from: H0 */
    public void m10041H0(Object obj) {
        List<C3838c> list = this.f7644b;
        if (list == null) {
            return;
        }
        Object objMo9957h = null;
        for (C3838c c3838c : list) {
            JSONPath jSONPath = c3838c.f7688d;
            AbstractC4030k abstractC4030k = c3838c.f7685a;
            if (!jSONPath.mo9968y()) {
                if (!jSONPath.mo9969z()) {
                    throw new JSONException("reference path invalid : " + jSONPath);
                }
                jSONPath.m9953T(this.f7643a);
                if ((this.f7643a.f7676m & Feature.FieldBased.mask) != 0) {
                    JSONWriter.C3839a c3839aM10606j = C3885l.m10606j();
                    c3839aM10606j.f7718k |= JSONWriter.Feature.FieldBased.mask;
                    jSONPath.m9954U(c3839aM10606j);
                }
                objMo9957h = jSONPath.mo9957h(obj);
            }
            Object obj2 = c3838c.f7687c;
            Object obj3 = c3838c.f7686b;
            if (obj2 != null) {
                if (obj3 instanceof Map) {
                    Map map = (Map) obj3;
                    if (!(obj2 instanceof C4253j0)) {
                        map.put(obj2, objMo9957h);
                    } else if (map instanceof LinkedHashMap) {
                        int size = map.size();
                        if (size != 0) {
                            Object[] objArr = new Object[size];
                            Object[] objArr2 = new Object[size];
                            int i11 = 0;
                            for (Map.Entry entry : map.entrySet()) {
                                Object key = entry.getKey();
                                if (obj2 == key) {
                                    objArr[i11] = objMo9957h;
                                } else {
                                    objArr[i11] = key;
                                }
                                objArr2[i11] = entry.getValue();
                                i11++;
                            }
                            map.clear();
                            for (int i12 = 0; i12 < size; i12++) {
                                map.put(objArr[i12], objArr2[i12]);
                            }
                        }
                    } else {
                        map.put(objMo9957h, map.remove(obj2));
                    }
                } else if (obj2 instanceof Integer) {
                    if (obj3 instanceof List) {
                        int iIntValue = ((Integer) obj2).intValue();
                        List list2 = (List) obj3;
                        if (iIntValue == list2.size()) {
                            list2.add(objMo9957h);
                        } else {
                            list2.set(iIntValue, objMo9957h);
                        }
                    } else if (obj3 instanceof Object[]) {
                        ((Object[]) obj3)[((Integer) obj2).intValue()] = objMo9957h;
                    } else if (obj3 instanceof Collection) {
                        ((Collection) obj3).add(objMo9957h);
                    }
                }
            }
            abstractC4030k.mo10691i(obj3, objMo9957h);
        }
    }

    /* renamed from: I0 */
    public boolean m10043I0() {
        return this.f7647e;
    }

    /* renamed from: K0 */
    public String mo10047K0(String str) {
        if (str == null || str.isEmpty()) {
            return "offset " + this.f7645c;
        }
        return str + ", offset " + this.f7645c;
    }

    /* renamed from: L0 */
    public boolean mo10049L0() {
        return this.f7646d == '[';
    }

    /* renamed from: N0 */
    public boolean m10053N0(Feature feature) {
        return (this.f7643a.f7676m & feature.mask) != 0;
    }

    /* renamed from: O0 */
    public final boolean m10055O0() {
        return this.f7646d == 26;
    }

    /* renamed from: Q0 */
    public boolean m10058Q0() {
        return (this.f7643a.f7676m & Feature.IgnoreNoneSerializable.mask) != 0;
    }

    /* renamed from: R0 */
    public boolean mo10060R0() {
        char c11 = this.f7646d;
        if (c11 == '-' || c11 == '+') {
            return true;
        }
        return c11 >= '0' && c11 <= '9';
    }

    /* renamed from: T1 */
    public <T> T mo10065T1(Class<T> cls) {
        C3837b c3837b = this.f7643a;
        return (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & Feature.FieldBased.mask) != 0).mo9758e(this, null, null, 0L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* renamed from: T2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long m10066T2() throws NumberFormatException {
        LocalDateTime localDateTimeOf;
        long j11;
        int i11;
        C3837b c3837b = this.f7643a;
        String str = c3837b.f7664a;
        if (str == null || c3837b.f7665b || c3837b.f7666c || c3837b.f7667d || c3837b.f7670g) {
            int iMo10035E0 = mo10035E0();
            ZonedDateTime zonedDateTimeMo10121k3 = null;
            switch (iMo10035E0) {
                case 8:
                    LocalDate localDateMo10034D2 = mo10034D2();
                    if (localDateMo10034D2 == null) {
                        throw new JSONException("TODO : " + mo10101e3());
                    }
                    localDateTimeOf = LocalDateTime.of(localDateMo10034D2, LocalTime.MIN);
                    if (localDateTimeOf == null) {
                        zonedDateTimeMo10121k3 = ZonedDateTime.ofLocal(localDateTimeOf, this.f7643a.m10193s(), null);
                    } else if (iMo10035E0 >= 20) {
                        zonedDateTimeMo10121k3 = mo10121k3(iMo10035E0);
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                        long epochSecond = zonedDateTimeMo10121k3.toEpochSecond();
                        int nano = zonedDateTimeMo10121k3.toLocalTime().getNano();
                        if (epochSecond >= 0 || nano <= 0) {
                            j11 = epochSecond * 1000;
                            i11 = nano / 1000000;
                        } else {
                            j11 = (epochSecond + 1) * 1000;
                            i11 = (nano / 1000000) - 1000;
                        }
                        return j11 + i11;
                    }
                    break;
                case 9:
                    LocalDate localDateMo10036E2 = mo10036E2();
                    localDateTimeOf = localDateMo10036E2 != null ? LocalDateTime.of(localDateMo10036E2, LocalTime.MIN) : null;
                    if (localDateTimeOf == null) {
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                    }
                    break;
                case 10:
                    LocalDate localDateMo10029B2 = mo10029B2();
                    if (localDateMo10029B2 == null) {
                        String strMo10101e3 = mo10101e3();
                        if ("0000-00-00".equals(strMo10101e3)) {
                            return 0L;
                        }
                        if (C4281z.m11265k(strMo10101e3)) {
                            return Long.parseLong(strMo10101e3);
                        }
                        throw new JSONException("TODO : " + strMo10101e3);
                    }
                    localDateTimeOf = LocalDateTime.of(localDateMo10029B2, LocalTime.MIN);
                    if (localDateTimeOf == null) {
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                    }
                    break;
                case 11:
                    LocalDate localDateMo10031C2 = mo10031C2();
                    if (localDateMo10031C2 != null) {
                        localDateTimeOf = LocalDateTime.of(localDateMo10031C2, LocalTime.MIN);
                    }
                    if (localDateTimeOf == null) {
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                    }
                    break;
                case 16:
                    localDateTimeOf = mo10040G2();
                    if (localDateTimeOf == null) {
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                    }
                    break;
                case 17:
                    localDateTimeOf = mo10042H2();
                    if (localDateTimeOf == null) {
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                    }
                    break;
                case 18:
                    localDateTimeOf = mo10044I2();
                    if (localDateTimeOf == null) {
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                    }
                    break;
                case 19:
                    long jMo10063S2 = mo10063S2();
                    if (jMo10063S2 != 0 || !this.f7650h) {
                        return jMo10063S2;
                    }
                    localDateTimeOf = mo10046J2();
                    if (localDateTimeOf == null) {
                    }
                    if (zonedDateTimeMo10121k3 != null) {
                    }
                    break;
            }
        }
        String strMo10101e32 = mo10101e3();
        if (strMo10101e32.isEmpty() || "null".equals(strMo10101e32)) {
            this.f7650h = true;
            return 0L;
        }
        C3837b c3837b2 = this.f7643a;
        if (c3837b2.f7668e || c3837b2.f7669f) {
            long j12 = Long.parseLong(strMo10101e32);
            return this.f7643a.f7669f ? j12 * 1000 : j12;
        }
        if (str != null && !str.isEmpty()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            try {
                return simpleDateFormat.parse(strMo10101e32).getTime();
            } catch (ParseException unused) {
                throw new JSONException("parse date error, " + strMo10101e32 + ", expect format " + simpleDateFormat);
            }
        }
        if ("0000-00-00T00:00:00".equals(strMo10101e32) || "0001-01-01T00:00:00+08:00".equals(strMo10101e32)) {
            return 0L;
        }
        if (strMo10101e32.startsWith("/Date(") && strMo10101e32.endsWith(")/")) {
            String strSubstring = strMo10101e32.substring(6, strMo10101e32.length() - 2);
            int iIndexOf = strSubstring.indexOf(43);
            if (iIndexOf == -1) {
                iIndexOf = strSubstring.indexOf(45);
            }
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            return Long.parseLong(strSubstring);
        }
        if (C4281z.m11265k(strMo10101e32)) {
            return Long.parseLong(strMo10101e32);
        }
        throw new JSONException(mo10047K0("format " + str + " not support, input " + strMo10101e32));
    }

    /* renamed from: U1 */
    public <T> T mo10068U1(Type type) {
        C3837b c3837b = this.f7643a;
        return (T) c3837b.f7683t.m10676q(type, (c3837b.f7676m & Feature.FieldBased.mask) != 0).mo9758e(this, null, null, 0L);
    }

    /* renamed from: V1 */
    public void m10071V1(Collection collection) {
        if (mo10119k1('[')) {
            while (!mo10119k1(']')) {
                collection.add(mo10083Z1());
                mo10119k1(',');
            }
            mo10119k1(',');
            return;
        }
        throw new JSONException("illegal input, offset " + this.f7645c + ", char " + this.f7646d);
    }

    /* renamed from: W0 */
    public boolean mo10073W0() {
        char c11 = this.f7646d;
        if (c11 == '+' || c11 == '-') {
            return true;
        }
        switch (c11) {
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                return true;
            default:
                return false;
        }
    }

    /* renamed from: W1 */
    public void m10074W1(List list) {
        if (mo10119k1('[')) {
            while (!mo10119k1(']')) {
                list.add(mo10083Z1());
                mo10119k1(',');
            }
            mo10119k1(',');
            return;
        }
        throw new JSONException("illegal input, offset " + this.f7645c + ", char " + this.f7646d);
    }

    /* renamed from: X0 */
    public boolean mo10076X0() {
        return this.f7646d == '{';
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d9  */
    /* renamed from: X1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10077X1(Map map, long j11) {
        boolean zM10102f1;
        boolean z11;
        Object objMo10132n2;
        long j12;
        Object objMo10101e3;
        boolean zMo10119k1 = mo10119k1('{');
        if (zMo10119k1) {
            zM10102f1 = false;
        } else {
            zM10102f1 = m10102f1();
            if (!zM10102f1) {
                if (mo10082Z0() && mo10101e3().isEmpty()) {
                    return;
                }
                throw new JSONException("illegal input， offset " + this.f7645c + ", char " + this.f7646d);
            }
            m10125l3(false);
        }
        Map map2 = map instanceof InterfaceC4277v0 ? (Map) ((InterfaceC4277v0) map).unwrap(Map.class) : map;
        int i11 = 0;
        while (true) {
            if (this.f7646d == '/') {
                mo10129m3();
            }
            if (mo10119k1('}')) {
                mo10119k1(',');
                return;
            }
            if (i11 != 0 && !this.f7647e) {
                throw new JSONException(m10045J0());
            }
            if (zMo10119k1 || zM10102f1) {
                z11 = zMo10119k1;
                objMo10132n2 = mo10132n2();
            } else {
                objMo10132n2 = mo10156u0();
                z11 = true;
            }
            if (objMo10132n2 == null) {
                if (mo10073W0()) {
                    objMo10132n2 = mo10075W2();
                    j12 = 0;
                    if ((Feature.NonStringKeyAsString.mask & this.f7643a.f7676m) != 0) {
                        objMo10132n2 = objMo10132n2.toString();
                    }
                } else {
                    j12 = 0;
                    if ((this.f7643a.f7676m & Feature.AllowUnQuotedFieldNames.mask) == 0) {
                        throw new JSONException(mo10047K0("not allow unquoted fieldName"));
                    }
                    objMo10132n2 = m10144q2();
                }
                if (this.f7646d == ':') {
                    mo10106g1();
                }
            } else {
                j12 = 0;
            }
            this.f7647e = false;
            char c11 = this.f7646d;
            if (c11 == '\"' || c11 == '\'') {
                objMo10101e3 = mo10101e3();
            } else {
                if (c11 == '+') {
                    objMo10101e3 = mo10075W2();
                } else if (c11 != 'I') {
                    if (c11 != 'S') {
                        if (c11 == '[') {
                            objMo10101e3 = mo10087a2();
                        } else if (c11 == 'f') {
                            objMo10101e3 = Boolean.valueOf(mo10117j2());
                        } else if (c11 == 'n') {
                            objMo10101e3 = mo10072V2();
                        } else if (c11 != 't') {
                            if (c11 != '{') {
                                switch (c11) {
                                    case '-':
                                    case '.':
                                    case '0':
                                    case '1':
                                    case '2':
                                    case '3':
                                    case '4':
                                    case '5':
                                    case '6':
                                    case '7':
                                    case '8':
                                    case '9':
                                        break;
                                    case '/':
                                        mo10106g1();
                                        if (this.f7646d != '/') {
                                            throw new JSONException("FASTJSON2.0.19input not support " + this.f7646d + ", offset " + this.f7645c);
                                        }
                                        mo10129m3();
                                        continue;
                                    default:
                                        throw new JSONException("FASTJSON2.0.19error, offset " + this.f7645c + ", char " + this.f7646d);
                                }
                            } else {
                                objMo10101e3 = mo10084Z2();
                            }
                        }
                    } else {
                        if (!mo10150s1()) {
                            throw new JSONException("FASTJSON2.0.19error, offset " + this.f7645c + ", char " + this.f7646d);
                        }
                        objMo10101e3 = mo10065T1(HashSet.class);
                    }
                } else {
                    if (!mo10113i1()) {
                        throw new JSONException("FASTJSON2.0.19error, offset " + this.f7645c + ", char " + this.f7646d);
                    }
                    objMo10101e3 = Double.valueOf(Double.POSITIVE_INFINITY);
                }
                i11++;
                zMo10119k1 = z11;
            }
            Object objPut = map2.put(objMo10132n2, objMo10101e3);
            if (objPut != null && ((j11 | this.f7643a.m10184j()) & Feature.DuplicateKeyValueAsArray.mask) != j12) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(objMo10101e3);
                    map.put(objMo10132n2, objMo10101e3);
                } else {
                    map.put(objMo10132n2, JSONArray.m9907of(objPut, objMo10101e3));
                }
            }
            i11++;
            zMo10119k1 = z11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Y1 */
    public void m10080Y1(Map map, Type type, Type type2, long j11) {
        String strMo10132n2;
        if (!mo10119k1('{')) {
            throw new JSONException("illegal input， offset " + this.f7645c + ", char " + this.f7646d);
        }
        InterfaceC4144u3 interfaceC4144u3M10186l = this.f7643a.m10186l(type);
        InterfaceC4144u3 interfaceC4144u3M10186l2 = this.f7643a.m10186l(type2);
        int i11 = 0;
        while (true) {
            if (this.f7646d == '/') {
                mo10129m3();
            }
            if (mo10119k1('}')) {
                mo10119k1(',');
                return;
            }
            if (i11 != 0 && !this.f7647e) {
                throw new JSONException(m10045J0());
            }
            if (type == String.class) {
                strMo10132n2 = mo10132n2();
            } else {
                Object objMo9758e = interfaceC4144u3M10186l.mo9758e(this, null, null, 0L);
                mo10119k1(':');
                strMo10132n2 = objMo9758e;
            }
            InterfaceC4144u3 interfaceC4144u3 = interfaceC4144u3M10186l2;
            Object objMo9758e2 = interfaceC4144u3.mo9758e(this, null, null, 0L);
            Object objPut = map.put(strMo10132n2, objMo9758e2);
            if (objPut != null && ((j11 | this.f7643a.m10184j()) & Feature.DuplicateKeyValueAsArray.mask) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(objMo9758e2);
                    map.put(strMo10132n2, objMo9758e2);
                } else {
                    map.put(strMo10132n2, JSONArray.m9907of(objPut, objMo9758e2));
                }
            }
            i11++;
            interfaceC4144u3M10186l2 = interfaceC4144u3;
        }
    }

    /* renamed from: Z0 */
    public boolean mo10082Z0() {
        char c11 = this.f7646d;
        return c11 == '\"' || c11 == '\'';
    }

    /* renamed from: Z1 */
    public Object mo10083Z1() {
        return mo10065T1(Object.class);
    }

    /* renamed from: a */
    public void m10085a(AbstractC4030k abstractC4030k, Object obj, JSONPath jSONPath) {
        if (this.f7644b == null) {
            this.f7644b = new ArrayList();
        }
        this.f7644b.add(new C3838c(abstractC4030k, obj, abstractC4030k.f8270b, jSONPath));
    }

    /* renamed from: a1 */
    public boolean m10086a1(long j11) {
        return ((j11 | this.f7643a.f7676m) & Feature.SupportAutoType.mask) != 0;
    }

    /* renamed from: a3 */
    public void m10088a3(Object obj, long j11) {
        if (obj == null) {
            throw new JSONException("object is null");
        }
        Class<?> cls = obj.getClass();
        C3837b c3837b = this.f7643a;
        InterfaceC4144u3 interfaceC4144u3M10676q = c3837b.f7683t.m10676q(cls, ((c3837b.f7676m | j11) & Feature.FieldBased.mask) != 0);
        if (interfaceC4144u3M10676q instanceof AbstractC3955d5) {
            ((AbstractC3955d5) interfaceC4144u3M10676q).m10780o(this, obj, j11);
        } else {
            if (!(obj instanceof Map)) {
                throw new JSONException("read object not support");
            }
            m10077X1((Map) obj, j11);
        }
    }

    /* renamed from: b */
    public void m10089b(Collection collection, int i11, JSONPath jSONPath) {
        if (this.f7644b == null) {
            this.f7644b = new ArrayList();
        }
        this.f7644b.add(new C3838c(null, collection, Integer.valueOf(i11), jSONPath));
    }

    /* renamed from: b1 */
    public boolean m10090b1() {
        return (this.f7643a.f7676m & Feature.SupportArrayToBean.mask) != 0;
    }

    /* renamed from: c1 */
    public boolean m10093c1(long j11) {
        return ((j11 | this.f7643a.f7676m) & Feature.SupportArrayToBean.mask) != 0;
    }

    /* renamed from: c2 */
    public void m10094c2(Collection collection, Type type) {
        boolean z11;
        if (mo10119k1('[')) {
            while (!mo10119k1(']')) {
                collection.add(mo10068U1(type));
                char c11 = this.f7646d;
                if (c11 == '}' || c11 == 26) {
                    throw new JSONException(m10045J0());
                }
            }
            z11 = this.f7646d == ',';
            this.f7647e = z11;
            if (z11) {
                mo10106g1();
                return;
            }
            return;
        }
        if (mo10082Z0()) {
            String strMo10101e3 = mo10101e3();
            if (type == String.class) {
                collection.add(strMo10101e3);
            } else {
                Function functionM10678s = this.f7643a.m10191q().m10678s(String.class, type);
                if (functionM10678s == null) {
                    throw new JSONException(mo10047K0("not support input " + strMo10101e3));
                }
                if (strMo10101e3.indexOf(44) != -1) {
                    for (String str : strMo10101e3.split(",")) {
                        collection.add(functionM10678s.apply(str));
                    }
                } else {
                    collection.add(functionM10678s.apply(strMo10101e3));
                }
            }
        } else {
            collection.add(mo10068U1(type));
        }
        z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
    }

    /* renamed from: d1 */
    public boolean m10096d1() {
        return (this.f7643a.f7676m & Feature.SupportSmartMatch.mask) != 0;
    }

    /* renamed from: e1 */
    public boolean m10099e1(long j11) {
        return ((j11 | this.f7643a.f7676m) & Feature.SupportSmartMatch.mask) != 0;
    }

    /* renamed from: f1 */
    public boolean m10102f1() {
        return this.f7662t;
    }

    /* renamed from: g */
    public void m10105g(Map map, Object obj, JSONPath jSONPath) {
        if (this.f7644b == null) {
            this.f7644b = new ArrayList();
        }
        if (map instanceof LinkedHashMap) {
            map.put(obj, null);
        }
        this.f7644b.add(new C3838c(null, map, obj, jSONPath));
    }

    /* renamed from: h */
    public void m10109h(Object[] objArr, int i11, JSONPath jSONPath) {
        if (this.f7644b == null) {
            this.f7644b = new ArrayList();
        }
        this.f7644b.add(new C3838c(null, objArr, Integer.valueOf(i11), jSONPath));
    }

    /* renamed from: h2 */
    public byte[] mo10111h2() {
        if (this.f7646d == 'x') {
            return mo10154t2();
        }
        if (mo10082Z0()) {
            String strMo10101e3 = mo10101e3();
            if (strMo10101e3.isEmpty()) {
                return null;
            }
            if ((this.f7643a.f7676m & Feature.Base64StringAsByteArray.mask) != 0) {
                return Base64.getDecoder().decode(strMo10101e3);
            }
            throw new JSONException(mo10047K0("not support input " + strMo10101e3));
        }
        if (!mo10119k1('[')) {
            throw new JSONException(mo10047K0("not support read binary"));
        }
        byte[] bArrCopyOf = new byte[64];
        int i11 = 0;
        while (this.f7646d != ']') {
            if (i11 == bArrCopyOf.length) {
                int length = bArrCopyOf.length;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, length + (length >> 1));
            }
            bArrCopyOf[i11] = (byte) mo10167x2();
            i11++;
        }
        mo10106g1();
        mo10119k1(',');
        return Arrays.copyOf(bArrCopyOf, i11);
    }

    /* renamed from: j1 */
    public boolean mo10116j1(byte b11) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: l3 */
    public void m10125l3(boolean z11) {
        this.f7662t = z11;
    }

    /* renamed from: m0 */
    public final char m10126m0() {
        return this.f7646d;
    }

    /* renamed from: o0 */
    public void m10134o0(Class cls) {
        if ((this.f7643a.f7676m & Feature.ErrorOnNoneSerializable.mask) == 0 || Serializable.class.isAssignableFrom(cls)) {
            return;
        }
        throw new JSONException("not support none-Serializable, class " + cls.getName());
    }

    /* renamed from: p0 */
    public long m10138p0(long j11) {
        return j11 | this.f7643a.f7676m;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BigDecimal m10142q0() {
        int[] iArr;
        int i11;
        BigDecimal bigDecimal;
        int[] iArr2;
        int[] iArr3;
        int i12;
        if (this.f7650h) {
            return null;
        }
        byte b11 = this.f7653k;
        if (b11 == 1) {
            int i13 = this.f7657o;
            if (i13 == 0 && this.f7658p == 0 && (i11 = this.f7659q) >= 0) {
                return BigDecimal.valueOf(this.f7652j ? -i11 : i11);
            }
            int i14 = this.f7656n;
            if (i14 != 0) {
                iArr = new int[]{i14, i13, this.f7658p, this.f7659q};
            } else if (i13 == 0) {
                int i15 = this.f7659q;
                long j11 = i15 & 4294967295L;
                int i16 = this.f7658p;
                long j12 = i16 & 4294967295L;
                if (j12 >= -2147483648L && j12 <= 2147483647L) {
                    long j13 = (j12 << 32) + j11;
                    if (this.f7652j) {
                        j13 = -j13;
                    }
                    return BigDecimal.valueOf(j13);
                }
                iArr = new int[]{i16, i15};
            } else {
                iArr = new int[]{i13, this.f7658p, this.f7659q};
            }
            return new BigDecimal(m10018r0(this.f7652j, iArr));
        }
        if (b11 != 2) {
            if (b11 == 3) {
                try {
                    return new BigDecimal(this.f7660r);
                } catch (NumberFormatException e11) {
                    throw new JSONException(mo10047K0("read decimal error, value " + this.f7660r), e11);
                }
            }
            if (b11 == 4) {
                return this.f7651i ? BigDecimal.ONE : BigDecimal.ZERO;
            }
            if (b11 != 6) {
                if (b11 == 8) {
                    return new BigDecimal(this.f7660r);
                }
                throw new JSONException("TODO : " + ((int) this.f7653k));
            }
            JSONObject jSONObject = (JSONObject) this.f7661s;
            BigDecimal bigDecimal2 = jSONObject.getBigDecimal("value");
            if (bigDecimal2 == null) {
                bigDecimal2 = jSONObject.getBigDecimal("$numberDecimal");
            }
            if (bigDecimal2 != null) {
                return bigDecimal2;
            }
            throw new JSONException("TODO : " + ((int) this.f7653k));
        }
        if (this.f7654l == 0 && this.f7656n == 0 && this.f7657o == 0) {
            int i17 = this.f7658p;
            if (i17 != 0 || (i12 = this.f7659q) < 0) {
                long j14 = this.f7659q & 4294967295L;
                long j15 = i17 & 4294967295L;
                if (j15 >= -2147483648L && j15 <= 2147483647L) {
                    long j16 = (j15 << 32) + j14;
                    if (this.f7652j) {
                        j16 = -j16;
                    }
                    bigDecimal = BigDecimal.valueOf(j16, this.f7655m);
                }
            } else {
                if (this.f7652j) {
                    i12 = -i12;
                }
                bigDecimal = BigDecimal.valueOf(i12, this.f7655m);
            }
        } else {
            bigDecimal = null;
        }
        if (bigDecimal == null) {
            int i18 = this.f7656n;
            if (i18 == 0) {
                int i19 = this.f7657o;
                if (i19 == 0) {
                    int i21 = this.f7658p;
                    if (i21 == 0) {
                        iArr3 = new int[]{this.f7659q};
                        bigDecimal = new BigDecimal(m10018r0(this.f7652j, iArr3), this.f7655m);
                    } else {
                        iArr2 = new int[]{i21, this.f7659q};
                    }
                } else {
                    iArr2 = new int[]{i19, this.f7658p, this.f7659q};
                }
            } else {
                iArr2 = new int[]{i18, this.f7657o, this.f7658p, this.f7659q};
            }
            iArr3 = iArr2;
            bigDecimal = new BigDecimal(m10018r0(this.f7652j, iArr3), this.f7655m);
        }
        if (this.f7654l == 0) {
            return bigDecimal;
        }
        return BigDecimal.valueOf(Double.parseDouble(bigDecimal + ExifInterface.LONGITUDE_EAST + ((int) this.f7654l)));
    }

    /* renamed from: q1 */
    public boolean mo10143q1() {
        if (this.f7646d != '}') {
            return false;
        }
        mo10106g1();
        return true;
    }

    /* renamed from: r1 */
    public boolean mo10146r1() {
        if (this.f7646d != '{') {
            return false;
        }
        mo10106g1();
        return true;
    }

    /* renamed from: t0 */
    public C3837b m10153t0() {
        return this.f7643a;
    }

    /* renamed from: t3 */
    public final long m10155t3(Map map) {
        if (map.get("val") instanceof Number) {
            return ((Number) r0).intValue();
        }
        throw new JSONException("parseLong error, value : " + map);
    }

    /* renamed from: v */
    public void m10159v(byte[] bArr, int i11, int i12) {
        int i13;
        long j11;
        long j12;
        long j13;
        int i14 = i12 - i11;
        if (this.f7655m > 0) {
            i14--;
        }
        if (i14 > 38) {
            throw new JSONException("number too large : " + new String(bArr, i11, i14));
        }
        int i15 = i14 % 9;
        int i16 = i11 + (i15 != 0 ? i15 : 9);
        int i17 = i11 + 1;
        char c11 = (char) bArr[i11];
        if (c11 == '.') {
            c11 = (char) bArr[i17];
            i17 = i11 + 2;
            i13 = i16 + 1;
        } else {
            i13 = i16;
        }
        int i18 = c11 - '0';
        while (i17 < i16) {
            char c12 = (char) bArr[i17];
            if (c12 == '.') {
                i17++;
                c12 = (char) bArr[i17];
                i13++;
                if (i16 < i12) {
                    i16++;
                }
            }
            i18 = (i18 * 10) + (c12 - '0');
            i17++;
        }
        this.f7659q = i18;
        while (i13 < i12) {
            int i19 = i13 + 9;
            int i21 = i13 + 1;
            char c13 = (char) bArr[i13];
            if (c13 == '.') {
                int i22 = i13 + 2;
                c13 = (char) bArr[i21];
                i13 += 10;
                i21 = i22;
                i19 = i13;
            } else {
                i13 = i19;
            }
            int i23 = c13 - '0';
            while (i21 < i19) {
                char c14 = (char) bArr[i21];
                if (c14 == '.') {
                    i21++;
                    c14 = (char) bArr[i21];
                    i13++;
                    i19++;
                }
                i23 = (i23 * 10) + (c14 - '0');
                i21++;
            }
            long j14 = 4294967295L;
            long j15 = i23 & 4294967295L;
            long j16 = 0;
            int i24 = 3;
            while (i24 >= 0) {
                if (i24 == 0) {
                    j12 = j14;
                    j13 = (C38398C.NANOS_PER_SECOND * (this.f7656n & j12)) + j16;
                    this.f7656n = (int) j13;
                } else if (i24 == 1) {
                    j12 = j14;
                    j13 = (C38398C.NANOS_PER_SECOND * (this.f7657o & j12)) + j16;
                    this.f7657o = (int) j13;
                } else if (i24 == 2) {
                    j12 = j14;
                    j13 = (C38398C.NANOS_PER_SECOND * (this.f7658p & j12)) + j16;
                    this.f7658p = (int) j13;
                } else {
                    if (i24 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    j12 = j14;
                    j13 = (C38398C.NANOS_PER_SECOND * (this.f7659q & j12)) + j16;
                    this.f7659q = (int) j13;
                }
                j16 = j13 >>> 32;
                i24--;
                j14 = j12;
            }
            long j17 = j14;
            long j18 = (this.f7659q & j17) + j15;
            this.f7659q = (int) j18;
            long j19 = j18 >>> 32;
            for (int i25 = 2; i25 >= 0; i25--) {
                if (i25 == 0) {
                    j11 = (this.f7656n & j17) + j19;
                    this.f7656n = (int) j11;
                } else if (i25 == 1) {
                    j11 = (this.f7657o & j17) + j19;
                    this.f7657o = (int) j11;
                } else if (i25 == 2) {
                    j11 = (this.f7658p & j17) + j19;
                    this.f7658p = (int) j11;
                } else {
                    if (i25 != 3) {
                        throw new ArithmeticException("BigInteger would overflow supported range");
                    }
                    j11 = (this.f7659q & j17) + j19;
                    this.f7659q = (int) j11;
                }
                j19 = j11 >>> 32;
            }
        }
    }

    /* renamed from: v0 */
    public int m10160v0() {
        int i11;
        switch (this.f7653k) {
            case 1:
                return (this.f7657o == 0 && this.f7658p == 0 && (i11 = this.f7659q) != Integer.MIN_VALUE) ? this.f7652j ? -i11 : i11 : m10026A0().intValue();
            case 2:
                return m10026A0().intValue();
            case 3:
                return m10148r3(this.f7660r);
            case 4:
                return this.f7651i ? 1 : 0;
            case 6:
                Number numberM10162v3 = m10162v3((Map) this.f7661s);
                if (numberM10162v3 != null) {
                    return numberM10162v3.intValue();
                }
            case 5:
                return 0;
            case 7:
                return m10145q3((List) this.f7661s);
            default:
                throw new JSONException("TODO : " + ((int) this.f7653k));
        }
    }

    /* renamed from: v3 */
    public final Number m10162v3(Map map) {
        Object obj = map.get("val");
        if (obj instanceof Number) {
            return (Number) obj;
        }
        return null;
    }

    /* renamed from: w0 */
    public Long m10163w0() {
        int[] iArr;
        int i11;
        switch (this.f7653k) {
            case 1:
                int i12 = this.f7657o;
                if (i12 == 0 && this.f7658p == 0 && (i11 = this.f7659q) != Integer.MIN_VALUE) {
                    return Long.valueOf(this.f7652j ? -i11 : i11);
                }
                int i13 = this.f7656n;
                if (i13 != 0) {
                    iArr = new int[]{i13, i12, this.f7658p, this.f7659q};
                } else if (i12 == 0) {
                    int i14 = this.f7658p;
                    if (i14 == Integer.MIN_VALUE && this.f7659q == 0 && !this.f7652j) {
                        return Long.MIN_VALUE;
                    }
                    int i15 = this.f7659q;
                    long j11 = i15 & 4294967295L;
                    long j12 = 4294967295L & i14;
                    if (j12 >= -2147483648L && j12 <= 2147483647L) {
                        long j13 = (j12 << 32) + j11;
                        if (this.f7652j) {
                            j13 = -j13;
                        }
                        return Long.valueOf(j13);
                    }
                    iArr = new int[]{i14, i15};
                } else {
                    iArr = new int[]{i12, this.f7658p, this.f7659q};
                }
                return Long.valueOf(m10018r0(this.f7652j, iArr).longValue());
            case 2:
                return Long.valueOf(m10026A0().longValue());
            case 3:
                return Long.valueOf(m10152s3(this.f7660r));
            case 4:
                return Long.valueOf(this.f7651i ? 1L : 0L);
            case 6:
                Number numberM10162v3 = m10162v3((Map) this.f7661s);
                if (numberM10162v3 != null) {
                    return Long.valueOf(numberM10162v3.longValue());
                }
            case 5:
                return null;
            default:
                throw new JSONException("TODO");
        }
    }

    public boolean wasNull() {
        return this.f7650h;
    }

    /* renamed from: x0 */
    public long m10166x0() {
        int i11;
        switch (this.f7653k) {
            case 1:
                return (this.f7657o == 0 && this.f7658p == 0 && (i11 = this.f7659q) != Integer.MIN_VALUE) ? this.f7652j ? -i11 : i11 : m10026A0().longValue();
            case 2:
                return m10026A0().longValue();
            case 3:
                return m10152s3(this.f7660r);
            case 4:
                return this.f7651i ? 1L : 0L;
            case 5:
                return 0L;
            case 6:
                return m10155t3((Map) this.f7661s);
            case 7:
                return m10145q3((List) this.f7661s);
            default:
                throw new JSONException("TODO");
        }
    }

    /* renamed from: y0 */
    public Locale m10169y0() {
        return this.f7643a.m10185k();
    }

    public JSONReader(C3837b c3837b) {
        this.f7643a = c3837b;
    }

    /* renamed from: A1 */
    public static JSONReader m9991A1(String str) {
        str.getClass();
        return new C3895n1(C3885l.m10600d(), str, str.toCharArray(), 0, str.length());
    }

    /* renamed from: B1 */
    public static JSONReader m9992B1(String str, int i11, int i12) {
        str.getClass();
        return new C3895n1(C3885l.m10600d(), str, str.toCharArray(), i11, i12);
    }

    /* renamed from: C1 */
    public static JSONReader m9993C1(String str, int i11, int i12, C3837b c3837b) {
        str.getClass();
        return new C3895n1(c3837b, str, str.toCharArray(), i11, i12);
    }

    /* renamed from: D1 */
    public static JSONReader m9994D1(String str, C3837b c3837b) {
        str.getClass();
        return new C3895n1(c3837b, str, str.toCharArray(), 0, str.length());
    }

    /* renamed from: E1 */
    public static JSONReader m9995E1(byte[] bArr) {
        return new C3899o1(C3885l.m10600d(), bArr, 0, bArr.length);
    }

    /* renamed from: G1 */
    public static JSONReader m9997G1(byte[] bArr, int i11, int i12, Charset charset) {
        C3837b c3837bM10600d = C3885l.m10600d();
        if (charset == StandardCharsets.UTF_8) {
            return new C3899o1(c3837bM10600d, bArr, i11, i12);
        }
        if (charset == StandardCharsets.UTF_16) {
            return new C3895n1(c3837bM10600d, bArr, i11, i12);
        }
        if (charset != StandardCharsets.US_ASCII && charset != StandardCharsets.ISO_8859_1) {
            throw new JSONException("not support charset " + charset);
        }
        return new C4290x0(c3837bM10600d, null, bArr, i11, i12);
    }

    /* renamed from: S1 */
    public static JSONReader m10010S1(byte[] bArr, Feature... featureArr) {
        C3837b c3837bM10600d = C3885l.m10600d();
        c3837bM10600d.m10178d(featureArr);
        return new C3875i1(c3837bM10600d, bArr, 0, bArr.length);
    }

    @Deprecated
    /* renamed from: t1 */
    public static JSONReader m10019t1(C3837b c3837b, String str) {
        return m9994D1(str, c3837b);
    }

    /* renamed from: w1 */
    public static JSONReader m10022w1(InputStream inputStream, Charset charset) {
        C3837b c3837bM10600d = C3885l.m10600d();
        if (charset != StandardCharsets.UTF_8 && charset != null) {
            if (charset == StandardCharsets.UTF_16) {
                return new C3895n1(c3837bM10600d, inputStream);
            }
            throw new JSONException("not support charset " + charset);
        }
        return new C3899o1(c3837bM10600d, inputStream);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* renamed from: A2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LocalDate mo10027A2() {
        LocalDateTime localDateTimeMo10046J2;
        if (mo10139p1()) {
            return null;
        }
        if (mo10060R0()) {
            long jMo10172z2 = mo10172z2();
            if (this.f7643a.f7669f) {
                jMo10172z2 *= 1000;
            }
            return Instant.ofEpochMilli(jMo10172z2).atZone(this.f7643a.m10193s()).toLocalDate();
        }
        C3837b c3837b = this.f7643a;
        if (c3837b.f7664a == null || c3837b.f7665b || c3837b.f7666c || c3837b.f7667d || c3837b.f7670g) {
            int iMo10035E0 = mo10035E0();
            if (iMo10035E0 != 19) {
                switch (iMo10035E0) {
                    case 8:
                        LocalDate localDateMo10034D2 = mo10034D2();
                        if (localDateMo10034D2 != null) {
                            localDateTimeMo10046J2 = LocalDateTime.of(localDateMo10034D2, LocalTime.MIN);
                            break;
                        } else {
                            localDateTimeMo10046J2 = null;
                            break;
                        }
                    case 9:
                        LocalDate localDateMo10036E2 = mo10036E2();
                        if (localDateMo10036E2 != null) {
                            localDateTimeMo10046J2 = LocalDateTime.of(localDateMo10036E2, LocalTime.MIN);
                            break;
                        }
                        break;
                    case 10:
                        LocalDate localDateMo10029B2 = mo10029B2();
                        if (localDateMo10029B2 != null) {
                            localDateTimeMo10046J2 = LocalDateTime.of(localDateMo10029B2, LocalTime.MIN);
                            break;
                        }
                        break;
                    case 11:
                        LocalDate localDateMo10031C2 = mo10031C2();
                        if (localDateMo10031C2 != null) {
                            localDateTimeMo10046J2 = LocalDateTime.of(localDateMo10031C2, LocalTime.MIN);
                            break;
                        }
                        break;
                    default:
                        if (iMo10035E0 > 20) {
                            localDateTimeMo10046J2 = mo10048K2(iMo10035E0);
                            break;
                        }
                        break;
                }
            } else {
                localDateTimeMo10046J2 = mo10046J2();
            }
            if (localDateTimeMo10046J2 != null) {
                return localDateTimeMo10046J2.toLocalDate();
            }
        }
        String strMo10101e3 = mo10101e3();
        if (strMo10101e3.isEmpty() || "null".equals(strMo10101e3)) {
            return null;
        }
        DateTimeFormatter dateTimeFormatterM10182h = this.f7643a.m10182h();
        if (dateTimeFormatterM10182h != null) {
            return this.f7643a.f7672i ? LocalDateTime.parse(strMo10101e3, dateTimeFormatterM10182h).toLocalDate() : LocalDate.parse(strMo10101e3, dateTimeFormatterM10182h);
        }
        if (C4281z.m11265k(strMo10101e3)) {
            return Instant.ofEpochMilli(Long.parseLong(strMo10101e3)).atZone(this.f7643a.m10193s()).toLocalDate();
        }
        throw new JSONException("not support input : " + strMo10101e3);
    }

    /* renamed from: F2 */
    public LocalDateTime mo10038F2() throws NumberFormatException {
        if (mo10060R0()) {
            return Instant.ofEpochMilli(mo10172z2()).atZone(this.f7643a.m10193s()).toLocalDateTime();
        }
        C3837b c3837b = this.f7643a;
        if (c3837b.f7664a == null || c3837b.f7665b || c3837b.f7666c || c3837b.f7667d || c3837b.f7670g) {
            int iMo10035E0 = mo10035E0();
            switch (iMo10035E0) {
                case 8:
                    LocalDate localDateMo10034D2 = mo10034D2();
                    if (localDateMo10034D2 != null) {
                        return LocalDateTime.of(localDateMo10034D2, LocalTime.MIN);
                    }
                    return null;
                case 9:
                    LocalDate localDateMo10036E2 = mo10036E2();
                    if (localDateMo10036E2 != null) {
                        return LocalDateTime.of(localDateMo10036E2, LocalTime.MIN);
                    }
                    return null;
                case 10:
                    LocalDate localDateMo10029B2 = mo10029B2();
                    if (localDateMo10029B2 != null) {
                        return LocalDateTime.of(localDateMo10029B2, LocalTime.MIN);
                    }
                    return null;
                case 11:
                    LocalDate localDateMo10031C2 = mo10031C2();
                    if (localDateMo10031C2 != null) {
                        return LocalDateTime.of(localDateMo10031C2, LocalTime.MIN);
                    }
                    return null;
                case 16:
                    return mo10040G2();
                case 17:
                    return mo10042H2();
                case 18:
                    return mo10044I2();
                case 19:
                    return mo10046J2();
                case 20:
                    ZonedDateTime zonedDateTimeMo10121k3 = mo10121k3(iMo10035E0);
                    if (zonedDateTimeMo10121k3 != null) {
                        return zonedDateTimeMo10121k3.toLocalDateTime();
                    }
                    break;
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    LocalDateTime localDateTimeMo10048K2 = mo10048K2(iMo10035E0);
                    if (localDateTimeMo10048K2 != null) {
                        return localDateTimeMo10048K2;
                    }
                    ZonedDateTime zonedDateTimeMo10121k32 = mo10121k3(iMo10035E0);
                    if (zonedDateTimeMo10121k32 != null) {
                        return zonedDateTimeMo10121k32.toLocalDateTime();
                    }
                    break;
            }
        }
        String strMo10101e3 = mo10101e3();
        if (!strMo10101e3.isEmpty() && !"null".equals(strMo10101e3)) {
            DateTimeFormatter dateTimeFormatterM10182h = this.f7643a.m10182h();
            if (dateTimeFormatterM10182h != null) {
                return !this.f7643a.f7672i ? LocalDateTime.of(LocalDate.parse(strMo10101e3, dateTimeFormatterM10182h), LocalTime.MIN) : LocalDateTime.parse(strMo10101e3, dateTimeFormatterM10182h);
            }
            if (C4281z.m11265k(strMo10101e3)) {
                long j11 = Long.parseLong(strMo10101e3);
                if (this.f7643a.f7669f) {
                    j11 *= 1000;
                }
                return LocalDateTime.ofInstant(Instant.ofEpochMilli(j11), this.f7643a.m10193s());
            }
            if (strMo10101e3.startsWith("/Date(") && strMo10101e3.endsWith(")/")) {
                String strSubstring = strMo10101e3.substring(6, strMo10101e3.length() - 2);
                int iIndexOf = strSubstring.indexOf(43);
                if (iIndexOf == -1) {
                    iIndexOf = strSubstring.indexOf(45);
                }
                if (iIndexOf != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(strSubstring)), this.f7643a.m10193s());
            }
            throw new JSONException(mo10047K0("read LocalDateTime error " + strMo10101e3));
        }
        this.f7650h = true;
        return null;
    }

    /* renamed from: L2 */
    public LocalTime mo10050L2() {
        if (mo10139p1()) {
            return null;
        }
        if (mo10060R0()) {
            return Instant.ofEpochMilli(mo10172z2()).atZone(this.f7643a.m10193s()).toLocalTime();
        }
        int iMo10035E0 = mo10035E0();
        if (iMo10035E0 != 5) {
            if (iMo10035E0 != 8) {
                if (iMo10035E0 != 18) {
                    if (iMo10035E0 == 19) {
                        return mo10046J2().toLocalTime();
                    }
                    switch (iMo10035E0) {
                        case 10:
                            return mo10052M2();
                        case 11:
                            return mo10054N2();
                        case 12:
                            return mo10056O2();
                        default:
                            String strMo10101e3 = mo10101e3();
                            if (strMo10101e3.isEmpty() || "null".equals(strMo10101e3)) {
                                return null;
                            }
                            if (C4281z.m11265k(strMo10101e3)) {
                                return Instant.ofEpochMilli(Long.parseLong(strMo10101e3)).atZone(this.f7643a.m10193s()).toLocalTime();
                            }
                            throw new JSONException("not support len : " + iMo10035E0);
                    }
                }
                return mo10057P2();
            }
            return mo10061R2();
        }
        return mo10059Q2();
    }

    /* renamed from: T0 */
    public boolean m10064T0() {
        LocalDate localDateMo10034D2;
        if (!mo10082Z0()) {
            return false;
        }
        switch (mo10035E0()) {
            case 8:
                localDateMo10034D2 = mo10034D2();
                break;
            case 9:
                localDateMo10034D2 = mo10036E2();
                break;
            case 10:
                localDateMo10034D2 = mo10029B2();
                break;
            case 11:
                localDateMo10034D2 = mo10031C2();
                break;
            default:
                return false;
        }
        if (localDateMo10034D2 == null) {
            return false;
        }
        return true;
    }

    /* renamed from: U0 */
    public boolean m10067U0() {
        if (!mo10082Z0()) {
            return false;
        }
        int iMo10035E0 = mo10035E0();
        switch (iMo10035E0) {
            case 16:
                if (mo10040G2() != null) {
                }
                break;
            case 17:
                if (mo10042H2() != null) {
                }
                break;
            case 18:
                if (mo10044I2() != null) {
                }
                break;
            case 19:
                if (mo10046J2() != null) {
                }
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                if (mo10048K2(iMo10035E0) != null) {
                }
                break;
        }
        return false;
    }

    /* renamed from: W2 */
    public Number mo10075W2() {
        mo10081Y2();
        return m10026A0();
    }

    /* renamed from: X2 */
    public void mo10078X2(InterfaceC3996ga interfaceC3996ga, boolean z11) {
        mo10081Y2();
        interfaceC3996ga.mo10829f(m10026A0());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e  */
    /* renamed from: Z2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> mo10084Z2() {
        Map<String, Object> jSONObject;
        Object objMo10101e3;
        mo10146r1();
        C3837b c3837b = this.f7643a;
        Supplier<Map> supplier = c3837b.f7679p;
        if (supplier == null) {
            if ((c3837b.f7676m & Feature.UseNativeObject.mask) != 0) {
                jSONObject = new HashMap<>();
            } else {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = (Map) supplier.get();
        }
        boolean z11 = false;
        int i11 = 0;
        while (this.f7646d != '}') {
            String strMo10132n2 = mo10132n2();
            if (strMo10132n2 == null) {
                if (this.f7646d != 26) {
                    strMo10132n2 = m10144q2();
                    mo10119k1(':');
                } else {
                    throw new JSONException("input end");
                }
            }
            if (i11 == 0 && (this.f7643a.f7676m & Feature.ErrorOnNotSupportAutoType.mask) != 0 && C41018p2.f149107x.equals(strMo10132n2)) {
                throw new JSONException("autoType not support : " + mo10101e3());
            }
            char c11 = this.f7646d;
            if (c11 != '\"' && c11 != '\'') {
                if (c11 != '+' && c11 != '-') {
                    if (c11 != 'I') {
                        if (c11 != '[') {
                            if (c11 != 'f') {
                                if (c11 != 'n') {
                                    if (c11 != 't') {
                                        if (c11 != '{') {
                                            switch (c11) {
                                                case '/':
                                                    mo10106g1();
                                                    if (this.f7646d == '/') {
                                                        mo10129m3();
                                                        break;
                                                    } else {
                                                        continue;
                                                    }
                                                case '0':
                                                case '1':
                                                case '2':
                                                case '3':
                                                case '4':
                                                case '5':
                                                case '6':
                                                case '7':
                                                case '8':
                                                case '9':
                                                    break;
                                                default:
                                                    throw new JSONException(mo10047K0("illegal input " + this.f7646d));
                                            }
                                        } else {
                                            objMo10101e3 = mo10084Z2();
                                        }
                                    }
                                } else {
                                    mo10069U2();
                                    objMo10101e3 = null;
                                }
                            } else {
                                objMo10101e3 = Boolean.valueOf(mo10117j2());
                            }
                        } else {
                            objMo10101e3 = mo10087a2();
                        }
                    } else if (mo10113i1()) {
                        objMo10101e3 = Double.valueOf(Double.POSITIVE_INFINITY);
                    } else {
                        throw new JSONException(mo10047K0("illegal input " + this.f7646d));
                    }
                } else {
                    mo10081Y2();
                    objMo10101e3 = m10026A0();
                }
                i11++;
            } else {
                objMo10101e3 = mo10101e3();
            }
            jSONObject.put(strMo10132n2, objMo10101e3);
            i11++;
        }
        mo10106g1();
        if (this.f7646d == ',') {
            z11 = true;
        }
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dd  */
    /* renamed from: a2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List mo10087a2() {
        Object objMo10101e3;
        List jSONArray;
        JSONArray jSONArray2;
        ArrayList arrayList;
        List list;
        mo10106g1();
        boolean z11 = false;
        List list2 = null;
        Object obj = null;
        Object obj2 = null;
        int i11 = 0;
        while (true) {
            char c11 = this.f7646d;
            if (c11 != '\"' && c11 != '\'') {
                if (c11 != '+' && c11 != '-') {
                    if (c11 != '[') {
                        if (c11 != ']') {
                            if (c11 != 'f') {
                                if (c11 != 'n') {
                                    if (c11 != 't') {
                                        if (c11 != '{') {
                                            switch (c11) {
                                                case '0':
                                                case '1':
                                                case '2':
                                                case '3':
                                                case '4':
                                                case '5':
                                                case '6':
                                                case '7':
                                                case '8':
                                                case '9':
                                                    break;
                                                default:
                                                    throw new JSONException("TODO : " + this.f7646d);
                                            }
                                        } else {
                                            C3837b c3837b = this.f7643a;
                                            if (c3837b.f7681r == null && (c3837b.f7676m & Feature.SupportAutoType.mask) == 0) {
                                                objMo10101e3 = mo10084Z2();
                                            } else {
                                                objMo10101e3 = C4018i9.f8196c.mo9758e(this, null, null, 0L);
                                            }
                                        }
                                    }
                                } else {
                                    mo10069U2();
                                    objMo10101e3 = null;
                                }
                            } else {
                                objMo10101e3 = Boolean.valueOf(mo10117j2());
                            }
                        } else {
                            mo10106g1();
                            if (list2 == null) {
                                C3837b c3837b2 = this.f7643a;
                                Supplier<List> supplier = c3837b2.f7680q;
                                if (supplier != null) {
                                    list = (List) supplier.get();
                                } else if (c3837b2.m10194t(Feature.UseNativeObject)) {
                                    if (i11 == 2) {
                                        list = arrayList;
                                        arrayList = new ArrayList(2);
                                    } else {
                                        list = arrayList;
                                        arrayList = new ArrayList(1);
                                    }
                                } else if (i11 == 2) {
                                    list = jSONArray2;
                                    jSONArray2 = new JSONArray(2);
                                } else {
                                    list = jSONArray2;
                                    jSONArray2 = new JSONArray(1);
                                }
                                list2 = list;
                                if (i11 == 1) {
                                    list2.add(obj);
                                } else if (i11 == 2) {
                                    list2.add(obj);
                                    list2.add(obj2);
                                }
                            }
                            if (this.f7646d == ',') {
                                z11 = true;
                            }
                            this.f7647e = z11;
                            if (z11) {
                                mo10106g1();
                            }
                            return list2;
                        }
                    } else {
                        objMo10101e3 = mo10087a2();
                    }
                } else {
                    mo10081Y2();
                    objMo10101e3 = m10026A0();
                }
            } else {
                objMo10101e3 = mo10101e3();
            }
            if (i11 == 0) {
                obj = objMo10101e3;
            } else if (i11 == 1) {
                obj2 = objMo10101e3;
            } else if (i11 == 2) {
                Supplier<List> supplier2 = this.f7643a.f7680q;
                if (supplier2 != null) {
                    jSONArray = (List) supplier2.get();
                } else {
                    jSONArray = new JSONArray();
                }
                list2 = jSONArray;
                list2.add(obj);
                list2.add(obj2);
                list2.add(objMo10101e3);
            } else {
                list2.add(objMo10101e3);
            }
            i11++;
        }
    }

    /* renamed from: b2 */
    public List mo10091b2(Type type) {
        boolean z11;
        if (mo10139p1()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (mo10119k1('[')) {
            while (!mo10119k1(']')) {
                arrayList.add(mo10068U1(type));
                char c11 = this.f7646d;
                if (c11 == '}' || c11 == 26) {
                    throw new JSONException("illegal input : " + this.f7646d + ", offset " + m10030C0());
                }
            }
            if (this.f7646d == ',') {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f7647e = z11;
            if (z11) {
                mo10106g1();
            }
            return arrayList;
        }
        throw new JSONException("syntax error : " + this.f7646d);
    }

    /* renamed from: d2 */
    public void m10097d2(List list, Type type) {
        m10094c2(list, type);
    }

    /* renamed from: e2 */
    public Object[] m10100e2(Type[] typeArr) {
        if (mo10139p1()) {
            return null;
        }
        if (mo10119k1('[')) {
            Object[] objArr = new Object[typeArr.length];
            int i11 = 0;
            boolean z11 = false;
            while (true) {
                if (i11 >= typeArr.length) {
                    break;
                }
                if (i11 != 0) {
                    if (mo10119k1(']')) {
                        z11 = true;
                        break;
                    }
                    if (m10055O0()) {
                        break;
                    }
                }
                objArr[i11] = mo10068U1(typeArr[i11]);
                if (i11 == typeArr.length - 1) {
                    z11 = true;
                }
                i11++;
            }
            if (z11) {
                return objArr;
            }
            throw new JSONException(mo10047K0("syntax error"));
        }
        throw new JSONException(mo10047K0("syntax error"));
    }

    /* renamed from: f2 */
    public BigDecimal mo10103f2() {
        mo10081Y2();
        return m10142q0();
    }

    /* renamed from: f3 */
    public void mo10104f3(InterfaceC3996ga interfaceC3996ga, boolean z11) {
        String strMo10101e3 = mo10101e3();
        if (z11) {
            interfaceC3996ga.accept(C3853d.m10462Z0(strMo10101e3));
        } else {
            interfaceC3996ga.accept(strMo10101e3);
        }
    }

    /* renamed from: g2 */
    public BigInteger mo10107g2() {
        mo10081Y2();
        return m10149s0();
    }

    /* renamed from: g3 */
    public long mo10108g3() {
        return mo10115i3();
    }

    /* renamed from: i2 */
    public Boolean m10114i2() {
        if (mo10070V0()) {
            mo10069U2();
            return null;
        }
        boolean zMo10117j2 = mo10117j2();
        if (!zMo10117j2 && this.f7650h) {
            return null;
        }
        return Boolean.valueOf(zMo10117j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    /* renamed from: j3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ZonedDateTime mo10118j3() throws NumberFormatException {
        LocalDateTime localDateTimeOf;
        if (mo10060R0()) {
            long jMo10172z2 = mo10172z2();
            if (this.f7643a.f7669f) {
                jMo10172z2 *= 1000;
            }
            return Instant.ofEpochMilli(jMo10172z2).atZone(this.f7643a.m10193s());
        }
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("TODO : " + this.f7646d);
        }
        C3837b c3837b = this.f7643a;
        if (c3837b.f7664a == null || c3837b.f7665b || c3837b.f7666c || c3837b.f7667d || c3837b.f7670g) {
            int iMo10035E0 = mo10035E0();
            switch (iMo10035E0) {
                case 8:
                    LocalDate localDateMo10034D2 = mo10034D2();
                    localDateTimeOf = localDateMo10034D2 == null ? null : LocalDateTime.of(localDateMo10034D2, LocalTime.MIN);
                    if (localDateTimeOf != null) {
                        return ZonedDateTime.ofLocal(localDateTimeOf, this.f7643a.m10193s(), null);
                    }
                    break;
                case 9:
                    LocalDate localDateMo10036E2 = mo10036E2();
                    if (localDateMo10036E2 != null) {
                        localDateTimeOf = LocalDateTime.of(localDateMo10036E2, LocalTime.MIN);
                    }
                    if (localDateTimeOf != null) {
                    }
                    break;
                case 10:
                    LocalDate localDateMo10029B2 = mo10029B2();
                    if (localDateMo10029B2 != null) {
                        localDateTimeOf = LocalDateTime.of(localDateMo10029B2, LocalTime.MIN);
                    }
                    if (localDateTimeOf != null) {
                    }
                    break;
                case 11:
                    localDateTimeOf = LocalDateTime.of(mo10031C2(), LocalTime.MIN);
                    if (localDateTimeOf != null) {
                    }
                    break;
                case 12:
                case 13:
                case 14:
                case 15:
                default:
                    ZonedDateTime zonedDateTimeMo10121k3 = mo10121k3(iMo10035E0);
                    if (zonedDateTimeMo10121k3 != null) {
                        return zonedDateTimeMo10121k3;
                    }
                    if (localDateTimeOf != null) {
                    }
                    break;
                case 16:
                    localDateTimeOf = mo10040G2();
                    if (localDateTimeOf != null) {
                    }
                    break;
                case 17:
                    localDateTimeOf = mo10042H2();
                    if (localDateTimeOf != null) {
                    }
                    break;
                case 18:
                    localDateTimeOf = mo10044I2();
                    if (localDateTimeOf != null) {
                    }
                    break;
                case 19:
                    localDateTimeOf = mo10046J2();
                    if (localDateTimeOf != null) {
                    }
                    break;
            }
        }
        String strMo10101e3 = mo10101e3();
        if (strMo10101e3.isEmpty() || "null".equals(strMo10101e3)) {
            return null;
        }
        DateTimeFormatter dateTimeFormatterM10182h = this.f7643a.m10182h();
        if (dateTimeFormatterM10182h != null) {
            return !this.f7643a.f7672i ? ZonedDateTime.of(LocalDate.parse(strMo10101e3, dateTimeFormatterM10182h), LocalTime.MIN, this.f7643a.m10193s()) : ZonedDateTime.of(LocalDateTime.parse(strMo10101e3, dateTimeFormatterM10182h), this.f7643a.m10193s());
        }
        if (!C4281z.m11265k(strMo10101e3)) {
            return ZonedDateTime.parse(strMo10101e3);
        }
        long j11 = Long.parseLong(strMo10101e3);
        if (this.f7643a.f7669f) {
            j11 *= 1000;
        }
        return Instant.ofEpochMilli(j11).atZone(this.f7643a.m10193s());
    }

    /* renamed from: k2 */
    public char mo10120k2() {
        String strMo10101e3 = mo10101e3();
        if (strMo10101e3 != null && !strMo10101e3.isEmpty()) {
            return strMo10101e3.charAt(0);
        }
        this.f7650h = true;
        return (char) 0;
    }

    /* renamed from: n0 */
    public void m10130n0() {
        mo10106g1();
    }

    /* renamed from: p3 */
    public int mo10141p3() {
        mo10106g1();
        return 0;
    }

    /* renamed from: q2 */
    public String m10144q2() {
        mo10140p2();
        return mo10156u0();
    }

    /* renamed from: q3 */
    public final int m10145q3(List list) {
        if (list.size() == 1) {
            Object obj = list.get(0);
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
        }
        throw new JSONException("parseLong error, field : value " + list);
    }

    /* renamed from: r3 */
    public final int m10148r3(String str) {
        if (C4281z.m11265k(str)) {
            return Integer.parseInt(str);
        }
        throw new JSONException("parseInt error, value : " + str);
    }

    /* renamed from: s0 */
    public BigInteger m10149s0() {
        Number numberM10026A0 = m10026A0();
        if (numberM10026A0 == null) {
            return null;
        }
        if (numberM10026A0 instanceof BigInteger) {
            return (BigInteger) numberM10026A0;
        }
        return BigInteger.valueOf(numberM10026A0.longValue());
    }

    /* renamed from: s3 */
    public final long m10152s3(String str) {
        if (C4281z.m11265k(str)) {
            return Long.parseLong(str);
        }
        throw new JSONException("parseLong error, value : " + str);
    }

    /* renamed from: u3 */
    public final Number m10158u3(List list) {
        if (list.size() == 1) {
            Object obj = list.get(0);
            if (obj instanceof Number) {
                return (Number) obj;
            }
            if (obj instanceof String) {
                return new BigDecimal((String) obj);
            }
            return null;
        }
        return null;
    }

    /* renamed from: v2 */
    public Instant mo10161v2() throws NumberFormatException {
        if (mo10139p1()) {
            return null;
        }
        if (mo10073W0()) {
            long jMo10172z2 = mo10172z2();
            if (this.f7643a.f7669f) {
                jMo10172z2 *= 1000;
            }
            return Instant.ofEpochMilli(jMo10172z2);
        }
        if (mo10076X0()) {
            return C3865g.m10535a(m10028B0(C3842a0.m10395a()).mo9767s(mo10084Z2(), 0L));
        }
        ZonedDateTime zonedDateTimeMo10118j3 = mo10118j3();
        if (zonedDateTimeMo10118j3 != null) {
            return Instant.ofEpochSecond(zonedDateTimeMo10118j3.toEpochSecond(), zonedDateTimeMo10118j3.toLocalTime().getNano());
        }
        return null;
    }

    /* renamed from: w3 */
    public final String m10165w3(List list) {
        JSONWriter jSONWriterM10206K0 = JSONWriter.m10206K0();
        jSONWriterM10206K0.mo10283i1(list);
        return jSONWriterM10206K0.toString();
    }

    /* renamed from: x3 */
    public final String m10168x3(Map map) {
        JSONWriter jSONWriterM10206K0 = JSONWriter.m10206K0();
        jSONWriterM10206K0.mo10286j1(map);
        return jSONWriterM10206K0.toString();
    }
}
