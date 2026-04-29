package com.huawei.hms.adapter;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.AndroidException;
import com.huawei.hms.adapter.p305ui.UpdateAdapter;
import com.huawei.hms.common.HmsCheckedState;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.AgHmsUpdateState;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AvailableUtil {

    /* renamed from: a */
    private static final Object f102564a = new Object();

    /* renamed from: b */
    private static boolean f102565b;

    /* renamed from: c */
    private static boolean f102566c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.adapter.AvailableUtil$a */
    public class RunnableC27243a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f102567a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27243a(Context context) {
            this.f102567a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HMSLog.m112536i("AvailableUtil", "enter asyncCheckHmsV3UpdateInfo");
            if (!AvailableUtil.isInstallerLibExist(this.f102567a)) {
                AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
                HMSLog.m112534e("AvailableUtil", "asyncCheckHmsV3UpdateInfo installer is not exist");
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                UpdateAdapter.invokeMethod("com.huawei.hms.adapter.ui.InstallerAdapter", "checkHmsUpdateInfo", new Object[]{this.f102567a});
                HMSLog.m112536i("AvailableUtil", "quit asyncCheckHmsV3UpdateInfo");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public static void asyncCheckHmsUpdateInfo(Context context) {
        if (HmsCheckedState.UNCHECKED != AgHmsUpdateState.getInstance().getCheckedState()) {
            HMSLog.m112536i("AvailableUtil", "asyncCheckHmsUpdateInfo, not need to check");
        } else {
            new Thread(new RunnableC27243a(context), "Thread-asyncCheckHmsV3UpdateInfo").start();
        }
    }

    public static boolean isInstallerLibExist(Context context) {
        Bundle bundle;
        Object obj;
        boolean z11;
        if (f102565b) {
            HMSLog.m112536i("AvailableUtil", "installerInit exist: " + f102566c);
            return f102566c;
        }
        synchronized (f102564a) {
            if (!f102565b) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    HMSLog.m112534e("AvailableUtil", "In isAvailableLibExist, Failed to get 'PackageManager' instance.");
                    try {
                        Class.forName("com.huawei.hms.update.manager.UpdateManager");
                        z11 = true;
                    } catch (ClassNotFoundException unused) {
                        HMSLog.m112534e("AvailableUtil", "In isInstallerLibExist, Failed to find class UpdateManager.");
                    }
                } else {
                    try {
                        ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                        if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get("availableHMSCoreInstaller")) != null && String.valueOf(obj).equalsIgnoreCase("yes")) {
                            HMSLog.m112536i("AvailableUtil", "available exist: true");
                            z11 = true;
                        }
                    } catch (AndroidException unused2) {
                        HMSLog.m112534e("AvailableUtil", "In isInstallerLibExist, Failed to read meta data for the availableHMSCoreInstaller.");
                    } catch (RuntimeException e11) {
                        HMSLog.m112535e("AvailableUtil", "In isInstallerLibExist, Failed to read meta data for the availableHMSCoreInstaller.", e11);
                    }
                    z11 = false;
                }
                f102566c = z11;
                f102565b = true;
            }
        }
        HMSLog.m112536i("AvailableUtil", "available exist: " + f102566c);
        return f102566c;
    }
}
