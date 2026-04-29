package com.taobao.accs.p438a;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30267v;
import com.taobao.accs.utl.UtilityImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30174a {
    public static final String TAG = "a";

    /* renamed from: a */
    public static void m122193a(Context context, Intent intent) {
        String className;
        String packageName;
        if (context == null || intent == null) {
            ALog.m122467e(TAG, "dispatchIntent context or intent is null", new Object[0]);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            if (intent.getComponent() == null) {
                className = intent.toString();
                packageName = "";
            } else {
                className = intent.getComponent().getClassName();
                packageName = intent.getComponent().getPackageName();
            }
            if (C30267v.m122571a(applicationContext)) {
                ALog.m122468i(TAG, "dispatchIntent bind service start", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent.toString());
                if (applicationContext.bindService(intent, new ServiceConnectionC30175b(intent, applicationContext, context, 0), 1) || !context.getPackageName().equals(packageName)) {
                    return;
                }
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_BIND, intent.toString(), UtilityImpl.m122479a(-2), "dispatchIntent bindService return false");
                return;
            }
            ALog.m122468i(TAG, "dispatchIntent start service ", new Object[0]);
            applicationContext.startService(intent);
            if (context.getPackageName().equals(packageName)) {
                C30256k.m122536a("accs", BaseMonitor.ALARM_POINT_BIND, className);
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "dispatchIntent method call with exception ", th2, new Object[0]);
            if (context.getPackageName().equals(null)) {
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_BIND, intent.toString(), UtilityImpl.m122479a(-1), "dispatchIntent method call with exception");
            }
        }
    }
}
