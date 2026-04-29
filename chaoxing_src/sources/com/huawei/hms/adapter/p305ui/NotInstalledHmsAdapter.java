package com.huawei.hms.adapter.p305ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.p321ui.NotInstalledHmsDialogHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NotInstalledHmsAdapter implements IBridgeActivityDelegate {

    /* renamed from: c */
    private static final Object f102618c = new Object();

    /* renamed from: d */
    private static boolean f102619d;

    /* renamed from: a */
    private Activity f102620a;

    /* renamed from: b */
    private Dialog f102621b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.adapter.ui.NotInstalledHmsAdapter$a */
    public static class DialogInterfaceOnCancelListenerC27251a implements DialogInterface.OnCancelListener {

        /* renamed from: a */
        private final Activity f102622a;

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            HMSLog.m112536i("NotInstalledHmsAdapter", "<Dialog onCancel>");
            SystemManager.getInstance().notifyUpdateResult(13);
            this.f102622a.finish();
        }

        public DialogInterfaceOnCancelListenerC27251a(Activity activity) {
            this.f102622a = activity;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.adapter.ui.NotInstalledHmsAdapter$b */
    public static class DialogInterfaceOnClickListenerC27252b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        private final Activity f102623a;

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            HMSLog.m112536i("NotInstalledHmsAdapter", "<Dialog onClick>");
            SystemManager.getInstance().notifyUpdateResult(30);
            this.f102623a.finish();
        }

        public DialogInterfaceOnClickListenerC27252b(Activity activity) {
            this.f102623a = activity;
        }
    }

    /* renamed from: a */
    private void m109504a(Activity activity) {
        Dialog dialog = this.f102621b;
        if (dialog != null && dialog.isShowing()) {
            this.f102621b.setOnCancelListener(null);
            this.f102621b.cancel();
        }
        this.f102621b = NotInstalledHmsDialogHelper.getDialogBuilder(activity).setPositiveButton(NotInstalledHmsDialogHelper.getConfirmResId(activity), new DialogInterfaceOnClickListenerC27252b(activity)).setOnCancelListener(new DialogInterfaceOnCancelListenerC27251a(activity)).show();
    }

    public static boolean getShowLock() {
        synchronized (f102618c) {
            try {
                HMSLog.m112536i("NotInstalledHmsAdapter", "<canShowDialog> sIsShowingDialog: " + f102619d);
                if (f102619d) {
                    return false;
                }
                f102619d = true;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        HMSLog.m112536i("NotInstalledHmsAdapter", "<getRequestCode>");
        return 0;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        HMSLog.m112536i("NotInstalledHmsAdapter", "<onBridgeActivityCreate>");
        if (activity == null || activity.isFinishing()) {
            HMSLog.m112534e("NotInstalledHmsAdapter", "<onBridgeActivityCreate> activity is null or finishing");
        } else {
            this.f102620a = activity;
            m109504a(activity);
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.m112536i("NotInstalledHmsAdapter", "<onBridgeActivityDestroy>");
        synchronized (f102618c) {
            f102619d = false;
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i11, int i12, Intent intent) {
        HMSLog.m112536i("NotInstalledHmsAdapter", "<onBridgeActivityResult>");
        return false;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.m112536i("NotInstalledHmsAdapter", "<onBridgeConfigurationChanged>");
        Activity activity = this.f102620a;
        if (activity == null || activity.isFinishing()) {
            HMSLog.m112534e("NotInstalledHmsAdapter", "<onBridgeConfigurationChanged> mActivity is null or finishing");
        } else {
            m109504a(this.f102620a);
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i11, KeyEvent keyEvent) {
        HMSLog.m112536i("NotInstalledHmsAdapter", "<onKeyUp>");
    }
}
