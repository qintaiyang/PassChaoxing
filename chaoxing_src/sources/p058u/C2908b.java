package p058u;

import android.content.Context;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.iflytek.msc.VAD;
import java.util.HashMap;
import java.util.Map;
import m90.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2908b extends AudioDetector {

    /* renamed from: m */
    public static final Map<String, Integer> f3904m;

    /* renamed from: n */
    public static final Map<String, Integer> f3905n;

    /* renamed from: c */
    public a f3906c;

    /* renamed from: d */
    public long f3907d;

    /* renamed from: e */
    public AudioDetector.DetectorResult f3908e;

    /* renamed from: f */
    public VAD.VadData f3909f;

    /* renamed from: g */
    public byte[] f3910g;

    /* renamed from: h */
    public byte[] f3911h;

    /* renamed from: i */
    public boolean f3912i;

    /* renamed from: j */
    public int f3913j;

    /* renamed from: k */
    public long f3914k;

    /* renamed from: l */
    public long f3915l;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m4238b(int i2) {
        if (i2 != 0) {
            switch (i2) {
                case 5:
                    this.f3908e.sub = 1;
                    break;
                case 6:
                    this.f3908e.sub = 2;
                    break;
                case 7:
                    this.f3908e.sub = 3;
                    break;
                case 8:
                    this.f3908e.status = 2;
                    break;
                case 9:
                    AudioDetector.DetectorResult detectorResult = this.f3908e;
                    detectorResult.sub = 3;
                    detectorResult.status = 2;
                    break;
                case 10:
                    this.f3908e.status = 3;
                    break;
                case 11:
                    this.f3908e.error = 0;
                    break;
                default:
                    this.f3908e.error = i2;
                    break;
            }
        }
        if (this.f3912i) {
            AudioDetector.DetectorResult detectorResult2 = this.f3908e;
            if (detectorResult2.sub != 0) {
                this.f3912i = false;
                if (detectorResult2.status == 0) {
                    detectorResult2.status = 1;
                }
            }
        }
        if (this.f3908e.status == 0 && m4239c()) {
            this.f3908e.status = 4;
        }
    }

    static {
        HashMap map = new HashMap();
        f3904m = map;
        HashMap map2 = new HashMap();
        f3905n = map2;
        map.put("vad_bos", 0);
        map.put("vad_eos", 1);
        map.put("sub_timeout", 3);
        map.put("early_start", 4);
        map2.put("vad_bos", 2000);
        map2.put("vad_eos", Integer.valueOf(TypedValues.TransitionType.TYPE_DURATION));
        map2.put("sub_timeout", Integer.valueOf(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH));
        map2.put("early_start", 1);
    }

    /* renamed from: c */
    private boolean m4239c() {
        long j2 = this.f3914k;
        return 0 < j2 && j2 <= this.f3915l;
    }

    /* renamed from: d */
    private void m4240d() {
        AudioDetector.DetectorResult detectorResult = this.f3908e;
        detectorResult.buffer = null;
        detectorResult.end = 0;
        detectorResult.error = 0;
        detectorResult.length = 0;
        detectorResult.offset = 0;
        detectorResult.quality = 0;
        detectorResult.start = 0;
        detectorResult.status = 0;
        detectorResult.sub = 0;
        detectorResult.voice = false;
        detectorResult.volume = 0;
        VAD.VadData vadData = this.f3909f;
        vadData.audioQuality = 0;
        vadData.endByte = 0;
        vadData.endRemainFrameNum = 0;
        vadData.firstOutByte = 0;
        vadData.inSpeech = 0;
        vadData.startByte = 0;
        vadData.startRemainFrameNum = 0;
        vadData.status = 0;
        vadData.volumeLevel = 0;
        vadData.waitPauseOrEnd = 0;
        vadData.waitStart = 0;
        vadData.wavData = this.f3911h;
        vadData.wavDataSize = 0;
    }

    /* renamed from: e */
    private void m4241e() {
        AudioDetector.DetectorResult detectorResult = this.f3908e;
        VAD.VadData vadData = this.f3909f;
        detectorResult.buffer = vadData.wavData;
        detectorResult.end = vadData.endByte;
        detectorResult.length = vadData.wavDataSize;
        detectorResult.offset = 0;
        detectorResult.quality = vadData.audioQuality;
        detectorResult.start = vadData.startByte;
        detectorResult.voice = 1 == vadData.inSpeech;
        detectorResult.volume = vadData.volumeLevel;
    }

    public boolean destroy() {
        boolean z;
        DebugLog.LogD("destroy enter");
        synchronized (AudioDetector.b) {
            try {
                long j2 = this.f3907d;
                if (0 != j2) {
                    try {
                        VAD.Uninitialize(j2);
                        DebugLog.LogD("VAD Uninitialize");
                        this.f3907d = 0L;
                        z = true;
                    } catch (Throwable th) {
                        DebugLog.LogE("destroy exception");
                        DebugLog.LogE(th);
                        z = false;
                    }
                } else {
                    z = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioDetector.a = null;
        DebugLog.LogD("destroy leave");
        return z;
    }

    public AudioDetector.DetectorResult detect(byte[] bArr, int i2, int i3, boolean z) {
        synchronized (AudioDetector.b) {
            try {
                DebugLog.LogI("detect enter, buffer: " + bArr + ", offset: " + i2 + ", length: " + i3 + ", isLast: " + z);
                try {
                    m4240d();
                    long j2 = this.f3907d;
                    if (0 == j2) {
                        DebugLog.LogE("detect error: handle is invalid!");
                        this.f3908e.error = 21003;
                    } else if (bArr != null && i3 > 0 && 32768 >= i3 && i2 >= 0 && bArr.length - i2 >= i3) {
                        System.arraycopy(bArr, i2, this.f3910g, 0, i3);
                        DebugLog.LogI("buffer length: " + i3);
                        int iCalcVolumLevel = VAD.CalcVolumLevel(this.f3907d, this.f3910g, i3, this.f3909f);
                        DebugLog.LogI("VAD CalcVolumLevel ret: " + iCalcVolumLevel);
                        this.f3908e.error = iCalcVolumLevel;
                        if (iCalcVolumLevel == 0) {
                            int iAppendData = VAD.AppendData(this.f3907d, this.f3910g, i3);
                            DebugLog.LogI("VAD AppendData ret: " + iAppendData);
                            if (!this.f3912i) {
                                this.f3915l += i3;
                            }
                            m4238b(iAppendData);
                            if (this.f3908e.error == 0) {
                                int iFetchData = VAD.FetchData(this.f3907d, this.f3909f);
                                DebugLog.LogI("VAD FetchData ret: " + iFetchData);
                                m4238b(iFetchData);
                                AudioDetector.DetectorResult detectorResult = this.f3908e;
                                if (detectorResult.error == 0) {
                                    int i4 = detectorResult.status;
                                    if (2 == i4 || 3 == i4 || z) {
                                        int iEndAudioData = VAD.EndAudioData(this.f3907d);
                                        DebugLog.LogD("VAD EndAudioData ret: " + iEndAudioData);
                                        m4238b(iEndAudioData);
                                        if (this.f3908e.error == 0) {
                                            int iGetLastSpeechPos = VAD.GetLastSpeechPos(this.f3907d, this.f3909f);
                                            DebugLog.LogD("VAD GetLastSpeechPos ret: " + iGetLastSpeechPos);
                                            this.f3908e.error = iGetLastSpeechPos;
                                        }
                                    }
                                    if (this.f3908e.error == 0) {
                                        m4241e();
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        int iEndAudioData2 = VAD.EndAudioData(j2);
                        DebugLog.LogD("VAD EndAudioData ret: " + iEndAudioData2);
                        m4238b(iEndAudioData2);
                        AudioDetector.DetectorResult detectorResult2 = this.f3908e;
                        if (detectorResult2.error == 0) {
                            detectorResult2.error = VAD.GetLastSpeechPos(this.f3907d, this.f3909f);
                            DebugLog.LogD("VAD GetLastSpeechPos ret: " + this.f3908e.error);
                            if (this.f3908e.error == 0) {
                                m4241e();
                            }
                        }
                    } else {
                        this.f3908e.error = 20012;
                    }
                } catch (UnsatisfiedLinkError e2) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(e2);
                    m4240d();
                    this.f3908e.error = 20021;
                } catch (Throwable th) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(th);
                    m4240d();
                    this.f3908e.error = 20999;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("detect leave");
        return this.f3908e;
    }

    public void reset() {
        DebugLog.LogD("reset enter");
        synchronized (AudioDetector.b) {
            try {
                long j2 = this.f3907d;
                if (0 != j2) {
                    try {
                        VAD.Reset(j2);
                        DebugLog.LogD("VAD Reset");
                        this.f3912i = true;
                        this.f3915l = 0L;
                    } catch (Throwable th) {
                        DebugLog.LogE("reset exception");
                        DebugLog.LogE(th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("reset leave");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008e A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:4:0x0021, B:6:0x0027, B:8:0x002f, B:10:0x0035, B:14:0x0043, B:13:0x003e, B:15:0x008e, B:18:0x0099, B:21:0x009f, B:23:0x00ba, B:24:0x00e9, B:25:0x00ec), top: B:34:0x0021, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setParameter(String str, String str2) {
        long j2;
        DebugLog.LogD("setParameter enter, key: " + str + ", value: " + str2);
        synchronized (AudioDetector.b) {
            try {
            } finally {
                DebugLog.LogD("setParameter leave.");
            }
            if (!TextUtils.isEmpty(str)) {
                Map<String, Integer> map = f3904m;
                if (map.containsKey(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        this.f3906c.u(str);
                    } else {
                        this.f3906c.n(str, str2);
                    }
                    int iA = this.f3906c.a(str, f3905n.get(str).intValue());
                    int iIntValue = map.get(str).intValue();
                    DebugLog.LogD("VAD SetParameter key=" + iIntValue + ", value=" + iA + ", ret: " + VAD.SetParam(this.f3907d, iIntValue, iA));
                } else if ("speech_timeout".equalsIgnoreCase(str)) {
                    try {
                        j2 = Long.parseLong(str2);
                    } catch (NumberFormatException unused) {
                        j2 = -1;
                    }
                    DebugLog.LogD("SetParameter speech timeout value:" + j2);
                    if (0 < j2) {
                        this.f3914k = ((this.f3906c.a("sample_rate", 16000) * this.f3913j) * j2) / 1000;
                        DebugLog.LogD("SetParameter BytesOfSpeechTimeout: " + this.f3914k);
                    } else {
                        this.f3914k = -1L;
                    }
                } else {
                    int i2 = Integer.parseInt(str);
                    int i3 = Integer.parseInt(str2);
                    DebugLog.LogD("VAD SetParameter key=" + i2 + ", value=" + i3 + ", ret: " + VAD.SetParam(this.f3907d, i2, i3));
                }
            }
        }
        DebugLog.LogD("setParameter leave.");
    }

    public C2908b(Context context, String str) {
        super(context, str);
        this.f3906c = new a();
        this.f3907d = 0L;
        this.f3908e = new AudioDetector.DetectorResult();
        this.f3909f = new VAD.VadData();
        this.f3910g = new byte[32768];
        this.f3911h = new byte[32784];
        this.f3912i = true;
        this.f3913j = 2;
        this.f3914k = -1L;
        this.f3915l = 0L;
        DebugLog.LogD("AudioDetector constructor enter, context: " + context + ", param: " + str);
        this.f3906c.r(str);
        try {
            this.f3907d = VAD.Initialize(this.f3906c.a("sample_rate", 16000));
            DebugLog.LogD("VAD Initialize ret: " + this.f3907d);
        } catch (Throwable th) {
            DebugLog.LogE("AudioDetector constructor exception");
            DebugLog.LogE(th);
        }
        this.f3909f.wavData = this.f3911h;
    }
}
