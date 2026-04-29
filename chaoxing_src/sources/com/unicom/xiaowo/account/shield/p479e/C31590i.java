package com.unicom.xiaowo.account.shield.p479e;

import android.content.Context;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.e.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31590i {

    /* renamed from: a */
    private static final String f121193a;

    /* renamed from: b */
    private static final String f121194b;

    /* renamed from: c */
    private static final String f121195c;

    /* renamed from: d */
    private static final String f121196d;

    /* renamed from: e */
    private static DexClassLoader f121197e;

    /* renamed from: a */
    public static String m127583a(Context context) {
        return m127591e(context) + f121194b;
    }

    /* renamed from: b */
    public static InputStream m127587b(Context context) {
        try {
            String str = m127591e(context) + f121195c;
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            C31588g.m127560a("find:" + str);
            return new FileInputStream(file);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        String str = File.separator;
        sb2.append(str);
        sb2.append(new String(C31594m.m127617b("LnVuaWFjY291bnQ=")));
        sb2.append(str);
        f121193a = sb2.toString();
        f121194b = new String(C31594m.m127617b("dW5pYWNjb3VudC5qYXI="));
        f121195c = new String(C31594m.m127617b("dW5pY29tX3VwZGF0ZQ==")) + str + new String(C31594m.m127617b("dW5pYWNjb3VudF9jb3JlLmRhdA=="));
        f121196d = new String(C31594m.m127617b("dW5pYWNjb3VudF9jb3JlLmRhdA=="));
        f121197e = null;
    }

    /* renamed from: a */
    public static DexClassLoader m127581a() {
        return f121197e;
    }

    /* renamed from: d */
    public static void m127590d(Context context) {
        try {
            String str = m127591e(context) + f121195c;
            File file = new File(str);
            if (file.exists()) {
                C31588g.m127560a("delete " + str + " result:" + file.delete());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    private static String m127591e(Context context) {
        return context.getFilesDir().getParent() + f121193a;
    }

    /* renamed from: a */
    public static byte[] m127586a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            return C31583b.m127545a(inputStream);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m127589c(Context context) {
        try {
            C31583b.m127543a(new File(m127583a(context)));
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static DexClassLoader m127582a(Context context, String str) {
        try {
            String str2 = m127591e(context) + "optdex";
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            DexClassLoader dexClassLoader = new DexClassLoader(str, str2, null, context.getClassLoader());
            f121197e = dexClassLoader;
            return dexClassLoader;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m127588b(Context context, byte[] bArr) throws Throwable {
        try {
            File file = new File(m127591e(context));
            if (!file.exists()) {
                file.mkdirs();
            }
            String strM127583a = m127583a(context);
            File file2 = new File(strM127583a);
            if (file2.exists()) {
                file2.delete();
            }
            file2.createNewFile();
            C31583b.m127544a(bArr, strM127583a);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m127585a(Context context, byte[] bArr) throws Throwable {
        try {
            int length = bArr.length - 16;
            int i11 = (length >> 2) << 2;
            byte[] bArr2 = new byte[i11];
            byte[] bArr3 = new byte[length];
            for (int i12 = 0; i12 < i11; i12++) {
                bArr2[i12] = bArr[i12 + 16];
            }
            for (int i13 = 0; i13 < length; i13++) {
                bArr3[i13] = bArr[i13 + 16];
            }
            byte[] bArrM127610a = C31594m.m127610a(bArr2);
            for (int i14 = 0; i14 < i11; i14++) {
                bArr3[i14] = bArrM127610a[i14];
            }
            File file = new File(m127591e(context));
            if (!file.exists()) {
                file.mkdirs();
            }
            String strM127583a = m127583a(context);
            File file2 = new File(strM127583a);
            if (file2.exists()) {
                file2.delete();
            }
            file2.createNewFile();
            C31583b.m127544a(bArr3, strM127583a);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static String m127584a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            byte[] bArr2 = new byte[15];
            for (int i11 = 0; i11 < 15; i11++) {
                bArr2[i11] = bArr[i11];
            }
            return new String(bArr2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
