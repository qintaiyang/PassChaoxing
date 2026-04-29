package com.tencent.connect.emotion;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import com.tencent.connect.C30317a;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.util.ArrayList;
import java.util.Iterator;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QQEmotion extends BaseApi {

    /* renamed from: a */
    private IUiListener f115537a;

    /* renamed from: a */
    private boolean m122941a(Context context, ArrayList<Uri> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        if (arrayList.size() > 9) {
            SLog.m123118i("QQEMOTION", "isLegality -->illegal, file count > 9, count = " + arrayList.size());
            return false;
        }
        long j11 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            long jM123269a = C30426n.m123269a(context, arrayList.get(i11));
            if (jM123269a > 1048576) {
                SLog.m123118i("QQEMOTION", "isLegality -->illegal, fileSize: " + jM123269a);
                return false;
            }
            j11 += jM123269a;
        }
        if (j11 > 3145728) {
            SLog.m123118i("QQEMOTION", "isLegality -->illegal, totalSize: " + j11);
            return false;
        }
        SLog.m123118i("QQEMOTION", "isLegality -->legal, totalSize: " + j11);
        return true;
    }

    public void setEmotions(Activity activity, ArrayList<Uri> arrayList, IUiListener iUiListener) {
        if (C30317a.m122763a("QQEmotion", iUiListener)) {
            return;
        }
        IUiListener iUiListener2 = this.f115537a;
        if (iUiListener2 != null) {
            iUiListener2.onCancel();
        }
        this.f115537a = iUiListener;
        if (!C30424l.m123252b(activity)) {
            Toast.makeText(activity.getApplicationContext(), "当前手机未安装QQ，请安装最新版QQ后再试。", 1).show();
            return;
        }
        if (C30424l.m123254c(activity, "8.0.0") < 0) {
            Toast.makeText(activity.getApplicationContext(), "当前手机QQ版本过低，不支持设置表情功能。", 1).show();
            return;
        }
        if (!m122941a(activity.getApplicationContext(), arrayList)) {
            Toast.makeText(activity.getApplicationContext(), "图片不符合要求，不支持设置表情功能。", 1).show();
            return;
        }
        String strM123278a = C30426n.m123278a(activity);
        StringBuffer stringBuffer = new StringBuffer("mqqapi://profile/sdk_face_collection?");
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(strM123278a)) {
            if (strM123278a.length() > 20) {
                strM123278a = strM123278a.substring(0, 20) + C35212b.f133044f;
            }
            sb2.append(strM123278a);
            stringBuffer.append("&app_name=" + Base64.encodeToString(C30426n.m123319j(strM123278a), 2));
        }
        String appId = this.f115527c.getAppId();
        String openId = this.f115527c.getOpenId();
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
            sb2.append(appId);
        }
        if (!TextUtils.isEmpty(openId)) {
            sb2.append(openId);
            stringBuffer.append("&open_id=" + Base64.encodeToString(C30426n.m123319j(openId), 2));
        }
        stringBuffer.append("&sdk_version=" + Base64.encodeToString(C30426n.m123319j(Constants.SDK_VERSION), 2));
        sb2.append(Constants.SDK_VERSION);
        String strM122940a = m122940a(activity, arrayList);
        if (TextUtils.isEmpty(strM122940a)) {
            iUiListener.onError(new UiError(-6, Constants.MSG_UNKNOWN_ERROR, "picPathList is null"));
            return;
        }
        sb2.append(strM122940a);
        stringBuffer.append("&set_uri_list=" + Base64.encodeToString(C30426n.m123319j(strM122940a), 2));
        stringBuffer.append("&");
        stringBuffer.append(Constants.KEY_PPSTS);
        stringBuffer.append("=");
        stringBuffer.append(C30424l.m123241a(activity, sb2.toString()));
        SLog.m123122v("QQEMOTION", "-->set avatar, url: " + stringBuffer.toString());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.setPackage("com.tencent.mobileqq");
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        UIListenerManager.getInstance().setListenerWithRequestcode(10109, iUiListener);
        m122926a(activity, 10109, intent, false);
    }

    public QQEmotion(QQToken qQToken) {
        super(qQToken);
    }

    /* renamed from: a */
    private String m122940a(Activity activity, ArrayList<Uri> arrayList) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Uri> it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uriM123271a = C30426n.m123271a(activity, this.f115527c.getAppId(), C30426n.m123295b(activity, it.next()));
            if (uriM123271a == null) {
                SLog.m123116e("QQEmotion", "getFilePathListJson: grantedUri = null");
            } else {
                sb2.append(uriM123271a);
                sb2.append(";");
            }
        }
        String string = sb2.toString();
        SLog.m123118i("QQEmotion", "-->getFilePathListJson listStr : " + string);
        return string;
    }
}
