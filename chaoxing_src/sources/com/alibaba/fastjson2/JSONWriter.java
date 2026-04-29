package com.alibaba.fastjson2;

import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4281z;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.text.C36700v0;
import okhttp3.HttpUrl;
import p002a1.AbstractC0019a;
import p002a1.AbstractC0023c;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0036k;
import p002a1.InterfaceC0037l;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0041p;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40917c7;
import p1035w1.InterfaceC41010o2;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class JSONWriter implements Closeable {

    /* renamed from: n */
    public static final char[] f7693n = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public final C3839a f7694a;

    /* renamed from: b */
    public final Charset f7695b;

    /* renamed from: c */
    public final boolean f7696c;

    /* renamed from: d */
    public final boolean f7697d;

    /* renamed from: e */
    public boolean f7698e;

    /* renamed from: f */
    public int f7699f;

    /* renamed from: g */
    public int f7700g;

    /* renamed from: h */
    public Object f7701h;

    /* renamed from: i */
    public IdentityHashMap<Object, C3840b> f7702i;

    /* renamed from: j */
    public C3840b f7703j;

    /* renamed from: k */
    public String f7704k;

    /* renamed from: l */
    public final char f7705l;

    /* renamed from: m */
    public final int f7706m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONWriter$a */
    public static class C3839a {

        /* renamed from: v */
        public static ZoneId f7707v = ZoneId.systemDefault();

        /* renamed from: a */
        public final C40917c7 f7708a;

        /* renamed from: b */
        public DateTimeFormatter f7709b;

        /* renamed from: c */
        public String f7710c;

        /* renamed from: d */
        public Locale f7711d;

        /* renamed from: e */
        public boolean f7712e;

        /* renamed from: f */
        public boolean f7713f;

        /* renamed from: g */
        public boolean f7714g;

        /* renamed from: h */
        public boolean f7715h;

        /* renamed from: i */
        public boolean f7716i;

        /* renamed from: j */
        public boolean f7717j;

        /* renamed from: k */
        public long f7718k;

        /* renamed from: l */
        public ZoneId f7719l;

        /* renamed from: m */
        public InterfaceC0050y f7720m;

        /* renamed from: n */
        public InterfaceC0049x f7721n;

        /* renamed from: o */
        public InterfaceC0047v f7722o;

        /* renamed from: p */
        public InterfaceC0032g0 f7723p;

        /* renamed from: q */
        public AbstractC0023c f7724q;

        /* renamed from: r */
        public AbstractC0019a f7725r;

        /* renamed from: s */
        public InterfaceC0041p f7726s;

        /* renamed from: t */
        public InterfaceC0037l f7727t;

        /* renamed from: u */
        public InterfaceC0036k f7728u;

        public C3839a(C40917c7 c40917c7) {
            if (c40917c7 == null) {
                throw new IllegalArgumentException("objectWriterProvider must not null");
            }
            this.f7718k = C3885l.f7891i;
            this.f7708a = c40917c7;
        }

        /* renamed from: b */
        public void m10350b(Feature... featureArr) {
            for (Feature feature : featureArr) {
                this.f7718k |= feature.mask;
            }
        }

        /* renamed from: c */
        public void m10351c(InterfaceC0040o... interfaceC0040oArr) {
            for (InterfaceC0040o interfaceC0040o : interfaceC0040oArr) {
                if (interfaceC0040o instanceof InterfaceC0047v) {
                    this.f7722o = (InterfaceC0047v) interfaceC0040o;
                }
                if (interfaceC0040o instanceof InterfaceC0032g0) {
                    this.f7723p = (InterfaceC0032g0) interfaceC0040o;
                }
                if (interfaceC0040o instanceof InterfaceC0049x) {
                    this.f7721n = (InterfaceC0049x) interfaceC0040o;
                }
                if (interfaceC0040o instanceof InterfaceC0050y) {
                    this.f7720m = (InterfaceC0050y) interfaceC0040o;
                }
                if (interfaceC0040o instanceof AbstractC0023c) {
                    this.f7724q = (AbstractC0023c) interfaceC0040o;
                }
                if (interfaceC0040o instanceof AbstractC0019a) {
                    this.f7725r = (AbstractC0019a) interfaceC0040o;
                }
                if (interfaceC0040o instanceof InterfaceC0041p) {
                    this.f7726s = (InterfaceC0041p) interfaceC0040o;
                }
                if (interfaceC0040o instanceof InterfaceC0037l) {
                    this.f7727t = (InterfaceC0037l) interfaceC0040o;
                }
                if (interfaceC0040o instanceof InterfaceC0036k) {
                    this.f7728u = (InterfaceC0036k) interfaceC0040o;
                }
            }
        }

        /* renamed from: A */
        public boolean m10337A() {
            return this.f7715h;
        }

        /* renamed from: B */
        public void m10338B(AbstractC0019a abstractC0019a) {
            this.f7725r = abstractC0019a;
        }

        /* renamed from: C */
        public void m10339C(AbstractC0023c abstractC0023c) {
            this.f7724q = abstractC0023c;
        }

        /* renamed from: D */
        public void m10340D(InterfaceC0036k interfaceC0036k) {
            this.f7728u = interfaceC0036k;
        }

        /* renamed from: E */
        public void m10341E(InterfaceC0037l interfaceC0037l) {
            this.f7727t = interfaceC0037l;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
        /* renamed from: F */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m10342F(String str) {
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            if (str == null || !str.equals(this.f7710c)) {
                this.f7709b = null;
            }
            if (str != null && !str.isEmpty()) {
                z12 = false;
                switch (str) {
                    case "millis":
                        z13 = false;
                        z14 = false;
                        z15 = false;
                        z16 = false;
                        break;
                    case "unixtime":
                        z13 = true;
                        z14 = false;
                        z11 = false;
                        z15 = false;
                        z16 = false;
                        break;
                    case "yyyy-MM-dd HH:mm:ss":
                        z13 = false;
                        z14 = true;
                        z11 = false;
                        z15 = true;
                        z16 = true;
                        break;
                    case "yyyy-MM-ddTHH:mm:ss":
                        str = "yyyy-MM-dd'T'HH:mm:ss";
                        z13 = false;
                        z14 = true;
                        z11 = false;
                        z15 = true;
                        z16 = false;
                        break;
                    case "iso8601":
                        z13 = false;
                        z14 = false;
                        z11 = false;
                        z12 = true;
                        z15 = false;
                        z16 = false;
                        break;
                    default:
                        z14 = str.indexOf("d") != -1;
                        z15 = str.indexOf("H") != -1;
                        z13 = false;
                        z11 = false;
                        z16 = false;
                        break;
                }
                this.f7712e = z11;
                this.f7713f = z12;
                this.f7714g = z13;
                this.f7716i = z14;
                this.f7717j = z15;
                this.f7715h = z16;
            }
            this.f7710c = str;
        }

        /* renamed from: G */
        public void m10343G(InterfaceC0041p interfaceC0041p) {
            this.f7726s = interfaceC0041p;
        }

        /* renamed from: H */
        public void m10344H(InterfaceC0047v interfaceC0047v) {
            this.f7722o = interfaceC0047v;
        }

        /* renamed from: I */
        public void m10345I(InterfaceC0049x interfaceC0049x) {
            this.f7721n = interfaceC0049x;
        }

        /* renamed from: J */
        public void m10346J(InterfaceC0050y interfaceC0050y) {
            this.f7720m = interfaceC0050y;
        }

        /* renamed from: K */
        public void m10347K(InterfaceC0032g0 interfaceC0032g0) {
            this.f7723p = interfaceC0032g0;
        }

        /* renamed from: L */
        public void m10348L(ZoneId zoneId) {
            this.f7719l = zoneId;
        }

        /* renamed from: a */
        public void m10349a(Feature feature, boolean z11) {
            if (z11) {
                this.f7718k = feature.mask | this.f7718k;
            } else {
                this.f7718k = (~feature.mask) & this.f7718k;
            }
        }

        /* renamed from: d */
        public AbstractC0019a m10352d() {
            return this.f7725r;
        }

        /* renamed from: e */
        public AbstractC0023c m10353e() {
            return this.f7724q;
        }

        /* renamed from: f */
        public InterfaceC0036k m10354f() {
            return this.f7728u;
        }

        /* renamed from: g */
        public InterfaceC0037l m10355g() {
            return this.f7727t;
        }

        /* renamed from: h */
        public String m10356h() {
            return this.f7710c;
        }

        /* renamed from: i */
        public DateTimeFormatter m10357i() {
            String str;
            if (this.f7709b == null && (str = this.f7710c) != null && !this.f7712e && !this.f7713f && !this.f7714g) {
                Locale locale = this.f7711d;
                this.f7709b = locale == null ? DateTimeFormatter.ofPattern(str) : DateTimeFormatter.ofPattern(str, locale);
            }
            return this.f7709b;
        }

        /* renamed from: j */
        public long m10358j() {
            return this.f7718k;
        }

        /* renamed from: k */
        public InterfaceC0041p m10359k() {
            return this.f7726s;
        }

        /* renamed from: l */
        public InterfaceC0047v m10360l() {
            return this.f7722o;
        }

        /* renamed from: m */
        public <T> InterfaceC41010o2<T> m10361m(Class<T> cls) {
            return this.f7708a.m166028i(cls, cls, (this.f7718k & Feature.FieldBased.mask) != 0);
        }

        /* renamed from: n */
        public <T> InterfaceC41010o2<T> m10362n(Type type, Class<T> cls) {
            return this.f7708a.m166028i(type, cls, (this.f7718k & Feature.FieldBased.mask) != 0);
        }

        /* renamed from: o */
        public InterfaceC0049x m10363o() {
            return this.f7721n;
        }

        /* renamed from: p */
        public InterfaceC0050y m10364p() {
            return this.f7720m;
        }

        /* renamed from: q */
        public C40917c7 m10365q() {
            return this.f7708a;
        }

        /* renamed from: r */
        public InterfaceC0032g0 m10366r() {
            return this.f7723p;
        }

        /* renamed from: s */
        public ZoneId m10367s() {
            if (this.f7719l == null) {
                this.f7719l = f7707v;
            }
            return this.f7719l;
        }

        /* renamed from: t */
        public boolean m10368t() {
            return this.f7716i;
        }

        /* renamed from: u */
        public boolean m10369u() {
            return this.f7717j;
        }

        /* renamed from: v */
        public boolean m10370v() {
            return this.f7713f;
        }

        /* renamed from: w */
        public boolean m10371w() {
            return this.f7712e;
        }

        /* renamed from: x */
        public boolean m10372x() {
            return this.f7714g;
        }

        /* renamed from: y */
        public boolean m10373y(long j11) {
            return (j11 & this.f7718k) != 0;
        }

        /* renamed from: z */
        public boolean m10374z(Feature feature) {
            return (this.f7718k & feature.mask) != 0;
        }

        public C3839a(C40917c7 c40917c7, Feature... featureArr) {
            if (c40917c7 != null) {
                this.f7718k = C3885l.f7891i;
                this.f7708a = c40917c7;
                for (Feature feature : featureArr) {
                    this.f7718k |= feature.mask;
                }
                return;
            }
            throw new IllegalArgumentException("objectWriterProvider must not null");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.JSONWriter$b */
    public static final class C3840b {

        /* renamed from: g */
        public static final C3840b f7729g = new C3840b((C3840b) null, "$");

        /* renamed from: a */
        public final C3840b f7730a;

        /* renamed from: b */
        public final String f7731b;

        /* renamed from: c */
        public final int f7732c;

        /* renamed from: d */
        public String f7733d;

        /* renamed from: e */
        public C3840b f7734e;

        /* renamed from: f */
        public C3840b f7735f;

        public C3840b(C3840b c3840b, String str) {
            this.f7730a = c3840b;
            this.f7731b = str;
            this.f7732c = -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C3840b.class == obj.getClass()) {
                C3840b c3840b = (C3840b) obj;
                if (this.f7732c == c3840b.f7732c && Objects.equals(this.f7730a, c3840b.f7730a) && Objects.equals(this.f7731b, c3840b.f7731b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f7730a, this.f7731b, Integer.valueOf(this.f7732c));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:152:0x02fa A[FALL_THROUGH] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01a1 A[FALL_THROUGH] */
        /* JADX WARN: Type inference failed for: r11v25, types: [char, int] */
        /* JADX WARN: Type inference failed for: r11v27, types: [int] */
        /* JADX WARN: Type inference failed for: r11v28, types: [int] */
        /* JADX WARN: Type inference failed for: r11v29 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            int i11;
            int i12;
            String str = this.f7733d;
            if (str != null) {
                return str;
            }
            byte[] bArrCopyOf = new byte[16];
            C3840b[] c3840bArr = new C3840b[4];
            int i13 = 0;
            for (C3840b c3840b = this; c3840b != null; c3840b = c3840b.f7730a) {
                if (c3840bArr.length == i13) {
                    c3840bArr = (C3840b[]) Arrays.copyOf(c3840bArr, c3840bArr.length + 4);
                }
                c3840bArr[i13] = c3840b;
                i13++;
            }
            int i14 = 1;
            int i15 = i13 - 1;
            int i16 = i15;
            int i17 = 0;
            boolean z11 = true;
            while (i16 >= 0) {
                C3840b c3840b2 = c3840bArr[i16];
                String str2 = c3840b2.f7731b;
                if (str2 == null) {
                    int i18 = c3840b2.f7732c;
                    int iM11266l = C4281z.m11266l(i18);
                    while (i17 + iM11266l + 2 >= bArrCopyOf.length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> i14));
                    }
                    bArrCopyOf[i17] = 91;
                    int i19 = i17 + 1 + iM11266l;
                    C4281z.m11260f(i18, i19, bArrCopyOf);
                    i17 = i19 + 1;
                    bArrCopyOf[i19] = 93;
                } else {
                    int i21 = i17 + 1;
                    if (i21 >= bArrCopyOf.length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> i14));
                    }
                    if (i16 != i15) {
                        bArrCopyOf[i17] = 46;
                        i17 = i21;
                    }
                    char c11 = 127;
                    int i22 = 96;
                    char c12 = 55296;
                    if (C4237b0.f8807a == 8) {
                        char[] charArray = str2.toCharArray();
                        int i23 = 0;
                        while (i23 < charArray.length) {
                            char c13 = charArray[i23];
                            if (c13 != 96 && c13 != 126) {
                                switch (c13) {
                                    default:
                                        switch (c13) {
                                            default:
                                                switch (c13) {
                                                    default:
                                                        switch (c13) {
                                                            default:
                                                                switch (c13) {
                                                                    case 91:
                                                                    case 92:
                                                                    case 93:
                                                                    case 94:
                                                                        break;
                                                                    default:
                                                                        if (c13 < i14 || c13 > c11) {
                                                                            if (c13 < c12 || c13 >= 57344) {
                                                                                if (c13 > 2047) {
                                                                                    if (i17 + 2 >= bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    bArrCopyOf[i17] = (byte) (((c13 >> 12) & 15) | 224);
                                                                                    int i24 = i17 + 2;
                                                                                    bArrCopyOf[i17 + 1] = (byte) (((c13 >> 6) & 63) | 128);
                                                                                    i17 += 3;
                                                                                    bArrCopyOf[i24] = (byte) ((c13 & 63) | 128);
                                                                                } else {
                                                                                    int i25 = i17 + 1;
                                                                                    if (i25 >= bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    bArrCopyOf[i17] = (byte) (((c13 >> 6) & 31) | 192);
                                                                                    i17 += 2;
                                                                                    bArrCopyOf[i25] = (byte) ((c13 & 63) | 128);
                                                                                }
                                                                            } else if (c13 < c12 || c13 >= 56320) {
                                                                                if (c13 >= 56320 && c13 < 57344) {
                                                                                    i12 = i17 + 1;
                                                                                    bArrCopyOf[i17] = 63;
                                                                                } else if (c13 >= 0) {
                                                                                    if (i17 == bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    i12 = i17 + 1;
                                                                                    bArrCopyOf[i17] = 63;
                                                                                } else {
                                                                                    if (i17 + 3 >= bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    bArrCopyOf[i17] = (byte) ((c13 >> 18) | 240);
                                                                                    bArrCopyOf[i17 + 1] = (byte) (((c13 >> 12) & 63) | 128);
                                                                                    bArrCopyOf[i17 + 2] = (byte) (((c13 >> 6) & 63) | 128);
                                                                                    bArrCopyOf[i17 + 3] = (byte) ((c13 & 63) | 128);
                                                                                    i23++;
                                                                                    i12 = i17 + 4;
                                                                                }
                                                                                i17 = i12;
                                                                            } else {
                                                                                if (str2.length() - i16 < 2) {
                                                                                    c13 = -1;
                                                                                } else {
                                                                                    char cCharAt = str2.charAt(i16 + 1);
                                                                                    if (cCharAt < 56320 || cCharAt >= 57344) {
                                                                                        i12 = i17 + 1;
                                                                                        bArrCopyOf[i17] = 63;
                                                                                        i17 = i12;
                                                                                    } else {
                                                                                        c13 = ((c13 << 10) + cCharAt) - 56613888;
                                                                                    }
                                                                                }
                                                                                if (c13 >= 0) {
                                                                                }
                                                                                i17 = i12;
                                                                            }
                                                                            z11 = false;
                                                                            break;
                                                                        } else {
                                                                            if (i17 == bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i17] = (byte) c13;
                                                                            i17++;
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            case 58:
                                                            case 59:
                                                            case 60:
                                                            case 61:
                                                            case 62:
                                                            case 63:
                                                            case 64:
                                                                break;
                                                        }
                                                    case 45:
                                                    case 46:
                                                    case 47:
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case 39:
                                            case 40:
                                            case 41:
                                            case 42:
                                            case 43:
                                                break;
                                        }
                                    case 33:
                                    case 34:
                                    case 35:
                                        break;
                                }
                            } else {
                                int i26 = i17 + 1;
                                if (i26 >= bArrCopyOf.length) {
                                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                }
                                bArrCopyOf[i17] = 92;
                                i17 += 2;
                                bArrCopyOf[i26] = (byte) c13;
                            }
                            i23++;
                            i14 = 1;
                            c12 = 55296;
                            c11 = 127;
                        }
                    } else {
                        int i27 = 0;
                        while (i27 < str2.length()) {
                            int iCharAt = str2.charAt(i27);
                            if (iCharAt != i22 && iCharAt != 126) {
                                switch (iCharAt) {
                                    default:
                                        switch (iCharAt) {
                                            default:
                                                switch (iCharAt) {
                                                    default:
                                                        switch (iCharAt) {
                                                            default:
                                                                switch (iCharAt) {
                                                                    case 91:
                                                                    case 92:
                                                                    case 93:
                                                                    case 94:
                                                                        break;
                                                                    default:
                                                                        if (iCharAt < 1 || iCharAt > 127) {
                                                                            if (iCharAt >= 55296 && iCharAt < 57344) {
                                                                                if (iCharAt < 55296 || iCharAt >= 56320) {
                                                                                    if (iCharAt >= 56320 && iCharAt < 57344) {
                                                                                        i11 = i17 + 1;
                                                                                        bArrCopyOf[i17] = 63;
                                                                                    }
                                                                                    i17 = i11;
                                                                                } else if (str2.length() - i16 < 2) {
                                                                                    iCharAt = -1;
                                                                                } else {
                                                                                    char cCharAt2 = str2.charAt(i16 + 1);
                                                                                    if (cCharAt2 < 56320 || cCharAt2 >= 57344) {
                                                                                        bArrCopyOf[i17] = 63;
                                                                                        i17++;
                                                                                        z11 = false;
                                                                                    } else {
                                                                                        iCharAt = ((iCharAt << 10) + cCharAt2) - 56613888;
                                                                                    }
                                                                                }
                                                                                if (iCharAt < 0) {
                                                                                    if (i17 == bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    i11 = i17 + 1;
                                                                                    bArrCopyOf[i17] = 63;
                                                                                } else {
                                                                                    if (i17 + 3 >= bArrCopyOf.length) {
                                                                                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                    }
                                                                                    bArrCopyOf[i17] = (byte) ((iCharAt >> 18) | 240);
                                                                                    bArrCopyOf[i17 + 1] = (byte) (((iCharAt >> 12) & 63) | 128);
                                                                                    bArrCopyOf[i17 + 2] = (byte) (((iCharAt >> 6) & 63) | 128);
                                                                                    i11 = i17 + 4;
                                                                                    bArrCopyOf[i17 + 3] = (byte) ((iCharAt & 63) | 128);
                                                                                    i27++;
                                                                                }
                                                                                i17 = i11;
                                                                            } else if (iCharAt > 2047) {
                                                                                if (i17 + 2 >= bArrCopyOf.length) {
                                                                                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                }
                                                                                bArrCopyOf[i17] = (byte) (((iCharAt >> 12) & 15) | 224);
                                                                                int i28 = i17 + 2;
                                                                                bArrCopyOf[i17 + 1] = (byte) (((iCharAt >> 6) & 63) | 128);
                                                                                i17 += 3;
                                                                                bArrCopyOf[i28] = (byte) ((iCharAt & 63) | 128);
                                                                            } else {
                                                                                int i29 = i17 + 1;
                                                                                if (i29 >= bArrCopyOf.length) {
                                                                                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                                }
                                                                                bArrCopyOf[i17] = (byte) (((iCharAt >> 6) & 31) | 192);
                                                                                i17 += 2;
                                                                                bArrCopyOf[i29] = (byte) ((iCharAt & 63) | 128);
                                                                            }
                                                                            z11 = false;
                                                                            break;
                                                                        } else {
                                                                            if (i17 == bArrCopyOf.length) {
                                                                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                                                            }
                                                                            bArrCopyOf[i17] = (byte) iCharAt;
                                                                            i17++;
                                                                        }
                                                                        break;
                                                                }
                                                            case 58:
                                                            case 59:
                                                            case 60:
                                                            case 61:
                                                            case 62:
                                                            case 63:
                                                            case 64:
                                                                break;
                                                        }
                                                    case 45:
                                                    case 46:
                                                    case 47:
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case 39:
                                            case 40:
                                            case 41:
                                            case 42:
                                            case 43:
                                                break;
                                        }
                                    case 33:
                                    case 34:
                                    case 35:
                                        break;
                                }
                            } else {
                                int i31 = i17 + 1;
                                if (i31 >= bArrCopyOf.length) {
                                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + (bArrCopyOf.length >> 1));
                                }
                                bArrCopyOf[i17] = 92;
                                i17 += 2;
                                bArrCopyOf[i31] = (byte) iCharAt;
                            }
                            i27++;
                            i22 = 96;
                        }
                        i16--;
                        i14 = 1;
                    }
                }
                i16--;
                i14 = 1;
            }
            String str3 = new String(bArrCopyOf, 0, i17, z11 ? StandardCharsets.US_ASCII : StandardCharsets.UTF_8);
            this.f7733d = str3;
            return str3;
        }

        public C3840b(C3840b c3840b, int i11) {
            this.f7730a = c3840b;
            this.f7731b = null;
            this.f7732c = i11;
        }
    }

    /* renamed from: A1 */
    public abstract void mo10220A1(int i11, int i12, int i13);

    /* renamed from: B1 */
    public abstract void mo10222B1(int i11, int i12, int i13);

    /* renamed from: C0 */
    public boolean m10223C0(Object obj, Class cls, long j11) {
        Class<?> cls2;
        if (obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        long j12 = j11 | this.f7694a.f7718k;
        if ((Feature.WriteClassName.mask & j12) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j12) == 0 || cls2 != HashMap.class) {
            return (j12 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.f7701h;
        }
        return false;
    }

    /* renamed from: C1 */
    public abstract void mo10224C1(BigDecimal bigDecimal);

    /* renamed from: D */
    public abstract byte[] mo10225D(Charset charset);

    /* renamed from: E1 */
    public abstract void mo10229E1(double d11);

    /* renamed from: G0 */
    public boolean m10232G0(Object obj, Class cls, long j11) {
        Class<?> cls2;
        if (obj == null || (cls2 = obj.getClass()) == cls) {
            return false;
        }
        long j12 = j11 | this.f7694a.f7718k;
        if ((Feature.WriteClassName.mask & j12) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j12) != 0) {
            if (cls2 == HashMap.class) {
                if (cls == null || cls == Object.class || cls == Map.class || cls == AbstractMap.class) {
                    return false;
                }
            } else if (cls2 == ArrayList.class) {
                return false;
            }
        }
        return (j12 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.f7701h;
    }

    /* renamed from: I1 */
    public abstract void mo10237I1(float f11);

    /* renamed from: K1 */
    public abstract void mo10240K1(byte[] bArr);

    /* renamed from: O1 */
    public abstract void mo10244O1(int i11);

    /* renamed from: Q1 */
    public abstract void mo10246Q1(long j11);

    /* renamed from: T1 */
    public abstract void mo10249T1(LocalDate localDate);

    /* renamed from: U1 */
    public abstract void mo10250U1(LocalDateTime localDateTime);

    /* renamed from: V1 */
    public abstract void mo10251V1(LocalTime localTime);

    /* renamed from: b2 */
    public abstract void mo10264b2(byte[] bArr);

    /* renamed from: d1 */
    public abstract void mo10268d1();

    /* renamed from: e2 */
    public abstract void mo10271e2(char[] cArr);

    /* renamed from: f2 */
    public abstract void mo10274f2(char[] cArr, int i11, int i12);

    /* renamed from: g1 */
    public abstract void mo10276g1();

    /* renamed from: h */
    public abstract void mo10278h();

    /* renamed from: i */
    public abstract void mo10281i();

    /* renamed from: j */
    public abstract int mo10285j(OutputStream outputStream) throws IOException;

    /* renamed from: j2 */
    public abstract void mo10287j2(char c11);

    /* renamed from: k1 */
    public abstract void mo10288k1(char c11);

    /* renamed from: k2 */
    public abstract void mo10289k2(String str);

    /* renamed from: l2 */
    public abstract void mo10292l2(byte[] bArr);

    /* renamed from: n0 */
    public InterfaceC4233u2 mo10296n0() {
        return null;
    }

    /* renamed from: n1 */
    public abstract void mo10297n1(byte[] bArr);

    /* renamed from: n2 */
    public abstract void mo10298n2(String str);

    /* renamed from: p */
    public abstract int mo10302p(OutputStream outputStream, Charset charset) throws IOException;

    /* renamed from: p1 */
    public abstract void mo10304p1(BigInteger bigInteger, long j11);

    /* renamed from: p2 */
    public abstract void mo10305p2(String str);

    /* renamed from: r2 */
    public abstract void mo10312r2(char[] cArr, int i11, int i12, boolean z11);

    /* renamed from: u1 */
    public abstract void mo10320u1(char c11);

    /* renamed from: u2 */
    public abstract void mo10321u2(int i11, int i12, int i13);

    /* renamed from: v */
    public abstract byte[] mo10322v();

    /* renamed from: v1 */
    public abstract void mo10324v1();

    /* renamed from: w0 */
    public boolean mo10326w0() {
        return false;
    }

    /* renamed from: w1 */
    public abstract void mo10327w1();

    /* renamed from: x1 */
    public abstract void mo10330x1(int i11, int i12, int i13, int i14, int i15, int i16);

    /* renamed from: x2 */
    public abstract void mo10331x2(UUID uuid);

    /* renamed from: y1 */
    public abstract void mo10333y1(int i11, int i12, int i13, int i14, int i15, int i16);

    /* renamed from: y2 */
    public abstract void mo10334y2(ZonedDateTime zonedDateTime);

    /* renamed from: z1 */
    public abstract void mo10336z1(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Feature {
        FieldBased(1),
        IgnoreNoneSerializable(2),
        ErrorOnNoneSerializable(4),
        BeanToArray(8),
        WriteNulls(16),
        WriteMapNullValue(16),
        BrowserCompatible(32),
        NullAsDefaultValue(64),
        WriteBooleanAsNumber(128),
        WriteNonStringValueAsString(256),
        WriteClassName(512),
        NotWriteRootClassName(1024),
        NotWriteHashMapArrayListClassName(2048),
        NotWriteDefaultValue(4096),
        WriteEnumsUsingName(8192),
        WriteEnumUsingToString(16384),
        IgnoreErrorGetter(32768),
        PrettyFormat(65536),
        ReferenceDetection(131072),
        WriteNameAsSymbol(PlaybackStateCompat.ACTION_SET_REPEAT_MODE),
        WriteBigDecimalAsPlain(524288),
        UseSingleQuotes(1048576),
        MapSortField(2097152),
        WriteNullListAsEmpty(4194304),
        WriteNullStringAsEmpty(8388608),
        WriteNullNumberAsZero(16777216),
        WriteNullBooleanAsFalse(33554432),
        NotWriteEmptyArray(67108864),
        WriteNonStringKeyAsString(134217728),
        WritePairAsJavaBean(268435456),
        OptimizedForAscii(536870912),
        EscapeNoneAscii(1073741824),
        WriteByteArrayAsBase64(2147483648L),
        IgnoreNonFieldGetter(4294967296L),
        LargeObject(8589934592L),
        WriteLongAsString(17179869184L);

        public final long mask;

        Feature(long j11) {
            this.mask = j11;
        }
    }

    /* renamed from: L0 */
    public static JSONWriter m10207L0(C3839a c3839a) {
        if (c3839a == null) {
            c3839a = C3885l.m10606j();
        }
        JSONWriter c4209s2 = C4237b0.f8807a == 8 ? new C4209s2(c3839a) : (c3839a.f7718k & Feature.OptimizedForAscii.mask) != 0 ? new C4229t2(c3839a) : new C3912r2(c3839a);
        return c3839a.m10374z(Feature.PrettyFormat) ? new C3908q2(c4209s2) : c4209s2;
    }

    /* renamed from: M0 */
    public static JSONWriter m10208M0(C40917c7 c40917c7, Feature... featureArr) {
        C3839a c3839a = new C3839a(c40917c7);
        c3839a.m10350b(featureArr);
        return m10207L0(c3839a);
    }

    /* renamed from: O0 */
    public static JSONWriter m10210O0() {
        return new C3904p2(new C3839a(C3885l.f7874C), null);
    }

    /* renamed from: P0 */
    public static JSONWriter m10211P0(InterfaceC4233u2 interfaceC4233u2) {
        return new C3904p2(new C3839a(C3885l.f7874C), interfaceC4233u2);
    }

    /* renamed from: Q0 */
    public static JSONWriter m10212Q0(Feature... featureArr) {
        return new C3904p2(new C3839a(C3885l.f7874C, featureArr), null);
    }

    /* renamed from: S0 */
    public static JSONWriter m10214S0(JSONWriter jSONWriter) {
        return new C3908q2(jSONWriter);
    }

    /* renamed from: U0 */
    public static JSONWriter m10216U0() {
        return new C4229t2(C3885l.m10606j());
    }

    /* renamed from: V0 */
    public static JSONWriter m10217V0(C3839a c3839a) {
        return new C4229t2(c3839a);
    }

    /* renamed from: A0 */
    public boolean mo10219A0() {
        return this.f7696c;
    }

    /* renamed from: B0 */
    public boolean m10221B0() {
        return (this.f7694a.f7718k & Feature.UseSingleQuotes.mask) != 0;
    }

    /* renamed from: D0 */
    public boolean m10226D0() {
        return (this.f7694a.f7718k & Feature.WriteNulls.mask) != 0;
    }

    /* renamed from: D1 */
    public void mo10227D1(BigDecimal bigDecimal, long j11) {
        if (bigDecimal == null) {
            m10280h2();
            return;
        }
        long j12 = j11 | this.f7694a.f7718k;
        if ((Feature.WriteBigDecimalAsPlain.mask & j12) != 0) {
            mo10289k2(bigDecimal.toPlainString());
            return;
        }
        String string = bigDecimal.toString();
        if ((j12 & Feature.BrowserCompatible.mask) == 0 || (bigDecimal.compareTo(C3885l.f7896n) >= 0 && bigDecimal.compareTo(C3885l.f7897o) <= 0)) {
            mo10289k2(string);
            return;
        }
        mo10288k1(C36700v0.f136558b);
        mo10289k2(string);
        mo10288k1(C36700v0.f136558b);
    }

    /* renamed from: E0 */
    public boolean m10228E0(Object obj) {
        Class<?> cls;
        long j11 = this.f7694a.f7718k;
        if ((Feature.WriteClassName.mask & j11) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j11) == 0 || obj == null || !((cls = obj.getClass()) == HashMap.class || cls == ArrayList.class)) {
            return (j11 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.f7701h;
        }
        return false;
    }

    /* renamed from: F0 */
    public boolean m10230F0(Object obj, long j11) {
        Class<?> cls;
        long j12 = j11 | this.f7694a.f7718k;
        if ((Feature.WriteClassName.mask & j12) == 0) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j12) == 0 || obj == null || !((cls = obj.getClass()) == HashMap.class || cls == ArrayList.class)) {
            return (j12 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.f7701h;
        }
        return false;
    }

    /* renamed from: F1 */
    public void mo10231F1(double[] dArr) {
        if (dArr == null) {
            mo10277g2();
            return;
        }
        mo10268d1();
        for (int i11 = 0; i11 < dArr.length; i11++) {
            if (i11 != 0) {
                mo10327w1();
            }
            mo10229E1(dArr[i11]);
        }
        mo10278h();
    }

    /* renamed from: H0 */
    public boolean m10234H0(Object obj, Type type) {
        Class<?> cls;
        long j11 = this.f7694a.f7718k;
        if ((Feature.WriteClassName.mask & j11) == 0 || obj == null) {
            return false;
        }
        Class<?> cls2 = obj.getClass();
        if (type instanceof Class) {
            cls = (Class) type;
        } else {
            if (type instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                if (genericComponentType instanceof ParameterizedType) {
                    genericComponentType = ((ParameterizedType) genericComponentType).getRawType();
                }
                if (cls2.isArray() && cls2.getComponentType().equals(genericComponentType)) {
                    return false;
                }
            } else if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType instanceof Class) {
                    cls = (Class) rawType;
                }
            }
            cls = null;
        }
        if (cls2 == cls) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j11) == 0 || !(cls2 == HashMap.class || cls2 == ArrayList.class)) {
            return (j11 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.f7701h;
        }
        return false;
    }

    /* renamed from: H1 */
    public void mo10235H1(Enum r82) {
        if (r82 == null) {
            mo10277g2();
            return;
        }
        long j11 = this.f7694a.f7718k;
        if ((Feature.WriteEnumUsingToString.mask & j11) != 0) {
            mo10305p2(r82.toString());
        } else if ((j11 & Feature.WriteEnumsUsingName.mask) != 0) {
            mo10305p2(r82.name());
        } else {
            mo10244O1(r82.ordinal());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* renamed from: I0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m10236I0(Object obj, Type type, long j11) {
        Class<?> cls;
        long j12 = j11 | this.f7694a.f7718k;
        if ((Feature.WriteClassName.mask & j12) == 0 || obj == null) {
            return false;
        }
        Class<?> cls2 = obj.getClass();
        if (type instanceof Class) {
            cls = (Class) type;
        } else if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            cls = rawType instanceof Class ? (Class) rawType : null;
        }
        if (cls2 == cls) {
            return false;
        }
        if ((Feature.NotWriteHashMapArrayListClassName.mask & j12) != 0) {
            if (cls2 == HashMap.class) {
                if (cls == null || cls == Object.class || cls == Map.class || cls == AbstractMap.class) {
                    return false;
                }
            } else if (cls2 == ArrayList.class) {
                return false;
            }
        }
        return (j12 & Feature.NotWriteRootClassName.mask) == 0 || obj != this.f7701h;
    }

    /* renamed from: J0 */
    public int m10238J0() {
        return this.f7699f;
    }

    /* renamed from: J1 */
    public void mo10239J1(float[] fArr) {
        if (fArr == null) {
            mo10277g2();
            return;
        }
        mo10268d1();
        for (int i11 = 0; i11 < fArr.length; i11++) {
            if (i11 != 0) {
                mo10327w1();
            }
            mo10237I1(fArr[i11]);
        }
        mo10278h();
    }

    /* renamed from: L1 */
    public void mo10241L1(Instant instant) {
        if (instant == null) {
            mo10277g2();
        } else {
            mo10305p2(DateTimeFormatter.ISO_INSTANT.format(instant));
        }
    }

    /* renamed from: N1 */
    public void mo10243N1(short[] sArr) {
        if (sArr == null) {
            mo10294m1();
            return;
        }
        mo10268d1();
        for (int i11 = 0; i11 < sArr.length; i11++) {
            if (i11 != 0) {
                mo10327w1();
            }
            mo10242M1(sArr[i11]);
        }
        mo10278h();
    }

    /* renamed from: P1 */
    public void mo10245P1(int[] iArr) {
        if (iArr == null) {
            mo10277g2();
            return;
        }
        mo10268d1();
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (i11 != 0) {
                mo10327w1();
            }
            mo10244O1(iArr[i11]);
        }
        mo10278h();
    }

    /* renamed from: R1 */
    public void mo10247R1(long[] jArr) {
        if (jArr == null) {
            mo10277g2();
            return;
        }
        mo10268d1();
        for (int i11 = 0; i11 < jArr.length; i11++) {
            if (i11 != 0) {
                mo10327w1();
            }
            mo10246Q1(jArr[i11]);
        }
        mo10278h();
    }

    /* renamed from: X0 */
    public void m10253X0(Object obj) {
        C3840b c3840b = this.f7703j;
        if (c3840b == null || (this.f7694a.f7718k & Feature.ReferenceDetection.mask) == 0) {
            return;
        }
        this.f7703j = c3840b.f7730a;
    }

    /* renamed from: X1 */
    public void m10254X1(int i11) {
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            mo10327w1();
        }
        mo10244O1(i11);
    }

    /* renamed from: Y0 */
    public boolean m10255Y0(Object obj) {
        IdentityHashMap<Object, C3840b> identityHashMap = this.f7702i;
        return (identityHashMap == null || identityHashMap.remove(obj) == null) ? false : true;
    }

    /* renamed from: Y1 */
    public void m10256Y1(long j11) {
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            mo10327w1();
        }
        mo10246Q1(j11);
        if (j11 < -2147483648L || j11 > 2147483647L || (this.f7694a.f7718k & Feature.WriteClassName.mask) == 0) {
            return;
        }
        mo10287j2('L');
    }

    /* renamed from: Z0 */
    public String m10257Z0(int i11, Object obj) {
        if ((this.f7694a.f7718k & Feature.ReferenceDetection.mask) == 0) {
            return null;
        }
        if (i11 == 0) {
            C3840b c3840b = this.f7703j;
            C3840b c3840b2 = c3840b.f7734e;
            if (c3840b2 != null) {
                this.f7703j = c3840b2;
            } else {
                C3840b c3840b3 = new C3840b(this.f7703j, i11);
                c3840b.f7734e = c3840b3;
                this.f7703j = c3840b3;
            }
        } else if (i11 == 1) {
            C3840b c3840b4 = this.f7703j;
            C3840b c3840b5 = c3840b4.f7735f;
            if (c3840b5 != null) {
                this.f7703j = c3840b5;
            } else {
                C3840b c3840b6 = new C3840b(this.f7703j, i11);
                c3840b4.f7735f = c3840b6;
                this.f7703j = c3840b6;
            }
        } else {
            this.f7703j = new C3840b(this.f7703j, i11);
        }
        if (this.f7702i == null) {
            this.f7702i = new IdentityHashMap<>(8);
        }
        C3840b c3840b7 = this.f7702i.get(obj);
        if (c3840b7 != null) {
            return c3840b7.toString();
        }
        this.f7702i.put(obj, this.f7703j);
        return null;
    }

    /* renamed from: Z1 */
    public void mo10258Z1(String str) {
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            mo10327w1();
        }
        mo10305p2(str);
    }

    /* renamed from: a */
    public void m10259a(Feature feature, boolean z11) {
        this.f7694a.m10349a(feature, z11);
    }

    /* renamed from: a1 */
    public String m10260a1(String str, Object obj) {
        if ((this.f7694a.f7718k & Feature.ReferenceDetection.mask) == 0) {
            return null;
        }
        this.f7703j = new C3840b(this.f7703j, str);
        if (this.f7702i == null) {
            this.f7702i = new IdentityHashMap<>(8);
        }
        C3840b c3840b = this.f7702i.get(obj);
        if (c3840b != null) {
            return c3840b.toString();
        }
        this.f7702i.put(obj, this.f7703j);
        return null;
    }

    /* renamed from: a2 */
    public void mo10261a2(Object obj) {
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            mo10327w1();
        }
        mo10291l1(obj);
    }

    /* renamed from: b */
    public void m10262b(Feature... featureArr) {
        this.f7694a.m10350b(featureArr);
    }

    /* renamed from: b1 */
    public String m10263b1(AbstractC40927e abstractC40927e, Object obj) {
        if ((this.f7694a.f7718k & Feature.ReferenceDetection.mask) == 0 || obj == Collections.EMPTY_LIST || obj == Collections.EMPTY_SET) {
            return null;
        }
        C3840b c3840b = this.f7703j;
        if (c3840b == C3840b.f7729g) {
            this.f7703j = abstractC40927e.m166077k();
        } else {
            this.f7703j = abstractC40927e.m166076j(c3840b);
        }
        if (this.f7702i == null) {
            this.f7702i = new IdentityHashMap<>(8);
        }
        C3840b c3840b2 = this.f7702i.get(obj);
        if (c3840b2 != null) {
            return c3840b2.toString();
        }
        this.f7702i.put(obj, this.f7703j);
        return null;
    }

    /* renamed from: c0 */
    public C3839a m10265c0() {
        return this.f7694a;
    }

    /* renamed from: c1 */
    public void m10266c1(Object obj) {
        this.f7701h = obj;
        if ((this.f7694a.f7718k & Feature.ReferenceDetection.mask) != 0) {
            if (this.f7702i == null) {
                this.f7702i = new IdentityHashMap<>(8);
            }
            IdentityHashMap<Object, C3840b> identityHashMap = this.f7702i;
            C3840b c3840b = C3840b.f7729g;
            this.f7703j = c3840b;
            identityHashMap.putIfAbsent(obj, c3840b);
        }
    }

    /* renamed from: c2 */
    public void mo10267c2(byte[] bArr, int i11, int i12) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: d2 */
    public void mo10269d2(byte[] bArr, long j11) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: e1 */
    public void mo10270e1(int i11) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: f0 */
    public long m10272f0() {
        return this.f7694a.f7718k;
    }

    /* renamed from: f1 */
    public void mo10273f1(Object obj, int i11) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: g */
    public boolean m10275g(Object obj) {
        IdentityHashMap<Object, C3840b> identityHashMap = this.f7702i;
        return identityHashMap != null && identityHashMap.containsKey(obj);
    }

    /* renamed from: g2 */
    public void mo10277g2() {
        mo10289k2("null");
    }

    /* renamed from: h2 */
    public void m10280h2() {
        if ((this.f7694a.f7718k & (Feature.NullAsDefaultValue.mask | Feature.WriteNullNumberAsZero.mask)) != 0) {
            mo10244O1(0);
        } else {
            mo10277g2();
        }
    }

    /* renamed from: i0 */
    public long m10282i0(long j11) {
        return j11 | this.f7694a.f7718k;
    }

    /* renamed from: i1 */
    public void mo10283i1(List list) {
        if (list == null) {
            mo10294m1();
            return;
        }
        long j11 = Feature.ReferenceDetection.mask | Feature.PrettyFormat.mask | Feature.NotWriteEmptyArray.mask | Feature.NotWriteDefaultValue.mask;
        C3839a c3839a = this.f7694a;
        if ((j11 & c3839a.f7718k) != 0) {
            c3839a.m10361m(list.getClass()).mo9787c(this, list, null, null, 0L);
            return;
        }
        mo10288k1('[');
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            if (i11 != 0) {
                mo10288k1(',');
            }
            mo10291l1(obj);
        }
        mo10288k1(']');
    }

    /* renamed from: i2 */
    public void mo10284i2(byte b11) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: j1 */
    public void mo10286j1(Map map) {
        if (map == null) {
            mo10277g2();
            return;
        }
        long j11 = Feature.ReferenceDetection.mask | Feature.PrettyFormat.mask | Feature.NotWriteEmptyArray.mask | Feature.NotWriteDefaultValue.mask;
        C3839a c3839a = this.f7694a;
        if ((j11 & c3839a.f7718k) != 0) {
            c3839a.m10361m(map.getClass()).mo9787c(this, map, null, null, 0L);
            return;
        }
        mo10288k1('{');
        boolean z11 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z11) {
                mo10288k1(',');
            }
            mo10291l1(entry.getKey());
            mo10288k1(':');
            mo10291l1(entry.getValue());
            z11 = false;
        }
        mo10288k1('}');
    }

    /* renamed from: l0 */
    public InterfaceC41010o2 m10290l0(Class cls) {
        C3839a c3839a = this.f7694a;
        return c3839a.f7708a.m166028i(cls, cls, (c3839a.f7718k & Feature.FieldBased.mask) != 0);
    }

    /* renamed from: l1 */
    public void mo10291l1(Object obj) {
        if (obj == null) {
            mo10277g2();
        } else {
            Class<?> cls = obj.getClass();
            this.f7694a.m10362n(cls, cls).mo9787c(this, obj, null, null, 0L);
        }
    }

    /* renamed from: m0 */
    public InterfaceC41010o2 m10293m0(Type type, Class cls) {
        C3839a c3839a = this.f7694a;
        return c3839a.f7708a.m166028i(type, cls, (c3839a.f7718k & Feature.FieldBased.mask) != 0);
    }

    /* renamed from: m1 */
    public void mo10294m1() {
        mo10289k2((this.f7694a.f7718k & (Feature.NullAsDefaultValue.mask | Feature.WriteNullListAsEmpty.mask)) != 0 ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : "null");
    }

    /* renamed from: m2 */
    public void mo10295m2(char[] cArr) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: o0 */
    public final boolean m10299o0() {
        C3839a c3839a = this.f7694a;
        return (c3839a.f7720m == null && c3839a.f7721n == null && c3839a.f7722o == null && c3839a.f7723p == null && c3839a.f7724q == null && c3839a.f7725r == null && c3839a.f7726s == null && c3839a.f7727t == null && c3839a.f7728u == null) ? false : true;
    }

    /* renamed from: o1 */
    public void m10300o1(BigInteger bigInteger) {
        mo10304p1(bigInteger, 0L);
    }

    /* renamed from: o2 */
    public void m10301o2(Reader reader) throws IOException {
        mo10287j2(this.f7705l);
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i11 = reader.read(cArr, 0, 2048);
                if (i11 < 0) {
                    mo10287j2(this.f7705l);
                    return;
                } else if (i11 > 0) {
                    mo10312r2(cArr, 0, i11, false);
                }
            }
        } catch (Exception e11) {
            throw new JSONException("read string from reader error", e11);
        }
    }

    /* renamed from: p0 */
    public final boolean m10303p0(long j11) {
        C3839a c3839a = this.f7694a;
        return (c3839a.f7720m == null && c3839a.f7721n == null && c3839a.f7722o == null && c3839a.f7723p == null && c3839a.f7724q == null && c3839a.f7725r == null && c3839a.f7726s == null && c3839a.f7727t == null && c3839a.f7728u == null && (j11 & c3839a.f7718k) == 0) ? false : true;
    }

    /* renamed from: q0 */
    public boolean m10307q0() {
        return (this.f7694a.f7718k & Feature.BeanToArray.mask) != 0;
    }

    /* renamed from: q1 */
    public void mo10308q1(byte[] bArr) {
        if (bArr == null) {
            mo10294m1();
            return;
        }
        if ((this.f7694a.f7718k & Feature.WriteByteArrayAsBase64.mask) != 0) {
            mo10297n1(bArr);
            return;
        }
        mo10268d1();
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (i11 != 0) {
                mo10327w1();
            }
            mo10244O1(bArr[i11]);
        }
        mo10278h();
    }

    /* renamed from: q2 */
    public void mo10309q2(char[] cArr) {
        if (cArr == null) {
            mo10277g2();
            return;
        }
        mo10288k1(C36700v0.f136558b);
        for (char c11 : cArr) {
            if (c11 == '\\' || c11 == '\"') {
                for (char c12 : cArr) {
                    if (c12 == '\\' || c12 == '\"') {
                        mo10288k1('\\');
                    }
                    mo10288k1(c12);
                }
                mo10288k1(C36700v0.f136558b);
            }
        }
        mo10295m2(cArr);
        mo10288k1(C36700v0.f136558b);
    }

    /* renamed from: r0 */
    public boolean m10310r0(long j11) {
        return (j11 & this.f7694a.f7718k) != 0;
    }

    /* renamed from: r1 */
    public void mo10311r1(boolean z11) {
        if ((this.f7694a.f7718k & Feature.WriteBooleanAsNumber.mask) != 0) {
            mo10288k1(z11 ? '1' : '0');
        } else {
            mo10289k2(z11 ? C40111a.f146200j : "false");
        }
    }

    /* renamed from: s0 */
    public boolean m10313s0(Feature feature) {
        return (this.f7694a.f7718k & feature.mask) != 0;
    }

    /* renamed from: s1 */
    public void mo10314s1(boolean[] zArr) {
        if (zArr == null) {
            mo10294m1();
            return;
        }
        mo10268d1();
        for (int i11 = 0; i11 < zArr.length; i11++) {
            if (i11 != 0) {
                mo10327w1();
            }
            mo10311r1(zArr[i11]);
        }
        mo10278h();
    }

    /* renamed from: s2 */
    public void mo10315s2() {
        long j11 = this.f7694a.f7718k;
        mo10289k2(((Feature.NullAsDefaultValue.mask | Feature.WriteNullStringAsEmpty.mask) & j11) != 0 ? (j11 & Feature.UseSingleQuotes.mask) != 0 ? "''" : "\"\"" : "null");
    }

    /* renamed from: t0 */
    public boolean m10316t0() {
        return (this.f7694a.f7718k & Feature.IgnoreErrorGetter.mask) != 0;
    }

    /* renamed from: t1 */
    public void m10317t1() {
        if ((this.f7694a.f7718k & (Feature.NullAsDefaultValue.mask | Feature.WriteNullBooleanAsFalse.mask)) != 0) {
            mo10311r1(false);
        } else {
            mo10277g2();
        }
    }

    /* renamed from: u0 */
    public boolean m10319u0() {
        return (this.f7694a.f7718k & Feature.IgnoreNoneSerializable.mask) != 0;
    }

    /* renamed from: v0 */
    public boolean m10323v0(Object obj) {
        return ((this.f7694a.f7718k & Feature.IgnoreNoneSerializable.mask) == 0 || obj == null || Serializable.class.isAssignableFrom(obj.getClass())) ? false : true;
    }

    /* renamed from: v2 */
    public void mo10325v2(String str) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: w2 */
    public boolean mo10328w2(byte[] bArr, long j11) {
        throw new JSONException("UnsupportedOperation");
    }

    /* renamed from: x0 */
    public boolean m10329x0() {
        return (this.f7694a.f7718k & Feature.ReferenceDetection.mask) != 0;
    }

    /* renamed from: y0 */
    public boolean m10332y0(Object obj) {
        return ((this.f7694a.f7718k & Feature.ReferenceDetection.mask) == 0 || obj == null || C40917c7.m166019l(obj.getClass())) ? false : true;
    }

    /* renamed from: z0 */
    public boolean mo10335z0() {
        return this.f7697d;
    }

    public JSONWriter(C3839a c3839a, Charset charset) {
        boolean z11;
        char c11;
        int i11;
        this.f7694a = c3839a;
        this.f7695b = charset;
        if (charset == StandardCharsets.UTF_8) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f7696c = z11;
        this.f7697d = charset == StandardCharsets.UTF_16;
        long j11 = c3839a.f7718k;
        if ((Feature.UseSingleQuotes.mask & j11) == 0) {
            c11 = C36700v0.f136558b;
        } else {
            c11 = '\'';
        }
        this.f7705l = c11;
        if ((j11 & Feature.LargeObject.mask) != 0) {
            i11 = 1073741824;
        } else {
            i11 = 67108864;
        }
        this.f7706m = i11;
    }

    /* renamed from: K0 */
    public static JSONWriter m10206K0() {
        C3839a c3839aM10606j = C3885l.m10606j();
        if (C4237b0.f8807a == 8) {
            return new C4209s2(c3839aM10606j);
        }
        if ((C3885l.f7891i & Feature.OptimizedForAscii.mask) != 0) {
            return new C4229t2(c3839aM10606j);
        }
        return new C3912r2(c3839aM10606j);
    }

    /* renamed from: N0 */
    public static JSONWriter m10209N0(Feature... featureArr) {
        JSONWriter c3912r2;
        C3839a c3839aM10608l = C3885l.m10608l(featureArr);
        if (C4237b0.f8807a == 8) {
            c3912r2 = new C4209s2(c3839aM10608l);
        } else if ((c3839aM10608l.f7718k & Feature.OptimizedForAscii.mask) != 0) {
            c3912r2 = new C4229t2(c3839aM10608l);
        } else {
            c3912r2 = new C3912r2(c3839aM10608l);
        }
        for (Feature feature : featureArr) {
            if (feature == Feature.PrettyFormat) {
                return new C3908q2(c3912r2);
            }
        }
        return c3912r2;
    }

    /* renamed from: R0 */
    public static JSONWriter m10213R0() {
        return m10214S0(m10206K0());
    }

    /* renamed from: T0 */
    public static JSONWriter m10215T0(Feature... featureArr) {
        JSONWriter c3912r2;
        C3839a c3839aM10608l = C3885l.m10608l(featureArr);
        if (C4237b0.f8807a == 8) {
            c3912r2 = new C4209s2(c3839aM10608l);
        } else {
            c3912r2 = new C3912r2(c3839aM10608l);
        }
        for (Feature feature : featureArr) {
            if (feature == Feature.PrettyFormat) {
                return new C3908q2(c3912r2);
            }
        }
        return c3912r2;
    }

    /* renamed from: W0 */
    public static JSONWriter m10218W0(Feature... featureArr) {
        C3839a c3839aM10608l = C3885l.m10608l(featureArr);
        C4229t2 c4229t2 = new C4229t2(c3839aM10608l);
        if ((c3839aM10608l.f7718k & Feature.PrettyFormat.mask) != 0) {
            return new C3908q2(c4229t2);
        }
        return c4229t2;
    }

    /* renamed from: G1 */
    public void mo10233G1(double d11, double d12) {
        mo10268d1();
        mo10229E1(d11);
        mo10327w1();
        mo10229E1(d12);
        mo10278h();
    }

    /* renamed from: M1 */
    public void mo10242M1(short s11) {
        mo10244O1(s11);
    }

    /* renamed from: S1 */
    public void mo10248S1(byte b11) {
        mo10244O1(b11);
    }

    /* renamed from: W1 */
    public void mo10252W1(long j11) {
        mo10246Q1(j11);
    }

    /* renamed from: h1 */
    public void mo10279h1(JSONObject jSONObject) {
        mo10286j1(jSONObject);
    }

    /* renamed from: q */
    public void mo10306q(Writer writer) throws IOException {
        try {
            writer.write(toString());
        } catch (IOException e11) {
            throw new JSONException("flushTo error", e11);
        }
    }

    /* renamed from: t2 */
    public void mo10318t2(String str) {
        mo10305p2(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
