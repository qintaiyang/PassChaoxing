package com.huawei.hms.adapter.p305ui;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.IntentUtil;
import com.huawei.hms.utils.RegionUtils;
import com.huawei.hms.utils.ResolutionFlagUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BaseResolutionAdapter implements IBridgeActivityDelegate {

    /* renamed from: a */
    private WeakReference<Activity> f102615a;

    /* renamed from: b */
    private String f102616b = "";

    /* renamed from: c */
    private long f102617c = 0;

    /* renamed from: a */
    private void m109499a(long j11) {
        if (!RegionUtils.isChinaROM(m109502c())) {
            HMSLog.m112536i("BaseResolutionAdapter", "not ChinaROM");
            return;
        }
        Activity activityM109502c = m109502c();
        if (activityM109502c == null || activityM109502c.isFinishing()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("package", activityM109502c.getPackageName());
        map.put(CommonCode.MapKey.RESOLUTION_FLAG, this.f102617c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + j11);
        HiAnalyticsUtils.getInstance().onEvent(activityM109502c, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, map);
        HMSLog.m112534e("BaseResolutionAdapter", "check resolution flag failed, transactionId: " + this.f102616b + ", carriedTimeStamp: " + this.f102617c + ", savedTimeStamp: " + j11);
    }

    /* renamed from: c */
    private Activity m109502c() {
        WeakReference<Activity> weakReference = this.f102615a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBridgeActivityCreate(Activity activity) throws IntentSender.SendIntentException {
        Bundle extras;
        if (activity == null) {
            HMSLog.m112534e("BaseResolutionAdapter", "activity is null");
            m109503d();
            return;
        }
        if (activity.isFinishing()) {
            HMSLog.m112534e("BaseResolutionAdapter", "activity is finishing");
            return;
        }
        this.f102615a = new WeakReference<>(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            m109503d();
            return;
        }
        try {
            extras = intent.getExtras();
            try {
                this.f102616b = intent.getStringExtra(CommonCode.MapKey.TRANSACTION_ID);
                this.f102617c = intent.getLongExtra(CommonCode.MapKey.RESOLUTION_FLAG, 0L);
            } catch (Throwable th2) {
                th = th2;
                HMSLog.m112534e("BaseResolutionAdapter", "get transaction_id or resolution_flag exception:" + th.getClass().getSimpleName());
                if (m109500a()) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            extras = null;
        }
        if (m109500a()) {
            m109503d();
            return;
        }
        if (this.f102616b != null && Build.VERSION.SDK_INT >= 29) {
            HMSLog.m112536i("BaseResolutionAdapter", "remove apk resolution failed task.");
            ApkResolutionFailedManager.getInstance().removeTask(this.f102616b);
        }
        if (extras == null) {
            m109503d();
            return;
        }
        Parcelable parcelable = extras.getParcelable("resolution");
        if (parcelable == null) {
            m109503d();
            return;
        }
        if (parcelable instanceof Intent) {
            try {
                activity.startActivityForResult(IntentUtil.modifyIntentBehaviorsSafe((Intent) parcelable), 1001);
                return;
            } catch (Throwable unused) {
                m109503d();
                HMSLog.m112534e("BaseResolutionAdapter", "ActivityNotFoundException:exception");
                return;
            }
        }
        if (parcelable instanceof PendingIntent) {
            try {
                activity.startIntentSenderForResult(((PendingIntent) parcelable).getIntentSender(), 1001, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException unused2) {
                m109503d();
                HMSLog.m112534e("BaseResolutionAdapter", "SendIntentException:exception");
            }
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.m112536i("BaseResolutionAdapter", "onBridgeActivityDestroy");
        this.f102615a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.m112536i("BaseResolutionAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i11, KeyEvent keyEvent) {
        HMSLog.m112536i("BaseResolutionAdapter", "On key up when resolve conn error");
    }

    /* renamed from: b */
    private void m109501b() {
        Activity activityM109502c = m109502c();
        if (activityM109502c != null && !activityM109502c.isFinishing()) {
            activityM109502c.finish();
        }
    }

    /* renamed from: d */
    private void m109503d() {
        SystemManager.getInstance().notifyResolutionResult(null, this.f102616b);
        m109501b();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i11, int i12, Intent intent) {
        if (i11 != getRequestCode()) {
            return false;
        }
        HMSLog.m112536i("BaseResolutionAdapter", "onBridgeActivityResult, resultCode: " + i12);
        if (i12 == 1001 || i12 == 1002) {
            if (intent == null) {
                intent = new Intent();
            }
            intent.putExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, i12);
        }
        if (i12 != -1 && !intent.hasExtra(KpmsConstant.KIT_UPDATE_RESULT) && !intent.hasExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT)) {
            SystemManager.getInstance().notifyResolutionResult(null, this.f102616b);
        } else {
            SystemManager.getInstance().notifyResolutionResult(intent, this.f102616b);
        }
        m109501b();
        return true;
    }

    /* renamed from: a */
    private boolean m109500a() {
        long resolutionFlag = ResolutionFlagUtil.getInstance().getResolutionFlag(this.f102616b);
        ResolutionFlagUtil.getInstance().removeResolutionFlag(this.f102616b);
        if (resolutionFlag != 0 && resolutionFlag == this.f102617c) {
            return true;
        }
        m109499a(resolutionFlag);
        return false;
    }
}
