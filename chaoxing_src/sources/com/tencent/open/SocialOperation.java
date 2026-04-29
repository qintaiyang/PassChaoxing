package com.tencent.open;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.accs.utl.BaseMonitor;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SocialOperation extends BaseApi {
    public static final String GAME_FRIEND_ADD_MESSAGE = "add_msg";
    public static final String GAME_FRIEND_LABEL = "friend_label";
    public static final String GAME_FRIEND_OPENID = "fopen_id";
    public static final String GAME_SIGNATURE = "signature";
    public static final String GAME_UNION_ID = "unionid";
    public static final String GAME_UNION_NAME = "union_name";
    public static final String GAME_ZONE_ID = "zoneid";

    public void bindQQGroup(final Activity activity, String str, String str2, final IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.GameAppOperation", "-->bindQQGroup()  -- start");
        if (C30317a.m122763a("openSDK_LOG.GameAppOperation", iUiListener)) {
            return;
        }
        if (activity == null) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, activity is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1001, "param acitivty is null", "activity param of api can not be null."));
                return;
            }
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("mqqapi://opensdk/bind_group?src_type=app&version=1");
        String appId = this.f115527c.getAppId();
        if (TextUtils.isEmpty(appId)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, appId is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1003, "appid is null", "please login."));
                return;
            }
            return;
        }
        String openId = this.f115527c.getOpenId();
        if (TextUtils.isEmpty(openId)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, openid is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1004, "openid params is null", "please login."));
                return;
            }
            return;
        }
        String strM123278a = C30426n.m123278a(activity);
        if (TextUtils.isEmpty(strM123278a)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, appname is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1005, "appName params is null", ""));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, organization id is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1006, "organizationId params is null", ""));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->bindQQGroup, organization name is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1007, "organizationName params is null", ""));
                return;
            }
            return;
        }
        stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(strM123278a), 2));
        stringBuffer.append("&organization_id=" + Base64.encodeToString(C30426n.m123319j(str), 2));
        stringBuffer.append("&organization_name=" + Base64.encodeToString(C30426n.m123319j(str2), 2));
        stringBuffer.append("&openid=" + Base64.encodeToString(C30426n.m123319j(openId), 2));
        stringBuffer.append("&appid=" + Base64.encodeToString(C30426n.m123319j(appId), 2));
        stringBuffer.append("&sdk_version=" + Base64.encodeToString(C30426n.m123319j(Constants.SDK_VERSION), 2));
        stringBuffer.append("&app_name_url_encode=" + C30426n.m123309f(Base64.encodeToString(C30426n.m123319j(strM123278a), 2)));
        stringBuffer.append("&organization_name_url_encode=" + C30426n.m123309f(Base64.encodeToString(C30426n.m123319j(str2), 2)));
        SLog.m123122v("openSDK_LOG.GameAppOperation", "-->bindQQGroup, url: " + stringBuffer.toString());
        Uri uri = Uri.parse(stringBuffer.toString());
        final Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.setPackage("com.tencent.mobileqq");
        if (C30424l.m123254c(activity, "8.1.0") < 0) {
            SLog.m123124w("openSDK_LOG.GameAppOperation", "-->bind group, there is no activity, show download page.");
            m123000a(activity);
            return;
        }
        DefaultUiListener defaultUiListener = new DefaultUiListener() { // from class: com.tencent.open.SocialOperation.3
            @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
            public void onComplete(Object obj) {
                SLog.m123124w("openSDK_LOG.GameAppOperation", "-->bind group resp is: " + obj);
                if (obj == null) {
                    IUiListener iUiListener2 = iUiListener;
                    if (iUiListener2 != null) {
                        iUiListener2.onError(new UiError(4001, "服务端错误，请稍后重试", "资格检查回包为null。"));
                        return;
                    }
                    return;
                }
                if (((JSONObject) obj).optInt(BaseMonitor.ALARM_POINT_BIND) == 1) {
                    IUiListener iUiListener3 = iUiListener;
                    if (iUiListener3 != null) {
                        iUiListener3.onError(new UiError(3002, "该群已绑定！", "绑定过的群不能再次绑定。"));
                    }
                    SLog.m123118i("openSDK_LOG.GameAppOperation", "-->bindQQGroup() binded return.");
                    return;
                }
                try {
                    SocialOperation.this.m122926a(activity, 10112, intent, false);
                } catch (Exception e11) {
                    SLog.m123117e("openSDK_LOG.GameAppOperation", "-->bind group, start activity exception.", e11);
                    SocialOperation.this.m123000a(activity);
                }
            }

            @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
            public void onError(UiError uiError) {
                SLog.m123122v("openSDK_LOG.GameAppOperation", "-->bindQQGroup, error: " + uiError);
                IUiListener iUiListener2 = iUiListener;
                if (iUiListener2 != null) {
                    iUiListener2.onError(uiError);
                }
            }

            @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
            public void onCancel() {
            }
        };
        Bundle bundleM122924a = m122924a();
        bundleM122924a.putString("appid", appId);
        bundleM122924a.putString("orgid", str);
        HttpUtils.requestAsync(this.f115527c, activity, "https://openmobile.qq.com/cgi-bin/qunopensdk/check_group", bundleM122924a, "GET", new BaseApi.TempRequestListener(defaultUiListener));
        SLog.m123118i("openSDK_LOG.GameAppOperation", "-->bindQQGroup() do.");
    }

    public void joinGroup(final Activity activity, String str, final IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.GameAppOperation", "joinQQGroup()");
        if (C30317a.m122763a("openSDK_LOG.GameAppOperation", iUiListener)) {
            return;
        }
        if (activity == null) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->joinGroup, activity is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1001, "param acitivty is null", "activity param of api can not be null."));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->joinGroup, params is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1006, "param organizationId is null", "organizationId param of api can not be null."));
                return;
            }
            return;
        }
        final Intent intent = new Intent();
        String appId = this.f115527c.getAppId();
        if (TextUtils.isEmpty(appId)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->joinGroup, appid is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1003, "appid is null", "appid is null, please login."));
                return;
            }
            return;
        }
        String openId = this.f115527c.getOpenId();
        if (TextUtils.isEmpty(openId)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->joinGroup, openid is empty.");
            if (iUiListener != null) {
                iUiListener.onError(new UiError(1004, "openid is null", "openid is null, please login."));
                return;
            }
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("mqqapi://opensdk/join_group?src_type=app&version=1");
        stringBuffer.append("&openid=" + Base64.encodeToString(C30426n.m123319j(openId), 2));
        stringBuffer.append("&appid=" + Base64.encodeToString(C30426n.m123319j(appId), 2));
        stringBuffer.append("&organization_id=" + Base64.encodeToString(C30426n.m123319j(str), 2));
        stringBuffer.append("&sdk_version=" + Base64.encodeToString(C30426n.m123319j(Constants.SDK_VERSION), 2));
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.setPackage("com.tencent.mobileqq");
        if (C30424l.m123254c(activity, "8.1.0") < 0) {
            SLog.m123124w("openSDK_LOG.GameAppOperation", "-->bind group, there is no activity, show download page.");
            m123000a(activity);
            return;
        }
        DefaultUiListener defaultUiListener = new DefaultUiListener() { // from class: com.tencent.open.SocialOperation.2
            @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
            public void onComplete(Object obj) {
                SLog.m123124w("openSDK_LOG.GameAppOperation", "-->join group resp is: " + obj);
                if (obj == null) {
                    IUiListener iUiListener2 = iUiListener;
                    if (iUiListener2 != null) {
                        iUiListener2.onError(new UiError(4001, "服务端错误，请稍后重试", "资格检查回包为null。"));
                        return;
                    }
                    return;
                }
                if (((JSONObject) obj).optInt(BaseMonitor.ALARM_POINT_BIND) != 1) {
                    IUiListener iUiListener3 = iUiListener;
                    if (iUiListener3 != null) {
                        iUiListener3.onError(new UiError(3003, "该组织未绑群，无法加入", "该组织未绑群，无法加入。"));
                        return;
                    }
                    return;
                }
                try {
                    SocialOperation.this.m122926a(activity, 10111, intent, false);
                } catch (Exception e11) {
                    SLog.m123117e("openSDK_LOG.GameAppOperation", "-->join group, start activity exception.", e11);
                    SocialOperation.this.m123000a(activity);
                }
            }

            @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
            public void onError(UiError uiError) {
                SLog.m123122v("openSDK_LOG.GameAppOperation", "-->joinQQGroup, error: " + uiError);
                IUiListener iUiListener2 = iUiListener;
                if (iUiListener2 != null) {
                    iUiListener2.onError(uiError);
                }
            }

            @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
            public void onCancel() {
            }
        };
        Bundle bundleM122924a = m122924a();
        bundleM122924a.putString("appid", appId);
        bundleM122924a.putString("orgid", str);
        HttpUtils.requestAsync(this.f115527c, activity, "https://openmobile.qq.com/cgi-bin/qunopensdk/check_group", bundleM122924a, "GET", new BaseApi.TempRequestListener(defaultUiListener));
        SLog.m123118i("openSDK_LOG.GameAppOperation", "-->joinQQGroup() do.");
    }

    public void makeFriend(Activity activity, Bundle bundle) {
        SLog.m123118i("openSDK_LOG.GameAppOperation", "-->makeFriend()  -- start");
        if (C30317a.m122763a("openSDK_LOG.GameAppOperation", null)) {
            return;
        }
        if (bundle == null) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->makeFriend params is null");
            C30393e.m123074a().m123076a(this.f115527c.getOpenId(), this.f115527c.getAppId(), Constants.VIA_MAKE_FRIEND, "14", "18", "1");
            return;
        }
        String string = bundle.getString(GAME_FRIEND_OPENID);
        if (TextUtils.isEmpty(string)) {
            SLog.m123116e("openSDK_LOG.GameAppOperation", "-->make friend, fOpenid is empty.");
            C30393e.m123074a().m123076a(this.f115527c.getOpenId(), this.f115527c.getAppId(), Constants.VIA_MAKE_FRIEND, "14", "18", "1");
            return;
        }
        String string2 = bundle.getString(GAME_FRIEND_LABEL);
        String string3 = bundle.getString(GAME_FRIEND_ADD_MESSAGE);
        String strM123278a = C30426n.m123278a(activity);
        String openId = this.f115527c.getOpenId();
        String appId = this.f115527c.getAppId();
        SLog.m123122v("openSDK_LOG.GameAppOperation", "-->make friend, fOpenid: " + string + " | label: " + string2 + " | message: " + string3 + " | openid: " + openId + " | appid:" + appId);
        StringBuffer stringBuffer = new StringBuffer("mqqapi://gamesdk/add_friend?src_type=app&version=1");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("&fopen_id=");
        sb2.append(Base64.encodeToString(C30426n.m123319j(string), 2));
        stringBuffer.append(sb2.toString());
        if (!TextUtils.isEmpty(openId)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C30426n.m123319j(openId), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&app_id=" + appId);
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&friend_label=" + Base64.encodeToString(C30426n.m123319j(string2), 2));
        }
        if (!TextUtils.isEmpty(string3)) {
            stringBuffer.append("&add_msg=" + Base64.encodeToString(C30426n.m123319j(string3), 2));
        }
        if (!TextUtils.isEmpty(strM123278a)) {
            stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(strM123278a), 2));
        }
        SLog.m123122v("openSDK_LOG.GameAppOperation", "-->make friend, url: " + stringBuffer.toString());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        if (C30426n.m123311f(activity, "5.1.0")) {
            SLog.m123124w("openSDK_LOG.GameAppOperation", "-->make friend, there is no activity.");
            m123000a(activity);
            C30393e.m123074a().m123076a(this.f115527c.getOpenId(), this.f115527c.getAppId(), Constants.VIA_MAKE_FRIEND, "14", "18", "1");
        } else {
            SLog.m123118i("openSDK_LOG.GameAppOperation", "-->makeFriend target activity found, qqver greater than 5.1.0");
            try {
                activity.startActivity(intent);
                C30393e.m123074a().m123076a(this.f115527c.getOpenId(), this.f115527c.getAppId(), Constants.VIA_MAKE_FRIEND, "14", "18", "0");
            } catch (Exception e11) {
                SLog.m123117e("openSDK_LOG.GameAppOperation", "-->make friend, start activity exception.", e11);
                m123000a(activity);
                C30393e.m123074a().m123076a(this.f115527c.getOpenId(), this.f115527c.getAppId(), Constants.VIA_MAKE_FRIEND, "14", "18", "1");
            }
        }
        SLog.m123118i("openSDK_LOG.GameAppOperation", "-->makeFriend()  -- end");
    }

    public SocialOperation(QQToken qQToken) {
        super(qQToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m123000a(Activity activity) {
        m123001a(activity, "");
    }

    public void unBindGroup(Context context, String str, final IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.GameAppOperation", "unBindQQGroup()");
        if (!C30317a.m122763a("openSDK_LOG.GameAppOperation", iUiListener)) {
            if (context == null) {
                SLog.m123116e("openSDK_LOG.GameAppOperation", "-->uinBindGroup, activity is empty.");
                if (iUiListener != null) {
                    iUiListener.onError(new UiError(1001, "param acitivty is null", "activity param of api can not be null."));
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(str)) {
                SLog.m123116e("openSDK_LOG.GameAppOperation", "-->unBindGroup, params is empty.");
                if (iUiListener != null) {
                    iUiListener.onError(new UiError(1006, "param organizationId is null", "organizationId param of api can not be null."));
                    return;
                }
                return;
            }
            String appId = this.f115527c.getAppId();
            if (TextUtils.isEmpty(appId)) {
                SLog.m123116e("openSDK_LOG.GameAppOperation", "-->unBindGroup, appid is empty.");
                if (iUiListener != null) {
                    iUiListener.onError(new UiError(1003, "param appId is null", "appid is null please login."));
                    return;
                }
                return;
            }
            DefaultUiListener defaultUiListener = new DefaultUiListener() { // from class: com.tencent.open.SocialOperation.1
                @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
                public void onComplete(Object obj) {
                    SLog.m123124w("openSDK_LOG.GameAppOperation", "-->unbind group resp is: " + obj);
                    if (obj == null) {
                        IUiListener iUiListener2 = iUiListener;
                        if (iUiListener2 != null) {
                            iUiListener2.onError(new UiError(4001, "服务端错误，请稍后重试", "资格检查回包为null。"));
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    IUiListener iUiListener3 = iUiListener;
                    if (iUiListener3 != null) {
                        iUiListener3.onComplete(jSONObject);
                    }
                }

                @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
                public void onError(UiError uiError) {
                    SLog.m123122v("openSDK_LOG.GameAppOperation", "-->unbindQQGroup, error: " + uiError);
                    IUiListener iUiListener2 = iUiListener;
                    if (iUiListener2 != null) {
                        iUiListener2.onError(uiError);
                    }
                }

                @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
                public void onCancel() {
                }
            };
            Bundle bundleM122924a = m122924a();
            bundleM122924a.putString("appid", appId);
            bundleM122924a.putString("orgid", str);
            HttpUtils.requestAsync(this.f115527c, context, "https://openmobile.qq.com/cgi-bin/qunopensdk/unbind", bundleM122924a, "GET", new BaseApi.TempRequestListener(defaultUiListener));
            SLog.m123118i("openSDK_LOG.GameAppOperation", "-->unBindQQGroup() do.");
        }
    }

    /* renamed from: a */
    private void m123001a(Activity activity, String str) {
        new TDialog(activity, "", m122925a(str), null, this.f115527c).show();
    }
}
