package com.networkbench.agent.impl.p391d;

import java.util.HashMap;
import java.util.Map;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29241d {

    /* renamed from: a */
    static final char f110307a = '{';

    /* renamed from: b */
    static final char f110308b = '}';

    /* renamed from: c */
    static final String f110309c = "{}";

    /* renamed from: d */
    private static final char f110310d = '\\';

    /* renamed from: a */
    public static final C29238a m117437a(String str, Object obj) {
        return m117439a(str, new Object[]{obj});
    }

    /* renamed from: b */
    public static final boolean m117453b(String str, int i11) {
        return i11 >= 2 && str.charAt(i11 - 2) == '\\';
    }

    /* renamed from: a */
    public static final C29238a m117438a(String str, Object obj, Object obj2) {
        return m117439a(str, new Object[]{obj, obj2});
    }

    /* renamed from: a */
    public static final Throwable m117440a(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final C29238a m117439a(String str, Object[] objArr) {
        int i11;
        Throwable thM117440a = m117440a(objArr);
        if (str == null) {
            return new C29238a(null, objArr, thM117440a);
        }
        if (objArr == null) {
            return new C29238a(str);
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() + 50);
        int i12 = 0;
        int i13 = 0;
        while (i12 < objArr.length) {
            int iIndexOf = str.indexOf(f110309c, i13);
            if (iIndexOf == -1) {
                if (i13 == 0) {
                    return new C29238a(str, objArr, thM117440a);
                }
                stringBuffer.append(str.substring(i13, str.length()));
                return new C29238a(stringBuffer.toString(), objArr, thM117440a);
            }
            if (m117452a(str, iIndexOf)) {
                if (!m117453b(str, iIndexOf)) {
                    i12--;
                    stringBuffer.append(str.substring(i13, iIndexOf - 1));
                    stringBuffer.append(f110307a);
                    i11 = iIndexOf + 1;
                    i13 = i11;
                    i12++;
                } else {
                    stringBuffer.append(str.substring(i13, iIndexOf - 1));
                    m117442a(stringBuffer, objArr[i12], new HashMap());
                }
            } else {
                stringBuffer.append(str.substring(i13, iIndexOf));
                m117442a(stringBuffer, objArr[i12], new HashMap());
            }
            i11 = iIndexOf + 2;
            i13 = i11;
            i12++;
        }
        stringBuffer.append(str.substring(i13, str.length()));
        if (i12 < objArr.length - 1) {
            return new C29238a(stringBuffer.toString(), objArr, thM117440a);
        }
        return new C29238a(stringBuffer.toString(), objArr, null);
    }

    /* renamed from: a */
    public static final boolean m117452a(String str, int i11) {
        return i11 != 0 && str.charAt(i11 - 1) == '\\';
    }

    /* renamed from: a */
    private static void m117442a(StringBuffer stringBuffer, Object obj, Map<Object[], ?> map) {
        if (obj == null) {
            stringBuffer.append("null");
            return;
        }
        if (!obj.getClass().isArray()) {
            m117441a(stringBuffer, obj);
            return;
        }
        if (obj instanceof boolean[]) {
            m117451a(stringBuffer, (boolean[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            m117443a(stringBuffer, (byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            m117444a(stringBuffer, (char[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            m117450a(stringBuffer, (short[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            m117447a(stringBuffer, (int[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            m117448a(stringBuffer, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            m117446a(stringBuffer, (float[]) obj);
        } else if (obj instanceof double[]) {
            m117445a(stringBuffer, (double[]) obj);
        } else {
            m117449a(stringBuffer, (Object[]) obj, map);
        }
    }

    /* renamed from: a */
    private static void m117441a(StringBuffer stringBuffer, Object obj) {
        try {
            stringBuffer.append(obj.toString());
        } catch (Throwable th2) {
            th2.printStackTrace();
            stringBuffer.append("[FAILED toString()]");
        }
    }

    /* renamed from: a */
    private static void m117449a(StringBuffer stringBuffer, Object[] objArr, Map<Object[], ?> map) {
        stringBuffer.append('[');
        if (!map.containsKey(objArr)) {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                m117442a(stringBuffer, objArr[i11], map);
                if (i11 != length - 1) {
                    stringBuffer.append(", ");
                }
            }
            map.remove(objArr);
        } else {
            stringBuffer.append(C35212b.f133044f);
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117451a(StringBuffer stringBuffer, boolean[] zArr) {
        stringBuffer.append('[');
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(zArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117443a(StringBuffer stringBuffer, byte[] bArr) {
        stringBuffer.append('[');
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append((int) bArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117444a(StringBuffer stringBuffer, char[] cArr) {
        stringBuffer.append('[');
        int length = cArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(cArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117450a(StringBuffer stringBuffer, short[] sArr) {
        stringBuffer.append('[');
        int length = sArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append((int) sArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117447a(StringBuffer stringBuffer, int[] iArr) {
        stringBuffer.append('[');
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(iArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117448a(StringBuffer stringBuffer, long[] jArr) {
        stringBuffer.append('[');
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(jArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117446a(StringBuffer stringBuffer, float[] fArr) {
        stringBuffer.append('[');
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(fArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }

    /* renamed from: a */
    private static void m117445a(StringBuffer stringBuffer, double[] dArr) {
        stringBuffer.append('[');
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(dArr[i11]);
            if (i11 != length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(']');
    }
}
