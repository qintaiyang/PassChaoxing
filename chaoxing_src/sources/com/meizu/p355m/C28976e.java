package com.meizu.p355m;

import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28976e {

    /* renamed from: a */
    private int f109035a;

    /* renamed from: b */
    private String f109036b = String.valueOf(-1);

    /* renamed from: c */
    private String f109037c = "";

    /* renamed from: d */
    private String f109038d = "";

    /* renamed from: e */
    private int f109039e = -1;

    /* renamed from: f */
    private String f109040f = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.e$a */
    public static class a {

        /* renamed from: a */
        public String f109041a;

        /* renamed from: b */
        public String f109042b;

        /* renamed from: c */
        String f109043c;

        /* renamed from: a */
        public String m115974a() {
            return this.f109043c;
        }

        public a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.isNull("code")) {
                    m115975a(jSONObject.getString("code"));
                }
                if (!jSONObject.isNull("message")) {
                    m115976b(jSONObject.getString("message"));
                }
                if (jSONObject.isNull("value")) {
                    return;
                }
                m115977c(jSONObject.getString("value"));
            } catch (JSONException e11) {
                DebugLogger.m115483e("SecurityMessage", "covert json error " + e11.getMessage());
            }
        }

        /* renamed from: a */
        public void m115975a(String str) {
            this.f109041a = str;
        }

        /* renamed from: b */
        public void m115976b(String str) {
            this.f109042b = str;
        }

        /* renamed from: c */
        public void m115977c(String str) {
            this.f109043c = str;
        }

        public String toString() {
            return "PublicKeyStatus{code='" + this.f109041a + "', message='" + this.f109042b + "', publicKey='" + this.f109043c + "'}";
        }
    }

    /* renamed from: a */
    public int m115962a() {
        return this.f109039e;
    }

    /* renamed from: b */
    public String m115964b() {
        return this.f109038d;
    }

    /* renamed from: c */
    public String m115967c() {
        return this.f109040f;
    }

    /* renamed from: d */
    public String m115969d() {
        return this.f109036b;
    }

    /* renamed from: e */
    public int m115971e() {
        return this.f109035a;
    }

    /* renamed from: a */
    private static C28976e m115959a(String str) {
        C28976e c28976e = new C28976e();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP)) {
                c28976e.m115965b(jSONObject.getInt(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP));
            }
            if (!jSONObject.isNull("ti")) {
                c28976e.m115970d(jSONObject.getString("ti"));
            }
            if (!jSONObject.isNull("tl")) {
                c28976e.m115972e(jSONObject.getString("tl"));
            }
            if (!jSONObject.isNull("cont")) {
                c28976e.m115966b(jSONObject.getString("cont"));
            }
            if (!jSONObject.isNull(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT)) {
                c28976e.m115963a(jSONObject.getInt(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT));
            }
            if (!jSONObject.isNull("pm")) {
                c28976e.m115968c(jSONObject.getString("pm"));
            }
            return c28976e;
        } catch (Exception e11) {
            DebugLogger.m115483e("SecurityMessage", "parse decryptSign error " + e11.getMessage());
            return c28976e;
        }
    }

    /* renamed from: b */
    public void m115965b(int i11) {
        this.f109035a = i11;
    }

    /* renamed from: c */
    public void m115968c(String str) {
        this.f109040f = str;
    }

    /* renamed from: d */
    public void m115970d(String str) {
        this.f109036b = str;
    }

    /* renamed from: e */
    public void m115972e(String str) {
        this.f109037c = str;
    }

    /* renamed from: f */
    public String m115973f() {
        return this.f109037c;
    }

    public String toString() {
        return "SecurityMessage{timestamp=" + this.f109035a + ", taskId='" + this.f109036b + "', title='" + this.f109037c + "', content='" + this.f109038d + "', clickType=" + this.f109039e + ", params='" + this.f109040f + "'}";
    }

    /* renamed from: a */
    public static String m115960a(MessageV3 messageV3) {
        JSONObject jSONObject;
        boolean zIsEmpty;
        String notificationMessage = messageV3.getNotificationMessage();
        String string = null;
        try {
            try {
                if (!TextUtils.isEmpty(notificationMessage)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(notificationMessage).getJSONObject("data");
                        if (!jSONObject2.isNull(PushConstants.EXTRA)) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject(PushConstants.EXTRA);
                            if (!jSONObject3.isNull("se")) {
                                string = jSONObject3.getString("se");
                            }
                        }
                    } catch (JSONException e11) {
                        DebugLogger.m115483e("SecurityMessage", "parse notification message error " + e11.getMessage());
                        if (TextUtils.isEmpty(null)) {
                            jSONObject = new JSONObject(notificationMessage);
                        }
                    }
                    if (zIsEmpty) {
                        jSONObject = new JSONObject(notificationMessage);
                        string = jSONObject.getString("se");
                    }
                }
            } catch (Exception unused) {
            }
            DebugLogger.m115485i("SecurityMessage", "encrypt message " + string);
            return string;
        } finally {
            if (TextUtils.isEmpty(null)) {
                try {
                    new JSONObject(notificationMessage).getString("se");
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* renamed from: b */
    public void m115966b(String str) {
        this.f109038d = str;
    }

    /* renamed from: a */
    public void m115963a(int i11) {
        this.f109039e = i11;
    }

    /* renamed from: a */
    public static boolean m115961a(String str, MessageV3 messageV3) {
        String str2;
        C28976e c28976eM115959a = m115959a(str);
        DebugLogger.m115483e("SecurityMessage", "securityMessage " + c28976eM115959a);
        if (System.currentTimeMillis() / 1000 > c28976eM115959a.m115971e()) {
            str2 = "message expire";
        } else if (!messageV3.getTitle().contains(c28976eM115959a.m115973f())) {
            str2 = "invalid title";
        } else if (!messageV3.getContent().contains(c28976eM115959a.m115964b())) {
            str2 = "invalid content";
        } else if (!String.valueOf(-1).equals(c28976eM115959a.m115969d()) && !c28976eM115959a.m115969d().equals(messageV3.getTaskId())) {
            str2 = "invalid taskId";
        } else {
            if (c28976eM115959a.m115962a() != -1) {
                int iM115962a = c28976eM115959a.m115962a();
                if (iM115962a == 1) {
                    if (!messageV3.getActivity().contains(c28976eM115959a.m115967c())) {
                        str2 = "invalid click activity";
                    }
                    return true;
                }
                if (iM115962a == 2) {
                    if (!messageV3.getWebUrl().contains(c28976eM115959a.m115967c())) {
                        str2 = "invalid web url";
                    }
                    return true;
                }
                if (iM115962a == 3 && !MzPushMessage.fromMessageV3(messageV3).getSelfDefineContentString().contains(c28976eM115959a.m115967c())) {
                    str2 = "invalid self define";
                }
                return true;
            }
            str2 = "invalid click type";
        }
        DebugLogger.m115483e("SecurityMessage", str2);
        return false;
    }
}
