package com.tencent.connect.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.connect.p445a.C30318a;
import com.tencent.open.TDialog;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Set;
import junit.framework.C35212b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QzoneShare extends BaseApi {
    public static final String SHARE_TO_QQ_APP_NAME = "appName";
    public static final String SHARE_TO_QQ_AUDIO_URL = "audio_url";
    public static final String SHARE_TO_QQ_EXT_INT = "cflag";
    public static final String SHARE_TO_QQ_EXT_STR = "share_qq_ext_str";
    public static final String SHARE_TO_QQ_IMAGE_LOCAL_URL = "imageLocalUrl";
    public static final String SHARE_TO_QQ_IMAGE_URL = "imageUrl";
    public static final String SHARE_TO_QQ_SITE = "site";
    public static final String SHARE_TO_QQ_SUMMARY = "summary";
    public static final String SHARE_TO_QQ_TARGET_URL = "targetUrl";
    public static final String SHARE_TO_QQ_TITLE = "title";
    public static final String SHARE_TO_QZONE_EXTMAP = "extMap";
    public static final String SHARE_TO_QZONE_KEY_TYPE = "req_type";
    public static final int SHARE_TO_QZONE_TYPE_IMAGE = 5;
    public static final int SHARE_TO_QZONE_TYPE_IMAGE_TEXT = 1;
    public static final int SHARE_TO_QZONE_TYPE_MINI_PROGRAM = 7;
    public static final int SHARE_TO_QZONE_TYPE_NO_TYPE = 0;

    /* renamed from: a */
    private boolean f115557a;

    /* renamed from: d */
    private boolean f115558d;

    /* renamed from: e */
    private boolean f115559e;

    /* renamed from: f */
    private boolean f115560f;
    public String mViaShareQzoneType;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03e6  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m122953b(Activity activity, Bundle bundle, IUiListener iUiListener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        String str2;
        String appId;
        String openIdWithCache;
        String str3;
        SLog.m123118i("openSDK_LOG.QzoneShare", "doshareToQzone() --start");
        StringBuffer stringBuffer = new StringBuffer("mqqapi://share/to_qzone?src_type=app&version=1&file_type=news");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String string = bundle.getString("title");
        String string2 = bundle.getString("summary");
        String string3 = bundle.getString("targetUrl");
        String string4 = bundle.getString("audio_url");
        int i11 = bundle.getInt("req_type", 1);
        String string5 = bundle.getString("appName");
        String string6 = bundle.getString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_APPID);
        String string7 = bundle.getString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_PATH);
        String string8 = bundle.getString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_TYPE);
        int i12 = bundle.getInt("cflag", 0);
        String string9 = bundle.getString("share_qq_ext_str");
        String string10 = "";
        try {
            Bundle bundle2 = bundle.getBundle("extMap");
            if (bundle2 != null) {
                Set<String> setKeySet = bundle2.keySet();
                JSONObject jSONObject = new JSONObject();
                for (String str4 : setKeySet) {
                    str = string9;
                    try {
                        str2 = string3;
                    } catch (Exception e11) {
                        e = e11;
                        str2 = string3;
                        SLog.m123117e("openSDK_LOG.QzoneShare", "ShareToQzone()  --error parse extmap", e);
                        appId = this.f115527c.getAppId();
                        openIdWithCache = this.f115527c.getOpenIdWithCache();
                        SLog.m123122v("openSDK_LOG.QzoneShare", "openId:" + openIdWithCache);
                        if (stringArrayList == null) {
                            str3 = openIdWithCache;
                        }
                        if (!TextUtils.isEmpty(string)) {
                        }
                        if (!TextUtils.isEmpty(string2)) {
                        }
                        if (!TextUtils.isEmpty(appId)) {
                        }
                        if (!TextUtils.isEmpty(str2)) {
                        }
                        if (!TextUtils.isEmpty(string5)) {
                        }
                        if (!C30426n.m123308e(str3)) {
                        }
                        if (!C30426n.m123308e(string4)) {
                        }
                        stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
                        if (!TextUtils.isEmpty(string6)) {
                        }
                        if (!TextUtils.isEmpty(string7)) {
                        }
                        if (!TextUtils.isEmpty(string8)) {
                        }
                        if (!C30426n.m123308e(str)) {
                        }
                        if (!TextUtils.isEmpty(string10)) {
                        }
                        stringBuffer.append("&cflag=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i12)), 2));
                        SLog.m123122v("openSDK_LOG.QzoneShare", "doshareToQzone, url: " + stringBuffer.toString());
                        C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse(stringBuffer.toString()));
                        intent.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
                        intent.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), "11", "3", Constants.VIA_SHARE_TO_QZONE, this.f115527c.getAppId(), this.mViaShareQzoneType, "", "", "0", "1", "0"));
                        if (C30426n.m123314g(activity, "4.6.0")) {
                        }
                        SLog.m123118i(SLog.TAG, "doShareToQzone() --end");
                    }
                    try {
                        jSONObject.put(str4, bundle2.get(str4));
                        string3 = str2;
                        string9 = str;
                    } catch (Exception e12) {
                        e = e12;
                        SLog.m123117e("openSDK_LOG.QzoneShare", "ShareToQzone()  --error parse extmap", e);
                        appId = this.f115527c.getAppId();
                        openIdWithCache = this.f115527c.getOpenIdWithCache();
                        SLog.m123122v("openSDK_LOG.QzoneShare", "openId:" + openIdWithCache);
                        if (stringArrayList == null) {
                        }
                        if (!TextUtils.isEmpty(string)) {
                        }
                        if (!TextUtils.isEmpty(string2)) {
                        }
                        if (!TextUtils.isEmpty(appId)) {
                        }
                        if (!TextUtils.isEmpty(str2)) {
                        }
                        if (!TextUtils.isEmpty(string5)) {
                        }
                        if (!C30426n.m123308e(str3)) {
                        }
                        if (!C30426n.m123308e(string4)) {
                        }
                        stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
                        if (!TextUtils.isEmpty(string6)) {
                        }
                        if (!TextUtils.isEmpty(string7)) {
                        }
                        if (!TextUtils.isEmpty(string8)) {
                        }
                        if (!C30426n.m123308e(str)) {
                        }
                        if (!TextUtils.isEmpty(string10)) {
                        }
                        stringBuffer.append("&cflag=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i12)), 2));
                        SLog.m123122v("openSDK_LOG.QzoneShare", "doshareToQzone, url: " + stringBuffer.toString());
                        C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        intent2.setData(Uri.parse(stringBuffer.toString()));
                        intent2.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
                        intent2.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), "11", "3", Constants.VIA_SHARE_TO_QZONE, this.f115527c.getAppId(), this.mViaShareQzoneType, "", "", "0", "1", "0"));
                        if (C30426n.m123314g(activity, "4.6.0")) {
                        }
                        SLog.m123118i(SLog.TAG, "doShareToQzone() --end");
                    }
                }
                str = string9;
                str2 = string3;
                if (setKeySet.size() > 0) {
                    string10 = jSONObject.toString();
                }
            } else {
                str = string9;
                str2 = string3;
            }
        } catch (Exception e13) {
            e = e13;
            str = string9;
        }
        appId = this.f115527c.getAppId();
        openIdWithCache = this.f115527c.getOpenIdWithCache();
        SLog.m123122v("openSDK_LOG.QzoneShare", "openId:" + openIdWithCache);
        if (stringArrayList == null || stringArrayList.size() <= 0) {
            str3 = openIdWithCache;
        } else {
            String str5 = stringArrayList.get(0);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("&image_url=");
            str3 = openIdWithCache;
            sb2.append(Base64.encodeToString(C30426n.m123319j(URLEncoder.encode(str5)), 2));
            stringBuffer.append(sb2.toString());
            if (!C30426n.m123316h(str5)) {
                String strM123281a = C30426n.m123281a(appId, activity, str5, iUiListener);
                if (!TextUtils.isEmpty(strM123281a)) {
                    stringBuffer.append("&image_uri=" + Base64.encodeToString(C30426n.m123319j(URLEncoder.encode(strM123281a)), 2));
                }
            }
        }
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&title=" + Base64.encodeToString(C30426n.m123319j(string), 2));
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&description=" + Base64.encodeToString(C30426n.m123319j(string2), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
        }
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append("&url=" + Base64.encodeToString(C30426n.m123319j(str2), 2));
        }
        if (!TextUtils.isEmpty(string5)) {
            stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(string5), 2));
        }
        if (!C30426n.m123308e(str3)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C30426n.m123319j(str3), 2));
        }
        if (!C30426n.m123308e(string4)) {
            stringBuffer.append("&audioUrl=" + Base64.encodeToString(C30426n.m123319j(string4), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
        if (!TextUtils.isEmpty(string6)) {
            stringBuffer.append("&mini_program_appid=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(string6)), 2));
        }
        if (!TextUtils.isEmpty(string7)) {
            stringBuffer.append("&mini_program_path=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(string7)), 2));
        }
        if (!TextUtils.isEmpty(string8)) {
            stringBuffer.append("&mini_program_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(string8)), 2));
        }
        if (!C30426n.m123308e(str)) {
            stringBuffer.append("&share_qq_ext_str=" + Base64.encodeToString(C30426n.m123319j(str), 2));
        }
        if (!TextUtils.isEmpty(string10)) {
            stringBuffer.append("&share_qzone_ext_str=" + Base64.encodeToString(C30426n.m123319j(string10), 2));
        }
        stringBuffer.append("&cflag=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i12)), 2));
        SLog.m123122v("openSDK_LOG.QzoneShare", "doshareToQzone, url: " + stringBuffer.toString());
        C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
        Intent intent22 = new Intent("android.intent.action.VIEW");
        intent22.setData(Uri.parse(stringBuffer.toString()));
        intent22.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
        intent22.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), "11", "3", Constants.VIA_SHARE_TO_QZONE, this.f115527c.getAppId(), this.mViaShareQzoneType, "", "", "0", "1", "0"));
        if (C30426n.m123314g(activity, "4.6.0")) {
            UIListenerManager.getInstance().setListenerWithRequestcode(11104, iUiListener);
            m122927a(activity, intent22, 11104);
            SLog.m123118i("openSDK_LOG.QzoneShare", "doShareToQzone() -- QQ Version is < 4.6.0");
        } else {
            SLog.m123118i("openSDK_LOG.QzoneShare", "doShareToQzone() -- QQ Version is > 4.6.0");
            if (UIListenerManager.getInstance().setListnerWithAction("shareToQzone", iUiListener) != null) {
                SLog.m123118i("openSDK_LOG.QzoneShare", "doShareToQzone() -- do listener onCancel()");
            }
            m122926a(activity, 10104, intent22, false);
        }
        SLog.m123118i(SLog.TAG, "doShareToQzone() --end");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x032f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void shareToQzone(Activity activity, Bundle bundle, IUiListener iUiListener) {
        String str;
        String str2;
        int i11;
        int i12;
        String str3;
        String str4;
        String str5;
        String str6;
        SLog.m123118i("openSDK_LOG.QzoneShare", "shareToQzone() -- start");
        if (C30317a.m122763a("openSDK_LOG.QzoneShare", iUiListener)) {
            return;
        }
        if (bundle == null) {
            iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_NULL_ERROR, null));
            SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() params is null");
            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_NULL_ERROR);
            return;
        }
        String string = bundle.getString("title");
        String string2 = bundle.getString("summary");
        String string3 = bundle.getString("targetUrl");
        String string4 = bundle.getString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_APPID);
        String string5 = bundle.getString(QQShare.SHARE_TO_QQ_MINI_PROGRAM_PATH);
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String strM123278a = C30426n.m123278a(activity);
        if (strM123278a != null) {
            str = string3;
            if (strM123278a.length() > 20) {
                StringBuilder sb2 = new StringBuilder();
                str2 = string4;
                sb2.append(strM123278a.substring(0, 20));
                sb2.append(C35212b.f133044f);
                strM123278a = sb2.toString();
            }
            i11 = bundle.getInt("req_type");
            SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() get SHARE_TO_QZONE_KEY_TYPE: " + i11);
            if (i11 == 1 && i11 == 5) {
                this.mViaShareQzoneType = "2";
            } else {
                this.mViaShareQzoneType = "1";
            }
            if (i11 != 1) {
                i12 = i11;
                SLog.m123116e("openSDK_LOG.QzoneShare", "-->shareToQzone, SHARE_TO_QZONE_TYPE_IMAGE_TEXT needTitle = true");
                this.f115557a = true;
                this.f115558d = false;
                this.f115559e = true;
                this.f115560f = false;
            } else {
                if (i11 == 5) {
                    iUiListener.onError(new UiError(-5, Constants.MSG_SHARE_TYPE_ERROR, null));
                    SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() error--end请选择支持的分享类型");
                    C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() 请选择支持的分享类型");
                    return;
                }
                if (i11 != 7) {
                    if (!C30426n.m123308e(string) || !C30426n.m123308e(string2)) {
                        this.f115557a = true;
                    } else {
                        if (stringArrayList == null || stringArrayList.size() == 0) {
                            str6 = "来自" + strM123278a + "的分享";
                            this.f115557a = true;
                            this.f115558d = false;
                            SLog.m123116e("openSDK_LOG.QzoneShare", "-->shareToQzone, default needTitle = true, shareType = " + i11);
                            this.f115559e = true;
                            this.f115560f = false;
                            i12 = i11;
                            str3 = str6;
                            if (C30426n.m123286a() && C30426n.m123314g(activity, "4.5.0")) {
                                iUiListener.onError(new UiError(-6, Constants.MSG_SHARE_NOSD_ERROR, null));
                                SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() sdcard is null--end");
                                C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_SHARE_NOSD_ERROR);
                                return;
                            }
                            if (this.f115557a) {
                                if (TextUtils.isEmpty(str)) {
                                    iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_TARGETURL_NULL_ERROR, null));
                                    SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() targetUrl null error--end");
                                    C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_TARGETURL_NULL_ERROR);
                                    return;
                                } else if (!C30426n.m123316h(str)) {
                                    iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_TARGETURL_ERROR, null));
                                    SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() targetUrl error--end");
                                    C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_TARGETURL_ERROR);
                                    return;
                                }
                            }
                            if (!this.f115558d) {
                                bundle.putString("title", "");
                                bundle.putString("summary", "");
                                str4 = "";
                            } else {
                                if (this.f115559e && C30426n.m123308e(str3)) {
                                    iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_TITLE_NULL_ERROR, null));
                                    SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() title is null--end");
                                    C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() title is null");
                                    return;
                                }
                                if (C30426n.m123308e(str3)) {
                                    str4 = "";
                                } else {
                                    str4 = "";
                                    if (str3.length() > 200) {
                                        str5 = null;
                                        bundle.putString("title", C30426n.m123280a(str3, 200, (String) null, (String) null));
                                    }
                                    if (!C30426n.m123308e(string2) && string2.length() > 600) {
                                        bundle.putString("summary", C30426n.m123280a(string2, 600, str5, str5));
                                    }
                                }
                                str5 = null;
                                if (!C30426n.m123308e(string2)) {
                                    bundle.putString("summary", C30426n.m123280a(string2, 600, str5, str5));
                                }
                            }
                            if (!TextUtils.isEmpty(strM123278a)) {
                                bundle.putString("appName", strM123278a);
                            }
                            if (stringArrayList == null && stringArrayList.size() != 0) {
                                int i13 = 0;
                                while (i13 < stringArrayList.size()) {
                                    String str7 = stringArrayList.get(i13);
                                    if (!C30426n.m123316h(str7) && !C30426n.m123318i(str7)) {
                                        stringArrayList.remove(i13);
                                        i13--;
                                    }
                                    i13++;
                                }
                                if (stringArrayList.size() == 0) {
                                    iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_URL_FORMAT_ERROR, null));
                                    SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() MSG_PARAM_IMAGE_URL_FORMAT_ERROR--end");
                                    C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() 非法的图片地址!");
                                    return;
                                }
                                bundle.putStringArrayList("imageUrl", stringArrayList);
                            } else if (this.f115560f) {
                                iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_ERROR, null));
                                SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() imageUrl is null -- end");
                                C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() imageUrl is null");
                                return;
                            }
                            if (C30426n.m123314g(activity, "4.6.0")) {
                                SLog.m123118i("openSDK_LOG.QzoneShare", "shareToQzone() qqver greater than 4.6.0");
                                m122953b(activity, bundle, iUiListener);
                            } else if (C30424l.m123254c(activity, "4.2.0") < 0 || C30424l.m123254c(activity, "4.6.0") >= 0) {
                                SLog.m123124w("openSDK_LOG.QzoneShare", "shareToQzone() qqver below 4.2.0, will show download dialog");
                                new TDialog(activity, "", m122925a(str4), null, this.f115527c).show();
                            } else {
                                SLog.m123124w("openSDK_LOG.QzoneShare", "shareToQzone() qqver between 4.2.0 and 4.6.0, will use qqshare");
                                QQShare qQShare = new QQShare(activity, this.f115527c);
                                if (stringArrayList != null && stringArrayList.size() > 0) {
                                    String str8 = stringArrayList.get(0);
                                    if (i12 == 5 && !C30426n.m123318i(str8)) {
                                        iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_URL_MUST_BE_LOCAL, null));
                                        SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone()手Q版本过低，纯图分享不支持网路图片");
                                        C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone()手Q版本过低，纯图分享不支持网路图片");
                                        return;
                                    }
                                    bundle.putString("imageLocalUrl", str8);
                                }
                                if (!C30426n.m123314g(activity, "4.5.0")) {
                                    bundle.putInt("cflag", 1);
                                }
                                qQShare.shareToQQ(activity, bundle, iUiListener);
                            }
                            SLog.m123118i("openSDK_LOG.QzoneShare", "shareToQzone() --end");
                        }
                        this.f115557a = false;
                    }
                    str6 = string;
                    this.f115558d = false;
                    SLog.m123116e("openSDK_LOG.QzoneShare", "-->shareToQzone, default needTitle = true, shareType = " + i11);
                    this.f115559e = true;
                    this.f115560f = false;
                    i12 = i11;
                    str3 = str6;
                    if (C30426n.m123286a()) {
                    }
                    if (this.f115557a) {
                    }
                    if (!this.f115558d) {
                    }
                    if (!TextUtils.isEmpty(strM123278a)) {
                    }
                    if (stringArrayList == null) {
                        if (this.f115560f) {
                        }
                    }
                    if (C30426n.m123314g(activity, "4.6.0")) {
                    }
                    SLog.m123118i("openSDK_LOG.QzoneShare", "shareToQzone() --end");
                }
                if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(string5)) {
                    i12 = i11;
                    iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_ERROR, "appid or path empty."));
                } else {
                    i12 = i11;
                }
                this.f115559e = false;
                this.f115560f = false;
                this.f115557a = false;
            }
            str3 = string;
            if (C30426n.m123286a()) {
            }
            if (this.f115557a) {
            }
            if (!this.f115558d) {
            }
            if (!TextUtils.isEmpty(strM123278a)) {
            }
            if (stringArrayList == null) {
            }
            if (C30426n.m123314g(activity, "4.6.0")) {
            }
            SLog.m123118i("openSDK_LOG.QzoneShare", "shareToQzone() --end");
        }
        strM123278a = bundle.getString("appName");
        str = string3;
        str2 = string4;
        i11 = bundle.getInt("req_type");
        SLog.m123116e("openSDK_LOG.QzoneShare", "shareToQzone() get SHARE_TO_QZONE_KEY_TYPE: " + i11);
        if (i11 == 1) {
            this.mViaShareQzoneType = "1";
        } else {
            this.mViaShareQzoneType = "1";
        }
        if (i11 != 1) {
        }
        str3 = string;
        if (C30426n.m123286a()) {
        }
        if (this.f115557a) {
        }
        if (!this.f115558d) {
        }
        if (!TextUtils.isEmpty(strM123278a)) {
        }
        if (stringArrayList == null) {
        }
        if (C30426n.m123314g(activity, "4.6.0")) {
        }
        SLog.m123118i("openSDK_LOG.QzoneShare", "shareToQzone() --end");
    }

    public QzoneShare(Context context, QQToken qQToken) {
        super(qQToken);
        this.mViaShareQzoneType = "";
        this.f115557a = true;
        this.f115558d = false;
        this.f115559e = false;
        this.f115560f = false;
    }

    @Override // com.tencent.connect.common.BaseApi
    public void releaseResource() {
    }
}
