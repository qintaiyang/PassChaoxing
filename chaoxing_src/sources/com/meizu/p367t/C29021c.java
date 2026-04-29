package com.meizu.p367t;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29021c {

    /* renamed from: a */
    private final String[] f109262a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.c$b */
    public static final class b {

        /* renamed from: a */
        private final List<String> f109263a = new ArrayList(20);

        /* renamed from: a */
        public b m116289a(String str, String str2) {
            m116288c(str, str2);
            return m116291b(str, str2);
        }

        /* renamed from: c */
        private void m116288c(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i11), str));
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
            int length2 = str2.length();
            for (int i12 = 0; i12 < length2; i12++) {
                char cCharAt2 = str2.charAt(i12);
                if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i12), str, str2));
                }
            }
        }

        /* renamed from: a */
        public C29021c m116290a() {
            return new C29021c(this);
        }

        /* renamed from: b */
        public b m116291b(String str, String str2) {
            this.f109263a.add(str);
            this.f109263a.add(str2.trim());
            return this;
        }
    }

    private C29021c(b bVar) {
        this.f109262a = (String[]) bVar.f109263a.toArray(new String[bVar.f109263a.size()]);
    }

    /* renamed from: a */
    public static C29021c m116279a(String... strArr) {
        if (strArr == null || strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i11 = 0; i11 < strArr2.length; i11++) {
            String str = strArr2[i11];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i11] = str.trim();
        }
        for (int i12 = 0; i12 < strArr2.length; i12 += 2) {
            String str2 = strArr2[i12];
            String str3 = strArr2[i12 + 1];
            if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + str2 + ": " + str3);
            }
        }
        return new C29021c(strArr2);
    }

    /* renamed from: b */
    public b m116284b() {
        b bVar = new b();
        Collections.addAll(bVar.f109263a, this.f109262a);
        return bVar;
    }

    /* renamed from: a */
    public String m116281a(int i11) {
        return this.f109262a[i11 * 2];
    }

    /* renamed from: b */
    public String m116285b(int i11) {
        return this.f109262a[(i11 * 2) + 1];
    }

    /* renamed from: c */
    public int m116286c() {
        return this.f109262a.length / 2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int iM116286c = m116286c();
        for (int i11 = 0; i11 < iM116286c; i11++) {
            sb2.append(m116281a(i11));
            sb2.append(": ");
            sb2.append(m116285b(i11));
            sb2.append("\n");
        }
        return sb2.toString();
    }

    private C29021c(String[] strArr) {
        this.f109262a = strArr;
    }

    /* renamed from: a */
    public String m116282a(String str) {
        return m116280a(this.f109262a, str);
    }

    /* renamed from: a */
    private static String m116280a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: a */
    public Set<String> m116283a() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int iM116286c = m116286c();
        for (int i11 = 0; i11 < iM116286c; i11++) {
            treeSet.add(m116281a(i11));
        }
        return Collections.unmodifiableSet(treeSet);
    }
}
