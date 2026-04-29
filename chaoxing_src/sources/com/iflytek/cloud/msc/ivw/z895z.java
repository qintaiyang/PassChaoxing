package com.iflytek.cloud.msc.ivw;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.Setting;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.ivw.z986z;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m90.C37700a;
import m90.C37701b;
import p90.AbstractC38963a;
import x986x.z235z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z895z extends z986z implements AbstractC38963a.a, AbstractC38963a.b {

    /* renamed from: A */
    private final int f105951A;

    /* renamed from: B */
    private final String f105952B;

    /* renamed from: C */
    private final String f105953C;

    /* renamed from: D */
    private final String f105954D;

    /* renamed from: E */
    private final String f105955E;

    /* renamed from: F */
    private final String f105956F;

    /* renamed from: G */
    private int f105957G;

    /* renamed from: H */
    private AbstractC38963a f105958H;

    /* renamed from: I */
    private final int f105959I;

    /* renamed from: y */
    private final String f105960y;

    /* renamed from: z */
    private final int f105961z;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private void m113268a(Message message) throws Throwable {
        SpeechError speechError;
        z986z.z235z z235zVar;
        DebugLog.LogD("proc_Wakeup_Angle enter");
        if (this.f105964b != null) {
            Bundle bundlePeekData = message.peekData();
            int i11 = bundlePeekData.getInt("msg");
            try {
                z235zVar = z986z.z235z.values()[i11];
            } catch (Throwable unused) {
                DebugLog.LogE("warn: unmatched ivw message: " + i11);
                z235zVar = z986z.z235z.undefined_0;
            }
            int i12 = bundlePeekData.getInt("arg1");
            switch (C42214z895z.f105962a[z235zVar.ordinal()]) {
                case 1:
                    m113274a(bundlePeekData);
                    speechError = null;
                    break;
                case 2:
                    speechError = new SpeechError(i12);
                    break;
                case 3:
                    sendMsg(obtainMessage(4, i12, 1, bundlePeekData.getByteArray("result")), hasMessages(4) ? z895z.EnumC42215z895z.normal : z895z.EnumC42215z895z.max, false, 0);
                    speechError = null;
                    break;
                case 4:
                    if (z235z.z895z.VAD_EOS.ordinal() == i12) {
                        m113281b();
                    }
                    speechError = null;
                    break;
                case 5:
                    if (this.f105964b != null) {
                        this.f105964b.onVolumeChanged(i12);
                    }
                    speechError = null;
                    break;
                case 6:
                    sendMsg(obtainMessage(4, 0, 2, bundlePeekData.getByteArray("result")), z895z.EnumC42215z895z.max, false, 0);
                    speechError = null;
                    break;
                case 7:
                    DebugLog.LogD("proc_Wakeup_Msg reset msg");
                    speechError = null;
                    break;
                default:
                    speechError = null;
                    break;
            }
        } else {
            DebugLog.LogE("proc_Wakeup_Angle error: listener is null");
            speechError = new SpeechError(ErrorCode.ERROR_UNKNOWN);
        }
        if (speechError == null) {
            return;
        }
        DebugLog.LogE("wakeup msg error: " + speechError.getErrorCode());
        throw speechError;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.iflytek.cloud.msc.ivw.z895z$z895z, reason: collision with other inner class name */
    public static /* synthetic */ class C42214z895z {

        /* renamed from: a */
        static final /* synthetic */ int[] f105962a;

        static {
            int[] iArr = new int[z986z.z235z.values().length];
            f105962a = iArr;
            try {
                iArr[z986z.z235z.IVW_MSG_WAKEUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f105962a[z986z.z235z.IVW_MSG_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f105962a[z986z.z235z.IVW_MSG_ISR_RESULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f105962a[z986z.z235z.IVW_MSG_ISR_EPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f105962a[z986z.z235z.IVW_MSG_VOLUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f105962a[z986z.z235z.IVW_MSG_ENROLL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f105962a[z986z.z235z.IVW_MSG_RESET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: c */
    private void m113270c() throws Throwable {
        if (this.f105957G <= 0) {
            DebugLog.LogE("Channel number " + this.f105957G + " is less than 1 !");
            throw new SpeechError(ErrorCode.ERROR_INVALID_PARAM);
        }
        AbstractC38963a abstractC38963a = this.f105958H;
        if (abstractC38963a == null) {
            DebugLog.LogE("create AIMIC failed!");
            throw new SpeechError(21003);
        }
        abstractC38963a.mo158935g(Setting.getShowLog(), Setting.getLogLevel().ordinal());
        int iMo158939n = this.f105958H.mo158939n();
        HashMap<String, String> mapM154851q = getParam().m154851q();
        DebugLog.LogD("AIMicBegin param count: " + mapM154851q.size());
        Iterator<Map.Entry<String, String>> it = mapM154851q.entrySet().iterator();
        int i11 = 0;
        while (it.hasNext() && iMo158939n == 0) {
            Map.Entry<String, String> next = it.next();
            if (next.getKey().startsWith("aimic_ssb_")) {
                iMo158939n = this.f105958H.mo158930a(next.getKey().substring(10), next.getValue());
                it.remove();
            }
            i11++;
        }
        DebugLog.LogD("AIMicBegin for count: " + i11);
        if (iMo158939n == 0) {
            iMo158939n = this.f105958H.mo158930a("ivw_thread_num", Integer.toString(this.f105957G));
        }
        if (iMo158939n == 0) {
            iMo158939n = this.f105958H.mo158930a("ivw_ssb", C37701b.m154871o(this.mContext, this.f105963a, this));
        }
        if (iMo158939n == 0) {
            return;
        }
        DebugLog.LogE("aimic init error: " + iMo158939n);
        throw new SpeechError(iMo158939n);
    }

    @Override // com.iflytek.cloud.msc.ivw.z986z, com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("Aimic Wakeuper onEnd enter");
        super.onEnd(m113267a(speechError));
    }

    @Override // p90.AbstractC38963a.a, p90.AbstractC38963a.b
    public void onError(int i11) {
        onError(new SpeechError(i11));
    }

    @Override // p90.AbstractC38963a.b
    public void onRecogAudio(byte[] bArr, int i11, int i12, Object obj) {
        try {
            Bundle bundle = new Bundle();
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            bundle.putByteArray("data", bArr2);
            this.f105964b.onEvent(21003, 0, 0, bundle);
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            onError(new SpeechError(th2, ErrorCode.ERROR_UNKNOWN));
        }
    }

    @Override // p90.AbstractC38963a.a
    public void onWakeupMsg(int i11, int i12, int i13, byte[] bArr, int i14, byte[] bArr2, int i15, byte[] bArr3, int i16) {
        byte[] bArr4;
        try {
            Bundle bundle = new Bundle();
            if (z986z.z235z.IVW_MSG_WAKEUP.ordinal() == i11) {
                bArr4 = new byte[i16];
                System.arraycopy(bArr3, 0, bArr4, 0, i16);
                DebugLog.LogD("onWakeupMsg audio length:" + i16);
            } else {
                bArr4 = null;
            }
            bundle.putByteArray("ivw_audio", bArr4);
            if (bArr != null) {
                byte[] bArr5 = new byte[i14];
                System.arraycopy(bArr, 0, bArr5, 0, i14);
                bundle.putByteArray("sid", bArr5);
            }
            if (bArr2 != null) {
                byte[] bArr6 = new byte[i15];
                System.arraycopy(bArr2, 0, bArr6, 0, i15);
                bundle.putByteArray("result", bArr6);
            }
            bundle.putInt("msg", i11);
            bundle.putInt("arg1", i12);
            bundle.putInt("arg2", i13);
            Message messageObtainMessage = obtainMessage(22);
            messageObtainMessage.setData(bundle);
            sendMsg(messageObtainMessage, hasMessages(22) ? z895z.EnumC42215z895z.normal : z895z.EnumC42215z895z.max, false, 0);
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            System.gc();
            m113269b(new SpeechError(ErrorCode.ERROR_UNKNOWN));
        }
    }

    @Override // com.iflytek.cloud.msc.ivw.z986z
    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("start connecting");
        this.f105970h = false;
        int iM154838a = getParam().m154838a("record_read_rate", 40);
        int i11 = this.f105966d;
        if (-3 == i11) {
            if (this.f105958H == null) {
                DebugLog.LogE("create AIMIC failed!");
                throw new SpeechError(21003);
            }
        } else if (i11 != -1 && isRunning()) {
            DebugLog.LogD("start  record");
            if (this.f105968f == null) {
                PcmRecorder pcmRecorder = new PcmRecorder(getSampleRate(), iM154838a, this.f105966d, getPcmDataCheckDuration());
                this.f105968f = pcmRecorder;
                pcmRecorder.startRecording(this);
            }
        }
        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
    }

    public z895z(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, c37700a, handlerThread);
        this.f105960y = "ivw_caller";
        this.f105961z = 22;
        this.f105951A = 23;
        this.f105952B = "sid";
        this.f105953C = "msg";
        this.f105954D = "arg1";
        this.f105955E = "arg2";
        this.f105956F = "result";
        this.f105957G = 0;
        this.f105958H = null;
        this.f105959I = 0;
        this.f105957G = getParam().m154838a(SpeechConstant.IVW_CHANNEL_NUM, 0);
        getParam().m154843f("ivw_caller", "1", false);
        AbstractC38963a abstractC38963aM158927i = AbstractC38963a.m158927i();
        this.f105958H = abstractC38963aM158927i;
        if (abstractC38963aM158927i == null) {
            this.f105958H = AbstractC38963a.m158926c(getParam().m154855u("aimic_init_param"));
        }
        AbstractC38963a abstractC38963a = this.f105958H;
        if (abstractC38963a != null) {
            abstractC38963a.mo158933e(this);
            this.f105958H.mo158934f(this);
        }
    }

    /* renamed from: b */
    private void m113269b(SpeechError speechError) {
        exit(speechError);
    }

    /* renamed from: d */
    private void m113271d() throws Throwable {
        if (isRunning()) {
            m113272e();
            if (getStatus() != z895z.z235z.exiting && this.f105964b != null) {
                this.f105964b.onBeginOfSpeech();
                return;
            }
            return;
        }
        DebugLog.LogD("It's not running while start aimic listening!");
    }

    /* renamed from: e */
    private void m113272e() throws SpeechError {
        int iMo158940o;
        String strM154855u = getParam().m154855u("alsa_card");
        if (!TextUtils.isEmpty(strM154855u)) {
            iMo158940o = this.f105958H.mo158930a("alsa_card", strM154855u);
        } else {
            iMo158940o = 0;
        }
        String strM154855u2 = getParam().m154855u("alsa_rate");
        if (iMo158940o == 0 && !TextUtils.isEmpty(strM154855u2)) {
            iMo158940o = this.f105958H.mo158930a("alsa_rate", strM154855u2);
        }
        String strM154855u3 = getParam().m154855u("alsa_save");
        if (iMo158940o == 0 && !TextUtils.isEmpty(strM154855u3)) {
            iMo158940o = this.f105958H.mo158930a("alsa_save", strM154855u3);
        }
        if (iMo158940o == 0) {
            int i11 = -3;
            if (-3 != this.f105966d) {
                i11 = -1;
            }
            iMo158940o = this.f105958H.mo158930a(SpeechConstant.AUDIO_SOURCE, Integer.toString(i11));
        }
        if (iMo158940o == 0) {
            iMo158940o = this.f105958H.mo158940o();
        }
        if (iMo158940o == 0) {
            return;
        }
        DebugLog.LogE("start aimic listening failed: " + iMo158940o);
        throw new SpeechError(iMo158940o);
    }

    @Override // com.iflytek.cloud.msc.ivw.z986z, com.iflytek.cloud.msc.module.z895z
    public void onMsgProcess(Message message) throws Exception {
        super.onMsgProcess(message);
        int i11 = message.what;
        if (i11 != 22) {
            if (i11 != 23) {
                return;
            }
            m113271d();
            return;
        }
        m113268a(message);
    }

    @Override // com.iflytek.cloud.msc.ivw.z986z
    public void proc_Msg_Session_Begin() throws Throwable {
        m113270c();
        setStatus(z895z.z235z.recording);
        if (this.f105964b != null) {
            this.f105964b.onEvent(10010, 0, 0, null);
        }
        sendMsg(23, z895z.EnumC42215z895z.normal, true, 0);
    }

    @Override // com.iflytek.cloud.msc.ivw.z986z
    /* renamed from: a */
    public int mo113273a(byte[] bArr, int i11, int i12) {
        AbstractC38963a abstractC38963a = this.f105958H;
        if (abstractC38963a != null) {
            return abstractC38963a.mo158931b(bArr, i11, i12);
        }
        return 22001;
    }

    /* renamed from: a */
    private SpeechError m113267a(SpeechError speechError) {
        UnsatisfiedLinkError unsatisfiedLinkError;
        int iMo158930a;
        DebugLog.LogD("AIMicEnd enter");
        AbstractC38963a abstractC38963a = this.f105958H;
        if (abstractC38963a != null) {
            abstractC38963a.mo158937j(this);
            this.f105958H.mo158938k(this);
            this.f105958H.mo158941p();
            try {
                String str = "success";
                if (this.mUserCancel) {
                    str = "user abort";
                } else if (speechError != null) {
                    str = "error" + speechError.getErrorCode();
                }
                iMo158930a = this.f105958H.mo158930a("ivw_sse", str);
                unsatisfiedLinkError = null;
            } catch (UnsatisfiedLinkError e11) {
                unsatisfiedLinkError = e11;
                iMo158930a = ErrorCode.ERROR_UNSATISFIED_LINK;
            } catch (Throwable th2) {
                unsatisfiedLinkError = th2;
                iMo158930a = ErrorCode.ERROR_UNKNOWN;
            }
            if (speechError == null && (unsatisfiedLinkError != null || iMo158930a != 0)) {
                DebugLog.LogE("AIMicEnd error!");
                speechError = new SpeechError(unsatisfiedLinkError, iMo158930a);
            }
        }
        DebugLog.LogD("AIMicEnd leave");
        return speechError;
    }

    /* renamed from: a */
    public void m113274a(Bundle bundle) throws Throwable {
        this.f105970h = true;
        z235z.z895z z895zVar = z235z.z895z.resultOver;
        if (this.f105971i || "oneshot".equals(this.f105963a)) {
            z895zVar = z235z.z895z.hasResult;
        }
        Message messageObtainMessage = obtainMessage(4, z895zVar.ordinal(), 0, bundle.getByteArray("result"));
        messageObtainMessage.setData(bundle);
        sendMsg(messageObtainMessage, hasMessages(4) ? z895z.EnumC42215z895z.normal : z895z.EnumC42215z895z.max, false, 0);
    }

    @Override // p90.AbstractC38963a.a
    public void onWakeupAudio(byte[] bArr, int i11, int i12, Object obj) {
    }
}
