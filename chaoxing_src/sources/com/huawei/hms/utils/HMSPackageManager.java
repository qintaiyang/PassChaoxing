package com.huawei.hms.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidException;
import android.util.Pair;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.HmsCheckedState;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.device.C27310a;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HMSPackageManager {

    /* renamed from: o */
    private static HMSPackageManager f105121o;

    /* renamed from: p */
    private static final Object f105122p = new Object();

    /* renamed from: q */
    private static final Object f105123q = new Object();

    /* renamed from: r */
    private static final Object f105124r = new Object();

    /* renamed from: s */
    private static final Map<String, String> f105125s;

    /* renamed from: a */
    private final Context f105126a;

    /* renamed from: b */
    private final PackageManagerHelper f105127b;

    /* renamed from: c */
    private String f105128c;

    /* renamed from: d */
    private String f105129d;

    /* renamed from: e */
    private int f105130e;

    /* renamed from: f */
    private String f105131f;

    /* renamed from: g */
    private String f105132g;

    /* renamed from: h */
    private String f105133h;

    /* renamed from: i */
    private String f105134i;

    /* renamed from: j */
    private int f105135j;

    /* renamed from: k */
    private int f105136k;

    /* renamed from: l */
    private long f105137l;

    /* renamed from: m */
    private boolean f105138m;

    /* renamed from: n */
    private int f105139n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PackagePriorityInfo implements Comparable<PackagePriorityInfo> {

        /* renamed from: a */
        private String f105140a;

        /* renamed from: b */
        private String f105141b;

        /* renamed from: c */
        private String f105142c;

        /* renamed from: d */
        private String f105143d;

        /* renamed from: e */
        private String f105144e;

        /* renamed from: f */
        private Long f105145f;

        @Override // java.lang.Comparable
        public int compareTo(PackagePriorityInfo packagePriorityInfo) {
            return TextUtils.equals(this.f105144e, packagePriorityInfo.f105144e) ? this.f105145f.compareTo(packagePriorityInfo.f105145f) : this.f105144e.compareTo(packagePriorityInfo.f105144e);
        }

        public PackagePriorityInfo(String str, String str2, String str3, String str4, String str5, long j11) {
            this.f105140a = str;
            this.f105141b = str2;
            this.f105142c = str3;
            this.f105143d = str4;
            this.f105144e = str5;
            this.f105145f = Long.valueOf(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.utils.HMSPackageManager$a */
    public class C27859a implements Comparator<ResolveInfo> {
        public C27859a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
            String str = resolveInfo.serviceInfo.applicationInfo.packageName;
            String str2 = resolveInfo2.serviceInfo.applicationInfo.packageName;
            if (HMSPackageManager.f105125s.containsKey(str) && HMSPackageManager.f105125s.containsKey(str2)) {
                return str.compareTo(str2);
            }
            if (HMSPackageManager.f105125s.containsKey(str)) {
                return -1;
            }
            return HMSPackageManager.f105125s.containsKey(str2) ? 1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.utils.HMSPackageManager$b */
    public class RunnableC27860b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27860b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HMSLog.m112536i("HMSPackageManager", "enter asyncOnceCheckMDMState");
            try {
                List<ResolveInfo> listQueryIntentServices = HMSPackageManager.this.f105126a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
                if (listQueryIntentServices != null && listQueryIntentServices.size() != 0) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        if ("com.huawei.hwid".equals(it.next().serviceInfo.applicationInfo.packageName)) {
                            HMSPackageManager.this.m112580d();
                        }
                    }
                    HMSLog.m112536i("HMSPackageManager", "quit asyncOnceCheckMDMState");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e11) {
                HMSLog.m112534e("HMSPackageManager", "asyncOnceCheckMDMState query hms action failed. " + e11.getMessage());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* renamed from: c */
    private boolean m112579c(String str, String str2) {
        return Objects.equals(str2, this.f105127b.getPackageSigningCertificate(str)) || Objects.equals(str2, this.f105127b.getPackageSignature(str));
    }

    /* renamed from: d */
    private Pair<String, String> m112581d(String str, String str2) {
        if (!f105125s.containsKey(str) || !PackageConstants.SERVICES_SIGNATURE_V3.equalsIgnoreCase(str2)) {
            return null;
        }
        this.f105139n = 3;
        return new Pair<>(str, str2);
    }

    /* renamed from: e */
    private void m112584e(String str) {
        if (SystemUtils.isHuawei() || SystemUtils.isSystemApp(this.f105126a, str) || Build.VERSION.SDK_INT < 28 || m112575b(str)) {
            AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
        }
    }

    static {
        HashMap map = new HashMap();
        f105125s = map;
        map.put("com.huawei.hwid", "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05");
        map.put("com.huawei.hwid.tv", "3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C");
    }

    /* renamed from: b */
    private boolean m112575b(String str) {
        return !"com.huawei.hwid".equals(str) || this.f105139n == 3;
    }

    /* renamed from: f */
    private void m112585f() {
        synchronized (f105123q) {
            this.f105128c = null;
            this.f105129d = null;
            this.f105130e = 0;
        }
    }

    /* renamed from: g */
    private Pair<String, String> m112586g() throws PackageManager.NameNotFoundException {
        try {
            List<ResolveInfo> listQueryIntentServices = this.f105126a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
            if (listQueryIntentServices == null || listQueryIntentServices.size() == 0) {
                HMSLog.m112534e("HMSPackageManager", "query hms action, resolveInfoList is null or empty.");
                return null;
            }
            m112570a(listQueryIntentServices);
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                String str = resolveInfo.serviceInfo.applicationInfo.packageName;
                String packageSigningCertificate = this.f105127b.getPackageSigningCertificate(str);
                String packageSignature = this.f105127b.getPackageSignature(str);
                Pair<String, String> pairM112581d = m112581d(str, packageSigningCertificate);
                if (pairM112581d != null) {
                    HMSLog.m112536i("HMSPackageManager", "signature V3 check success");
                    return pairM112581d;
                }
                Pair<String, String> pairM112564a = m112564a(resolveInfo.serviceInfo.metaData, str, packageSigningCertificate, packageSignature);
                if (pairM112564a != null) {
                    HMSLog.m112536i("HMSPackageManager", "DSS signature check success");
                    return pairM112564a;
                }
                Pair<String, String> pairM112565a = m112565a(str, packageSignature);
                if (pairM112565a != null) {
                    HMSLog.m112536i("HMSPackageManager", "signature V2 check success");
                    return pairM112565a;
                }
            }
            return null;
        } catch (Exception e11) {
            HMSLog.m112534e("HMSPackageManager", "getHmsPackageName query hms action failed. " + e11.getMessage());
            return null;
        }
    }

    public static HMSPackageManager getInstance(Context context) {
        synchronized (f105122p) {
            try {
                if (f105121o == null && context != null) {
                    if (context.getApplicationContext() != null) {
                        f105121o = new HMSPackageManager(context.getApplicationContext());
                    } else {
                        f105121o = new HMSPackageManager(context);
                    }
                    f105121o.m112590k();
                    f105121o.m112574b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105121o;
    }

    /* renamed from: i */
    private ArrayList<PackagePriorityInfo> m112588i() throws PackageManager.NameNotFoundException {
        try {
            List<ResolveInfo> listQueryIntentServices = this.f105126a.getPackageManager().queryIntentServices(new Intent(PackageConstants.GENERAL_SERVICES_ACTION), 128);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                HMSLog.m112534e("HMSPackageManager", "query aglite action, resolveInfoList is null or empty");
                return null;
            }
            ArrayList<PackagePriorityInfo> arrayList = new ArrayList<>();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                String str = resolveInfo.serviceInfo.applicationInfo.packageName;
                long packageFirstInstallTime = this.f105127b.getPackageFirstInstallTime(str);
                Bundle bundle = resolveInfo.serviceInfo.metaData;
                if (bundle == null) {
                    HMSLog.m112534e("HMSPackageManager", "package " + str + " get metaData is null");
                } else {
                    String strM112567a = m112567a(bundle, "hms_app_checker_config");
                    String strM112568a = m112568a(strM112567a);
                    if (TextUtils.isEmpty(strM112568a)) {
                        HMSLog.m112536i("HMSPackageManager", "get priority fail. hmsCheckerCfg: " + strM112567a);
                    } else {
                        String strM112567a2 = m112567a(bundle, "hms_app_signer_v2");
                        if (TextUtils.isEmpty(strM112567a2)) {
                            HMSLog.m112536i("HMSPackageManager", "get signerV2 fail.");
                        } else {
                            String strM112567a3 = m112567a(bundle, "hms_app_cert_chain");
                            if (TextUtils.isEmpty(strM112567a3)) {
                                HMSLog.m112536i("HMSPackageManager", "get certChain fail.");
                            } else {
                                HMSLog.m112536i("HMSPackageManager", "add: " + str + ", " + strM112567a + ", " + packageFirstInstallTime);
                                arrayList.add(new PackagePriorityInfo(str, strM112567a, strM112567a2, strM112567a3, strM112568a, packageFirstInstallTime));
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList);
            return arrayList;
        } catch (Exception e11) {
            HMSLog.m112534e("HMSPackageManager", "query aglite action failed. " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: j */
    private void m112589j() {
        synchronized (f105123q) {
            try {
                Pair<String, String> pairM112586g = m112586g();
                if (pairM112586g == null) {
                    HMSLog.m112534e("HMSPackageManager", "<initHmsPackageInfo> Failed to find HMS apk");
                    m112585f();
                    return;
                }
                String str = (String) pairM112586g.first;
                this.f105128c = str;
                this.f105129d = (String) pairM112586g.second;
                this.f105130e = this.f105127b.getPackageVersionCode(str);
                HMSLog.m112536i("HMSPackageManager", "<initHmsPackageInfo> Succeed to find HMS apk: " + this.f105128c + " version: " + this.f105130e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    private void m112590k() {
        synchronized (f105123q) {
            try {
                Pair<String, String> pairM112587h = m112587h();
                if (pairM112587h == null) {
                    HMSLog.m112534e("HMSPackageManager", "<initHmsPackageInfoForMultiService> Failed to find HMS apk");
                    m112583e();
                    AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
                    return;
                }
                this.f105131f = (String) pairM112587h.first;
                this.f105132g = (String) pairM112587h.second;
                this.f105135j = this.f105127b.getPackageVersionCode(getHMSPackageNameForMultiService());
                m112584e(this.f105131f);
                HMSLog.m112536i("HMSPackageManager", "<initHmsPackageInfoForMultiService> Succeed to find HMS apk: " + this.f105131f + " version: " + this.f105135j);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    private boolean m112591l() {
        Bundle bundle;
        PackageManager packageManager = this.f105126a.getPackageManager();
        if (packageManager == null) {
            HMSLog.m112534e("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
            return true;
        }
        try {
        } catch (AndroidException unused) {
            HMSLog.m112534e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
        } catch (RuntimeException e11) {
            HMSLog.m112535e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.", e11);
        }
        if (TextUtils.isEmpty(this.f105133h) || (!this.f105133h.equals(PackageConstants.GENERAL_SERVICES_ACTION) && !this.f105133h.equals(PackageConstants.INTERNAL_SERVICES_ACTION))) {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(getHMSPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.kit.api_level:hmscore") && (getHmsVersionCode() >= 50000000 || getHmsVersionCode() <= 19999999)) {
                HMSLog.m112536i("HMSPackageManager", "MinApkVersion is disabled.");
                return false;
            }
            return true;
        }
        HMSLog.m112536i("HMSPackageManager", "action = " + this.f105133h + " exist");
        return false;
    }

    public String getHMSFingerprint() {
        String str = this.f105129d;
        return str == null ? "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05" : str;
    }

    public String getHMSPackageName() {
        HMSLog.m112536i("HMSPackageManager", "Enter getHMSPackageName");
        refresh();
        String str = this.f105128c;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f105127b.getPackageStates(str))) {
                HMSLog.m112536i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                m112589j();
            }
            String str2 = this.f105128c;
            if (str2 != null) {
                return str2;
            }
        }
        HMSLog.m112536i("HMSPackageManager", "return default packageName: com.huawei.hwid");
        return "com.huawei.hwid";
    }

    public String getHMSPackageNameForMultiService() {
        HMSLog.m112536i("HMSPackageManager", "Enter getHMSPackageNameForMultiService");
        refreshForMultiService();
        String str = this.f105131f;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f105127b.getPackageStates(str))) {
                HMSLog.m112536i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                m112590k();
            }
            String str2 = this.f105131f;
            if (str2 != null) {
                return str2;
            }
        }
        HMSLog.m112536i("HMSPackageManager", "return default packageName: com.huawei.hwid");
        return "com.huawei.hwid";
    }

    public PackageManagerHelper.PackageStates getHMSPackageStates() {
        synchronized (f105122p) {
            try {
                refresh();
                PackageManagerHelper.PackageStates packageStates = this.f105127b.getPackageStates(this.f105128c);
                PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
                if (packageStates == packageStates2) {
                    m112585f();
                    return packageStates2;
                }
                if ("com.huawei.hwid".equals(this.f105128c) && m112580d() == 1) {
                    return PackageManagerHelper.PackageStates.SPOOF;
                }
                return (packageStates != PackageManagerHelper.PackageStates.ENABLED || m112579c(this.f105128c, this.f105129d)) ? packageStates : packageStates2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public PackageManagerHelper.PackageStates getHMSPackageStatesForMultiService() {
        synchronized (f105122p) {
            try {
                refreshForMultiService();
                PackageManagerHelper.PackageStates packageStates = this.f105127b.getPackageStates(this.f105131f);
                PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
                if (packageStates == packageStates2) {
                    m112583e();
                    return packageStates2;
                }
                if ("com.huawei.hwid".equals(this.f105131f) && m112580d() == 1) {
                    return PackageManagerHelper.PackageStates.SPOOF;
                }
                return (packageStates != PackageManagerHelper.PackageStates.ENABLED || m112579c(this.f105131f, this.f105132g)) ? packageStates : packageStates2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int getHmsMultiServiceVersion() {
        return this.f105127b.getPackageVersionCode(getHMSPackageNameForMultiService());
    }

    public int getHmsVersionCode() {
        return this.f105127b.getPackageVersionCode(getHMSPackageName());
    }

    public String getInnerServiceAction() {
        return PackageConstants.INTERNAL_SERVICES_ACTION;
    }

    public String getServiceAction() {
        return !TextUtils.isEmpty(this.f105133h) ? this.f105133h : "com.huawei.hms.core.aidlservice";
    }

    public boolean hmsVerHigherThan(int i11) throws PackageManager.NameNotFoundException {
        if (this.f105130e >= i11 || !m112591l()) {
            return true;
        }
        int packageVersionCode = this.f105127b.getPackageVersionCode(getHMSPackageName());
        this.f105130e = packageVersionCode;
        return packageVersionCode >= i11;
    }

    public boolean isUpdateHmsForThirdPartyDevice() {
        return "com.huawei.hwid".equals(this.f105131f) && AgHmsUpdateState.getInstance().isUpdateHms();
    }

    public boolean isUseOldCertificate() {
        return this.f105138m;
    }

    public void refresh() {
        if (TextUtils.isEmpty(this.f105128c) || TextUtils.isEmpty(this.f105129d)) {
            m112589j();
        }
        m112577c(this.f105128c);
    }

    public void refreshForMultiService() {
        if (TextUtils.isEmpty(this.f105131f) || TextUtils.isEmpty(this.f105132g)) {
            m112590k();
        }
        m112577c(this.f105131f);
    }

    public void setUseOldCertificate(boolean z11) {
        this.f105138m = z11;
    }

    private HMSPackageManager(Context context) {
        this.f105126a = context;
        this.f105127b = new PackageManagerHelper(context);
    }

    /* renamed from: a */
    private void m112570a(List<ResolveInfo> list) {
        if (list.size() <= 1) {
            return;
        }
        Collections.sort(list, new C27859a());
    }

    /* renamed from: b */
    private boolean m112576b(String str, String str2) {
        Map<String, String> map = f105125s;
        return map.containsKey(str) && map.get(str).equalsIgnoreCase(str2);
    }

    /* renamed from: c */
    private void m112577c(String str) {
        if ("com.huawei.hwid".equals(str) && AgHmsUpdateState.getInstance().isUpdateHms() && this.f105127b.getPackageVersionCode(str) >= AgHmsUpdateState.getInstance().getTargetVersionCode()) {
            AgHmsUpdateState.getInstance().resetUpdateState();
            HMSLog.m112536i("HMSPackageManager", "refresh update state for HMS V3");
        }
    }

    /* renamed from: h */
    private Pair<String, String> m112587h() throws PackageManager.NameNotFoundException {
        Pair<String, String> pairM112586g = m112586g();
        if (pairM112586g != null) {
            HMSLog.m112536i("HMSPackageManager", "aidlService pkgName: " + ((String) pairM112586g.first));
            this.f105133h = "com.huawei.hms.core.aidlservice";
            this.f105134i = null;
            return pairM112586g;
        }
        ArrayList<PackagePriorityInfo> arrayListM112588i = m112588i();
        if (arrayListM112588i == null) {
            HMSLog.m112534e("HMSPackageManager", "PackagePriorityInfo list is null");
            return null;
        }
        Iterator<PackagePriorityInfo> it = arrayListM112588i.iterator();
        while (it.hasNext()) {
            PackagePriorityInfo next = it.next();
            String str = next.f105140a;
            String str2 = next.f105141b;
            String str3 = next.f105142c;
            String str4 = next.f105143d;
            String packageSignature = this.f105127b.getPackageSignature(str);
            if (m112572a(str + "&" + packageSignature + "&" + str2, str3, str4)) {
                HMSLog.m112536i("HMSPackageManager", "result: " + str + ", " + str2 + ", " + next.f105145f);
                this.f105133h = PackageConstants.GENERAL_SERVICES_ACTION;
                m112582d(str2);
                return new Pair<>(str, packageSignature);
            }
        }
        return null;
    }

    public boolean isApkNeedUpdate(int i11) {
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.m112536i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", target version requirements: " + i11);
        if (hmsVersionCode < i11) {
            return true;
        }
        return false;
    }

    public boolean isApkUpdateNecessary(int i11) {
        if (isUpdateHmsForThirdPartyDevice()) {
            return true;
        }
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.m112536i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", minimum version requirements: " + i11);
        if (m112591l() && hmsVersionCode < i11) {
            return true;
        }
        return false;
    }

    public void resetMultiServiceState() {
        m112583e();
    }

    /* renamed from: a */
    private Pair<String, String> m112564a(Bundle bundle, String str, String str2, String str3) {
        String str4;
        if (bundle == null) {
            HMSLog.m112534e("HMSPackageManager", "DSS check: " + str + " for metadata is null");
            return null;
        }
        this.f105139n = 2;
        if (m112571a(bundle, str, str2)) {
            HMSLog.m112536i("HMSPackageManager", "support DSS V3 check");
            str3 = str2;
            str4 = "hms_app_signer_v3";
        } else {
            str4 = "hms_app_signer";
        }
        if (!bundle.containsKey(str4)) {
            HMSLog.m112534e("HMSPackageManager", "skip package " + str + " for no " + str4);
            return null;
        }
        if (!bundle.containsKey("hms_app_cert_chain")) {
            HMSLog.m112534e("HMSPackageManager", "skip package " + str + " for no cert chain");
            return null;
        }
        if (!m112572a(str + "&" + str3, bundle.getString(str4), bundle.getString("hms_app_cert_chain"))) {
            HMSLog.m112534e("HMSPackageManager", "checkSigner failed");
            return null;
        }
        if (str4.equals("hms_app_signer_v3")) {
            this.f105139n = 3;
        }
        return new Pair<>(str, str3);
    }

    /* renamed from: b */
    private void m112574b() {
        new Thread(new RunnableC27860b(), "Thread-asyncOnceCheckMDMState").start();
    }

    /* renamed from: d */
    private void m112582d(String str) {
        String strM112568a = m112568a(str);
        if (TextUtils.isEmpty(strM112568a)) {
            return;
        }
        this.f105134i = strM112568a.substring(9);
    }

    /* renamed from: e */
    private void m112583e() {
        synchronized (f105123q) {
            this.f105131f = null;
            this.f105132g = null;
            this.f105133h = null;
            this.f105134i = null;
            this.f105135j = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public int m112580d() {
        synchronized (f105124r) {
            try {
                HMSLog.m112536i("HMSPackageManager", "enter checkHmsIsSpoof");
                long packageFirstInstallTime = this.f105127b.getPackageFirstInstallTime("com.huawei.hwid");
                if (this.f105136k != 3 && this.f105137l == packageFirstInstallTime) {
                    HMSLog.m112536i("HMSPackageManager", "quit checkHmsIsSpoof cached state: " + m112566a(this.f105136k));
                    return this.f105136k;
                }
                this.f105136k = m112578c() ? 2 : 1;
                this.f105137l = this.f105127b.getPackageFirstInstallTime("com.huawei.hwid");
                HMSLog.m112536i("HMSPackageManager", "quit checkHmsIsSpoof state: " + m112566a(this.f105136k));
                return this.f105136k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    private boolean m112578c() {
        String hmsPath = ReadApkFileUtil.getHmsPath(this.f105126a);
        if (hmsPath == null) {
            HMSLog.m112536i("HMSPackageManager", "hmsPath is null!");
            return false;
        }
        if (!ReadApkFileUtil.isCertFound(hmsPath)) {
            HMSLog.m112536i("HMSPackageManager", "NO huawer.cer in HMS!");
            return false;
        }
        if (!ReadApkFileUtil.checkSignature()) {
            HMSLog.m112536i("HMSPackageManager", "checkSignature fail!");
            return false;
        }
        if (ReadApkFileUtil.verifyApkHash(hmsPath)) {
            return true;
        }
        HMSLog.m112536i("HMSPackageManager", "verifyApkHash fail!");
        return false;
    }

    /* renamed from: a */
    private Pair<String, String> m112565a(String str, String str2) {
        if (m112576b(str, str2)) {
            return new Pair<>(str, str2);
        }
        HMSLog.m112537w("HMSPackageManager", "check sign fail: " + str + "_" + str2);
        return null;
    }

    /* renamed from: a */
    private boolean m112571a(Bundle bundle, String str, String str2) {
        return bundle.containsKey("hms_app_signer_v3") && !m112576b(str, str2) && Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: a */
    private String m112567a(Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            HMSLog.m112534e("HMSPackageManager", "no " + str + " in metaData");
            return null;
        }
        return bundle.getString(str);
    }

    /* renamed from: a */
    private String m112568a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("priority=");
        if (iIndexOf == -1) {
            HMSLog.m112534e("HMSPackageManager", "get indexOfIdentifier -1");
            return null;
        }
        int iIndexOf2 = str.indexOf(",", iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        return str.substring(iIndexOf, iIndexOf2);
    }

    /* renamed from: a */
    private boolean m112572a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            List<X509Certificate> listM109785b = C27310a.m109785b(str3);
            if (listM109785b.size() == 0) {
                HMSLog.m112534e("HMSPackageManager", "certChain is empty");
                return false;
            }
            if (!C27310a.m109782a(C27310a.m109775a(this.f105126a), listM109785b)) {
                HMSLog.m112534e("HMSPackageManager", "failed to verify cert chain");
                return false;
            }
            X509Certificate x509Certificate = listM109785b.get(listM109785b.size() - 1);
            if (!C27310a.m109780a(x509Certificate, "Huawei CBG HMS")) {
                HMSLog.m112534e("HMSPackageManager", "CN is invalid");
                return false;
            }
            if (!C27310a.m109787b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                HMSLog.m112534e("HMSPackageManager", "OU is invalid");
                return false;
            }
            if (C27310a.m109781a(x509Certificate, str, str2)) {
                return true;
            }
            HMSLog.m112534e("HMSPackageManager", "signature is invalid: " + str);
            return false;
        }
        HMSLog.m112534e("HMSPackageManager", "args is invalid");
        return false;
    }

    /* renamed from: a */
    private static String m112566a(int i11) {
        if (i11 == 1) {
            return "SPOOFED";
        }
        if (i11 == 2) {
            return "SUCCESS";
        }
        if (i11 == 3) {
            return "UNCHECKED";
        }
        HMSLog.m112534e("HMSPackageManager", "invalid checkMDM state: " + i11);
        return "";
    }
}
