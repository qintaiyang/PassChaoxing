package p058u;

import android.content.Context;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.iflytek.msc.MetaVAD;
import java.util.HashMap;
import java.util.Map;
import m90.a;
import z102z.g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2907a extends AudioDetector {

    /* renamed from: n */
    public static final Map<String, String> f3891n;

    /* renamed from: o */
    public static final Map<String, String> f3892o;

    /* renamed from: c */
    public a f3893c;

    /* renamed from: d */
    public final AudioDetector.DetectorResult f3894d;

    /* renamed from: e */
    public MetaVAD.Instance f3895e;

    /* renamed from: f */
    public String f3896f;

    /* renamed from: g */
    public boolean f3897g;

    /* renamed from: h */
    public boolean f3898h;

    /* renamed from: i */
    public int f3899i;

    /* renamed from: j */
    public int f3900j;

    /* renamed from: k */
    public int f3901k;

    /* renamed from: l */
    public long f3902l;

    /* renamed from: m */
    public long f3903m;

    /* renamed from: b */
    public final void m4234b(int i2) {
        switch (i2) {
            case 0:
            case 6:
                this.f3894d.error = 0;
                this.f3895e.seg = 0;
                break;
            case 1:
            case 2:
                this.f3894d.sub = 1;
                break;
            case 3:
                this.f3894d.sub = 2;
                break;
            case 4:
                this.f3894d.status = this.f3897g ? 2 : 3;
                break;
            case 5:
                this.f3894d.sub = 3;
                break;
            default:
                this.f3894d.error = i2;
                break;
        }
        if (!this.f3897g) {
            AudioDetector.DetectorResult detectorResult = this.f3894d;
            if (detectorResult.sub != 0) {
                this.f3897g = true;
                if (detectorResult.status == 0) {
                    detectorResult.status = 1;
                }
            }
        }
        if (this.f3894d.status == 0 && m4235c()) {
            this.f3894d.status = 4;
        }
    }

    static {
        HashMap map = new HashMap();
        f3891n = map;
        HashMap map2 = new HashMap();
        f3892o = map2;
        map.put("vad_bos", "vad_starttimeout");
        map.put("vad_eos", "vad_endtimeout");
        map.put("threshold", "vad_threshold");
        map2.put("vad_bos", String.valueOf(2000));
        map2.put("vad_eos", String.valueOf(TypedValues.TransitionType.TYPE_DURATION));
        map2.put("threshold", String.valueOf(0.6f));
    }

    /* renamed from: c */
    public final boolean m4235c() {
        long j2 = this.f3902l;
        return 0 < j2 && j2 <= this.f3903m;
    }

    /* renamed from: d */
    public final void m4236d() {
        AudioDetector.DetectorResult detectorResult = this.f3894d;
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
        AudioDetector.DetectorResult detectorResult2 = this.f3894d;
        detectorResult2.voice = false;
        detectorResult2.volume = 0;
        detectorResult2.confidence = 1.0f;
        MetaVAD.Instance instance = this.f3895e;
        if (instance != null) {
            instance.a();
        }
        this.f3899i = 0;
    }

    public boolean destroy() {
        boolean z;
        int iVADUninitialize;
        DebugLog.LogD("destroy enter");
        synchronized (AudioDetector.b) {
            z = false;
            try {
                MetaVAD.Instance instance = this.f3895e;
                boolean z2 = true;
                if (instance != null) {
                    if (0 != instance.handle) {
                        DebugLog.LogD("destroy MetaVAD.VADDestroySession begin");
                        iVADUninitialize = MetaVAD.VADDestroySession(this.f3895e);
                        DebugLog.LogD("destroy MetaVAD.VADDestroySession ret=" + iVADUninitialize);
                    } else {
                        iVADUninitialize = 0;
                    }
                    if (iVADUninitialize == 0) {
                        this.f3895e.handle = 0L;
                        DebugLog.LogD("destroy MetaVAD.VADDelResource begin");
                        DebugLog.LogD("destroy MetaVAD.VADDelResource ret=" + MetaVAD.VADDelResource(this.f3895e.rate));
                        DebugLog.LogD("destroy MetaVAD.VADUninitialize begin");
                        iVADUninitialize = MetaVAD.VADUninitialize();
                        DebugLog.LogD("destroy MetaVAD.VADUninitialize ret=" + iVADUninitialize);
                    }
                    if (iVADUninitialize != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        this.f3895e = null;
                        AudioDetector.a = null;
                    }
                    z = z2;
                } else {
                    z = true;
                }
            } finally {
                DebugLog.LogD("destroy leave: " + z);
                return z;
            }
        }
        DebugLog.LogD("destroy leave: " + z);
        return z;
    }

    public AudioDetector.DetectorResult detect(byte[] bArr, int i2, int i3, boolean z) {
        DebugLog.LogI("detect enter, buffer: " + bArr + ", offset: " + i2 + ", length: " + i3 + ", isLast: " + z);
        synchronized (AudioDetector.b) {
            try {
                try {
                    try {
                        m4236d();
                        MetaVAD.Instance instance = this.f3895e;
                        if (instance == null || 0 == instance.handle) {
                            DebugLog.LogE("detect error: vad instance null, or handle is invalid!");
                            this.f3894d.error = 21003;
                        } else if (bArr != null && i3 > 0 && 32768 >= i3 && i2 >= 0 && bArr.length - i2 >= i3) {
                            DebugLog.LogI("detect buffer length: " + i3);
                        } else if (!z) {
                            this.f3894d.error = 20012;
                        }
                        if (this.f3894d.error == 0) {
                            int iVADAppendPCM = MetaVAD.VADAppendPCM(this.f3895e, bArr, i2, i3, z ? 1 : 0);
                            DebugLog.LogI("MetaVAD VADAppendPCM ret: " + iVADAppendPCM);
                            if (this.f3897g) {
                                this.f3903m += i3;
                            }
                            m4234b(iVADAppendPCM);
                            if (this.f3894d.error == 0) {
                                int iVADGetSeg = 5;
                                while (5 == iVADGetSeg) {
                                    iVADGetSeg = MetaVAD.VADGetSeg(this.f3895e);
                                    DebugLog.LogI("MetaVAD VADGetSeg ret: " + iVADGetSeg + ", seg status: " + this.f3895e.seg + ", seg begin: " + this.f3895e.begin + ", seg end: " + this.f3895e.end);
                                    m4234b(iVADGetSeg);
                                    if (this.f3894d.error == 0) {
                                        m4237e();
                                        AudioDetector.DetectorResult detectorResult = this.f3894d;
                                        detectorResult.buffer = bArr;
                                        detectorResult.length = i3;
                                        detectorResult.offset = i2;
                                    }
                                    if (3 == this.f3895e.seg || this.f3894d.error != 0) {
                                        DebugLog.LogD("detect get last seg or error.");
                                        break;
                                    }
                                }
                            }
                        }
                    } finally {
                        DebugLog.LogI("detect leave");
                        return this.f3894d;
                    }
                } catch (UnsatisfiedLinkError e2) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(e2);
                    m4236d();
                    this.f3894d.error = 20021;
                }
            } catch (Throwable th) {
            }
        }
        DebugLog.LogI("detect leave");
        return this.f3894d;
    }

    /* renamed from: e */
    public final void m4237e() {
        MetaVAD.Instance instance = this.f3895e;
        if (instance.seg != 0) {
            Integer num = (Integer) this.f3894d.subs.put(Integer.valueOf(instance.begin), Integer.valueOf(this.f3895e.end));
            if (num != null) {
                DebugLog.LogE("update result error: repeat sub begin: " + num);
                int i2 = this.f3899i + 1;
                this.f3899i = i2;
                if (10 <= i2) {
                    this.f3894d.error = 10100;
                    DebugLog.LogE("update result error: repeat sub reach max count.");
                }
            }
            AudioDetector.DetectorResult detectorResult = this.f3894d;
            detectorResult.sub = 3;
            MetaVAD.Instance instance2 = this.f3895e;
            int i3 = instance2.seg;
            if (1 == i3 || (this.f3898h && 3 == i3)) {
                int i4 = instance2.begin;
                detectorResult.start = i4;
                this.f3900j = i4;
            }
            if (3 == i3) {
                detectorResult.end = instance2.end;
                detectorResult.start = this.f3900j;
                detectorResult.confidence = MetaVAD.VADGetSentConfidence(instance2);
            }
            this.f3898h = false;
        }
        AudioDetector.DetectorResult detectorResult2 = this.f3894d;
        detectorResult2.quality = 0;
        detectorResult2.voice = false;
        detectorResult2.volume = this.f3895e.volume * 4;
    }

    public void reset() {
        DebugLog.LogD("reset enter");
        synchronized (AudioDetector.b) {
            try {
                MetaVAD.Instance instance = this.f3895e;
                if (instance == null || 0 == instance.handle) {
                    DebugLog.LogE("setParameter error: vad instance is null, or invalid handle.");
                } else {
                    try {
                        DebugLog.LogD("reset MetaVAD.VADResetSession begin");
                        DebugLog.LogD("reset MetaVAD.VADResetSession return " + MetaVAD.VADResetSession(this.f3895e));
                        this.f3895e.a();
                        this.f3898h = true;
                        this.f3897g = false;
                        this.f3903m = 0L;
                        this.f3900j = 0;
                    } catch (Throwable th) {
                        DebugLog.LogE("reset exception:");
                        DebugLog.LogE(th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("reset leave");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:9:0x002d, B:11:0x0036, B:14:0x0056, B:16:0x005c, B:18:0x0064, B:20:0x006a, B:22:0x0075, B:21:0x0070, B:23:0x00c4, B:25:0x00ca, B:28:0x00d5, B:32:0x00df, B:34:0x00f8, B:35:0x0120, B:31:0x00db, B:36:0x0123), top: B:47:0x002d, outer: #1, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setParameter(String str, String str2) {
        long j2;
        DebugLog.LogD("setParameter enter, key: " + str + ", value: " + str2);
        synchronized (AudioDetector.b) {
            try {
                MetaVAD.Instance instance = this.f3895e;
                if (instance == null || 0 == instance.handle) {
                    DebugLog.LogE("setParameter error: vad instance is null, or invalid handle.");
                } else {
                    try {
                        if ("reset_sentence".equalsIgnoreCase(str)) {
                            DebugLog.LogD("VAD VADResetSentence ret: " + MetaVAD.VADResetSentence(this.f3895e));
                        } else if (!TextUtils.isEmpty(str)) {
                            Map<String, String> map = f3891n;
                            if (map.containsKey(str)) {
                                if (TextUtils.isEmpty(str2)) {
                                    this.f3893c.u(str);
                                } else {
                                    this.f3893c.n(str, str2);
                                }
                                String strD = this.f3893c.d(str, f3892o.get(str));
                                String str3 = map.get(str);
                                DebugLog.LogD("VAD SetParameter key=" + str3 + ", value=" + strD + ", ret: " + MetaVAD.VADSetParam(this.f3895e, g.f(str3, this.f3896f), g.f(strD, this.f3896f)));
                            } else if (!TextUtils.isEmpty(str)) {
                                if ("speech_timeout".equalsIgnoreCase(str)) {
                                    try {
                                        j2 = Long.parseLong(str2);
                                    } catch (NumberFormatException e2) {
                                        DebugLog.LogE(e2);
                                        j2 = -1;
                                    }
                                    DebugLog.LogD("SetParameter speech timeout value:" + j2);
                                    if (0 < j2) {
                                        this.f3902l = ((this.f3895e.rate * this.f3901k) * j2) / 1000;
                                        DebugLog.LogD("SetParameter BytesOfSpeechTimeout: " + this.f3902l);
                                    } else {
                                        this.f3902l = -1L;
                                    }
                                } else {
                                    DebugLog.LogD("VAD SetParameter name=" + str + ", value=" + str2 + ", ret: " + MetaVAD.VADSetParam(this.f3895e, g.f(str, this.f3896f), g.f(str2, this.f3896f)));
                                }
                            }
                        }
                    } catch (Throwable th) {
                        DebugLog.LogE("setParameter exception");
                        DebugLog.LogE(th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("setParameter leave.");
    }

    public C2907a(Context context, String str) {
        byte[] bArrF;
        super(context, str);
        this.f3893c = new a();
        this.f3894d = new AudioDetector.DetectorResult();
        this.f3895e = new MetaVAD.Instance();
        this.f3896f = "gb2312";
        this.f3897g = false;
        this.f3898h = true;
        this.f3899i = 0;
        this.f3900j = 0;
        this.f3901k = 2;
        this.f3902l = -1L;
        this.f3903m = 0L;
        DebugLog.LogD("Meta VAD AudioDetector constructor enter, context: " + context + ", param: " + str);
        this.f3893c.r(str);
        try {
            this.f3896f = this.f3893c.d("text_encoding", this.f3896f);
            String strC = this.f3893c.c("extra");
            if (strC != null) {
                bArrF = g.f(strC, this.f3896f);
            } else {
                bArrF = null;
            }
            DebugLog.LogD("MetaVAD.VADInitialize begin.");
            int iVADInitialize = MetaVAD.VADInitialize(bArrF);
            if (iVADInitialize == 0) {
                this.f3895e.rate = this.f3893c.a("sample_rate", 16000);
                String strC2 = this.f3893c.c("vad_res_path");
                byte[] bArrF2 = strC2 != null ? g.f(strC2, this.f3896f) : null;
                DebugLog.LogD("MetaVAD.VADLoadResource begin.");
                iVADInitialize = MetaVAD.VADLoadResource(this.f3895e.rate, bArrF2);
                if (iVADInitialize == 0) {
                    DebugLog.LogD("MetaVAD.VADCreateSession begin.");
                    iVADInitialize = MetaVAD.VADCreateSession(this.f3895e);
                }
            }
            if (iVADInitialize != 0) {
                DebugLog.LogE("MetaVAD Native error " + iVADInitialize);
            }
        } catch (Throwable th) {
            DebugLog.LogE("Meta VAD AudioDetector constructor exception:");
            DebugLog.LogE(th);
        }
        DebugLog.LogD("Meta VAD AudioDetector constructor leave");
    }
}
