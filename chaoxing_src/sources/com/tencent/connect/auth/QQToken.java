package com.tencent.connect.auth;

import android.annotation.TargetApi;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30390b;
import com.tencent.open.utils.C30413a;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30426n;
import com.tencent.open.web.security.JniInterface;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class QQToken {
    public static final int AUTH_QQ = 2;
    public static final int AUTH_QZONE = 3;
    public static final int AUTH_WEB = 1;

    /* renamed from: g */
    private static SharedPreferences f115408g;

    /* renamed from: a */
    private String f115409a;

    /* renamed from: b */
    private String f115410b;

    /* renamed from: c */
    private String f115411c;

    /* renamed from: d */
    private int f115412d = 1;

    /* renamed from: e */
    private long f115413e = -1;

    /* renamed from: f */
    private C30413a f115414f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m122802a(String str) {
        if (this.f115414f == null) {
            SLog.m123118i("QQToken", "initAESUtils " + str);
            this.f115414f = new C30413a(C30420h.m123213a());
            SLog.m123118i("QQToken", "initAESUtils " + str + " end");
        }
    }

    /* renamed from: b */
    private static String m122804b(String str) {
        return Base64.encodeToString(C30426n.m123319j(str), 2) + "_aes_google";
    }

    @Deprecated
    /* renamed from: d */
    private static String m122806d(String str) {
        return Base64.encodeToString(C30426n.m123319j(str), 2) + "_spkey";
    }

    public String getAccessToken() {
        return this.f115410b;
    }

    public String getAppId() {
        return this.f115409a;
    }

    public int getAuthSource() {
        return this.f115412d;
    }

    public long getExpireTimeInSecond() {
        return this.f115413e;
    }

    public String getOpenId() {
        return this.f115411c;
    }

    public String getOpenIdWithCache() {
        String openId = getOpenId();
        try {
            if (!TextUtils.isEmpty(openId)) {
                SLog.m123118i("QQToken", "getOpenId from field openId = " + openId + " appId = " + this.f115409a);
                return openId;
            }
            JSONObject jSONObjectLoadSession = loadSession(this.f115409a);
            if (jSONObjectLoadSession != null) {
                openId = jSONObjectLoadSession.getString("openid");
                if (!TextUtils.isEmpty(openId)) {
                    setOpenId(openId);
                }
            }
            SLog.m123118i("QQToken", "getOpenId from Session openId = " + openId + " appId = " + this.f115409a);
            return openId;
        } catch (Exception e11) {
            SLog.m123118i("QQToken", "getLocalOpenIdByAppId " + e11.toString());
            return openId;
        }
    }

    public boolean isSessionValid() {
        return this.f115410b != null && System.currentTimeMillis() < this.f115413e;
    }

    public JSONObject loadSession(String str) {
        try {
            m122802a("loadSession");
            return m122800a(str, this.f115414f);
        } catch (Exception e11) {
            SLog.m123118i("QQToken", "login loadSession" + e11.toString());
            return null;
        }
    }

    public boolean saveSession(JSONObject jSONObject) {
        try {
            m122802a("saveSession");
            return m122803a(this.f115409a, jSONObject, this.f115414f);
        } catch (Exception e11) {
            SLog.m123118i("QQToken", "login saveSession" + e11.toString());
            return false;
        }
    }

    public void setAccessToken(String str, String str2) throws NumberFormatException {
        this.f115410b = str;
        this.f115413e = 0L;
        if (str2 != null) {
            this.f115413e = System.currentTimeMillis() + (Long.parseLong(str2) * 1000);
        }
    }

    public void setAppId(String str) {
        this.f115409a = str;
    }

    public void setAuthSource(int i11) {
        this.f115412d = i11;
    }

    public void setOpenId(String str) {
        this.f115411c = str;
        C30390b.m123057a().m123066a(str);
    }

    public QQToken(String str) {
        this.f115409a = str;
        try {
            new Thread() { // from class: com.tencent.connect.auth.QQToken.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    QQToken.this.m122802a("create");
                }
            }.start();
        } catch (Exception unused) {
        }
    }

    @Deprecated
    /* renamed from: c */
    private static String m122805c(String str) {
        return Base64.encodeToString(C30426n.m123319j(str), 2);
    }

    public void removeSession(String str) {
        SharedPreferences.Editor editorEdit = m122799a().edit();
        editorEdit.remove(m122806d(str));
        editorEdit.remove(m122806d(str));
        editorEdit.remove(m122804b(str));
        editorEdit.apply();
        SLog.m123118i("QQToken", "removeSession sucess");
    }

    @TargetApi(11)
    /* renamed from: a */
    private static synchronized SharedPreferences m122799a() {
        try {
            if (f115408g == null) {
                f115408g = C30420h.m123213a().getSharedPreferences("token_info_file", 0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f115408g;
    }

    /* renamed from: a */
    private static synchronized JSONObject m122800a(String str, C30413a c30413a) {
        String strM123185b;
        if (C30420h.m123213a() == null) {
            SLog.m123118i("QQToken", "loadJsonPreference context null");
            return null;
        }
        if (str == null) {
            SLog.m123118i("QQToken", "loadJsonPreference prefKey is null");
            return null;
        }
        String string = m122799a().getString(m122804b(str), "");
        if (TextUtils.isEmpty(string)) {
            if (!JniInterface.isJniOk) {
                C30424l.m123248a(AuthAgent.SECURE_LIB_FILE_NAME, AuthAgent.SECURE_LIB_NAME, 5);
                JniInterface.loadSo();
            }
            if (!JniInterface.isJniOk) {
                SLog.m123118i("QQToken", "loadJsonPreference jni load fail SECURE_LIB_VERSION=5");
                return null;
            }
            String strM122806d = m122806d(str);
            String string2 = m122799a().getString(strM122806d, "");
            try {
                if (TextUtils.isEmpty(string2)) {
                    String strM122805c = m122805c(str);
                    String string3 = m122799a().getString(strM122805c, "");
                    try {
                        if (TextUtils.isEmpty(string3)) {
                            SLog.m123118i("QQToken", "loadJsonPreference oldDesValue null");
                            return null;
                        }
                        strM123185b = JniInterface.m123331d1(string3);
                        if (TextUtils.isEmpty(strM123185b)) {
                            SLog.m123118i("QQToken", "loadJsonPreference decodeResult d1 empty");
                            return null;
                        }
                        m122803a(str, new JSONObject(strM123185b), c30413a);
                    } catch (Exception e11) {
                        SLog.m123117e("QQToken", "Catch Exception", e11);
                        return null;
                    } finally {
                        m122799a().edit().remove(strM122805c).apply();
                    }
                } else {
                    strM123185b = JniInterface.m123332d2(string2);
                    m122803a(str, new JSONObject(strM123185b), c30413a);
                }
            } catch (Exception e12) {
                SLog.m123117e("QQToken", "Catch Exception", e12);
                return null;
            } finally {
                m122799a().edit().remove(strM122806d).apply();
            }
        }
        strM123185b = c30413a.m123185b(string);
        try {
            JSONObject jSONObject = new JSONObject(strM123185b);
            SLog.m123118i("QQToken", "loadJsonPreference sucess");
            return jSONObject;
        } catch (Exception e13) {
            SLog.m123118i("QQToken", "loadJsonPreference decode " + e13.toString());
            return null;
        }
    }

    /* renamed from: a */
    private static synchronized boolean m122803a(String str, JSONObject jSONObject, C30413a c30413a) {
        if (C30420h.m123213a() == null) {
            SLog.m123118i("QQToken", "saveJsonPreference context null");
            return false;
        }
        if (str != null && jSONObject != null) {
            try {
                String string = jSONObject.getString("expires_in");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put(Constants.PARAM_EXPIRES_TIME, System.currentTimeMillis() + (Long.parseLong(string) * 1000));
                    String strM122804b = m122804b(str);
                    String strM123184a = c30413a.m123184a(jSONObject.toString());
                    if (strM122804b.length() > 6 && strM123184a != null) {
                        m122799a().edit().putString(strM122804b, strM123184a).commit();
                        SLog.m123118i("QQToken", "saveJsonPreference sucess");
                        return true;
                    }
                    SLog.m123118i("QQToken", "saveJsonPreference keyEncode or josnEncode null");
                    return false;
                }
                SLog.m123118i("QQToken", "expires is null");
                return false;
            } catch (Exception e11) {
                SLog.m123116e("QQToken", "saveJsonPreference exception:" + e11.toString());
                return false;
            }
        }
        SLog.m123118i("QQToken", "saveJsonPreference prefKey or jsonObject null");
        return false;
    }
}
