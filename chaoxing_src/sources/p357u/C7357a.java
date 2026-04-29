package p357u;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.iflytek.msc.MetaVAD;
import java.util.HashMap;
import java.util.Map;
import m90.C6252a;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import z102z.C7874g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C7357a extends AudioDetector {

    /* renamed from: n */
    public static final Map<String, String> f22888n;

    /* renamed from: o */
    public static final Map<String, String> f22889o;

    /* renamed from: c */
    public C6252a f22890c;

    /* renamed from: d */
    public final AudioDetector.DetectorResult f22891d;

    /* renamed from: e */
    public MetaVAD.Instance f22892e;

    /* renamed from: f */
    public String f22893f;

    /* renamed from: g */
    public boolean f22894g;

    /* renamed from: h */
    public boolean f22895h;

    /* renamed from: i */
    public int f22896i;

    /* renamed from: j */
    public int f22897j;

    /* renamed from: k */
    public int f22898k;

    /* renamed from: l */
    public long f22899l;

    /* renamed from: m */
    public long f22900m;

    /* renamed from: b */
    public final void m24545b(int i9) {
        switch (i9) {
            case 0:
            case 6:
                this.f22891d.error = 0;
                this.f22892e.seg = 0;
                break;
            case 1:
            case 2:
                this.f22891d.sub = 1;
                break;
            case 3:
                this.f22891d.sub = 2;
                break;
            case 4:
                this.f22891d.status = this.f22894g ? 2 : 3;
                break;
            case 5:
                this.f22891d.sub = 3;
                break;
            default:
                this.f22891d.error = i9;
                break;
        }
        if (!this.f22894g) {
            AudioDetector.DetectorResult detectorResult = this.f22891d;
            if (detectorResult.sub != 0) {
                this.f22894g = true;
                if (detectorResult.status == 0) {
                    detectorResult.status = 1;
                }
            }
        }
        if (this.f22891d.status == 0 && m24546c()) {
            this.f22891d.status = 4;
        }
    }

    static {
        HashMap map = new HashMap();
        f22888n = map;
        HashMap map2 = new HashMap();
        f22889o = map2;
        map.put("vad_bos", "vad_starttimeout");
        map.put("vad_eos", "vad_endtimeout");
        map.put("threshold", "vad_threshold");
        map2.put("vad_bos", String.valueOf(2000));
        map2.put("vad_eos", String.valueOf(700));
        map2.put("threshold", String.valueOf(0.6f));
    }

    /* renamed from: c */
    public final boolean m24546c() {
        long j9 = this.f22899l;
        return 0 < j9 && j9 <= this.f22900m;
    }

    /* renamed from: d */
    public final void m24547d() {
        AudioDetector.DetectorResult detectorResult = this.f22891d;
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
        AudioDetector.DetectorResult detectorResult2 = this.f22891d;
        detectorResult2.voice = false;
        detectorResult2.volume = 0;
        detectorResult2.confidence = 1.0f;
        MetaVAD.Instance instance = this.f22892e;
        if (instance != null) {
            instance.a();
        }
        this.f22896i = 0;
    }

    public boolean destroy() {
        boolean z9;
        int iVADUninitialize;
        DebugLog.LogD("destroy enter");
        synchronized (AudioDetector.b) {
            z9 = false;
            try {
                MetaVAD.Instance instance = this.f22892e;
                boolean z10 = true;
                if (instance != null) {
                    if (0 != instance.handle) {
                        DebugLog.LogD("destroy MetaVAD.VADDestroySession begin");
                        iVADUninitialize = MetaVAD.VADDestroySession(this.f22892e);
                        DebugLog.LogD("destroy MetaVAD.VADDestroySession ret=" + iVADUninitialize);
                    } else {
                        iVADUninitialize = 0;
                    }
                    if (iVADUninitialize == 0) {
                        this.f22892e.handle = 0L;
                        DebugLog.LogD("destroy MetaVAD.VADDelResource begin");
                        DebugLog.LogD("destroy MetaVAD.VADDelResource ret=" + MetaVAD.VADDelResource(this.f22892e.rate));
                        DebugLog.LogD("destroy MetaVAD.VADUninitialize begin");
                        iVADUninitialize = MetaVAD.VADUninitialize();
                        DebugLog.LogD("destroy MetaVAD.VADUninitialize ret=" + iVADUninitialize);
                    }
                    if (iVADUninitialize != 0) {
                        z10 = false;
                    }
                    if (z10) {
                        this.f22892e = null;
                        AudioDetector.a = null;
                    }
                    z9 = z10;
                } else {
                    z9 = true;
                }
            } finally {
                DebugLog.LogD("destroy leave: " + z9);
                return z9;
            }
        }
        DebugLog.LogD("destroy leave: " + z9);
        return z9;
    }

    public AudioDetector.DetectorResult detect(byte[] bArr, int i9, int i10, boolean z9) {
        DebugLog.LogI("detect enter, buffer: " + bArr + ", offset: " + i9 + ", length: " + i10 + ", isLast: " + z9);
        synchronized (AudioDetector.b) {
            try {
                try {
                    try {
                        m24547d();
                        MetaVAD.Instance instance = this.f22892e;
                        if (instance == null || 0 == instance.handle) {
                            DebugLog.LogE("detect error: vad instance null, or handle is invalid!");
                            this.f22891d.error = 21003;
                        } else if (bArr != null && i10 > 0 && 32768 >= i10 && i9 >= 0 && bArr.length - i9 >= i10) {
                            DebugLog.LogI("detect buffer length: " + i10);
                        } else if (!z9) {
                            this.f22891d.error = 20012;
                        }
                        if (this.f22891d.error == 0) {
                            int iVADAppendPCM = MetaVAD.VADAppendPCM(this.f22892e, bArr, i9, i10, z9 ? 1 : 0);
                            DebugLog.LogI("MetaVAD VADAppendPCM ret: " + iVADAppendPCM);
                            if (this.f22894g) {
                                this.f22900m += i10;
                            }
                            m24545b(iVADAppendPCM);
                            if (this.f22891d.error == 0) {
                                int iVADGetSeg = 5;
                                while (5 == iVADGetSeg) {
                                    iVADGetSeg = MetaVAD.VADGetSeg(this.f22892e);
                                    DebugLog.LogI("MetaVAD VADGetSeg ret: " + iVADGetSeg + ", seg status: " + this.f22892e.seg + ", seg begin: " + this.f22892e.begin + ", seg end: " + this.f22892e.end);
                                    m24545b(iVADGetSeg);
                                    if (this.f22891d.error == 0) {
                                        m24548e();
                                        AudioDetector.DetectorResult detectorResult = this.f22891d;
                                        detectorResult.buffer = bArr;
                                        detectorResult.length = i10;
                                        detectorResult.offset = i9;
                                    }
                                    if (3 == this.f22892e.seg || this.f22891d.error != 0) {
                                        DebugLog.LogD("detect get last seg or error.");
                                        break;
                                    }
                                }
                            }
                        }
                    } finally {
                        DebugLog.LogI("detect leave");
                        return this.f22891d;
                    }
                } catch (UnsatisfiedLinkError e10) {
                    DebugLog.LogE("detect exception");
                    DebugLog.LogE(e10);
                    m24547d();
                    this.f22891d.error = 20021;
                }
            } catch (Throwable th) {
            }
        }
        DebugLog.LogI("detect leave");
        return this.f22891d;
    }

    /* renamed from: e */
    public final void m24548e() {
        MetaVAD.Instance instance = this.f22892e;
        if (instance.seg != 0) {
            Integer num = (Integer) this.f22891d.subs.put(Integer.valueOf(instance.begin), Integer.valueOf(this.f22892e.end));
            if (num != null) {
                DebugLog.LogE("update result error: repeat sub begin: " + num);
                int i9 = this.f22896i + 1;
                this.f22896i = i9;
                if (10 <= i9) {
                    this.f22891d.error = IMediaPlayer.MEDIA_INFO_MEDIA_ACCURATE_SEEK_COMPLETE;
                    DebugLog.LogE("update result error: repeat sub reach max count.");
                }
            }
            AudioDetector.DetectorResult detectorResult = this.f22891d;
            detectorResult.sub = 3;
            MetaVAD.Instance instance2 = this.f22892e;
            int i10 = instance2.seg;
            if (1 == i10 || (this.f22895h && 3 == i10)) {
                int i11 = instance2.begin;
                detectorResult.start = i11;
                this.f22897j = i11;
            }
            if (3 == i10) {
                detectorResult.end = instance2.end;
                detectorResult.start = this.f22897j;
                detectorResult.confidence = MetaVAD.VADGetSentConfidence(instance2);
            }
            this.f22895h = false;
        }
        AudioDetector.DetectorResult detectorResult2 = this.f22891d;
        detectorResult2.quality = 0;
        detectorResult2.voice = false;
        detectorResult2.volume = this.f22892e.volume * 4;
    }

    public void reset() {
        DebugLog.LogD("reset enter");
        synchronized (AudioDetector.b) {
            try {
                MetaVAD.Instance instance = this.f22892e;
                if (instance == null || 0 == instance.handle) {
                    DebugLog.LogE("setParameter error: vad instance is null, or invalid handle.");
                } else {
                    try {
                        DebugLog.LogD("reset MetaVAD.VADResetSession begin");
                        DebugLog.LogD("reset MetaVAD.VADResetSession return " + MetaVAD.VADResetSession(this.f22892e));
                        this.f22892e.a();
                        this.f22895h = true;
                        this.f22894g = false;
                        this.f22900m = 0L;
                        this.f22897j = 0;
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
        long j9;
        DebugLog.LogD("setParameter enter, key: " + str + ", value: " + str2);
        synchronized (AudioDetector.b) {
            try {
                MetaVAD.Instance instance = this.f22892e;
                if (instance == null || 0 == instance.handle) {
                    DebugLog.LogE("setParameter error: vad instance is null, or invalid handle.");
                } else {
                    try {
                        if ("reset_sentence".equalsIgnoreCase(str)) {
                            DebugLog.LogD("VAD VADResetSentence ret: " + MetaVAD.VADResetSentence(this.f22892e));
                        } else if (!TextUtils.isEmpty(str)) {
                            Map<String, String> map = f22888n;
                            if (map.containsKey(str)) {
                                if (TextUtils.isEmpty(str2)) {
                                    this.f22890c.m20764u(str);
                                } else {
                                    this.f22890c.m20758n(str, str2);
                                }
                                String strM20750d = this.f22890c.m20750d(str, f22889o.get(str));
                                String str3 = map.get(str);
                                DebugLog.LogD("VAD SetParameter key=" + str3 + ", value=" + strM20750d + ", ret: " + MetaVAD.VADSetParam(this.f22892e, C7874g.m26003f(str3, this.f22893f), C7874g.m26003f(strM20750d, this.f22893f)));
                            } else if (!TextUtils.isEmpty(str)) {
                                if ("speech_timeout".equalsIgnoreCase(str)) {
                                    try {
                                        j9 = Long.parseLong(str2);
                                    } catch (NumberFormatException e10) {
                                        DebugLog.LogE(e10);
                                        j9 = -1;
                                    }
                                    DebugLog.LogD("SetParameter speech timeout value:" + j9);
                                    if (0 < j9) {
                                        this.f22899l = ((this.f22892e.rate * this.f22898k) * j9) / 1000;
                                        DebugLog.LogD("SetParameter BytesOfSpeechTimeout: " + this.f22899l);
                                    } else {
                                        this.f22899l = -1L;
                                    }
                                } else {
                                    DebugLog.LogD("VAD SetParameter name=" + str + ", value=" + str2 + ", ret: " + MetaVAD.VADSetParam(this.f22892e, C7874g.m26003f(str, this.f22893f), C7874g.m26003f(str2, this.f22893f)));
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

    public C7357a(Context context, String str) {
        byte[] bArrM26003f;
        super(context, str);
        this.f22890c = new C6252a();
        this.f22891d = new AudioDetector.DetectorResult();
        this.f22892e = new MetaVAD.Instance();
        this.f22893f = "gb2312";
        this.f22894g = false;
        this.f22895h = true;
        this.f22896i = 0;
        this.f22897j = 0;
        this.f22898k = 2;
        this.f22899l = -1L;
        this.f22900m = 0L;
        DebugLog.LogD("Meta VAD AudioDetector constructor enter, context: " + context + ", param: " + str);
        this.f22890c.m20761r(str);
        try {
            this.f22893f = this.f22890c.m20750d("text_encoding", this.f22893f);
            String strM20749c = this.f22890c.m20749c("extra");
            if (strM20749c != null) {
                bArrM26003f = C7874g.m26003f(strM20749c, this.f22893f);
            } else {
                bArrM26003f = null;
            }
            DebugLog.LogD("MetaVAD.VADInitialize begin.");
            int iVADInitialize = MetaVAD.VADInitialize(bArrM26003f);
            if (iVADInitialize == 0) {
                this.f22892e.rate = this.f22890c.m20747a("sample_rate", 16000);
                String strM20749c2 = this.f22890c.m20749c("vad_res_path");
                byte[] bArrM26003f2 = strM20749c2 != null ? C7874g.m26003f(strM20749c2, this.f22893f) : null;
                DebugLog.LogD("MetaVAD.VADLoadResource begin.");
                iVADInitialize = MetaVAD.VADLoadResource(this.f22892e.rate, bArrM26003f2);
                if (iVADInitialize == 0) {
                    DebugLog.LogD("MetaVAD.VADCreateSession begin.");
                    iVADInitialize = MetaVAD.VADCreateSession(this.f22892e);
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
