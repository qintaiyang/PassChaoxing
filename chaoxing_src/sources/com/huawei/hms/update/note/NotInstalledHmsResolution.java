package com.huawei.hms.update.note;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.availableupdate.C27273b;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.p321ui.NotInstalledHmsDialogHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NotInstalledHmsResolution implements IBridgeActivityDelegate {

    /* renamed from: a */
    private Dialog f105084a;

    /* renamed from: b */
    private Activity f105085b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.update.note.NotInstalledHmsResolution$a */
    public static class DialogInterfaceOnClickListenerC27853a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        private final Activity f105086a;

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            HMSLog.m112536i("NotInstalledHmsResolution", "<Dialog onClick>");
            this.f105086a.finish();
        }

        public DialogInterfaceOnClickListenerC27853a(Activity activity) {
            this.f105086a = activity;
        }
    }

    /* renamed from: a */
    private void m112544a(Activity activity) {
        m112543a();
        this.f105084a = NotInstalledHmsDialogHelper.getDialogBuilder(activity).setPositiveButton(NotInstalledHmsDialogHelper.getConfirmResId(activity), new DialogInterfaceOnClickListenerC27853a(activity)).show();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        HMSLog.m112536i("NotInstalledHmsResolution", "<Resolution getRequestCode>");
        return 0;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        HMSLog.m112536i("NotInstalledHmsResolution", "<Resolution onBridgeActivityCreate>");
        if (activity == null || activity.isFinishing()) {
            HMSLog.m112534e("NotInstalledHmsResolution", "<Resolution onBridgeActivityCreate> activity is null or finishing");
            return;
        }
        this.f105085b = activity;
        C27273b.f102717b.m109623a(activity);
        m112544a(activity);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.m112536i("NotInstalledHmsResolution", "<Resolution onBridgeActivityDestroy>");
        m112543a();
        C27273b.f102717b.m109624b(this.f105085b);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i11, int i12, Intent intent) {
        HMSLog.m112536i("NotInstalledHmsResolution", "<Resolution onBridgeActivityResult>");
        return false;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.m112536i("NotInstalledHmsResolution", "<Resolution onBridgeConfigurationChanged>");
        Activity activity = this.f105085b;
        if (activity == null || activity.isFinishing()) {
            HMSLog.m112534e("NotInstalledHmsResolution", "<Resolution onBridgeActivityCreate> mActivity is null or finishing");
        } else {
            m112544a(this.f105085b);
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i11, KeyEvent keyEvent) {
        HMSLog.m112536i("NotInstalledHmsResolution", "<Resolution onKeyUp>");
    }

    /* renamed from: a */
    private void m112543a() {
        Dialog dialog = this.f105084a;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f105084a.cancel();
    }
}
