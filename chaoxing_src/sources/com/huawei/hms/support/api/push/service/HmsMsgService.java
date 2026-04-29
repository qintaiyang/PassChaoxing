package com.huawei.hms.support.api.push.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.huawei.hms.push.C27531c;
import com.huawei.hms.push.C27537i;
import com.huawei.hms.push.C27548t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsMsgService extends Service {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.api.push.service.HmsMsgService$a */
    public static class HandlerC27839a extends Handler {

        /* renamed from: a */
        private Context f105034a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC27839a(Context context) {
            this.f105034a = context;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bundle data = message.getData();
            if (Objects.equals(this.f105034a.getApplicationContext().getPackageManager().getNameForUid(message.sendingUid), HMSPackageManager.getInstance(this.f105034a).getHMSPackageName()) && data != null) {
                PackageManagerHelper.PackageStates hMSPackageStates = HMSPackageManager.getInstance(this.f105034a).getHMSPackageStates();
                PackageManagerHelper.PackageStates packageStates = PackageManagerHelper.PackageStates.ENABLED;
                if (hMSPackageStates == packageStates) {
                    if (HMSPackageManager.getInstance(this.f105034a).getHMSPackageStates() != packageStates) {
                        HMSLog.m112536i("HmsMsgService", "service not start by hms");
                    } else {
                        HMSLog.m112536i("HmsMsgService", "chose push type");
                        if (Objects.equals(C27531c.m110725b(data, "push_action"), "com.huawei.push.msg.NOTIFY_MSG")) {
                            if (ResourceLoaderUtil.getmContext() == null) {
                                ResourceLoaderUtil.setmContext(this.f105034a.getApplicationContext());
                            }
                            HMSLog.m112536i("HmsMsgService", "invokeSelfShow");
                            HmsMsgService.m112510c(this.f105034a, data);
                        } else if (Objects.equals(C27531c.m110725b(data, "push_action"), "com.huawei.push.msg.PASSBY_MSG")) {
                            HMSLog.m112536i("HmsMsgService", "sendBroadcastToHms");
                            HmsMsgService.m112511d(this.f105034a, data);
                        }
                    }
                }
            }
            super.handleMessage(message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m112511d(Context context, Bundle bundle) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.android.push.intent.RECEIVE");
            intent.putExtra("msg_data", C27531c.m110724a(bundle, "msg_data"));
            intent.putExtra(RemoteMessageConst.DEVICE_TOKEN, C27531c.m110724a(bundle, RemoteMessageConst.DEVICE_TOKEN));
            intent.putExtra("msgIdStr", C27531c.m110726c(bundle, "msgIdStr"));
            intent.setFlags(32);
            intent.setPackage(C27531c.m110726c(bundle, "push_package"));
            context.sendBroadcast(intent, context.getPackageName() + ".permission.PROCESS_PUSH_MSG");
            HMSLog.m112536i("HmsMsgService", "send broadcast passby done");
        } catch (SecurityException unused) {
            HMSLog.m112536i("HmsMsgService", "send broadcast SecurityException");
        } catch (Exception unused2) {
            HMSLog.m112536i("HmsMsgService", "send broadcast Exception");
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        HMSLog.m112536i("HmsMsgService", "onBind");
        return new Messenger(new HandlerC27839a(this)).getBinder();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        HMSLog.m112536i("HmsMsgService", "Enter onStartCommand.");
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m112510c(Context context, Bundle bundle) {
        if (!C27537i.m110749a(context)) {
            HMSLog.m112536i("HmsMsgService", context.getPackageName() + " disable display notification.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.huawei.push.msg.NOTIFY_MSG");
        intent.putExtra("selfshow_info", C27531c.m110724a(bundle, "selfshow_info"));
        intent.putExtra("selfshow_token", C27531c.m110724a(bundle, "selfshow_token"));
        intent.setPackage(C27531c.m110726c(bundle, "push_package"));
        C27548t.m110820a(context, intent);
        HMSLog.m112536i("HmsMsgService", "invokeSelfShow done");
    }
}
