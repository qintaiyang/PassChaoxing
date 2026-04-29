package com.umeng.message.proguard;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bumptech.glide.manager.C5552f;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.C30255j;
import com.umeng.message.PushAgent;
import com.umeng.message.common.UPLog;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31315z7 {
    /* renamed from: a */
    public static void m126915a(Context context, String str) {
        new Handler(Looper.getMainLooper()).post(new RunnableC31314z6(context, str));
    }

    /* renamed from: a */
    public static boolean m126916a(Application application) {
        Class<?> cls;
        boolean z11;
        boolean z12;
        boolean z13;
        Method declaredMethod = null;
        try {
            cls = Class.forName("com.umeng.commonsdk.framework.UMEnvelopeBuild");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            UPLog.m126626e("SelfCheck", "--->>> common sdk版本不匹配，请确认！<<<--- ");
        } else {
            try {
                declaredMethod = cls.getDeclaredMethod("buildEnvelopeWithExtHeader", Context.class, JSONObject.class, JSONObject.class, String.class, String.class, String.class);
            } catch (Throwable unused2) {
            }
            if (declaredMethod == null) {
                UPLog.m126626e("SelfCheck", "--->>> common sdk版本不匹配，请确认！<<<--- ");
            }
        }
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (TextUtils.isEmpty(PushAgent.getInstance(application).getMessageAppkey())) {
            m126915a(application, "please set umeng appkey!");
            return false;
        }
        if (TextUtils.isEmpty(PushAgent.getInstance(application).getMessageSecret())) {
            m126915a(application, "please set umeng message secret!");
            return false;
        }
        Intent intent = new Intent();
        intent.setPackage(application.getPackageName());
        intent.setAction(Constants.ACTION_START_SERVICE);
        Iterator<ResolveInfo> it = application.getPackageManager().queryIntentServices(intent, 64).iterator();
        while (it.hasNext()) {
            if (it.next().serviceInfo.name.equals(C30255j.channelService)) {
                Intent intent2 = new Intent();
                intent2.setPackage(application.getPackageName());
                intent2.setAction("com.taobao.accs.intent.action.ELECTION");
                Iterator<ResolveInfo> it2 = application.getPackageManager().queryIntentServices(intent2, 64).iterator();
                while (it2.hasNext()) {
                    if (it2.next().serviceInfo.name.equals(C30255j.channelService)) {
                        Intent intent3 = new Intent();
                        intent3.setPackage(application.getPackageName());
                        intent3.setAction(Constants.ACTION_RECEIVE);
                        Iterator<ResolveInfo> it3 = application.getPackageManager().queryIntentServices(intent3, 64).iterator();
                        while (it3.hasNext()) {
                            if (it3.next().serviceInfo.name.equals(C30255j.msgService)) {
                                Intent intent4 = new Intent();
                                intent4.setPackage(application.getPackageName());
                                intent4.setAction(Constants.ACTION_RECEIVE);
                                Iterator<ResolveInfo> it4 = application.getPackageManager().queryIntentServices(intent4, 64).iterator();
                                while (it4.hasNext()) {
                                    if (it4.next().serviceInfo.name.equals("org.android.agoo.accs.AgooService")) {
                                        Intent intent5 = new Intent();
                                        intent5.setPackage(application.getPackageName());
                                        intent5.setAction(AgooConstants.INTENT_FROM_AGOO_MESSAGE);
                                        Iterator<ResolveInfo> it5 = application.getPackageManager().queryIntentServices(intent5, 64).iterator();
                                        while (it5.hasNext()) {
                                            if (it5.next().serviceInfo.name.equals("com.umeng.message.component.UmengIntentService")) {
                                                Intent intent6 = new Intent();
                                                intent6.setClassName(application.getPackageName(), "com.umeng.message.component.UmengNotificationReceiver");
                                                for (ResolveInfo resolveInfo : application.getPackageManager().queryBroadcastReceivers(intent6, 65536)) {
                                                    if (resolveInfo.activityInfo.name.equals("com.umeng.message.component.UmengNotificationReceiver") && TextUtils.equals(resolveInfo.activityInfo.processName, application.getPackageName())) {
                                                        Intent intent7 = new Intent("com.umeng.message.action");
                                                        intent7.setPackage(application.getPackageName());
                                                        for (ResolveInfo resolveInfo2 : application.getPackageManager().queryIntentServices(intent7, 64)) {
                                                            if (resolveInfo2.serviceInfo.name.equals("com.umeng.message.component.UmengMessageHandlerService") && TextUtils.equals(application.getPackageName(), resolveInfo2.serviceInfo.processName)) {
                                                                Intent intent8 = new Intent();
                                                                intent8.setPackage(application.getPackageName());
                                                                intent8.setAction(AgooConstants.BINDER_MSGRECEIVER_ACTION);
                                                                Iterator<ResolveInfo> it6 = application.getPackageManager().queryIntentServices(intent8, 64).iterator();
                                                                while (it6.hasNext()) {
                                                                    if (it6.next().serviceInfo.name.equals("com.umeng.message.component.UmengMessageReceiverService")) {
                                                                        String[] strArr = application.getPackageManager().getPackageInfo(application.getPackageName(), 4096).requestedPermissions;
                                                                        if (strArr != null) {
                                                                            z11 = false;
                                                                            z12 = false;
                                                                            z13 = false;
                                                                            for (String str : strArr) {
                                                                                if ("android.permission.INTERNET".equals(str)) {
                                                                                    z11 = true;
                                                                                } else if ("android.permission.ACCESS_WIFI_STATE".equals(str)) {
                                                                                    z13 = true;
                                                                                } else if (C5552f.f16373b.equals(str)) {
                                                                                    z12 = true;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            z11 = false;
                                                                            z12 = false;
                                                                            z13 = false;
                                                                        }
                                                                        if (z11 && z13 && z12) {
                                                                            return true;
                                                                        }
                                                                        m126915a(application, "please add required permission in AndroidManifest!");
                                                                        return false;
                                                                    }
                                                                }
                                                                m126915a(application, "please check UmengMessageReceiverService in AndroidManifest!");
                                                                return false;
                                                            }
                                                        }
                                                        m126915a(application, "please check UmengMessageHandlerService in AndroidManifest!");
                                                        return false;
                                                    }
                                                }
                                                m126915a(application, "please check UmengNotificationReceiver in AndroidManifest!");
                                                return false;
                                            }
                                        }
                                        m126915a(application, "Please check UmengIntentService in AndroidManifest!");
                                        return false;
                                    }
                                }
                                m126915a(application, "Please check AgooService in AndroidManifest!");
                                return false;
                            }
                        }
                        m126915a(application, "please check MsgDistributeService in AndroidManifest!");
                        return false;
                    }
                }
                m126915a(application, "please check ChannelService in AndroidManifest!");
                return false;
            }
        }
        m126915a(application, "please check ChannelService in AndroidManifest!");
        return false;
    }
}
