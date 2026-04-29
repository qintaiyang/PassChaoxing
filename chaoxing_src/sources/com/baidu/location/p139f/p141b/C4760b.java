package com.baidu.location.p139f.p141b;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.lang.reflect.Method;

/* renamed from: com.baidu.location.f.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4760b implements InterfaceC4759a {
    /* renamed from: a */
    public static int m13593a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    /* renamed from: a */
    public static String m13594a(Context context) {
        String strM13596b = m13596b(context);
        if (strM13596b == null) {
            return null;
        }
        return strM13596b + "/baidu/tempdata";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m13596b(Context context) {
        String path;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            path = Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory().getPath() : null;
        }
        if (path == null && Build.VERSION.SDK_INT > 28 && context != null) {
            try {
                path = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
            } catch (Exception unused) {
                path = null;
            }
        }
        if (path != null) {
            try {
                File file = new File(path + "/baidu/tempdata");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return null;
            }
        }
        return path;
    }

    /* renamed from: a */
    public static boolean m13595a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable th2) {
            if (!InterfaceC4759a.f11468c) {
                return false;
            }
            th2.printStackTrace();
            return false;
        }
    }
}
