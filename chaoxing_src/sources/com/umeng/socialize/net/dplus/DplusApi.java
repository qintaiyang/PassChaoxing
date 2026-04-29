package com.umeng.socialize.net.dplus;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.socialize.Config;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.utils.SLog;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DplusApi {
    private static final String FULL = "false";
    private static final String SIMPLE = "true";
    private static ExecutorService mExecutor = Executors.newSingleThreadExecutor();

    private static JSONObject constructBaseContent(SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String string = share_media.toString();
        jSONObject.put("pf", share_media.getName());
        if ((string.equals(SHARE_MEDIA.QQ.toString()) || string.equals(SHARE_MEDIA.QZONE.toString())) && Config.isUmengQQ.booleanValue()) {
            jSONObject.put(CommonNetImpl.SDKT, "true");
        } else if ((string.equals(SHARE_MEDIA.WEIXIN.toString()) || string.equals(SHARE_MEDIA.WEIXIN_CIRCLE.toString()) || string.equals(SHARE_MEDIA.WEIXIN_FAVORITE.toString())) && Config.isUmengWx.booleanValue()) {
            jSONObject.put(CommonNetImpl.SDKT, "true");
        } else {
            jSONObject.put(CommonNetImpl.SDKT, "false");
        }
        jSONObject.put("ts", System.currentTimeMillis());
        jSONObject.put("tag", str);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructDauContent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ts", System.currentTimeMillis());
        jSONObject.put(CommonNetImpl.SHARETYPE, Config.shareType);
        return jSONObject;
    }

    private static JSONObject constructStatsDauContent(Map<String, String> map, int i11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", CommonNetImpl.S_DAU);
        jSONObject.put(CommonNetImpl.A_B, i11);
        if (map != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(map.get("position")) && !TextUtils.isEmpty(map.get(CommonNetImpl.MENUBG))) {
                jSONObject2.put("position", map.get("position"));
                jSONObject2.put(CommonNetImpl.MENUBG, map.get(CommonNetImpl.MENUBG));
                jSONObject.put(CommonNetImpl.S_I, jSONObject2);
            }
        }
        return jSONObject;
    }

    public static JSONObject getFakeData() throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(SHARE_MEDIA.SINA, "test");
        jSONObjectConstructBaseContent.put("name", "testetstttttttttttttttttttttttttttttttt");
        jSONObjectConstructBaseContent.put(CommonNetImpl.U_C, true);
        jSONObjectConstructBaseContent.put(CommonNetImpl.f120786SM, "sso");
        jSONObjectConstructBaseContent.put(CommonNetImpl.STYPE, 0);
        return jSONObjectConstructBaseContent;
    }

    public static void uploadAuth(final Context context, final Map<String, String> map, final boolean z11, final SHARE_MEDIA share_media, final String str) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructAuthContent = DplusApi.constructAuthContent(map, z11, share_media, str);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.AUTH_EVENT, CommonNetImpl.get(context2), jSONObjectConstructAuthContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadAuthStart(final Context context, final boolean z11, final SHARE_MEDIA share_media, final String str) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructStatsAuthStartContent = DplusApi.constructStatsAuthStartContent(z11, share_media, str);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.SAVE_STATS_EVENT, CommonNetImpl.get(context2), jSONObjectConstructStatsAuthStartContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadAuthend(final Context context, final SHARE_MEDIA share_media, final String str, final String str2, final String str3) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructStatsAuthEndContent = DplusApi.constructStatsAuthEndContent(share_media, str, str2, str3);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.SAVE_STATS_EVENT, CommonNetImpl.get(context2), jSONObjectConstructStatsAuthEndContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadDAU(final Context context) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructDauContent = DplusApi.constructDauContent();
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, 24577, CommonNetImpl.get(context2), jSONObjectConstructDauContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadInfoStart(final Context context, final SHARE_MEDIA share_media, final String str) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructStatsInfoStartContent = DplusApi.constructStatsInfoStartContent(share_media, str);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.SAVE_STATS_EVENT, CommonNetImpl.get(context2), jSONObjectConstructStatsInfoStartContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadInfoend(final Context context, final SHARE_MEDIA share_media, final String str, final String str2, final String str3) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructStatsInfoEndContent = DplusApi.constructStatsInfoEndContent(share_media, str, str2, str3);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.SAVE_STATS_EVENT, CommonNetImpl.get(context2), jSONObjectConstructStatsInfoEndContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadShare(final Context context, final ShareContent shareContent, final boolean z11, final SHARE_MEDIA share_media, final String str, final boolean z12) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructShareContent = DplusApi.constructShareContent(shareContent, z11, share_media, str);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, 24578, CommonNetImpl.get(context2), jSONObjectConstructShareContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructStatsShareContent = DplusApi.constructStatsShareContent(shareContent, z11, share_media, z12, str);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.SAVE_STATS_EVENT, CommonNetImpl.get(context2), jSONObjectConstructStatsShareContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadStatsShareEnd(final Context context, final SHARE_MEDIA share_media, final String str, final String str2, final String str3) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructStatsShareEndContent = DplusApi.constructStatsShareEndContent(share_media, str, str2, str3);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.SAVE_STATS_EVENT, CommonNetImpl.get(context2), jSONObjectConstructStatsShareEndContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void uploadUserInfo(final Context context, final Map<String, String> map, final SHARE_MEDIA share_media, final String str) {
        mExecutor.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.DplusApi.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectConstructUserInfoContent = DplusApi.constructUserInfoContent(map, share_media, str);
                    Context context2 = context;
                    UMWorkDispatch.sendEvent(context2, SocializeConstants.GET_EVENT, CommonNetImpl.get(context2), jSONObjectConstructUserInfoContent);
                } catch (JSONException e11) {
                    SLog.error(e11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructAuthContent(Map<String, String> map, boolean z11, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        if (map != null) {
            jSONObjectConstructBaseContent.put(CommonNetImpl.f120782AM, share_media.getsharestyle(z11));
            if (share_media.toString().equals("WEIXIN")) {
                jSONObjectConstructBaseContent.put("uid", map.get("openid"));
            } else {
                jSONObjectConstructBaseContent.put("uid", map.get("uid"));
            }
            jSONObjectConstructBaseContent.put("unionid", map.get("unionid"));
            jSONObjectConstructBaseContent.put("aid", map.get("aid"));
            jSONObjectConstructBaseContent.put("as", map.get("as"));
            if (TextUtils.isEmpty(map.get("access_token"))) {
                jSONObjectConstructBaseContent.put("at", map.get("accessToken"));
                return jSONObjectConstructBaseContent;
            }
            jSONObjectConstructBaseContent.put("at", map.get("access_token"));
        }
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructShareContent(ShareContent shareContent, boolean z11, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        jSONObjectConstructBaseContent.put(CommonNetImpl.STYPE, shareContent.getShareType());
        jSONObjectConstructBaseContent.put(CommonNetImpl.f120786SM, share_media.getsharestyle(z11));
        if (shareContent.getShareType() != 2 && shareContent.getShareType() != 3 && shareContent.getShareType() != 1 && shareContent.getShareType() != 8 && shareContent.getShareType() != 4 && shareContent.getShareType() != 32 && shareContent.getShareType() != 64 && shareContent.getShareType() != 128 && shareContent.getShareType() != 256) {
            shareContent.getShareType();
        }
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructStatsAuthEndContent(SHARE_MEDIA share_media, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        jSONObjectConstructBaseContent.put("name", CommonNetImpl.S_A_E);
        jSONObjectConstructBaseContent.put("result", str2);
        if (!TextUtils.isEmpty(str3)) {
            jSONObjectConstructBaseContent.put(CommonNetImpl.E_M, str3);
        }
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructStatsAuthStartContent(boolean z11, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        jSONObjectConstructBaseContent.put("name", CommonNetImpl.S_A_S);
        jSONObjectConstructBaseContent.put(CommonNetImpl.f120782AM, share_media.getsharestyle(z11));
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructStatsInfoEndContent(SHARE_MEDIA share_media, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        jSONObjectConstructBaseContent.put("name", CommonNetImpl.S_I_E);
        jSONObjectConstructBaseContent.put("result", str2);
        if (!TextUtils.isEmpty(str3)) {
            jSONObjectConstructBaseContent.put(CommonNetImpl.E_M, str3);
        }
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructStatsInfoStartContent(SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        jSONObjectConstructBaseContent.put("name", CommonNetImpl.S_I_S);
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructStatsShareContent(ShareContent shareContent, boolean z11, SHARE_MEDIA share_media, boolean z12, String str) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        jSONObjectConstructBaseContent.put("name", CommonNetImpl.S_S_S);
        jSONObjectConstructBaseContent.put(CommonNetImpl.U_C, z12 + "");
        jSONObjectConstructBaseContent.put(CommonNetImpl.f120786SM, share_media.getsharestyle(z11));
        jSONObjectConstructBaseContent.put(CommonNetImpl.STYPE, shareContent.getShareType());
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructStatsShareEndContent(SHARE_MEDIA share_media, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        jSONObjectConstructBaseContent.put("name", CommonNetImpl.S_S_E);
        jSONObjectConstructBaseContent.put("result", str2);
        if (!TextUtils.isEmpty(str3)) {
            jSONObjectConstructBaseContent.put(CommonNetImpl.E_M, str3);
        }
        return jSONObjectConstructBaseContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject constructUserInfoContent(Map<String, String> map, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject jSONObjectConstructBaseContent = constructBaseContent(share_media, str);
        if (map != null) {
            if (share_media.toString().equals("WEIXIN")) {
                jSONObjectConstructBaseContent.put("uid", map.get("openid"));
            } else {
                jSONObjectConstructBaseContent.put("uid", map.get("uid"));
            }
            jSONObjectConstructBaseContent.put("unionid", map.get("unionid"));
            jSONObjectConstructBaseContent.put("ts", System.currentTimeMillis());
        }
        return jSONObjectConstructBaseContent;
    }

    public static void uploadStatsDAU(Context context, Map<String, String> map, int i11) {
    }
}
