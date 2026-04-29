package z235z;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.VerifierListener;
import com.iflytek.cloud.VerifierResult;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import j90.C35111a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ConcurrentLinkedQueue;
import m90.C37700a;
import z102z.C41831d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z235z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HandlerC41845a extends z895z implements PcmRecorder.PcmRecordListener {

    /* renamed from: a */
    protected volatile VerifierListener f151871a;

    /* renamed from: b */
    protected long f151872b;

    /* renamed from: c */
    protected boolean f151873c;

    /* renamed from: d */
    protected C41847c f151874d;

    /* renamed from: e */
    protected PcmRecorder f151875e;

    /* renamed from: f */
    protected String f151876f;

    /* renamed from: g */
    protected String f151877g;

    /* renamed from: h */
    protected VerifierResult f151878h;

    /* renamed from: i */
    protected ConcurrentLinkedQueue<byte[]> f151879i;

    /* renamed from: j */
    protected int f151880j;

    /* renamed from: k */
    private long f151881k;

    /* renamed from: l */
    private int f151882l;

    /* renamed from: m */
    private String f151883m;

    /* renamed from: n */
    private boolean f151884n;

    /* renamed from: a */
    public synchronized void m169231a(VerifierListener verifierListener) {
        DebugLog.LogD("Isv Msc startVerify in");
        this.f151871a = verifierListener;
        start();
        DebugLog.LogD("Isv Msc startVerify out");
    }

    /* renamed from: e */
    public synchronized boolean m169233e() {
        DebugLog.LogD("Isv Msc stopRecord in");
        if (getStatus() != z895z.z235z.recording) {
            DebugLog.LogD("endVerify fail  status is :" + getStatus());
            return false;
        }
        if (!m169227b()) {
            releaseRecord();
        }
        sendMsg(3);
        DebugLog.LogD("Isv Msc stopRecord out");
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z235z.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f151885a;

        static {
            int[] iArr = new int[z235z.z895z.values().length];
            f151885a = iArr;
            try {
                iArr[z235z.z895z.noResult.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f151885a[z235z.z895z.hasResult.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: d */
    private void m169229d() throws SpeechError, UnsupportedEncodingException {
        if (a.f151885a[this.f151874d.getStatus().ordinal()] != 2) {
            return;
        }
        m169228c();
    }

    private void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("record stop msg in");
        if (!m169227b()) {
            releaseRecord();
        }
        this.f151874d.pushEndFlag();
        sendMsg(4);
        DebugLog.LogD("record stop msg out");
    }

    private void releaseRecord() {
        PcmRecorder pcmRecorder = this.f151875e;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m154847j("record_force_stop", false));
            this.f151875e = null;
            if (this.f151884n) {
                stopBluetooth();
            }
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void cancel(boolean z11) {
        if (z11 && isRunning() && this.f151871a != null) {
            this.f151871a.onError(new SpeechError(ErrorCode.ERROR_INTERRUPT));
        }
        releaseRecord();
        super.cancel(z11);
    }

    /* renamed from: f */
    public void m169234f() {
        if (z895z.z235z.recording == getStatus()) {
            DebugLog.LogD("Isv Msc vadEndCall");
            m169233e();
            if (this.f151871a != null) {
                this.f151871a.onEndOfSpeech();
            }
        }
    }

    public int getAudioSource() {
        return this.f151880j;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.f151874d.getClientID();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        if (TextUtils.isEmpty(this.f151883m)) {
            this.f151883m = this.f151874d.getSessionID();
        }
        return this.f151883m;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("isv msc onEnd in");
        releaseRecord();
        getSessionID();
        C35111a.m139290a("SessionEndBegin", null);
        if (this.mUserCancel) {
            this.f151874d.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f151874d.sessionEnd("error" + speechError.getErrorCode());
        } else {
            this.f151874d.sessionEnd("success");
        }
        C35111a.m139290a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f151871a != null && !this.mUserCancel) {
            DebugLog.LogD("VerifyListener#onEnd");
            if (speechError != null) {
                Bundle bundle = new Bundle();
                bundle.putString("session_id", getSessionID());
                this.f151871a.onEvent(20001, 0, 0, bundle);
                this.f151871a.onError(speechError);
            }
        }
        this.f151871a = null;
        DebugLog.LogD("isv msc onEnd out");
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordBuffer(byte[] bArr, int i11, int i12) {
        if (z895z.z235z.recording == getStatus() && i12 > 0) {
            int i13 = this.f151882l;
            if (i13 <= 0) {
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, i11, bArr2, 0, i12);
                sendMsg(obtainMessage(2, bArr2));
            } else {
                if (i13 >= i12) {
                    this.f151882l = i13 - i12;
                    return;
                }
                int i14 = i12 - i13;
                byte[] bArr3 = new byte[i14];
                System.arraycopy(bArr, i11 + i13, bArr3, 0, i14);
                sendMsg(obtainMessage(2, bArr3));
                this.f151882l = 0;
            }
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordReleased() {
        PcmRecorder pcmRecorder = this.f151875e;
        if (pcmRecorder == null || !(pcmRecorder instanceof com.iflytek.cloud.record.z895z)) {
            return;
        }
        m169233e();
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordStarted(boolean z11) {
        DebugLog.LogD("time cost: onRecordStarted:" + (SystemClock.elapsedRealtime() - this.f151881k));
    }

    public void proc_Msg_Record_Data(Message message) throws Exception {
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        this.f151879i.add(bArr);
        m169232a(bArr, true);
    }

    public void proc_Msg_Session_Begin() throws Exception {
        if (this.f151874d.mClientID == null) {
            C35111a.m139290a("SDKSessionBegin", null);
            this.f151874d.sessionBegin(this.mContext, this.f151877g, this);
        }
        setStatus(z895z.z235z.recording);
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("isv msc msg start in");
        String strM154840c = getParam().m154840c(SpeechConstant.ENGINE_TYPE);
        boolean zM154847j = getParam().m154847j(SpeechConstant.NET_CHECK, true);
        if ("cloud".equals(strM154840c) && zM154847j) {
            C41831d.m169171b(this.mContext);
        }
        int iM154838a = getParam().m154838a("record_read_rate", 40);
        if (this.f151880j != -1 && isRunning()) {
            DebugLog.LogD("[isv]start  record");
            if (this.f151875e == null) {
                boolean zM154847j2 = getParam().m154847j(SpeechConstant.BLUETOOTH, this.f151884n);
                this.f151884n = zM154847j2;
                if (zM154847j2) {
                    startBluetooth();
                }
                PcmRecorder pcmRecorder = new PcmRecorder(getSampleRate(), iM154838a, this.f151880j, getPcmDataCheckDuration());
                this.f151875e = pcmRecorder;
                pcmRecorder.startRecording(this);
            }
        }
        if (getStatus() != z895z.z235z.exiting && this.f151871a != null) {
            this.f151871a.onBeginOfSpeech();
        }
        this.f151872b = SystemClock.elapsedRealtime();
        removeMessages(9);
        sendMsg(9, z895z.EnumC42215z895z.normal, false, this.mSpeechTimeOut);
        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
        DebugLog.LogD("isv msc msg start out");
    }

    public HandlerC41845a(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f151871a = null;
        this.f151872b = 0L;
        this.f151873c = true;
        this.f151874d = new C41847c();
        this.f151875e = null;
        this.f151876f = "train";
        this.f151877g = "";
        this.f151878h = null;
        this.f151879i = null;
        this.f151880j = 1;
        this.f151881k = 0L;
        this.f151882l = 0;
        this.f151883m = null;
        this.f151884n = false;
        this.f151879i = new ConcurrentLinkedQueue<>();
        setParams(c37700a);
    }

    /* renamed from: b */
    private boolean m169227b() {
        return "train".equalsIgnoreCase(getParam().m154840c("sst"));
    }

    /* renamed from: c */
    private void m169228c() throws SpeechError, UnsupportedEncodingException {
        this.mStatusBegin = SystemClock.elapsedRealtime();
        this.f151878h = new VerifierResult(new String(this.f151874d.getResultData(), "utf-8"));
        if (this.f151871a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("session_id", getSessionID());
            this.f151871a.onEvent(20001, 0, 0, bundle);
        }
        if (this.f151876f.equals("train")) {
            VerifierResult verifierResult = this.f151878h;
            if (verifierResult.ret == 0 && verifierResult.suc < verifierResult.rgn) {
                if (this.f151871a != null) {
                    C35111a.m139290a("GetNotifyResult", null);
                    this.f151871a.onResult(this.f151878h);
                }
                sendMsg(0);
                return;
            }
        }
        if (this.f151871a != null) {
            C35111a.m139290a("GetNotifyResult", null);
            this.f151871a.onResult(this.f151878h);
        }
        exit(null);
    }

    public void callbackVolume(byte[] bArr, int i11) {
        if (isRunning()) {
            this.f151871a.onVolumeChanged(i11, bArr);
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
        m169234f();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onParseParam() {
        this.mSpeechTimeOut = getParam().m154838a(SpeechConstant.KEY_SPEECH_TIMEOUT, this.mSpeechTimeOut);
        this.f151877g = getParam().m154840c(SpeechConstant.ISV_VID);
        this.f151880j = getParam().m154838a(SpeechConstant.AUDIO_SOURCE, 1);
        this.f151882l = (((getParam().m154838a("sample_rate", this.mSampleRate) / 1000) * 16) / 8) * getParam().m154838a(SpeechConstant.FILTER_AUDIO_TIME, 0);
        DebugLog.LogD("mSpeechTimeOut=" + this.mSpeechTimeOut);
        super.onParseParam();
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        if (!m169227b()) {
            releaseRecord();
        }
        m169229d();
        if (getStatus() == z895z.z235z.waitresult) {
            sendMsg(4, z895z.EnumC42215z895z.normal, false, 20);
        }
    }

    /* renamed from: a */
    public void m169232a(byte[] bArr, boolean z11) throws SpeechError {
        this.f151874d.pushAudioData(bArr, bArr.length);
        if (z11) {
            if (this.f151874d.m169238b()) {
                m169234f();
            } else {
                callbackVolume(bArr, this.f151874d.getAudioVolume());
            }
        }
    }

    /* renamed from: a */
    public ConcurrentLinkedQueue<byte[]> m169230a() {
        return this.f151879i;
    }
}
