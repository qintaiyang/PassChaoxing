package com.umeng.message.proguard;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.util.HttpConstant;
import com.tencent.connect.common.Constants;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31091f3 {
    /* renamed from: a */
    public static void m126721a(Application application, C31119h9 c31119h9, AbstractC31122i1 abstractC31122i1) {
        boolean zM126723a;
        if (application == null) {
            return;
        }
        try {
            int iOptInt = c31119h9.f119945b.optInt("after_clk");
            if (iOptInt >= 1 && iOptInt <= 6 && iOptInt != 5) {
                c31119h9.f119955l = System.currentTimeMillis();
                try {
                    zM126723a = m126722a((Context) application, c31119h9);
                } catch (ActivityNotFoundException e11) {
                    e = e11;
                }
                try {
                    try {
                        c31119h9.f119945b.put("clk_tp", 1);
                    } catch (ActivityNotFoundException e12) {
                        e = e12;
                        C31295x9.f120368d.mo2399w(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a("start fail ", e.getMessage()));
                        String strOptString = c31119h9.f119945b.optString("lp");
                        c31119h9.f119945b.optInt("h5_in_app", 1);
                        zM126723a = m126723a(c31119h9, application, strOptString);
                        if (zM126723a) {
                            c31119h9.f119945b.put("clk_tp", 2);
                        }
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a(Log.getStackTraceString(th)));
                        return;
                    } finally {
                        C31132j0.m126755a().getClass();
                        AbstractC31172m7.m126776b(new RunnableC31123i2(c31119h9, zM126723a, abstractC31122i1));
                    }
                }
            }
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a("action not support:" + iOptInt));
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31123i2(c31119h9, false, abstractC31122i1));
        } catch (Throwable th3) {
            th = th3;
            zM126723a = false;
        }
    }

    /* renamed from: a */
    public static boolean m126723a(C31119h9 c31119h9, Context context, String str) {
        boolean z11 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a("start lp default ", str));
            Activity activityM126695a = C31063c8.f119840g.m126695a();
            if (activityM126695a != null) {
                context = activityM126695a;
            }
            context.startActivity(intent);
            z11 = true;
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
        C31132j0.m126755a().getClass();
        AbstractC31172m7.m126776b(new RunnableC31128i7(c31119h9, 3011, null));
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m126720a(Application application, C31119h9 c31119h9) {
        boolean zM126723a;
        if (TextUtils.isEmpty(c31119h9.f119945b.optString("lp"))) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(c31119h9.f119945b.optString("lp")));
            intent.addFlags(268468224);
            intent.addCategory("android.intent.category.DEFAULT");
            int i11 = Build.VERSION.SDK_INT;
            ResolveInfo resolveInfoResolveActivity = application.getPackageManager().resolveActivity(intent, i11 >= 24 ? 1048576 : i11 == 23 ? 131072 : 0);
            if (resolveInfoResolveActivity != null) {
                intent.setPackage(resolveInfoResolveActivity.activityInfo.packageName);
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                intent.setClassName(activityInfo.packageName, activityInfo.name);
                try {
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a("start lp sys ", c31119h9.f119945b.optString("lp")));
                    Context contextM126695a = C31063c8.f119840g.m126695a();
                    if (contextM126695a == null) {
                        contextM126695a = application;
                    }
                    contextM126695a.startActivity(intent);
                    zM126723a = true;
                } catch (Throwable unused) {
                }
                if (!zM126723a) {
                    try {
                        String strOptString = c31119h9.f119945b.optString("lp");
                        c31119h9.f119945b.optInt("h5_in_app", 1);
                        zM126723a = m126723a(c31119h9, application, strOptString);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (zM126723a) {
                    return;
                }
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31128i7(c31119h9, 3030, null));
                return;
            }
            zM126723a = false;
            if (!zM126723a) {
            }
            if (zM126723a) {
            }
        } catch (Throwable th3) {
            th = th3;
            zM126723a = false;
        }
        try {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a(Log.getStackTraceString(th)));
        } finally {
            if (zM126723a) {
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31128i7(c31119h9, 3030, null));
            }
        }
    }

    /* renamed from: a */
    public static boolean m126722a(Context context, C31119h9 c31119h9) {
        boolean zCheckPermission;
        Intent launchIntentForPackage;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        int iOptInt = c31119h9.f119945b.optInt("after_clk");
        String strOptString = c31119h9.f119945b.optString("dl");
        if (iOptInt == 3) {
            String strOptString2 = c31119h9.f119945b.optString(Constants.PARAM_PKG_NAME);
            String strOptString3 = c31119h9.f119945b.optString("param_k");
            String strOptString4 = c31119h9.f119945b.optString("param_v");
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(strOptString2);
            if (launchIntentForPackage != null) {
                if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
                    launchIntentForPackage.putExtra(strOptString3, strOptString4);
                }
                JSONObject jSONObject = c31119h9.f119945b;
                if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_extra")) != null && jSONObjectOptJSONObject2.length() != 0) {
                    Iterator itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        String strOptString5 = jSONObjectOptJSONObject2.optString(str);
                        if (str != null) {
                            launchIntentForPackage.putExtra(str, strOptString5);
                        }
                    }
                }
            } else {
                throw new ActivityNotFoundException("app not found: " + strOptString2);
            }
        } else if (iOptInt == 4) {
            String strOptString6 = c31119h9.f119945b.optString(Constants.PARAM_PKG_NAME);
            String strOptString7 = c31119h9.f119945b.optString("param_k");
            String strOptString8 = c31119h9.f119945b.optString("param_v");
            Intent intent = new Intent();
            intent.setPackage(strOptString6);
            intent.setClassName(strOptString6, strOptString);
            if (!TextUtils.isEmpty(strOptString7) && !TextUtils.isEmpty(strOptString8)) {
                intent.putExtra(strOptString7, strOptString8);
            }
            JSONObject jSONObject2 = c31119h9.f119945b;
            if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("sdk_extra")) != null && jSONObjectOptJSONObject.length() != 0) {
                Iterator itKeys2 = jSONObjectOptJSONObject.keys();
                while (itKeys2.hasNext()) {
                    String str2 = (String) itKeys2.next();
                    String strOptString9 = jSONObjectOptJSONObject.optString(str2);
                    if (str2 != null) {
                        intent.putExtra(str2, strOptString9);
                    }
                }
            }
            launchIntentForPackage = intent;
        } else {
            if (iOptInt == 2) {
                c31119h9.f119945b.optInt("h5_in_app", 1);
                return m126723a(c31119h9, context, strOptString);
            }
            if (iOptInt == 6) {
                return false;
            }
            Intent intent2 = new Intent();
            intent2.setAction("android.intent.action.VIEW");
            Uri uri = Uri.parse(strOptString);
            Object[] objArr = {"start dl ", strOptString};
            C31295x9 c31295x9 = C31295x9.f120368d;
            c31295x9.mo2398i(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a(objArr));
            intent2.setData(uri);
            Boolean bool = AbstractC31137j5.f119997a;
            if (bool != null) {
                zCheckPermission = bool.booleanValue();
            } else if (Build.VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30) {
                AbstractC31137j5.f119997a = Boolean.TRUE;
                zCheckPermission = true;
            } else {
                zCheckPermission = UMUtils.checkPermission(context, "android.permission.QUERY_ALL_PACKAGES");
                AbstractC31137j5.f119997a = Boolean.valueOf(zCheckPermission);
            }
            if (zCheckPermission && intent2.resolveActivity(context.getPackageManager()) == null) {
                c31295x9.mo2399w(AbstractC31242t0.m126821a("Click"), AbstractC31242t0.m126822a("cant find dl:", uri.getScheme(), HttpConstant.SCHEME_SPLIT, uri.getHost()));
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31124i3("deeplink_fail", c31119h9));
                throw new ActivityNotFoundException("cant find dl!");
            }
            launchIntentForPackage = intent2;
        }
        launchIntentForPackage.addFlags(805339136);
        try {
            C31157l3 c31157l3 = C31157l3.f120051d;
            c31157l3.f120053b = c31119h9;
            C31063c8 c31063c8 = C31063c8.f119840g;
            Activity activityM126695a = c31063c8.m126695a();
            if (activityM126695a != null) {
                c31157l3.f120052a = new C31159l5(activityM126695a, c31119h9);
            }
            if (!c31157l3.f120054c) {
                c31157l3.f120054c = true;
                c31063c8.m126696b().f119839a.add(c31157l3);
            }
            Activity activityM126695a2 = c31063c8.m126695a();
            if (activityM126695a2 != null) {
                context = activityM126695a2;
            }
            context.startActivity(launchIntentForPackage);
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31124i3("deeplink_suc", c31119h9));
            return true;
        } catch (Throwable th2) {
            C31157l3 c31157l32 = C31157l3.f120051d;
            c31157l32.f120053b = null;
            c31157l32.f120052a = null;
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31124i3("deeplink_fail", c31119h9));
            throw new ActivityNotFoundException(th2.getMessage());
        }
    }
}
