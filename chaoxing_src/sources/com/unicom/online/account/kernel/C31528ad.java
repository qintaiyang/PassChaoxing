package com.unicom.online.account.kernel;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.chaoxing.mobile.login.C16774n;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.unicom.online.account.kernel.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31528ad {

    /* renamed from: a */
    private static final String f120982a = "com.unicom.online.account.kernel.ad";

    /* renamed from: b */
    private static final Boolean f120983b = Boolean.FALSE;

    /* renamed from: a */
    private static String m127328a(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Exception e11) {
            C31534aj.m127360b(e11.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private static int m127330b(Context context) throws PackageManager.NameNotFoundException {
        if (context == null) {
            return -1;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m127331c(context), 1);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (Exception e11) {
            C31534aj.m127360b(e11.getMessage());
            return -1;
        }
    }

    /* renamed from: c */
    private static String m127331c(Context context) {
        String message;
        if (context == null) {
            message = "mContext 为空";
        } else {
            try {
                return context.getPackageName();
            } catch (Exception e11) {
                message = e11.getMessage();
            }
        }
        C31534aj.m127360b(message);
        return null;
    }

    /* renamed from: d */
    private static String m127332d(Context context) {
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128)).toString();
        } catch (Exception e11) {
            C31534aj.m127360b(e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m127329a(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C16774n.f59671j, m127332d(context));
            jSONObject.put("v", m127328a(context));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m127330b(context));
            jSONObject.put("c", sb2.toString());
            JSONObject jSONObject2 = new JSONObject(str);
            jSONObject2.put("app", jSONObject);
            return jSONObject2.toString();
        } catch (JSONException e11) {
            C31534aj.m127360b(e11.getMessage());
            return str;
        }
    }
}
