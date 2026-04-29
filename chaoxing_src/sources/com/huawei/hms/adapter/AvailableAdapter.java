package com.huawei.hms.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.p305ui.NotInstalledHmsAdapter;
import com.huawei.hms.adapter.p305ui.UpdateAdapter;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.note.AppSpoofResolution;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSBIInitializer;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.UIUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AvailableAdapter {

    /* renamed from: a */
    private final int f102559a;

    /* renamed from: b */
    private AvailableCallBack f102560b;

    /* renamed from: d */
    private SystemObserver f102562d = new C27242a();

    /* renamed from: c */
    private boolean f102561c = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AvailableCallBack {
        void onComplete(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.adapter.AvailableAdapter$a */
    public class C27242a implements SystemObserver {
        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onSolutionResult(Intent intent, String str) {
            return false;
        }

        public C27242a() {
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onNoticeResult(int i11) {
            AvailableCallBack availableCallBackM109434a = AvailableAdapter.this.m109434a();
            if (availableCallBackM109434a == null) {
                HMSLog.m112534e("AvailableAdapter", "onNoticeResult baseCallBack null");
                return true;
            }
            availableCallBackM109434a.onComplete(i11);
            return true;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemObserver
        public boolean onUpdateResult(int i11) {
            AvailableCallBack availableCallBackM109434a = AvailableAdapter.this.m109434a();
            if (availableCallBackM109434a == null) {
                HMSLog.m112534e("AvailableAdapter", "onUpdateResult baseCallBack null");
                return true;
            }
            availableCallBackM109434a.onComplete(i11);
            return true;
        }
    }

    public boolean isUserResolvableError(int i11) {
        return i11 == 1 || i11 == 2;
    }

    /* renamed from: a */
    private int m109433a(Context context) {
        if (HMSPackageManager.getInstance(context).isUseOldCertificate()) {
            HMSLog.m112534e("AvailableAdapter", "The CP uses the old certificate to terminate the connection.");
            return 13;
        }
        PackageManagerHelper.PackageStates hMSPackageStatesForMultiService = HMSPackageManager.getInstance(context).getHMSPackageStatesForMultiService();
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(hMSPackageStatesForMultiService)) {
            HMSLog.m112536i("AvailableAdapter", "HMS is not installed");
            return 1;
        }
        if (PackageManagerHelper.PackageStates.SPOOF.equals(hMSPackageStatesForMultiService)) {
            HMSLog.m112536i("AvailableAdapter", "HMS is spoofed");
            return 29;
        }
        if (!PackageManagerHelper.PackageStates.DISABLED.equals(hMSPackageStatesForMultiService)) {
            return 0;
        }
        HMSLog.m112536i("AvailableAdapter", "HMS is disabled");
        return 3;
    }

    public int checkHuaweiMobileServicesForUpdate(Context context) {
        Checker.checkNonNull(context, "context must not be null.");
        int iM109433a = m109433a(context);
        if (iM109433a != 0 || !HMSPackageManager.getInstance(context).isApkNeedUpdate(this.f102559a)) {
            return iM109433a;
        }
        HMSLog.m112536i("AvailableAdapter", "The current version does not meet the target version requirements");
        return 2;
    }

    public int isHuaweiMobileServicesAvailable(Context context) {
        Checker.checkNonNull(context, "context must not be null.");
        int iM109433a = m109433a(context);
        if (iM109433a != 0 || !HMSPackageManager.getInstance(context).isApkUpdateNecessary(this.f102559a)) {
            return iM109433a;
        }
        HMSLog.m112536i("AvailableAdapter", "The current version does not meet the minimum version requirements");
        return 2;
    }

    public boolean isUserNoticeError(int i11) {
        return i11 == 29;
    }

    public void setCalledBySolutionInstallHms(boolean z11) {
        this.f102561c = z11;
    }

    public void startNotice(Activity activity, AvailableCallBack availableCallBack) {
        if (activity == null || availableCallBack == null) {
            return;
        }
        if (UIUtil.isBackground(activity)) {
            HMSLog.m112536i("AvailableAdapter", "current app is in Background");
            availableCallBack.onComplete(28);
        } else {
            HMSLog.m112536i("AvailableAdapter", "startNotice");
            this.f102560b = availableCallBack;
            SystemManager.getSystemNotifier().registerObserver(this.f102562d);
            activity.startActivity(BridgeActivity.getIntentStartBridgeActivity(activity, AppSpoofResolution.class.getName()));
        }
    }

    public void startResolution(Activity activity, AvailableCallBack availableCallBack) {
        if (activity == null || availableCallBack == null) {
            return;
        }
        m109438b(activity);
        if (UIUtil.isBackground(activity)) {
            HMSLog.m112536i("AvailableAdapter", "current app is in Background");
            availableCallBack.onComplete(28);
            return;
        }
        boolean zM109437a = m109437a(activity);
        if (!AvailableUtil.isInstallerLibExist(activity) && !zM109437a) {
            m109436a(activity, availableCallBack);
            return;
        }
        HMSLog.m112536i("AvailableAdapter", "startResolution");
        this.f102560b = availableCallBack;
        SystemManager.getSystemNotifier().registerObserver(this.f102562d);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, UpdateAdapter.class.getName());
        intentStartBridgeActivity.putExtra(CommonCode.MapKey.UPDATE_VERSION, this.f102559a);
        if (this.f102561c) {
            intentStartBridgeActivity.putExtra("installHMS", "installHMS");
        }
        intentStartBridgeActivity.putExtra(CommonCode.MapKey.NEW_UPDATE, zM109437a);
        activity.startActivity(intentStartBridgeActivity);
    }

    public AvailableAdapter(int i11) {
        this.f102559a = i11;
    }

    /* renamed from: b */
    private void m109438b(Context context) {
        HMSBIInitializer.getInstance(context).initBI();
    }

    /* renamed from: a */
    private void m109436a(Activity activity, AvailableCallBack availableCallBack) {
        HMSLog.m112536i("AvailableAdapter", "<showHmsApkNotInstalledDialog> startResolution");
        if (NotInstalledHmsAdapter.getShowLock()) {
            this.f102560b = availableCallBack;
            SystemManager.getSystemNotifier().registerObserver(this.f102562d);
            activity.startActivity(BridgeActivity.getIntentStartBridgeActivity(activity, NotInstalledHmsAdapter.class.getName()));
            return;
        }
        availableCallBack.onComplete(31);
    }

    /* renamed from: a */
    private boolean m109437a(Activity activity) {
        if (HMSPackageManager.getInstance(activity).isUpdateHmsForThirdPartyDevice() || HMSPackageManager.getInstance(activity).getHmsVersionCode() < 40000000) {
            return false;
        }
        HMSLog.m112536i("AvailableAdapter", "enter 4.0 HmsCore upgrade process");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public AvailableCallBack m109434a() {
        return this.f102560b;
    }
}
