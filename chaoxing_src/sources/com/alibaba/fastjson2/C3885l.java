package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C4058m5;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import com.iflytek.cloud.SpeechConstant;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeSet;
import java.util.function.Supplier;
import p1035w1.C40917c7;
import p1035w1.C41043s3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3885l {

    /* renamed from: A */
    public static final char[][] f7872A;

    /* renamed from: B */
    public static final Properties f7873B;

    /* renamed from: C */
    public static C40917c7 f7874C = null;

    /* renamed from: D */
    public static ObjectReaderProvider f7875D = null;

    /* renamed from: E */
    public static final a f7876E;

    /* renamed from: F */
    public static final ThreadLocal<C4058m5> f7877F;

    /* renamed from: G */
    public static final ThreadLocal<ObjectReaderProvider> f7878G;

    /* renamed from: H */
    public static final ThreadLocal<C41043s3> f7879H;

    /* renamed from: I */
    public static final ThreadLocal<a> f7880I;

    /* renamed from: J */
    public static final InterfaceC4144u3<JSONArray> f7881J;

    /* renamed from: K */
    public static final InterfaceC4144u3<JSONObject> f7882K;

    /* renamed from: a */
    public static final String f7883a;

    /* renamed from: b */
    public static final String f7884b = "fastjson2.parser.deny";

    /* renamed from: c */
    public static final String f7885c = "fastjson2.autoTypeAccept";

    /* renamed from: d */
    public static final String f7886d = "fastjson2.autoTypeHandler";

    /* renamed from: e */
    public static final String f7887e = "fastjson2.autoTypeBeforeHandler";

    /* renamed from: f */
    public static final boolean f7888f;

    /* renamed from: g */
    public static boolean f7889g = false;

    /* renamed from: h */
    public static long f7890h = 0;

    /* renamed from: i */
    public static long f7891i = 0;

    /* renamed from: j */
    public static Supplier<Map> f7892j = null;

    /* renamed from: k */
    public static Supplier<List> f7893k = null;

    /* renamed from: t */
    public static final long f7902t = Long.MIN_VALUE;

    /* renamed from: x */
    public static final int f7906x = 4;

    /* renamed from: y */
    public static final int f7907y = 1048576;

    /* renamed from: z */
    public static final byte[][] f7908z;

    /* renamed from: l */
    public static final c[] f7894l = new c[8192];

    /* renamed from: m */
    public static final b[] f7895m = new b[8192];

    /* renamed from: n */
    public static final BigDecimal f7896n = BigDecimal.valueOf(-9007199254740991L);

    /* renamed from: o */
    public static final BigDecimal f7897o = BigDecimal.valueOf(9007199254740991L);

    /* renamed from: p */
    public static final BigInteger f7898p = BigInteger.valueOf(-9007199254740991L);

    /* renamed from: q */
    public static final BigInteger f7899q = BigInteger.valueOf(9007199254740991L);

    /* renamed from: r */
    public static final char[] f7900r = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: s */
    public static final int[] f7901s = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15};

    /* renamed from: u */
    public static final double[] f7903u = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d};

    /* renamed from: v */
    public static final float[] f7904v = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    /* renamed from: w */
    public static final double[] f7905w = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$a */
    public interface a {
        /* renamed from: a */
        JSONPath mo10623a(Class cls, JSONPath jSONPath);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$d */
    public static final class d implements InterfaceC4233u2 {

        /* renamed from: a */
        public final String[] f7914a;

        /* renamed from: b */
        public final long f7915b;

        /* renamed from: c */
        public final short[] f7916c;

        /* renamed from: d */
        public final long[] f7917d;

        /* renamed from: e */
        public final long[] f7918e;

        @Override // com.alibaba.fastjson2.InterfaceC4233u2
        /* renamed from: b */
        public int mo10625b(long j11) {
            int iBinarySearch = Arrays.binarySearch(this.f7917d, j11);
            if (iBinarySearch < 0) {
                return -1;
            }
            return this.f7916c[iBinarySearch] + 1;
        }

        @Override // com.alibaba.fastjson2.InterfaceC4233u2
        /* renamed from: c */
        public String mo10626c(long j11) {
            int iBinarySearch = Arrays.binarySearch(this.f7917d, j11);
            if (iBinarySearch < 0) {
                return null;
            }
            return this.f7914a[this.f7916c[iBinarySearch]];
        }

        @Override // com.alibaba.fastjson2.InterfaceC4233u2
        /* renamed from: d */
        public long mo10627d() {
            return this.f7915b;
        }

        @Override // com.alibaba.fastjson2.InterfaceC4233u2
        /* renamed from: e */
        public long mo10628e(int i11) {
            return this.f7918e[i11 - 1];
        }

        @Override // com.alibaba.fastjson2.InterfaceC4233u2
        public String getName(int i11) {
            return this.f7914a[i11 - 1];
        }

        @Override // com.alibaba.fastjson2.InterfaceC4233u2
        public int size() {
            return this.f7914a.length;
        }

        public d(String... strArr) {
            String[] strArr2;
            TreeSet treeSet = new TreeSet();
            for (String str : strArr) {
                treeSet.add(str);
            }
            this.f7914a = new String[treeSet.size()];
            Iterator it = treeSet.iterator();
            int i11 = 0;
            while (true) {
                strArr2 = this.f7914a;
                if (i11 >= strArr2.length) {
                    break;
                }
                if (it.hasNext()) {
                    this.f7914a[i11] = (String) it.next();
                }
                i11++;
            }
            int length = strArr2.length;
            long[] jArr = new long[length];
            int i12 = 0;
            while (true) {
                String[] strArr3 = this.f7914a;
                if (i12 >= strArr3.length) {
                    break;
                }
                jArr[i12] = C4279x.m11246a(strArr3[i12]);
                i12++;
            }
            this.f7918e = jArr;
            long[] jArrCopyOf = Arrays.copyOf(jArr, length);
            this.f7917d = jArrCopyOf;
            Arrays.sort(jArrCopyOf);
            this.f7916c = new short[jArrCopyOf.length];
            for (int i13 = 0; i13 < length; i13++) {
                this.f7916c[Arrays.binarySearch(this.f7917d, jArr[i13])] = (short) i13;
            }
            long j11 = -3750763034362895579L;
            for (int i14 = 0; i14 < length; i14++) {
                j11 = (j11 ^ jArr[i14]) * 1099511628211L;
            }
            this.f7915b = j11;
        }

        @Override // com.alibaba.fastjson2.InterfaceC4233u2
        /* renamed from: a */
        public int mo10624a(String str) {
            int iBinarySearch = Arrays.binarySearch(this.f7917d, C4279x.m11246a(str));
            if (iBinarySearch < 0) {
                return -1;
            }
            return this.f7916c[iBinarySearch] + 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$b */
    public static final class b {

        /* renamed from: a */
        public final String f7909a;

        /* renamed from: b */
        public final long f7910b;

        /* renamed from: c */
        public final long f7911c;

        public b(String str, long j11, long j12) {
            this.f7909a = str;
            this.f7910b = j11;
            this.f7911c = j12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$c */
    public static final class c {

        /* renamed from: a */
        public final String f7912a;

        /* renamed from: b */
        public final long f7913b;

        public c(String str, long j11) {
            this.f7912a = str;
            this.f7913b = j11;
        }
    }

    static {
        Properties properties = new Properties();
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: com.alibaba.fastjson2.k
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return C3885l.m10597a();
            }
        });
        if (inputStream != null) {
            try {
                properties.load(inputStream);
            } catch (IOException unused) {
            } catch (Throwable th2) {
                C4281z.m11255a(inputStream);
                throw th2;
            }
            C4281z.m11255a(inputStream);
        }
        f7873B = properties;
        String property = System.getProperty("fastjson2.creator");
        if (property != null) {
            property = property.trim();
        }
        if ((property == null || property.isEmpty()) && (property = properties.getProperty("fastjson2.creator")) != null) {
            property = property.trim();
        }
        if (property == null) {
            property = "asm";
        }
        f7883a = property;
        String property2 = System.getProperty("fastjson2.hash-algorithm");
        if (property2 != null) {
            property2 = property2.trim();
        }
        if ((property2 == null || property2.isEmpty()) && (property2 = properties.getProperty("fastjson2.hash-algorithm")) != null) {
            property2 = property2.trim();
        }
        if (property2 == null || !SpeechConstant.TYPE_MIX.equals(property2)) {
            f7888f = C4237b0.f8807a > 8;
        } else {
            f7888f = true;
        }
        String property3 = System.getProperty("fastjson2.useJacksonAnnotation");
        if (property3 != null) {
            property3 = property3.trim();
        }
        if ((property3 == null || property3.isEmpty()) && (property3 = properties.getProperty("fastjson2.useJacksonAnnotation")) != null) {
            property3 = property3.trim();
        }
        f7889g = property3 == null || !property3.equals("false");
        f7908z = new byte[4][];
        f7872A = new char[4][];
        f7874C = new C40917c7();
        f7875D = new ObjectReaderProvider();
        f7876E = C4292y.f8988a;
        f7877F = new ThreadLocal<>();
        f7878G = new ThreadLocal<>();
        f7879H = new ThreadLocal<>();
        f7880I = new ThreadLocal<>();
        f7881J = m10613q().m10675p(JSONArray.class);
        f7882K = m10613q().m10675p(JSONObject.class);
    }

    /* renamed from: A */
    public static void m10593A(C41043s3 c41043s3) {
        f7879H.set(c41043s3);
    }

    /* renamed from: B */
    public static void m10594B(Supplier<List> supplier) {
        f7893k = supplier;
    }

    /* renamed from: C */
    public static void m10595C(Supplier<Map> supplier) {
        f7892j = supplier;
    }

    /* renamed from: D */
    public static void m10596D(boolean z11) {
        f7889g = z11;
    }

    /* renamed from: b */
    public static byte[] m10598b(int i11) {
        byte[] bArr;
        byte[][] bArr2 = f7908z;
        synchronized (bArr2) {
            try {
                bArr = bArr2[i11];
                if (bArr != null) {
                    bArr2[i11] = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArr == null ? new byte[8192] : bArr;
    }

    /* renamed from: c */
    public static char[] m10599c(int i11) {
        char[] cArr;
        char[][] cArr2 = f7872A;
        synchronized (cArr2) {
            try {
                cArr = cArr2[i11];
                if (cArr != null) {
                    cArr2[i11] = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cArr == null ? new char[8192] : cArr;
    }

    /* renamed from: f */
    public static JSONReader.C3837b m10602f(ObjectReaderProvider objectReaderProvider, JSONReader.Feature... featureArr) {
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProvider);
        c3837b.m10178d(featureArr);
        return c3837b;
    }

    /* renamed from: i */
    public static JSONReader.C3837b m10605i(JSONReader.Feature... featureArr) {
        JSONReader.C3837b c3837b = new JSONReader.C3837b(m10613q());
        c3837b.m10178d(featureArr);
        return c3837b;
    }

    /* renamed from: j */
    public static JSONWriter.C3839a m10606j() {
        return new JSONWriter.C3839a(f7874C);
    }

    /* renamed from: k */
    public static JSONWriter.C3839a m10607k(C40917c7 c40917c7, JSONWriter.Feature... featureArr) {
        JSONWriter.C3839a c3839a = new JSONWriter.C3839a(c40917c7);
        c3839a.m10350b(featureArr);
        return c3839a;
    }

    /* renamed from: l */
    public static JSONWriter.C3839a m10608l(JSONWriter.Feature... featureArr) {
        return new JSONWriter.C3839a(f7874C, featureArr);
    }

    /* renamed from: m */
    public static C4058m5 m10609m() {
        return f7877F.get();
    }

    /* renamed from: n */
    public static C41043s3 m10610n() {
        return f7879H.get();
    }

    /* renamed from: o */
    public static Supplier<List> m10611o() {
        return f7893k;
    }

    /* renamed from: p */
    public static a m10612p() {
        a aVar = f7880I.get();
        return aVar != null ? aVar : f7876E;
    }

    /* renamed from: q */
    public static ObjectReaderProvider m10613q() {
        ObjectReaderProvider objectReaderProvider = f7878G.get();
        return objectReaderProvider != null ? objectReaderProvider : f7875D;
    }

    /* renamed from: r */
    public static Supplier<Map> m10614r() {
        return f7892j;
    }

    /* renamed from: s */
    public static C40917c7 m10615s() {
        return f7874C;
    }

    /* renamed from: t */
    public static String m10616t(String str) {
        return f7873B.getProperty(str);
    }

    /* renamed from: u */
    public static boolean m10617u() {
        return f7889g;
    }

    /* renamed from: v */
    public static void m10618v(int i11, byte[] bArr) {
        if (bArr == null || bArr.length > 1048576) {
            return;
        }
        byte[][] bArr2 = f7908z;
        synchronized (bArr2) {
            bArr2[i11] = bArr;
        }
    }

    /* renamed from: w */
    public static void m10619w(int i11, char[] cArr) {
        if (cArr == null || cArr.length > 1048576) {
            return;
        }
        char[][] cArr2 = f7872A;
        synchronized (cArr2) {
            cArr2[i11] = cArr;
        }
    }

    /* renamed from: x */
    public static void m10620x(a aVar) {
        f7880I.set(aVar);
    }

    /* renamed from: y */
    public static void m10621y(ObjectReaderProvider objectReaderProvider) {
        f7878G.set(objectReaderProvider);
    }

    /* renamed from: z */
    public static void m10622z(C4058m5 c4058m5) {
        f7877F.set(c4058m5);
    }

    /* renamed from: a */
    public static /* synthetic */ InputStream m10597a() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            return contextClassLoader.getResourceAsStream("fastjson2.properties");
        }
        return ClassLoader.getSystemResourceAsStream("fastjson2.properties");
    }

    /* renamed from: d */
    public static JSONReader.C3837b m10600d() {
        return new JSONReader.C3837b(m10613q());
    }

    /* renamed from: e */
    public static JSONReader.C3837b m10601e(InterfaceC4233u2 interfaceC4233u2) {
        return new JSONReader.C3837b(m10613q(), interfaceC4233u2);
    }

    /* renamed from: g */
    public static JSONReader.C3837b m10603g(Supplier<Map> supplier, Supplier<List> supplier2, JSONReader.Feature... featureArr) {
        JSONReader.C3837b c3837b = new JSONReader.C3837b(m10613q());
        c3837b.m10200z(supplier);
        c3837b.m10195u(supplier2);
        c3837b.m10178d(featureArr);
        return c3837b;
    }

    /* renamed from: h */
    public static JSONReader.C3837b m10604h(Supplier<Map> supplier, JSONReader.Feature... featureArr) {
        JSONReader.C3837b c3837b = new JSONReader.C3837b(m10613q());
        c3837b.m10200z(supplier);
        c3837b.m10178d(featureArr);
        return c3837b;
    }
}
