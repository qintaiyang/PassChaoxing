package com.huawei.hms.adapter.p305ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.alibaba.android.arouter.utils.C3734b;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.AvailableUtil;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.availableupdate.C27274c;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.update.p321ui.UpdateBean;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UpdateAdapter implements IBridgeActivityDelegate {

    /* renamed from: a */
    private WeakReference<Activity> f102624a;

    /* renamed from: b */
    private Context f102625b;

    /* renamed from: c */
    private int f102626c;

    /* renamed from: d */
    private UpdateBean f102627d;

    /* renamed from: e */
    private boolean f102628e = false;

    /* renamed from: a */
    private static Object m109505a(String str, String str2, Object[] objArr) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            HMSLog.m112534e("UpdateAdapter", "className is empty.");
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            HMSLog.m112534e("UpdateAdapter", "methodName is empty.");
            return null;
        }
        if (objArr == null) {
            HMSLog.m112534e("UpdateAdapter", "args is null.");
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj instanceof Activity) {
                clsArr[i11] = Activity.class;
            } else if (obj instanceof Context) {
                clsArr[i11] = Context.class;
            } else if (obj instanceof UpdateBean) {
                clsArr[i11] = UpdateBean.class;
            } else if (obj instanceof Integer) {
                clsArr[i11] = Integer.TYPE;
            } else if (obj instanceof Boolean) {
                clsArr[i11] = Boolean.TYPE;
            } else {
                HMSLog.m112534e("UpdateAdapter", "not set args[" + i11 + "] type");
            }
        }
        Class<?> cls = Class.forName(str);
        return cls.getMethod(str2, clsArr).invoke(cls.getDeclaredConstructor(null).newInstance(null), objArr);
    }

    /* renamed from: b */
    private Activity m109510b() {
        WeakReference<Activity> weakReference = this.f102624a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        if (activity == null) {
            HMSLog.m112536i("UpdateAdapter", "activity == null");
            m109511c();
            return;
        }
        if (activity.isFinishing()) {
            HMSLog.m112536i("UpdateAdapter", "activity is finishing");
            m109511c();
            return;
        }
        this.f102625b = activity.getApplicationContext();
        this.f102624a = new WeakReference<>(activity);
        if (C27274c.f102720b.m109626a(m109510b())) {
            Intent intent = activity.getIntent();
            if (intent == null) {
                m109511c();
                return;
            }
            try {
                this.f102626c = intent.getIntExtra(CommonCode.MapKey.UPDATE_VERSION, 0);
            } catch (Throwable th2) {
                HMSLog.m112534e("UpdateAdapter", "get update_version:" + th2.getMessage());
            }
            if (this.f102626c == 0) {
                m109511c();
                return;
            }
            if (intent.hasExtra("installHMS")) {
                this.f102628e = true;
            }
            if (m109509a(intent, activity)) {
                return;
            }
            try {
                if (AvailableUtil.isInstallerLibExist(this.f102625b)) {
                    UpdateBean updateBean = (UpdateBean) m109505a("com.huawei.hms.adapter.ui.InstallerAdapter", "setUpdateBean", new Object[]{activity, Integer.valueOf(this.f102626c), Boolean.valueOf(this.f102628e)});
                    this.f102627d = updateBean;
                    m109505a("com.huawei.hms.adapter.ui.InstallerAdapter", "startUpdateHms", new Object[]{activity, updateBean, 1001});
                    this.f102627d = null;
                }
            } catch (Throwable th3) {
                HMSLog.m112534e("UpdateAdapter", "InstallerAdapter.startUpdateHms is failed. message：" + th3.getMessage());
                m109511c();
            }
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.m112536i("UpdateAdapter", "onBridgeActivityDestroy");
        C27274c.f102720b.m109627b(m109510b());
        this.f102624a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.m112536i("UpdateAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i11, KeyEvent keyEvent) {
        HMSLog.m112536i("UpdateAdapter", "On key up when resolve conn error");
    }

    /* renamed from: c */
    private void m109511c() {
        SystemManager.getInstance().notifyUpdateResult(8);
        m109506a();
    }

    public static Object invokeMethod(String str, String str2, Object[] objArr) {
        try {
            return m109505a(str, str2, objArr);
        } catch (Throwable th2) {
            HMSLog.m112534e("UpdateAdapter", "invoke " + str + C3734b.f7400h + str2 + " fail. " + th2.getMessage());
            return null;
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i11, int i12, Intent intent) {
        int intExtra;
        if (i11 != getRequestCode()) {
            this.f102627d = null;
            return false;
        }
        HMSLog.m112536i("UpdateAdapter", "onBridgeActivityResult " + i12);
        if (AvailableUtil.isInstallerLibExist(this.f102625b) && i12 == 1214) {
            HMSLog.m112536i("UpdateAdapter", "Enter update escape route");
            Activity activityM109510b = m109510b();
            if (activityM109510b == null) {
                HMSLog.m112534e("UpdateAdapter", "bridgeActivity is null, update escape failed ");
                this.f102627d = null;
                return true;
            }
            invokeMethod("com.huawei.hms.update.manager.UpdateManager", "startUpdate", new Object[]{activityM109510b, 1001, this.f102627d});
            this.f102627d = null;
        }
        if (i12 == -1) {
            if (intent != null) {
                try {
                    intExtra = intent.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0);
                } catch (Throwable unused) {
                    HMSLog.m112537w("UpdateAdapter", "get kit_update_result failed, throwable occur.");
                    intExtra = 0;
                }
                if (intExtra == 1) {
                    HMSLog.m112536i("UpdateAdapter", "new framework update process,Error resolved successfully!");
                    SystemManager.getInstance().notifyUpdateResult(0);
                    this.f102627d = null;
                    m109506a();
                    return true;
                }
                m109507a(intent);
            }
        } else if (i12 == 0) {
            HMSLog.m112536i("UpdateAdapter", "Activity.RESULT_CANCELED");
            this.f102627d = null;
            Activity activityM109510b2 = m109510b();
            if (activityM109510b2 == null) {
                return true;
            }
            String hMSPackageName = HMSPackageManager.getInstance(activityM109510b2.getApplicationContext()).getHMSPackageName();
            if (TextUtils.isEmpty(hMSPackageName)) {
                hMSPackageName = "com.huawei.hwid";
            }
            if (!this.f102628e && !m109508a(activityM109510b2, hMSPackageName, this.f102626c)) {
                SystemManager.getInstance().notifyUpdateResult(0);
            } else {
                HMSLog.m112536i("UpdateAdapter", "Resolve error, process canceled by user clicking back button!");
                SystemManager.getInstance().notifyUpdateResult(13);
            }
        } else if (i12 == 1) {
            SystemManager.getInstance().notifyUpdateResult(28);
        }
        m109506a();
        return true;
    }

    /* renamed from: a */
    private boolean m109509a(Intent intent, Activity activity) {
        if (!intent.getBooleanExtra(CommonCode.MapKey.NEW_UPDATE, false)) {
            return false;
        }
        HMSLog.m112536i("UpdateAdapter", "4.0 framework HMSCore upgrade process");
        String hMSPackageName = HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageName();
        if (TextUtils.isEmpty(hMSPackageName)) {
            HMSLog.m112537w("UpdateAdapter", "hmsPackageName is empty, update invalid.");
            m109511c();
            return true;
        }
        ComponentName componentName = new ComponentName(hMSPackageName, "com.huawei.hms.fwksdk.stub.UpdateStubActivity");
        Intent intent2 = new Intent();
        intent2.putExtra(KpmsConstant.CALLER_PACKAGE_NAME, activity.getApplicationContext().getPackageName());
        intent2.putExtra(KpmsConstant.UPDATE_PACKAGE_NAME, hMSPackageName);
        intent2.setComponent(componentName);
        activity.startActivityForResult(intent2, 1001);
        return true;
    }

    /* renamed from: a */
    private void m109507a(Intent intent) {
        int intExtra = -1;
        try {
            intExtra = intent.getIntExtra(BridgeActivity.EXTRA_RESULT, -1);
        } catch (Throwable unused) {
            HMSLog.m112537w("UpdateAdapter", "get extra_result failed, throwable occur.");
        }
        if (intExtra == 0) {
            HMSLog.m112536i("UpdateAdapter", "Error resolved successfully!");
            SystemManager.getInstance().notifyUpdateResult(0);
        } else if (intExtra == 13) {
            HMSLog.m112536i("UpdateAdapter", "Resolve error process canceled by user!");
            SystemManager.getInstance().notifyUpdateResult(13);
        } else if (intExtra == 8) {
            HMSLog.m112536i("UpdateAdapter", "Internal error occurred, recommended retry.");
            SystemManager.getInstance().notifyUpdateResult(8);
        } else {
            HMSLog.m112536i("UpdateAdapter", "Other error codes.");
            SystemManager.getInstance().notifyUpdateResult(intExtra);
        }
    }

    /* renamed from: a */
    private void m109506a() {
        Activity activityM109510b = m109510b();
        if (activityM109510b == null || activityM109510b.isFinishing()) {
            return;
        }
        activityM109510b.finish();
    }

    /* renamed from: a */
    private boolean m109508a(Context context, String str, int i11) {
        if (context != null && !TextUtils.isEmpty(str) && i11 != 0) {
            PackageManagerHelper packageManagerHelper = new PackageManagerHelper(context);
            return PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(packageManagerHelper.getPackageStates(str)) || packageManagerHelper.getPackageVersionCode(str) < i11;
        }
        HMSLog.m112537w("UpdateAdapter", "Please check your params, one of params is invalid.");
        return false;
    }
}
