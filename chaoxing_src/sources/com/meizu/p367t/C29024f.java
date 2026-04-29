package com.meizu.p367t;

import anet.channel.util.HttpConstant;
import com.alibaba.android.arouter.utils.C3734b;
import com.meizu.p371x.C29039b;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.text.C36700v0;
import okhttp3.HttpUrl;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29024f {

    /* renamed from: j */
    private static final char[] f109266j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    private final String f109267a;

    /* renamed from: b */
    private final String f109268b;

    /* renamed from: c */
    private final String f109269c;

    /* renamed from: d */
    private final String f109270d;

    /* renamed from: e */
    private final int f109271e;

    /* renamed from: f */
    private final List<String> f109272f;

    /* renamed from: g */
    private final List<String> f109273g;

    /* renamed from: h */
    private final String f109274h;

    /* renamed from: i */
    private final String f109275i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.f$b */
    public static final class b {

        /* renamed from: a */
        String f109276a;

        /* renamed from: d */
        String f109279d;

        /* renamed from: f */
        final List<String> f109281f;

        /* renamed from: g */
        List<String> f109282g;

        /* renamed from: h */
        String f109283h;

        /* renamed from: b */
        String f109277b = "";

        /* renamed from: c */
        String f109278c = "";

        /* renamed from: e */
        int f109280e = -1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.meizu.t.f$b$a */
        public enum a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        /* renamed from: c */
        private static int m116334c(String str, int i11, int i12) throws NumberFormatException {
            int i13;
            try {
                i13 = Integer.parseInt(C29024f.m116317b(str, i11, i12, "", false, false, false, true));
            } catch (NumberFormatException unused) {
            }
            if (i13 <= 0 || i13 > 65535) {
                return -1;
            }
            return i13;
        }

        /* renamed from: g */
        private static int m116340g(String str, int i11, int i12) {
            int i13 = 0;
            while (i11 < i12) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i13++;
                i11++;
            }
            return i13;
        }

        /* renamed from: a */
        public a m116341a(C29024f c29024f, String str) throws NumberFormatException {
            String str2 = str;
            int iM116401a = C29031m.m116401a(str2, 0, str2.length());
            int iM116408b = C29031m.m116408b(str2, iM116401a, str2.length());
            if (m116339f(str2, iM116401a, iM116408b) != -1) {
                if (str2.regionMatches(true, iM116401a, "https:", 0, 6)) {
                    this.f109276a = "https";
                    iM116401a += 6;
                    str2 = str;
                } else {
                    str2 = str;
                    if (!str2.regionMatches(true, iM116401a, "http:", 0, 5)) {
                        return a.UNSUPPORTED_SCHEME;
                    }
                    this.f109276a = "http";
                    iM116401a += 5;
                }
            } else {
                if (c29024f == null) {
                    return a.MISSING_SCHEME;
                }
                this.f109276a = c29024f.f109267a;
            }
            int iM116340g = m116340g(str2, iM116401a, iM116408b);
            char c11 = '#';
            if (iM116340g >= 2 || c29024f == null || !c29024f.f109267a.equals(this.f109276a)) {
                int i11 = iM116401a + iM116340g;
                boolean z11 = false;
                boolean z12 = false;
                while (true) {
                    iM116401a = C29031m.m116403a(str2, i11, iM116408b, "@/\\?#");
                    char cCharAt = iM116401a != iM116408b ? str2.charAt(iM116401a) : (char) 65535;
                    if (cCharAt == 65535 || cCharAt == c11 || cCharAt == '/' || cCharAt == '\\' || cCharAt == '?') {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z11) {
                            str2 = str;
                            this.f109278c += "%40" + C29024f.m116317b(str2, i11, iM116401a, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                        } else {
                            int iM116402a = C29031m.m116402a(str2, i11, iM116401a, ':');
                            String strM116317b = C29024f.m116317b(str2, i11, iM116402a, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                            if (z12) {
                                strM116317b = this.f109277b + "%40" + strM116317b;
                            }
                            this.f109277b = strM116317b;
                            if (iM116402a != iM116401a) {
                                iM116401a = iM116401a;
                                this.f109278c = C29024f.m116317b(str, iM116402a + 1, iM116401a, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                                z11 = true;
                            } else {
                                iM116401a = iM116401a;
                            }
                            str2 = str;
                            z12 = true;
                        }
                        i11 = iM116401a + 1;
                        c11 = '#';
                    }
                }
                int iM116337d = m116337d(str2, i11, iM116401a);
                int i12 = iM116337d + 1;
                this.f109279d = m116328a(str2, i11, iM116337d);
                if (i12 < iM116401a) {
                    int iM116334c = m116334c(str2, i12, iM116401a);
                    this.f109280e = iM116334c;
                    if (iM116334c == -1) {
                        return a.INVALID_PORT;
                    }
                } else {
                    this.f109280e = C29024f.m116302a(this.f109276a);
                }
                if (this.f109279d == null) {
                    return a.INVALID_HOST;
                }
            } else {
                this.f109277b = c29024f.m116326e();
                this.f109278c = c29024f.m116323b();
                this.f109279d = c29024f.f109270d;
                this.f109280e = c29024f.f109271e;
                this.f109281f.clear();
                this.f109281f.addAll(c29024f.m116324c());
                if (iM116401a == iM116408b || str2.charAt(iM116401a) == '#') {
                    m116342a(c29024f.m116325d());
                }
            }
            int iM116403a = C29031m.m116403a(str2, iM116401a, iM116408b, "?#");
            m116338e(str2, iM116401a, iM116403a);
            if (iM116403a < iM116408b && str2.charAt(iM116403a) == '?') {
                int iM116402a2 = C29031m.m116402a(str2, iM116403a, iM116408b, '#');
                this.f109282g = C29024f.m116321c(C29024f.m116317b(str2, iM116403a + 1, iM116402a2, HttpUrl.QUERY_ENCODE_SET, true, false, true, true));
                iM116403a = iM116402a2;
            }
            if (iM116403a < iM116408b && str2.charAt(iM116403a) == '#') {
                this.f109283h = C29024f.m116317b(str2, iM116403a + 1, iM116408b, "", true, false, false, false);
            }
            return a.SUCCESS;
        }

        /* renamed from: b */
        public int m116345b() {
            int i11 = this.f109280e;
            return i11 != -1 ? i11 : C29024f.m116302a(this.f109276a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x007c, code lost:
        
            if (r4 == 16) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
        
            if (r5 != (-1)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0080, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
        
            r12 = r4 - r5;
            java.lang.System.arraycopy(r1, r5, r1, 16 - r12, r12);
            java.util.Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
        
            return java.net.InetAddress.getByAddress(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0097, code lost:
        
            throw new java.lang.AssertionError();
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static InetAddress m116332b(String str, int i11, int i12) {
            int i13;
            byte[] bArr = new byte[16];
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (true) {
                if (i11 < i12) {
                    if (i14 != 16) {
                        int i17 = i11 + 2;
                        if (i17 <= i12 && str.regionMatches(i11, "::", 0, 2)) {
                            if (i15 == -1) {
                                i14 += 2;
                                i15 = i14;
                                if (i17 != i12) {
                                    i16 = i17;
                                    i11 = i16;
                                    int i18 = 0;
                                    while (i11 < i12) {
                                    }
                                    i13 = i11 - i16;
                                    if (i13 == 0) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                break;
                            }
                            return null;
                        }
                        if (i14 != 0) {
                            if (str.regionMatches(i11, Constants.COLON_SEPARATOR, 0, 1)) {
                                i11++;
                            } else {
                                if (!str.regionMatches(i11, C3734b.f7400h, 0, 1) || !m116331a(str, i16, i12, bArr, i14 - 2)) {
                                    return null;
                                }
                                i14 += 2;
                            }
                        }
                        i16 = i11;
                        i11 = i16;
                        int i182 = 0;
                        while (i11 < i12) {
                            int iM116314b = C29024f.m116314b(str.charAt(i11));
                            if (iM116314b == -1) {
                                break;
                            }
                            i182 = (i182 << 4) + iM116314b;
                            i11++;
                        }
                        i13 = i11 - i16;
                        if (i13 == 0 || i13 > 4) {
                            break;
                        }
                        int i19 = i14 + 1;
                        bArr[i14] = (byte) ((i182 >>> 8) & 255);
                        i14 += 2;
                        bArr[i19] = (byte) (i182 & 255);
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            return null;
        }

        /* renamed from: c */
        private void m116335c() {
            if (!this.f109281f.remove(r0.size() - 1).isEmpty() || this.f109281f.isEmpty()) {
                this.f109281f.add("");
            } else {
                this.f109281f.set(r0.size() - 1, "");
            }
        }

        /* renamed from: d */
        private static int m116337d(String str, int i11, int i12) {
            while (i11 < i12) {
                char cCharAt = str.charAt(i11);
                if (cCharAt == ':') {
                    return i11;
                }
                if (cCharAt == '[') {
                    do {
                        i11++;
                        if (i11 < i12) {
                        }
                    } while (str.charAt(i11) != ']');
                }
                i11++;
            }
            return i12;
        }

        /* renamed from: e */
        private void m116338e(String str, int i11, int i12) {
            if (i11 == i12) {
                return;
            }
            char cCharAt = str.charAt(i11);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f109281f.clear();
                this.f109281f.add("");
                i11++;
            } else {
                List<String> list = this.f109281f;
                list.set(list.size() - 1, "");
            }
            int i13 = i11;
            while (i13 < i12) {
                int iM116403a = C29031m.m116403a(str, i13, i12, "/\\");
                boolean z11 = iM116403a < i12;
                String str2 = str;
                m116330a(str2, i13, iM116403a, z11, true);
                if (z11) {
                    i13 = iM116403a + 1;
                    str = str2;
                } else {
                    str = str2;
                    i13 = iM116403a;
                }
            }
        }

        /* renamed from: f */
        private static int m116339f(String str, int i11, int i12) {
            if (i12 - i11 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i11);
            boolean z11 = cCharAt < 'a' || cCharAt > 'z';
            boolean z12 = cCharAt < 'A' || cCharAt > 'Z';
            if (z11 && z12) {
                return -1;
            }
            while (true) {
                i11++;
                if (i11 >= i12) {
                    break;
                }
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                if (cCharAt2 == ':') {
                                    return i11;
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* renamed from: a */
        public b m116342a(String str) {
            this.f109282g = str != null ? C29024f.m116321c(C29024f.m116306a(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f109276a);
            sb2.append(HttpConstant.SCHEME_SPLIT);
            if (!this.f109277b.isEmpty() || !this.f109278c.isEmpty()) {
                sb2.append(this.f109277b);
                if (!this.f109278c.isEmpty()) {
                    sb2.append(':');
                    sb2.append(this.f109278c);
                }
                sb2.append('@');
            }
            if (this.f109279d.indexOf(58) != -1) {
                sb2.append('[');
                sb2.append(this.f109279d);
                sb2.append(']');
            } else {
                sb2.append(this.f109279d);
            }
            int iM116345b = m116345b();
            if (iM116345b != C29024f.m116302a(this.f109276a)) {
                sb2.append(':');
                sb2.append(iM116345b);
            }
            C29024f.m116319b(sb2, this.f109281f);
            if (this.f109282g != null) {
                sb2.append('?');
                C29024f.m116311a(sb2, this.f109282g);
            }
            if (this.f109283h != null) {
                sb2.append('#');
                sb2.append(this.f109283h);
            }
            return sb2.toString();
        }

        public b() {
            ArrayList arrayList = new ArrayList();
            this.f109281f = arrayList;
            arrayList.add("");
        }

        /* renamed from: b */
        private boolean m116333b(String str) {
            return C3734b.f7400h.equals(str) || "%2e".equalsIgnoreCase(str);
        }

        /* renamed from: c */
        private boolean m116336c(String str) {
            return "..".equals(str) || "%2e.".equalsIgnoreCase(str) || ".%2e".equalsIgnoreCase(str) || "%2e%2e".equalsIgnoreCase(str);
        }

        /* renamed from: a */
        public b m116343a(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (this.f109282g == null) {
                this.f109282g = new ArrayList();
            }
            this.f109282g.add(C29024f.m116306a(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, false, false, true, true));
            this.f109282g.add(str2 != null ? C29024f.m116306a(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, false, false, true, true) : null);
            return this;
        }

        /* renamed from: a */
        public C29024f m116344a() {
            if (this.f109276a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f109279d != null) {
                return new C29024f(this);
            }
            throw new IllegalStateException("host == null");
        }

        /* renamed from: a */
        private static String m116328a(String str, int i11, int i12) {
            String strM116318b = C29024f.m116318b(str, i11, i12, false);
            if (!strM116318b.contains(Constants.COLON_SEPARATOR)) {
                return C29031m.m116409b(strM116318b);
            }
            InetAddress inetAddressM116332b = (strM116318b.startsWith("[") && strM116318b.endsWith("]")) ? m116332b(strM116318b, 1, strM116318b.length() - 1) : m116332b(strM116318b, 0, strM116318b.length());
            if (inetAddressM116332b == null) {
                return null;
            }
            byte[] address = inetAddressM116332b.getAddress();
            if (address.length == 16) {
                return m116329a(address);
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        private static String m116329a(byte[] bArr) {
            int i11 = -1;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i13 < bArr.length) {
                int i15 = i13;
                while (i15 < 16 && bArr[i15] == 0 && bArr[i15 + 1] == 0) {
                    i15 += 2;
                }
                int i16 = i15 - i13;
                if (i16 > i14) {
                    i11 = i13;
                    i14 = i16;
                }
                i13 = i15 + 2;
            }
            C29039b c29039b = new C29039b();
            while (i12 < bArr.length) {
                if (i12 == i11) {
                    c29039b.m116433b(58);
                    i12 += i14;
                    if (i12 == 16) {
                        c29039b.m116433b(58);
                    }
                } else {
                    if (i12 > 0) {
                        c29039b.m116433b(58);
                    }
                    c29039b.m116444e(((bArr[i12] & 255) << 8) | (bArr[i12 + 1] & 255));
                    i12 += 2;
                }
            }
            return c29039b.mo116443d();
        }

        /* renamed from: a */
        private void m116330a(String str, int i11, int i12, boolean z11, boolean z12) {
            String strM116317b = C29024f.m116317b(str, i11, i12, HttpUrl.PATH_SEGMENT_ENCODE_SET, z12, false, false, true);
            if (m116333b(strM116317b)) {
                return;
            }
            if (m116336c(strM116317b)) {
                m116335c();
                return;
            }
            if (this.f109281f.get(r10.size() - 1).isEmpty()) {
                this.f109281f.set(r10.size() - 1, strM116317b);
            } else {
                this.f109281f.add(strM116317b);
            }
            if (z11) {
                this.f109281f.add("");
            }
        }

        /* renamed from: a */
        private static boolean m116331a(String str, int i11, int i12, byte[] bArr, int i13) {
            int i14 = i13;
            while (i11 < i12) {
                if (i14 == bArr.length) {
                    return false;
                }
                if (i14 != i13) {
                    if (str.charAt(i11) != '.') {
                        return false;
                    }
                    i11++;
                }
                int i15 = i11;
                int i16 = 0;
                while (i15 < i12) {
                    char cCharAt = str.charAt(i15);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    if ((i16 == 0 && i11 != i15) || (i16 = ((i16 * 10) + cCharAt) - 48) > 255) {
                        return false;
                    }
                    i15++;
                }
                if (i15 - i11 == 0) {
                    return false;
                }
                bArr[i14] = (byte) i16;
                i14++;
                i11 = i15;
            }
            return i14 == i13 + 4;
        }
    }

    private C29024f(b bVar) {
        this.f109267a = bVar.f109276a;
        this.f109268b = m116307a(bVar.f109277b, false);
        this.f109269c = m116307a(bVar.f109278c, false);
        this.f109270d = bVar.f109279d;
        this.f109271e = bVar.m116345b();
        this.f109272f = m116308a(bVar.f109281f, false);
        List<String> list = bVar.f109282g;
        this.f109273g = list != null ? m116308a(list, true) : null;
        String str = bVar.f109283h;
        this.f109274h = str != null ? m116307a(str, false) : null;
        this.f109275i = bVar.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m116314b(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'a' && c11 <= 'f') {
            return c11 - 'W';
        }
        if (c11 < 'A' || c11 > 'F') {
            return -1;
        }
        return c11 - '7';
    }

    /* renamed from: a */
    public static int m116302a(String str) {
        if ("http".equals(str)) {
            return 80;
        }
        return "https".equals(str) ? 443 : -1;
    }

    /* renamed from: b */
    public static C29024f m116315b(String str) {
        b bVar = new b();
        if (bVar.m116341a((C29024f) null, str) == b.a.SUCCESS) {
            return bVar.m116344a();
        }
        return null;
    }

    /* renamed from: c */
    public List<String> m116324c() {
        int iIndexOf = this.f109275i.indexOf(47, this.f109267a.length() + 3);
        String str = this.f109275i;
        int iM116403a = C29031m.m116403a(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iM116403a) {
            int i11 = iIndexOf + 1;
            int iM116402a = C29031m.m116402a(this.f109275i, i11, iM116403a, '/');
            arrayList.add(this.f109275i.substring(i11, iM116402a));
            iIndexOf = iM116402a;
        }
        return arrayList;
    }

    /* renamed from: d */
    public String m116325d() {
        if (this.f109273g == null) {
            return null;
        }
        int iIndexOf = this.f109275i.indexOf(63);
        int i11 = iIndexOf + 1;
        String str = this.f109275i;
        return this.f109275i.substring(i11, C29031m.m116402a(str, iIndexOf + 2, str.length(), '#'));
    }

    /* renamed from: e */
    public String m116326e() {
        if (this.f109268b.isEmpty()) {
            return "";
        }
        int length = this.f109267a.length() + 3;
        String str = this.f109275i;
        return this.f109275i.substring(length, C29031m.m116403a(str, length, str.length(), ":@"));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C29024f) && ((C29024f) obj).f109275i.equals(this.f109275i);
    }

    /* renamed from: f */
    public b m116327f() {
        b bVar = new b();
        bVar.f109276a = this.f109267a;
        bVar.f109277b = m116326e();
        bVar.f109278c = m116323b();
        bVar.f109279d = this.f109270d;
        bVar.f109280e = this.f109271e != m116302a(this.f109267a) ? this.f109271e : -1;
        bVar.f109281f.clear();
        bVar.f109281f.addAll(m116324c());
        bVar.m116342a(m116325d());
        bVar.f109283h = m116322a();
        return bVar;
    }

    public int hashCode() {
        return this.f109275i.hashCode();
    }

    public String toString() {
        return this.f109275i;
    }

    /* renamed from: c */
    public static List<String> m116321c(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 <= str.length()) {
            int iIndexOf = str.indexOf(38, i11);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i11);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i11, iIndexOf));
                strSubstring = null;
            } else {
                arrayList.add(str.substring(i11, iIndexOf2));
                strSubstring = str.substring(iIndexOf2 + 1, iIndexOf);
            }
            arrayList.add(strSubstring);
            i11 = iIndexOf + 1;
        }
        return arrayList;
    }

    /* renamed from: a */
    public String m116322a() {
        if (this.f109274h == null) {
            return null;
        }
        return this.f109275i.substring(this.f109275i.indexOf(35) + 1);
    }

    /* renamed from: b */
    public String m116323b() {
        if (this.f109269c.isEmpty()) {
            return "";
        }
        return this.f109275i.substring(this.f109275i.indexOf(58, this.f109267a.length() + 3) + 1, this.f109275i.indexOf(64));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m116317b(String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14) {
        int iCharCount = i11;
        while (iCharCount < i12) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i13 = iCharCount;
            if (m116312a(iCodePointAt, iCharCount, str, i12, str2, z11, z12, z13, z14)) {
                C29039b c29039b = new C29039b();
                c29039b.m116424a(str, i11, i13);
                m116309a(c29039b, str, i13, i12, str2, z11, z12, z13, z14);
                return c29039b.mo116443d();
            }
            iCharCount = i13 + Character.charCount(iCodePointAt);
        }
        return str.substring(i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m116318b(String str, int i11, int i12, boolean z11) {
        for (int i13 = i11; i13 < i12; i13++) {
            char cCharAt = str.charAt(i13);
            boolean z12 = false;
            boolean z13 = cCharAt == '%';
            if (cCharAt == '+' && z11) {
                z12 = true;
            }
            if (z13 || z12) {
                C29039b c29039b = new C29039b();
                c29039b.m116424a(str, i11, i13);
                m116310a(c29039b, str, i13, i12, z11);
                return c29039b.mo116443d();
            }
        }
        return str.substring(i11, i12);
    }

    /* renamed from: a */
    public static String m116306a(String str, String str2, boolean z11, boolean z12, boolean z13, boolean z14) {
        return m116317b(str, 0, str.length(), str2, z11, z12, z13, z14);
    }

    /* renamed from: b */
    public static void m116319b(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            sb2.append('/');
            sb2.append(list.get(i11));
        }
    }

    /* renamed from: a */
    public static String m116307a(String str, boolean z11) {
        return m116318b(str, 0, str.length(), z11);
    }

    /* renamed from: a */
    private List<String> m116308a(List<String> list, boolean z11) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            arrayList.add(next != null ? m116307a(next, z11) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    private static void m116309a(C29039b c29039b, String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14) {
        C29039b c29039b2 = null;
        int iCharCount = i11;
        while (iCharCount < i12) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt == 43 && z13) {
                c29039b.mo116428a(z11 ? "+" : "%2B");
            } else if (m116312a(iCodePointAt, iCharCount, str, i12, str2, z11, z12, z13, z14)) {
                if (c29039b2 == null) {
                    c29039b2 = new C29039b();
                }
                c29039b2.m116439c(iCodePointAt);
                while (!c29039b2.m116448h()) {
                    byte bM116449i = c29039b2.m116449i();
                    c29039b.m116433b(37);
                    char[] cArr = f109266j;
                    c29039b.m116433b((int) cArr[((bM116449i & 255) >> 4) & 15]);
                    c29039b.m116433b((int) cArr[bM116449i & 15]);
                }
            } else {
                c29039b.m116439c(iCodePointAt);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m116310a(C29039b c29039b, String str, int i11, int i12, boolean z11) {
        int i13;
        while (i11 < i12) {
            int iCodePointAt = str.codePointAt(i11);
            if (iCodePointAt == 37 && (i13 = i11 + 2) < i12) {
                int iM116314b = m116314b(str.charAt(i11 + 1));
                int iM116314b2 = m116314b(str.charAt(i13));
                if (iM116314b != -1 && iM116314b2 != -1) {
                    c29039b.m116433b((iM116314b << 4) + iM116314b2);
                    i11 = i13;
                }
            } else if (iCodePointAt == 43 && z11) {
                c29039b.m116433b(32);
            } else {
                c29039b.m116439c(iCodePointAt);
            }
            i11 += Character.charCount(iCodePointAt);
        }
    }

    /* renamed from: a */
    public static void m116311a(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11 += 2) {
            String str = list.get(i11);
            String str2 = list.get(i11 + 1);
            if (i11 > 0) {
                sb2.append(C36700v0.f136560d);
            }
            sb2.append(str);
            if (str2 != null) {
                sb2.append(C32947a.f126952h);
                sb2.append(str2);
            }
        }
    }

    /* renamed from: a */
    private static boolean m116312a(int i11, int i12, String str, int i13, String str2, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (i11 < 32 || i11 == 127) {
            return true;
        }
        if ((i11 >= 128 && z14) || str2.indexOf(i11) != -1) {
            return true;
        }
        boolean z15 = !z11 || (z12 && !m116313a(str, i12, i13));
        if (i11 == 37 && z15) {
            return true;
        }
        return i11 == 43 && z13;
    }

    /* renamed from: a */
    private static boolean m116313a(String str, int i11, int i12) {
        int i13 = i11 + 2;
        return i13 < i12 && str.charAt(i11) == '%' && m116314b(str.charAt(i11 + 1)) != -1 && m116314b(str.charAt(i13)) != -1;
    }
}
