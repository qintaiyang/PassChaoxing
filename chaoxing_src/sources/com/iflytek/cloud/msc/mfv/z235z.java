package com.iflytek.cloud.msc.mfv;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.IdentityListener;
import com.iflytek.cloud.IdentityResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.module.z986z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import j90.C35111a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import m90.C37700a;
import org.json.JSONException;
import org.json.JSONObject;
import z102z.C41831d;
import z102z.C41838k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z235z extends com.iflytek.cloud.msc.module.z895z {

    /* renamed from: p */
    private static final String f105997p = "z235z";

    /* renamed from: q */
    public static int f105998q;

    /* renamed from: r */
    public static int f105999r;

    /* renamed from: a */
    private boolean f106000a;

    /* renamed from: b */
    protected volatile IdentityListener f106001b;

    /* renamed from: c */
    protected boolean f106002c;

    /* renamed from: d */
    protected boolean f106003d;

    /* renamed from: e */
    protected boolean f106004e;

    /* renamed from: f */
    protected z895z f106005f;

    /* renamed from: g */
    private C41838k f106006g;

    /* renamed from: h */
    protected String f106007h;

    /* renamed from: i */
    protected z986z f106008i;

    /* renamed from: j */
    private HashMap<String, C37700a> f106009j;

    /* renamed from: k */
    private HashMap<String, StringBuffer> f106010k;

    /* renamed from: l */
    private HashMap<String, Boolean> f106011l;

    /* renamed from: m */
    private String f106012m;

    /* renamed from: n */
    private int f106013n;

    /* renamed from: o */
    long f106014o;

    /* renamed from: a */
    public C41838k m113283a() {
        return this.f106006g;
    }

    /* renamed from: a */
    public synchronized void m113284a(IdentityListener identityListener) {
        this.f106001b = identityListener;
        DebugLog.LogD("startWorking called");
        start();
    }

    /* renamed from: b */
    public void m113288b() {
        if (z895z.z235z.recording == getStatus()) {
            DebugLog.LogD("mfv msc vadEndCall");
            if (this.f106001b != null) {
                this.f106001b.onEvent(10013, 0, 0, null);
            }
            m113287a(SpeechConstant.ENG_IVP, false);
        }
    }

    public void callbackVolume(byte[] bArr, int i11) {
        if (this.f106001b == null || !isRunning()) {
            return;
        }
        this.f106001b.onEvent(10012, i11, 0, null);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void cancel(boolean z11) {
        if (z11 && isRunning() && this.f106001b != null) {
            DebugLog.LogD("cancel");
            this.f106001b.onError(new SpeechError(ErrorCode.ERROR_INTERRUPT));
        }
        if (getStatus() == z895z.z235z.recording) {
            this.f106004e = true;
        }
        super.cancel(z11);
    }

    public void errCb(char[] cArr, int i11, byte[] bArr) {
        DebugLog.LogD(f105997p, "clientSessionID:" + new String(cArr) + "errorcode:" + i11);
        Bundle bundle = new Bundle();
        bundle.putString("session_id", getSessionID());
        this.f106001b.onEvent(20001, 0, 0, bundle);
        exit(new SpeechError(i11));
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.f106005f.getClientID();
    }

    public z986z getPerfLog() {
        return this.f106008i;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        if (TextUtils.isEmpty(this.f106012m)) {
            this.f106012m = this.f106005f.getSessionID();
        }
        return this.f106012m;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("onSessionEnd");
        f105998q = this.f106005f.getIntValue(com.iflytek.cloud.msc.module.z895z.TAG_UPFLOW);
        f105999r = this.f106005f.getIntValue(com.iflytek.cloud.msc.module.z895z.TAG_DOWNFLOW);
        getSessionID();
        if (this.f106007h == null && speechError == null && getParam().m154847j(SpeechConstant.ASR_NOMATCH_ERROR, true)) {
            speechError = new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
        }
        if (speechError != null) {
            this.f106008i.m113299a("app_ret", speechError.getErrorCode(), false);
        } else {
            this.f106008i.m113299a("app_ret", 0L, false);
        }
        this.f106008i.m113300a("rec_ustop", this.f106004e ? "1" : "0", false);
        this.f106005f.setParam("sessinfo", this.f106008i.m113297a());
        C35111a.m139290a("SessionEndBegin", null);
        if (this.mUserCancel) {
            this.f106005f.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f106005f.sessionEnd("error" + speechError.getErrorCode());
        } else {
            this.f106005f.sessionEnd("success");
        }
        C35111a.m139290a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f106001b != null) {
            if (!this.mUserCancel && speechError != null) {
                this.f106001b.onError(speechError);
            }
            this.f106001b.onEvent(10011, 0, 0, null);
        }
        this.f106001b = null;
    }

    public void proc_Msg_Record_Data(Message message) throws Exception {
        HashMap map = (HashMap) message.obj;
        byte[] bArr = (byte[]) map.get("data");
        String str = (String) map.get("ssub");
        C37700a c37700a = this.f106009j.get(str);
        StringBuffer stringBuffer = this.f106010k.get(str);
        String strM154840c = c37700a.m154840c(SpeechConstant.MFV_DATA_PATH);
        if (!TextUtils.isEmpty(strM154840c) && bArr != null) {
            this.f106006g.m169211b(strM154840c, bArr);
        }
        Boolean bool = this.f106011l.get(str);
        if (bool == null) {
            bool = Boolean.TRUE;
        }
        if (SpeechConstant.ENG_IVP.equals(str) && this.f106000a) {
            m113286a(stringBuffer, bArr, bool.booleanValue(), true);
        } else {
            m113286a(stringBuffer, bArr, bool.booleanValue(), false);
        }
        if (bool.booleanValue()) {
            this.f106011l.put(str, Boolean.FALSE);
        }
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        int i11 = message.arg1;
        byte[] bArr = (byte[]) message.obj;
        if (i11 == 0) {
            if (!this.f106003d) {
                this.f106003d = true;
                this.f106008i.m113298a("app_frs");
            }
            notifyResult(false, bArr);
            return;
        }
        if (i11 != 5) {
            return;
        }
        if (!this.f106003d) {
            this.f106003d = true;
            this.f106008i.m113298a("app_frs");
        }
        this.f106008i.m113298a("app_lrs");
        notifyResult(true, bArr);
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("[mfv]start connecting");
        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
    }

    public void rsltCb(char[] cArr, byte[] bArr, int i11, int i12) {
        if (bArr != null) {
            DebugLog.LogD(f105997p, "rsltCb:" + i12 + "result:" + new String(bArr));
        } else {
            DebugLog.LogI(f105997p, "rsltCb:" + i12 + "result:null");
        }
        Message messageObtainMessage = obtainMessage(4, i12, 0, bArr);
        if (hasMessages(4)) {
            sendMsg(messageObtainMessage, z895z.EnumC42215z895z.normal, false, 0);
        } else {
            sendMsg(messageObtainMessage, z895z.EnumC42215z895z.max, false, 0);
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void start() {
        this.f106008i.m113301a(getParam());
        super.start();
    }

    public void stusCb(char[] cArr, int i11, int i12, byte[] bArr, int i13) {
        DebugLog.LogD(f105997p, "stusCb:" + i12 + ",type:" + i11);
        if (i11 == 0 && 3 == i12) {
            m113288b();
        }
        if (1 == i11) {
            String[] strArrSplit = getParam().m154841d(SpeechConstant.MFV_SCENES, "").split("\\|");
            if (strArrSplit == null || strArrSplit.length >= 2) {
                try {
                    String str = new String(bArr, "utf-8");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sub", str);
                    jSONObject.put("sret", i12);
                    jSONObject.put(SpeechUtility.TAG_RESOURCE_RET, i12);
                    jSONObject.put("sst", this.f106009j.get(str).m154840c("sst"));
                    if (this.f106001b != null) {
                        this.f106001b.onResult(new IdentityResult(jSONObject.toString()), true);
                    }
                } catch (UnsupportedEncodingException e11) {
                    DebugLog.LogE(e11);
                } catch (JSONException e12) {
                    DebugLog.LogE(e12);
                }
            }
        }
    }

    public z235z(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f106000a = true;
        this.f106001b = null;
        this.f106002c = false;
        this.f106003d = false;
        this.f106004e = false;
        this.f106005f = new z895z();
        this.f106007h = null;
        this.f106008i = new z986z();
        this.f106009j = null;
        this.f106010k = null;
        this.f106012m = null;
        this.f106013n = 0;
        this.f106014o = 0L;
        this.f106006g = new C41838k();
        this.f106004e = false;
        this.f106009j = new HashMap<>();
        this.f106010k = new HashMap<>();
        this.f106011l = new HashMap<>();
        setParams(c37700a);
    }

    private void notifyResult(boolean z11, byte[] bArr) throws SpeechError, UnsupportedEncodingException {
        this.mStatusBegin = SystemClock.elapsedRealtime();
        if (bArr != null && bArr.length > 0) {
            String strReplace = new String(bArr, "utf-8").replace("\"return\"", "\"ret\"");
            this.f106007h = strReplace;
            if (this.f106001b != null && isRunning()) {
                Bundle bundle = new Bundle();
                bundle.putString("session_id", getSessionID());
                this.f106001b.onEvent(20001, 0, 0, bundle);
                IdentityResult identityResult = new IdentityResult(strReplace);
                C35111a.m139290a("GetNotifyResult", null);
                this.f106001b.onResult(identityResult, z11);
            }
            DebugLog.LogD("msc result time:" + System.currentTimeMillis());
            if (z11) {
                exit(null);
                return;
            }
            return;
        }
        throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onMsgProcess(Message message) throws Exception {
        super.onMsgProcess(message);
        int i11 = message.what;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 7) {
                                if (i11 != 9) {
                                    return;
                                }
                                m113288b();
                                return;
                            }
                            proc_Msg_Netperf();
                            return;
                        }
                        proc_Msg_Result(message);
                        return;
                    }
                    m113282a(message);
                    return;
                }
                proc_Msg_Record_Data(message);
                return;
            }
            proc_Msg_Session_Begin();
            return;
        }
        proc_Msg_Start();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onParseParam() {
        this.mSpeechTimeOut = getParam().m154838a(SpeechConstant.KEY_SPEECH_TIMEOUT, this.mSpeechTimeOut);
        DebugLog.LogD("mSpeechTimeOut=" + this.mSpeechTimeOut);
        super.onParseParam();
    }

    public void proc_Msg_Netperf() {
        if (isRunning()) {
            int intValue = this.f106005f.getIntValue(com.iflytek.cloud.msc.module.z895z.TAG_NETPERF);
            if (this.f106001b != null) {
                this.f106001b.onEvent(10001, intValue, 0, null);
            }
            sendMsg(7, z895z.EnumC42215z895z.normal, false, 100);
        }
    }

    public void proc_Msg_Session_Begin() throws Exception {
        if (getParam().m154847j(SpeechConstant.NET_CHECK, true)) {
            C41831d.m169171b(this.mContext);
        }
        C35111a.m139290a("SDKSessionBegin", null);
        this.f106008i.m113298a("app_ssb");
        int iSessionBegin = this.f106005f.sessionBegin(this.mContext, null, this);
        if (iSessionBegin == 0 && this.f106005f.mClientID != null) {
            if (isRunning()) {
                MSC.QMFVRegisterNotify(this.f106005f.mClientID, "rsltCb", "stusCb", "errCb", this);
                setStatus(z895z.z235z.recording);
                if (getParam().m154847j(SpeechConstant.ASR_NET_PERF, false)) {
                    sendMsg(7, z895z.EnumC42215z895z.max, false, 0);
                    return;
                }
                return;
            }
            return;
        }
        int i11 = this.f106013n + 1;
        this.f106013n = i11;
        if (i11 <= 40) {
            if (isRunning()) {
                Thread.sleep(15L);
                sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
                return;
            }
            return;
        }
        throw new SpeechError(iSessionBegin);
    }

    /* renamed from: a */
    public synchronized boolean m113287a(String str, boolean z11) {
        DebugLog.LogD("stopRecognize, current status is :" + getStatus() + " usercancel : " + z11);
        this.f106008i.m113298a("app_stop");
        this.f106004e = z11;
        sendMsg(obtainMessage(3, str));
        return true;
    }

    /* renamed from: a */
    private void m113282a(Message message) throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("recording stop");
        this.f106008i.m113298a("app_lau");
        this.f106011l.put((String) message.obj, Boolean.TRUE);
        this.f106005f.m113290a((String) message.obj);
        updateTimeoutMsg();
    }

    /* renamed from: a */
    public void m113286a(StringBuffer stringBuffer, byte[] bArr, boolean z11, boolean z12) throws SpeechError {
        this.f106005f.m113291a(stringBuffer, bArr, bArr == null ? 0 : bArr.length, z11);
        if (z12) {
            int audioVolume = this.f106005f.getAudioVolume();
            DebugLog.LogI("QISRAudioWrite volume:" + audioVolume);
            callbackVolume(bArr, audioVolume);
        }
    }

    /* renamed from: a */
    public void m113285a(String str, String str2, byte[] bArr, int i11, int i12) {
        byte[] bArr2;
        if (!this.f106009j.containsKey(str)) {
            C37700a c37700a = new C37700a();
            c37700a.m154852r(str2);
            c37700a.m154843f("sst", getParam().m154840c("sst"), false);
            c37700a.m154843f("mver", "2.0", false);
            c37700a.m154849n("ssub", str);
            this.f106000a = c37700a.m154847j(SpeechConstant.VAD_ENABLE, true);
            this.f106009j.put(str, c37700a);
            this.f106010k.put(str, new StringBuffer(c37700a.toString()));
        }
        if (isRunning()) {
            if (!this.f106002c) {
                this.f106002c = true;
                this.f106008i.m113298a("rec_start");
            }
            HashMap map = new HashMap();
            map.put("ssub", str);
            if (bArr != null) {
                bArr2 = new byte[i12];
                System.arraycopy(bArr, i11, bArr2, 0, i12);
            } else {
                bArr2 = null;
            }
            map.put("data", bArr2);
            sendMsg(obtainMessage(2, map));
        }
    }
}
