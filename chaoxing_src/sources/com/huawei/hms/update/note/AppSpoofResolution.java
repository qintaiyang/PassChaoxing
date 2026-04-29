package com.huawei.hms.update.note;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.availableupdate.C27272a;
import com.huawei.hms.p320ui.AbstractDialog;
import com.huawei.hms.p320ui.AbstractPromptDialog;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AppSpoofResolution implements IBridgeActivityDelegate {

    /* renamed from: a */
    private Activity f105081a;

    /* renamed from: b */
    private C27852b f105082b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.update.note.AppSpoofResolution$a */
    public class C27851a implements AbstractDialog.Callback {
        public C27851a() {
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onCancel(AbstractDialog abstractDialog) {
            C27272a.f102713c.m109621a(true);
            AppSpoofResolution.this.f105082b = null;
            AppSpoofResolution.this.m112540a();
        }

        @Override // com.huawei.hms.ui.AbstractDialog.Callback
        public void onDoWork(AbstractDialog abstractDialog) {
            C27272a.f102713c.m109621a(true);
            AppSpoofResolution.this.f105082b = null;
            AppSpoofResolution.this.m112540a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.update.note.AppSpoofResolution$b */
    public static class C27852b extends AbstractPromptDialog {
        private C27852b() {
        }

        public /* synthetic */ C27852b(C27851a c27851a) {
            this();
        }

        @Override // com.huawei.hms.p320ui.AbstractDialog
        public String onGetMessageString(Context context) throws PackageManager.NameNotFoundException {
            String applicationName = new PackageManagerHelper(context).getApplicationName("com.huawei.hwid");
            String str = TextUtils.isEmpty(applicationName) ? "com.huawei.hwid" : applicationName;
            if (ResourceLoaderUtil.getmContext() == null) {
                ResourceLoaderUtil.setmContext(context);
            }
            return ResourceLoaderUtil.getString("hms_is_spoof", str);
        }

        @Override // com.huawei.hms.p320ui.AbstractDialog
        public String onGetPositiveButtonString(Context context) {
            if (ResourceLoaderUtil.getmContext() == null) {
                ResourceLoaderUtil.setmContext(context);
            }
            return ResourceLoaderUtil.getString("hms_confirm");
        }

        @Override // com.huawei.hms.p320ui.AbstractPromptDialog, com.huawei.hms.p320ui.AbstractDialog
        public String onGetTitleString(Context context) {
            if (ResourceLoaderUtil.getmContext() == null) {
                ResourceLoaderUtil.setmContext(context);
            }
            return ResourceLoaderUtil.getString("hms_spoof_hints");
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 0;
    }

    public Activity getActivity() {
        return this.f105081a;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        HMSLog.m112536i("AppSpoofResolution", "enter AppSpoofResolution onBridgeActivityCreate");
        if (activity == null || activity.isFinishing()) {
            HMSLog.m112534e("AppSpoofResolution", "activity is null or finishing");
            return;
        }
        this.f105081a = activity;
        C27272a c27272a = C27272a.f102713c;
        c27272a.m109620a(activity);
        c27272a.m109621a(false);
        m112542b();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.m112536i("AppSpoofResolution", "enter AppSpoofResolution onBridgeActivityDestroy");
        C27272a c27272a = C27272a.f102713c;
        if (c27272a.m109619a().compareAndSet(true, false)) {
            SystemManager.getInstance().notifyNoticeResult(29);
        }
        c27272a.m109622b(this.f105081a);
        this.f105081a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        if (this.f105082b == null) {
            return;
        }
        HMSLog.m112536i("AppSpoofResolution", "enter AppSpoofResolution re show prompt dialog");
        m112542b();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i11, KeyEvent keyEvent) {
        HMSLog.m112536i("AppSpoofResolution", "enter AppSpoofResolution On key up when resolve spoof error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m112540a() {
        Activity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        HMSLog.m112536i("AppSpoofResolution", "enter AppSpoofResolution finishBridgeActivity：");
        if (C27272a.f102713c.m109619a().compareAndSet(true, false)) {
            SystemManager.getInstance().notifyNoticeResult(29);
        }
        activity.finish();
    }

    /* renamed from: b */
    private void m112542b() {
        Activity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            C27852b c27852b = this.f105082b;
            if (c27852b == null) {
                this.f105082b = new C27852b(null);
            } else {
                c27852b.dismiss();
            }
            HMSLog.m112536i("AppSpoofResolution", "enter AppSpoofResolution showPromptdlg to resolve conn error");
            this.f105082b.show(activity, new C27851a());
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i11, int i12, Intent intent) {
        if (i11 != getRequestCode()) {
            return false;
        }
        HMSLog.m112536i("AppSpoofResolution", "enter AppSpoofResolution onBridgeActivityResult");
        return true;
    }
}
