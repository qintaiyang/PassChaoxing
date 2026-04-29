package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.baidu.p117a.p118a.p119a.p120a.C4570a;
import com.chaoxing.mobile.resource.C21097f;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import javax.crypto.NoSuchPaddingException;
import l30.C37317b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LBSAuthManager {
    public static final int CODE_AUTHENTICATE_SUCC = 0;
    public static final int CODE_AUTHENTICATING = 602;
    public static final int CODE_INNER_ERROR = -1;
    public static final int CODE_KEY_NOT_EXIST = 101;
    public static final int CODE_NETWORK_FAILED = -11;
    public static final int CODE_NETWORK_INVALID = -10;
    public static final int CODE_UNAUTHENTICATE = 601;
    public static final String VERSION = "1.0.29";

    /* renamed from: a */
    private static Context f10295a = null;

    /* renamed from: b */
    private static String f10296b = null;

    /* renamed from: c */
    private static int f10297c = -1;

    /* renamed from: d */
    private static String f10298d;

    /* renamed from: e */
    private static String f10299e;

    /* renamed from: h */
    private static C4653p f10300h;

    /* renamed from: i */
    private static int f10301i;

    /* renamed from: k */
    private static LBSAuthManager f10303k;

    /* renamed from: m */
    private byte[] f10312m;

    /* renamed from: j */
    private static Hashtable f10302j = new Hashtable();

    /* renamed from: n */
    private static String f10304n = "";

    /* renamed from: o */
    private static String f10305o = "";

    /* renamed from: p */
    private static String f10306p = "";

    /* renamed from: q */
    private static boolean f10307q = false;

    /* renamed from: r */
    private static String f10308r = null;

    /* renamed from: f */
    private C4642e f10309f = null;

    /* renamed from: g */
    private C4644g f10310g = null;

    /* renamed from: l */
    private boolean f10311l = false;

    /* renamed from: s */
    private final Handler f10313s = new HandlerC4649l(this, Looper.getMainLooper());

    /* renamed from: a */
    private int m12678a(String str) {
        int i11 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            i11 = jSONObject.getInt("status");
            if (jSONObject.has(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT) && i11 == 0) {
                long j11 = jSONObject.getLong(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((jCurrentTimeMillis - j11) / 3600000.0d >= 24.0d) {
                    i11 = 601;
                } else if (this.f10311l) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
                    if (!simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)).equals(simpleDateFormat.format(Long.valueOf(j11)))) {
                        i11 = 601;
                    }
                }
            }
            if (jSONObject.has(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT) && i11 == 602) {
                if ((System.currentTimeMillis() - jSONObject.getLong(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT)) / 1000 > 180.0d) {
                    return 601;
                }
            }
            return i11;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return i11;
        }
    }

    public String decodeAESMessage(String str) {
        byte[] bArr;
        if (str != null && str.length() > 0 && (bArr = this.f10312m) != null && bArr.length > 0) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                byte[] bArrM12712a = C4640c.m12712a(str.getBytes(charset));
                byte[] bArr2 = this.f10312m;
                return new String(C4638a.m12706a(bArr2, bArr2, bArrM12712a), charset);
            } catch (Exception e11) {
                Log.e("LBSAuthManager", "decodeAESMessage", e11);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084 A[PHI: r6
  0x0084: PHI (r6v9 java.io.FileInputStream) = (r6v8 java.io.FileInputStream), (r6v10 java.io.FileInputStream) binds: [B:38:0x0082, B:44:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.BufferedReader] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m12679a(int i11) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th2;
        FileInputStream fileInputStream;
        ?? r22;
        ?? r23;
        try {
            fileInputStream = new FileInputStream(new File("/proc/" + i11 + "/cmdline"));
        } catch (FileNotFoundException unused) {
            fileInputStream = null;
            inputStreamReader = null;
        } catch (IOException unused2) {
            fileInputStream = null;
            inputStreamReader = null;
        } catch (Throwable th3) {
            inputStreamReader = null;
            bufferedReader = null;
            th2 = th3;
            fileInputStream = null;
        }
        try {
            inputStreamReader = new InputStreamReader(fileInputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    inputStreamReader.close();
                    fileInputStream.close();
                    return line;
                } catch (FileNotFoundException unused3) {
                    r23 = bufferedReader;
                    if (r23 != 0) {
                        r23.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (IOException unused4) {
                    r22 = bufferedReader;
                    if (r22 != 0) {
                        r22.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStream != null) {
                    }
                    return null;
                } catch (Throwable th4) {
                    th2 = th4;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th2;
                }
            } catch (FileNotFoundException unused5) {
                r23 = 0;
            } catch (IOException unused6) {
                r22 = 0;
            } catch (Throwable th5) {
                bufferedReader = null;
                th2 = th5;
            }
        } catch (FileNotFoundException unused7) {
            inputStreamReader = null;
            r23 = inputStreamReader;
            if (r23 != 0) {
            }
            if (inputStreamReader != null) {
            }
            if (fileInputStream != null) {
            }
            return null;
        } catch (IOException unused8) {
            inputStreamReader = null;
            r22 = inputStreamReader;
            if (r22 != 0) {
            }
            if (inputStreamReader != null) {
            }
            if (fileInputStream != null) {
            }
            return null;
        } catch (Throwable th6) {
            bufferedReader = null;
            th2 = th6;
            inputStreamReader = null;
        }
    }

    /* renamed from: b */
    private void m12695b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        if (jSONObject.has("ck")) {
            jSONObject.remove("ck");
        }
        if (jSONObject.has(SocializeProtocolConstants.PROTOCOL_KEY_EN)) {
            jSONObject.remove(SocializeProtocolConstants.PROTOCOL_KEY_EN);
        }
    }

    /* renamed from: c */
    private void m12698c(String str) {
        f10295a.getSharedPreferences("authStatus_" + m12680a(f10295a), 0).edit().putString("status", str).apply();
    }

    public static LBSAuthManager getInstance(Context context) {
        if (f10303k == null) {
            synchronized (LBSAuthManager.class) {
                try {
                    if (f10303k == null) {
                        f10303k = new LBSAuthManager(context);
                    }
                } finally {
                }
            }
        } else if (context != null) {
            f10295a = context;
        } else if (C4639b.f10314a) {
            C4639b.m12710c("input context is null");
            new RuntimeException("here").printStackTrace();
        }
        return f10303k;
    }

    /* renamed from: h */
    private void m12703h() {
        synchronized (LBSAuthManager.class) {
            if (f10300h == null) {
                C4653p c4653p = new C4653p("auth");
                f10300h = c4653p;
                c4653p.start();
                while (f10300h.f10354a == null) {
                    try {
                        C4639b.m12708a("wait for create auth thread.");
                        Thread.sleep(3L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private String m12704i() {
        try {
            JSONObject jSONObject = new JSONObject(m12705j());
            return !jSONObject.has("extend") ? "" : jSONObject.getString("extend");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: j */
    private String m12705j() {
        return f10295a.getSharedPreferences("authStatus_" + m12680a(f10295a), 0).getString("status", "{\"status\":601}");
    }

    public int authenticate(boolean z11, String str, Hashtable hashtable, LBSAuthManagerListener lBSAuthManagerListener) {
        synchronized (LBSAuthManager.class) {
            boolean z12 = false;
            if (hashtable != null) {
                try {
                    String str2 = (String) hashtable.get("zero_auth");
                    if (str2 != null && Integer.valueOf(str2).intValue() == 1) {
                        z12 = true;
                    }
                } finally {
                }
            }
            this.f10311l = z12;
            String str3 = System.currentTimeMillis() + "";
            if (lBSAuthManagerListener != null) {
                f10302j.put(str3, lBSAuthManagerListener);
            }
            String strM12681a = m12681a(f10295a, str3);
            if (strM12681a != null && !strM12681a.equals("")) {
                f10301i++;
                C4639b.m12708a(" mAuthCounter  ++ = " + f10301i);
                String strM12705j = m12705j();
                C4639b.m12708a("getAuthMessage from cache:" + strM12705j);
                int iM12678a = m12678a(strM12705j);
                if (iM12678a == 601) {
                    try {
                        m12698c(new JSONObject().put("status", 602).toString());
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                m12703h();
                C4653p c4653p = f10300h;
                if (c4653p != null && c4653p.f10354a != null) {
                    C4639b.m12708a("mThreadLooper.mHandler = " + f10300h.f10354a);
                    f10300h.f10354a.post(new RunnableC4650m(this, iM12678a, z11, str3, str, hashtable));
                    return iM12678a;
                }
                return -1;
            }
            return 101;
        }
    }

    public String getCUID() {
        if (!TextUtils.isEmpty(f10308r)) {
            return f10308r;
        }
        if (f10295a == null) {
            return "";
        }
        try {
            C4639b.m12708a("mIsPrivacyMode " + f10307q);
            if (f10307q) {
                if (!TextUtils.isEmpty(f10305o)) {
                    C4570a.m12340a(f10305o);
                }
                String strM12339a = C4570a.m12339a(f10295a);
                f10308r = strM12339a;
                C4639b.m12708a("getCUID: " + strM12339a);
                return strM12339a;
            }
            SharedPreferences sharedPreferences = f10295a.getSharedPreferences("Map_Privacy", 0);
            if (sharedPreferences.contains("cuid")) {
                return sharedPreferences.getString("cuid", "");
            }
            String str = C4654q.m12751a(UUID.randomUUID().toString().getBytes(), true) + "|MAPSDK001";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("cuid", str);
            editorEdit.apply();
            return str;
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public String getKey() {
        Context context = f10295a;
        if (context == null) {
            return "";
        }
        try {
            return getPublicKey(context);
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public String getMCode() {
        Context context = f10295a;
        return context == null ? "" : C4641d.m12715a(context);
    }

    public boolean getPrivacyMode() {
        return f10307q;
    }

    public String getPublicKey(Context context) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(f10304n)) {
            return f10304n;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.baidu.lbsapi.API_KEY");
    }

    public void setAndroidId(String str) {
        if (f10295a == null || TextUtils.isEmpty(str)) {
            return;
        }
        f10305o = str;
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        f10298d = str;
        f10299e = str2;
    }

    public void setKey(String str) {
        if (f10295a == null || TextUtils.isEmpty(str)) {
            return;
        }
        f10304n = str;
    }

    public void setPackageName(String str) {
        f10306p = str;
    }

    public void setPrivacyMode(boolean z11) {
        Context context = f10295a;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (z11) {
            editorEdit.putBoolean("privacyMode", z11);
            editorEdit.apply();
        } else {
            z11 = sharedPreferences.getBoolean("privacyMode", false);
        }
        f10307q = z11;
    }

    public void setProxy(String str, int i11) {
        f10296b = str;
        f10297c = i11;
    }

    private LBSAuthManager(Context context) {
        f10295a = context;
        C4653p c4653p = f10300h;
        if (c4653p != null && !c4653p.isAlive()) {
            f10300h = null;
        }
        C4639b.m12709b("BaiduApiAuth SDK Version:1.0.29");
        m12703h();
    }

    /* renamed from: a */
    private String m12680a(Context context) throws Throwable {
        String strM12679a;
        try {
            strM12679a = m12679a(Process.myPid());
        } catch (IOException unused) {
            strM12679a = null;
        }
        return strM12679a != null ? strM12679a : f10295a.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m12696b(String str) {
        String string;
        JSONObject jSONObject;
        String strM12681a = m12681a(f10295a, str);
        try {
            jSONObject = new JSONObject(m12705j());
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = "";
        }
        if (!jSONObject.has(SocializeProtocolConstants.PROTOCOL_KEY_AK)) {
            return true;
        }
        string = jSONObject.getString(SocializeProtocolConstants.PROTOCOL_KEY_AK);
        return (strM12681a == null || string == null || strM12681a.equals(string)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[Catch: NameNotFoundException -> 0x004d, TRY_LEAVE, TryCatch #1 {NameNotFoundException -> 0x004d, blocks: (B:17:0x0046, B:21:0x0050, B:23:0x005a), top: B:30:0x0046 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m12681a(Context context, String str) {
        LBSAuthManagerListener lBSAuthManagerListener;
        String str2 = "";
        if (!TextUtils.isEmpty(f10304n)) {
            return f10304n;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                LBSAuthManagerListener lBSAuthManagerListener2 = (LBSAuthManagerListener) f10302j.get(str);
                if (lBSAuthManagerListener2 == null) {
                    return "";
                }
                lBSAuthManagerListener2.onAuthResult(101, ErrorMessage.m12676a(101, "AndroidManifest.xml的application中没有meta-data标签"));
                return "";
            }
            String string = bundle.getString("com.baidu.lbsapi.API_KEY");
            if (string != null) {
                try {
                    if (string.equals("")) {
                        lBSAuthManagerListener = (LBSAuthManagerListener) f10302j.get(str);
                        if (lBSAuthManagerListener != null) {
                            lBSAuthManagerListener.onAuthResult(101, ErrorMessage.m12676a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    str2 = string;
                    LBSAuthManagerListener lBSAuthManagerListener3 = (LBSAuthManagerListener) f10302j.get(str);
                    if (lBSAuthManagerListener3 != null) {
                        lBSAuthManagerListener3.onAuthResult(101, ErrorMessage.m12676a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                    }
                    return str2;
                }
            } else {
                lBSAuthManagerListener = (LBSAuthManagerListener) f10302j.get(str);
                if (lBSAuthManagerListener != null) {
                }
            }
            return string;
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m12687a(String str, String str2) {
        C4653p c4653p;
        if (str == null) {
            try {
                str = m12705j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Message messageObtainMessage = this.f10313s.obtainMessage();
        int i11 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            if (!jSONObject.has(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT)) {
                jSONObject.put(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT, System.currentTimeMillis());
            }
            m12698c(jSONObject.toString());
            if (jSONObject.has(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT)) {
                jSONObject.remove(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT);
            }
            i11 = jSONObject.getInt("status");
            messageObtainMessage.what = i11;
            messageObtainMessage.obj = jSONObject;
            Bundle bundle = new Bundle();
            bundle.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle);
            this.f10313s.sendMessage(messageObtainMessage);
        } catch (JSONException e11) {
            e11.printStackTrace();
            messageObtainMessage.what = i11;
            messageObtainMessage.obj = new JSONObject();
            Bundle bundle2 = new Bundle();
            bundle2.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle2);
            this.f10313s.sendMessage(messageObtainMessage);
        }
        C4653p c4653p2 = f10300h;
        if (c4653p2 != null) {
            c4653p2.m12749c();
        }
        f10301i--;
        C4639b.m12708a("httpRequest called mAuthCounter-- = " + f10301i);
        if (f10301i == 0 && (c4653p = f10300h) != null) {
            c4653p.m12747a();
            f10300h = null;
        }
    }

    /* renamed from: a */
    private void m12688a(HashMap map, String str, String str2) {
        if (map == null || map.size() <= 0 || str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        try {
            String strM12752a = C4655r.m12752a(str2);
            if (strM12752a == null || strM12752a.length() <= 0) {
                map.put(str, str2);
            } else {
                map.put(str, strM12752a);
            }
        } catch (Exception e11) {
            map.put(str, str2);
            Log.e("LBSAuthManager", "encodeAuthParam", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12689a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has(SocializeProtocolConstants.PROTOCOL_KEY_EN)) {
            return;
        }
        if (jSONObject.optInt(SocializeProtocolConstants.PROTOCOL_KEY_EN, 0) == 0) {
            if (jSONObject.optString("ck").length() > 0) {
                this.f10312m = C4640c.m12712a(jSONObject.optString("ck").getBytes(StandardCharsets.UTF_8));
            }
        } else {
            m12690a(jSONObject, SocializeProtocolConstants.PROTOCOL_KEY_AK);
            m12690a(jSONObject, "ck");
            m12690a(jSONObject, "sk");
            m12690a(jSONObject, "uid");
            m12695b(jSONObject);
        }
    }

    /* renamed from: a */
    private void m12690a(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.length() <= 0 || str == null || str.length() <= 0 || !jSONObject.has(str)) {
            return;
        }
        try {
            byte[] bArrM12755b = C4655r.m12755b(jSONObject.optString(str));
            if (bArrM12755b != null && bArrM12755b.length > 0) {
                jSONObject.put(str, new String(bArrM12755b, StandardCharsets.UTF_8));
                if ("ck".equals(str)) {
                    this.f10312m = bArrM12755b;
                    return;
                }
                return;
            }
            jSONObject.put(str, "");
            jSONObject.put("decode_status", -1);
        } catch (Exception e11) {
            Log.e("LBSAuthManager", " decodeAuthResult ", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12691a(boolean z11, String str, Hashtable hashtable, String str2, String str3, int i11, String str4, String str5) throws NoSuchAlgorithmException {
        String strM12714a;
        StringBuilder sb2;
        int i12;
        String strM12681a = m12681a(f10295a, str2);
        if (strM12681a == null || strM12681a.equals("")) {
            return;
        }
        HashMap map = new HashMap();
        C4655r.m12753a();
        map.put("pk", C4655r.m12754b() != null ? C4655r.m12754b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        C4639b.m12708a("url:https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        m12688a(map, SocializeProtocolConstants.PROTOCOL_KEY_AK, strM12681a);
        C4639b.m12708a("ak:" + ((String) map.get(SocializeProtocolConstants.PROTOCOL_KEY_AK)));
        m12688a(map, C21097f.f77402m, C4641d.m12715a(f10295a));
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry entry : hashtable.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                    map.put(str6, str7);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(f10305o) ? getCUID() : f10308r;
        C4639b.m12708a("cuid:" + f10308r);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", f10295a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strM12714a = C4641d.m12714a();
        } catch (Exception unused) {
            strM12714a = "";
        }
        if (TextUtils.isEmpty(strM12714a)) {
            map.put("language", "");
        } else {
            map.put("language", strM12714a);
        }
        if (z11) {
            if (z11) {
                sb2 = new StringBuilder();
                i12 = 1;
            } else {
                sb2 = new StringBuilder();
                i12 = 0;
            }
            sb2.append(i12);
            sb2.append("");
            map.put("force", sb2.toString());
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strM12704i = m12704i();
        if (!TextUtils.isEmpty(strM12704i)) {
            map.put("extend", strM12704i);
        }
        C4642e c4642e = new C4642e(f10295a);
        this.f10309f = c4642e;
        c4642e.m12727a(map, str3, i11, str4, str5, new C4651n(this, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12692a(boolean z11, String str, Hashtable hashtable, String[] strArr, String str2, String str3, int i11, String str4, String str5) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String strM12714a;
        StringBuilder sb2;
        String strM12681a = m12681a(f10295a, str2);
        if (strM12681a == null || strM12681a.equals("")) {
            return;
        }
        HashMap map = new HashMap();
        C4655r.m12753a();
        map.put("pk", C4655r.m12754b() != null ? C4655r.m12754b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        m12688a(map, SocializeProtocolConstants.PROTOCOL_KEY_AK, strM12681a);
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry entry : hashtable.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                    map.put(str6, str7);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(f10305o) ? getCUID() : f10308r;
        C4639b.m12708a("sendAuthRequests : cuid: " + cuid);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", f10295a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strM12714a = C4641d.m12714a();
        } catch (Exception unused) {
            strM12714a = "";
        }
        if (TextUtils.isEmpty(strM12714a)) {
            map.put("language", "");
        } else {
            map.put("language", strM12714a);
        }
        if (z11) {
            if (z11) {
                sb2 = new StringBuilder();
                sb2.append(1);
            } else {
                sb2 = new StringBuilder();
                sb2.append(0);
            }
            sb2.append("");
            map.put("force", sb2.toString());
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strM12704i = m12704i();
        if (!TextUtils.isEmpty(strM12704i)) {
            map.put("extend", strM12704i);
        }
        String[] strArr2 = new String[strArr.length];
        for (int i12 = 0; i12 < strArr.length; i12++) {
            String strM12752a = C4655r.m12752a(strArr[i12]);
            if (strM12752a == null || strM12752a.length() <= 0) {
                strArr2[i12] = strArr[i12];
            } else {
                strArr2[i12] = strM12752a;
            }
        }
        C4644g c4644g = new C4644g(f10295a);
        this.f10310g = c4644g;
        c4644g.m12734a(map, strArr2, str3, i11, str4, str5, new C4652o(this, str2));
    }
}
