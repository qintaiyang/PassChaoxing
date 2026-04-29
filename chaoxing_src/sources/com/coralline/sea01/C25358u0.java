package com.coralline.sea01;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.huawei.hms.common.PackageConstants;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p1096xr.C41468i;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25358u0 {

    /* renamed from: a */
    public static InterfaceC25352s0 f96520a;

    /* renamed from: a */
    public static C25350r1 m103655a(Context context) throws IOException {
        ServiceConnectionC25362v1 serviceConnectionC25362v1 = new ServiceConnectionC25362v1();
        serviceConnectionC25362v1.f96524b = context;
        if (!serviceConnectionC25362v1.m103661a(context)) {
            throw new IOException("Service not found or advertisingId not available");
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "oaid_limit_state");
            String string2 = Settings.Global.getString(context.getContentResolver(), C41468i.f150785a);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                boolean z11 = Boolean.parseBoolean(string);
                C25350r1 c25350r1 = new C25350r1();
                c25350r1.f96480b = z11;
                c25350r1.f96479a = string2;
                Log.i("AdvertisingIdPlatform", "getAdvertisingIdInfo cache isLimit=" + z11 + "id " + string2);
                return c25350r1;
            }
        } catch (Throwable th2) {
            Log.e("AdvertisingIdPlatform", "getAdvertisingIdInfo cache error=" + th2);
        }
        try {
            try {
                Log.i("AdvertisingIdPlatform", "bindService start");
                Intent intent = new Intent();
                intent.setAction("com.hihonor.id.HnOaIdService");
                intent.setPackage("com.hihonor.id");
                context.bindService(intent, serviceConnectionC25362v1, 1);
                serviceConnectionC25362v1.f96527e.await(C23470c.f86893b, TimeUnit.MILLISECONDS);
                serviceConnectionC25362v1.m103660a();
                return serviceConnectionC25362v1.f96523a;
            } catch (Exception e11) {
                Log.e("AdvertisingIdPlatform", "getAdvertisingIdInfo error=" + e11.getMessage());
                serviceConnectionC25362v1.m103660a();
                return null;
            }
        } catch (Throwable th3) {
            serviceConnectionC25362v1.m103660a();
            throw th3;
        }
    }

    /* renamed from: a */
    public static String m103656a(String str, String str2) throws ClassNotFoundException {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e11) {
            e11.toString();
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* renamed from: b */
    public static String m103658b(Context context) {
        if (!m103657a(context, "com.huawei.hwid")) {
            if (m103657a(context, PackageConstants.SERVICES_PACKAGE_ALL_SCENE)) {
                return PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
            }
            if (m103657a(context, "com.huawei.hwid.tv")) {
                return "com.huawei.hwid.tv";
            }
        }
        return "com.huawei.hwid";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029 A[ORIG_RETURN, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m103657a(Context context, String str) throws PackageManager.NameNotFoundException {
        String str2;
        PackageInfo packageInfo = null;
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageInfo = packageManager.getPackageInfo(str, 128);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                str2 = "getPackageInfo NameNotFoundException";
                Log.w("ApkUtil", str2);
                if (packageInfo != null) {
                }
            } catch (Exception unused2) {
                str2 = "getPackageInfo Exception";
                Log.w("ApkUtil", str2);
                if (packageInfo != null) {
                }
            }
        }
        return packageInfo != null;
    }
}
