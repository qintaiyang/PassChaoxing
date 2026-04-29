package com.umeng.message.proguard;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.umeng.message.UmengMessageService;
import com.umeng.message.common.UPLog;
import com.umeng.message.component.UmengMessageHandlerService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31317z9 {

    /* renamed from: a */
    public static Class f120403a;

    /* renamed from: a */
    public static Class m126917a(Context context) {
        Class cls = f120403a;
        if (cls != null) {
            return cls;
        }
        try {
            String pushIntentServiceClass = AbstractC31283w8.f120324a.getPushIntentServiceClass();
            if (pushIntentServiceClass != null && !pushIntentServiceClass.isEmpty()) {
                UPLog.m126627i("SvrHelper", "custom service", pushIntentServiceClass);
                Class<?> cls2 = Class.forName(pushIntentServiceClass);
                if (UmengMessageService.class.isAssignableFrom(cls2)) {
                    m126918a(context, cls2);
                    f120403a = cls2;
                }
            }
        } catch (Throwable th2) {
            UPLog.m126625e("SvrHelper", th2);
        }
        if (f120403a == null) {
            f120403a = UmengMessageHandlerService.class;
        }
        UPLog.m126627i("SvrHelper", "push service class:", f120403a);
        return f120403a;
    }

    /* renamed from: a */
    public static void m126919a(Intent intent) {
        boolean zBindService;
        String str = C10256w.f34831j;
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            if (Build.VERSION.SDK_INT >= 26) {
                UPLog.m126627i("SvrHelper", "bind service", intent);
                zBindService = applicationM126914a.bindService(intent, new ServiceConnectionC31316z8(intent, applicationM126914a), 1);
            } else {
                UPLog.m126627i("SvrHelper", "start service");
                zBindService = applicationM126914a.startService(intent) != null;
            }
            if (zBindService) {
                str = "success";
            }
            UPLog.m126627i("SvrHelper", "msg enqueue", str);
        } catch (Throwable th2) {
            try {
                UPLog.m126625e("SvrHelper", th2);
                UPLog.m126627i("SvrHelper", "msg enqueue", C10256w.f34831j);
            } catch (Throwable th3) {
                UPLog.m126627i("SvrHelper", "msg enqueue", C10256w.f34831j);
                throw th3;
            }
        }
    }

    /* renamed from: a */
    public static void m126918a(Context context, Class cls) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && packageManager.getApplicationEnabledSetting(context.getPackageName()) > -1) {
                ComponentName componentName = new ComponentName(context, (Class<?>) cls);
                try {
                    int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
                    if (componentEnabledSetting == 1 || componentEnabledSetting == 0) {
                        return;
                    }
                } catch (Throwable th2) {
                    UPLog.m126625e("SvrHelper", th2);
                }
                packageManager.setComponentEnabledSetting(componentName, 1, 1);
            }
        } catch (Throwable th3) {
            UPLog.m126625e("SvrHelper", th3);
        }
    }
}
