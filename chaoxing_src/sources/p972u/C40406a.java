package p972u;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.iflytek.msc.MetaVAD;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.HashMap;
import java.util.Map;
import m90.C37700a;
import z102z.C41834g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C40406a extends AudioDetector {

    /* renamed from: n */
    public static final Map<String, String> f147302n;

    /* renamed from: o */
    public static final Map<String, String> f147303o;

    /* renamed from: c */
    public C37700a f147304c;

    /* renamed from: d */
    public final AudioDetector.DetectorResult f147305d;

    /* renamed from: e */
    public MetaVAD.Instance f147306e;

    /* renamed from: f */
    public String f147307f;

    /* renamed from: g */
    public boolean f147308g;

    /* renamed from: h */
    public boolean f147309h;

    /* renamed from: i */
    public int f147310i;

    /* renamed from: j */
    public int f147311j;

    /* renamed from: k */
    public int f147312k;

    /* renamed from: l */
    public long f147313l;

    /* renamed from: m */
    public long f147314m;

    /* renamed from: b */
    public final void m164233b(int i11) {
        switch (i11) {
            case 0:
            case 6:
                this.f147305d.error = 0;
                this.f147306e.seg = 0;
                break;
            case 1:
            case 2:
                this.f147305d.sub = 1;
                break;
            case 3:
                this.f147305d.sub = 2;
                break;
            case 4:
                this.f147305d.status = this.f147308g ? 2 : 3;
                break;
            case 5:
                this.f147305d.sub = 3;
                break;
            default:
                this.f147305d.error = i11;
                break;
        }
        if (!this.f147308g) {
            AudioDetector.DetectorResult detectorResult = this.f147305d;
            if (detectorResult.sub != 0) {
                this.f147308g = true;
                if (detectorResult.status == 0) {
                    detectorResult.status = 1;
                }
            }
        }
        if (this.f147305d.status == 0 && m164234c()) {
            this.f147305d.status = 4;
        }
    }

    static {
        HashMap map = new HashMap();
        f147302n = map;
        HashMap map2 = new HashMap();
        f147303o = map2;
        map.put(SpeechConstant.VAD_BOS, "vad_starttimeout");
        map.put(SpeechConstant.VAD_EOS, "vad_endtimeout");
        map.put(AudioDetector.THRESHOLD, "vad_threshold");
        map2.put(SpeechConstant.VAD_BOS, String.valueOf(2000));
        map2.put(SpeechConstant.VAD_EOS, String.valueOf(700));
        map2.put(AudioDetector.THRESHOLD, String.valueOf(0.6f));
    }

    /* renamed from: c */
    public final boolean m164234c() {
        long j11 = this.f147313l;
        return 0 < j11 && j11 <= this.f147314m;
    }

    /* renamed from: d */
    public final void m164235d() {
        AudioDetector.DetectorResult detectorResult = this.f147305d;
        detectorResult.buffer = null;
        detectorResult.end = 0;
        detectorResult.error = 0;
        detectorResult.length = 0;
        detectorResult.offset = 0;
        detectorResult.quality = 0;
        detectorResult.start = 0;
        detectorResult.status = 0;
        detectorResult.sub = 0;
        detectorResult.subs.clear();
        AudioDetector.DetectorResult detectorResult2 = this.f147305d;
        detectorResult2.voice = false;
        detectorResult2.volume = 0;
        detectorResult2.confidence = 1.0f;
        MetaVAD.Instance instance = this.f147306e;
        if (instance != null) {
            instance.m113353a();
        }
        this.f147310i = 0;
    }

    @Override // com.iflytek.cloud.util.AudioDetector
    public boolean destroy() {
        boolean z11;
        int iVADUninitialize;
        DebugLog.LogD("destroy enter");
        synchronized (AudioDetector.f106085b) {
            z11 = false;
            try {
                MetaVAD.Instance instance = this.f147306e;
                boolean z12 = true;
                if (instance != null) {
                    if (0 != instance.handle) {
                        DebugLog.LogD("destroy MetaVAD.VADDestroySession begin");
                        iVADUninitialize = MetaVAD.VADDestroySession(this.f147306e);
                        DebugLog.LogD("destroy MetaVAD.VADDestroySession ret=" + iVADUninitialize);
                    } else {
                        iVADUninitialize = 0;
                    }
                    if (iVADUninitialize == 0) {
                        this.f147306e.handle = 0L;
                        DebugLog.LogD("destroy MetaVAD.VADDelResource begin");
                        DebugLog.LogD("destroy MetaVAD.VADDelResource ret=" + MetaVAD.VADDelResource(this.f147306e.rate));
                        DebugLog.LogD("destroy MetaVAD.VADUninitialize begin");
                        iVADUninitialize = MetaVAD.VADUninitialize();
                        DebugLog.LogD("destroy MetaVAD.VADUninitialize ret=" + iVADUninitialize);
                    }
                    if (iVADUninitialize != 0) {
                        z12 = false;
                    }
                    if (z12) {
                        this.f147306e = null;
                        AudioDetector.f106084a = null;
                    }
                    z11 = z12;
                } else {
                    z11 = true;
                }
            } finally {
                DebugLog.LogD("destroy leave: " + z11);
                return z11;
            }
        }
        DebugLog.LogD("destroy leave: " + z11);
        return z11;
    }

    @Override // com.iflytek.cloud.util.AudioDetector
    public AudioDetector.DetectorResult detect(byte[] bArr, int i11, int i12, boolean z11) {
        DebugLog.LogI("detect enter, buffer: " + bArr + ", offset: " + i11 + ", length: " + i12 + ", isLast: " + z11);
        synchronized (AudioDetector.f106085b) {
            try {
                try {
                    try {
                        m164235d();
                        MetaVAD.Instance instance = this.f147306e;
                        if (instance == null || 0 == instance.handle) {
                            DebugLog.LogE("detect error: vad instance null, or handle is invalid!");
                            this.f147305d.error = 21003;
                        } else if (bArr != null && i12 > 0 && 32768 >= i12 && i11 >= 0 && bArr.length - i11 >= i12) {
                            DebugLog.LogI("detect buffer length: " + i12);
                        } else if (!z11) {
                            this.f147305d.error = ErrorCode.ERROR_INVALID_PARAM;
                        }
                        if (this.f147305d.error == 0) {
                            int iVADAppendPCM = MetaVAD.VADAppendPCM(this.f147306e, bArr, i11, i12, z11 ? 1 : 0);
                            DebugLog.LogI("MetaVAD VADAppendPCM ret: " + iVADAppendPCM);
                            if (this.f147308g) {
                                this.f147314m += i12;
                            }
                            m164233b(iVADAppendPCM);
                            if (this.f147305d.error == 0) {
                                int iVADGetSeg = 5;
                                while (5 == iVADGetSeg) {
                                    iVADGetSeg = MetaVAD.VADGetSeg(this.f147306e);
                                    DebugLog.LogI("MetaVAD VADGetSeg ret: " + iVADGetSeg + ", seg status: " + this.f147306e.seg + ", seg begin: " + this.f147306e.begin + ", seg end: " + this.f147306e.end);
                                    m164233b(iVADGetSeg);
                                    if (this.f147305d.error == 0) {
                                        m164236e();
                                        AudioDetector.DetectorResult detectorResult = this.f147305d;
                                        detectorResult.buffer = bArr;
                                        detectorResult.length = i12;
                                        detectorResult.offset = i11;
                                    }
                                    if (3 == this.f147306e.seg || this.f147305d.error != 0) {
                                        DebugLog.LogD("detect get last seg or error.");
                                        break;
                                    }
                                }
                            }
                        }
                    } finally {
                        DebugLog.LogI("detect leave");
                        return this.f147305d;
                    }
                } catch (UnsatisfiedLinkError e11) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(e11);
                    m164235d();
                    this.f147305d.error = ErrorCode.ERROR_UNSATISFIED_LINK;
                }
            } catch (Throwable th2) {
            }
        }
        DebugLog.LogI("detect leave");
        return this.f147305d;
    }

    /* renamed from: e */
    public final void m164236e() {
        MetaVAD.Instance instance = this.f147306e;
        if (instance.seg != 0) {
            Integer numPut = this.f147305d.subs.put(Integer.valueOf(instance.begin), Integer.valueOf(this.f147306e.end));
            if (numPut != null) {
                DebugLog.LogE("update result error: repeat sub begin: " + numPut);
                int i11 = this.f147310i + 1;
                this.f147310i = i11;
                if (10 <= i11) {
                    this.f147305d.error = 10100;
                    DebugLog.LogE("update result error: repeat sub reach max count.");
                }
            }
            AudioDetector.DetectorResult detectorResult = this.f147305d;
            detectorResult.sub = 3;
            MetaVAD.Instance instance2 = this.f147306e;
            int i12 = instance2.seg;
            if (1 == i12 || (this.f147309h && 3 == i12)) {
                int i13 = instance2.begin;
                detectorResult.start = i13;
                this.f147311j = i13;
            }
            if (3 == i12) {
                detectorResult.end = instance2.end;
                detectorResult.start = this.f147311j;
                detectorResult.confidence = MetaVAD.VADGetSentConfidence(instance2);
            }
            this.f147309h = false;
        }
        AudioDetector.DetectorResult detectorResult2 = this.f147305d;
        detectorResult2.quality = 0;
        detectorResult2.voice = false;
        detectorResult2.volume = this.f147306e.volume * 4;
    }

    @Override // com.iflytek.cloud.util.AudioDetector
    public void reset() {
        DebugLog.LogD("reset enter");
        synchronized (AudioDetector.f106085b) {
            try {
                MetaVAD.Instance instance = this.f147306e;
                if (instance == null || 0 == instance.handle) {
                    DebugLog.LogE("setParameter error: vad instance is null, or invalid handle.");
                } else {
                    try {
                        DebugLog.LogD("reset MetaVAD.VADResetSession begin");
                        DebugLog.LogD("reset MetaVAD.VADResetSession return " + MetaVAD.VADResetSession(this.f147306e));
                        this.f147306e.m113353a();
                        this.f147309h = true;
                        this.f147308g = false;
                        this.f147314m = 0L;
                        this.f147311j = 0;
                    } catch (Throwable th2) {
                        DebugLog.LogE("reset exception:");
                        DebugLog.LogE(th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        DebugLog.LogD("reset leave");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:9:0x002d, B:11:0x0036, B:14:0x0056, B:16:0x005c, B:18:0x0064, B:20:0x006a, B:22:0x0075, B:21:0x0070, B:23:0x00c4, B:25:0x00ca, B:28:0x00d5, B:32:0x00df, B:34:0x00f8, B:35:0x0120, B:31:0x00db, B:36:0x0123), top: B:47:0x002d, outer: #1, inners: #2 }] */
    @Override // com.iflytek.cloud.util.AudioDetector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setParameter(String str, String str2) {
        long j11;
        DebugLog.LogD("setParameter enter, key: " + str + ", value: " + str2);
        synchronized (AudioDetector.f106085b) {
            try {
                MetaVAD.Instance instance = this.f147306e;
                if (instance == null || 0 == instance.handle) {
                    DebugLog.LogE("setParameter error: vad instance is null, or invalid handle.");
                } else {
                    try {
                        if (AudioDetector.RESET_SENTENCE.equalsIgnoreCase(str)) {
                            DebugLog.LogD("VAD VADResetSentence ret: " + MetaVAD.VADResetSentence(this.f147306e));
                        } else if (!TextUtils.isEmpty(str)) {
                            Map<String, String> map = f147302n;
                            if (map.containsKey(str)) {
                                if (TextUtils.isEmpty(str2)) {
                                    this.f147304c.m154855u(str);
                                } else {
                                    this.f147304c.m154849n(str, str2);
                                }
                                String strM154841d = this.f147304c.m154841d(str, f147303o.get(str));
                                String str3 = map.get(str);
                                DebugLog.LogD("VAD SetParameter key=" + str3 + ", value=" + strM154841d + ", ret: " + MetaVAD.VADSetParam(this.f147306e, C41834g.m169191f(str3, this.f147307f), C41834g.m169191f(strM154841d, this.f147307f)));
                            } else if (!TextUtils.isEmpty(str)) {
                                if (SpeechConstant.KEY_SPEECH_TIMEOUT.equalsIgnoreCase(str)) {
                                    try {
                                        j11 = Long.parseLong(str2);
                                    } catch (NumberFormatException e11) {
                                        DebugLog.LogE(e11);
                                        j11 = -1;
                                    }
                                    DebugLog.LogD("SetParameter speech timeout value:" + j11);
                                    if (0 < j11) {
                                        this.f147313l = ((this.f147306e.rate * this.f147312k) * j11) / 1000;
                                        DebugLog.LogD("SetParameter BytesOfSpeechTimeout: " + this.f147313l);
                                    } else {
                                        this.f147313l = -1L;
                                    }
                                } else {
                                    DebugLog.LogD("VAD SetParameter name=" + str + ", value=" + str2 + ", ret: " + MetaVAD.VADSetParam(this.f147306e, C41834g.m169191f(str, this.f147307f), C41834g.m169191f(str2, this.f147307f)));
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        DebugLog.LogE("setParameter exception");
                        DebugLog.LogE(th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        DebugLog.LogD("setParameter leave.");
    }

    public C40406a(Context context, String str) {
        byte[] bArrM169191f;
        super(context, str);
        this.f147304c = new C37700a();
        this.f147305d = new AudioDetector.DetectorResult();
        this.f147306e = new MetaVAD.Instance();
        this.f147307f = "gb2312";
        this.f147308g = false;
        this.f147309h = true;
        this.f147310i = 0;
        this.f147311j = 0;
        this.f147312k = 2;
        this.f147313l = -1L;
        this.f147314m = 0L;
        DebugLog.LogD("Meta VAD AudioDetector constructor enter, context: " + context + ", param: " + str);
        this.f147304c.m154852r(str);
        try {
            this.f147307f = this.f147304c.m154841d(SpeechConstant.TEXT_ENCODING, this.f147307f);
            String strM154840c = this.f147304c.m154840c(PushConstants.EXTRA);
            if (strM154840c != null) {
                bArrM169191f = C41834g.m169191f(strM154840c, this.f147307f);
            } else {
                bArrM169191f = null;
            }
            DebugLog.LogD("MetaVAD.VADInitialize begin.");
            int iVADInitialize = MetaVAD.VADInitialize(bArrM169191f);
            if (iVADInitialize == 0) {
                this.f147306e.rate = this.f147304c.m154838a("sample_rate", 16000);
                String strM154840c2 = this.f147304c.m154840c(AudioDetector.RES_PATH);
                byte[] bArrM169191f2 = strM154840c2 != null ? C41834g.m169191f(strM154840c2, this.f147307f) : null;
                DebugLog.LogD("MetaVAD.VADLoadResource begin.");
                iVADInitialize = MetaVAD.VADLoadResource(this.f147306e.rate, bArrM169191f2);
                if (iVADInitialize == 0) {
                    DebugLog.LogD("MetaVAD.VADCreateSession begin.");
                    iVADInitialize = MetaVAD.VADCreateSession(this.f147306e);
                }
            }
            if (iVADInitialize != 0) {
                DebugLog.LogE("MetaVAD Native error " + iVADInitialize);
            }
        } catch (Throwable th2) {
            DebugLog.LogE("Meta VAD AudioDetector constructor exception:");
            DebugLog.LogE(th2);
        }
        DebugLog.LogD("Meta VAD AudioDetector constructor leave");
    }
}
