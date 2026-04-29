package com.meizu.cloud.pushsdk;

import android.annotation.SuppressLint;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Process;
import android.text.TextUtils;
import com.chaoxing.mobile.note.service.RecordNotificationService;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.p341f.C28923a;
import com.meizu.p341f.C28926d;
import com.meizu.p346h0.C28946a;
import com.meizu.p355m.C28973b;
import com.meizu.p364q0.C29012d;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NotificationService extends IntentService {
    public NotificationService() {
        super(RecordNotificationService.f62337c);
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: a */
    public String m115487a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Intent intent = new Intent(str2);
            intent.setPackage(str);
            List<ResolveInfo> listQueryBroadcastReceivers = getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                return listQueryBroadcastReceivers.get(0).activityInfo.name;
            }
        }
        return null;
    }

    public NotificationService(String str) {
        super(str);
    }

    /* renamed from: a */
    public void m115488a(Intent intent) {
        String strM115487a = m115487a(getPackageName(), intent.getAction());
        if (TextUtils.isEmpty(strM115487a)) {
            C29012d.m116148a(this, intent, "reflectReceiver sendbroadcast", 2005);
            DebugLogger.m115485i(RecordNotificationService.f62337c, " reflectReceiver error: receiver for: " + intent.getAction() + " not found, package: " + getPackageName());
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            return;
        }
        try {
            C29012d.m116148a(this, intent, "reflectReceiver startservice", 2003);
            intent.setClassName(getPackageName(), strM115487a);
            C28926d c28926dM115623a = C28923a.m115619a(strM115487a).m115620a((Class<?>[]) null).m115623a(null);
            if (!c28926dM115623a.f108834a || c28926dM115623a.f108835b == 0) {
                return;
            }
            DebugLogger.m115485i(RecordNotificationService.f62337c, "Reflect MzPushReceiver true");
            C28923a.m115618a(c28926dM115623a.f108835b).m115621a("onReceive", Context.class, Intent.class).m115629a(c28926dM115623a.f108835b, getApplicationContext(), intent);
        } catch (Exception e11) {
            DebugLogger.m115485i(RecordNotificationService.f62337c, "reflect e: " + e11);
            C29012d.m116148a(this, intent, e11.getMessage(), 2004);
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        DebugLogger.m115485i(RecordNotificationService.f62337c, "NotificationService destroy");
        super.onDestroy();
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        if (intent == null) {
            return;
        }
        try {
            DebugLogger.m115485i(RecordNotificationService.f62337c, "onHandleIntent action " + intent.getAction());
            intent.getStringExtra("method");
            String stringExtra = intent.getStringExtra("command_type");
            boolean z11 = PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) || PushConstants.MZ_PUSH_ON_REGISTER_ACTION.equals(intent.getAction()) || PushConstants.MZ_PUSH_ON_UNREGISTER_ACTION.equals(intent.getAction());
            DebugLogger.m115482d(RecordNotificationService.f62337c, "-- command_type -- " + stringExtra + " legalAction " + z11);
            if (!TextUtils.isEmpty(stringExtra) && "reflect_receiver".equals(stringExtra) && z11) {
                String stringExtra2 = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
                DebugLogger.m115485i(RecordNotificationService.f62337c, "control message is " + stringExtra2);
                if (!TextUtils.isEmpty(stringExtra2)) {
                    C28946a.m115754a(this, new C28973b(stringExtra2, null, null).m115933b().m115983b());
                }
                m115488a(intent);
            }
        } catch (Exception e11) {
            DebugLogger.m115483e(RecordNotificationService.f62337c, "onHandleIntent error " + e11.getMessage());
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
