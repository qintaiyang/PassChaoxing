package com.umeng.socialize;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.widget.Toast;
import com.umeng.ccg.ActionInfo;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.handler.UMSSOHandler;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.umeng.socialize.p459a.C31338e;
import com.umeng.socialize.p459a.C31346m;
import com.umeng.socialize.utils.CommonUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMShareAPI {

    /* renamed from: a */
    private static UMShareAPI f120508a = null;

    /* renamed from: b */
    private static boolean f120509b = true;
    public boolean isZyb = true;

    /* renamed from: a */
    private static Class<?> m126953a(String str) {
        try {
            return Class.forName(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m126954a() {
        try {
            Class<?> clsM126953a = m126953a("com.umeng.commonsdk.framework.UMEnvelopeBuild");
            if (clsM126953a != null) {
                if (clsM126953a.getDeclaredMethod("buildEnvelopeWithExtHeader", Context.class, JSONObject.class, JSONObject.class, String.class, String.class, String.class) != null) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: b */
    private static void m126956b() {
        try {
            Method methodM127026a = C31346m.m127026a(UMConfigure.class.getName(), "registerActionInfo", (Class<?>[]) new Class[]{ActionInfo.class});
            if (methodM127026a != null) {
                C31346m.m127024a(methodM127026a, (Object) null, new Object[]{C31346m.m127022a(C31338e.class.getName(), (Class<?>[]) null, (Object[]) null)});
                C31338e.f120544a = true;
            }
        } catch (Throwable unused) {
        }
    }

    public static String getSdkVersion() {
        return "7.3.7";
    }

    public static boolean getSmartEnableFlag() {
        return f120509b;
    }

    public static void setSmartEnable(boolean z11) {
        f120509b = z11;
        CommonUtil.enableAplCollection(z11);
    }

    public void deleteOauth(Activity activity, SHARE_MEDIA share_media, UMAuthListener uMAuthListener) {
        f120508a.deleteOauth(activity, share_media, uMAuthListener);
    }

    @Deprecated
    public void doOauthVerify(Activity activity, SHARE_MEDIA share_media, UMAuthListener uMAuthListener) {
        f120508a.doOauthVerify(activity, share_media, uMAuthListener);
    }

    public void doShare(Activity activity, ShareAction shareAction, UMShareListener uMShareListener) {
        f120508a.doShare(activity, shareAction, uMShareListener);
    }

    public void fetchAuthResultWithBundle(Activity activity, Bundle bundle, UMAuthListener uMAuthListener) {
        f120508a.fetchAuthResultWithBundle(activity, bundle, uMAuthListener);
    }

    public UMSSOHandler getHandler(SHARE_MEDIA share_media) {
        return f120508a.getHandler(share_media);
    }

    public void getPlatformInfo(Activity activity, SHARE_MEDIA share_media, UMAuthListener uMAuthListener) {
        f120508a.getPlatformInfo(activity, share_media, uMAuthListener);
    }

    public String getversion(Activity activity, SHARE_MEDIA share_media) {
        return f120508a.getversion(activity, share_media);
    }

    public boolean isAuthorize(Activity activity, SHARE_MEDIA share_media) {
        return f120508a.isAuthorize(activity, share_media);
    }

    public boolean isInstall(Activity activity, SHARE_MEDIA share_media) {
        return f120508a.isInstall(activity, share_media);
    }

    public boolean isSupport(Activity activity, SHARE_MEDIA share_media) {
        return f120508a.isSupport(activity, share_media);
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
        f120508a.onActivityResult(i11, i12, intent);
    }

    public void onSaveInstanceState(Bundle bundle) {
        f120508a.onSaveInstanceState(bundle);
    }

    public void release() {
        f120508a.release();
    }

    public void setShareConfig(UMShareConfig uMShareConfig) {
        f120508a.setShareConfig(uMShareConfig);
    }

    public static UMShareAPI get(Context context) {
        if (m126955a(context) && !CommonUtil.isSilentMode(context)) {
            if (f120508a == null) {
                f120508a = new C31333a(context);
                SLog.welcome();
            }
            return f120508a;
        }
        C31349b c31349b = new C31349b(context);
        f120508a = c31349b;
        return c31349b;
    }

    public static void init(Context context, String str) {
        if (!m126955a(context)) {
            return;
        }
        SocializeConstants.APPKEY = str;
        get(context);
        UMWorkDispatch.sendEvent(context, SocializeConstants.REGIST_TO_WORK_QUEUE, CommonNetImpl.get(context), null);
        m126956b();
    }

    /* renamed from: a */
    private static boolean m126955a(final Context context) {
        if (m126954a()) {
            return true;
        }
        new Thread() { // from class: com.umeng.socialize.UMShareAPI.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Looper.prepare();
                    Toast.makeText(context.getApplicationContext(), UmengText.CHECK.DEPENDENT_COMMON_NOT_MATCH, 1).show();
                    Looper.loop();
                } catch (Throwable unused) {
                }
            }
        }.start();
        SLog.m127187E(UmengText.CHECK.DEPENDENT_COMMON_NOT_MATCH);
        return false;
    }
}
