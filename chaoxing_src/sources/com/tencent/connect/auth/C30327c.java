package com.tencent.connect.auth;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.p445a.C30318a;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.C30415c;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.tauth.IUiListener;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.connect.auth.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30327c {

    /* renamed from: a */
    private AuthAgent f115458a;

    /* renamed from: b */
    private QQToken f115459b;

    /* renamed from: a */
    public static void m122849a(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("BuglySdkInfos", 0).edit();
        editorEdit.putString("bcb3903995", str);
        editorEdit.apply();
    }

    /* renamed from: b */
    public int m122860b(Activity activity, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.QQAuth", "reAuth()");
        return this.f115458a.m122792a(activity, str, iUiListener, true, null, false);
    }

    /* renamed from: c */
    public boolean m122863c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isSessionValid(), result = ");
        sb2.append(this.f115459b.isSessionValid() ? C40111a.f146200j : "false");
        SLog.m123118i("openSDK_LOG.QQAuth", sb2.toString());
        return this.f115459b.isSessionValid();
    }

    private C30327c(String str, Context context) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        SLog.m123118i("openSDK_LOG.QQAuth", "new QQAuth() --start");
        this.f115459b = new QQToken(str);
        this.f115458a = new AuthAgent(this.f115459b);
        C30318a.m122768c(context, this.f115459b);
        m122849a(context, Constants.SDK_VERSION);
        SLog.m123118i("openSDK_LOG.QQAuth", "new QQAuth() --end");
    }

    /* renamed from: b */
    public QQToken m122861b() {
        return this.f115459b;
    }

    /* renamed from: b */
    public void m122862b(Context context, String str) {
        SLog.m123118i("openSDK_LOG.QQAuth", "setOpenId() --start");
        this.f115459b.setOpenId(str);
        C30318a.m122769d(context, this.f115459b);
        SLog.m123118i("openSDK_LOG.QQAuth", "setOpenId() --end");
    }

    /* renamed from: a */
    public static C30327c m122848a(String str, Context context) {
        C30420h.m123215a(context.getApplicationContext());
        SLog.m123118i("openSDK_LOG.QQAuth", "QQAuth -- createInstance() --start");
        C30327c c30327c = new C30327c(str, context);
        SLog.m123118i("openSDK_LOG.QQAuth", "QQAuth -- createInstance()  --end");
        return c30327c;
    }

    /* renamed from: a */
    public int m122851a(Activity activity, String str, IUiListener iUiListener) {
        SLog.m123118i("openSDK_LOG.QQAuth", "login()");
        return m122852a(activity, str, iUiListener, "");
    }

    /* renamed from: a */
    public int m122853a(Activity activity, String str, IUiListener iUiListener, boolean z11) {
        SLog.m123118i("openSDK_LOG.QQAuth", "login()");
        return m122846a(activity, null, str, iUiListener, "", z11);
    }

    /* renamed from: a */
    public int m122850a(Activity activity, IUiListener iUiListener, Map<String, Object> map) {
        SLog.m123118i("openSDK_LOG.QQAuth", "login--params");
        return m122847a(activity, (Fragment) null, C30426n.m123282a(map, Constants.KEY_SCOPE, "all"), iUiListener, "", C30426n.m123291a(map, Constants.KEY_QRCODE, false), map);
    }

    /* renamed from: a */
    public int m122852a(Activity activity, String str, IUiListener iUiListener, String str2) {
        SLog.m123118i("openSDK_LOG.QQAuth", "-->login activity: " + activity);
        return m122845a(activity, (Fragment) null, str, iUiListener, str2);
    }

    /* renamed from: a */
    public int m122855a(Fragment fragment, String str, IUiListener iUiListener, String str2) {
        FragmentActivity activity = fragment.getActivity();
        SLog.m123118i("openSDK_LOG.QQAuth", "-->login activity: " + activity);
        return m122845a(activity, fragment, str, iUiListener, str2);
    }

    /* renamed from: a */
    public int m122856a(Fragment fragment, String str, IUiListener iUiListener, String str2, boolean z11) {
        FragmentActivity activity = fragment.getActivity();
        SLog.m123118i("openSDK_LOG.QQAuth", "-->login activity: " + activity);
        return m122846a(activity, fragment, str, iUiListener, str2, z11);
    }

    /* renamed from: a */
    private int m122845a(Activity activity, Fragment fragment, String str, IUiListener iUiListener, String str2) {
        return m122846a(activity, fragment, str, iUiListener, str2, false);
    }

    /* renamed from: a */
    private int m122846a(Activity activity, Fragment fragment, String str, IUiListener iUiListener, String str2, boolean z11) {
        return m122847a(activity, fragment, str, iUiListener, str2, z11, (Map<String, Object>) null);
    }

    /* renamed from: a */
    private int m122847a(Activity activity, Fragment fragment, String str, IUiListener iUiListener, String str2, boolean z11, Map<String, Object> map) {
        try {
            String strM123240a = C30424l.m123240a(activity);
            if (strM123240a != null) {
                String strM123191a = C30415c.m123191a(new File(strM123240a));
                if (!TextUtils.isEmpty(strM123191a)) {
                    SLog.m123122v("openSDK_LOG.QQAuth", "-->login channelId: " + strM123191a);
                    return m122854a(activity, str, iUiListener, z11, strM123191a, strM123191a, "");
                }
            }
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.QQAuth", "-->login get channel id exception.", th2);
        }
        SLog.m123114d("openSDK_LOG.QQAuth", "-->login channelId is null ");
        BaseApi.isOEM = false;
        return this.f115458a.doLogin(activity, str, iUiListener, false, fragment, z11, map);
    }

    @Deprecated
    /* renamed from: a */
    public int m122854a(Activity activity, String str, IUiListener iUiListener, boolean z11, String str2, String str3, String str4) {
        SLog.m123118i("openSDK_LOG.QQAuth", "loginWithOEM");
        BaseApi.isOEM = true;
        if (str2.equals("")) {
            str2 = "null";
        }
        if (str3.equals("")) {
            str3 = "null";
        }
        if (str4.equals("")) {
            str4 = "null";
        }
        BaseApi.installChannel = str3;
        BaseApi.registerChannel = str2;
        BaseApi.businessId = str4;
        return this.f115458a.m122792a(activity, str, iUiListener, false, null, z11);
    }

    /* renamed from: a */
    public void m122857a() {
        this.f115458a.m122793a((IUiListener) null);
    }

    /* renamed from: a */
    public void m122858a(IUiListener iUiListener) {
        this.f115458a.m122794b(iUiListener);
    }

    /* renamed from: a */
    public void m122859a(String str, String str2) {
        SLog.m123118i("openSDK_LOG.QQAuth", "setAccessToken(), validTimeInSecond = " + str2 + "");
        this.f115459b.setAccessToken(str, str2);
    }
}
