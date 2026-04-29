package z895z;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.EvaluatorListener;
import com.iflytek.cloud.EvaluatorResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.module.z986z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import j90.C35111a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import m90.C37700a;
import z102z.C41831d;
import z102z.C41834g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z895z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HandlerC41909a extends z895z implements PcmRecorder.PcmRecordListener {

    /* renamed from: r */
    private static Boolean f152147r = Boolean.FALSE;

    /* renamed from: a */
    private volatile EvaluatorListener f152148a;

    /* renamed from: b */
    long f152149b;

    /* renamed from: c */
    protected int f152150c;

    /* renamed from: d */
    protected C41910b f152151d;

    /* renamed from: e */
    protected PcmRecorder f152152e;

    /* renamed from: f */
    protected z986z f152153f;

    /* renamed from: g */
    protected String f152154g;

    /* renamed from: h */
    protected byte[] f152155h;

    /* renamed from: i */
    protected String f152156i;

    /* renamed from: j */
    protected String f152157j;

    /* renamed from: k */
    private ConcurrentLinkedQueue<byte[]> f152158k;

    /* renamed from: l */
    private ConcurrentLinkedQueue<byte[]> f152159l;

    /* renamed from: m */
    private ArrayList<String> f152160m;

    /* renamed from: n */
    private boolean f152161n;

    /* renamed from: o */
    private z235z.z895z f152162o;

    /* renamed from: p */
    private String f152163p;

    /* renamed from: q */
    private boolean f152164q;

    /* renamed from: b */
    private void m169478b() throws SpeechError, UnsupportedEncodingException {
        z235z.z895z z895zVarM169486a = this.f152151d.m169486a();
        this.f152162o = z895zVarM169486a;
        int i11 = a.f152165a[z895zVarM169486a.ordinal()];
        if (i11 == 2) {
            m169479b(false);
        } else {
            if (i11 != 3) {
                return;
            }
            m169479b(true);
        }
    }

    /* renamed from: a */
    public synchronized void m169482a(String str, String str2, EvaluatorListener evaluatorListener) {
        f152147r = Boolean.FALSE;
        this.f152156i = str;
        this.f152154g = str2;
        this.f152157j = getParam().m154840c(SpeechConstant.ISE_USER_MODEL_ID);
        this.f152148a = evaluatorListener;
        DebugLog.LogD("[ise]startListening called 01");
        start();
    }

    /* renamed from: c */
    public synchronized boolean m169485c(boolean z11) {
        if (getStatus() != z895z.z235z.recording) {
            DebugLog.LogD("stopRecognize fail  status is :" + getStatus());
            return false;
        }
        PcmRecorder pcmRecorder = this.f152152e;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m154847j("record_force_stop", false));
        }
        this.f152161n = z11;
        sendMsg(3);
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z895z.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f152165a;

        static {
            int[] iArr = new int[z235z.z895z.values().length];
            f152165a = iArr;
            try {
                iArr[z235z.z895z.noResult.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f152165a[z235z.z895z.hasResult.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f152165a[z235z.z895z.resultOver.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void callbackVolume(byte[] bArr, int i11) {
        if (this.f152148a == null || !isRunning()) {
            return;
        }
        this.f152148a.onVolumeChanged(i11, bArr);
    }

    private void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("--->onStoped: in");
        if (!isRunning()) {
            releaseRecord();
        }
        this.f152151d.pushEndFlag();
        updateTimeoutMsg();
        DebugLog.LogD("--->onStoped: out");
    }

    private void releaseRecord() {
        PcmRecorder pcmRecorder = this.f152152e;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m154847j("record_force_stop", false));
            this.f152152e = null;
            if (this.f152164q) {
                stopBluetooth();
            }
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void cancel(boolean z11) {
        if (z11 && isRunning() && this.f152148a != null) {
            this.f152148a.onError(new SpeechError(ErrorCode.ERROR_INTERRUPT));
        }
        releaseRecord();
        super.cancel(z11);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.f152151d.getClientID();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        if (TextUtils.isEmpty(this.f152163p)) {
            this.f152163p = this.f152151d.getSessionID();
        }
        return this.f152163p;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("--->onEnd: in");
        releaseRecord();
        getSessionID();
        C35111a.m139290a("SessionEndBegin", null);
        if (this.mUserCancel) {
            this.f152151d.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f152151d.sessionEnd("error" + speechError.getErrorCode());
        } else {
            this.f152151d.sessionEnd("success");
        }
        C35111a.m139290a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f152148a != null && !this.mUserCancel) {
            DebugLog.LogD("VerifyListener#onEnd");
            if (speechError != null) {
                Bundle bundle = new Bundle();
                bundle.putString("session_id", getSessionID());
                this.f152148a.onEvent(20001, 0, 0, bundle);
                this.f152148a.onError(speechError);
            }
        }
        this.f152148a = null;
        DebugLog.LogD("--->onEnd: out");
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordBuffer(byte[] bArr, int i11, int i12) {
        if (z895z.z235z.recording != getStatus()) {
            DebugLog.LogE("onRecordBuffer statuts not recording");
        } else if (i12 > 0) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            sendMsg(obtainMessage(2, bArr2));
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordReleased() {
        PcmRecorder pcmRecorder = this.f152152e;
        if (pcmRecorder == null || !(pcmRecorder instanceof com.iflytek.cloud.record.z895z)) {
            return;
        }
        m169485c(true);
    }

    public void proc_Msg_Record_Data(Message message) throws Exception {
        DebugLog.LogD("proc_Msg_Record_Data");
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (!TextUtils.isEmpty(getParam().m154840c(SpeechConstant.ISE_AUDIO_PATH))) {
            this.f152158k.add(bArr);
        }
        m169477a(bArr, true);
    }

    public void proc_Msg_Session_Begin() throws Exception {
        if (this.f152151d.mClientID == null) {
            C35111a.m139290a("SDKSessionBegin", null);
            this.f152151d.sessionBegin(this.mContext, this.f152157j, this);
        }
        this.f152151d.m169487b(f152147r.booleanValue() ? "1".equals(getParam().m154840c(SpeechConstant.TEXT_BOM)) ? C41834g.m169194i(this.f152155h) : this.f152155h : "1".equals(getParam().m154840c(SpeechConstant.TEXT_BOM)) ? C41834g.m169193h(this.f152156i) : this.f152156i.getBytes("gb2312"), TextUtils.isEmpty(this.f152154g) ? null : this.f152154g.getBytes("gb2312"));
        setStatus(z895z.z235z.recording);
        sendMsg(4, z895z.EnumC42215z895z.normal, false, 20);
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("--->onStart: in");
        if (getParam().m154847j(SpeechConstant.NET_CHECK, true)) {
            C41831d.m169171b(this.mContext);
        }
        int iM154838a = getParam().m154838a("record_read_rate", 40);
        int iM154838a2 = getParam().m154838a(SpeechConstant.AUDIO_SOURCE, 1);
        this.f152150c = iM154838a2;
        if (iM154838a2 != -1 && isRunning()) {
            DebugLog.LogD("[ise]start  record");
            if (this.f152150c == -2) {
                this.f152152e = new com.iflytek.cloud.record.z895z(getSampleRate(), iM154838a, this.f152150c, getParam().m154840c(SpeechConstant.ISE_SOURCE_PATH), getPcmDataCheckDuration());
            } else {
                boolean zM154847j = getParam().m154847j(SpeechConstant.BLUETOOTH, this.f152164q);
                this.f152164q = zM154847j;
                if (zM154847j) {
                    startBluetooth();
                }
                this.f152152e = new PcmRecorder(getSampleRate(), iM154838a, this.f152150c, getPcmDataCheckDuration());
            }
            this.f152152e.startRecording(this);
        }
        if (getStatus() != z895z.z235z.exiting && this.f152148a != null) {
            this.f152148a.onBeginOfSpeech();
        }
        removeMessages(9);
        int i11 = this.mSpeechTimeOut;
        if (-1 != i11) {
            sendMsg(9, z895z.EnumC42215z895z.normal, false, i11);
        }
        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
        DebugLog.LogD("--->onStart: out");
    }

    public HandlerC41909a(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f152148a = null;
        this.f152149b = 0L;
        this.f152150c = 1;
        this.f152151d = new C41910b();
        this.f152152e = null;
        this.f152153f = new z986z();
        this.f152154g = null;
        this.f152155h = null;
        this.f152156i = null;
        this.f152157j = null;
        this.f152158k = null;
        this.f152159l = null;
        this.f152160m = null;
        this.f152161n = false;
        this.f152162o = z235z.z895z.noResult;
        this.f152163p = null;
        this.f152164q = false;
        this.f152159l = new ConcurrentLinkedQueue<>();
        this.f152158k = new ConcurrentLinkedQueue<>();
        this.f152160m = new ArrayList<>();
        this.f152161n = false;
        setParams(c37700a);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getTextEncoding() {
        return getParam().m154841d(SpeechConstant.TEXT_ENCODING, "gb2312");
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onError(SpeechError speechError) {
        exit(speechError);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onMsgProcess(Message message) throws Exception {
        super.onMsgProcess(message);
        int i11 = message.what;
        if (i11 != 9) {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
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
            return;
        }
        DebugLog.LogD("--->on timeout vad");
        m169480c();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onParseParam() {
        this.mSpeechTimeOut = getParam().m154838a(SpeechConstant.KEY_SPEECH_TIMEOUT, -1);
        DebugLog.LogD("mSpeechTimeOut=" + this.mSpeechTimeOut);
        if ("utf-8".equals(getParam().m154840c(SpeechConstant.TEXT_ENCODING)) && Locale.CHINA.toString().equalsIgnoreCase(getParam().m154840c("language"))) {
            getParam().m154843f(SpeechConstant.TEXT_BOM, "1", false);
        } else {
            getParam().m154843f(SpeechConstant.TEXT_BOM, "0", false);
        }
        super.onParseParam();
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        m169478b();
        z235z.z895z z895zVar = z235z.z895z.noResult;
        z235z.z895z z895zVar2 = this.f152162o;
        if (z895zVar == z895zVar2) {
            sendMsg(4, z895z.EnumC42215z895z.normal, false, 20);
        } else if (z235z.z895z.hasResult == z895zVar2) {
            sendMsg(4);
        }
    }

    /* renamed from: b */
    private void m169479b(boolean z11) throws SpeechError, UnsupportedEncodingException {
        this.mStatusBegin = SystemClock.elapsedRealtime();
        if (this.f152151d.getResultData() != null && this.f152151d.getResultData().length > 0) {
            this.f152160m.add(new String(this.f152151d.getResultData(), "utf-8"));
        }
        m169483a(z11);
    }

    /* renamed from: c */
    private void m169480c() {
        if (z895z.z235z.recording == getStatus()) {
            DebugLog.LogD("Ise Msc vadEndCall");
            m169485c(false);
            if (this.f152148a != null) {
                this.f152148a.onEndOfSpeech();
            }
        }
    }

    /* renamed from: a */
    public synchronized void m169484a(byte[] bArr, String str, EvaluatorListener evaluatorListener) {
        f152147r = Boolean.TRUE;
        this.f152155h = bArr;
        this.f152154g = str;
        this.f152157j = getParam().m154840c(SpeechConstant.ISE_USER_MODEL_ID);
        this.f152148a = evaluatorListener;
        DebugLog.LogD("[ise]startListening called 02");
        start();
    }

    /* renamed from: a */
    public void m169483a(boolean z11) throws SpeechError, UnsupportedEncodingException {
        DebugLog.LogD("msc result time:" + System.currentTimeMillis());
        String strM154841d = getParam().m154841d("rse", "gb2312");
        System.out.println("notifyEngineResult encoding=" + strM154841d);
        EvaluatorResult evaluatorResult = new EvaluatorResult(new String(this.f152151d.getResultData(), strM154841d));
        if (this.f152148a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("session_id", getSessionID());
            this.f152148a.onEvent(20001, 0, 0, bundle);
            C35111a.m139290a("GetNotifyResult", null);
            this.f152148a.onResult(evaluatorResult, z11);
        }
        if (z11) {
            exit(null);
        }
    }

    /* renamed from: a */
    private void m169477a(byte[] bArr, boolean z11) throws SpeechError {
        this.f152151d.pushAudioData(bArr, bArr.length);
        if (z11) {
            if (this.f152151d.getEpStatus() == 3) {
                m169480c();
            } else {
                callbackVolume(bArr, this.f152151d.getAudioVolume());
            }
        }
    }

    /* renamed from: a */
    public ConcurrentLinkedQueue<byte[]> m169481a() {
        while (true) {
            byte[] bArrPoll = this.f152159l.poll();
            if (bArrPoll != null) {
                this.f152158k.add(bArrPoll);
            } else {
                return this.f152158k;
            }
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordStarted(boolean z11) {
    }
}
