package p357u;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.iflytek.msc.VAD;
import java.util.HashMap;
import java.util.Map;
import m90.C6252a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C7358b extends AudioDetector {

    /* renamed from: m */
    public static final Map<String, Integer> f22901m;

    /* renamed from: n */
    public static final Map<String, Integer> f22902n;

    /* renamed from: c */
    public C6252a f22903c;

    /* renamed from: d */
    public long f22904d;

    /* renamed from: e */
    public AudioDetector.DetectorResult f22905e;

    /* renamed from: f */
    public VAD.VadData f22906f;

    /* renamed from: g */
    public byte[] f22907g;

    /* renamed from: h */
    public byte[] f22908h;

    /* renamed from: i */
    public boolean f22909i;

    /* renamed from: j */
    public int f22910j;

    /* renamed from: k */
    public long f22911k;

    /* renamed from: l */
    public long f22912l;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24549b(int i9) {
        if (i9 != 0) {
            switch (i9) {
                case 5:
                    this.f22905e.sub = 1;
                    break;
                case 6:
                    this.f22905e.sub = 2;
                    break;
                case 7:
                    this.f22905e.sub = 3;
                    break;
                case 8:
                    this.f22905e.status = 2;
                    break;
                case 9:
                    AudioDetector.DetectorResult detectorResult = this.f22905e;
                    detectorResult.sub = 3;
                    detectorResult.status = 2;
                    break;
                case 10:
                    this.f22905e.status = 3;
                    break;
                case 11:
                    this.f22905e.error = 0;
                    break;
                default:
                    this.f22905e.error = i9;
                    break;
            }
        }
        if (this.f22909i) {
            AudioDetector.DetectorResult detectorResult2 = this.f22905e;
            if (detectorResult2.sub != 0) {
                this.f22909i = false;
                if (detectorResult2.status == 0) {
                    detectorResult2.status = 1;
                }
            }
        }
        if (this.f22905e.status == 0 && m24550c()) {
            this.f22905e.status = 4;
        }
    }

    static {
        HashMap map = new HashMap();
        f22901m = map;
        HashMap map2 = new HashMap();
        f22902n = map2;
        map.put("vad_bos", 0);
        map.put("vad_eos", 1);
        map.put("sub_timeout", 3);
        map.put("early_start", 4);
        map2.put("vad_bos", 2000);
        map2.put("vad_eos", 700);
        map2.put("sub_timeout", 20000);
        map2.put("early_start", 1);
    }

    /* renamed from: c */
    private boolean m24550c() {
        long j9 = this.f22911k;
        return 0 < j9 && j9 <= this.f22912l;
    }

    /* renamed from: d */
    private void m24551d() {
        AudioDetector.DetectorResult detectorResult = this.f22905e;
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
        VAD.VadData vadData = this.f22906f;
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
        vadData.wavData = this.f22908h;
        vadData.wavDataSize = 0;
    }

    /* renamed from: e */
    private void m24552e() {
        AudioDetector.DetectorResult detectorResult = this.f22905e;
        VAD.VadData vadData = this.f22906f;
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
        boolean z9;
        DebugLog.LogD("destroy enter");
        synchronized (AudioDetector.b) {
            try {
                long j9 = this.f22904d;
                if (0 != j9) {
                    try {
                        VAD.Uninitialize(j9);
                        DebugLog.LogD("VAD Uninitialize");
                        this.f22904d = 0L;
                        z9 = true;
                    } catch (Throwable th) {
                        DebugLog.LogE("destroy exception");
                        DebugLog.LogE(th);
                        z9 = false;
                    }
                } else {
                    z9 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioDetector.a = null;
        DebugLog.LogD("destroy leave");
        return z9;
    }

    public AudioDetector.DetectorResult detect(byte[] bArr, int i9, int i10, boolean z9) {
        synchronized (AudioDetector.b) {
            try {
                DebugLog.LogI("detect enter, buffer: " + bArr + ", offset: " + i9 + ", length: " + i10 + ", isLast: " + z9);
                try {
                    m24551d();
                    long j9 = this.f22904d;
                    if (0 == j9) {
                        DebugLog.LogE("detect error: handle is invalid!");
                        this.f22905e.error = 21003;
                    } else if (bArr != null && i10 > 0 && 32768 >= i10 && i9 >= 0 && bArr.length - i9 >= i10) {
                        System.arraycopy(bArr, i9, this.f22907g, 0, i10);
                        DebugLog.LogI("buffer length: " + i10);
                        int iCalcVolumLevel = VAD.CalcVolumLevel(this.f22904d, this.f22907g, i10, this.f22906f);
                        DebugLog.LogI("VAD CalcVolumLevel ret: " + iCalcVolumLevel);
                        this.f22905e.error = iCalcVolumLevel;
                        if (iCalcVolumLevel == 0) {
                            int iAppendData = VAD.AppendData(this.f22904d, this.f22907g, i10);
                            DebugLog.LogI("VAD AppendData ret: " + iAppendData);
                            if (!this.f22909i) {
                                this.f22912l += i10;
                            }
                            m24549b(iAppendData);
                            if (this.f22905e.error == 0) {
                                int iFetchData = VAD.FetchData(this.f22904d, this.f22906f);
                                DebugLog.LogI("VAD FetchData ret: " + iFetchData);
                                m24549b(iFetchData);
                                AudioDetector.DetectorResult detectorResult = this.f22905e;
                                if (detectorResult.error == 0) {
                                    int i11 = detectorResult.status;
                                    if (2 == i11 || 3 == i11 || z9) {
                                        int iEndAudioData = VAD.EndAudioData(this.f22904d);
                                        DebugLog.LogD("VAD EndAudioData ret: " + iEndAudioData);
                                        m24549b(iEndAudioData);
                                        if (this.f22905e.error == 0) {
                                            int iGetLastSpeechPos = VAD.GetLastSpeechPos(this.f22904d, this.f22906f);
                                            DebugLog.LogD("VAD GetLastSpeechPos ret: " + iGetLastSpeechPos);
                                            this.f22905e.error = iGetLastSpeechPos;
                                        }
                                    }
                                    if (this.f22905e.error == 0) {
                                        m24552e();
                                    }
                                }
                            }
                        }
                    } else if (z9) {
                        int iEndAudioData2 = VAD.EndAudioData(j9);
                        DebugLog.LogD("VAD EndAudioData ret: " + iEndAudioData2);
                        m24549b(iEndAudioData2);
                        AudioDetector.DetectorResult detectorResult2 = this.f22905e;
                        if (detectorResult2.error == 0) {
                            detectorResult2.error = VAD.GetLastSpeechPos(this.f22904d, this.f22906f);
                            DebugLog.LogD("VAD GetLastSpeechPos ret: " + this.f22905e.error);
                            if (this.f22905e.error == 0) {
                                m24552e();
                            }
                        }
                    } else {
                        this.f22905e.error = 20012;
                    }
                } catch (UnsatisfiedLinkError e10) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(e10);
                    m24551d();
                    this.f22905e.error = 20021;
                } catch (Throwable th) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(th);
                    m24551d();
                    this.f22905e.error = 20999;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("detect leave");
        return this.f22905e;
    }

    public void reset() {
        DebugLog.LogD("reset enter");
        synchronized (AudioDetector.b) {
            try {
                long j9 = this.f22904d;
                if (0 != j9) {
                    try {
                        VAD.Reset(j9);
                        DebugLog.LogD("VAD Reset");
                        this.f22909i = true;
                        this.f22912l = 0L;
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
        long j9;
        DebugLog.LogD("setParameter enter, key: " + str + ", value: " + str2);
        synchronized (AudioDetector.b) {
            try {
            } finally {
                DebugLog.LogD("setParameter leave.");
            }
            if (!TextUtils.isEmpty(str)) {
                Map<String, Integer> map = f22901m;
                if (map.containsKey(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        this.f22903c.m20764u(str);
                    } else {
                        this.f22903c.m20758n(str, str2);
                    }
                    int iM20747a = this.f22903c.m20747a(str, f22902n.get(str).intValue());
                    int iIntValue = map.get(str).intValue();
                    DebugLog.LogD("VAD SetParameter key=" + iIntValue + ", value=" + iM20747a + ", ret: " + VAD.SetParam(this.f22904d, iIntValue, iM20747a));
                } else if ("speech_timeout".equalsIgnoreCase(str)) {
                    try {
                        j9 = Long.parseLong(str2);
                    } catch (NumberFormatException unused) {
                        j9 = -1;
                    }
                    DebugLog.LogD("SetParameter speech timeout value:" + j9);
                    if (0 < j9) {
                        this.f22911k = ((this.f22903c.m20747a("sample_rate", 16000) * this.f22910j) * j9) / 1000;
                        DebugLog.LogD("SetParameter BytesOfSpeechTimeout: " + this.f22911k);
                    } else {
                        this.f22911k = -1L;
                    }
                } else {
                    int i9 = Integer.parseInt(str);
                    int i10 = Integer.parseInt(str2);
                    DebugLog.LogD("VAD SetParameter key=" + i9 + ", value=" + i10 + ", ret: " + VAD.SetParam(this.f22904d, i9, i10));
                }
            }
        }
        DebugLog.LogD("setParameter leave.");
    }

    public C7358b(Context context, String str) {
        super(context, str);
        this.f22903c = new C6252a();
        this.f22904d = 0L;
        this.f22905e = new AudioDetector.DetectorResult();
        this.f22906f = new VAD.VadData();
        this.f22907g = new byte[32768];
        this.f22908h = new byte[32784];
        this.f22909i = true;
        this.f22910j = 2;
        this.f22911k = -1L;
        this.f22912l = 0L;
        DebugLog.LogD("AudioDetector constructor enter, context: " + context + ", param: " + str);
        this.f22903c.m20761r(str);
        try {
            this.f22904d = VAD.Initialize(this.f22903c.m20747a("sample_rate", 16000));
            DebugLog.LogD("VAD Initialize ret: " + this.f22904d);
        } catch (Throwable th) {
            DebugLog.LogE("AudioDetector constructor exception");
            DebugLog.LogE(th);
        }
        this.f22906f.wavData = this.f22908h;
    }
}
