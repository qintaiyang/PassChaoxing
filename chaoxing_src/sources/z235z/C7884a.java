package z235z;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.VerifierListener;
import com.iflytek.cloud.VerifierResult;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import j90.C6091a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ConcurrentLinkedQueue;
import m90.C6252a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import z102z.C7871d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z235z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7884a extends z895z implements PcmRecorder.PcmRecordListener {

    /* renamed from: a */
    protected volatile VerifierListener f24597a;

    /* renamed from: b */
    protected long f24598b;

    /* renamed from: c */
    protected boolean f24599c;

    /* renamed from: d */
    protected C7886c f24600d;

    /* renamed from: e */
    protected PcmRecorder f24601e;

    /* renamed from: f */
    protected String f24602f;

    /* renamed from: g */
    protected String f24603g;

    /* renamed from: h */
    protected VerifierResult f24604h;

    /* renamed from: i */
    protected ConcurrentLinkedQueue<byte[]> f24605i;

    /* renamed from: j */
    protected int f24606j;

    /* renamed from: k */
    private long f24607k;

    /* renamed from: l */
    private int f24608l;

    /* renamed from: m */
    private String f24609m;

    /* renamed from: n */
    private boolean f24610n;

    /* renamed from: a */
    public synchronized void m26043a(VerifierListener verifierListener) {
        DebugLog.LogD("Isv Msc startVerify in");
        this.f24597a = verifierListener;
        start();
        DebugLog.LogD("Isv Msc startVerify out");
    }

    /* renamed from: e */
    public synchronized boolean m26045e() {
        DebugLog.LogD("Isv Msc stopRecord in");
        if (getStatus() != z895z.z235z.c) {
            DebugLog.LogD("endVerify fail  status is :" + getStatus());
            return false;
        }
        if (!m26039b()) {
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
        public static final /* synthetic */ int[] f24611a;

        static {
            int[] iArr = new int[z235z.z895z.values().length];
            f24611a = iArr;
            try {
                iArr[z235z.z895z.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24611a[z235z.z895z.a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: d */
    private void m26041d() throws SpeechError, UnsupportedEncodingException {
        if (a.f24611a[this.f24600d.getStatus().ordinal()] != 2) {
            return;
        }
        m26040c();
    }

    private void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("record stop msg in");
        if (!m26039b()) {
            releaseRecord();
        }
        this.f24600d.pushEndFlag();
        sendMsg(4);
        DebugLog.LogD("record stop msg out");
    }

    private void releaseRecord() {
        PcmRecorder pcmRecorder = this.f24601e;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m20756j("record_force_stop", false));
            this.f24601e = null;
            if (this.f24610n) {
                stopBluetooth();
            }
        }
    }

    public void cancel(boolean z9) {
        if (z9 && isRunning() && this.f24597a != null) {
            this.f24597a.onError(new SpeechError(20017));
        }
        releaseRecord();
        super.cancel(z9);
    }

    /* renamed from: f */
    public void m26046f() {
        if (z895z.z235z.c == getStatus()) {
            DebugLog.LogD("Isv Msc vadEndCall");
            m26045e();
            if (this.f24597a != null) {
                this.f24597a.onEndOfSpeech();
            }
        }
    }

    public int getAudioSource() {
        return this.f24606j;
    }

    public String getClientID() {
        return this.f24600d.getClientID();
    }

    public String getSessionID() {
        if (TextUtils.isEmpty(this.f24609m)) {
            this.f24609m = this.f24600d.getSessionID();
        }
        return this.f24609m;
    }

    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("isv msc onEnd in");
        releaseRecord();
        getSessionID();
        C6091a.m20441a("SessionEndBegin", null);
        if (((z895z) this).mUserCancel) {
            this.f24600d.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f24600d.sessionEnd(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR + speechError.getErrorCode());
        } else {
            this.f24600d.sessionEnd("success");
        }
        C6091a.m20441a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f24597a != null && !((z895z) this).mUserCancel) {
            DebugLog.LogD("VerifyListener#onEnd");
            if (speechError != null) {
                Bundle bundle = new Bundle();
                bundle.putString("session_id", getSessionID());
                this.f24597a.onEvent(IjkMediaPlayer.FFP_PROP_INT64_SELECTED_VIDEO_STREAM, 0, 0, bundle);
                this.f24597a.onError(speechError);
            }
        }
        this.f24597a = null;
        DebugLog.LogD("isv msc onEnd out");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRecordBuffer(byte[] bArr, int i9, int i10) {
        if (z895z.z235z.c == getStatus() && i10 > 0) {
            int i11 = this.f24608l;
            if (i11 <= 0) {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, i9, bArr2, 0, i10);
                sendMsg(obtainMessage(2, bArr2));
            } else {
                if (i11 >= i10) {
                    this.f24608l = i11 - i10;
                    return;
                }
                int i12 = i10 - i11;
                byte[] bArr3 = new byte[i12];
                System.arraycopy(bArr, i9 + i11, bArr3, 0, i12);
                sendMsg(obtainMessage(2, bArr3));
                this.f24608l = 0;
            }
        }
    }

    public void onRecordReleased() {
        PcmRecorder pcmRecorder = this.f24601e;
        if (pcmRecorder == null || !(pcmRecorder instanceof com.iflytek.cloud.record.z895z)) {
            return;
        }
        m26045e();
    }

    public void onRecordStarted(boolean z9) {
        DebugLog.LogD("time cost: onRecordStarted:" + (SystemClock.elapsedRealtime() - this.f24607k));
    }

    public void proc_Msg_Record_Data(Message message) throws Exception {
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        this.f24605i.add(bArr);
        m26044a(bArr, true);
    }

    public void proc_Msg_Session_Begin() throws Exception {
        if (((z235z) this.f24600d).mClientID == null) {
            C6091a.m20441a("SDKSessionBegin", null);
            this.f24600d.sessionBegin(((z895z) this).mContext, this.f24603g, this);
        }
        setStatus(z895z.z235z.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("isv msc msg start in");
        String strM20749c = getParam().m20749c("engine_type");
        boolean zM20756j = getParam().m20756j("net_check", true);
        if ("cloud".equals(strM20749c) && zM20756j) {
            C7871d.m25983b(((z895z) this).mContext);
        }
        int iM20747a = getParam().m20747a("record_read_rate", 40);
        if (this.f24606j != -1 && isRunning()) {
            DebugLog.LogD("[isv]start  record");
            if (this.f24601e == null) {
                boolean zM20756j2 = getParam().m20756j("bluetooth", this.f24610n);
                this.f24610n = zM20756j2;
                if (zM20756j2) {
                    startBluetooth();
                }
                PcmRecorder pcmRecorder = new PcmRecorder(getSampleRate(), iM20747a, this.f24606j, getPcmDataCheckDuration());
                this.f24601e = pcmRecorder;
                pcmRecorder.startRecording(this);
            }
        }
        if (getStatus() != z895z.z235z.e && this.f24597a != null) {
            this.f24597a.onBeginOfSpeech();
        }
        this.f24598b = SystemClock.elapsedRealtime();
        removeMessages(9);
        sendMsg(9, z895z.z895z.b, false, ((z895z) this).mSpeechTimeOut);
        sendMsg(1, z895z.z895z.a, false, 0);
        DebugLog.LogD("isv msc msg start out");
    }

    public C7884a(Context context, C6252a c6252a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f24597a = null;
        this.f24598b = 0L;
        this.f24599c = true;
        this.f24600d = new C7886c();
        this.f24601e = null;
        this.f24602f = "train";
        this.f24603g = "";
        this.f24604h = null;
        this.f24605i = null;
        this.f24606j = 1;
        this.f24607k = 0L;
        this.f24608l = 0;
        this.f24609m = null;
        this.f24610n = false;
        this.f24605i = new ConcurrentLinkedQueue<>();
        setParams(c6252a);
    }

    /* renamed from: b */
    private boolean m26039b() {
        return "train".equalsIgnoreCase(getParam().m20749c("sst"));
    }

    /* renamed from: c */
    private void m26040c() throws SpeechError, UnsupportedEncodingException {
        ((z895z) this).mStatusBegin = SystemClock.elapsedRealtime();
        this.f24604h = new VerifierResult(new String(this.f24600d.getResultData(), "utf-8"));
        if (this.f24597a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("session_id", getSessionID());
            this.f24597a.onEvent(IjkMediaPlayer.FFP_PROP_INT64_SELECTED_VIDEO_STREAM, 0, 0, bundle);
        }
        if (this.f24602f.equals("train")) {
            VerifierResult verifierResult = this.f24604h;
            if (verifierResult.ret == 0 && verifierResult.suc < verifierResult.rgn) {
                if (this.f24597a != null) {
                    C6091a.m20441a("GetNotifyResult", null);
                    this.f24597a.onResult(this.f24604h);
                }
                sendMsg(0);
                return;
            }
        }
        if (this.f24597a != null) {
            C6091a.m20441a("GetNotifyResult", null);
            this.f24597a.onResult(this.f24604h);
        }
        exit((SpeechError) null);
    }

    public void callbackVolume(byte[] bArr, int i9) {
        if (isRunning()) {
            this.f24597a.onVolumeChanged(i9, bArr);
        }
    }

    public void onError(SpeechError speechError) {
        exit(speechError);
    }

    public void onMsgProcess(Message message) throws Exception {
        super.onMsgProcess(message);
        int i9 = message.what;
        if (i9 != 9) {
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 != 4) {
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
        m26046f();
    }

    public void onParseParam() {
        ((z895z) this).mSpeechTimeOut = getParam().m20747a("speech_timeout", ((z895z) this).mSpeechTimeOut);
        this.f24603g = getParam().m20749c("vid");
        this.f24606j = getParam().m20747a("audio_source", 1);
        this.f24608l = (((getParam().m20747a("sample_rate", ((z895z) this).mSampleRate) / 1000) * 16) / 8) * getParam().m20747a("filter_audio_time", 0);
        DebugLog.LogD("mSpeechTimeOut=" + ((z895z) this).mSpeechTimeOut);
        super.onParseParam();
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        if (!m26039b()) {
            releaseRecord();
        }
        m26041d();
        if (getStatus() == z895z.z235z.d) {
            sendMsg(4, z895z.z895z.b, false, 20);
        }
    }

    /* renamed from: a */
    public void m26044a(byte[] bArr, boolean z9) throws SpeechError {
        this.f24600d.pushAudioData(bArr, bArr.length);
        if (z9) {
            if (this.f24600d.m26050b()) {
                m26046f();
            } else {
                callbackVolume(bArr, this.f24600d.getAudioVolume());
            }
        }
    }

    /* renamed from: a */
    public ConcurrentLinkedQueue<byte[]> m26042a() {
        return this.f24605i;
    }
}
