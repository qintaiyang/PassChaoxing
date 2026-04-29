package com.iflytek.cloud.msc.isr;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import com.iflytek.cloud.util.AudioDetector;
import java.io.IOException;
import m90.C37700a;
import m90.C37701b;
import z102z.C41831d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z986z extends z235z {

    /* renamed from: u */
    private int f105938u;

    /* renamed from: v */
    private AudioDetector f105939v;

    /* renamed from: w */
    boolean f105940w;

    /* renamed from: x */
    private byte[] f105941x;

    @Override // com.iflytek.cloud.msc.isr.z235z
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
    }

    @Override // com.iflytek.cloud.msc.isr.z235z
    public void proc_Msg_Record_Data(Message message) throws Exception {
        byte[] bArrM113254a;
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0 || (bArrM113254a = m113254a(bArr)) == null) {
            return;
        }
        this.f105924k.add(bArrM113254a);
        mo113249a(bArrM113254a, true);
    }

    @Override // com.iflytek.cloud.msc.isr.z235z
    public void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        if (!this.f105940w) {
            DebugLog.LogD("exit with no speech audio");
            exit(null);
        } else {
            this.f105926m.m113298a("app_lau");
            this.f105921h.pushEndFlag();
            updateTimeoutMsg();
        }
    }

    @Override // com.iflytek.cloud.msc.isr.z235z
    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("start connecting");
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
        setStatus(z895z.z235z.recording);
        int i11 = (this.f105938u * 600) / 1000;
        DebugLog.LogD("MscRecognizerMeta last buffer len: " + i11);
        this.f105941x = new byte[i11];
        if (this.f105919f != -1 && isRunning()) {
            DebugLog.LogD("start  record");
            if (this.f105919f == -2) {
                this.f105922i = new com.iflytek.cloud.record.z895z(getSampleRate(), iM154838a, this.f105919f, getParam().m154840c(SpeechConstant.ASR_SOURCE_PATH), getPcmDataCheckDuration());
            } else {
                this.f105922i = new PcmRecorder(getSampleRate(), iM154838a, this.f105919f, getPcmDataCheckDuration());
                if (hasMessages(3)) {
                    throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
                }
            }
            this.f105926m.m113298a("rec_open");
            this.f105922i.startRecording(this);
            int iM154838a2 = getParam().m154838a(SpeechConstant.KEY_SPEECH_TIMEOUT, -1);
            this.mSpeechTimeOut = iM154838a2;
            if (-1 != iM154838a2) {
                sendMsg(9, z895z.EnumC42215z895z.normal, false, iM154838a2);
            }
        }
        if (this.f105914a != null && this.f105919f > -1) {
            this.f105914a.onBeginOfSpeech();
        }
        AudioDetector audioDetector = this.f105939v;
        if (audioDetector == null) {
            throw new SpeechError(21003);
        }
        audioDetector.reset();
    }

    public z986z(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, c37700a, handlerThread);
        this.f105938u = 16000;
        this.f105939v = null;
        this.f105940w = false;
        this.f105941x = null;
        C37700a param = getParam();
        this.f105938u = param != null ? param.m154838a("sample_rate", 16000) : 16000;
        param.m154843f(SpeechConstant.VAD_ENABLE, "0", true);
        AudioDetector detector = AudioDetector.getDetector();
        this.f105939v = detector;
        if (detector == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("sample_rate");
            stringBuffer.append("=");
            stringBuffer.append(this.f105938u);
            String strM154841d = param.m154841d(AudioDetector.VAD_ENGINE, "meta");
            stringBuffer.append(",");
            stringBuffer.append(AudioDetector.VAD_ENGINE);
            stringBuffer.append("=");
            stringBuffer.append(strM154841d);
            String strM154840c = param.m154840c(AudioDetector.RES_PATH);
            if (!TextUtils.isEmpty(strM154840c)) {
                stringBuffer.append(",");
                stringBuffer.append(AudioDetector.RES_PATH);
                stringBuffer.append("=");
                stringBuffer.append(strM154840c);
            }
            this.f105939v = AudioDetector.createDetector(context, stringBuffer.toString());
        }
        int i11 = this.mSpeechTimeOut;
        this.f105939v.setParameter(SpeechConstant.VAD_BOS, Integer.toString(i11 <= 0 ? Integer.MAX_VALUE : i11));
        String strM154841d2 = param.m154841d(SpeechConstant.VAD_EOS, Integer.toString(C37701b.m154865i(this)));
        DebugLog.LogD("meta vad eos on recog: " + strM154841d2);
        this.f105939v.setParameter(SpeechConstant.VAD_EOS, strM154841d2);
        this.f105939v.setParameter(SpeechConstant.KEY_SPEECH_TIMEOUT, Integer.toString(this.mSpeechTimeOut));
    }

    /* renamed from: c */
    private void m113255c() throws Exception {
        if (SpeechUtility.getUtility() != null) {
            this.f105926m.m113298a("app_ssb");
            DebugLog.LogD("begin session");
            proc_Msg_Session_Begin();
        } else {
            DebugLog.LogE("not init while begin session");
            exit(new SpeechError(ErrorCode.ERROR_LOGIN));
        }
    }

    /* renamed from: a */
    private byte[] m113254a(byte[] bArr) throws Exception {
        if (this.f105939v != null) {
            int iMin = Math.min(32768, bArr.length);
            AudioDetector.DetectorResult detectorResultDetect = null;
            int i11 = 0;
            int iMax = 0;
            boolean z11 = false;
            while (iMin > 0) {
                detectorResultDetect = this.f105939v.detect(bArr, i11, iMin, false);
                if (detectorResultDetect.error == 0) {
                    int i12 = detectorResultDetect.status;
                    if (3 == i12) {
                        this.f105939v.reset();
                    } else if (i12 == 0) {
                        continue;
                    } else {
                        if (!this.f105940w) {
                            iMax = Math.max(iMax, i11 - this.f105941x.length);
                            this.f105940w = true;
                            DebugLog.LogD("detectAudioData find start and begin session");
                            m113255c();
                            z11 = true;
                        }
                        if (1 != detectorResultDetect.status) {
                            break;
                        }
                    }
                    i11 += iMin;
                    iMin = Math.min(32768, bArr.length - i11);
                } else {
                    throw new SpeechError(detectorResultDetect.error);
                }
            }
            if (detectorResultDetect != null) {
                callbackVolume(bArr, detectorResultDetect.volume);
            }
            if (detectorResultDetect != null && this.f105940w) {
                if (z11) {
                    int length = bArr.length - iMax;
                    byte[] bArr2 = this.f105941x;
                    int length2 = length + bArr2.length;
                    byte[] bArr3 = new byte[length2];
                    if (bArr2.length <= iMax) {
                        System.arraycopy(bArr, iMax - bArr2.length, bArr3, 0, length2);
                    } else {
                        System.arraycopy(bArr2, iMax, bArr3, 0, bArr2.length - iMax);
                        System.arraycopy(bArr, 0, bArr3, this.f105941x.length - iMax, bArr.length);
                    }
                    bArr = bArr3;
                }
                int i13 = detectorResultDetect.status;
                if (2 != i13 && 4 != i13) {
                    return bArr;
                }
                DebugLog.LogD("detectAudioData find eos or timeout");
                m113251b();
                return bArr;
            }
            int iMin2 = Math.min(this.f105941x.length, bArr.length);
            byte[] bArr4 = this.f105941x;
            System.arraycopy(bArr4, iMin2, bArr4, 0, bArr4.length - iMin2);
            int length3 = bArr.length - iMin2;
            byte[] bArr5 = this.f105941x;
            System.arraycopy(bArr, length3, bArr5, bArr5.length - iMin2, iMin2);
            return null;
        }
        throw new SpeechError(22001);
    }
}
