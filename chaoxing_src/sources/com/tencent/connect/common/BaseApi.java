package com.tencent.connect.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.auth.C30327c;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.Constants;
import com.tencent.open.TDialog;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.C30419g;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import com.tencent.tauth.IRequestListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Map;
import junit.framework.C35212b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class BaseApi {
    public static String businessId;
    public static String installChannel;
    public static boolean isOEM;
    public static String registerChannel;

    /* renamed from: b */
    protected C30327c f115526b;

    /* renamed from: c */
    protected QQToken f115527c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TempRequestListener implements IRequestListener {

        /* renamed from: b */
        private final IUiListener f115529b;

        /* renamed from: c */
        private final Handler f115530c;

        public TempRequestListener(IUiListener iUiListener) {
            this.f115529b = iUiListener;
            this.f115530c = new Handler(C30420h.m123213a().getMainLooper()) { // from class: com.tencent.connect.common.BaseApi.TempRequestListener.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (message.what == 0) {
                        TempRequestListener.this.f115529b.onComplete(message.obj);
                    } else {
                        TempRequestListener.this.f115529b.onError(new UiError(message.what, (String) message.obj, null));
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onComplete(JSONObject jSONObject) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = jSONObject;
            messageObtainMessage.what = 0;
            this.f115530c.sendMessage(messageObtainMessage);
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onHttpStatusException(HttpUtils.HttpStatusException httpStatusException) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = httpStatusException.getMessage();
            messageObtainMessage.what = -9;
            this.f115530c.sendMessage(messageObtainMessage);
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onIOException(IOException iOException) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = iOException.getMessage();
            messageObtainMessage.what = -2;
            this.f115530c.sendMessage(messageObtainMessage);
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onJSONException(JSONException jSONException) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = jSONException.getMessage();
            messageObtainMessage.what = -4;
            this.f115530c.sendMessage(messageObtainMessage);
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onMalformedURLException(MalformedURLException malformedURLException) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = malformedURLException.getMessage();
            messageObtainMessage.what = -3;
            this.f115530c.sendMessage(messageObtainMessage);
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onNetworkUnavailableException(HttpUtils.NetworkUnavailableException networkUnavailableException) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = networkUnavailableException.getMessage();
            messageObtainMessage.what = -10;
            this.f115530c.sendMessage(messageObtainMessage);
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onSocketTimeoutException(SocketTimeoutException socketTimeoutException) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = socketTimeoutException.getMessage();
            messageObtainMessage.what = -8;
            this.f115530c.sendMessage(messageObtainMessage);
        }

        @Override // com.tencent.tauth.IRequestListener
        public void onUnknowException(Exception exc) {
            Message messageObtainMessage = this.f115530c.obtainMessage();
            messageObtainMessage.obj = exc.getMessage();
            messageObtainMessage.what = -6;
            this.f115530c.sendMessage(messageObtainMessage);
        }
    }

    public BaseApi(C30327c c30327c, QQToken qQToken) {
        this.f115526b = c30327c;
        this.f115527c = qQToken;
    }

    /* renamed from: a */
    public Bundle m122924a() {
        Bundle bundle = new Bundle();
        bundle.putString("format", "json");
        bundle.putString("status_os", Build.VERSION.RELEASE);
        bundle.putString("status_machine", C30419g.m123206a().m123211c());
        bundle.putString("status_version", Build.VERSION.SDK);
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_VERSION, Constants.SDK_VERSION);
        bundle.putString("sdkp", "a");
        QQToken qQToken = this.f115527c;
        if (qQToken != null && qQToken.isSessionValid()) {
            bundle.putString("access_token", this.f115527c.getAccessToken());
            bundle.putString("oauth_consumer_key", this.f115527c.getAppId());
            bundle.putString("openid", this.f115527c.getOpenId());
        }
        SharedPreferences sharedPreferences = C30420h.m123213a().getSharedPreferences(Constants.PREFERENCE_PF, 0);
        if (!isOEM) {
            bundle.putString("pf", sharedPreferences.getString("pf", Constants.DEFAULT_PF));
            return bundle;
        }
        bundle.putString("pf", "desktop_m_qq-" + installChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + "android" + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + registerChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + businessId);
        return bundle;
    }

    /* renamed from: b */
    public Bundle m122934b() {
        Bundle bundle = new Bundle();
        bundle.putString("appid", this.f115527c.getAppId());
        if (this.f115527c.isSessionValid()) {
            bundle.putString(Constants.PARAM_KEY_STR, this.f115527c.getAccessToken());
            bundle.putString(Constants.PARAM_KEY_TYPE, "0x80");
        }
        String openId = this.f115527c.getOpenId();
        if (openId != null) {
            bundle.putString("hopenid", openId);
        }
        bundle.putString("platform", "androidqz");
        SharedPreferences sharedPreferences = C30420h.m123213a().getSharedPreferences(Constants.PREFERENCE_PF, 0);
        if (isOEM) {
            bundle.putString("pf", "desktop_m_qq-" + installChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + "android" + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + registerChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + businessId);
        } else {
            bundle.putString("pf", sharedPreferences.getString("pf", Constants.DEFAULT_PF));
            bundle.putString("pf", Constants.DEFAULT_PF);
        }
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_VERSION, Constants.SDK_VERSION);
        bundle.putString("sdkp", "a");
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent m122935c() {
        Intent intent = new Intent();
        if (C30426n.m123302c(C30420h.m123213a())) {
            intent.setClassName(Constants.PACKAGE_QQ_PAD, "com.tencent.open.agent.AgentActivity");
            if (!C30424l.m123253b(C30420h.m123213a(), intent)) {
                intent.setClassName("com.tencent.mobileqq", "com.tencent.open.agent.AgentActivity");
                if (!C30424l.m123253b(C30420h.m123213a(), intent)) {
                    intent.setClassName(Constants.PACKAGE_TIM, "com.tencent.open.agent.AgentActivity");
                    if (!C30424l.m123253b(C30420h.m123213a(), intent)) {
                        return null;
                    }
                }
            }
        }
        return intent;
    }

    public BaseApi(QQToken qQToken) {
        this(null, qQToken);
    }

    /* renamed from: c */
    public Intent m122936c(String str) {
        Intent intent = new Intent();
        Intent intentMo122933b = mo122933b(str);
        if (intentMo122933b == null || intentMo122933b.getComponent() == null) {
            return null;
        }
        intent.setClassName(intentMo122933b.getComponent().getPackageName(), "com.tencent.open.agent.AgentActivity");
        return intent;
    }

    /* renamed from: a */
    public String m122925a(String str) {
        Bundle bundleM122924a = m122924a();
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            bundleM122924a.putString("need_version", str);
        }
        sb2.append("https://openmobile.qq.com/oauth2.0/m_jump_by_version?");
        sb2.append(HttpUtils.encodeUrl(bundleM122924a));
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent mo122933b(String str) {
        Intent intent = new Intent();
        if (C30426n.m123302c(C30420h.m123213a())) {
            intent.setClassName(Constants.PACKAGE_QQ_PAD, str);
            if (!C30424l.m123246a(C30420h.m123213a(), intent)) {
                intent.setClassName("com.tencent.mobileqq", str);
                if (!C30424l.m123246a(C30420h.m123213a(), intent)) {
                    intent.setClassName(Constants.PACKAGE_TIM, str);
                    if (!C30424l.m123246a(C30420h.m123213a(), intent)) {
                        return null;
                    }
                }
            }
        }
        return intent;
    }

    public void releaseResource() {
    }

    /* renamed from: a */
    public void m122931a(StringBuilder sb2, Activity activity) {
        if (sb2.indexOf("?") < 0) {
            sb2.append("?");
        } else {
            sb2.append("&");
        }
        sb2.append(Constants.JumpUrlConstants.URL_KEY_SRC);
        sb2.append("=");
        sb2.append("app");
        String appId = this.f115527c.getAppId();
        String openId = this.f115527c.getOpenId();
        if (!TextUtils.isEmpty(appId)) {
            m122932a(sb2, "app_id", appId);
        }
        if (!TextUtils.isEmpty(openId)) {
            m122932a(sb2, Constants.JumpUrlConstants.URL_KEY_OPENID, C30426n.m123320k(openId));
        }
        String strM123278a = C30426n.m123278a(activity);
        if (!TextUtils.isEmpty(strM123278a)) {
            if (strM123278a.length() > 20) {
                strM123278a = strM123278a.substring(0, 20) + C35212b.f133044f;
            }
            m122932a(sb2, "app_name", C30426n.m123320k(strM123278a));
        }
        m122932a(sb2, "sdk_version", C30426n.m123320k(Constants.SDK_VERSION));
    }

    /* renamed from: a */
    public void m122932a(StringBuilder sb2, String str, String str2) {
        sb2.append("&");
        sb2.append(str);
        sb2.append("=");
        sb2.append(C30426n.m123309f(str2));
    }

    /* renamed from: a */
    private Intent m122922a(Activity activity, Intent intent, Map<String, Object> map, int i11) {
        Intent intent2 = new Intent(activity.getApplicationContext(), (Class<?>) AssistActivity.class);
        intent2.putExtra("is_login", true);
        m122923a(activity, intent2, intent, i11);
        if (map != null) {
            try {
                if (map.containsKey(Constants.KEY_RESTORE_LANDSCAPE)) {
                    intent2.putExtra(Constants.KEY_RESTORE_LANDSCAPE, ((Boolean) map.get(Constants.KEY_RESTORE_LANDSCAPE)).booleanValue());
                    return intent2;
                }
            } catch (Exception e11) {
                SLog.m123117e("openSDK_LOG.BaseApi", "Exception", e11);
                return intent2;
            }
        }
        return intent2;
    }

    /* renamed from: a */
    public void m122926a(Activity activity, int i11, Intent intent, boolean z11) {
        Intent intent2 = new Intent(activity.getApplicationContext(), (Class<?>) AssistActivity.class);
        if (z11) {
            intent2.putExtra("is_qq_mobile_share", true);
        }
        m122923a(activity, intent2, intent, i11);
        try {
            activity.startActivityForResult(intent2, i11);
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.BaseApi", "startAssistActivity exception", e11);
        }
    }

    /* renamed from: a */
    public void m122927a(Activity activity, Intent intent, int i11) {
        m122928a(activity, intent, i11, (Map<String, Object>) null);
    }

    /* renamed from: a */
    public void m122928a(Activity activity, Intent intent, int i11, Map<String, Object> map) {
        intent.putExtra(Constants.KEY_REQUEST_CODE, i11);
        try {
            activity.startActivityForResult(m122922a(activity, intent, map, i11), i11);
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.BaseApi", "startAssitActivity exception", e11);
        }
    }

    /* renamed from: a */
    public void m122930a(Fragment fragment, Intent intent, int i11, Map<String, Object> map) {
        intent.putExtra(Constants.KEY_REQUEST_CODE, i11);
        try {
            fragment.startActivityForResult(m122922a(fragment.getActivity(), intent, map, i11), i11);
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.BaseApi", "startAssitActivity exception", e11);
        }
    }

    /* renamed from: a */
    private void m122923a(Activity activity, Intent intent, Intent intent2, int i11) {
        PendingIntent activity2;
        if (intent == null || intent2 == null) {
            return;
        }
        try {
            if (intent2.getClipData() == null) {
                intent2.setClipData(ClipData.newPlainText(null, null));
            }
            intent2.setFlags(intent2.getFlags() & (-196));
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.BaseApi", "setActivityIntent security catch exception", th2);
        }
        intent.putExtra(AssistActivity.KEY_REQUEST_ORIENTATION, activity.getRequestedOrientation());
        intent.putExtra(AssistActivity.EXTRA_INTENT, intent2);
        try {
            SLog.m123118i("openSDK_LOG.BaseApi", "setActivityIntent requestCode: " + i11);
            if (Build.VERSION.SDK_INT >= 23) {
                activity2 = PendingIntent.getActivity(activity, i11, intent2, 1140850688);
            } else {
                activity2 = PendingIntent.getActivity(activity, i11, intent2, 1073741824);
            }
            intent.putExtra(AssistActivity.KEY_EXTRA_PENDING_INTENT, activity2);
        } catch (Throwable th3) {
            SLog.m123117e("openSDK_LOG.BaseApi", "setActivityIntent create pendingIntent exception", th3);
        }
    }

    /* renamed from: a */
    public void m122929a(Activity activity, Bundle bundle, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.BaseApi", "--handleDownloadLastestQQ");
        new TDialog(activity, "", "https://imgcache.qq.com/ptlogin/static/qzsjump.html?" + HttpUtils.encodeUrl(bundle), null, this.f115527c).show();
    }
}
