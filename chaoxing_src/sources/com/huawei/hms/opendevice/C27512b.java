package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.push.HmsMessaging;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.opendevice.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27512b {
    /* renamed from: a */
    public static DeleteTokenReq m110628a(Context context, String str, String str2, String str3, String str4) {
        DeleteTokenReq deleteTokenReq = new DeleteTokenReq();
        deleteTokenReq.setAppId(str);
        deleteTokenReq.setScope(str4);
        deleteTokenReq.setProjectId(str2);
        deleteTokenReq.setPkgName(context.getPackageName());
        deleteTokenReq.setSubjectId(str3);
        if (TextUtils.isEmpty(str)) {
            deleteTokenReq.setAppId(Util.getAppId(context));
        }
        if (TextUtils.isEmpty(str4)) {
            deleteTokenReq.setScope(HmsMessaging.DEFAULT_TOKEN_SCOPE);
        }
        if (TextUtils.isEmpty(str2)) {
            deleteTokenReq.setProjectId(m110633c(context));
        }
        return deleteTokenReq;
    }

    /* renamed from: b */
    public static TokenReq m110630b(Context context, String str, String str2) {
        return m110631b(context, str, null, null, str2);
    }

    /* renamed from: b */
    public static TokenReq m110629b(Context context, String str) {
        return m110631b(context, null, null, str, null);
    }

    /* renamed from: b */
    public static TokenReq m110631b(Context context, String str, String str2, String str3, String str4) {
        TokenReq tokenReq = new TokenReq();
        tokenReq.setPackageName(context.getPackageName());
        tokenReq.setAppId(str);
        tokenReq.setScope(str4);
        tokenReq.setProjectId(str2);
        tokenReq.setSubjectId(str3);
        tokenReq.setMultiSender(false);
        if (TextUtils.isEmpty(str)) {
            tokenReq.setAppId(Util.getAppId(context));
        }
        if (TextUtils.isEmpty(str2)) {
            tokenReq.setProjectId(m110633c(context));
        }
        if (TextUtils.isEmpty(str4)) {
            tokenReq.setScope(HmsMessaging.DEFAULT_TOKEN_SCOPE);
        }
        C27519i c27519iM110653a = C27519i.m110653a(context);
        if (!c27519iM110653a.getBoolean("hasRequestAgreement")) {
            tokenReq.setFirstTime(true);
            c27519iM110653a.saveBoolean("hasRequestAgreement", true);
            return tokenReq;
        }
        tokenReq.setFirstTime(false);
        return tokenReq;
    }

    /* renamed from: c */
    public static String m110633c(Context context) {
        return AGConnectServicesConfig.fromContext(context).getString(AgConnectInfo.AgConnectKey.PROJECT_ID);
    }

    /* renamed from: d */
    public static boolean m110634d(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                if (!TextUtils.isEmpty(bundle.getString("com.huawei.hms.client.service.name:base"))) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m112534e(HmsInstanceId.TAG, "isIntegratedBaseSdk failed.");
            return true;
        }
    }

    /* renamed from: a */
    public static DeleteTokenReq m110627a(Context context, String str, String str2) {
        return m110628a(context, str, null, null, str2);
    }

    /* renamed from: a */
    public static DeleteTokenReq m110626a(Context context, String str) {
        return m110628a(context, null, null, str, null);
    }

    /* renamed from: a */
    public static DeleteTokenReq m110625a(Context context) {
        return m110628a(context, null, null, null, null);
    }

    /* renamed from: b */
    public static synchronized String m110632b(Context context) {
        String string;
        try {
            PushPreferences pushPreferences = new PushPreferences(context, "aaid");
            if (pushPreferences.containsKey("aaid")) {
                string = pushPreferences.getString("aaid");
            } else {
                string = UUID.randomUUID().toString();
                pushPreferences.saveString("aaid", string);
                pushPreferences.saveLong("creationTime", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return string;
    }
}
