package com.chaoxing.android.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.Nullable;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class HeaderLog extends Log {
    public final C6321a appInfo;
    public final C6322b deviceInfo;
    public final String key;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.log.HeaderLog$a */
    public static class C6321a {

        /* renamed from: a */
        public final String f19457a;

        /* renamed from: b */
        public final String f19458b;

        /* renamed from: c */
        public final int f19459c;

        /* renamed from: d */
        public final String f19460d;

        /* renamed from: e */
        public final String f19461e;

        public C6321a(Context context) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo;
            String str;
            String str2;
            this.f19457a = context.getPackageName();
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e11) {
                e11.printStackTrace();
                packageInfo = null;
            }
            if (packageInfo != null) {
                str = packageInfo.versionName;
            } else {
                str = null;
            }
            this.f19458b = str;
            this.f19459c = packageInfo != null ? packageInfo.versionCode : 0;
            if (packageInfo != null) {
                str2 = new SimpleDateFormat("yyyyMMddHH:mm:ss.SSS", Locale.US).format(Long.valueOf(packageInfo.firstInstallTime));
            } else {
                str2 = null;
            }
            this.f19460d = str2;
            this.f19461e = packageInfo != null ? new SimpleDateFormat("yyyyMMddHH:mm:ss.SSS", Locale.US).format(Long.valueOf(packageInfo.lastUpdateTime)) : null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.log.HeaderLog$b */
    public static class C6322b {

        /* renamed from: a */
        public final String f19462a = Build.BRAND;

        /* renamed from: b */
        public final String f19463b = Build.MODEL;

        /* renamed from: c */
        public final String f19464c = Build.VERSION.RELEASE;

        /* renamed from: d */
        public final int f19465d = Build.VERSION.SDK_INT;

        /* renamed from: e */
        public final String f19466e;

        /* renamed from: f */
        public final String f19467f;

        /* renamed from: g */
        public final String f19468g;

        public C6322b(String str) {
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb2 = new StringBuilder();
            if (strArr != null) {
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    sb2.append(strArr[i11]);
                    if (i11 < strArr.length - 1) {
                        sb2.append(", ");
                    }
                }
            }
            this.f19466e = sb2.toString();
            this.f19467f = Build.HARDWARE;
            this.f19468g = str;
        }
    }

    @Override // com.chaoxing.android.log.Log
    @Nullable
    public String string() {
        return "version: 2.1\napplicationId: " + this.appInfo.f19457a + "\napplicationInformation: version: " + this.appInfo.f19458b + "/versionCode: " + this.appInfo.f19459c + "/firstInstallTime: " + this.appInfo.f19460d + "/lastUpdateTime: " + this.appInfo.f19461e + "\ndeviceInformation: brand: " + this.deviceInfo.f19462a + "/model: " + this.deviceInfo.f19463b + "/version: " + this.deviceInfo.f19464c + "/sdk: " + this.deviceInfo.f19465d + "/abis: " + this.deviceInfo.f19466e + "/hardware: " + this.deviceInfo.f19467f + "/deviceId: " + this.deviceInfo.f19468g + "\nkey: " + this.key;
    }

    public HeaderLog(Context context, String str, String str2) {
        this.appInfo = new C6321a(context);
        this.deviceInfo = new C6322b(str);
        this.key = str2;
    }
}
