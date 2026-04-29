package com.vivo.push.p486f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.p481b.C31629j;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31802u;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31691j extends AbstractRunnableC31762s {
    /* renamed from: a */
    public static boolean m127811a(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            C31802u.m128134a("OnChangePushStatusTask", "enableService error: can not find push service.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
        if (packageManager.getComponentEnabledSetting(componentName) == 1) {
            C31802u.m128151d("OnChangePushStatusTask", "push service has enabled");
            return false;
        }
        packageManager.setComponentEnabledSetting(componentName, 1, 1);
        C31802u.m128151d("OnChangePushStatusTask", "enableService push service.");
        return true;
    }

    /* renamed from: b */
    public static boolean m127812b(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            C31802u.m128134a("OnChangePushStatusTask", "disableService error: can not find push service.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
        if (packageManager.getComponentEnabledSetting(componentName) == 2) {
            C31802u.m128151d("OnChangePushStatusTask", "push service has disabled");
            return false;
        }
        packageManager.setComponentEnabledSetting(componentName, 2, 1);
        C31802u.m128151d("OnChangePushStatusTask", "disableService push service.");
        return true;
    }

    /* renamed from: c */
    private static List<ResolveInfo> m127813c(Context context) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        Intent intent = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        try {
            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            listQueryBroadcastReceivers = null;
        }
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            return listQueryBroadcastReceivers;
        }
        Intent intent2 = new Intent("com.vivo.pushclient.action.RECEIVE");
        intent2.setPackage(context.getPackageName());
        try {
            return context.getPackageManager().queryBroadcastReceivers(intent2, 576);
        } catch (Exception unused2) {
            return listQueryBroadcastReceivers;
        }
    }

    public C31691j(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }

    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) {
        if (this.f121596a.getPackageName().equals(C31776aa.m128022a(this.f121596a))) {
            return;
        }
        C31629j c31629j = (C31629j) abstractC31808v;
        int iM127689d = c31629j.m127689d();
        int iM127690e = c31629j.m127690e();
        C31802u.m128151d("OnChangePushStatusTask", "OnChangePushStatusTask serviceStatus is " + iM127689d + " ; receiverStatus is " + iM127690e);
        if (iM127689d == 2) {
            m127812b(this.f121596a);
        } else if (iM127689d == 1) {
            m127811a(this.f121596a);
        } else if (iM127689d == 0) {
            Context context = this.f121596a;
            Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                PackageManager packageManager = context.getPackageManager();
                ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
                if (packageManager.getComponentEnabledSetting(componentName) != 0) {
                    packageManager.setComponentEnabledSetting(componentName, 0, 1);
                    C31802u.m128151d("OnChangePushStatusTask", "defaultService push service.");
                } else {
                    C31802u.m128151d("OnChangePushStatusTask", "push service has defaulted");
                }
            } else {
                C31802u.m128134a("OnChangePushStatusTask", "defaultService error: can not find push service.");
            }
        }
        if (iM127690e == 2) {
            Context context2 = this.f121596a;
            List<ResolveInfo> listM127813c = m127813c(context2);
            if (listM127813c != null && listM127813c.size() > 0) {
                String str = listM127813c.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str)) {
                    C31802u.m128151d("OnChangePushStatusTask", "disableReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager2 = context2.getPackageManager();
                ComponentName componentName2 = new ComponentName(context2, str);
                if (packageManager2.getComponentEnabledSetting(componentName2) != 2) {
                    packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                    C31802u.m128151d("OnChangePushStatusTask", "push service disableReceiver ");
                    return;
                } else {
                    C31802u.m128151d("OnChangePushStatusTask", "push service has disableReceiver ");
                    return;
                }
            }
            C31802u.m128134a("OnChangePushStatusTask", "disableReceiver error: can not find push service.");
            return;
        }
        if (iM127690e == 1) {
            Context context3 = this.f121596a;
            List<ResolveInfo> listM127813c2 = m127813c(context3);
            if (listM127813c2 != null && listM127813c2.size() > 0) {
                String str2 = listM127813c2.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str2)) {
                    C31802u.m128151d("OnChangePushStatusTask", "enableReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager3 = context3.getPackageManager();
                ComponentName componentName3 = new ComponentName(context3, str2);
                if (packageManager3.getComponentEnabledSetting(componentName3) != 1) {
                    packageManager3.setComponentEnabledSetting(componentName3, 1, 1);
                    C31802u.m128151d("OnChangePushStatusTask", "push service enableReceiver ");
                    return;
                } else {
                    C31802u.m128151d("OnChangePushStatusTask", "push service has enableReceiver ");
                    return;
                }
            }
            C31802u.m128134a("OnChangePushStatusTask", "enableReceiver error: can not find push service.");
            return;
        }
        if (iM127690e == 0) {
            Context context4 = this.f121596a;
            List<ResolveInfo> listM127813c3 = m127813c(context4);
            if (listM127813c3 != null && listM127813c3.size() > 0) {
                String str3 = listM127813c3.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str3)) {
                    C31802u.m128151d("OnChangePushStatusTask", "defaultReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager4 = context4.getPackageManager();
                ComponentName componentName4 = new ComponentName(context4, str3);
                if (packageManager4.getComponentEnabledSetting(componentName4) != 0) {
                    packageManager4.setComponentEnabledSetting(componentName4, 0, 1);
                    C31802u.m128151d("OnChangePushStatusTask", "push service defaultReceiver ");
                    return;
                } else {
                    C31802u.m128151d("OnChangePushStatusTask", "push service has defaulted");
                    return;
                }
            }
            C31802u.m128134a("OnChangePushStatusTask", "defaultReceiver error: can not find push service.");
        }
    }
}
