package com.umeng.message.proguard;

import android.app.AppOpsManager;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.message.PushAgent;
import com.umeng.message.common.UPLog;
import com.umeng.p465ut.device.UTDevice;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.p721io.encoding.Base64;
import mt.C37811a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.v4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31268v4 {

    /* renamed from: a */
    public static String f120299a;

    /* renamed from: b */
    public static String f120300b;

    /* renamed from: c */
    public static String f120301c;

    /* renamed from: d */
    public static String f120302d;

    /* renamed from: e */
    public static Boolean f120303e;

    /* renamed from: f */
    public static Boolean f120304f;

    /* renamed from: g */
    public static String f120305g;

    /* renamed from: a */
    public static String m126848a(Application application) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        String str2 = "";
        try {
            if (TextUtils.isEmpty(f120299a)) {
                String imeiNew = DeviceConfig.getImeiNew(application);
                f120299a = imeiNew;
                if (TextUtils.isEmpty(imeiNew)) {
                    String androidId = DeviceConfig.getAndroidId(application);
                    f120299a = androidId;
                    if (TextUtils.isEmpty(androidId)) {
                        String serial = DeviceConfig.getSerial();
                        f120299a = serial;
                        if (TextUtils.isEmpty(serial)) {
                            f120299a = "";
                        }
                        str = f120299a;
                    } else {
                        str = f120299a;
                    }
                } else {
                    str = f120299a;
                }
            } else {
                str = f120299a;
            }
        } catch (Exception e11) {
            e = e11;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            String messageAppkey = PushAgent.getInstance(application).getMessageAppkey();
            if (messageAppkey == null || messageAppkey.length() < 16) {
                return str;
            }
            byte[] bArrM126642a = C30997a5.m126642a(new String(new byte[]{98, InterfaceC3877j.a.f7858t0, 49, 108, 100, 87, ISO7816.SW1_63, 117, 90, 106, 107, 118, 84, 50, 48, 114, 84, 68, 103, InterfaceC3877j.a.f7866x0, 77, 119, Base64.f133528k, Base64.f133528k}));
            String strSubstring = messageAppkey.substring(0, 16);
            if (!TextUtils.isEmpty(strSubstring) && bArrM126642a != null && !TextUtils.isEmpty(str)) {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, new SecretKeySpec(strSubstring.getBytes(), C37811a.f139583c), new IvParameterSpec(bArrM126642a));
                return new String(C30997a5.m126643a(cipher.doFinal(str.getBytes())));
            }
            return "";
        } catch (Exception e12) {
            e = e12;
            str2 = str;
            UPLog.m126625e("DeviceConfig", e);
            return str2;
        }
    }

    /* renamed from: b */
    public static String m126852b(Application application) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String imeiNew;
        String str = "";
        try {
            imeiNew = DeviceConfig.getImeiNew(application);
        } catch (Exception e11) {
            e = e11;
        }
        try {
            if (TextUtils.isEmpty(imeiNew)) {
                return "";
            }
            String messageAppkey = PushAgent.getInstance(application).getMessageAppkey();
            if (messageAppkey == null || messageAppkey.length() < 16) {
                return imeiNew;
            }
            byte[] bArrM126642a = C30997a5.m126642a(new String(new byte[]{98, InterfaceC3877j.a.f7858t0, 49, 108, 100, 87, ISO7816.SW1_63, 117, 90, 106, 107, 118, 84, 50, 48, 114, 84, 68, 103, InterfaceC3877j.a.f7866x0, 77, 119, Base64.f133528k, Base64.f133528k}));
            String strSubstring = messageAppkey.substring(0, 16);
            if (!TextUtils.isEmpty(strSubstring) && bArrM126642a != null && !TextUtils.isEmpty(imeiNew)) {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, new SecretKeySpec(strSubstring.getBytes(), C37811a.f139583c), new IvParameterSpec(bArrM126642a));
                return new String(C30997a5.m126643a(cipher.doFinal(imeiNew.getBytes())));
            }
            return "";
        } catch (Exception e12) {
            e = e12;
            str = imeiNew;
            UPLog.m126625e("DeviceConfig", e);
            return str;
        }
    }

    /* renamed from: d */
    public static String[] m126854d(Application application) {
        String[] strArr = new String[2];
        try {
            Locale localeM126853c = m126853c(application);
            strArr[0] = localeM126853c.getCountry();
            strArr[1] = localeM126853c.getLanguage();
            if (TextUtils.isEmpty(strArr[0])) {
                strArr[0] = "Unknown";
            }
            if (TextUtils.isEmpty(strArr[1])) {
                strArr[1] = "Unknown";
            }
            return strArr;
        } catch (Exception e11) {
            UPLog.m126625e("DeviceConfig", e11);
            return strArr;
        }
    }

    /* renamed from: c */
    public static Locale m126853c(Application application) {
        Locale locale;
        try {
            Configuration configuration = new Configuration();
            Settings.System.getConfiguration(application.getContentResolver(), configuration);
            locale = configuration.locale;
        } catch (Exception e11) {
            UPLog.m126625e("DeviceConfig", e11);
            locale = null;
        }
        return locale == null ? Locale.getDefault() : locale;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:3:0x0005, B:23:0x005b, B:22:0x0057, B:15:0x004a, B:10:0x0036, B:12:0x003d, B:7:0x0029), top: B:27:0x0005, inners: #1, #2 }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m126856f(Application application) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i11;
        int i12;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) application.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            if ((application.getApplicationInfo().flags & 8192) == 0) {
                try {
                    Field declaredField = DisplayMetrics.class.getDeclaredField("noncompatWidthPixels");
                    declaredField.setAccessible(true);
                    i11 = declaredField.getInt(displayMetrics);
                } catch (Exception e11) {
                    UPLog.m126625e("DeviceConfig", e11);
                    i11 = -1;
                }
                try {
                    Field declaredField2 = DisplayMetrics.class.getDeclaredField("noncompatHeightPixels");
                    declaredField2.setAccessible(true);
                    i12 = declaredField2.getInt(displayMetrics);
                } catch (Exception e12) {
                    UPLog.m126625e("DeviceConfig", e12);
                }
                if (i11 != -1 || i12 == -1) {
                    i11 = displayMetrics.widthPixels;
                    i12 = displayMetrics.heightPixels;
                }
                return i11 + "*" + i12;
            }
            i11 = -1;
            i12 = -1;
            if (i11 != -1) {
                i11 = displayMetrics.widthPixels;
                i12 = displayMetrics.heightPixels;
            }
            return i11 + "*" + i12;
        } catch (Exception e13) {
            UPLog.m126625e("DeviceConfig", e13);
            return "Unknown";
        }
    }

    /* renamed from: e */
    public static String m126855e(Application application) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        int iM126846a = m126846a((Context) application);
        if (iM126846a == 0) {
            return Boolean.toString(false);
        }
        if (iM126846a == 1) {
            return Boolean.toString(true);
        }
        return "unknown";
    }

    /* renamed from: g */
    public static String m126857g(Application application) {
        try {
            return UTDevice.getUtdid(application);
        } catch (Throwable th2) {
            UPLog.m126626e("DeviceConfig", "utdid failed! " + th2.getMessage());
            return "";
        }
    }

    /* renamed from: h */
    public static boolean m126858h(Application application) {
        if (AbstractC31273v9.m126868b()) {
            UPLog.m126627i("DeviceConfig", "silent mode disabled");
            return false;
        }
        try {
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            if (Build.VERSION.SDK_INT >= 26) {
                intent.putExtra("android.provider.extra.APP_PACKAGE", application.getPackageName());
                intent.putExtra("android.provider.extra.CHANNEL_ID", application.getApplicationInfo().uid);
            } else {
                intent.putExtra("app_package", application.getPackageName());
                intent.putExtra("app_uid", application.getApplicationInfo().uid);
            }
            intent.setFlags(268435456);
            application.startActivity(intent);
            return true;
        } catch (Throwable th2) {
            UPLog.m126625e("DeviceConfig", th2);
            try {
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts("package", application.getPackageName(), null));
                intent2.setFlags(268435456);
                application.startActivity(intent2);
                return true;
            } catch (Throwable th3) {
                UPLog.m126625e("DeviceConfig", th3);
                return false;
            }
        }
    }

    /* renamed from: b */
    public static String m126851b() {
        String str = f120305g;
        if (str != null) {
            return str;
        }
        if (!"vivo".equalsIgnoreCase(m126847a())) {
            f120305g = "";
            return "";
        }
        String strM126850a = m126850a("ro.vivo.os.build.display.id");
        f120305g = strM126850a;
        if (!TextUtils.isEmpty(strM126850a)) {
            return f120305g;
        }
        String strM126850a2 = m126850a("ro.iqoo.os.build.display.id");
        f120305g = strM126850a2;
        if (!TextUtils.isEmpty(strM126850a2)) {
            return f120305g;
        }
        f120305g = "";
        return "";
    }

    /* renamed from: a */
    public static String m126849a(Application application, String str) {
        try {
            String string = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128).metaData.getString(str);
            if (string != null) {
                return string.trim();
            }
        } catch (Exception e11) {
            UPLog.m126625e("DeviceConfig", e11);
        }
        UPLog.m126629w("DeviceConfig", "Could not read meta-data " + str + " from AndroidManifest.xml.");
        return null;
    }

    /* renamed from: a */
    public static int m126846a(Context context) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        if (AbstractC31273v9.m126868b()) {
            UPLog.m126627i("DeviceConfig", "silent mode disabled");
            return -1;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                return ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled() ? 1 : 0;
            } catch (Throwable th2) {
                UPLog.m126625e("DeviceConfig", th2);
                return -1;
            }
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i11 = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(appOpsManager);
            num.getClass();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i11), packageName)).intValue() == 0 ? 1 : 0;
        } catch (Exception e11) {
            UPLog.m126625e("DeviceConfig", e11);
            return -1;
        }
    }

    /* renamed from: a */
    public static String m126847a() {
        if (TextUtils.isEmpty(f120301c)) {
            String str = Build.BRAND;
            f120301c = str;
            if (TextUtils.isEmpty(str)) {
                f120301c = Build.MANUFACTURER;
            }
        }
        return f120301c;
    }

    /* renamed from: a */
    public static String m126850a(String str) {
        try {
            Object[] objArr = {str};
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, objArr);
        } catch (Throwable unused) {
            return "";
        }
    }
}
