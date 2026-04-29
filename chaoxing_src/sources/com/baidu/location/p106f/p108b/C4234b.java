package com.baidu.location.p106f.p108b;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.lang.reflect.Method;

/* renamed from: com.baidu.location.f.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4234b implements InterfaceC4233a {
    /* renamed from: a */
    public static int m10312a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    /* renamed from: a */
    public static String m10313a(Context context) {
        String strM10315b = m10315b(context);
        if (strM10315b == null) {
            return null;
        }
        return strM10315b + "/baidu/tempdata";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m10315b(Context context) {
        String path;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
            } catch (Exception e10) {
                e10.printStackTrace();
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
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return path;
    }

    /* renamed from: a */
    public static boolean m10314a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable th) {
            if (!InterfaceC4233a.f9741c) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }
}
