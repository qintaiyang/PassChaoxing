package p972u;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.iflytek.msc.VAD;
import com.umeng.commonsdk.internal.C30901a;
import java.util.HashMap;
import java.util.Map;
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C40407b extends AudioDetector {

    /* renamed from: m */
    public static final Map<String, Integer> f147315m;

    /* renamed from: n */
    public static final Map<String, Integer> f147316n;

    /* renamed from: c */
    public C37700a f147317c;

    /* renamed from: d */
    public long f147318d;

    /* renamed from: e */
    public AudioDetector.DetectorResult f147319e;

    /* renamed from: f */
    public VAD.VadData f147320f;

    /* renamed from: g */
    public byte[] f147321g;

    /* renamed from: h */
    public byte[] f147322h;

    /* renamed from: i */
    public boolean f147323i;

    /* renamed from: j */
    public int f147324j;

    /* renamed from: k */
    public long f147325k;

    /* renamed from: l */
    public long f147326l;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m164237b(int i11) {
        if (i11 != 0) {
            switch (i11) {
                case 5:
                    this.f147319e.sub = 1;
                    break;
                case 6:
                    this.f147319e.sub = 2;
                    break;
                case 7:
                    this.f147319e.sub = 3;
                    break;
                case 8:
                    this.f147319e.status = 2;
                    break;
                case 9:
                    AudioDetector.DetectorResult detectorResult = this.f147319e;
                    detectorResult.sub = 3;
                    detectorResult.status = 2;
                    break;
                case 10:
                    this.f147319e.status = 3;
                    break;
                case 11:
                    this.f147319e.error = 0;
                    break;
                default:
                    this.f147319e.error = i11;
                    break;
            }
        }
        if (this.f147323i) {
            AudioDetector.DetectorResult detectorResult2 = this.f147319e;
            if (detectorResult2.sub != 0) {
                this.f147323i = false;
                if (detectorResult2.status == 0) {
                    detectorResult2.status = 1;
                }
            }
        }
        if (this.f147319e.status == 0 && m164238c()) {
            this.f147319e.status = 4;
        }
    }

    static {
        HashMap map = new HashMap();
        f147315m = map;
        HashMap map2 = new HashMap();
        f147316n = map2;
        map.put(SpeechConstant.VAD_BOS, 0);
        map.put(SpeechConstant.VAD_EOS, 1);
        map.put(AudioDetector.SUB_TIMEOUT, 3);
        map.put(AudioDetector.EARLY_START, 4);
        map2.put(SpeechConstant.VAD_BOS, 2000);
        map2.put(SpeechConstant.VAD_EOS, 700);
        map2.put(AudioDetector.SUB_TIMEOUT, 20000);
        map2.put(AudioDetector.EARLY_START, 1);
    }

    /* renamed from: c */
    private boolean m164238c() {
        long j11 = this.f147325k;
        return 0 < j11 && j11 <= this.f147326l;
    }

    /* renamed from: d */
    private void m164239d() {
        AudioDetector.DetectorResult detectorResult = this.f147319e;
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
        VAD.VadData vadData = this.f147320f;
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
        vadData.wavData = this.f147322h;
        vadData.wavDataSize = 0;
    }

    /* renamed from: e */
    private void m164240e() {
        AudioDetector.DetectorResult detectorResult = this.f147319e;
        VAD.VadData vadData = this.f147320f;
        detectorResult.buffer = vadData.wavData;
        detectorResult.end = vadData.endByte;
        detectorResult.length = vadData.wavDataSize;
        detectorResult.offset = 0;
        detectorResult.quality = vadData.audioQuality;
        detectorResult.start = vadData.startByte;
        detectorResult.voice = 1 == vadData.inSpeech;
        detectorResult.volume = vadData.volumeLevel;
    }

    @Override // com.iflytek.cloud.util.AudioDetector
    public boolean destroy() {
        boolean z11;
        DebugLog.LogD("destroy enter");
        synchronized (AudioDetector.f106085b) {
            try {
                long j11 = this.f147318d;
                if (0 != j11) {
                    try {
                        VAD.Uninitialize(j11);
                        DebugLog.LogD("VAD Uninitialize");
                        this.f147318d = 0L;
                        z11 = true;
                    } catch (Throwable th2) {
                        DebugLog.LogE("destroy exception");
                        DebugLog.LogE(th2);
                        z11 = false;
                    }
                } else {
                    z11 = true;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        AudioDetector.f106084a = null;
        DebugLog.LogD("destroy leave");
        return z11;
    }

    @Override // com.iflytek.cloud.util.AudioDetector
    public AudioDetector.DetectorResult detect(byte[] bArr, int i11, int i12, boolean z11) {
        synchronized (AudioDetector.f106085b) {
            try {
                DebugLog.LogI("detect enter, buffer: " + bArr + ", offset: " + i11 + ", length: " + i12 + ", isLast: " + z11);
                try {
                    m164239d();
                    long j11 = this.f147318d;
                    if (0 == j11) {
                        DebugLog.LogE("detect error: handle is invalid!");
                        this.f147319e.error = 21003;
                    } else if (bArr != null && i12 > 0 && 32768 >= i12 && i11 >= 0 && bArr.length - i11 >= i12) {
                        System.arraycopy(bArr, i11, this.f147321g, 0, i12);
                        DebugLog.LogI("buffer length: " + i12);
                        int iCalcVolumLevel = VAD.CalcVolumLevel(this.f147318d, this.f147321g, i12, this.f147320f);
                        DebugLog.LogI("VAD CalcVolumLevel ret: " + iCalcVolumLevel);
                        this.f147319e.error = iCalcVolumLevel;
                        if (iCalcVolumLevel == 0) {
                            int iAppendData = VAD.AppendData(this.f147318d, this.f147321g, i12);
                            DebugLog.LogI("VAD AppendData ret: " + iAppendData);
                            if (!this.f147323i) {
                                this.f147326l += i12;
                            }
                            m164237b(iAppendData);
                            if (this.f147319e.error == 0) {
                                int iFetchData = VAD.FetchData(this.f147318d, this.f147320f);
                                DebugLog.LogI("VAD FetchData ret: " + iFetchData);
                                m164237b(iFetchData);
                                AudioDetector.DetectorResult detectorResult = this.f147319e;
                                if (detectorResult.error == 0) {
                                    int i13 = detectorResult.status;
                                    if (2 == i13 || 3 == i13 || z11) {
                                        int iEndAudioData = VAD.EndAudioData(this.f147318d);
                                        DebugLog.LogD("VAD EndAudioData ret: " + iEndAudioData);
                                        m164237b(iEndAudioData);
                                        if (this.f147319e.error == 0) {
                                            int iGetLastSpeechPos = VAD.GetLastSpeechPos(this.f147318d, this.f147320f);
                                            DebugLog.LogD("VAD GetLastSpeechPos ret: " + iGetLastSpeechPos);
                                            this.f147319e.error = iGetLastSpeechPos;
                                        }
                                    }
                                    if (this.f147319e.error == 0) {
                                        m164240e();
                                    }
                                }
                            }
                        }
                    } else if (z11) {
                        int iEndAudioData2 = VAD.EndAudioData(j11);
                        DebugLog.LogD("VAD EndAudioData ret: " + iEndAudioData2);
                        m164237b(iEndAudioData2);
                        AudioDetector.DetectorResult detectorResult2 = this.f147319e;
                        if (detectorResult2.error == 0) {
                            detectorResult2.error = VAD.GetLastSpeechPos(this.f147318d, this.f147320f);
                            DebugLog.LogD("VAD GetLastSpeechPos ret: " + this.f147319e.error);
                            if (this.f147319e.error == 0) {
                                m164240e();
                            }
                        }
                    } else {
                        this.f147319e.error = ErrorCode.ERROR_INVALID_PARAM;
                    }
                } catch (UnsatisfiedLinkError e11) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(e11);
                    m164239d();
                    this.f147319e.error = ErrorCode.ERROR_UNSATISFIED_LINK;
                } catch (Throwable th2) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(th2);
                    m164239d();
                    this.f147319e.error = ErrorCode.ERROR_UNKNOWN;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        DebugLog.LogD("detect leave");
        return this.f147319e;
    }

    @Override // com.iflytek.cloud.util.AudioDetector
    public void reset() {
        DebugLog.LogD("reset enter");
        synchronized (AudioDetector.f106085b) {
            try {
                long j11 = this.f147318d;
                if (0 != j11) {
                    try {
                        VAD.Reset(j11);
                        DebugLog.LogD("VAD Reset");
                        this.f147323i = true;
                        this.f147326l = 0L;
                    } catch (Throwable th2) {
                        DebugLog.LogE("reset exception");
                        DebugLog.LogE(th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        DebugLog.LogD("reset leave");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008e A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:4:0x0021, B:6:0x0027, B:8:0x002f, B:10:0x0035, B:14:0x0043, B:13:0x003e, B:15:0x008e, B:18:0x0099, B:21:0x009f, B:23:0x00ba, B:24:0x00e9, B:25:0x00ec), top: B:34:0x0021, outer: #0 }] */
    @Override // com.iflytek.cloud.util.AudioDetector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setParameter(String str, String str2) {
        long j11;
        DebugLog.LogD("setParameter enter, key: " + str + ", value: " + str2);
        synchronized (AudioDetector.f106085b) {
            try {
            } finally {
                DebugLog.LogD("setParameter leave.");
            }
            if (!TextUtils.isEmpty(str)) {
                Map<String, Integer> map = f147315m;
                if (map.containsKey(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        this.f147317c.m154855u(str);
                    } else {
                        this.f147317c.m154849n(str, str2);
                    }
                    int iM154838a = this.f147317c.m154838a(str, f147316n.get(str).intValue());
                    int iIntValue = map.get(str).intValue();
                    DebugLog.LogD("VAD SetParameter key=" + iIntValue + ", value=" + iM154838a + ", ret: " + VAD.SetParam(this.f147318d, iIntValue, iM154838a));
                } else if (SpeechConstant.KEY_SPEECH_TIMEOUT.equalsIgnoreCase(str)) {
                    try {
                        j11 = Long.parseLong(str2);
                    } catch (NumberFormatException unused) {
                        j11 = -1;
                    }
                    DebugLog.LogD("SetParameter speech timeout value:" + j11);
                    if (0 < j11) {
                        this.f147325k = ((this.f147317c.m154838a("sample_rate", 16000) * this.f147324j) * j11) / 1000;
                        DebugLog.LogD("SetParameter BytesOfSpeechTimeout: " + this.f147325k);
                    } else {
                        this.f147325k = -1L;
                    }
                } else {
                    int i11 = Integer.parseInt(str);
                    int i12 = Integer.parseInt(str2);
                    DebugLog.LogD("VAD SetParameter key=" + i11 + ", value=" + i12 + ", ret: " + VAD.SetParam(this.f147318d, i11, i12));
                }
            }
        }
        DebugLog.LogD("setParameter leave.");
    }

    public C40407b(Context context, String str) {
        super(context, str);
        this.f147317c = new C37700a();
        this.f147318d = 0L;
        this.f147319e = new AudioDetector.DetectorResult();
        this.f147320f = new VAD.VadData();
        this.f147321g = new byte[32768];
        this.f147322h = new byte[C30901a.f119050s];
        this.f147323i = true;
        this.f147324j = 2;
        this.f147325k = -1L;
        this.f147326l = 0L;
        DebugLog.LogD("AudioDetector constructor enter, context: " + context + ", param: " + str);
        this.f147317c.m154852r(str);
        try {
            this.f147318d = VAD.Initialize(this.f147317c.m154838a("sample_rate", 16000));
            DebugLog.LogD("VAD Initialize ret: " + this.f147318d);
        } catch (Throwable th2) {
            DebugLog.LogE("AudioDetector constructor exception");
            DebugLog.LogE(th2);
        }
        this.f147320f.wavData = this.f147322h;
    }
}
