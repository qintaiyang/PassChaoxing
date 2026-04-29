package com.iflytek.cloud.msc.ivw;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.speech.asr.SpeechConstant;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.RequestListener;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.iflytek.cloud.util.FileDownloadListener;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import m90.C37700a;
import m90.C37701b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p921rh.C39569b;
import z102z.C41828a;
import z102z.C41833f;
import z102z.C41834g;
import z102z.C41835h;
import z102z.C41837j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z743z {

    /* renamed from: f */
    private static String f105944f = "http://wke.openspeech.cn/wakeup/";

    /* renamed from: a */
    private Context f105945a;

    /* renamed from: b */
    private C41828a f105946b;

    /* renamed from: d */
    private C41835h f105948d;

    /* renamed from: c */
    private RequestListener f105947c = null;

    /* renamed from: e */
    public C41828a.a f105949e = new z895z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements C41828a.a {
        public z895z() {
        }

        @Override // z102z.C41828a.a
        /* renamed from: a */
        public void mo113266a(C41828a c41828a, byte[] bArr) {
            try {
                String str = new String(bArr, "utf-8");
                DebugLog.LogS("updateInfo:" + str);
                JSONObject jSONObject = new JSONObject(str);
                try {
                    C41833f.m169177d(z743z.this.f105945a).m169183g("ivw_netval", Integer.valueOf((String) jSONObject.remove("netval")).intValue());
                } catch (Exception e11) {
                    DebugLog.LogE(e11);
                }
                int i11 = jSONObject.getInt(SpeechUtility.TAG_RESOURCE_RET);
                if (i11 == 0) {
                    if (z743z.this.f105947c != null) {
                        z743z.this.f105947c.onBufferReceived(bArr);
                    }
                    onError(null);
                    return;
                }
                String string = jSONObject.getString("sid");
                DebugLog.LogD("query ivw res sid:" + string);
                if (z743z.this.f105947c != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("session_id", string);
                    z743z.this.f105947c.onEvent(20001, bundle);
                }
                onError(new SpeechError(i11));
            } catch (Exception e12) {
                DebugLog.LogE(e12);
                onError(new SpeechError(20004));
            }
        }

        @Override // z102z.C41828a.a
        public void onError(SpeechError speechError) {
            if (speechError != null) {
                DebugLog.LogD("query resource error. errorcode:" + speechError.getErrorCode());
            } else {
                DebugLog.LogS("query resource succeed");
            }
            if (z743z.this.f105947c != null) {
                z743z.this.f105947c.onCompleted(speechError);
            }
        }
    }

    /* renamed from: b */
    public static boolean m113261b(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            if (jSONObject2 == null) {
                return true;
            }
            try {
                if (jSONObject.getString("resver").equalsIgnoreCase("unkown")) {
                    return false;
                }
                if (jSONObject2.getString("resver").equalsIgnoreCase("unkown")) {
                    return true;
                }
                if (C41834g.m169192g("appid", jSONObject, jSONObject2) && C41834g.m169192g("resid", jSONObject, jSONObject2) && C41834g.m169192g("restype", jSONObject, jSONObject2) && C41834g.m169192g("wakelist", jSONObject, jSONObject2)) {
                    if (jSONObject.getLong("restime") > jSONObject2.getLong("restime")) {
                        return true;
                    }
                }
                return false;
            } catch (JSONException e11) {
                DebugLog.LogE(e11);
            }
        }
        return false;
    }

    /* renamed from: c */
    public static synchronized JSONObject m113262c(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return m113260b(str, "");
        }
        JSONObject jSONObjectM113260b = m113260b(str, "");
        if (jSONObjectM113260b == null) {
            return null;
        }
        JSONObject jSONObjectM113260b2 = m113260b(str2, "");
        if (jSONObjectM113260b2 == null) {
            return jSONObjectM113260b;
        }
        return m113258a(jSONObjectM113260b, jSONObjectM113260b2);
    }

    /* renamed from: a */
    public int m113264a(JSONObject jSONObject, RequestListener requestListener) throws Throwable {
        if (jSONObject == null) {
            return ErrorCode.ERROR_INVALID_DATA;
        }
        if (requestListener != null) {
            try {
                this.f105947c = requestListener;
            } catch (Exception e11) {
                DebugLog.LogE(e11);
                return 20003;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("header", C37701b.m154872p(this.f105945a, new C37700a()));
        jSONObject2.put(C39569b.a.f143600m, jSONObject);
        DebugLog.LogS("post data:" + jSONObject2);
        byte[] bArrM169209e = C41837j.m169209e(jSONObject2.toString().getBytes());
        this.f105946b.m169144a(1);
        this.f105946b.m169145a(f105944f, null, bArrM169209e);
        this.f105946b.m169147a(this.f105949e);
        return 0;
    }

    public z743z(Context context) {
        this.f105945a = null;
        this.f105946b = null;
        this.f105948d = null;
        this.f105945a = context;
        this.f105948d = C41835h.m169195c(context);
        this.f105946b = new C41828a();
    }

    /* renamed from: b */
    public static JSONObject m113260b(String str, String str2) {
        MSCSessionInfo mSCSessionInfo = new MSCSessionInfo();
        try {
            DebugLog.LogD("getIvwResInfo resPath: " + str);
            int iQIVWGetResInfo = MSC.QIVWGetResInfo(str.getBytes(), str2.getBytes(), mSCSessionInfo);
            if (iQIVWGetResInfo != 0) {
                DebugLog.LogE("read ivw resoure error:" + iQIVWGetResInfo);
                return null;
            }
            try {
                String str3 = new String(mSCSessionInfo.buffer, "utf-8");
                DebugLog.LogS("resInfo:" + new String(mSCSessionInfo.buffer));
                return m113257a(str, str3);
            } catch (UnsupportedEncodingException e11) {
                DebugLog.LogE(e11);
                return null;
            }
        } catch (Exception unused) {
            DebugLog.LogE("get res info error");
            return null;
        } catch (UnsatisfiedLinkError unused2) {
            DebugLog.LogE("get res info error, unsatisfiedlinkerror");
            return null;
        }
    }

    /* renamed from: a */
    public int m113263a(String str, String str2, String str3, FileDownloadListener fileDownloadListener) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? ErrorCode.ERROR_INVALID_PARAM : this.f105948d.m169196a(str, str2, str3, fileDownloadListener);
    }

    /* renamed from: a */
    public void m113265a() {
        C41828a c41828a = this.f105946b;
        if (c41828a != null) {
            c41828a.m169143a();
            this.f105946b = null;
        }
        this.f105947c = null;
    }

    /* renamed from: a */
    private static JSONObject m113257a(String str, String str2) throws UnsupportedEncodingException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("respath", str);
            JSONObject jSONObject2 = new JSONObject(new JSONTokener(str2));
            JSONObject jSONObject3 = jSONObject2.getJSONObject("athinfo");
            jSONObject.put("appid", jSONObject3.getString("appid"));
            jSONObject.put("resid", jSONObject3.getString("resid"));
            String string = jSONObject3.getString("restype");
            jSONObject.put("restype", string);
            if (!"d".equalsIgnoreCase(string)) {
                jSONObject.put("uid", jSONObject3.getString("uid"));
                jSONObject.put("expiredate", jSONObject3.getString("expiredate"));
            }
            JSONArray jSONArray = jSONObject2.getJSONObject("ivwword").getJSONArray(SpeechConstant.WP_WORDS);
            String parameter = "";
            String str3 = "";
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                str3 = (((str3 + jSONArray.getJSONObject(i11).getString("text")) + Constants.COLON_SEPARATOR) + jSONArray.getJSONObject(i11).getInt(AudioDetector.THRESHOLD)) + ",";
            }
            jSONObject.put("wakelist", str3.substring(0, str3.length() - 1));
            try {
                jSONObject.put("resver", jSONObject2.getString("resver"));
            } catch (JSONException unused) {
                jSONObject.put("resver", "unkown");
            }
            try {
                jSONObject.put("restime", jSONObject2.getLong("restime"));
            } catch (JSONException unused2) {
                jSONObject.put("restime", 0L);
            }
            if (SpeechUtility.getUtility() != null) {
                parameter = SpeechUtility.getUtility().getParameter("ver_ivw");
            }
            jSONObject.put("wakever", parameter);
            DebugLog.LogS("root:" + jSONObject.toString());
            return jSONObject;
        } catch (JSONException unused3) {
            DebugLog.LogD("compose resinfo error");
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m113258a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (jSONObject.getString("resver").equalsIgnoreCase("unkown")) {
                DebugLog.LogS("user ivw resver unkown");
                return null;
            }
            if (!jSONObject2.getString("resver").equalsIgnoreCase("unkown") && jSONObject.getString("resver").equalsIgnoreCase(jSONObject2.getString("resver"))) {
                return (C41834g.m169192g("appid", jSONObject, jSONObject2) && C41834g.m169192g("resid", jSONObject, jSONObject2) && C41834g.m169192g("restype", jSONObject, jSONObject2) && C41834g.m169192g("wakelist", jSONObject, jSONObject2) && C41834g.m169189d("restime", jSONObject, jSONObject2)) ? jSONObject2 : jSONObject;
            }
            DebugLog.LogS("cfg ivw resver unkown or unequal");
            return jSONObject;
        } catch (JSONException e11) {
            DebugLog.LogE(e11);
            return null;
        }
    }
}
