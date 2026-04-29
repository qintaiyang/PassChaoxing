package com.tencent.open;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.tencent.connect.auth.C30327c;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.open.log.SLog;
import com.tencent.open.p452c.C30399b;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30422j;
import com.tencent.open.utils.C30423k;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import com.tencent.open.web.C30429a;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SocialApiIml extends BaseApi {

    /* renamed from: a */
    private Activity f115603a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.SocialApiIml$a */
    public class C30374a extends DefaultUiListener {

        /* renamed from: b */
        private IUiListener f115605b;

        /* renamed from: c */
        private String f115606c;

        /* renamed from: d */
        private String f115607d;

        /* renamed from: e */
        private Bundle f115608e;

        /* renamed from: f */
        private Activity f115609f;

        public C30374a(Activity activity, IUiListener iUiListener, String str, String str2, Bundle bundle) {
            this.f115605b = iUiListener;
            this.f115606c = str;
            this.f115607d = str2;
            this.f115608e = bundle;
            this.f115609f = activity;
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
            this.f115605b.onCancel();
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) throws NoSuchAlgorithmException {
            String string;
            try {
                string = ((JSONObject) obj).getString(SocialConstants.PARAM_ENCRY_EOKEN);
            } catch (JSONException e11) {
                e11.printStackTrace();
                SLog.m123117e("openSDK_LOG.SocialApiIml", "OpenApi, EncrytokenListener() onComplete error", e11);
                string = null;
            }
            this.f115608e.putString("encrytoken", string);
            SocialApiIml socialApiIml = SocialApiIml.this;
            socialApiIml.m122998a((Context) socialApiIml.f115603a, this.f115606c, this.f115608e, this.f115607d, this.f115605b);
            if (TextUtils.isEmpty(string)) {
                SLog.m123114d("openSDK_LOG.SocialApiIml", "The token get from qq or qzone is empty. Write temp token to localstorage.");
                SocialApiIml.this.writeEncryToken(this.f115609f);
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            SLog.m123114d("openSDK_LOG.SocialApiIml", "OpenApi, EncryptTokenListener() onError" + uiError.errorMessage);
            this.f115605b.onError(uiError);
        }
    }

    public SocialApiIml(QQToken qQToken) {
        super(qQToken);
    }

    public SocialApiIml(C30327c c30327c, QQToken qQToken) {
        super(c30327c, qQToken);
    }

    public void ask(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        m122996a(activity, SocialConstants.ACTION_ASK, bundle, iUiListener);
    }

    @Override // com.tencent.connect.common.BaseApi
    /* renamed from: b */
    public Intent mo122933b(String str) {
        Intent intent = new Intent();
        intent.setClassName(Constants.PACKAGE_QQ_PAD, str);
        if (C30426n.m123302c(C30420h.m123213a()) && C30424l.m123246a(C30420h.m123213a(), intent)) {
            return intent;
        }
        Intent intent2 = new Intent();
        intent2.setClassName("com.tencent.mobileqq", str);
        if (C30424l.m123246a(C30420h.m123213a(), intent2) && C30424l.m123254c(C30420h.m123213a(), "4.7") >= 0) {
            return intent2;
        }
        Intent intent3 = new Intent();
        intent3.setClassName(Constants.PACKAGE_QZONE, str);
        if (C30424l.m123246a(C30420h.m123213a(), intent3) && C30424l.m123237a(C30424l.m123243a(C30420h.m123213a(), Constants.PACKAGE_QZONE), "4.2") >= 0 && C30424l.m123247a(C30420h.m123213a(), intent3.getComponent().getPackageName(), Constants.SIGNATRUE_QZONE)) {
            return intent3;
        }
        return null;
    }

    public void gift(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        m122996a(activity, SocialConstants.ACTION_GIFT, bundle, iUiListener);
    }

    public void invite(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        this.f115603a = activity;
        Intent intentM122936c = m122936c(SocialConstants.ACTIVITY_FRIEND_CHOOSER);
        if (intentM122936c == null) {
            SLog.m123118i("openSDK_LOG.SocialApiIml", "--invite--friend chooser not found");
            intentM122936c = m122936c(SocialConstants.ACTIVITY_INVITE);
        }
        bundle.putAll(m122934b());
        m122995a(activity, intentM122936c, SocialConstants.ACTION_INVITE, bundle, C30423k.m123235a().m123236a(C30420h.m123213a(), "https://imgcache.qq.com/open/mobile/invite/sdk_invite.html?"), iUiListener, false);
    }

    public void story(Activity activity, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        this.f115603a = activity;
        Intent intentM122936c = m122936c(SocialConstants.ACTIVITY_STORY);
        bundle.putAll(m122934b());
        m122995a(activity, intentM122936c, SocialConstants.ACTION_STORY, bundle, C30423k.m123235a().m123236a(C30420h.m123213a(), "https://imgcache.qq.com/open/mobile/sendstory/sdk_sendstory_v1.3.html?"), iUiListener, false);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void writeEncryToken(Context context) throws NoSuchAlgorithmException {
        String strM123312g;
        String accessToken = this.f115527c.getAccessToken();
        String appId = this.f115527c.getAppId();
        String openId = this.f115527c.getOpenId();
        if (accessToken == null || accessToken.length() <= 0 || appId == null || appId.length() <= 0 || openId == null || openId.length() <= 0) {
            strM123312g = null;
        } else {
            strM123312g = C30426n.m123312g("tencent&sdk&qazxc***14969%%" + accessToken + appId + openId + "qzone3.4");
        }
        C30399b c30399b = new C30399b(context);
        WebSettings settings = c30399b.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        C30429a.m123328a(c30399b);
        String str = "<!DOCTYPE HTML><html lang=\"en-US\"><head><meta charset=\"UTF-8\"><title>localStorage Test</title><script type=\"text/javascript\">document.domain = 'qq.com';localStorage[\"" + this.f115527c.getOpenId() + "_" + this.f115527c.getAppId() + "\"]=\"" + strM123312g + "\";</script></head><body></body></html>";
        String strM123236a = C30423k.m123235a().m123236a(context, "https://imgcache.qq.com");
        NBSWebLoadInstrument.loadDataWithBaseURL((View) c30399b, strM123236a, str, "text/html", "utf-8", strM123236a);
    }

    /* renamed from: a */
    private void m122996a(Activity activity, String str, Bundle bundle, IUiListener iUiListener) throws NoSuchAlgorithmException {
        this.f115603a = activity;
        Intent intentM122936c = m122936c(SocialConstants.ACTIVITY_FRIEND_CHOOSER);
        if (intentM122936c == null) {
            SLog.m123118i("openSDK_LOG.SocialApiIml", "--askgift--friend chooser not found");
            intentM122936c = m122936c(SocialConstants.ACTIVITY_ASK_GIFT);
        }
        Intent intent = intentM122936c;
        bundle.putAll(m122934b());
        if (SocialConstants.ACTION_ASK.equals(str)) {
            bundle.putString("type", SocialConstants.TYPE_REQUEST);
        } else if (SocialConstants.ACTION_GIFT.equals(str)) {
            bundle.putString("type", SocialConstants.TYPE_FREEGIFT);
        }
        m122995a(activity, intent, str, bundle, C30423k.m123235a().m123236a(C30420h.m123213a(), "https://imgcache.qq.com/open/mobile/request/sdk_request.html?"), iUiListener, false);
    }

    /* renamed from: a */
    private void m122995a(Activity activity, Intent intent, String str, Bundle bundle, String str2, IUiListener iUiListener, boolean z11) throws NoSuchAlgorithmException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("-->handleIntent action = ");
        sb2.append(str);
        sb2.append(", activityIntent = null ? ");
        sb2.append(intent == null);
        SLog.m123118i("openSDK_LOG.SocialApiIml", sb2.toString());
        if (intent != null) {
            m122994a(activity, intent, str, bundle, iUiListener);
            return;
        }
        C30422j c30422jM123224a = C30422j.m123224a(C30420h.m123213a(), this.f115527c.getAppId());
        if (!z11 && !c30422jM123224a.m123234b("C_LoginH5")) {
            m122929a(activity, bundle, iUiListener);
        } else {
            m122997a(activity, str, bundle, str2, iUiListener);
        }
    }

    /* renamed from: a */
    private void m122994a(Activity activity, Intent intent, String str, Bundle bundle, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.SocialApiIml", "-->handleIntentWithAgent action = " + str);
        intent.putExtra(Constants.KEY_ACTION, str);
        intent.putExtra(Constants.KEY_PARAMS, bundle);
        UIListenerManager.getInstance().setListenerWithRequestcode(11105, iUiListener);
        m122927a(activity, intent, 11105);
    }

    /* renamed from: a */
    private void m122997a(Activity activity, String str, Bundle bundle, String str2, IUiListener iUiListener) throws NoSuchAlgorithmException {
        SLog.m123118i("openSDK_LOG.SocialApiIml", "-->handleIntentWithH5 action = " + str);
        Intent intentM122935c = m122935c();
        IUiListener c30374a = new C30374a(activity, iUiListener, str, str2, bundle);
        Intent intentMo122933b = mo122933b("com.tencent.open.agent.EncryTokenActivity");
        if (intentMo122933b != null && intentM122935c != null && intentM122935c.getComponent() != null && intentMo122933b.getComponent() != null && intentM122935c.getComponent().getPackageName().equals(intentMo122933b.getComponent().getPackageName())) {
            intentMo122933b.putExtra("oauth_consumer_key", this.f115527c.getAppId());
            intentMo122933b.putExtra("openid", this.f115527c.getOpenId());
            intentMo122933b.putExtra("access_token", this.f115527c.getAccessToken());
            intentMo122933b.putExtra(Constants.KEY_ACTION, SocialConstants.ACTION_CHECK_TOKEN);
            SLog.m123118i("openSDK_LOG.SocialApiIml", "-->handleIntentWithH5--found token activity");
            UIListenerManager.getInstance().setListenerWithRequestcode(11106, c30374a);
            m122927a(activity, intentMo122933b, 11106);
            return;
        }
        SLog.m123118i("openSDK_LOG.SocialApiIml", "-->handleIntentWithH5--token activity not found");
        String strM123312g = C30426n.m123312g("tencent&sdk&qazxc***14969%%" + this.f115527c.getAccessToken() + this.f115527c.getAppId() + this.f115527c.getOpenId() + "qzone3.4");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SocialConstants.PARAM_ENCRY_EOKEN, strM123312g);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        c30374a.onComplete(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m122998a(Context context, String str, Bundle bundle, String str2, IUiListener iUiListener) {
        SLog.m123122v("openSDK_LOG.SocialApiIml", "OpenUi, showDialog --start");
        CookieSyncManager.createInstance(context);
        bundle.putString("oauth_consumer_key", this.f115527c.getAppId());
        if (this.f115527c.isSessionValid()) {
            bundle.putString("access_token", this.f115527c.getAccessToken());
        }
        String openId = this.f115527c.getOpenId();
        if (openId != null) {
            bundle.putString("openid", openId);
        }
        try {
            bundle.putString("pf", C30420h.m123213a().getSharedPreferences(Constants.PREFERENCE_PF, 0).getString("pf", Constants.DEFAULT_PF));
        } catch (Exception e11) {
            e11.printStackTrace();
            bundle.putString("pf", Constants.DEFAULT_PF);
        }
        String str3 = str2 + HttpUtils.encodeUrl(bundle);
        SLog.m123114d("openSDK_LOG.SocialApiIml", "OpenUi, showDialog TDialog");
        if (!SocialConstants.ACTION_CHALLENGE.equals(str) && !SocialConstants.ACTION_BRAG.equals(str)) {
            new TDialog(this.f115603a, str, str3, iUiListener, this.f115527c).show();
        } else {
            SLog.m123114d("openSDK_LOG.SocialApiIml", "OpenUi, showDialog PKDialog");
            new DialogC30402d(this.f115603a, str, str3, iUiListener, this.f115527c).show();
        }
    }
}
