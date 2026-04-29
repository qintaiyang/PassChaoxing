package com.umeng.message.proguard;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.message.common.UPLog;
import com.umeng.p465ut.device.UTDevice;
import java.io.Closeable;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.v9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31273v9 {

    /* renamed from: b */
    public static String f120307b;

    /* renamed from: c */
    public static Boolean f120308c;

    /* renamed from: d */
    public static Boolean f120309d;

    /* renamed from: a */
    public static final AtomicInteger f120306a = new AtomicInteger(1);

    /* renamed from: e */
    public static boolean f120310e = true;

    /* renamed from: f */
    public static boolean f120311f = true;

    /* renamed from: g */
    public static boolean f120312g = false;

    /* renamed from: a */
    public static void m126865a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static String m126867b(Context context) {
        if (!TextUtils.isEmpty(f120307b)) {
            return f120307b;
        }
        try {
        } catch (Throwable th2) {
            UPLog.m126625e("Helper", th2);
        }
        String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : null;
        if (TextUtils.isEmpty(processName)) {
            processName = UMFrUtils.getCurrentProcessName(context);
        }
        f120307b = processName;
        return processName;
    }

    /* renamed from: a */
    public static String m126863a(Context context, String str) {
        String str2 = context.getCacheDir() + "/umeng_push_inapp/";
        if (str == null) {
            return str2;
        }
        return str2 + str + "/";
    }

    /* renamed from: c */
    public static boolean m126869c(Context context) {
        Boolean bool = f120308c;
        if (bool != null) {
            return bool.booleanValue();
        }
        String packageName = context.getPackageName();
        boolean z11 = !TextUtils.isEmpty(packageName) && TextUtils.equals(m126867b(context), packageName);
        f120308c = Boolean.valueOf(z11);
        return z11;
    }

    /* renamed from: a */
    public static int m126860a() {
        return View.generateViewId();
    }

    /* renamed from: a */
    public static void m126864a(Context context, String str, long j11) {
        try {
            Class[] clsArr = {Context.class, String.class, Long.TYPE};
            Object[] objArr = {context, str, Long.valueOf(j11)};
            Method declaredMethod = UTDevice.class.getDeclaredMethod("resetDid", clsArr);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (Throwable th2) {
            UPLog.m126625e("Helper", th2);
        }
    }

    /* renamed from: b */
    public static boolean m126868b() {
        Boolean bool = f120309d;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = null;
        try {
            Method declaredMethod = UMConfigure.class.getDeclaredMethod("isSilentMode", null);
            declaredMethod.setAccessible(true);
            bool2 = (Boolean) declaredMethod.invoke(null, null);
        } catch (Throwable unused) {
        }
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        f120309d = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }

    /* renamed from: a */
    public static boolean m126866a(long j11) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        int i12 = calendar.get(6);
        calendar.setTimeInMillis(j11);
        return i12 == calendar.get(6) && i11 == calendar.get(1);
    }

    /* renamed from: a */
    public static File m126862a(Context context) {
        File file = new File(context.getCacheDir(), "umeng_push");
        if (!file.exists()) {
            file.mkdirs();
            return file;
        }
        if (!file.isDirectory()) {
            file.delete();
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: a */
    public static Bitmap m126861a(File file, int i11, int i12) {
        try {
            if (i12 != 0 && i11 != 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                NBSBitmapFactoryInstrumentation.decodeFile(file.getPath(), options);
                float f11 = i11 >= i12 ? options.outWidth / i11 : options.outHeight / i12;
                if (f11 < 1.0f) {
                    f11 = 1.0f;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = (int) f11;
                return NBSBitmapFactoryInstrumentation.decodeFile(file.getPath(), options);
            }
            return NBSBitmapFactoryInstrumentation.decodeFile(file.getPath(), null);
        } catch (Throwable unused) {
            return null;
        }
    }
}
