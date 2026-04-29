package com.tencent.connect.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.p445a.C30318a;
import com.tencent.open.TDialog;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30426n;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import junit.framework.C35212b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QzonePublish extends BaseApi {
    public static final String HULIAN_CALL_BACK = "hulian_call_back";
    public static final String HULIAN_EXTRA_SCENE = "hulian_extra_scene";
    public static final String PUBLISH_TO_QZONE_APP_NAME = "appName";
    public static final String PUBLISH_TO_QZONE_EXTMAP = "extMap";
    public static final String PUBLISH_TO_QZONE_IMAGE_URL = "imageUrl";
    public static final String PUBLISH_TO_QZONE_KEY_TYPE = "req_type";
    public static final String PUBLISH_TO_QZONE_SUMMARY = "summary";
    public static final int PUBLISH_TO_QZONE_TYPE_PUBLISHMOOD = 3;
    public static final int PUBLISH_TO_QZONE_TYPE_PUBLISHVIDEO = 4;
    public static final String PUBLISH_TO_QZONE_VIDEO_DURATION = "videoDuration";
    public static final String PUBLISH_TO_QZONE_VIDEO_PATH = "videoPath";
    public static final String PUBLISH_TO_QZONE_VIDEO_SIZE = "videoSize";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0299  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m122952b(Activity activity, Bundle bundle, IUiListener iUiListener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        String str2;
        String string;
        String appId;
        String openId;
        String str3;
        String str4;
        Bundle bundle2;
        SLog.m123118i("openSDK_LOG.QzonePublish", "doPublishToQzone() --start");
        StringBuffer stringBuffer = new StringBuffer("mqqapi://qzone/publish?src_type=app&version=1&file_type=news");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String string2 = bundle.getString("summary");
        int i11 = bundle.getInt("req_type", 3);
        String string3 = bundle.getString("appName");
        String string4 = bundle.getString(PUBLISH_TO_QZONE_VIDEO_PATH);
        int i12 = bundle.getInt(PUBLISH_TO_QZONE_VIDEO_DURATION);
        long j11 = bundle.getLong(PUBLISH_TO_QZONE_VIDEO_SIZE);
        String str5 = "";
        try {
            bundle2 = bundle.getBundle("extMap");
        } catch (Exception e11) {
            e = e11;
            str = string2;
        }
        if (bundle2 != null) {
            Set<String> setKeySet = bundle2.keySet();
            str = string2;
            try {
                JSONObject jSONObject = new JSONObject();
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    Iterator<String> it2 = it;
                    String next = it.next();
                    if (TextUtils.isEmpty(bundle2.getString(next))) {
                        str2 = string3;
                    } else {
                        str2 = string3;
                        try {
                            jSONObject.put(next, bundle2.getString(next));
                        } catch (Exception e12) {
                            e = e12;
                            SLog.m123117e("openSDK_LOG.QzonePublish", "publishToQzone()  --error parse extmap", e);
                            appId = this.f115527c.getAppId();
                            openId = this.f115527c.getOpenId();
                            StringBuilder sb2 = new StringBuilder();
                            str3 = string;
                            sb2.append("openId:");
                            sb2.append(openId);
                            SLog.m123122v("openSDK_LOG.QzonePublish", sb2.toString());
                            if (3 == i11) {
                            }
                            if (4 == i11) {
                            }
                            String str6 = str5;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            if (!TextUtils.isEmpty(appId)) {
                            }
                            if (!TextUtils.isEmpty(str2)) {
                            }
                            if (!C30426n.m123308e(str4)) {
                            }
                            if (!TextUtils.isEmpty(str3)) {
                            }
                            stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
                            SLog.m123122v("openSDK_LOG.QzonePublish", "doPublishToQzone, url: " + stringBuffer.toString());
                            C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setPackage("com.tencent.mobileqq");
                            intent.setData(Uri.parse(stringBuffer.toString()));
                            intent.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
                            intent.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), "11", "3", Constants.VIA_SHARE_TO_QZONE, this.f115527c.getAppId(), str6, "", "", "0", "1", "0"));
                            m122926a(activity, 10104, intent, false);
                            SLog.m123118i(SLog.TAG, "doPublishToQzone() --end");
                        }
                    }
                    it = it2;
                    string3 = str2;
                }
                str2 = string3;
                string = jSONObject.length() > 0 ? jSONObject.toString() : "";
            } catch (Exception e13) {
                e = e13;
                str2 = string3;
                SLog.m123117e("openSDK_LOG.QzonePublish", "publishToQzone()  --error parse extmap", e);
                appId = this.f115527c.getAppId();
                openId = this.f115527c.getOpenId();
                StringBuilder sb22 = new StringBuilder();
                str3 = string;
                sb22.append("openId:");
                sb22.append(openId);
                SLog.m123122v("openSDK_LOG.QzonePublish", sb22.toString());
                if (3 == i11) {
                }
                if (4 == i11) {
                }
                String str62 = str5;
                if (!TextUtils.isEmpty(str)) {
                }
                if (!TextUtils.isEmpty(appId)) {
                }
                if (!TextUtils.isEmpty(str2)) {
                }
                if (!C30426n.m123308e(str4)) {
                }
                if (!TextUtils.isEmpty(str3)) {
                }
                stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
                SLog.m123122v("openSDK_LOG.QzonePublish", "doPublishToQzone, url: " + stringBuffer.toString());
                C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setPackage("com.tencent.mobileqq");
                intent2.setData(Uri.parse(stringBuffer.toString()));
                intent2.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
                intent2.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), "11", "3", Constants.VIA_SHARE_TO_QZONE, this.f115527c.getAppId(), str62, "", "", "0", "1", "0"));
                m122926a(activity, 10104, intent2, false);
                SLog.m123118i(SLog.TAG, "doPublishToQzone() --end");
            }
            appId = this.f115527c.getAppId();
            openId = this.f115527c.getOpenId();
            StringBuilder sb222 = new StringBuilder();
            str3 = string;
            sb222.append("openId:");
            sb222.append(openId);
            SLog.m123122v("openSDK_LOG.QzonePublish", sb222.toString());
            if (3 == i11 || stringArrayList == null) {
                str4 = openId;
            } else {
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                int size = stringArrayList.size();
                str4 = openId;
                int i13 = 0;
                while (i13 < size) {
                    int i14 = size;
                    stringBuffer2.append(URLEncoder.encode(stringArrayList.get(i13)));
                    String strM123281a = C30426n.m123281a(appId, activity, stringArrayList.get(i13), iUiListener);
                    if (!TextUtils.isEmpty(strM123281a)) {
                        stringBuffer3.append(URLEncoder.encode(strM123281a));
                    }
                    if (i13 != i14 - 1) {
                        stringBuffer2.append(";");
                        stringBuffer3.append(";");
                    }
                    i13++;
                    size = i14;
                }
                stringBuffer.append("&image_url=" + Base64.encodeToString(C30426n.m123319j(stringBuffer2.toString()), 2));
                if (!TextUtils.isEmpty(stringBuffer3.toString())) {
                    stringBuffer.append("&image_uri=" + Base64.encodeToString(C30426n.m123319j(stringBuffer3.toString()), 2));
                }
                str5 = "7";
            }
            if (4 == i11) {
                stringBuffer.append("&videoPath=" + Base64.encodeToString(C30426n.m123319j(string4), 2));
                String strM123281a2 = C30426n.m123281a(appId, activity, string4, iUiListener);
                if (!TextUtils.isEmpty(strM123281a2)) {
                    stringBuffer.append("&videoUri=" + Base64.encodeToString(C30426n.m123319j(strM123281a2), 2));
                }
                stringBuffer.append("&videoDuration=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i12)), 2));
                stringBuffer.append("&videoSize=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(j11)), 2));
                str5 = "8";
            }
            String str622 = str5;
            if (!TextUtils.isEmpty(str)) {
                stringBuffer.append("&description=" + Base64.encodeToString(C30426n.m123319j(str), 2));
            }
            if (!TextUtils.isEmpty(appId)) {
                stringBuffer.append("&share_id=" + appId);
            }
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(str2), 2));
            }
            if (!C30426n.m123308e(str4)) {
                stringBuffer.append("&open_id=" + Base64.encodeToString(C30426n.m123319j(str4), 2));
            }
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("&share_qzone_ext_str=" + Base64.encodeToString(C30426n.m123319j(str3), 2));
            }
            stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
            SLog.m123122v("openSDK_LOG.QzonePublish", "doPublishToQzone, url: " + stringBuffer.toString());
            C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
            Intent intent22 = new Intent("android.intent.action.VIEW");
            intent22.setPackage("com.tencent.mobileqq");
            intent22.setData(Uri.parse(stringBuffer.toString()));
            intent22.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
            intent22.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), "11", "3", Constants.VIA_SHARE_TO_QZONE, this.f115527c.getAppId(), str622, "", "", "0", "1", "0"));
            m122926a(activity, 10104, intent22, false);
            SLog.m123118i(SLog.TAG, "doPublishToQzone() --end");
        }
        str = string2;
        str2 = string3;
        appId = this.f115527c.getAppId();
        openId = this.f115527c.getOpenId();
        StringBuilder sb2222 = new StringBuilder();
        str3 = string;
        sb2222.append("openId:");
        sb2222.append(openId);
        SLog.m123122v("openSDK_LOG.QzonePublish", sb2222.toString());
        if (3 == i11) {
            str4 = openId;
        }
        if (4 == i11) {
        }
        String str6222 = str5;
        if (!TextUtils.isEmpty(str)) {
        }
        if (!TextUtils.isEmpty(appId)) {
        }
        if (!TextUtils.isEmpty(str2)) {
        }
        if (!C30426n.m123308e(str4)) {
        }
        if (!TextUtils.isEmpty(str3)) {
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
        SLog.m123122v("openSDK_LOG.QzonePublish", "doPublishToQzone, url: " + stringBuffer.toString());
        C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
        Intent intent222 = new Intent("android.intent.action.VIEW");
        intent222.setPackage("com.tencent.mobileqq");
        intent222.setData(Uri.parse(stringBuffer.toString()));
        intent222.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
        intent222.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), "11", "3", Constants.VIA_SHARE_TO_QZONE, this.f115527c.getAppId(), str6222, "", "", "0", "1", "0"));
        m122926a(activity, 10104, intent222, false);
        SLog.m123118i(SLog.TAG, "doPublishToQzone() --end");
    }

    public void publishToQzone(final Activity activity, final Bundle bundle, final IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.QzonePublish", "publishToQzone() -- start");
        if (C30317a.m122763a("openSDK_LOG.QzonePublish", iUiListener)) {
            return;
        }
        if (bundle == null) {
            iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_NULL_ERROR, null));
            SLog.m123116e("openSDK_LOG.QzonePublish", "-->publishToQzone, params is null");
            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_NULL_ERROR);
            return;
        }
        if (!C30426n.m123310f(activity)) {
            iUiListener.onError(new UiError(-15, Constants.MSG_PARAM_VERSION_TOO_LOW, null));
            SLog.m123116e("openSDK_LOG.QzonePublish", "-->publishToQzone, this is not support below qq 5.9.5");
            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "publicToQzone, this is not support below qq 5.9.5");
            new TDialog(activity, "", m122925a(""), null, this.f115527c).show();
            return;
        }
        String strM123278a = C30426n.m123278a(activity);
        int i11 = 0;
        if (strM123278a == null) {
            strM123278a = bundle.getString("appName");
        } else if (strM123278a.length() > 20) {
            strM123278a = strM123278a.substring(0, 20) + C35212b.f133044f;
        }
        if (!TextUtils.isEmpty(strM123278a)) {
            bundle.putString("appName", strM123278a);
        }
        int i12 = bundle.getInt("req_type");
        if (i12 == 3) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
            if (stringArrayList != null && stringArrayList.size() > 0) {
                while (i11 < stringArrayList.size()) {
                    if (!C30426n.m123318i(stringArrayList.get(i11))) {
                        stringArrayList.remove(i11);
                        i11--;
                    }
                    i11++;
                }
                bundle.putStringArrayList("imageUrl", stringArrayList);
            }
            m122952b(activity, bundle, iUiListener);
            SLog.m123118i("openSDK_LOG.QzonePublish", "publishToQzone() --end");
            return;
        }
        if (i12 != 4) {
            iUiListener.onError(new UiError(-5, Constants.MSG_SHARE_TYPE_ERROR, null));
            SLog.m123116e("openSDK_LOG.QzonePublish", "publishToQzone() error--end请选择支持的分享类型");
            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "publishToQzone() 请选择支持的分享类型");
            return;
        }
        final String string = bundle.getString(PUBLISH_TO_QZONE_VIDEO_PATH);
        if (!C30426n.m123318i(string)) {
            SLog.m123116e("openSDK_LOG.QzonePublish", "publishToQzone() video url invalid");
            iUiListener.onError(new UiError(-5, Constants.MSG_PUBLISH_VIDEO_ERROR, null));
            return;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tencent.connect.share.QzonePublish.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                long length = new File(string).length();
                int duration = mediaPlayer2.getDuration();
                bundle.putString(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH, string);
                bundle.putInt(QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, duration);
                bundle.putLong(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, length);
                QzonePublish.this.m122952b(activity, bundle, iUiListener);
                SLog.m123118i("openSDK_LOG.QzonePublish", "publishToQzone() --end");
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tencent.connect.share.QzonePublish.2
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer2, int i13, int i14) {
                SLog.m123116e("openSDK_LOG.QzonePublish", "publishToQzone() mediaplayer onError()");
                iUiListener.onError(new UiError(-5, Constants.MSG_PUBLISH_VIDEO_ERROR, null));
                return false;
            }
        });
        try {
            mediaPlayer.setDataSource(string);
            mediaPlayer.prepareAsync();
        } catch (Exception unused) {
            SLog.m123116e("openSDK_LOG.QzonePublish", "publishToQzone() exception(s) occurred when preparing mediaplayer");
            iUiListener.onError(new UiError(-5, Constants.MSG_PUBLISH_VIDEO_ERROR, null));
        }
    }

    public QzonePublish(Context context, QQToken qQToken) {
        super(qQToken);
    }
}
