package com.tencent.connect.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.liulishuo.okdownload.core.download.C28841g;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.connect.p445a.C30318a;
import com.tencent.open.TDialog;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.utils.C30416d;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.InterfaceC30417e;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QQShare extends BaseApi {
    public static final int QQ_SHARE_SUMMARY_MAX_LENGTH = 512;
    public static final int QQ_SHARE_TITLE_MAX_LENGTH = 128;
    public static final String SHARE_TO_QQ_APP_NAME = "appName";
    public static final String SHARE_TO_QQ_ARK_INFO = "share_to_qq_ark_info";
    public static final String SHARE_TO_QQ_AUDIO_URL = "audio_url";
    public static final String SHARE_TO_QQ_EXT_INT = "cflag";
    public static final String SHARE_TO_QQ_EXT_STR = "share_qq_ext_str";
    public static final int SHARE_TO_QQ_FLAG_QZONE_AUTO_OPEN = 1;
    public static final int SHARE_TO_QQ_FLAG_QZONE_ITEM_HIDE = 2;
    public static final String SHARE_TO_QQ_GAME_MESSAGE_EXT = "game_message_ext";
    public static final String SHARE_TO_QQ_GAME_TAG_NAME = "game_tag_name";
    public static final String SHARE_TO_QQ_IMAGE_LOCAL_URL = "imageLocalUrl";
    public static final String SHARE_TO_QQ_IMAGE_URL = "imageUrl";
    public static final String SHARE_TO_QQ_KEY_TYPE = "req_type";
    public static final int SHARE_TO_QQ_MINI_PROGRAM = 7;
    public static final String SHARE_TO_QQ_MINI_PROGRAM_APPID = "mini_program_appid";
    public static final String SHARE_TO_QQ_MINI_PROGRAM_PATH = "mini_program_path";
    public static final String SHARE_TO_QQ_MINI_PROGRAM_TYPE = "mini_program_type";
    public static final String SHARE_TO_QQ_SITE = "site";
    public static final String SHARE_TO_QQ_SUMMARY = "summary";
    public static final String SHARE_TO_QQ_TARGET_URL = "targetUrl";
    public static final String SHARE_TO_QQ_TITLE = "title";
    public static final int SHARE_TO_QQ_TYPE_AUDIO = 2;
    public static final int SHARE_TO_QQ_TYPE_DEFAULT = 1;
    public static final int SHARE_TO_QQ_TYPE_IMAGE = 5;
    public String mViaShareQQType;

    /* renamed from: b */
    private void m122945b(final Activity activity, final Bundle bundle, final IUiListener iUiListener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SLog.m123118i("openSDK_LOG.QQShare", "shareToMobileQQ() -- start.");
        String string = bundle.getString("imageUrl");
        final String string2 = bundle.getString("title");
        final String string3 = bundle.getString("summary");
        SLog.m123122v("openSDK_LOG.QQShare", "shareToMobileQQ -- imageUrl: " + string);
        if (TextUtils.isEmpty(string)) {
            if (bundle.getInt("req_type", 1) == 5) {
                m122947c(activity, bundle, iUiListener);
            } else {
                m122948d(activity, bundle, iUiListener);
            }
        } else if (!C30426n.m123316h(string)) {
            bundle.putString("imageUrl", null);
            if (C30426n.m123311f(activity, "4.3.0")) {
                SLog.m123114d("openSDK_LOG.QQShare", "shareToMobileQQ -- QQ Version is < 4.3.0 ");
                m122948d(activity, bundle, iUiListener);
            } else {
                SLog.m123114d("openSDK_LOG.QQShare", "shareToMobileQQ -- QQ Version is > 4.3.0:isAppSpecificDir=" + C30426n.m123322m(string));
                C30346a.m122958a(activity, string, new InterfaceC30417e() { // from class: com.tencent.connect.share.QQShare.2
                    @Override // com.tencent.open.utils.InterfaceC30417e
                    /* renamed from: a */
                    public void mo122949a(int i11, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        if (i11 == 0) {
                            bundle.putString("imageLocalUrl", str);
                        } else if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3)) {
                            IUiListener iUiListener2 = iUiListener;
                            if (iUiListener2 != null) {
                                iUiListener2.onError(new UiError(-6, Constants.MSG_SHARE_GETIMG_ERROR, null));
                                SLog.m123116e("openSDK_LOG.QQShare", "shareToMobileQQ -- error: 获取分享图片失败!");
                            }
                            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, ((BaseApi) QQShare.this).f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_SHARE_GETIMG_ERROR);
                            return;
                        }
                        QQShare.this.m122948d(activity, bundle, iUiListener);
                    }

                    @Override // com.tencent.open.utils.InterfaceC30417e
                    /* renamed from: a */
                    public void mo122950a(int i11, ArrayList<String> arrayList) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        if (i11 == 0) {
                            bundle.putStringArrayList("imageLocalUrlArray", arrayList);
                        } else if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3)) {
                            IUiListener iUiListener2 = iUiListener;
                            if (iUiListener2 != null) {
                                iUiListener2.onError(new UiError(-6, Constants.MSG_SHARE_GETIMG_ERROR, null));
                                SLog.m123116e("openSDK_LOG.QQShare", "shareToMobileQQ -- error: 获取分享图片失败!");
                            }
                            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, ((BaseApi) QQShare.this).f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_SHARE_GETIMG_ERROR);
                            return;
                        }
                        QQShare.this.m122948d(activity, bundle, iUiListener);
                    }
                });
            }
        } else if (C30426n.m123311f(activity, "4.3.0")) {
            new C30416d(activity).m123201a(string, new InterfaceC30417e() { // from class: com.tencent.connect.share.QQShare.1
                @Override // com.tencent.open.utils.InterfaceC30417e
                /* renamed from: a */
                public void mo122950a(int i11, ArrayList<String> arrayList) {
                }

                @Override // com.tencent.open.utils.InterfaceC30417e
                /* renamed from: a */
                public void mo122949a(int i11, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    if (i11 == 0) {
                        bundle.putString("imageLocalUrl", str);
                    } else if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3)) {
                        IUiListener iUiListener2 = iUiListener;
                        if (iUiListener2 != null) {
                            iUiListener2.onError(new UiError(-6, Constants.MSG_SHARE_GETIMG_ERROR, null));
                            SLog.m123116e("openSDK_LOG.QQShare", "shareToMobileQQ -- error: 获取分享图片失败!");
                        }
                        C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, ((BaseApi) QQShare.this).f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_SHARE_GETIMG_ERROR);
                        return;
                    }
                    QQShare.this.m122948d(activity, bundle, iUiListener);
                }
            });
        } else {
            m122948d(activity, bundle, iUiListener);
        }
        SLog.m123118i("openSDK_LOG.QQShare", "shareToMobileQQ() -- end");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d2  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m122947c(Activity activity, Bundle bundle, IUiListener iUiListener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        String string = bundle.getString("imageLocalUrl");
        String str2 = null;
        if (new File(string).length() >= C28841g.f108546e) {
            if (iUiListener != null) {
                iUiListener.onError(new UiError(-16, Constants.MSG_SHARE_IMAGE_TOO_LARGE_ERROR, null));
            }
            SLog.m123116e("openSDK_LOG.QQShare", "doShareImageToQQ -- error: 图片太大，请压缩到5M内再分享!");
            return;
        }
        File fileM123214a = C30420h.m123214a("Images");
        if (fileM123214a != null) {
            str2 = fileM123214a.getAbsolutePath() + File.separator + Constants.QQ_SHARE_TEMP_DIR;
        } else {
            SLog.m123118i("openSDK_LOG.QQShare", "doShareImageToQQ() getExternalFilesDir return null");
        }
        File file = new File(string);
        String absolutePath = file.getAbsolutePath();
        String name = file.getName();
        boolean zM123322m = C30426n.m123322m(absolutePath);
        SLog.m123118i("openSDK_LOG.QQShare", "doShareImageToQQ() check file: isAppSpecificDir=" + zM123322m + ",fileDir=" + absolutePath);
        ArrayList<String> arrayList = new ArrayList<>(2);
        if (!zM123322m && !TextUtils.isEmpty(str2)) {
            str = str2 + File.separator + name;
            boolean zM123288a = C30426n.m123288a((Context) activity, absolutePath, str);
            SLog.m123118i("openSDK_LOG.QQShare", "doShareImageToQQ() sd permission not denied. copy to app specific:" + str + ",isSuccess=" + zM123288a);
            if (!zM123288a) {
                str = absolutePath;
            }
        }
        arrayList.add(absolutePath);
        arrayList.add(str);
        SLog.m123118i("openSDK_LOG.QQShare", "doShareImageToQQ() destFilePaths=[" + arrayList.get(0) + "," + arrayList.get(1) + "]");
        bundle.putStringArrayList("imageLocalUrlArray", arrayList);
        m122948d(activity, bundle, iUiListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m122948d(Activity activity, Bundle bundle, IUiListener iUiListener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SLog.m123118i("openSDK_LOG.QQShare", "doShareToQQ() -- start");
        StringBuffer stringBuffer = new StringBuffer("mqqapi://share/to_fri?src_type=app&version=1&file_type=news");
        String string = bundle.getString("imageUrl");
        String string2 = bundle.getString("title");
        String string3 = bundle.getString("summary");
        String string4 = bundle.getString("targetUrl");
        String string5 = bundle.getString("audio_url");
        int i11 = bundle.getInt("req_type", 1);
        String string6 = bundle.getString(SHARE_TO_QQ_ARK_INFO);
        String string7 = bundle.getString(SHARE_TO_QQ_MINI_PROGRAM_APPID);
        String string8 = bundle.getString(SHARE_TO_QQ_MINI_PROGRAM_PATH);
        String string9 = bundle.getString(SHARE_TO_QQ_MINI_PROGRAM_TYPE);
        int i12 = bundle.getInt("cflag", 0);
        String string10 = bundle.getString("share_qq_ext_str");
        String strM123278a = C30426n.m123278a(activity);
        if (strM123278a == null) {
            strM123278a = bundle.getString("appName");
        }
        String str = strM123278a;
        String string11 = bundle.getString("imageLocalUrl");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageLocalUrlArray");
        String appId = this.f115527c.getAppId();
        String openIdWithCache = this.f115527c.getOpenIdWithCache();
        SLog.m123118i("openSDK_LOG.QQShare", "doShareToQQ -- openid: " + openIdWithCache + ",appName=" + str);
        if (stringArrayList != null && stringArrayList.size() >= 2) {
            String str2 = stringArrayList.get(0);
            if (str2 == null) {
                str2 = "";
            }
            stringBuffer.append("&file_data=" + Base64.encodeToString(C30426n.m123319j(str2), 2));
            String str3 = stringArrayList.get(1);
            if (i11 == 7 && !TextUtils.isEmpty(str3) && C30424l.m123254c(activity, "8.3.3") < 0) {
                SLog.m123116e("openSDK_LOG.QQShare", "doShareToQQ() share to mini program set file uri empty");
                str3 = null;
            }
            Uri uriM123271a = C30426n.m123271a(activity, appId, str3);
            if (uriM123271a != null) {
                stringBuffer.append("&file_uri=");
                stringBuffer.append(Base64.encodeToString(C30426n.m123319j(uriM123271a.toString()), 2));
            }
        } else if (!TextUtils.isEmpty(string11)) {
            stringBuffer.append("&file_data=" + Base64.encodeToString(C30426n.m123319j(string11), 2));
        }
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&image_url=" + Base64.encodeToString(C30426n.m123319j(string), 2));
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&title=" + Base64.encodeToString(C30426n.m123319j(string2), 2));
        }
        if (!TextUtils.isEmpty(string3)) {
            stringBuffer.append("&description=" + Base64.encodeToString(C30426n.m123319j(string3), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
        }
        if (!TextUtils.isEmpty(string4)) {
            stringBuffer.append("&url=" + Base64.encodeToString(C30426n.m123319j(string4), 2));
        }
        if (!TextUtils.isEmpty(str)) {
            if (str.length() > 20) {
                str = str.substring(0, 20) + C35212b.f133044f;
            }
            stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(str), 2));
        }
        if (!TextUtils.isEmpty(openIdWithCache)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C30426n.m123319j(openIdWithCache), 2));
        }
        if (!TextUtils.isEmpty(string5)) {
            stringBuffer.append("&audioUrl=" + Base64.encodeToString(C30426n.m123319j(string5), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i11)), 2));
        if (!TextUtils.isEmpty(string7)) {
            stringBuffer.append("&mini_program_appid=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(string7)), 2));
        }
        if (!TextUtils.isEmpty(string8)) {
            stringBuffer.append("&mini_program_path=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(string8)), 2));
        }
        if (!TextUtils.isEmpty(string9)) {
            stringBuffer.append("&mini_program_type=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(string9)), 2));
        }
        if (!TextUtils.isEmpty(string6)) {
            stringBuffer.append("&share_to_qq_ark_info=" + Base64.encodeToString(C30426n.m123319j(string6), 2));
        }
        if (!TextUtils.isEmpty(string10)) {
            stringBuffer.append("&share_qq_ext_str=" + Base64.encodeToString(C30426n.m123319j(string10), 2));
        }
        stringBuffer.append("&cflag=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(i12)), 2));
        stringBuffer.append("&third_sd=" + Base64.encodeToString(C30426n.m123319j(String.valueOf(false)), 2));
        SLog.m123122v("openSDK_LOG.QQShare", "doShareToQQ -- url: " + stringBuffer.toString());
        C30318a.m122765a(C30420h.m123213a(), this.f115527c, "requireApi", "shareToNativeQQ");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.putExtra(Constants.KEY_PASS_REPORT_VIA_PARAM, C30426n.m123276a(this.f115527c.getOpenId(), i12 == 1 ? "11" : "10", "3", Constants.VIA_SHARE_TO_QQ, this.f115527c.getAppId(), this.mViaShareQQType, "", "", "0", "1", "0"));
        intent.putExtra(Constants.PARAM_PKG_NAME, activity.getPackageName());
        if (C30426n.m123311f(activity, "4.6.0")) {
            SLog.m123118i("openSDK_LOG.QQShare", "doShareToQQ, qqver below 4.6.");
            UIListenerManager.getInstance().setListenerWithRequestcode(11103, iUiListener);
            m122927a(activity, intent, 11103);
        } else {
            SLog.m123118i("openSDK_LOG.QQShare", "doShareToQQ, qqver greater than 4.6.");
            if (UIListenerManager.getInstance().setListnerWithAction("shareToQQ", iUiListener) != null) {
                SLog.m123118i("openSDK_LOG.QQShare", "doShareToQQ, last listener is not null, cancel it.");
            }
            m122926a(activity, 10103, intent, true);
        }
        SLog.m123118i("openSDK_LOG.QQShare", "doShareToQQ() --end");
    }

    public void shareToQQ(Activity activity, Bundle bundle, IUiListener iUiListener) {
        int i11;
        String str;
        SLog.m123118i("openSDK_LOG.QQShare", "shareToQQ() -- start.");
        if (C30317a.m122763a("openSDK_LOG.QQShare", iUiListener)) {
            return;
        }
        String string = bundle.getString("imageUrl");
        String string2 = bundle.getString("title");
        String string3 = bundle.getString("summary");
        String string4 = bundle.getString("targetUrl");
        String string5 = bundle.getString("imageLocalUrl");
        String string6 = bundle.getString(SHARE_TO_QQ_MINI_PROGRAM_APPID);
        String string7 = bundle.getString(SHARE_TO_QQ_MINI_PROGRAM_PATH);
        int i12 = bundle.getInt("req_type", 1);
        SLog.m123118i("openSDK_LOG.QQShare", "shareToQQ -- type: " + i12);
        if (i12 == 1) {
            this.mViaShareQQType = "1";
        } else if (i12 == 2) {
            this.mViaShareQQType = "3";
        } else if (i12 == 5) {
            this.mViaShareQQType = "2";
        } else if (i12 == 7) {
            this.mViaShareQQType = "9";
        }
        if (!C30426n.m123286a() && C30426n.m123311f(activity, "4.5.0")) {
            iUiListener.onError(new UiError(-6, Constants.MSG_SHARE_NOSD_ERROR, null));
            SLog.m123116e("openSDK_LOG.QQShare", "shareToQQ sdcard is null--end");
            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ sdcard is null");
            return;
        }
        if (i12 == 5) {
            if (C30426n.m123311f(activity, "4.3.0")) {
                iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_QQ_VERSION_ERROR, null));
                SLog.m123116e("openSDK_LOG.QQShare", "shareToQQ, version below 4.3 is not support.");
                C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, version below 4.3 is not support.");
                return;
            } else if (!C30426n.m123318i(string5)) {
                iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_URL_FORMAT_ERROR, null));
                SLog.m123116e("openSDK_LOG.QQShare", "shareToQQ -- error: 非法的图片地址!");
                C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_IMAGE_URL_FORMAT_ERROR);
                return;
            }
        }
        if (i12 != 5) {
            i11 = 7;
            if (i12 != 7) {
                if (TextUtils.isEmpty(string4) || !(string4.startsWith("http://") || string4.startsWith("https://"))) {
                    iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_ERROR, null));
                    SLog.m123116e("openSDK_LOG.QQShare", "shareToQQ, targetUrl is empty or illegal..");
                    C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, targetUrl is empty or illegal..");
                    return;
                } else {
                    if (TextUtils.isEmpty(string2)) {
                        iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_TITLE_NULL_ERROR, null));
                        SLog.m123116e("openSDK_LOG.QQShare", "shareToQQ, title is empty.");
                        C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, title is empty.");
                        return;
                    }
                    i11 = 7;
                }
            }
        } else {
            i11 = 7;
        }
        if (i12 == i11) {
            if (TextUtils.isEmpty(string6) || TextUtils.isEmpty(string7) || TextUtils.isEmpty(string4) || TextUtils.isEmpty(this.f115527c.getAppId())) {
                iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_ERROR, "appid || path || url empty."));
                return;
            }
            if (C30424l.m123254c(activity, "8.0.8") < 0 && C30424l.m123257d(activity, "3.1") < 0) {
                iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_QQ_VERSION_ERROR, "版本过低，不支持分享小程序"));
                return;
            } else if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_ERROR, "title || summary empty."));
                return;
            }
        }
        if (!TextUtils.isEmpty(string) && !string.startsWith("http://") && !string.startsWith("https://") && !new File(string).exists()) {
            iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_URL_FORMAT_ERROR, null));
            SLog.m123116e("openSDK_LOG.QQShare", "shareToQQ, image url is emprty or illegal.");
            C30393e.m123074a().m123075a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, image url is emprty or illegal.");
            return;
        }
        if (TextUtils.isEmpty(string2) || string2.length() <= 128) {
            str = null;
        } else {
            str = null;
            bundle.putString("title", C30426n.m123280a(string2, 128, (String) null, (String) null));
        }
        if (!TextUtils.isEmpty(string3) && string3.length() > 512) {
            bundle.putString("summary", C30426n.m123280a(string3, 512, str, str));
        }
        if (C30426n.m123289a(activity, bundle.getInt("cflag", 0) == 1)) {
            SLog.m123118i("openSDK_LOG.QQShare", "shareToQQ, support share");
            m122945b(activity, bundle, iUiListener);
        } else {
            try {
                SLog.m123124w("openSDK_LOG.QQShare", "shareToQQ, don't support share, will show download dialog");
                new TDialog(activity, "", m122925a(""), null, this.f115527c).show();
            } catch (RuntimeException e11) {
                SLog.m123117e("openSDK_LOG.QQShare", " shareToQQ, TDialog.show not in main thread", e11);
                iUiListener.onError(new UiError(-6, Constants.MSG_NOT_CALL_ON_MAIN_THREAD, null));
            }
        }
        SLog.m123118i("openSDK_LOG.QQShare", "shareToQQ() -- end.");
    }

    public QQShare(Context context, QQToken qQToken) {
        super(qQToken);
        this.mViaShareQQType = "";
    }

    @Override // com.tencent.connect.common.BaseApi
    public void releaseResource() {
    }
}
