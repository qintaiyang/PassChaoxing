package com.tencent.connect.avatar;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.tauth.IUiListener;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QQAvatar extends BaseApi {
    public static final String FROM_SDK_AVATAR_SET_IMAGE = "FROM_SDK_AVATAR_SET_IMAGE";

    /* renamed from: a */
    private IUiListener f115496a;

    /* renamed from: a */
    private Intent m122904a(Activity activity) {
        Intent intent = new Intent();
        intent.setClass(activity, ImageActivity.class);
        return intent;
    }

    public void setAvatar(Activity activity, Uri uri, IUiListener iUiListener, int i11) {
        if (C30317a.m122763a("QQAvatar", iUiListener)) {
            return;
        }
        IUiListener iUiListener2 = this.f115496a;
        if (iUiListener2 != null) {
            iUiListener2.onCancel();
        }
        this.f115496a = iUiListener;
        Bundle bundle = new Bundle();
        bundle.putString("picture", uri.toString());
        bundle.putInt("exitAnim", i11);
        bundle.putString("appid", this.f115527c.getAppId());
        bundle.putString("access_token", this.f115527c.getAccessToken());
        bundle.putLong("expires_in", this.f115527c.getExpireTimeInSecond());
        bundle.putString("openid", this.f115527c.getOpenId());
        Intent intentM122904a = m122904a(activity);
        Bundle bundleM123274a = C30426n.m123274a(this.f115527c.getOpenId(), Constants.VIA_SET_AVATAR, "12", "18", this.f115527c.getAppId());
        intentM122904a.putExtra(Constants.KEY_PASS_REPORT_VIA_TIMELY, true);
        intentM122904a.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, bundleM123274a);
        m122905a(activity, bundle, intentM122904a);
    }

    public void setAvatarByQQ(Activity activity, Uri uri, IUiListener iUiListener) {
        if (C30317a.m122763a("QQAvatar", iUiListener)) {
            return;
        }
        IUiListener iUiListener2 = this.f115496a;
        if (iUiListener2 != null) {
            iUiListener2.onCancel();
        }
        this.f115496a = iUiListener;
        if (!C30424l.m123252b(activity)) {
            Toast.makeText(activity.getApplicationContext(), "当前手机未安装QQ，请安装最新版QQ后再试。", 1).show();
            return;
        }
        if (C30424l.m123254c(activity, "8.0.0") < 0) {
            Toast.makeText(activity.getApplicationContext(), "当前手机QQ版本过低，不支持设置头像功能。", 1).show();
            return;
        }
        String strM123278a = C30426n.m123278a(activity);
        StringBuffer stringBuffer = new StringBuffer("mqqapi://profile/sdk_avatar_edit?");
        if (!TextUtils.isEmpty(strM123278a)) {
            if (strM123278a.length() > 20) {
                strM123278a = strM123278a.substring(0, 20) + C35212b.f133044f;
            }
            stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(strM123278a), 2));
        }
        String appId = this.f115527c.getAppId();
        String openId = this.f115527c.getOpenId();
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
        }
        if (!TextUtils.isEmpty(openId)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C30426n.m123319j(openId), 2));
        }
        String strM123295b = C30426n.m123295b(activity, uri);
        if (!TextUtils.isEmpty(strM123295b)) {
            try {
                activity.grantUriPermission("com.tencent.mobileqq", uri, 3);
                stringBuffer.append("&set_uri=" + Base64.encodeToString(C30426n.m123319j(uri.toString()), 2));
            } catch (Exception e11) {
                SLog.m123117e("QQAvatar", "Exception", e11);
            }
        }
        if (!TextUtils.isEmpty(strM123295b)) {
            stringBuffer.append("&set_path=" + Base64.encodeToString(C30426n.m123319j(strM123295b), 2));
        }
        stringBuffer.append("&sdk_version=" + Base64.encodeToString(C30426n.m123319j(Constants.SDK_VERSION), 2));
        SLog.m123122v("QQAVATAR", "-->set avatar, url: " + stringBuffer.toString());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.tencent.mobileqq");
        intent.putExtra("FROM_WHERE", FROM_SDK_AVATAR_SET_IMAGE);
        intent.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
        intent.setData(Uri.parse(stringBuffer.toString()));
        UIListenerManager.getInstance().setListenerWithRequestcode(10108, iUiListener);
        m122926a(activity, 10108, intent, false);
    }

    public void setDynamicAvatar(Activity activity, Uri uri, IUiListener iUiListener) {
        if (C30317a.m122763a("QQAvatar", iUiListener)) {
            return;
        }
        IUiListener iUiListener2 = this.f115496a;
        if (iUiListener2 != null) {
            iUiListener2.onCancel();
        }
        this.f115496a = iUiListener;
        if (!C30424l.m123252b(activity)) {
            Toast.makeText(activity.getApplicationContext(), "当前手机未安装QQ，请安装最新版QQ后再试。", 1).show();
            return;
        }
        if (C30424l.m123254c(activity, "8.0.5") < 0) {
            Toast.makeText(activity.getApplicationContext(), "当前手机QQ版本过低，不支持设置头像功能。", 1).show();
            return;
        }
        String strM123278a = C30426n.m123278a(activity);
        StringBuffer stringBuffer = new StringBuffer("mqqapi://profile/sdk_dynamic_avatar_edit?");
        if (!TextUtils.isEmpty(strM123278a)) {
            if (strM123278a.length() > 20) {
                strM123278a = strM123278a.substring(0, 20) + C35212b.f133044f;
            }
            stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(strM123278a), 2));
        }
        String appId = this.f115527c.getAppId();
        String openId = this.f115527c.getOpenId();
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
        }
        if (!TextUtils.isEmpty(openId)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C30426n.m123319j(openId), 2));
        }
        String strM123295b = C30426n.m123295b(activity, uri);
        if (!TextUtils.isEmpty(strM123295b)) {
            try {
                activity.grantUriPermission("com.tencent.mobileqq", uri, 3);
                stringBuffer.append("&video_uri=");
                stringBuffer.append(Base64.encodeToString(C30426n.m123319j(uri.toString()), 2));
            } catch (Exception e11) {
                SLog.m123117e("QQAvatar", "Exception", e11);
            }
        }
        if (!TextUtils.isEmpty(strM123295b)) {
            stringBuffer.append("&video_path=" + Base64.encodeToString(C30426n.m123319j(strM123295b), 2));
        }
        stringBuffer.append("&sdk_version=" + Base64.encodeToString(C30426n.m123319j(Constants.SDK_VERSION), 2));
        SLog.m123122v("QQAVATAR", "-->set dynamic avatar, url: " + stringBuffer.toString());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.tencent.mobileqq");
        intent.putExtra("FROM_WHERE", FROM_SDK_AVATAR_SET_IMAGE);
        intent.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
        intent.setData(Uri.parse(stringBuffer.toString()));
        UIListenerManager.getInstance().setListenerWithRequestcode(10110, iUiListener);
        m122926a(activity, 10110, intent, false);
    }

    public QQAvatar(QQToken qQToken) {
        super(qQToken);
    }

    /* renamed from: a */
    private void m122905a(Activity activity, Bundle bundle, Intent intent) {
        m122906a(bundle);
        intent.putExtra(Constants.KEY_ACTION, "action_avatar");
        intent.putExtra(Constants.KEY_PARAMS, bundle);
        UIListenerManager.getInstance().setListenerWithRequestcode(11102, this.f115496a);
        m122927a(activity, intent, 11102);
    }

    /* renamed from: a */
    private void m122906a(Bundle bundle) {
        QQToken qQToken = this.f115527c;
        if (qQToken != null) {
            bundle.putString("appid", qQToken.getAppId());
            if (this.f115527c.isSessionValid()) {
                bundle.putString(Constants.PARAM_KEY_STR, this.f115527c.getAccessToken());
                bundle.putString(Constants.PARAM_KEY_TYPE, "0x80");
            }
            String openId = this.f115527c.getOpenId();
            if (openId != null) {
                bundle.putString("hopenid", openId);
            }
            bundle.putString("platform", "androidqz");
            try {
                bundle.putString("pf", C30420h.m123213a().getSharedPreferences(Constants.PREFERENCE_PF, 0).getString("pf", Constants.DEFAULT_PF));
            } catch (Exception e11) {
                e11.printStackTrace();
                bundle.putString("pf", Constants.DEFAULT_PF);
            }
        }
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_VERSION, Constants.SDK_VERSION);
        bundle.putString("sdkp", "a");
    }
}
