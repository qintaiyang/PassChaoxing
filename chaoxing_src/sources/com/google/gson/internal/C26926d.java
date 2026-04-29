package com.google.gson.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26926d {

    /* renamed from: a */
    public static final int f101459a = m108215a();

    /* renamed from: a */
    public static int m108215a() {
        return m108218d(System.getProperty("java.version"));
    }

    /* renamed from: b */
    public static int m108216b(String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb2.append(cCharAt);
            }
            return Integer.parseInt(sb2.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    public static int m108217c() {
        return f101459a;
    }

    /* renamed from: e */
    public static boolean m108219e() {
        return f101459a >= 9;
    }

    /* renamed from: f */
    public static int m108220f(String str) throws NumberFormatException {
        try {
            String[] strArrSplit = str.split("[._]");
            int i11 = Integer.parseInt(strArrSplit[0]);
            return (i11 != 1 || strArrSplit.length <= 1) ? i11 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static int m108218d(String str) throws NumberFormatException {
        int iM108220f = m108220f(str);
        if (iM108220f == -1) {
            iM108220f = m108216b(str);
        }
        if (iM108220f == -1) {
            return 6;
        }
        return iM108220f;
    }
}
