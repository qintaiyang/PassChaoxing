package com.tencent.tauth;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.tencent.connect.api.QQAuthManage;
import com.tencent.connect.auth.C30327c;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.avatar.QQAvatar;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.connect.commonchannel.CommonChannelApi;
import com.tencent.connect.emotion.QQEmotion;
import com.tencent.connect.share.QQShare;
import com.tencent.connect.share.QzonePublish;
import com.tencent.connect.share.QzoneShare;
import com.tencent.open.SocialConstants;
import com.tencent.open.SocialOperation;
import com.tencent.open.apireq.IApiCallback;
import com.tencent.open.log.SLog;
import com.tencent.open.log.Tracer;
import com.tencent.open.miniapp.MiniApp;
import com.tencent.open.p450a.C30385f;
import com.tencent.open.p451b.C30390b;
import com.tencent.open.p453im.C30403IM;
import com.tencent.open.utils.C30419g;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30422j;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Tencent {
    public static final int REQUEST_LOGIN = 10001;
    public static boolean USE_ONE_HOUR;

    /* renamed from: c */
    private static Tencent f115844c;

    /* renamed from: d */
    private static boolean f115845d;
    public static boolean disableResetOrientation;

    /* renamed from: a */
    private final C30327c f115846a;

    /* renamed from: b */
    private String f115847b;

    /* renamed from: a */
    private static boolean m123339a(Context context, String str) {
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.tauth.AuthActivity"), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            SLog.m123116e("openSDK_LOG.Tencent", "AndroidManifest.xml 没有检测到com.tencent.tauth.AuthActivity" + (("没有在AndroidManifest.xml中检测到com.tencent.tauth.AuthActivity,请加上com.tencent.tauth.AuthActivity,并配置<data android:scheme=\"tencent" + str + "\" />,详细信息请查看官网文档.") + "\n配置示例如下: \n<activity\n     android:name=\"com.tencent.tauth.AuthActivity\"\n     android:noHistory=\"true\"\n     android:launchMode=\"singleTask\">\n<intent-filter>\n    <action android:name=\"android.intent.action.VIEW\" />\n    <category android:name=\"android.intent.category.DEFAULT\" />\n    <category android:name=\"android.intent.category.BROWSABLE\" />\n    <data android:scheme=\"tencent" + str + "\" />\n</intent-filter>\n</activity>"));
            return false;
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.Tencent", "checkManifestConfig exception", th2);
        }
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.connect.common.AssistActivity"), 128);
            return true;
        } catch (PackageManager.NameNotFoundException unused2) {
            SLog.m123116e("openSDK_LOG.Tencent", "AndroidManifest.xml 没有检测到com.tencent.connect.common.AssistActivity\n" + ("没有在AndroidManifest.xml中检测到com.tencent.connect.common.AssistActivity,请加上com.tencent.connect.common.AssistActivity,详细信息请查看官网文档.\n配置示例如下: \n<activity\n     android:name=\"com.tencent.connect.common.AssistActivity\"\n     android:screenOrientation=\"behind\"\n     android:theme=\"@android:style/Theme.Translucent.NoTitleBar\"\n     android:configChanges=\"orientation|keyboardHidden\">\n</activity>"));
            return false;
        } catch (Throwable th3) {
            SLog.m123117e("openSDK_LOG.Tencent", "checkManifestConfig exception", th3);
            return true;
        }
    }

    public static synchronized Tencent createInstance(String str, Context context, String str2) {
        Tencent tencentCreateInstance;
        try {
            tencentCreateInstance = createInstance(str, context);
            SLog.m123118i("openSDK_LOG.Tencent", "createInstance()  -- start, appId = " + str + ", authorities=" + str2);
            m123338a("createInstance_authority", "appid", str, "authorities", str2);
            if (tencentCreateInstance != null) {
                tencentCreateInstance.f115847b = str2;
            } else {
                SLog.m123118i("openSDK_LOG.Tencent", "null == tencent set mAuthorities fail");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return tencentCreateInstance;
    }

    public static Map<String, String> parseMiniParameters(Intent intent) {
        m123338a("parseMiniParameters", new Object[0]);
        HashMap map = new HashMap();
        if (intent == null) {
            SLog.m123116e("openSDK_LOG.Tencent", "parseMiniParameters null == intent");
            return map;
        }
        try {
            String stringExtra = intent.getStringExtra("appParameter");
            if (TextUtils.isEmpty(stringExtra)) {
                Uri data = intent.getData();
                if (data == null) {
                    SLog.m123114d("openSDK_LOG.Tencent", "parseMiniParameters uri==null");
                    return map;
                }
                String string = data.toString();
                if (TextUtils.isEmpty(string)) {
                    SLog.m123114d("openSDK_LOG.Tencent", "parseMiniParameters uriStr isEmpty");
                    return map;
                }
                String strSubstring = string.substring(string.lastIndexOf(63) + 1);
                if (TextUtils.isEmpty(strSubstring)) {
                    SLog.m123114d("openSDK_LOG.Tencent", "parseMiniParameters uriParam is empty");
                    return map;
                }
                SLog.m123114d("openSDK_LOG.Tencent", "parseMiniParameters uriParam=" + strSubstring);
                for (String str : strSubstring.split("&")) {
                    String[] strArrSplit = str.split("=");
                    if (strArrSplit.length == 2) {
                        map.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            } else {
                SLog.m123114d("openSDK_LOG.Tencent", "parseMiniParameters appParameter=" + stringExtra);
                JSONObject jSONObject = new JSONObject(stringExtra);
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str2 = (String) itKeys.next();
                    map.put(str2, jSONObject.getString(str2));
                }
            }
            return map;
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.Tencent", "parseMiniParameters Exception", e11);
            return map;
        }
    }

    public static void setIsPermissionGranted(boolean z11) {
        String strM123209b;
        SLog.m123118i("openSDK_LOG.Tencent", "setIsPermissionGranted, isPermissionGranted: " + z11);
        if (z11) {
            C30419g.m123206a().m123207a(C30420h.m123213a());
            strM123209b = C30419g.m123206a().m123209b();
            if (strM123209b == null || strM123209b.isEmpty()) {
                strM123209b = Build.MODEL;
            }
        } else {
            strM123209b = "";
        }
        setIsPermissionGranted(z11, strM123209b);
    }

    public void initSessionCache(JSONObject jSONObject) {
        m123338a("initSessionCache", new Object[0]);
        try {
            String string = jSONObject.getString("access_token");
            String string2 = jSONObject.getString("expires_in");
            String string3 = jSONObject.getString("openid");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                setAccessToken(string, string2);
                setOpenId(string3);
            }
            SLog.m123118i("openSDK_LOG.Tencent", "initSessionCache()");
        } catch (Exception e11) {
            SLog.m123118i("QQToken", "initSessionCache " + e11.toString());
        }
    }

    public boolean isQQInstalled(Context context) {
        boolean zM123252b = C30424l.m123252b(context);
        SLog.m123118i("openSDK_LOG.Tencent", "isQQInstalled() installed=" + zM123252b);
        m123337a("isQQInstalled", Boolean.valueOf(zM123252b));
        return zM123252b;
    }

    public int login(Activity activity, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "login() with activity, scope is " + str);
        m123338a("login_scope", Constants.PARAM_SCOPE, str);
        return this.f115846a.m122851a(activity, str, iUiListener);
    }

    public int loginServerSide(Activity activity, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "loginServerSide() with activity, scope = " + str + ",server_side");
        m123338a("loginServerSide_activity", Constants.PARAM_SCOPE, str);
        return this.f115846a.m122851a(activity, str + ",server_side", iUiListener);
    }

    public void setAvatar(Activity activity, Bundle bundle, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "setAvatar()");
        m123338a("setAvatar", new Object[0]);
        String string = bundle.getString("picture");
        new QQAvatar(this.f115846a.m122861b()).setAvatar(activity, Uri.parse(string), iUiListener, bundle.getInt("exitAnim"));
    }

    public int startIMConversation(Activity activity, String str, String str2, String str3) {
        m123338a("startIMConversation", "chatType", str, "uin", str2, Constants.PARAM_PKG_NAME, str3);
        return new C30403IM(getQQToken()).startIMConversation(activity, str, str2, str3);
    }

    public static synchronized String getAuthorities(String str) {
        m123338a("getAuthorities", "appid", str);
        if (TextUtils.isEmpty(str)) {
            SLog.m123118i("openSDK_LOG.Tencent", "TextUtils.isEmpty(appId)");
            return null;
        }
        Tencent tencent = f115844c;
        if (tencent != null) {
            return str.equals(tencent.getAppId()) ? f115844c.f115847b : "";
        }
        SLog.m123118i("openSDK_LOG.Tencent", "sInstance == null");
        return null;
    }

    public static void handleResultData(Intent intent, IUiListener iUiListener) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("handleResultData() data = null ? ");
        sb2.append(intent == null);
        sb2.append(", listener = null ? ");
        sb2.append(iUiListener == null);
        SLog.m123118i("openSDK_LOG.Tencent", sb2.toString());
        m123338a("handleResultData", new Object[0]);
        UIListenerManager.getInstance().handleDataToListener(intent, iUiListener);
    }

    public static boolean isPermissionNotGranted() {
        return !f115845d || TextUtils.isEmpty(C30419g.m123206a().m123209b());
    }

    public static boolean isSupportPushToQZone(Context context) {
        boolean z11 = C30424l.m123254c(context, "5.9.5") >= 0;
        SLog.m123118i("openSDK_LOG.Tencent", "isSupportPushToQZone() support=" + z11);
        m123337a("isSupportPushToQZone", Boolean.valueOf(z11));
        return z11;
    }

    public static boolean isSupportShareToQQ(Context context) {
        SLog.m123118i("openSDK_LOG.Tencent", "isSupportShareToQQ()");
        boolean z11 = true;
        if (C30426n.m123302c(context) && C30424l.m123243a(context, Constants.PACKAGE_QQ_PAD) != null) {
            m123337a("isSupportShareToQQ", Boolean.TRUE);
            return true;
        }
        if (C30424l.m123254c(context, "4.1") < 0 && C30424l.m123243a(context, Constants.PACKAGE_TIM) == null) {
            z11 = false;
        }
        SLog.m123118i("openSDK_LOG.Tencent", "isSupportShareToQQ() support=" + z11);
        m123337a("isSupportShareToQQ", Boolean.valueOf(z11));
        return z11;
    }

    public static boolean onActivityResultData(int i11, int i12, Intent intent, IUiListener iUiListener) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onActivityResultData() reqcode = ");
        sb2.append(i11);
        sb2.append(", resultcode = ");
        sb2.append(i12);
        sb2.append(", data = null ? ");
        sb2.append(intent == null);
        sb2.append(", listener = null ? ");
        sb2.append(iUiListener == null);
        SLog.m123118i("openSDK_LOG.Tencent", sb2.toString());
        m123338a("onActivityResultData", "requestCode", Integer.valueOf(i11), AbstractC30272b.JSON_ERRORCODE, Integer.valueOf(i12));
        return UIListenerManager.getInstance().onActivityResult(i11, i12, intent, iUiListener);
    }

    public static void resetQQAppInfoCache() {
        C30424l.m123245a("com.tencent.mobileqq");
    }

    public static void resetTimAppInfoCache() {
        C30424l.m123245a(Constants.PACKAGE_TIM);
    }

    public static void setCustomLogger(Tracer tracer) {
        SLog.m123118i("openSDK_LOG.Tencent", "setCustomLogger");
        m123338a("setCustomLogger", new Object[0]);
        SLog.getInstance().setCustomLogger(tracer);
    }

    public void bindQQGroup(Activity activity, String str, String str2, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "bindQQGroup()");
        m123338a("bindQQGroup", "organizationId", str, "organizationName", str2);
        new SocialOperation(getQQToken()).bindQQGroup(activity, str, str2, iUiListener);
    }

    public void callCommonChannelApi(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C30327c c30327c = this.f115846a;
        SLog.m123118i("openSDK_LOG.Tencent", "callCommonChannelApi ret: " + new CommonChannelApi(c30327c, c30327c.m122861b()).launchQQ(activity, bundle, iUiListener));
    }

    public void checkLogin(IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "checkLogin()");
        m123338a("checkLogin", new Object[0]);
        this.f115846a.m122858a(iUiListener);
    }

    public String getAccessToken() {
        String accessToken = this.f115846a.m122861b().getAccessToken();
        SLog.m123118i("openSDK_LOG.Tencent", "getAccessToken() accessToken = " + accessToken);
        m123338a("getAccessToken", new Object[0]);
        return accessToken;
    }

    public String getAppId() {
        String appId = this.f115846a.m122861b().getAppId();
        SLog.m123118i("openSDK_LOG.Tencent", "getAppId() appid =" + appId);
        m123337a("getAppId", appId);
        return appId;
    }

    public long getExpiresIn() {
        long expireTimeInSecond = this.f115846a.m122861b().getExpireTimeInSecond();
        SLog.m123118i("openSDK_LOG.Tencent", "getExpiresIn() expiresin= " + expireTimeInSecond);
        m123337a("getExpiresIn", Long.valueOf(expireTimeInSecond));
        return expireTimeInSecond;
    }

    public String getOpenId() {
        String openId = this.f115846a.m122861b().getOpenId();
        SLog.m123118i("openSDK_LOG.Tencent", "getOpenId() openid= " + openId);
        m123338a("getOpenId", new Object[0]);
        return openId;
    }

    public QQToken getQQToken() {
        SLog.m123118i("openSDK_LOG.Tencent", "getQQToken()");
        m123338a("getQQToken", new Object[0]);
        return this.f115846a.m122861b();
    }

    @Deprecated
    public void handleLoginData(Intent intent, IUiListener iUiListener) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("handleLoginData() data = null ? ");
        sb2.append(intent == null);
        sb2.append(", listener = null ? ");
        sb2.append(iUiListener == null);
        SLog.m123118i("openSDK_LOG.Tencent", sb2.toString());
        m123338a("handleLoginData", new Object[0]);
        UIListenerManager.getInstance().handleDataToListener(intent, iUiListener);
    }

    public boolean isSessionValid() {
        boolean zM122863c = this.f115846a.m122863c();
        SLog.m123118i("openSDK_LOG.Tencent", "isSessionValid() isvalid =" + zM122863c);
        m123337a("isSessionValid", Boolean.valueOf(zM122863c));
        return zM122863c;
    }

    public boolean isSupportSSOLogin(Activity activity) {
        SLog.m123118i("openSDK_LOG.Tencent", "isSupportSSOLogin()");
        boolean z11 = true;
        if (C30426n.m123302c(activity) && C30424l.m123243a((Context) activity, Constants.PACKAGE_QQ_PAD) != null) {
            m123337a("isSupportSSOLogin", Boolean.TRUE);
            return true;
        }
        if (C30424l.m123254c(activity, "4.1") < 0 && C30424l.m123257d(activity, "1.1") < 0) {
            z11 = false;
        }
        SLog.m123118i("openSDK_LOG.Tencent", "isSupportSSOLogin() support=" + z11);
        m123337a("isSupportSSOLogin", Boolean.valueOf(z11));
        return z11;
    }

    public void joinQQGroup(Activity activity, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "joinQQGroup()");
        m123338a("joinQQGroup", "organizationId", str);
        new SocialOperation(getQQToken()).joinGroup(activity, str, iUiListener);
    }

    public JSONObject loadSession(String str) {
        JSONObject jSONObjectLoadSession = this.f115846a.m122861b().loadSession(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("loadSession() appid ");
        sb2.append(str);
        sb2.append(", length=");
        sb2.append(jSONObjectLoadSession != null ? jSONObjectLoadSession.length() : 0);
        SLog.m123118i("openSDK_LOG.Tencent", sb2.toString());
        m123338a("loadSession", "appid", str);
        return jSONObjectLoadSession;
    }

    public int loginWithOEM(Activity activity, String str, IUiListener iUiListener, boolean z11, String str2, String str3, String str4) {
        SLog.m123118i("openSDK_LOG.Tencent", "loginWithOEM() with activity, scope = " + str);
        m123338a("loginWithOEM", Constants.PARAM_SCOPE, str, "qrcode", Boolean.valueOf(z11), "registerChannel", str2, "installChannel", str3, com.taobao.accs.common.Constants.KEY_BUSINESSID, str4);
        return this.f115846a.m122854a(activity, str, iUiListener, z11, str2, str3, str4);
    }

    public void logout(Context context) throws NumberFormatException {
        SLog.m123118i("openSDK_LOG.Tencent", "logout()");
        m123338a("logout", new Object[0]);
        this.f115846a.m122861b().setAccessToken(null, "0");
        this.f115846a.m122861b().setOpenId(null);
        this.f115846a.m122861b().removeSession(this.f115846a.m122861b().getAppId());
    }

    public void publishToQzone(Activity activity, Bundle bundle, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "publishToQzone()");
        m123338a("publishToQzone", new Object[0]);
        new QzonePublish(activity, this.f115846a.m122861b()).publishToQzone(activity, bundle, iUiListener);
    }

    public int reAuth(Activity activity, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "reAuth() with activity, scope = " + str);
        m123338a("reAuth", Constants.PARAM_SCOPE, str);
        return this.f115846a.m122860b(activity, str, iUiListener);
    }

    public void reportDAU() {
        SLog.m123118i("openSDK_LOG.Tencent", "reportDAU() ");
        m123338a("reportDAU", new Object[0]);
        this.f115846a.m122857a();
    }

    public JSONObject request(String str, Bundle bundle, String str2) throws JSONException, IOException, HttpUtils.NetworkUnavailableException, HttpUtils.HttpStatusException {
        SLog.m123118i("openSDK_LOG.Tencent", "request()");
        m123338a(SocialConstants.TYPE_REQUEST, "graphPath", str, "httpMethod", str2);
        return HttpUtils.request(this.f115846a.m122861b(), C30420h.m123213a(), str, bundle, str2);
    }

    public void requestAsync(String str, Bundle bundle, String str2, IRequestListener iRequestListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "requestAsync()");
        m123338a("requestAsync", "graphPath", str, "httpMethod", str2);
        HttpUtils.requestAsync(this.f115846a.m122861b(), C30420h.m123213a(), str, bundle, str2, iRequestListener);
    }

    public void saveSession(JSONObject jSONObject) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("saveSession() length=");
        sb2.append(jSONObject != null ? jSONObject.length() : 0);
        SLog.m123118i("openSDK_LOG.Tencent", sb2.toString());
        m123338a("saveSession", new Object[0]);
        this.f115846a.m122861b().saveSession(jSONObject);
    }

    public void setAccessToken(String str, String str2) {
        SLog.m123118i("openSDK_LOG.Tencent", "setAccessToken(), expiresIn = " + str2 + "");
        m123338a("setAccessToken", new Object[0]);
        this.f115846a.m122859a(str, str2);
    }

    public void setAvatarByQQ(Activity activity, Uri uri, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "setAvatarByQQ()");
        m123338a("setAvatarByQQ", new Object[0]);
        new QQAvatar(this.f115846a.m122861b()).setAvatarByQQ(activity, uri, iUiListener);
    }

    public void setDynamicAvatar(Activity activity, Uri uri, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "setDynamicAvatar()");
        m123338a("setDynamicAvatar", new Object[0]);
        new QQAvatar(this.f115846a.m122861b()).setDynamicAvatar(activity, uri, iUiListener);
    }

    public void setEmotions(Activity activity, ArrayList<Uri> arrayList, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "saveQQEmotions()");
        m123338a("setEmotions", new Object[0]);
        new QQEmotion(this.f115846a.m122861b()).setEmotions(activity, arrayList, iUiListener);
    }

    public void setOpenId(String str) {
        SLog.m123118i("openSDK_LOG.Tencent", "setOpenId() --start");
        m123338a("setOpenId", new Object[0]);
        this.f115846a.m122862b(C30420h.m123213a(), str);
        SLog.m123118i("openSDK_LOG.Tencent", "setOpenId() --end");
    }

    public void shareToQzone(Activity activity, Bundle bundle, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "shareToQzone()");
        m123338a("shareToQzone", new Object[0]);
        new QzoneShare(activity, this.f115846a.m122861b()).shareToQzone(activity, bundle, iUiListener);
    }

    public void startAuthManagePage(Activity activity, IApiCallback iApiCallback) {
        SLog.m123118i("openSDK_LOG.Tencent", "startAuthManagePage");
        new QQAuthManage(this.f115846a, getQQToken()).gotoManagePage(activity, iApiCallback);
    }

    public int startIMAio(Activity activity, String str, String str2) {
        SLog.m123118i("openSDK_LOG.Tencent", "startIMAio()");
        m123338a("startIMAio", "uin", str, Constants.PARAM_PKG_NAME, str2);
        return startIMConversation(activity, C30403IM.CHAT_TYPE_AIO, str, str2);
    }

    public int startIMAudio(Activity activity, String str, String str2) {
        SLog.m123118i("openSDK_LOG.Tencent", "startIMAudio()");
        m123338a("startIMAudio", "uin", str, Constants.PARAM_PKG_NAME, str2);
        return startIMConversation(activity, C30403IM.CHAT_TYPE_AUDIO_CHAT, str, str2);
    }

    public int startIMVideo(Activity activity, String str, String str2) {
        SLog.m123118i("openSDK_LOG.Tencent", "startIMVideo()");
        m123338a("startIMVideo", "uin", str, Constants.PARAM_PKG_NAME, str2);
        return startIMConversation(activity, C30403IM.CHAT_TYPE_VIDEO_CHAT, str, str2);
    }

    public int startMiniApp(Activity activity, String str, String str2, String str3) {
        SLog.m123118i("openSDK_LOG.Tencent", "startMiniApp()");
        m123338a("startMiniApp", "miniAppId", str, "miniAppPath", str2, "miniAppVersion", str3);
        return new MiniApp(getQQToken()).startMiniApp(activity, MiniApp.MINIAPP_TYPE_NORMAL, str, "21", str2, str3);
    }

    public void unBindQQGroup(Context context, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "unBindQQGroup()");
        m123338a("unBindQQGroup", "organizationId", str);
        new SocialOperation(getQQToken()).unBindGroup(context, str, iUiListener);
    }

    private Tencent(String str, Context context) {
        this.f115846a = C30327c.m122848a(str, context);
        C30390b.m123057a().m123067a(str, context);
        C30419g.m123206a().m123207a(context);
    }

    public static void resetTargetAppInfoCache() {
        C30424l.m123244a();
    }

    public boolean isReady() {
        boolean z11;
        if (isSessionValid() && getOpenId() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        SLog.m123118i("openSDK_LOG.Tencent", "isReady() --ready=" + z11);
        m123337a("isReady", Boolean.valueOf(z11));
        return z11;
    }

    public void shareToQQ(Activity activity, Bundle bundle, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "shareToQQ()");
        m123338a("shareToQQ", new Object[0]);
        if (TextUtils.isEmpty(this.f115847b)) {
            try {
                iUiListener.onWarning(-19);
            } catch (AbstractMethodError e11) {
                SLog.m123117e("openSDK_LOG.Tencent", "onWarning AbstractMethodError", e11);
            }
        }
        new QQShare(activity, this.f115846a.m122861b()).shareToQQ(activity, bundle, iUiListener);
    }

    public boolean isQQInstalled(Context context, String str) {
        boolean z11 = C30424l.m123254c(context, str) >= 0;
        SLog.m123118i("openSDK_LOG.Tencent", "isQQInstalled version[" + str + "] = " + z11);
        return z11;
    }

    public int login(Activity activity, IUiListener iUiListener, Map<String, Object> map) {
        SLog.m123118i("openSDK_LOG.Tencent", "login activity with params");
        m123338a("login_param", new Object[0]);
        return this.f115846a.m122850a(activity, iUiListener, map);
    }

    public int loginServerSide(Fragment fragment, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "loginServerSide() with fragment, scope = " + str + ",server_side");
        m123338a("loginServerSide_fragment", Constants.PARAM_SCOPE, str);
        return this.f115846a.m122855a(fragment, str + ",server_side", iUiListener, "");
    }

    public static synchronized Tencent createInstance(String str, Context context) {
        C30420h.m123215a(context.getApplicationContext());
        SLog.m123118i("openSDK_LOG.Tencent", "createInstance()  -- start, appId = " + str);
        if (TextUtils.isEmpty(str)) {
            SLog.m123116e("openSDK_LOG.Tencent", "appId should not be empty!");
            return null;
        }
        Tencent tencent = f115844c;
        if (tencent == null) {
            f115844c = new Tencent(str, context);
        } else if (!str.equals(tencent.getAppId())) {
            f115844c.logout(context);
            f115844c = new Tencent(str, context);
        }
        if (!m123339a(context, str)) {
            return null;
        }
        m123338a("createInstance", "appid", str);
        C30385f.m123036a().m123043a(C30422j.m123224a(context, str));
        SLog.m123118i("openSDK_LOG.Tencent", "createInstance()  -- end");
        return f115844c;
    }

    public int login(Activity activity, String str, IUiListener iUiListener, boolean z11) {
        SLog.m123118i("openSDK_LOG.Tencent", "login() with activity, scope is " + str);
        m123338a("login_qrcode", Constants.PARAM_SCOPE, str, "qrcode", Boolean.valueOf(z11));
        return this.f115846a.m122853a(activity, str, iUiListener, z11);
    }

    public void setAvatar(Activity activity, Bundle bundle, IUiListener iUiListener, int i11, int i12) {
        SLog.m123118i("openSDK_LOG.Tencent", "setAvatar()");
        m123338a("setAvatar_anim", new Object[0]);
        bundle.putInt("exitAnim", i12);
        activity.overridePendingTransition(i11, 0);
        setAvatar(activity, bundle, iUiListener);
    }

    public static void setIsPermissionGranted(boolean z11, String str) {
        SLog.m123118i("openSDK_LOG.Tencent", "setIsPermissionGranted, isPermissionGranted: " + z11 + ", model = " + str);
        if (!z11) {
            str = null;
        } else if (str == null || str.trim().isEmpty()) {
            SLog.m123116e("openSDK_LOG.Tencent", "setIsPermissionGranted error! model= [" + str + "]");
            str = "unknown";
        }
        f115845d = z11;
        C30419g.m123206a().m123208a(C30420h.m123213a(), str);
    }

    public int login(Fragment fragment, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.Tencent", "login() with fragment, scope is " + str);
        m123338a("login_fragment_scope", Constants.PARAM_SCOPE, str);
        return this.f115846a.m122855a(fragment, str, iUiListener, "");
    }

    public int login(Fragment fragment, String str, IUiListener iUiListener, boolean z11) {
        SLog.m123118i("openSDK_LOG.Tencent", "login() with fragment, scope is " + str);
        m123338a("login_fragment_scope_qrcode", Constants.PARAM_SCOPE, str, "qrcode", Boolean.valueOf(z11));
        return this.f115846a.m122856a(fragment, str, iUiListener, "", z11);
    }

    /* renamed from: a */
    private static void m123338a(String str, Object... objArr) {
        C30390b.m123057a().m123069a(str, m123336a(objArr));
    }

    /* renamed from: a */
    private static String m123336a(Object... objArr) {
        if (objArr == null || objArr.length == 0 || objArr.length % 2 != 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int length = objArr.length;
        for (int i11 = 0; i11 < length; i11 += 2) {
            if (i11 > 0) {
                sb2.append('|');
            }
            sb2.append(objArr[i11]);
            sb2.append(':');
            sb2.append(objArr[i11 + 1]);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static void m123337a(String str, Object obj) {
        C30390b.m123057a().m123068a(str, obj);
    }
}
