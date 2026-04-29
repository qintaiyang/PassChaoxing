package z895z;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.EvaluatorListener;
import com.iflytek.cloud.EvaluatorResult;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.module.z986z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import j90.C6091a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import m90.C6252a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import z102z.C7871d;
import z102z.C7874g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z895z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7936a extends z895z implements PcmRecorder.PcmRecordListener {

    /* renamed from: r */
    private static Boolean f24855r = Boolean.FALSE;

    /* renamed from: a */
    private volatile EvaluatorListener f24856a;

    /* renamed from: b */
    long f24857b;

    /* renamed from: c */
    protected int f24858c;

    /* renamed from: d */
    protected C7937b f24859d;

    /* renamed from: e */
    protected PcmRecorder f24860e;

    /* renamed from: f */
    protected z986z f24861f;

    /* renamed from: g */
    protected String f24862g;

    /* renamed from: h */
    protected byte[] f24863h;

    /* renamed from: i */
    protected String f24864i;

    /* renamed from: j */
    protected String f24865j;

    /* renamed from: k */
    private ConcurrentLinkedQueue<byte[]> f24866k;

    /* renamed from: l */
    private ConcurrentLinkedQueue<byte[]> f24867l;

    /* renamed from: m */
    private ArrayList<String> f24868m;

    /* renamed from: n */
    private boolean f24869n;

    /* renamed from: o */
    private z235z.z895z f24870o;

    /* renamed from: p */
    private String f24871p;

    /* renamed from: q */
    private boolean f24872q;

    /* renamed from: b */
    private void m26316b() throws SpeechError, UnsupportedEncodingException {
        z235z.z895z z895zVarM26324a = this.f24859d.m26324a();
        this.f24870o = z895zVarM26324a;
        int i9 = a.f24873a[z895zVarM26324a.ordinal()];
        if (i9 == 2) {
            m26317b(false);
        } else {
            if (i9 != 3) {
                return;
            }
            m26317b(true);
        }
    }

    /* renamed from: a */
    public synchronized void m26320a(String str, String str2, EvaluatorListener evaluatorListener) {
        f24855r = Boolean.FALSE;
        this.f24864i = str;
        this.f24862g = str2;
        this.f24865j = getParam().m20749c("user_model_id");
        this.f24856a = evaluatorListener;
        DebugLog.LogD("[ise]startListening called 01");
        start();
    }

    /* renamed from: c */
    public synchronized boolean m26323c(boolean z9) {
        if (getStatus() != z895z.z235z.c) {
            DebugLog.LogD("stopRecognize fail  status is :" + getStatus());
            return false;
        }
        PcmRecorder pcmRecorder = this.f24860e;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m20756j("record_force_stop", false));
        }
        this.f24869n = z9;
        sendMsg(3);
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z895z.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24873a;

        static {
            int[] iArr = new int[z235z.z895z.values().length];
            f24873a = iArr;
            try {
                iArr[z235z.z895z.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24873a[z235z.z895z.a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24873a[z235z.z895z.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void callbackVolume(byte[] bArr, int i9) {
        if (this.f24856a == null || !isRunning()) {
            return;
        }
        this.f24856a.onVolumeChanged(i9, bArr);
    }

    private void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("--->onStoped: in");
        if (!isRunning()) {
            releaseRecord();
        }
        this.f24859d.pushEndFlag();
        updateTimeoutMsg();
        DebugLog.LogD("--->onStoped: out");
    }

    private void releaseRecord() {
        PcmRecorder pcmRecorder = this.f24860e;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m20756j("record_force_stop", false));
            this.f24860e = null;
            if (this.f24872q) {
                stopBluetooth();
            }
        }
    }

    public void cancel(boolean z9) {
        if (z9 && isRunning() && this.f24856a != null) {
            this.f24856a.onError(new SpeechError(20017));
        }
        releaseRecord();
        super.cancel(z9);
    }

    public String getClientID() {
        return this.f24859d.getClientID();
    }

    public String getSessionID() {
        if (TextUtils.isEmpty(this.f24871p)) {
            this.f24871p = this.f24859d.getSessionID();
        }
        return this.f24871p;
    }

    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("--->onEnd: in");
        releaseRecord();
        getSessionID();
        C6091a.m20441a("SessionEndBegin", null);
        if (((z895z) this).mUserCancel) {
            this.f24859d.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f24859d.sessionEnd(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR + speechError.getErrorCode());
        } else {
            this.f24859d.sessionEnd("success");
        }
        C6091a.m20441a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f24856a != null && !((z895z) this).mUserCancel) {
            DebugLog.LogD("VerifyListener#onEnd");
            if (speechError != null) {
                Bundle bundle = new Bundle();
                bundle.putString("session_id", getSessionID());
                this.f24856a.onEvent(IjkMediaPlayer.FFP_PROP_INT64_SELECTED_VIDEO_STREAM, 0, 0, bundle);
                this.f24856a.onError(speechError);
            }
        }
        this.f24856a = null;
        DebugLog.LogD("--->onEnd: out");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRecordBuffer(byte[] bArr, int i9, int i10) {
        if (z895z.z235z.c != getStatus()) {
            DebugLog.LogE("onRecordBuffer statuts not recording");
        } else if (i10 > 0) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, i9, bArr2, 0, i10);
            sendMsg(obtainMessage(2, bArr2));
        }
    }

    public void onRecordReleased() {
        PcmRecorder pcmRecorder = this.f24860e;
        if (pcmRecorder == null || !(pcmRecorder instanceof com.iflytek.cloud.record.z895z)) {
            return;
        }
        m26323c(true);
    }

    public void proc_Msg_Record_Data(Message message) throws Exception {
        DebugLog.LogD("proc_Msg_Record_Data");
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (!TextUtils.isEmpty(getParam().m20749c("ise_audio_path"))) {
            this.f24866k.add(bArr);
        }
        m26315a(bArr, true);
    }

    public void proc_Msg_Session_Begin() throws Exception {
        if (((z235z) this.f24859d).mClientID == null) {
            C6091a.m20441a("SDKSessionBegin", null);
            this.f24859d.sessionBegin(((z895z) this).mContext, this.f24865j, this);
        }
        this.f24859d.m26325b(f24855r.booleanValue() ? "1".equals(getParam().m20749c("text_bom")) ? C7874g.m26006i(this.f24863h) : this.f24863h : "1".equals(getParam().m20749c("text_bom")) ? C7874g.m26005h(this.f24864i) : this.f24864i.getBytes("gb2312"), TextUtils.isEmpty(this.f24862g) ? null : this.f24862g.getBytes("gb2312"));
        setStatus(z895z.z235z.c);
        sendMsg(4, z895z.z895z.b, false, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("--->onStart: in");
        if (getParam().m20756j("net_check", true)) {
            C7871d.m25983b(((z895z) this).mContext);
        }
        int iM20747a = getParam().m20747a("record_read_rate", 40);
        int iM20747a2 = getParam().m20747a("audio_source", 1);
        this.f24858c = iM20747a2;
        if (iM20747a2 != -1 && isRunning()) {
            DebugLog.LogD("[ise]start  record");
            if (this.f24858c == -2) {
                this.f24860e = new com.iflytek.cloud.record.z895z(getSampleRate(), iM20747a, this.f24858c, getParam().m20749c("ise_source_path"), getPcmDataCheckDuration());
            } else {
                boolean zM20756j = getParam().m20756j("bluetooth", this.f24872q);
                this.f24872q = zM20756j;
                if (zM20756j) {
                    startBluetooth();
                }
                this.f24860e = new PcmRecorder(getSampleRate(), iM20747a, this.f24858c, getPcmDataCheckDuration());
            }
            this.f24860e.startRecording(this);
        }
        if (getStatus() != z895z.z235z.e && this.f24856a != null) {
            this.f24856a.onBeginOfSpeech();
        }
        removeMessages(9);
        int i9 = ((z895z) this).mSpeechTimeOut;
        if (-1 != i9) {
            sendMsg(9, z895z.z895z.b, false, i9);
        }
        sendMsg(1, z895z.z895z.a, false, 0);
        DebugLog.LogD("--->onStart: out");
    }

    public C7936a(Context context, C6252a c6252a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f24856a = null;
        this.f24857b = 0L;
        this.f24858c = 1;
        this.f24859d = new C7937b();
        this.f24860e = null;
        this.f24861f = new z986z();
        this.f24862g = null;
        this.f24863h = null;
        this.f24864i = null;
        this.f24865j = null;
        this.f24866k = null;
        this.f24867l = null;
        this.f24868m = null;
        this.f24869n = false;
        this.f24870o = z235z.z895z.c;
        this.f24871p = null;
        this.f24872q = false;
        this.f24867l = new ConcurrentLinkedQueue<>();
        this.f24866k = new ConcurrentLinkedQueue<>();
        this.f24868m = new ArrayList<>();
        this.f24869n = false;
        setParams(c6252a);
    }

    public String getTextEncoding() {
        return getParam().m20750d("text_encoding", "gb2312");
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
        DebugLog.LogD("--->on timeout vad");
        m26318c();
    }

    public void onParseParam() {
        ((z895z) this).mSpeechTimeOut = getParam().m20747a("speech_timeout", -1);
        DebugLog.LogD("mSpeechTimeOut=" + ((z895z) this).mSpeechTimeOut);
        if ("utf-8".equals(getParam().m20749c("text_encoding")) && Locale.CHINA.toString().equalsIgnoreCase(getParam().m20749c("language"))) {
            getParam().m20752f("text_bom", "1", false);
        } else {
            getParam().m20752f("text_bom", "0", false);
        }
        super.onParseParam();
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        m26316b();
        z235z.z895z z895zVar = z235z.z895z.c;
        z235z.z895z z895zVar2 = this.f24870o;
        if (z895zVar == z895zVar2) {
            sendMsg(4, z895z.z895z.b, false, 20);
        } else if (z235z.z895z.a == z895zVar2) {
            sendMsg(4);
        }
    }

    /* renamed from: b */
    private void m26317b(boolean z9) throws SpeechError, UnsupportedEncodingException {
        ((z895z) this).mStatusBegin = SystemClock.elapsedRealtime();
        if (this.f24859d.getResultData() != null && this.f24859d.getResultData().length > 0) {
            this.f24868m.add(new String(this.f24859d.getResultData(), "utf-8"));
        }
        m26321a(z9);
    }

    /* renamed from: c */
    private void m26318c() {
        if (z895z.z235z.c == getStatus()) {
            DebugLog.LogD("Ise Msc vadEndCall");
            m26323c(false);
            if (this.f24856a != null) {
                this.f24856a.onEndOfSpeech();
            }
        }
    }

    /* renamed from: a */
    public synchronized void m26322a(byte[] bArr, String str, EvaluatorListener evaluatorListener) {
        f24855r = Boolean.TRUE;
        this.f24863h = bArr;
        this.f24862g = str;
        this.f24865j = getParam().m20749c("user_model_id");
        this.f24856a = evaluatorListener;
        DebugLog.LogD("[ise]startListening called 02");
        start();
    }

    /* renamed from: a */
    public void m26321a(boolean z9) throws SpeechError, UnsupportedEncodingException {
        DebugLog.LogD("msc result time:" + System.currentTimeMillis());
        String strM20750d = getParam().m20750d("rse", "gb2312");
        System.out.println("notifyEngineResult encoding=" + strM20750d);
        EvaluatorResult evaluatorResult = new EvaluatorResult(new String(this.f24859d.getResultData(), strM20750d));
        if (this.f24856a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("session_id", getSessionID());
            this.f24856a.onEvent(IjkMediaPlayer.FFP_PROP_INT64_SELECTED_VIDEO_STREAM, 0, 0, bundle);
            C6091a.m20441a("GetNotifyResult", null);
            this.f24856a.onResult(evaluatorResult, z9);
        }
        if (z9) {
            exit((SpeechError) null);
        }
    }

    /* renamed from: a */
    private void m26315a(byte[] bArr, boolean z9) throws SpeechError {
        this.f24859d.pushAudioData(bArr, bArr.length);
        if (z9) {
            if (this.f24859d.getEpStatus() == 3) {
                m26318c();
            } else {
                callbackVolume(bArr, this.f24859d.getAudioVolume());
            }
        }
    }

    /* renamed from: a */
    public ConcurrentLinkedQueue<byte[]> m26319a() {
        while (true) {
            byte[] bArrPoll = this.f24867l.poll();
            if (bArrPoll != null) {
                this.f24866k.add(bArrPoll);
            } else {
                return this.f24866k;
            }
        }
    }

    public void onRecordStarted(boolean z9) {
    }
}
