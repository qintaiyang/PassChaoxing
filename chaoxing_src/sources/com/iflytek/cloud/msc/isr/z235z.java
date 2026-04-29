package com.iflytek.cloud.msc.isr;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import com.iflytek.msc.MSC;
import j90.C35111a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import m90.C37700a;
import m90.C37701b;
import z102z.C41831d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z235z extends com.iflytek.cloud.msc.module.z895z implements PcmRecorder.PcmRecordListener {

    /* renamed from: s */
    public static int f105912s;

    /* renamed from: t */
    public static int f105913t;

    /* renamed from: a */
    protected volatile RecognizerListener f105914a;

    /* renamed from: b */
    protected boolean f105915b;

    /* renamed from: c */
    protected boolean f105916c;

    /* renamed from: d */
    protected boolean f105917d;

    /* renamed from: e */
    protected boolean f105918e;

    /* renamed from: f */
    protected int f105919f;

    /* renamed from: g */
    protected boolean f105920g;

    /* renamed from: h */
    protected z895z f105921h;

    /* renamed from: i */
    protected PcmRecorder f105922i;

    /* renamed from: j */
    protected String f105923j;

    /* renamed from: k */
    protected ConcurrentLinkedQueue<byte[]> f105924k;

    /* renamed from: l */
    protected ArrayList<String> f105925l;

    /* renamed from: m */
    protected com.iflytek.cloud.msc.module.z986z f105926m;

    /* renamed from: n */
    protected int f105927n;

    /* renamed from: o */
    private boolean f105928o;

    /* renamed from: p */
    private String f105929p;

    /* renamed from: q */
    private boolean f105930q;

    /* renamed from: r */
    private int f105931r;

    /* renamed from: a */
    public ConcurrentLinkedQueue<byte[]> m113247a() {
        return this.f105924k;
    }

    /* renamed from: a */
    public synchronized void m113248a(RecognizerListener recognizerListener) {
        this.f105914a = recognizerListener;
        DebugLog.LogD("[isr]startListening called");
        start();
    }

    /* renamed from: b */
    public void m113251b() {
        if (z895z.z235z.recording == getStatus()) {
            DebugLog.LogD("isr recognize vadEndCall");
            if (this.f105914a != null) {
                this.f105914a.onEndOfSpeech();
            }
            m113250a(false);
        }
    }

    public void callbackVolume(byte[] bArr, int i11) {
        if (this.f105914a == null || !isRunning()) {
            return;
        }
        this.f105914a.onVolumeChanged(i11, bArr);
        if (this.f105928o) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("data", bArr);
            this.f105914a.onEvent(21003, i11, 0, bundle);
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void cancel(boolean z11) {
        if (z11 && isRunning() && this.f105914a != null) {
            this.f105914a.onError(new SpeechError(ErrorCode.ERROR_INTERRUPT));
        }
        releaseRecord();
        if (getStatus() == z895z.z235z.recording) {
            this.f105918e = true;
        }
        super.cancel(z11);
    }

    public void errCb(char[] cArr, int i11, byte[] bArr) {
        onError(new SpeechError(i11));
    }

    public int getAudioSource() {
        return this.f105919f;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.f105921h.getClientID();
    }

    public com.iflytek.cloud.msc.module.z986z getPerfLog() {
        return this.f105926m;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        if (TextUtils.isEmpty(this.f105929p)) {
            this.f105929p = this.f105921h.getSessionID();
        }
        return this.f105929p;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public boolean isLongInput() {
        return this.f105920g;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("onSessionEnd");
        releaseRecord();
        f105912s = this.f105921h.getIntValue(com.iflytek.cloud.msc.module.z895z.TAG_UPFLOW);
        f105913t = this.f105921h.getIntValue(com.iflytek.cloud.msc.module.z895z.TAG_DOWNFLOW);
        getSessionID();
        if (this.f105925l.size() <= 0 && speechError == null && getParam().m154847j(SpeechConstant.ASR_NOMATCH_ERROR, true)) {
            speechError = new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
        }
        if (speechError != null) {
            this.f105926m.m113299a("app_ret", speechError.getErrorCode(), false);
        } else {
            this.f105926m.m113299a("app_ret", 0L, false);
        }
        this.f105926m.m113300a("rec_ustop", this.f105918e ? "1" : "0", false);
        this.f105921h.setParam("sessinfo", this.f105926m.m113297a());
        C35111a.m139290a("SessionEndBegin", null);
        if (this.mUserCancel) {
            this.f105921h.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f105921h.sessionEnd("error" + speechError.getErrorCode());
        } else {
            this.f105921h.sessionEnd("success");
        }
        C35111a.m139290a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f105914a != null) {
            if (this.mUserCancel) {
                DebugLog.LogD("RecognizerListener#onCancel");
            } else {
                DebugLog.LogD("RecognizerListener#onEnd");
                if (speechError != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("session_id", getSessionID());
                    this.f105914a.onEvent(20001, 0, 0, bundle);
                    this.f105914a.onError(speechError);
                }
            }
        }
        this.f105914a = null;
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordBuffer(byte[] bArr, int i11, int i12) {
        if (bArr == null || i12 <= 0 || bArr.length < i12 || i12 <= 0 || !isRunning()) {
            return;
        }
        if (!this.f105915b) {
            this.f105915b = true;
            this.f105926m.m113298a("rec_start");
        }
        int i13 = this.f105927n;
        if (i13 <= 0) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            sendMsg(obtainMessage(2, bArr2));
        } else {
            if (i13 >= i12) {
                this.f105927n = i13 - i12;
                return;
            }
            int i14 = i12 - i13;
            byte[] bArr3 = new byte[i14];
            System.arraycopy(bArr, i11 + i13, bArr3, 0, i14);
            sendMsg(obtainMessage(2, bArr3));
            this.f105927n = 0;
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordReleased() {
        PcmRecorder pcmRecorder = this.f105922i;
        if (pcmRecorder == null || !(pcmRecorder instanceof com.iflytek.cloud.record.z895z)) {
            return;
        }
        m113250a(true);
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordStarted(boolean z11) {
        this.f105926m.m113298a("rec_ready");
    }

    public void proc_Msg_Record_Data(Message message) throws Exception {
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        this.f105924k.add(bArr);
        mo113249a(bArr, true);
    }

    public void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("recording stop");
        releaseRecord();
        this.f105926m.m113298a("app_lau");
        this.f105921h.pushEndFlag();
        updateTimeoutMsg();
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        int i11 = message.arg1;
        byte[] bArr = (byte[]) message.obj;
        if (i11 == 0) {
            if (!this.f105917d) {
                this.f105917d = true;
                this.f105926m.m113298a("app_frs");
            }
            notifyResult(false, bArr);
            return;
        }
        if (i11 != 5) {
            return;
        }
        if (!this.f105917d) {
            this.f105917d = true;
            this.f105926m.m113298a("app_frs");
        }
        this.f105926m.m113298a("app_lrs");
        notifyResult(true, bArr);
    }

    public void proc_Msg_Session_Begin() throws Exception {
        C35111a.m139290a("SDKSessionBegin", null);
        int iSessionBegin = this.f105921h.sessionBegin(this.mContext, this.f105923j, this);
        if (iSessionBegin == 0 && this.f105921h.mClientID != null) {
            if (isRunning()) {
                MSC.QISRRegisterNotify(this.f105921h.mClientID, "rsltCb", "stusCb", "errCb", this);
                setStatus(z895z.z235z.recording);
                if (getParam().m154847j(SpeechConstant.ASR_NET_PERF, false)) {
                    sendMsg(7, z895z.EnumC42215z895z.max, false, 0);
                    return;
                }
                return;
            }
            return;
        }
        int i11 = this.f105931r + 1;
        this.f105931r = i11;
        if (i11 > 40) {
            throw new SpeechError(iSessionBegin);
        }
        if (isRunning()) {
            Thread.sleep(15L);
            sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
        }
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("[isr]start connecting");
        String strM154840c = getParam().m154840c(SpeechConstant.ENGINE_TYPE);
        if (getParam().m154847j(SpeechConstant.NET_CHECK, true)) {
            if ("cloud".equals(strM154840c)) {
                C41831d.m169171b(this.mContext);
            } else if (SpeechConstant.TYPE_MIX.equals(strM154840c) || SpeechConstant.TYPE_MIX.equals(strM154840c)) {
                try {
                    C41831d.m169171b(this.mContext);
                } catch (Exception unused) {
                    getParam().m154849n(SpeechConstant.ENGINE_TYPE, "local");
                }
            }
        }
        int iM154838a = getParam().m154838a("record_read_rate", 40);
        if (this.f105919f != -1 && isRunning()) {
            DebugLog.LogD("[isr]start  record");
            if (this.f105919f == -2) {
                this.f105922i = new com.iflytek.cloud.record.z895z(getSampleRate(), iM154838a, this.f105919f, getParam().m154840c(SpeechConstant.ASR_SOURCE_PATH), getPcmDataCheckDuration());
            } else {
                boolean zM154847j = getParam().m154847j(SpeechConstant.BLUETOOTH, this.f105930q);
                this.f105930q = zM154847j;
                if (zM154847j) {
                    startBluetooth();
                }
                this.f105922i = new PcmRecorder(getSampleRate(), iM154838a, this.f105919f, getPcmDataCheckDuration());
                if (hasMessages(3)) {
                    throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
                }
            }
            this.f105926m.m113298a("rec_open");
            this.f105922i.startRecording(this);
            int i11 = this.mSpeechTimeOut;
            if (-1 != i11) {
                sendMsg(9, z895z.EnumC42215z895z.normal, false, i11);
            }
        }
        if (this.f105914a != null && this.f105919f > -1) {
            this.f105914a.onBeginOfSpeech();
        }
        this.f105926m.m113298a("app_ssb");
        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
    }

    public void releaseRecord() {
        PcmRecorder pcmRecorder = this.f105922i;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m154847j("record_force_stop", false));
            this.f105922i = null;
            this.f105926m.m113298a("rec_close");
            if (this.f105914a != null) {
                this.f105914a.onEvent(22003, 0, 0, null);
            }
            if (this.f105930q) {
                stopBluetooth();
            }
        }
    }

    public void rsltCb(char[] cArr, byte[] bArr, int i11, int i12) {
        if (bArr != null) {
            DebugLog.LogD("MscRecognizer", "rsltCb:" + i12 + "result:" + new String(bArr));
        } else {
            DebugLog.LogI("MscRecognizer", "rsltCb:" + i12 + "result:null");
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
        this.f105926m.m113301a(getParam());
        super.start();
    }

    public void stusCb(char[] cArr, int i11, int i12, int i13, byte[] bArr) {
        if (i11 == 0 && i12 == 3) {
            DebugLog.LogD("MscRecognizer", "stusCb:" + i12 + ",type:" + i11);
            m113251b();
        }
    }

    public z235z(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f105914a = null;
        this.f105915b = false;
        this.f105916c = false;
        this.f105917d = false;
        this.f105918e = false;
        this.f105919f = 1;
        this.f105920g = true;
        this.f105921h = new z895z();
        this.f105922i = null;
        this.f105923j = null;
        this.f105924k = null;
        this.f105925l = null;
        this.f105926m = new com.iflytek.cloud.msc.module.z986z();
        this.f105927n = 0;
        this.f105928o = false;
        this.f105929p = null;
        this.f105930q = false;
        this.f105931r = 0;
        this.f105924k = new ConcurrentLinkedQueue<>();
        this.f105925l = new ArrayList<>();
        this.f105918e = false;
        setParams(c37700a);
    }

    private void notifyResult(boolean z11, byte[] bArr) throws SpeechError, UnsupportedEncodingException {
        String str;
        this.mStatusBegin = SystemClock.elapsedRealtime();
        if (bArr != null && bArr.length > 0) {
            str = new String(bArr, "utf-8");
        } else {
            str = "";
            if (this.f105925l.size() <= 0) {
                String strM154840c = getParam().m154840c(SpeechConstant.LOCAL_GRAMMAR);
                if (!TextUtils.isEmpty(strM154840c) && !"sms.irf".equals(strM154840c)) {
                    throw new SpeechError(20005);
                }
                if (getParam().m154847j(SpeechConstant.ASR_NOMATCH_ERROR, true)) {
                    throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
                }
            }
        }
        this.f105925l.add(str);
        if (this.f105914a != null && isRunning()) {
            Bundle bundle = new Bundle();
            bundle.putString("session_id", getSessionID());
            this.f105914a.onEvent(20001, 0, 0, bundle);
            DebugLog.LogD(z11 + "  anddjsun  " + getParam().m154847j("request_audio_url", false));
            if (z11 && getParam().m154847j("request_audio_url", false)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("audio_url", this.f105921h.getAudioUrl());
                this.f105914a.onEvent(23001, 0, 0, bundle2);
            }
            RecognizerResult recognizerResult = new RecognizerResult(str);
            C35111a.m139290a("GetNotifyResult", null);
            this.f105914a.onResult(recognizerResult, z11);
        }
        DebugLog.LogD("msc result time:" + System.currentTimeMillis());
        if (z11) {
            exit(null);
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onError(SpeechError speechError) {
        exit(speechError);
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
                                m113251b();
                                return;
                            }
                            proc_Msg_Netperf();
                            return;
                        }
                        proc_Msg_Result(message);
                        return;
                    }
                    proc_Msg_Record_Stoped();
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
        this.f105923j = getParam().m154840c(SpeechConstant.CLOUD_GRAMMAR);
        this.f105919f = getParam().m154838a(SpeechConstant.AUDIO_SOURCE, 1);
        this.f105920g = C37701b.m154864h(getParam().m154840c("domain"));
        this.f105927n = (((getParam().m154838a("sample_rate", this.mSampleRate) / 1000) * 16) / 8) * getParam().m154838a(SpeechConstant.FILTER_AUDIO_TIME, 0);
        this.mSpeechTimeOut = getParam().m154838a(SpeechConstant.KEY_SPEECH_TIMEOUT, this.mSpeechTimeOut);
        this.f105928o = getParam().m154847j(SpeechConstant.NOTIFY_RECORD_DATA, false);
        DebugLog.LogD("mSpeechTimeOut=" + this.mSpeechTimeOut);
        super.onParseParam();
    }

    public void proc_Msg_Netperf() {
        if (isRunning()) {
            int intValue = this.f105921h.getIntValue(com.iflytek.cloud.msc.module.z895z.TAG_NETPERF);
            if (this.f105914a != null) {
                this.f105914a.onEvent(10001, intValue, 0, null);
            }
            sendMsg(7, z895z.EnumC42215z895z.normal, false, 100);
        }
    }

    /* renamed from: a */
    public synchronized boolean m113250a(boolean z11) {
        DebugLog.LogD("stopRecognize, current status is :" + getStatus() + " usercancel : " + z11);
        this.f105926m.m113298a("app_stop");
        releaseRecord();
        this.f105918e = z11;
        sendMsg(3);
        return true;
    }

    /* renamed from: a */
    public void mo113249a(byte[] bArr, boolean z11) throws SpeechError {
        if (!this.f105916c) {
            this.f105916c = true;
            this.f105926m.m113298a("app_fau");
            if (this.f105914a != null) {
                this.f105914a.onEvent(22002, 0, 0, null);
            }
        }
        this.f105921h.pushAudioData(bArr, bArr.length);
        if (z11) {
            int audioVolume = this.f105921h.getAudioVolume();
            DebugLog.LogI("QISRAudioWrite volume:" + audioVolume);
            callbackVolume(bArr, audioVolume);
        }
    }

    /* renamed from: a */
    public int m113246a(byte[] bArr, int i11, int i12) {
        onRecordBuffer(bArr, i11, i12);
        return 0;
    }
}
