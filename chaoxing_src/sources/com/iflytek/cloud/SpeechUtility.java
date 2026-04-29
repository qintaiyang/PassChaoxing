package com.iflytek.cloud;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import com.iflytek.speech.SpeechComponent;
import com.iflytek.speech.UtilityConfig;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import m90.C37700a;
import o90.C38121b;
import o90.HandlerC38120a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeechUtility extends z743z {
    public static final z743z.z895z DEF_ENGINE_MODE = z743z.z895z.MSC;
    public static final String TAG_RESOURCE_CONTENT = "tag_rescontent";
    public static final String TAG_RESOURCE_RESULT = "result";
    public static final String TAG_RESOURCE_RET = "ret";

    /* renamed from: f */
    private static SpeechUtility f105893f;

    /* renamed from: c */
    private Context f105896c;

    /* renamed from: e */
    protected z743z.z895z f105898e;

    /* renamed from: a */
    private ArrayList<SpeechComponent> f105894a = new ArrayList<>();

    /* renamed from: b */
    private int f105895b = -1;

    /* renamed from: d */
    private boolean f105897d = false;

    /* renamed from: a */
    private void m113232a(String str) {
    }

    /* renamed from: b */
    private boolean m113235b(String str) {
        return false;
    }

    /* renamed from: c */
    public boolean m113238c() {
        try {
            return this.f105896c.getPackageManager().getPackageInfo(UtilityConfig.COMPONENT_PKG, 0) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public boolean checkServiceInstalled() {
        boolean z11 = false;
        int i11 = -1;
        try {
            PackageInfo packageInfo = this.f105896c.getPackageManager().getPackageInfo(UtilityConfig.COMPONENT_PKG, 0);
            if (packageInfo != null) {
                z11 = true;
                i11 = packageInfo.versionCode;
            }
        } catch (Throwable unused) {
        }
        if (z11 != this.f105897d || this.f105895b != i11) {
            this.f105897d = z11;
            this.f105895b = i11;
            if (SpeechRecognizer.getRecognizer() != null) {
                SpeechRecognizer.getRecognizer().m113227a(this.f105896c);
            }
            if (SpeechSynthesizer.getSynthesizer() != null) {
                SpeechSynthesizer.getSynthesizer().m113228a(this.f105896c);
            }
            if (SpeechUnderstander.getUnderstander() != null) {
                SpeechUnderstander.getUnderstander().m113230a(this.f105896c);
            }
            if (TextUnderstander.getTextUnderstander() != null) {
                TextUnderstander.getTextUnderstander().m113240a(this.f105896c);
            }
        }
        return z11;
    }

    /* renamed from: a */
    private static boolean m113233a(Context context) {
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        DebugLog.LogD("process name:" + runningAppProcessInfo.processName);
                        if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).packageName.equals(runningAppProcessInfo.processName)) {
                            DebugLog.LogD("process name:" + runningAppProcessInfo.processName + "is own process");
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e11) {
            DebugLog.LogE(e11);
        }
        return false;
    }

    /* renamed from: b */
    private void m113234b() {
        if (checkServiceInstalled()) {
            m113232a(UtilityConfig.ACTION_SPEECH_RECOGNIZER);
            m113232a(UtilityConfig.ACTION_SPEECH_SYNTHESIZER);
            m113232a(UtilityConfig.ACTION_SPEECH_UNDERSTANDER);
            m113232a(UtilityConfig.ACTION_TEXT_UNDERSTANDER);
            m113232a(UtilityConfig.ACTION_SPEECH_WAKEUP);
        }
    }

    public static synchronized SpeechUtility createUtility(Context context, String str) {
        synchronized (z743z.sSync) {
            if (f105893f == null) {
                C37700a c37700a = new C37700a();
                c37700a.m154854t(str);
                if (c37700a.m154847j(SpeechConstant.FORCE_LOGIN, false) || m113233a(context.getApplicationContext())) {
                    try {
                        f105893f = new SpeechUtility(context, str);
                    } catch (SpeechError e11) {
                        DebugLog.LogE("init failed");
                        DebugLog.LogE(e11);
                    }
                } else {
                    DebugLog.LogE("init failed, please call this method in your main process!");
                    f105893f = null;
                }
            }
        }
        return f105893f;
    }

    public static synchronized SpeechUtility getUtility() {
        return f105893f;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        boolean zM113237e;
        if (f105893f != null) {
            super.destroy();
            zM113237e = m113237e();
        } else {
            zM113237e = true;
        }
        if (!zM113237e) {
            return zM113237e;
        }
        DebugLog.LogD("SpeechUtility destory success");
        synchronized (z743z.sSync) {
            f105893f = null;
        }
        return zM113237e;
    }

    public String getComponentUrl() {
        StringBuffer stringBuffer = new StringBuffer(UtilityConfig.COMPONENT_URL);
        UtilityConfig.appendHttpParam(stringBuffer, "key", URLEncoder.encode(Base64.encodeToString(UtilityConfig.getComponentUrlParam(this.f105896c).getBytes(), 0)));
        UtilityConfig.appendHttpParam(stringBuffer, "version", "2.0");
        return stringBuffer.toString();
    }

    public z743z.z895z getEngineMode() {
        return this.f105898e;
    }

    public String getPlusLocalInfo(String str) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        if (!checkServiceInstalled()) {
            jSONObject.put(TAG_RESOURCE_RET, 21001);
            return jSONObject.toString();
        }
        if (getServiceVersion() < 97) {
            jSONObject.put(TAG_RESOURCE_RET, ErrorCode.ERROR_VERSION_LOWER);
            return jSONObject.toString();
        }
        if (10000 <= getServiceVersion() && getServiceVersion() <= 11000) {
            jSONObject.put(TAG_RESOURCE_RET, ErrorCode.ERROR_SYSTEM_PREINSTALL);
            return jSONObject.toString();
        }
        Cursor cursorQuery = this.f105896c.getContentResolver().query(Uri.parse("content://com.iflytek.vflynote.providers.LocalResourceProvider"), null, str, null, null);
        int columnIndex = cursorQuery.getColumnIndex(TAG_RESOURCE_CONTENT);
        if (cursorQuery.moveToFirst()) {
            string = cursorQuery.getString(columnIndex);
            Log.v("SpeechUtility", string);
        } else {
            string = "";
        }
        cursorQuery.close();
        if (TextUtils.isEmpty(string)) {
            jSONObject.put(TAG_RESOURCE_RET, 20004);
            return jSONObject.toString();
        }
        jSONObject.put(TAG_RESOURCE_RET, 0);
        jSONObject.put("result", new JSONObject(string));
        return jSONObject.toString();
    }

    public int getServiceVersion() throws PackageManager.NameNotFoundException {
        if (this.f105895b < 0) {
            try {
                PackageInfo packageInfo = this.f105896c.getPackageManager().getPackageInfo(UtilityConfig.COMPONENT_PKG, 0);
                if (packageInfo != null) {
                    this.f105895b = packageInfo.versionCode;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return this.f105895b;
    }

    public int openEngineSettings(String str) {
        String str2 = UtilityConfig.SETTINGS_ACTION_MAIN;
        String str3 = UtilityConfig.COMPONENT_PKG;
        try {
            Intent intent = new Intent();
            intent.setPackage(UtilityConfig.COMPONENT_PKG);
            if ("tts".equals(str) && m113235b(UtilityConfig.SETTINGS_ACTION_TTS)) {
                str2 = UtilityConfig.SETTINGS_ACTION_TTS;
            } else {
                if (!"asr".equals(str) || !m113235b(UtilityConfig.SETTINGS_ACTION_ASR)) {
                    if (m113235b(UtilityConfig.SETTINGS_ACTION_MAIN)) {
                    }
                    intent.setAction(str3);
                    intent.addFlags(268435456);
                    this.f105896c.startActivity(intent);
                    return 0;
                }
                str2 = UtilityConfig.SETTINGS_ACTION_ASR;
            }
            str3 = str2;
            intent.setAction(str3);
            intent.addFlags(268435456);
            this.f105896c.startActivity(intent);
            return 0;
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            return 21002;
        }
    }

    public String[] queryAvailableEngines() {
        this.f105894a.clear();
        m113234b();
        ArrayList arrayList = new ArrayList();
        Iterator<SpeechComponent> it = this.f105894a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getEngines());
        }
        String[] strArr = new String[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            strArr[i11] = (String) arrayList.get(i11);
        }
        return strArr;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean setParameter(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        super.setParameter(str, str2);
        if (!MSC.isLoaded() || "params".equals(str)) {
            return true;
        }
        try {
            return MSC.QMSPSetParam(str.getBytes("utf-8"), str2.getBytes("utf-8")) == 0;
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            return false;
        } catch (UnsatisfiedLinkError e12) {
            DebugLog.LogE(e12);
            return false;
        }
    }

    private SpeechUtility(Context context, String str) throws SpeechError, UnsupportedEncodingException {
        this.f105896c = null;
        this.f105898e = DEF_ENGINE_MODE;
        this.f105896c = context.getApplicationContext();
        super.setParameter("params", str);
        MSC.loadLibrary(this.mSessionParams.m154841d(SpeechConstant.LIB_NAME, SpeechConstant.MODE_MSC));
        DebugLog.updateJniLogStatus();
        setParameter("params", str);
        this.f105898e = z743z.z895z.MSC;
        int iM113236d = m113236d();
        if (iM113236d == 0) {
            m113234b();
            DebugLog.LogD("DC init enable=" + getParameter("lxy_tp_dc"));
            return;
        }
        throw new SpeechError(iM113236d);
    }

    /* renamed from: d */
    private int m113236d() {
        if (!MSC.isLoaded()) {
            return 21002;
        }
        DebugLog.LogD("SpeechUtility start login");
        SpeechError speechErrorM156903a = new HandlerC38120a(this.f105896c, this.mSessionParams).m156903a(this.mSessionParams.m154840c("usr"), this.mSessionParams.m154840c("pwd"));
        if (speechErrorM156903a == null) {
            return 0;
        }
        return speechErrorM156903a.getErrorCode();
    }

    /* renamed from: e */
    private boolean m113237e() {
        if (MSC.isLoaded()) {
            return C38121b.m156910b();
        }
        return true;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public String getParameter(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.mSessionParams.m154850o(str)) {
            return super.getParameter(str);
        }
        if (!MSC.isLoaded()) {
            return null;
        }
        try {
            if (!str.equals("ver_msc") && !str.equals("ver_asr") && !str.equals("ver_tts") && !str.equals("ver_ivw")) {
                byte[] bytes = str.getBytes("utf-8");
                MSCSessionInfo mSCSessionInfo = new MSCSessionInfo();
                if (MSC.QMSPGetParam(bytes, mSCSessionInfo) == 0) {
                    return new String(mSCSessionInfo.buffer, "utf-8");
                }
            } else {
                byte[] bytes2 = str.getBytes("utf-8");
                MSCSessionInfo mSCSessionInfo2 = new MSCSessionInfo();
                String str2 = new String(MSC.QMSPGetVersion(bytes2, mSCSessionInfo2), "utf-8");
                if (mSCSessionInfo2.errorcode == 0) {
                    return str2;
                }
            }
        } catch (Exception e11) {
            DebugLog.LogS(e11);
        } catch (UnsatisfiedLinkError e12) {
            DebugLog.LogS(e12);
        }
        return null;
    }
}
