package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C3532m5;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3753x;
import com.alibaba.fastjson2.util.C3755z;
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
import p347t.C7227a;
import p379w1.C7484c7;
import p379w1.C7610s3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3359l {

    /* renamed from: A */
    public static final char[][] f6145A;

    /* renamed from: B */
    public static final Properties f6146B;

    /* renamed from: C */
    public static C7484c7 f6147C = null;

    /* renamed from: D */
    public static ObjectReaderProvider f6148D = null;

    /* renamed from: E */
    public static final a f6149E;

    /* renamed from: F */
    public static final ThreadLocal<C3532m5> f6150F;

    /* renamed from: G */
    public static final ThreadLocal<ObjectReaderProvider> f6151G;

    /* renamed from: H */
    public static final ThreadLocal<C7610s3> f6152H;

    /* renamed from: I */
    public static final ThreadLocal<a> f6153I;

    /* renamed from: J */
    public static final InterfaceC3618u3<JSONArray> f6154J;

    /* renamed from: K */
    public static final InterfaceC3618u3<JSONObject> f6155K;

    /* renamed from: a */
    public static final String f6156a;

    /* renamed from: b */
    public static final String f6157b = "fastjson2.parser.deny";

    /* renamed from: c */
    public static final String f6158c = "fastjson2.autoTypeAccept";

    /* renamed from: d */
    public static final String f6159d = "fastjson2.autoTypeHandler";

    /* renamed from: e */
    public static final String f6160e = "fastjson2.autoTypeBeforeHandler";

    /* renamed from: f */
    public static final boolean f6161f;

    /* renamed from: g */
    public static boolean f6162g = false;

    /* renamed from: h */
    public static long f6163h = 0;

    /* renamed from: i */
    public static long f6164i = 0;

    /* renamed from: j */
    public static Supplier<Map> f6165j = null;

    /* renamed from: k */
    public static Supplier<List> f6166k = null;

    /* renamed from: t */
    public static final long f6175t = Long.MIN_VALUE;

    /* renamed from: x */
    public static final int f6179x = 4;

    /* renamed from: y */
    public static final int f6180y = 1048576;

    /* renamed from: z */
    public static final byte[][] f6181z;

    /* renamed from: l */
    public static final c[] f6167l = new c[8192];

    /* renamed from: m */
    public static final b[] f6168m = new b[8192];

    /* renamed from: n */
    public static final BigDecimal f6169n = BigDecimal.valueOf(-9007199254740991L);

    /* renamed from: o */
    public static final BigDecimal f6170o = BigDecimal.valueOf(9007199254740991L);

    /* renamed from: p */
    public static final BigInteger f6171p = BigInteger.valueOf(-9007199254740991L);

    /* renamed from: q */
    public static final BigInteger f6172q = BigInteger.valueOf(9007199254740991L);

    /* renamed from: r */
    public static final char[] f6173r = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: s */
    public static final int[] f6174s = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15};

    /* renamed from: u */
    public static final double[] f6176u = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d};

    /* renamed from: v */
    public static final float[] f6177v = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    /* renamed from: w */
    public static final double[] f6178w = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$a */
    public interface a {
        /* renamed from: a */
        JSONPath mo7341a(Class cls, JSONPath jSONPath);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$d */
    public static final class d implements InterfaceC3707u2 {

        /* renamed from: a */
        public final String[] f6187a;

        /* renamed from: b */
        public final long f6188b;

        /* renamed from: c */
        public final short[] f6189c;

        /* renamed from: d */
        public final long[] f6190d;

        /* renamed from: e */
        public final long[] f6191e;

        @Override // com.alibaba.fastjson2.InterfaceC3707u2
        /* renamed from: b */
        public int mo7343b(long j9) {
            int iBinarySearch = Arrays.binarySearch(this.f6190d, j9);
            if (iBinarySearch < 0) {
                return -1;
            }
            return this.f6189c[iBinarySearch] + 1;
        }

        @Override // com.alibaba.fastjson2.InterfaceC3707u2
        /* renamed from: c */
        public String mo7344c(long j9) {
            int iBinarySearch = Arrays.binarySearch(this.f6190d, j9);
            if (iBinarySearch < 0) {
                return null;
            }
            return this.f6187a[this.f6189c[iBinarySearch]];
        }

        @Override // com.alibaba.fastjson2.InterfaceC3707u2
        /* renamed from: d */
        public long mo7345d() {
            return this.f6188b;
        }

        @Override // com.alibaba.fastjson2.InterfaceC3707u2
        /* renamed from: e */
        public long mo7346e(int i9) {
            return this.f6191e[i9 - 1];
        }

        @Override // com.alibaba.fastjson2.InterfaceC3707u2
        public String getName(int i9) {
            return this.f6187a[i9 - 1];
        }

        @Override // com.alibaba.fastjson2.InterfaceC3707u2
        public int size() {
            return this.f6187a.length;
        }

        public d(String... strArr) {
            String[] strArr2;
            TreeSet treeSet = new TreeSet();
            for (String str : strArr) {
                treeSet.add(str);
            }
            this.f6187a = new String[treeSet.size()];
            Iterator it = treeSet.iterator();
            int i9 = 0;
            while (true) {
                strArr2 = this.f6187a;
                if (i9 >= strArr2.length) {
                    break;
                }
                if (it.hasNext()) {
                    this.f6187a[i9] = (String) it.next();
                }
                i9++;
            }
            int length = strArr2.length;
            long[] jArr = new long[length];
            int i10 = 0;
            while (true) {
                String[] strArr3 = this.f6187a;
                if (i10 >= strArr3.length) {
                    break;
                }
                jArr[i10] = C3753x.m7964a(strArr3[i10]);
                i10++;
            }
            this.f6191e = jArr;
            long[] jArrCopyOf = Arrays.copyOf(jArr, length);
            this.f6190d = jArrCopyOf;
            Arrays.sort(jArrCopyOf);
            this.f6189c = new short[jArrCopyOf.length];
            for (int i11 = 0; i11 < length; i11++) {
                this.f6189c[Arrays.binarySearch(this.f6190d, jArr[i11])] = (short) i11;
            }
            long j9 = -3750763034362895579L;
            for (int i12 = 0; i12 < length; i12++) {
                j9 = (j9 ^ jArr[i12]) * 1099511628211L;
            }
            this.f6188b = j9;
        }

        @Override // com.alibaba.fastjson2.InterfaceC3707u2
        /* renamed from: a */
        public int mo7342a(String str) {
            int iBinarySearch = Arrays.binarySearch(this.f6190d, C3753x.m7964a(str));
            if (iBinarySearch < 0) {
                return -1;
            }
            return this.f6189c[iBinarySearch] + 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$b */
    public static final class b {

        /* renamed from: a */
        public final String f6182a;

        /* renamed from: b */
        public final long f6183b;

        /* renamed from: c */
        public final long f6184c;

        public b(String str, long j9, long j10) {
            this.f6182a = str;
            this.f6183b = j9;
            this.f6184c = j10;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.l$c */
    public static final class c {

        /* renamed from: a */
        public final String f6185a;

        /* renamed from: b */
        public final long f6186b;

        public c(String str, long j9) {
            this.f6185a = str;
            this.f6186b = j9;
        }
    }

    static {
        Properties properties = new Properties();
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: com.alibaba.fastjson2.k
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return C3359l.m7315a();
            }
        });
        if (inputStream != null) {
            try {
                properties.load(inputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                C3755z.m7973a(inputStream);
                throw th;
            }
            C3755z.m7973a(inputStream);
        }
        f6146B = properties;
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
        f6156a = property;
        String property2 = System.getProperty("fastjson2.hash-algorithm");
        if (property2 != null) {
            property2 = property2.trim();
        }
        if ((property2 == null || property2.isEmpty()) && (property2 = properties.getProperty("fastjson2.hash-algorithm")) != null) {
            property2 = property2.trim();
        }
        if (property2 == null || !"mixed".equals(property2)) {
            f6161f = C3711b0.f7080a > 8;
        } else {
            f6161f = true;
        }
        String property3 = System.getProperty("fastjson2.useJacksonAnnotation");
        if (property3 != null) {
            property3 = property3.trim();
        }
        if ((property3 == null || property3.isEmpty()) && (property3 = properties.getProperty("fastjson2.useJacksonAnnotation")) != null) {
            property3 = property3.trim();
        }
        f6162g = property3 == null || !property3.equals(C7227a.f22671k);
        f6181z = new byte[4][];
        f6145A = new char[4][];
        f6147C = new C7484c7();
        f6148D = new ObjectReaderProvider();
        f6149E = C3766y.f7261a;
        f6150F = new ThreadLocal<>();
        f6151G = new ThreadLocal<>();
        f6152H = new ThreadLocal<>();
        f6153I = new ThreadLocal<>();
        f6154J = m7331q().m7393p(JSONArray.class);
        f6155K = m7331q().m7393p(JSONObject.class);
    }

    /* renamed from: A */
    public static void m7311A(C7610s3 c7610s3) {
        f6152H.set(c7610s3);
    }

    /* renamed from: B */
    public static void m7312B(Supplier<List> supplier) {
        f6166k = supplier;
    }

    /* renamed from: C */
    public static void m7313C(Supplier<Map> supplier) {
        f6165j = supplier;
    }

    /* renamed from: D */
    public static void m7314D(boolean z9) {
        f6162g = z9;
    }

    /* renamed from: b */
    public static byte[] m7316b(int i9) {
        byte[] bArr;
        byte[][] bArr2 = f6181z;
        synchronized (bArr2) {
            try {
                bArr = bArr2[i9];
                if (bArr != null) {
                    bArr2[i9] = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr == null ? new byte[8192] : bArr;
    }

    /* renamed from: c */
    public static char[] m7317c(int i9) {
        char[] cArr;
        char[][] cArr2 = f6145A;
        synchronized (cArr2) {
            try {
                cArr = cArr2[i9];
                if (cArr != null) {
                    cArr2[i9] = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cArr == null ? new char[8192] : cArr;
    }

    /* renamed from: f */
    public static JSONReader.C3311b m7320f(ObjectReaderProvider objectReaderProvider, JSONReader.Feature... featureArr) {
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProvider);
        c3311b.m6896d(featureArr);
        return c3311b;
    }

    /* renamed from: i */
    public static JSONReader.C3311b m7323i(JSONReader.Feature... featureArr) {
        JSONReader.C3311b c3311b = new JSONReader.C3311b(m7331q());
        c3311b.m6896d(featureArr);
        return c3311b;
    }

    /* renamed from: j */
    public static JSONWriter.C3313a m7324j() {
        return new JSONWriter.C3313a(f6147C);
    }

    /* renamed from: k */
    public static JSONWriter.C3313a m7325k(C7484c7 c7484c7, JSONWriter.Feature... featureArr) {
        JSONWriter.C3313a c3313a = new JSONWriter.C3313a(c7484c7);
        c3313a.m7068b(featureArr);
        return c3313a;
    }

    /* renamed from: l */
    public static JSONWriter.C3313a m7326l(JSONWriter.Feature... featureArr) {
        return new JSONWriter.C3313a(f6147C, featureArr);
    }

    /* renamed from: m */
    public static C3532m5 m7327m() {
        return f6150F.get();
    }

    /* renamed from: n */
    public static C7610s3 m7328n() {
        return f6152H.get();
    }

    /* renamed from: o */
    public static Supplier<List> m7329o() {
        return f6166k;
    }

    /* renamed from: p */
    public static a m7330p() {
        a aVar = f6153I.get();
        return aVar != null ? aVar : f6149E;
    }

    /* renamed from: q */
    public static ObjectReaderProvider m7331q() {
        ObjectReaderProvider objectReaderProvider = f6151G.get();
        return objectReaderProvider != null ? objectReaderProvider : f6148D;
    }

    /* renamed from: r */
    public static Supplier<Map> m7332r() {
        return f6165j;
    }

    /* renamed from: s */
    public static C7484c7 m7333s() {
        return f6147C;
    }

    /* renamed from: t */
    public static String m7334t(String str) {
        return f6146B.getProperty(str);
    }

    /* renamed from: u */
    public static boolean m7335u() {
        return f6162g;
    }

    /* renamed from: v */
    public static void m7336v(int i9, byte[] bArr) {
        if (bArr == null || bArr.length > 1048576) {
            return;
        }
        byte[][] bArr2 = f6181z;
        synchronized (bArr2) {
            bArr2[i9] = bArr;
        }
    }

    /* renamed from: w */
    public static void m7337w(int i9, char[] cArr) {
        if (cArr == null || cArr.length > 1048576) {
            return;
        }
        char[][] cArr2 = f6145A;
        synchronized (cArr2) {
            cArr2[i9] = cArr;
        }
    }

    /* renamed from: x */
    public static void m7338x(a aVar) {
        f6153I.set(aVar);
    }

    /* renamed from: y */
    public static void m7339y(ObjectReaderProvider objectReaderProvider) {
        f6151G.set(objectReaderProvider);
    }

    /* renamed from: z */
    public static void m7340z(C3532m5 c3532m5) {
        f6150F.set(c3532m5);
    }

    /* renamed from: a */
    public static /* synthetic */ InputStream m7315a() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            return contextClassLoader.getResourceAsStream("fastjson2.properties");
        }
        return ClassLoader.getSystemResourceAsStream("fastjson2.properties");
    }

    /* renamed from: d */
    public static JSONReader.C3311b m7318d() {
        return new JSONReader.C3311b(m7331q());
    }

    /* renamed from: e */
    public static JSONReader.C3311b m7319e(InterfaceC3707u2 interfaceC3707u2) {
        return new JSONReader.C3311b(m7331q(), interfaceC3707u2);
    }

    /* renamed from: g */
    public static JSONReader.C3311b m7321g(Supplier<Map> supplier, Supplier<List> supplier2, JSONReader.Feature... featureArr) {
        JSONReader.C3311b c3311b = new JSONReader.C3311b(m7331q());
        c3311b.m6918z(supplier);
        c3311b.m6913u(supplier2);
        c3311b.m6896d(featureArr);
        return c3311b;
    }

    /* renamed from: h */
    public static JSONReader.C3311b m7322h(Supplier<Map> supplier, JSONReader.Feature... featureArr) {
        JSONReader.C3311b c3311b = new JSONReader.C3311b(m7331q());
        c3311b.m6918z(supplier);
        c3311b.m6896d(featureArr);
        return c3311b;
    }
}
