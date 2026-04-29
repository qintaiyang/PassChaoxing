package com.iflytek.cloud.msc.ivw;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.speech.utils.analysis.Analysis;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechEvent;
import com.iflytek.cloud.WakeuperListener;
import com.iflytek.cloud.WakeuperResult;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import com.iflytek.cloud.util.VolumeUtil;
import com.iflytek.msc.MSC;
import j90.C35111a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import m90.C37700a;
import org.json.JSONObject;
import z102z.C41833f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z986z extends com.iflytek.cloud.msc.module.z895z implements PcmRecorder.PcmRecordListener {

    /* renamed from: a */
    public String f105963a;

    /* renamed from: b */
    protected volatile WakeuperListener f105964b;

    /* renamed from: c */
    protected boolean f105965c;

    /* renamed from: d */
    protected int f105966d;

    /* renamed from: e */
    protected com.iflytek.cloud.msc.ivw.z235z f105967e;

    /* renamed from: f */
    protected PcmRecorder f105968f;

    /* renamed from: g */
    protected ArrayList<String> f105969g;

    /* renamed from: h */
    public boolean f105970h;

    /* renamed from: i */
    public boolean f105971i;

    /* renamed from: j */
    protected final ConcurrentLinkedQueue<byte[]> f105972j;

    /* renamed from: k */
    protected final int f105973k;

    /* renamed from: l */
    protected String f105974l;

    /* renamed from: m */
    protected int f105975m;

    /* renamed from: n */
    protected int f105976n;

    /* renamed from: o */
    protected boolean f105977o;

    /* renamed from: p */
    protected final int f105978p;

    /* renamed from: q */
    protected int f105979q;

    /* renamed from: r */
    protected long f105980r;

    /* renamed from: s */
    protected long f105981s;

    /* renamed from: t */
    protected long f105982t;

    /* renamed from: u */
    protected final int f105983u;

    /* renamed from: v */
    protected int f105984v;

    /* renamed from: w */
    private boolean f105985w;

    /* renamed from: x */
    private int f105986x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum z235z {
        undefined_0,
        IVW_MSG_WAKEUP,
        IVW_MSG_ERROR,
        IVW_MSG_ISR_RESULT,
        IVW_MSG_ISR_EPS,
        IVW_MSG_VOLUME,
        IVW_MSG_ENROLL,
        IVW_MSG_RESET
    }

    /* renamed from: a */
    public synchronized void m113278a(WakeuperListener wakeuperListener) {
        this.f105964b = wakeuperListener;
        DebugLog.LogD("[ivw]startListening called");
        start();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        return null;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public boolean isLongInput() {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static /* synthetic */ class z895z {

        /* renamed from: a */
        static final /* synthetic */ int[] f105996a;

        static {
            int[] iArr = new int[z235z.values().length];
            f105996a = iArr;
            try {
                iArr[z235z.IVW_MSG_WAKEUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f105996a[z235z.IVW_MSG_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f105996a[z235z.IVW_MSG_ISR_RESULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f105996a[z235z.IVW_MSG_ISR_EPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f105996a[z235z.IVW_MSG_VOLUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f105996a[z235z.IVW_MSG_ENROLL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("recording stop");
        if (!this.f105963a.equals("enroll")) {
            releaseRecord();
        }
        this.f105967e.pushEndFlag();
    }

    private void releaseRecord() {
        PcmRecorder pcmRecorder = this.f105968f;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m154847j("record_force_stop", false));
            this.f105968f = null;
            if (this.f105985w) {
                stopBluetooth();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public int MsgProcCallBack(char[] cArr, int i11, int i12, int i13, byte[] bArr) {
        z235z z235zVar;
        DebugLog.LogD("cur rec buf: " + this.f105981s + ", cur sync auw size: " + this.f105980r + ", cur writen size: " + this.f105982t);
        if (bArr != null) {
            DebugLog.LogD("MscWakeuper", "msg:" + i11 + "param1:" + i12 + "param2:" + i13 + "result:" + new String(bArr));
        } else {
            DebugLog.LogD("MscWakeuper", "msg:" + i11 + "param1:" + i12 + "param2:" + i13 + "result:null");
        }
        try {
            z235zVar = z235z.values()[i11];
        } catch (Throwable th2) {
            DebugLog.LogE("unmatched ivw message!");
            DebugLog.LogE(th2);
            z235zVar = null;
        }
        if (z235zVar != null) {
            switch (z895z.f105996a[z235zVar.ordinal()]) {
                case 1:
                    this.f105970h = true;
                    Message messageObtainMessage = (this.f105971i || this.f105963a.equals("oneshot")) ? obtainMessage(4, 0, 0, bArr) : obtainMessage(4, 5, 0, bArr);
                    if (!hasMessages(4)) {
                        sendMsg(messageObtainMessage, z895z.EnumC42215z895z.max, false, 0);
                        break;
                    } else {
                        sendMsg(messageObtainMessage, z895z.EnumC42215z895z.normal, false, 0);
                        break;
                    }
                case 2:
                    onError(new SpeechError(i12));
                    break;
                case 3:
                    Message messageObtainMessage2 = obtainMessage(4, i12, 1, bArr);
                    if (!hasMessages(4)) {
                        sendMsg(messageObtainMessage2, z895z.EnumC42215z895z.max, false, 0);
                        break;
                    } else {
                        sendMsg(messageObtainMessage2, z895z.EnumC42215z895z.normal, false, 0);
                        break;
                    }
                case 4:
                    if (i12 == 3) {
                        m113281b();
                        break;
                    }
                    break;
                case 5:
                    try {
                        if (this.f105964b != null) {
                            this.f105964b.onVolumeChanged(i12);
                            break;
                        }
                    } catch (Exception unused) {
                        break;
                    }
                    break;
                case 6:
                    sendMsg(obtainMessage(4, 0, 2, bArr), z895z.EnumC42215z895z.max, false, 0);
                    break;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public void m113281b() {
        if (z895z.z235z.recording == getStatus()) {
            DebugLog.LogD("ivw msc vadEndCall");
            m113280a(false);
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void cancel(boolean z11) {
        if (z11 && isRunning() && this.f105964b != null) {
            this.f105964b.onError(new SpeechError(ErrorCode.ERROR_INTERRUPT));
        }
        DebugLog.LogD("cancel");
        releaseRecord();
        if (getStatus() == z895z.z235z.recording) {
            this.f105965c = true;
        }
        super.cancel(z11);
    }

    public int getAudioSource() {
        return this.f105966d;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.f105967e.getClientID();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("onSessionEnd");
        releaseRecord();
        if (!TextUtils.isEmpty(this.f105974l)) {
            if (FileUtil.saveFile(this.f105972j, this.f105974l)) {
                FileUtil.formatPcm(getParam().m154841d(SpeechConstant.AUDIO_FORMAT, null), this.f105974l, getSampleRate());
                DebugLog.LogD("save ivw audio succeed: " + this.f105974l);
            } else {
                DebugLog.LogE("save ivw audio failed: " + this.f105974l);
            }
        }
        if (this.f105963a.equals("oneshot") && this.f105970h && this.f105969g.size() <= 0 && speechError == null && getParam().m154847j(SpeechConstant.ASR_NOMATCH_ERROR, true)) {
            speechError = new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
        }
        C35111a.m139290a("SessionEndBegin", null);
        if (this.mUserCancel) {
            this.f105967e.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f105967e.sessionEnd("error" + speechError.getErrorCode());
        } else {
            this.f105967e.sessionEnd("success");
        }
        C35111a.m139290a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f105964b != null) {
            if (this.mUserCancel) {
                DebugLog.LogD("WakeuperListener#onCancel");
            } else {
                DebugLog.LogD("WakeuperListener#onEnd");
                if (speechError != null) {
                    this.f105964b.onError(speechError);
                }
            }
        }
        this.f105964b = null;
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordBuffer(byte[] bArr, int i11, int i12) {
        if (bArr == null || i12 <= 0 || i12 <= 0 || !isRunning()) {
            return;
        }
        this.f105981s += i12;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        if (this.f105964b != null) {
            this.f105964b.onVolumeChanged(m113275a(bArr));
        }
        sendMsg(obtainMessage(2, bArr2));
    }

    public void proc_Msg_Record_Data(Message message) throws Throwable {
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        m113279a(bArr, true);
        this.f105982t += bArr.length;
        long j11 = this.f105980r;
        long j12 = this.f105981s;
        if (j11 < j12) {
            this.f105980r = j11 + bArr.length;
        }
        int i11 = this.f105984v + 1;
        this.f105984v = i11;
        if (j12 - this.f105980r >= this.f105979q) {
            DebugLog.LogW("cur rec buf: " + this.f105981s + ", cur sync auw size: " + this.f105980r + ", cur writen size: " + this.f105982t + ", diff match max buf size: " + this.f105979q + ", cur bufs in msg will be ignored!");
            this.f105980r = this.f105981s;
            removeMessages(2);
            System.gc();
        } else if (100 <= i11) {
            this.f105984v = 0;
            DebugLog.LogD("cur rec buf: " + this.f105981s + ", cur sync auw size: " + this.f105980r + ", cur writen size: " + this.f105982t);
        }
        if (this.f105975m > 0) {
            while (this.f105975m < this.f105976n) {
                byte[] bArrPoll = this.f105972j.poll();
                this.f105976n -= bArrPoll != null ? bArrPoll.length : 0;
            }
            this.f105972j.add(bArr);
            this.f105976n += bArr.length;
        }
        if (this.f105977o) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("data", bArr);
            this.f105964b.onEvent(21003, 0, 0, bundle);
        }
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        int i11 = message.arg1;
        byte[] bArr = (byte[]) message.obj;
        if (i11 == 0) {
            m113276a(false, bArr, message.arg2, message.getData());
        } else {
            if (i11 == 2) {
                throw new SpeechError(20010);
            }
            if (i11 != 5) {
                return;
            }
            m113276a(true, bArr, message.arg2, message.getData());
        }
    }

    public void proc_Msg_Session_Begin() throws Throwable {
        if (this.f105967e.mClientID == null) {
            C35111a.m139290a("SDKSessionBegin", null);
            int iSessionBegin = this.f105967e.sessionBegin(this.mContext, this.f105963a, this);
            if (iSessionBegin == 0 && this.f105967e.mClientID != null) {
                if (isRunning()) {
                    MSC.QIVWRegisterNotify(this.f105967e.mClientID, "MsgProcCallBack", this);
                    setStatus(z895z.z235z.recording);
                    return;
                }
                return;
            }
            if (iSessionBegin == 0) {
                DebugLog.LogE("current csid: " + this.f105967e.mSessionID);
                throw new SpeechError(ErrorCode.ERROR_UNKNOWN);
            }
            int i11 = this.f105986x + 1;
            this.f105986x = i11;
            if (i11 > 40) {
                throw new SpeechError(iSessionBegin);
            }
            if (isRunning()) {
                Thread.sleep(15L);
                sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
            }
        }
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("[ivw]start connecting");
        this.f105970h = false;
        int iM154838a = getParam().m154838a("record_read_rate", 40);
        this.f105977o = getParam().m154847j(SpeechConstant.NOTIFY_RECORD_DATA, this.f105977o);
        if (this.f105966d == -1 || !isRunning()) {
            this.f105975m = 0;
        } else {
            String strM154840c = getParam().m154840c(SpeechConstant.IVW_AUDIO_PATH);
            this.f105974l = strM154840c;
            if (!TextUtils.isEmpty(strM154840c)) {
                this.f105975m = ((getSampleRate() * 60000) / 1000) * 2;
            }
            DebugLog.LogD("[ivw]start  record");
            if (this.f105968f == null) {
                boolean zM154847j = getParam().m154847j(SpeechConstant.BLUETOOTH, this.f105985w);
                this.f105985w = zM154847j;
                if (zM154847j) {
                    startBluetooth();
                }
                PcmRecorder pcmRecorder = new PcmRecorder(getSampleRate(), iM154838a, this.f105966d, getPcmDataCheckDuration());
                this.f105968f = pcmRecorder;
                pcmRecorder.startRecording(this);
            }
        }
        this.f105979q = ((getSampleRate() * 2000) / 1000) * 2;
        DebugLog.LogD("max saved buf byte: " + this.f105975m + ", max auw buf byte: " + this.f105979q);
        if (getStatus() != z895z.z235z.exiting && this.f105964b != null) {
            this.f105964b.onBeginOfSpeech();
        }
        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
    }

    public z986z(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f105964b = null;
        this.f105965c = false;
        this.f105966d = 1;
        this.f105967e = new com.iflytek.cloud.msc.ivw.z235z();
        this.f105968f = null;
        this.f105969g = null;
        this.f105970h = false;
        this.f105971i = false;
        this.f105972j = new ConcurrentLinkedQueue<>();
        this.f105973k = 60000;
        this.f105974l = null;
        this.f105975m = 0;
        this.f105976n = 0;
        this.f105977o = false;
        this.f105978p = 2000;
        this.f105979q = 0;
        this.f105980r = 0L;
        this.f105981s = 0L;
        this.f105982t = 0L;
        this.f105983u = 100;
        this.f105984v = 0;
        this.f105985w = false;
        this.f105986x = 0;
        this.f105965c = false;
        setParams(c37700a);
        this.f105969g = new ArrayList<>();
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
        this.f105963a = getParam().m154841d("sst", Analysis.Item.TYPE_WAKEUP);
        this.f105971i = getParam().m154847j(SpeechConstant.KEEP_ALIVE, false);
        this.f105966d = getParam().m154838a(SpeechConstant.AUDIO_SOURCE, 1);
        int iM169179a = C41833f.m169177d(this.mContext).m169179a("ivw_netval", 20);
        getParam().m154843f("ivw_netval", iM169179a + "", false);
        super.onParseParam();
    }

    /* renamed from: a */
    public synchronized boolean m113280a(boolean z11) {
        try {
            DebugLog.LogD("stopListening, current status is :" + getStatus() + " usercancel : " + z11);
            if (this.f105963a.equals("enroll")) {
                this.f105965c = z11;
                sendMsg(3);
            } else if (this.f105963a.equals("oneshot") && this.f105970h) {
                releaseRecord();
                this.f105965c = z11;
                sendMsg(3);
            } else {
                cancel(false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    /* renamed from: a */
    private void m113276a(boolean z11, byte[] bArr, int i11, Bundle bundle) throws SpeechError, UnsupportedEncodingException {
        String str;
        boolean z12 = false;
        if (i11 == 1) {
            if (bArr != null && bArr.length > 0) {
                str = new String(bArr, getResultEncoding());
            } else {
                if (this.f105969g.size() <= 0) {
                    String strM154840c = getParam().m154840c(SpeechConstant.LOCAL_GRAMMAR);
                    if (!TextUtils.isEmpty(strM154840c) && !"sms.irf".equals(strM154840c)) {
                        throw new SpeechError(20005);
                    }
                    throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
                }
                str = "";
            }
            this.f105969g.add(str);
            if (this.f105964b != null && isRunning()) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable(SpeechEvent.KEY_EVENT_IVW_RESULT, new RecognizerResult(str));
                this.f105964b.onEvent(22001, z11 ? 1 : 0, 0, bundle2);
            }
            DebugLog.LogD("msc result time:" + System.currentTimeMillis());
        } else if (i11 == 0) {
            if (bArr != null && bArr.length > 0) {
                String str2 = new String(bArr, "utf-8");
                if (this.f105964b != null && isRunning()) {
                    WakeuperResult wakeuperResult = new WakeuperResult(str2, bundle != null ? bundle.getByteArray("ivw_audio") : null);
                    C35111a.m139290a("GetNotifyResult", null);
                    this.f105964b.onResult(wakeuperResult);
                }
            } else {
                throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
            }
        } else if (i11 == 2) {
            if (bArr != null && bArr.length > 0) {
                String str3 = new String(bArr, "utf-8");
                if (this.f105963a.equals("enroll")) {
                    if (this.f105964b != null) {
                        this.f105964b.onResult(new WakeuperResult(str3));
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str3);
                        if (jSONObject.getInt("suc_times") != jSONObject.getInt("total_times")) {
                            sendMsg(0);
                        } else {
                            z12 = true;
                        }
                    } catch (Exception unused) {
                        throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
                    }
                }
                if (this.f105964b != null && isRunning()) {
                    this.f105964b.onResult(new WakeuperResult(str3));
                    if (z12) {
                        exit(null);
                    }
                }
            } else {
                throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
            }
        }
        if (z11) {
            exit(null);
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordReleased() {
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordStarted(boolean z11) {
    }

    /* renamed from: a */
    public void m113279a(byte[] bArr, boolean z11) throws SpeechError {
        this.f105967e.pushAudioData(bArr, bArr.length);
    }

    /* renamed from: a */
    public int mo113273a(byte[] bArr, int i11, int i12) {
        onRecordBuffer(bArr, i11, i12);
        return 0;
    }

    /* renamed from: a */
    public WakeuperListener m113277a() {
        return this.f105964b;
    }

    /* renamed from: a */
    private int m113275a(byte[] bArr) {
        return VolumeUtil.computeVolume(bArr, bArr.length);
    }
}
