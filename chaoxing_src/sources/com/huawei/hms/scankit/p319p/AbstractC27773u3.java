package com.huawei.hms.scankit.p319p;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import java.util.LinkedHashMap;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
abstract class AbstractC27773u3 {

    /* renamed from: d */
    static String f104757d = "FORMAT_UNKNOWN";

    /* renamed from: e */
    static String f104758e = "OTHER";

    /* renamed from: f */
    static SparseArray<String> f104759f = new a();

    /* renamed from: g */
    static SparseArray<String> f104760g = new b();

    /* renamed from: a */
    Context f104761a;

    /* renamed from: b */
    LinkedHashMap<String, String> f104762b = new LinkedHashMap<>();

    /* renamed from: c */
    volatile long f104763c;

    /* renamed from: b */
    private void m112137b(Bundle bundle) throws PackageManager.NameNotFoundException {
        try {
            String packageName = this.f104761a.getPackageName();
            this.f104762b.put("package", packageName);
            if (bundle == null || !bundle.containsKey("appid")) {
                this.f104762b.put("appid", packageName);
            } else {
                this.f104762b.put("appid", bundle.getString("appid"));
            }
            PackageManager packageManager = this.f104761a.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 128);
            this.f104762b.put("appName", applicationInfo.loadLabel(packageManager).toString());
            this.f104762b.put("version", m112134a(applicationInfo.metaData));
            String strM112139d = m112139d();
            this.f104762b.put("hmscoreVersion", strM112139d);
            this.f104762b.put("isHMSCore", "unknown".equals(strM112139d) ? "0" : "1");
        } catch (PackageManager.NameNotFoundException unused) {
            C27718o4.m111792b("HaLog", "PackageManager.NameNotFoundException");
        } catch (Exception unused2) {
            C27718o4.m111792b("HaLog", "initValue Exception");
        }
        try {
            this.f104762b.put("sdkName", "scankit");
            this.f104762b.put("algopt", m112135b());
            this.f104762b.put("isFullSdk", "FULLSDK");
            this.f104762b.put(WiseOpenHianalyticsData.UNION_APP_VERSION, m112138c());
            if (C27588b4.f103914a) {
                this.f104762b.put("apkVersion", C27588b4.f103915b);
            } else {
                this.f104762b.put("apkVersion", "unknown");
            }
            this.f104762b.put("service", "com.huawei.hms.scankit");
            this.f104762b.put("operator", C27588b4.m111088b(this.f104761a));
            this.f104762b.put("networkType", C27588b4.m111085a(this.f104761a));
            this.f104762b.put(MLApplicationSetting.BundleKeyConstants.AppInfo.COUNTRY_CODE, C27588b4.m111086a(this.f104761a, false));
            this.f104762b.put("deviceType", C27588b4.m111089c());
            this.f104762b.put("emuiVersion", C27588b4.m111090d());
            this.f104762b.put("androidVersion", C27588b4.m111084a());
            this.f104762b.put("deviceCategory", C27588b4.m111087b());
        } catch (RuntimeException unused3) {
            C27718o4.m111792b("HaLog", "initValue RuntimeException");
        } catch (Exception unused4) {
            C27718o4.m111792b("HaLog", "initValue Exception");
        }
    }

    /* renamed from: f */
    private boolean m112141f() {
        return true;
    }

    /* renamed from: a */
    public boolean m112142a() {
        if (C27795w7.m112318c(this.f104761a)) {
            Log.i("HaLog", "allowLog: forbidLog ");
            return false;
        }
        Log.i("HaLog", "allowLog: allowLog ");
        try {
            if (!m112141f() && !m112140e()) {
                if (Settings.Secure.getInt(this.f104761a.getContentResolver(), "hw_app_analytics_state", 0) != 1) {
                    return false;
                }
            }
            return true;
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.u3$a */
    public class a extends SparseArray<String> {
        public a() {
            put(HmsScanBase.AZTEC_SCAN_TYPE, "AZTEC");
            put(HmsScanBase.CODABAR_SCAN_TYPE, "CODABAR");
            put(HmsScanBase.CODE39_SCAN_TYPE, "CODE39");
            put(HmsScanBase.CODE93_SCAN_TYPE, "CODE93");
            put(HmsScanBase.CODE128_SCAN_TYPE, "CODE128");
            put(HmsScanBase.DATAMATRIX_SCAN_TYPE, "DATAMATRIX");
            put(HmsScanBase.EAN8_SCAN_TYPE, "EAN8");
            put(HmsScanBase.EAN13_SCAN_TYPE, "EAN13");
            put(HmsScanBase.ITF14_SCAN_TYPE, "ITF14");
            put(HmsScanBase.PDF417_SCAN_TYPE, "PDF417");
            put(HmsScanBase.QRCODE_SCAN_TYPE, "QRCODE");
            put(HmsScanBase.UPCCODE_A_SCAN_TYPE, "UPCCODE_A");
            put(HmsScanBase.UPCCODE_E_SCAN_TYPE, "UPCCODE_E");
            put(HmsScanBase.FORMAT_UNKNOWN, AbstractC27773u3.f104757d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.u3$b */
    public class b extends SparseArray<String> {
        public b() {
            put(HmsScan.ARTICLE_NUMBER_FORM, "ARTICLE_NUMBER");
            put(HmsScan.EMAIL_CONTENT_FORM, "EMAIL_CONTENT");
            put(HmsScan.TEL_PHONE_NUMBER_FORM, "TEL_PHONE_NUMBER");
            put(HmsScan.PURE_TEXT_FORM, "PURE_TEXT");
            put(HmsScan.SMS_FORM, "SMS");
            put(HmsScan.URL_FORM, "URL");
            put(HmsScan.WIFI_CONNECT_INFO_FORM, "WIFI_CONNECT_INFO");
            put(HmsScan.EVENT_INFO_FORM, "EVENT_INFO");
            put(HmsScan.CONTACT_DETAIL_FORM, "CONTACT_DETAIL");
            put(HmsScan.DRIVER_INFO_FORM, "DRIVER_INFO");
            put(HmsScan.LOCATION_COORDINATE_FORM, "LOCATION_COORDINATE");
            put(HmsScan.ISBN_NUMBER_FORM, "ISBN_NUMBER");
            put(-1, AbstractC27773u3.f104758e);
        }
    }

    /* renamed from: c */
    private String m112138c() {
        try {
            return this.f104761a.getPackageManager().getPackageInfo(this.f104761a.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    /* renamed from: d */
    private String m112139d() {
        try {
            return this.f104761a.getPackageManager().getPackageInfo("com.huawei.hwid", 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    /* renamed from: e */
    private boolean m112140e() {
        try {
            String property = SystemPropUtils.getProperty(C40592d.f148095f, "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
            TelephonyManager telephonyManager = (TelephonyManager) this.f104761a.getApplicationContext().getSystemService("phone");
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (C27341e.f103034e.equalsIgnoreCase(property) && C27341e.f103034e.equalsIgnoreCase(networkCountryIso)) {
                if (C27341e.f103034e.equalsIgnoreCase(simCountryIso)) {
                    return true;
                }
            }
        } catch (RuntimeException | Exception unused) {
        }
        return false;
    }

    /* renamed from: g */
    public void m112143g() {
        String str;
        C27718o4.m111794d("HaLog", "update HiAnalyticsLogUtils.apk_mode " + C27588b4.f103914a + " HiAnalyticsLogUtils.apkVersion " + C27588b4.f103915b);
        if (!C27588b4.f103914a || (str = C27588b4.f103915b) == null) {
            return;
        }
        this.f104762b.put("apkVersion", str);
    }

    public AbstractC27773u3(Bundle bundle, Context context) throws PackageManager.NameNotFoundException {
        this.f104761a = context;
        m112137b(bundle);
    }

    /* renamed from: a */
    public static String m112133a(int i11) {
        return f104759f.get(i11, f104757d);
    }

    /* renamed from: a */
    private String m112134a(Bundle bundle) {
        String[] strArr = {"huawei_module_scankit_sdk_version", "com.huawei.hms.client.service.name:scan", "com.huawei.hms.client.service.name:scanplus", "com.huawei.hms.client.service.name:scankit"};
        if (bundle != null) {
            for (int i11 = 0; i11 < 4; i11++) {
                String str = strArr[i11];
                if (bundle.getString(str) != null) {
                    return bundle.getString(str);
                }
            }
            return "scankit:1.0.2.300";
        }
        return "scankit:1.0.2.300";
    }

    /* renamed from: b */
    private String m112135b() {
        if (Build.VERSION.SDK_INT == 24) {
            return "full-noso";
        }
        return "full";
    }

    /* renamed from: b */
    public static String m112136b(int i11) {
        return f104760g.get(i11, f104758e);
    }
}
