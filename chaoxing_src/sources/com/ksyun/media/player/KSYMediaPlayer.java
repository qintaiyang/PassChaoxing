package com.ksyun.media.player;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Range;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ksyun.media.player.KSYMediaMeta;
import com.ksyun.media.player.misc.C28285d;
import com.ksyun.media.player.misc.C28286e;
import com.ksyun.media.player.misc.IMediaDataSource;
import com.ksyun.media.player.misc.KSYQosInfo;
import com.ksyun.media.player.misc.KSYTrackInfo;
import com.ksyun.media.player.p326a.InterfaceC28253a;
import com.ksyun.media.player.p326a.InterfaceC28254b;
import com.ksyun.media.player.p328c.C28258a;
import com.ksyun.media.player.p329d.C28263c;
import com.ksyun.media.player.p329d.C28264d;
import com.ksyun.media.player.p330e.C28266a;
import com.ksyun.media.player.util.C28287a;
import com.ksyun.media.player.util.C28289c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class KSYMediaPlayer extends AbstractC28252a {

    /* renamed from: A */
    private static final int f106188A = 50001;

    /* renamed from: B */
    private static final int f106189B = 50002;

    /* renamed from: C */
    private static final int f106190C = 20003;

    /* renamed from: D */
    private static final int f106191D = 20004;

    /* renamed from: E */
    private static final int f106192E = 0;

    /* renamed from: F */
    private static final int f106193F = 3;
    public static final int FFP_PROPV_DECODER_AVCODEC = 1;
    public static final int FFP_PROPV_DECODER_MEDIACODEC = 2;

    /* renamed from: G */
    private static final int f106194G = 20005;

    /* renamed from: H */
    private static final int f106195H = 20006;

    /* renamed from: I */
    private static final int f106196I = 20007;

    /* renamed from: J */
    private static final int f106197J = 20008;

    /* renamed from: K */
    private static final int f106198K = 20009;
    public static final int KSY_LOG_DEBUG = 3;
    public static final int KSY_LOG_DEFAULT = 1;
    public static final int KSY_LOG_ERROR = 6;
    public static final int KSY_LOG_FATAL = 7;
    public static final int KSY_LOG_INFO = 4;
    public static final int KSY_LOG_SILENT = 8;
    public static final int KSY_LOG_UNKNOWN = 0;
    public static final int KSY_LOG_VERBOSE = 2;
    public static final int KSY_LOG_WARN = 5;

    /* renamed from: L */
    private static final int f106199L = 20010;
    public static final int LOG_REPORT_GOT_HEADER = 6;
    public static final int LOG_REPORT_GOT_LOCAL_DNS_INFO = 7;

    /* renamed from: M */
    private static final int f106200M = 20030;
    public static final int MEDIA_LOG_REPORT = 501;

    /* renamed from: N */
    private static final int f106201N = 20032;

    /* renamed from: O */
    private static final int f106202O = 20031;
    public static final int OPT_CATEGORY_CODEC = 2;
    public static final int OPT_CATEGORY_FORMAT = 1;
    public static final int OPT_CATEGORY_PLAYER = 4;
    public static final int OPT_CATEGORY_SWS = 3;
    public static final int SDL_FCC_RV16 = 909203026;
    public static final int SDL_FCC_RV32 = 842225234;
    public static final int SDL_FCC_YV12 = 842094169;
    public static final int VIDEO_SCALING_MODE_NOSCALE_TO_FIT = 0;
    public static final int VIDEO_SCALING_MODE_SCALE_TO_FIT = 1;
    public static final int VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING = 2;

    /* renamed from: a */
    protected static final int f106203a = 599;

    /* renamed from: aJ */
    private static volatile boolean f106204aJ = false;

    /* renamed from: aK */
    private static volatile boolean f106205aK = false;

    /* renamed from: ax */
    private static String f106206ax = null;

    /* renamed from: b */
    protected static final int f106207b = 10001;

    /* renamed from: d */
    private static final String f106208d = "com.ksyun.media.player.KSYMediaPlayer";

    /* renamed from: e */
    private static final int f106209e = 0;

    /* renamed from: f */
    private static final int f106210f = 1;

    /* renamed from: g */
    private static final int f106211g = 2;

    /* renamed from: h */
    private static final int f106212h = 3;

    /* renamed from: i */
    private static final int f106213i = 4;

    /* renamed from: j */
    private static final int f106214j = 5;

    /* renamed from: k */
    private static final int f106215k = 99;

    /* renamed from: l */
    private static final int f106216l = 100;

    /* renamed from: m */
    private static final int f106217m = 200;

    /* renamed from: n */
    private static final int f106218n = 40010;

    /* renamed from: o */
    private static final int f106219o = 1;

    /* renamed from: p */
    private static final int f106220p = 2;

    /* renamed from: q */
    private static final int f106221q = 10001;

    /* renamed from: r */
    private static final int f106222r = 10002;

    /* renamed from: s */
    private static final int f106223s = 10003;

    /* renamed from: t */
    private static final int f106224t = 20001;

    /* renamed from: u */
    private static final int f106225u = 20002;

    /* renamed from: v */
    private static final int f106226v = 20050;

    /* renamed from: w */
    private static final int f106227w = 20051;

    /* renamed from: x */
    private static final int f106228x = 40001;

    /* renamed from: y */
    private static final int f106229y = 40002;

    /* renamed from: z */
    private static final int f106230z = 40003;

    /* renamed from: P */
    private long f106231P;

    /* renamed from: Q */
    private long f106232Q;

    /* renamed from: R */
    @InterfaceC28253a
    private int f106233R;

    /* renamed from: S */
    @InterfaceC28253a
    private int f106234S;

    /* renamed from: T */
    private Context f106235T;

    /* renamed from: U */
    private SurfaceHolder f106236U;

    /* renamed from: V */
    private HandlerC28219b f106237V;

    /* renamed from: W */
    private PowerManager.WakeLock f106238W;

    /* renamed from: X */
    private boolean f106239X;

    /* renamed from: Y */
    private boolean f106240Y;

    /* renamed from: Z */
    private int f106241Z;

    /* renamed from: aA */
    private Object f106242aA;

    /* renamed from: aB */
    private boolean f106243aB;

    /* renamed from: aC */
    private List<String> f106244aC;

    /* renamed from: aD */
    private int f106245aD;

    /* renamed from: aE */
    private C28285d f106246aE;

    /* renamed from: aF */
    private Object f106247aF;

    /* renamed from: aG */
    private Object f106248aG;

    /* renamed from: aH */
    private int f106249aH;

    /* renamed from: aI */
    private C28220c f106250aI;

    /* renamed from: aL */
    private InterfaceC28221d f106251aL;

    /* renamed from: aM */
    private InterfaceC28223f f106252aM;

    /* renamed from: aN */
    private InterfaceC28222e f106253aN;

    /* renamed from: aO */
    private OnVideoTextureListener f106254aO;

    /* renamed from: aP */
    private OnAudioPCMListener f106255aP;

    /* renamed from: aQ */
    private ByteBuffer f106256aQ;

    /* renamed from: aR */
    private OnVideoRawDataListener f106257aR;

    /* renamed from: aa */
    private int f106258aa;

    /* renamed from: ab */
    private int f106259ab;

    /* renamed from: ac */
    private int f106260ac;

    /* renamed from: ad */
    private int f106261ad;

    /* renamed from: ae */
    private int f106262ae;

    /* renamed from: af */
    private long f106263af;

    /* renamed from: ag */
    private int f106264ag;

    /* renamed from: ah */
    private long f106265ah;

    /* renamed from: ai */
    private int f106266ai;

    /* renamed from: aj */
    private long f106267aj;

    /* renamed from: ak */
    private boolean f106268ak;

    /* renamed from: al */
    private boolean f106269al;

    /* renamed from: am */
    private UUID f106270am;

    /* renamed from: an */
    private String f106271an;

    /* renamed from: ao */
    private String f106272ao;

    /* renamed from: ap */
    private String f106273ap;

    /* renamed from: aq */
    private String f106274aq;

    /* renamed from: ar */
    private EnumC28224g f106275ar;

    /* renamed from: as */
    private String f106276as;

    /* renamed from: at */
    private String f106277at;

    /* renamed from: au */
    private boolean f106278au;

    /* renamed from: av */
    private float f106279av;

    /* renamed from: aw */
    private String f106280aw;

    /* renamed from: ay */
    private String f106281ay;

    /* renamed from: az */
    private String f106282az;

    /* renamed from: c */
    KSYMediaMeta f106283c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private boolean enableStatModule = true;
        private Context mContext;

        public KSYMediaPlayer build() {
            return new KSYMediaPlayer(this, null);
        }

        public Builder enableKSYStatModule(boolean z11) {
            this.enableStatModule = z11;
            return this;
        }

        public Builder(Context context) {
            this.mContext = context.getApplicationContext();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYDecodeMode {
        KSY_DECODE_MODE_SOFTWARE,
        KSY_DECODE_MODE_AUTO,
        KSY_DECODE_MODE_HARDWARE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYDeinterlaceMode {
        KSY_Deinterlace_Close,
        KSY_Deinterlace_Open,
        KSY_Deinterlace_Auto
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum KSYReloadMode {
        KSY_RELOAD_MODE_FAST,
        KSY_RELOAD_MODE_ACCURATE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnAudioPCMListener {
        void onAudioPCMAvailable(IMediaPlayer iMediaPlayer, ByteBuffer byteBuffer, long j11, int i11, int i12, int i13);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnVideoRawDataListener {
        void onVideoRawDataAvailable(IMediaPlayer iMediaPlayer, byte[] bArr, int i11, int i12, int i13, int i14, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnVideoTextureListener {
        void onVideoTextureAvailable(IMediaPlayer iMediaPlayer, SurfaceTexture surfaceTexture, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$b */
    public static class HandlerC28219b extends Handler {

        /* renamed from: a */
        private final WeakReference<KSYMediaPlayer> f106286a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC28219b(KSYMediaPlayer kSYMediaPlayer, Looper looper) {
            super(looper);
            this.f106286a = new WeakReference<>(kSYMediaPlayer);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            String str2;
            NBSRunnableInstrumentation.preRunMethod(this);
            KSYMediaPlayer kSYMediaPlayer = this.f106286a.get();
            if (kSYMediaPlayer != null && kSYMediaPlayer.f106231P != 0) {
                int i11 = message.what;
                if (i11 == 501) {
                    int i12 = message.arg1;
                    if (i12 == 1) {
                        kSYMediaPlayer.m113473j();
                    } else if (i12 == 2) {
                        kSYMediaPlayer.m113471h();
                    } else if (i12 != 6) {
                        if (i12 == 7) {
                            Object obj = message.obj;
                            if (obj != null && (obj instanceof String)) {
                                str2 = (String) obj;
                            } else {
                                str2 = null;
                            }
                            kSYMediaPlayer.m113460a(str2);
                        }
                    } else {
                        kSYMediaPlayer.notifyOnLogEvent((String) message.obj);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (i11 != 0) {
                    if (i11 == 1) {
                        kSYMediaPlayer.f106275ar = EnumC28224g.STATE_PREPARED;
                        kSYMediaPlayer.notifyOnPrepared();
                        kSYMediaPlayer.m113470g();
                        kSYMediaPlayer.m113472i();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (i11 == 2) {
                        kSYMediaPlayer.f106275ar = EnumC28224g.STATE_COMPLETED;
                        kSYMediaPlayer.notifyOnCompletion();
                        kSYMediaPlayer.m113461a(false);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                kSYMediaPlayer.f106241Z = message.arg1;
                                kSYMediaPlayer.f106258aa = message.arg2;
                                kSYMediaPlayer.notifyOnVideoSizeChanged(kSYMediaPlayer.f106241Z, kSYMediaPlayer.f106258aa, kSYMediaPlayer.f106259ab, kSYMediaPlayer.f106260ac);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            if (i11 != 99) {
                                if (i11 == 100) {
                                    C28258a.m113614a(KSYMediaPlayer.f106208d, "Error (" + message.arg1 + "," + message.arg2 + ")");
                                    if (kSYMediaPlayer.f106275ar.ordinal() < EnumC28224g.STATE_PREPARED.ordinal()) {
                                        if (kSYMediaPlayer.f106271an != null) {
                                            str = kSYMediaPlayer.f106271an;
                                        } else {
                                            str = "N/A";
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("_id", kSYMediaPlayer.f106270am);
                                            jSONObject.put("type", 100);
                                            jSONObject.put("body_type", C28264d.f106601aq);
                                            jSONObject.put("action_id", kSYMediaPlayer.f106272ao);
                                            jSONObject.put("url", str);
                                            jSONObject.put(C28264d.f106623s, kSYMediaPlayer.f106279av);
                                            jSONObject.put(C28264d.f106624t, "fail");
                                            jSONObject.put("fail_code", message.arg1);
                                            jSONObject.put("net_type", C28289c.m113726d(kSYMediaPlayer.f106235T));
                                            jSONObject.put("net_des", C28289c.m113727e(kSYMediaPlayer.f106235T));
                                            jSONObject.put("date", System.currentTimeMillis());
                                            jSONObject.put(C28264d.f106619o, kSYMediaPlayer.f106274aq);
                                            jSONObject.put(C28264d.f106570M, jSONObject.length() + 1);
                                        } catch (JSONException e11) {
                                            e11.printStackTrace();
                                        }
                                        C28263c.m113633a().m113638a(jSONObject);
                                        kSYMediaPlayer.notifyOnLogEvent(jSONObject.toString());
                                        kSYMediaPlayer.m113462a(true, message.arg2);
                                        kSYMediaPlayer.m113472i();
                                    }
                                    if (!kSYMediaPlayer.notifyOnError(message.arg1, message.arg2)) {
                                        kSYMediaPlayer.notifyOnCompletion();
                                    }
                                    kSYMediaPlayer.m113461a(false);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                if (i11 != 200) {
                                    if (i11 != 599) {
                                        if (i11 != 10001) {
                                            C28258a.m113614a(KSYMediaPlayer.f106208d, "Unknown message type " + message.what);
                                        } else {
                                            kSYMediaPlayer.f106259ab = message.arg1;
                                            kSYMediaPlayer.f106260ac = message.arg2;
                                            kSYMediaPlayer.notifyOnVideoSizeChanged(kSYMediaPlayer.f106241Z, kSYMediaPlayer.f106258aa, kSYMediaPlayer.f106259ab, kSYMediaPlayer.f106260ac);
                                        }
                                    } else {
                                        Object obj2 = message.obj;
                                        if (obj2 != null) {
                                            kSYMediaPlayer.notifyMessageInfo((Bundle) obj2);
                                        }
                                    }
                                } else {
                                    int i13 = message.arg1;
                                    if (i13 == 3) {
                                        kSYMediaPlayer.f106266ai = (int) (System.currentTimeMillis() - kSYMediaPlayer.f106267aj);
                                    } else if (i13 != 10001) {
                                        if (i13 != 701) {
                                            if (i13 != 702) {
                                                switch (i13) {
                                                    case IMediaPlayer.MEDIA_INFO_HARDWARE_DECODE /* 41000 */:
                                                        kSYMediaPlayer.f106282az = C28264d.f106599ao;
                                                        Log.d(KSYMediaPlayer.f106208d, "KSYMediaPlayer Use Hardware Decode and SDK Version is:" + KSYMediaPlayer.getVersion() + ", BufferTimeMax:" + kSYMediaPlayer.getBufferTimeMax());
                                                        break;
                                                    case IMediaPlayer.MEDIA_INFO_SOFTWARE_DECODE /* 41001 */:
                                                        kSYMediaPlayer.f106282az = C28264d.f106600ap;
                                                        Log.d(KSYMediaPlayer.f106208d, "KSYMediaPlayer Use Software Decode and SDK Version is:" + KSYMediaPlayer.getVersion() + ", BufferTimeMax:" + kSYMediaPlayer.getBufferTimeMax());
                                                        break;
                                                }
                                            } else {
                                                kSYMediaPlayer.f106264ag += (int) (System.currentTimeMillis() - kSYMediaPlayer.f106265ah);
                                            }
                                        } else {
                                            KSYMediaPlayer.access$2308(kSYMediaPlayer);
                                            kSYMediaPlayer.f106265ah = System.currentTimeMillis();
                                        }
                                    } else if (kSYMediaPlayer.f106282az == C28264d.f106600ap) {
                                        kSYMediaPlayer.setRotateDegree(message.arg2);
                                    }
                                    int i14 = message.arg1;
                                    if (i14 == KSYMediaPlayer.f106218n) {
                                        kSYMediaPlayer.f106237V.obtainMessage(501, 1, 0).sendToTarget();
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    } else {
                                        kSYMediaPlayer.notifyOnInfo(i14, message.arg2);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                }
                            } else {
                                Object obj3 = message.obj;
                                if (obj3 != null) {
                                    kSYMediaPlayer.notifyOnTimedText(obj3.toString());
                                }
                            }
                        } else {
                            kSYMediaPlayer.notifyOnSeekComplete();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } else {
                        long j11 = message.arg2;
                        if (j11 >= 100) {
                            j11 = 100;
                        }
                        kSYMediaPlayer.notifyOnBufferingUpdate((int) j11);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C28258a.m113622c(KSYMediaPlayer.f106208d, "KSYMediaPlayer went away with unhandled events");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(14)
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$c */
    public class C28220c implements SurfaceTexture.OnFrameAvailableListener {

        /* renamed from: b */
        private KSYMediaPlayer f106288b;

        public C28220c(KSYMediaPlayer kSYMediaPlayer) {
            this.f106288b = kSYMediaPlayer;
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            if (KSYMediaPlayer.this.f106254aO != null) {
                KSYMediaPlayer.this.f106254aO.onVideoTextureAvailable(this.f106288b, surfaceTexture, KSYMediaPlayer.this.f106249aH);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$d */
    public interface InterfaceC28221d {
        /* renamed from: a */
        String m113475a(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$e */
    public interface InterfaceC28222e {
        /* renamed from: a */
        String mo113474a(IMediaPlayer iMediaPlayer, String str, int i11, int i12, int i13, int i14);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$f */
    public interface InterfaceC28223f {

        /* renamed from: a */
        public static final int f106289a = 65536;

        /* renamed from: b */
        public static final int f106290b = 65537;

        /* renamed from: c */
        public static final int f106291c = 65538;

        /* renamed from: d */
        public static final int f106292d = 65540;

        /* renamed from: e */
        public static final String f106293e = "url";

        /* renamed from: f */
        public static final String f106294f = "segment_index";

        /* renamed from: g */
        public static final String f106295g = "retry_counter";

        /* renamed from: a */
        boolean m113476a(int i11, Bundle bundle);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$g */
    public enum EnumC28224g {
        STATE_IDLE,
        STATE_INITIALIZED,
        STATE_PREPARING,
        STATE_PREPARED,
        STATE_PLAYING,
        STATE_PAUSED,
        STATE_STOPPED,
        STATE_COMPLETED,
        STATE_ERROR,
        STATE_END
    }

    public /* synthetic */ KSYMediaPlayer(Builder builder, C282171 c282171) {
        this(builder);
    }

    private native String _getAudioCodecInfo();

    private static native String _getColorFormatName(int i11);

    private native String _getLinkLatencyInfo(String str);

    private native int _getLoopCount();

    private native Bundle _getMediaMeta();

    private native float _getPropertyFloat(int i11, float f11);

    private native long _getPropertyLong(int i11, long j11);

    private native String _getPropertyString(int i11);

    private native Bundle _getQosInfo();

    private native void _getScreenShot(Bitmap bitmap);

    private native String _getVideoCodecInfo();

    private native void _pause() throws IllegalStateException;

    private native void _prepareAsync() throws IllegalStateException;

    private native void _release();

    private native void _reload(String str, boolean z11, int i11) throws IllegalStateException;

    private native void _reset();

    private native void _seekTo(long j11, boolean z11);

    private native void _setBufferSize(int i11);

    private native void _setDataSource(IMediaDataSource iMediaDataSource) throws IllegalStateException, SecurityException, IllegalArgumentException;

    private native void _setDataSource(String str, String[] strArr, String[] strArr2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException;

    private native void _setDataSourceFd(int i11, long j11, long j12) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException;

    private native void _setDataSourceList(String str);

    private native void _setDecodeMode(int i11);

    private native void _setLoopCount(int i11);

    private native boolean _setMirror(boolean z11);

    private native void _setOption(int i11, String str, long j11);

    private native void _setOption(int i11, String str, String str2);

    private native void _setPlayerMute(int i11);

    private native void _setPropertyFloat(int i11, float f11);

    private native void _setPropertyLong(int i11, long j11);

    private native void _setPropertyString(int i11, String str);

    private native boolean _setRotateDegree(int i11);

    private native void _setStreamSelected(int i11, boolean z11);

    private native void _setTimeout(int i11, int i12);

    private native void _setVideoRenderingState(int i11);

    private native void _setVideoScalingMode(int i11);

    private native void _setVideoSurface(Surface surface);

    private native void _softReset();

    private native void _start() throws IllegalStateException;

    private native void _stop() throws IllegalStateException;

    /* renamed from: a */
    private void m113459a() {
        this.f106270am = UUID.randomUUID();
        this.f106261ad = 0;
        this.f106262ae = 0;
        this.f106264ag = 0;
        this.f106265ah = 0L;
        this.f106268ak = false;
        this.f106278au = false;
        this.f106263af = 0L;
        this.f106266ai = 0;
        this.f106267aj = System.currentTimeMillis();
        this.f106279av = getBufferTimeMax();
        this.f106276as = "UNKNOWN";
        this.f106277at = "UNKNOWN";
        this.f106275ar = EnumC28224g.STATE_IDLE;
        this.f106243aB = false;
    }

    /* renamed from: b */
    private void m113463b() {
        loadLibrariesOnce();
        initNativeOnce();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.f106237V = new HandlerC28219b(this, looperMyLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.f106237V = new HandlerC28219b(this, mainLooper);
            } else {
                this.f106237V = null;
            }
        }
        native_setup(new WeakReference(this));
        this.f106250aI = new C28220c(this);
    }

    /* renamed from: c */
    private String m113465c() {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : getVersion().split("\\.")) {
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static native String getVersion();

    private native void native_addMasterClock(Object obj);

    private native void native_addTimedTextSource(String str);

    private native void native_addVideoRawBuffer(byte[] bArr);

    private native void native_enableDeinterlace(boolean z11);

    private native void native_enableFastPlayMode(boolean z11);

    private native void native_enableVideoRawDataCallback(boolean z11);

    private native void native_finalize();

    private static native void native_init();

    private native void native_initRecorder(String str, int i11, int i12);

    private native void native_message_loop(Object obj);

    public static native void native_profileBegin(String str);

    public static native void native_profileEnd();

    public static native void native_setLogLevel(int i11);

    public static native void native_setPCMBuffer(long j11, ByteBuffer byteBuffer);

    private native void native_setPlayableRanges(long j11, long j12);

    private native void native_setVideoOffset(float f11, float f12);

    private native void native_setup(Object obj);

    @InterfaceC28254b
    private static String onSelectCodec(Object obj, String str, int i11, int i12, int i13, int i14) {
        KSYMediaPlayer kSYMediaPlayer;
        if (obj == null || !(obj instanceof WeakReference) || (kSYMediaPlayer = (KSYMediaPlayer) ((WeakReference) obj).get()) == null) {
            return null;
        }
        InterfaceC28222e interfaceC28222e = kSYMediaPlayer.f106253aN;
        if (interfaceC28222e == null) {
            interfaceC28222e = C28218a.f106285a;
        }
        InterfaceC28222e interfaceC28222e2 = interfaceC28222e;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (KSYHardwareDecodeWhiteList.getInstance().getCurrentStatus() != 12) {
            f106206ax = interfaceC28222e2.mo113474a(kSYMediaPlayer, str, i11, i12, i13, i14);
        } else if (str.equalsIgnoreCase("video/avc")) {
            if (KSYHardwareDecodeWhiteList.getInstance().supportHardwareDecodeH264()) {
                f106206ax = C28266a.m113643a(kSYMediaPlayer.f106235T, C28266a.f106660d, (String) null);
            }
        } else if (!str.equalsIgnoreCase("video/hevc")) {
            f106206ax = interfaceC28222e2.mo113474a(kSYMediaPlayer, str, i11, i12, i13, i14);
        } else if (KSYHardwareDecodeWhiteList.getInstance().supportHardwareDecodeH265()) {
            f106206ax = C28266a.m113643a(kSYMediaPlayer.f106235T, C28266a.f106661e, (String) null);
        }
        return f106206ax;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void deselectTrack(int i11) {
        _setStreamSelected(i11, false);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public native int getAudioSessionId();

    @Override // com.ksyun.media.player.IMediaPlayer
    public native long getCurrentPosition();

    @Override // com.ksyun.media.player.IMediaPlayer
    public native long getDuration();

    public int getSelectedTrack(int i11) {
        long j_getPropertyLong;
        if (i11 == 1) {
            j_getPropertyLong = _getPropertyLong(20001, -1L);
        } else if (i11 == 2) {
            j_getPropertyLong = _getPropertyLong(20002, -1L);
        } else if (i11 == 3) {
            j_getPropertyLong = _getPropertyLong(f106226v, -1L);
        } else {
            if (i11 != 100) {
                return -1;
            }
            j_getPropertyLong = _getPropertyLong(f106227w, -1L);
        }
        return (int) j_getPropertyLong;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public boolean isPlayable() {
        return true;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public native boolean isPlaying();

    @Override // com.ksyun.media.player.IMediaPlayer
    public void release() {
        m113461a(false);
        m113469f();
        m113467d();
        resetListeners();
        List<String> list = this.f106244aC;
        if (list != null && !list.isEmpty()) {
            this.f106244aC.clear();
        }
        C28285d c28285d = this.f106246aE;
        if (c28285d != null) {
            c28285d.m113696a();
        }
        this.f106246aE = null;
        synchronized (this.f106242aA) {
            this.f106243aB = true;
            _release();
        }
        this.f106275ar = EnumC28224g.STATE_END;
    }

    public void reload(String str, boolean z11) throws IllegalStateException {
        _reload(str, z11, KSYReloadMode.KSY_RELOAD_MODE_FAST.ordinal());
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void reset() {
        m113461a(false);
        m113469f();
        List<String> list = this.f106244aC;
        if (list != null && !list.isEmpty()) {
            this.f106244aC.clear();
        }
        C28285d c28285d = this.f106246aE;
        if (c28285d != null) {
            c28285d.m113696a();
        }
        this.f106246aE = null;
        synchronized (this.f106242aA) {
            this.f106243aB = true;
            _reset();
        }
        this.f106237V.removeCallbacksAndMessages(null);
        this.f106241Z = 0;
        this.f106258aa = 0;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void seekTo(long j11) throws IllegalStateException {
        _seekTo(j11, false);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void selectTrack(int i11) {
        _setStreamSelected(i11, true);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) throws Throwable {
        setDataSource(context, uri, (Map<String, String>) null);
    }

    public void setOption(int i11, String str, String str2) {
        _setOption(i11, str, str2);
    }

    public void setVideoRenderingState(int i11) {
        if (i11 <= 1 && i11 >= 0) {
            _setVideoRenderingState(i11);
            return;
        }
        Log.e(f106208d, "setVideoRenderingState wrong parameter:" + i11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public native void setVolume(float f11, float f12);

    public void softReset() {
        m113461a(false);
        m113469f();
        synchronized (this) {
            this.f106243aB = true;
            _softReset();
        }
        this.f106237V.removeCallbacksAndMessages(null);
        this.f106241Z = 0;
        this.f106258aa = 0;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        m113461a(false);
        m113469f();
        _stop();
        this.f106275ar = EnumC28224g.STATE_STOPPED;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$1 */
    public static /* synthetic */ class C282171 {

        /* renamed from: a */
        static final /* synthetic */ int[] f106284a;

        static {
            int[] iArr = new int[KSYDecodeMode.values().length];
            f106284a = iArr;
            try {
                iArr[KSYDecodeMode.KSY_DECODE_MODE_SOFTWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f106284a[KSYDecodeMode.KSY_DECODE_MODE_AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f106284a[KSYDecodeMode.KSY_DECODE_MODE_HARDWARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYMediaPlayer$a */
    public static class C28218a implements InterfaceC28222e {

        /* renamed from: a */
        public static final C28218a f106285a = new C28218a();

        @Override // com.ksyun.media.player.KSYMediaPlayer.InterfaceC28222e
        @TargetApi(16)
        /* renamed from: a */
        public String mo113474a(IMediaPlayer iMediaPlayer, String str, int i11, int i12, int i13, int i14) {
            String[] supportedTypes;
            C28268f c28268fM113655a;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int codecCount = MediaCodecList.getCodecCount();
            for (int i15 = 0; i15 < codecCount; i15++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i15);
                if (!codecInfoAt.isEncoder() && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    for (String str2 : supportedTypes) {
                        if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(str) && (c28268fM113655a = C28268f.m113655a(codecInfoAt, str)) != null && KSYMediaPlayer.checkMediaCodecSupportedResolution(codecInfoAt, str, i13, i14) >= 0) {
                            arrayList.add(c28268fM113655a);
                            c28268fM113655a.m113660a(str);
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            C28268f c28268f = (C28268f) arrayList.get(0);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C28268f c28268f2 = (C28268f) it.next();
                if (c28268f2.f106688j > c28268f.f106688j) {
                    c28268f = c28268f2;
                }
            }
            if (c28268f.f106688j < 600) {
                Log.w(KSYMediaPlayer.f106208d, String.format(Locale.US, "unaccetable codec: %s", c28268f.f106687i.getName()));
                return null;
            }
            return c28268f.f106687i.getName();
        }
    }

    private KSYMediaPlayer(Builder builder) {
        this.f106238W = null;
        this.f106279av = 2.0f;
        this.f106281ay = null;
        this.f106249aH = -1;
        this.f106250aI = null;
        this.f106254aO = null;
        this.f106255aP = null;
        this.f106256aQ = null;
        this.f106257aR = null;
        this.f106235T = builder.mContext;
        this.f106242aA = new Object();
        this.f106248aG = new Object();
        this.f106247aF = new Object();
        this.f106270am = UUID.randomUUID();
        this.f106261ad = 0;
        this.f106262ae = 0;
        this.f106264ag = 0;
        this.f106265ah = 0L;
        this.f106276as = "UNKNOWN";
        this.f106277at = "UNKNOWN";
        this.f106280aw = C28264d.f106600ap;
        f106206ax = null;
        this.f106275ar = EnumC28224g.STATE_IDLE;
        this.f106268ak = false;
        this.f106278au = false;
        this.f106269al = builder.enableStatModule;
        this.f106243aB = false;
        C28286e.m113700a().m113708a(this.f106235T);
        m113463b();
    }

    public static /* synthetic */ int access$2308(KSYMediaPlayer kSYMediaPlayer) {
        int i11 = kSYMediaPlayer.f106261ad;
        kSYMediaPlayer.f106261ad = i11 + 1;
        return i11;
    }

    /* renamed from: d */
    private void m113467d() {
        SurfaceHolder surfaceHolder = this.f106236U;
        if (surfaceHolder != null) {
            surfaceHolder.setKeepScreenOn(this.f106239X && this.f106240Y);
        }
    }

    /* renamed from: e */
    private String m113468e() {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrSplit = getVersion().split("\\.");
        String strM113710b = C28286e.m113700a().m113710b();
        stringBuffer.append("ksyplayer/");
        for (String str : strArrSplit) {
            stringBuffer.append(str);
        }
        stringBuffer.append("/");
        if (TextUtils.isEmpty(strM113710b)) {
            stringBuffer.append("null");
        } else {
            stringBuffer.append(strM113710b);
        }
        return stringBuffer.toString();
    }

    /* renamed from: f */
    private void m113469f() {
        if (!this.f106268ak && this.f106275ar.ordinal() >= EnumC28224g.STATE_PREPARED.ordinal()) {
            JSONObject jSONObject = new JSONObject();
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f106267aj) - this.f106262ae);
            try {
                jSONObject.put("_id", this.f106270am.toString());
                jSONObject.put("type", 100);
                jSONObject.put("body_type", C28264d.f106602ar);
                jSONObject.put("action_id", this.f106272ao);
                jSONObject.put(C28264d.f106564G, getCurrentPosition());
                jSONObject.put(C28264d.f106565H, this.f106261ad);
                jSONObject.put(C28264d.f106566I, this.f106264ag);
                jSONObject.put("net_type", C28289c.m113726d(this.f106235T));
                jSONObject.put(C28264d.f106567J, getDownloadDataSize());
                jSONObject.put("date", System.currentTimeMillis());
                jSONObject.put(C28264d.f106627w, this.f106266ai);
                jSONObject.put(C28264d.f106619o, this.f106274aq);
                if (TextUtils.isEmpty(this.f106273ap)) {
                    jSONObject.put("streamId", "");
                } else {
                    jSONObject.put("streamId", this.f106273ap);
                }
                jSONObject.put(C28264d.f106568K, iCurrentTimeMillis);
                jSONObject.put(C28264d.f106569L, this.f106262ae);
                jSONObject.put(C28264d.f106623s, getBufferTimeMax());
                jSONObject.put(C28264d.f106570M, jSONObject.length() + 1);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            C28263c.m113633a().m113638a(jSONObject);
            this.f106268ak = true;
            if (this.f106269al) {
                notifyOnLogEvent(jSONObject.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m113470g() {
        String serverAddress;
        String videoCodec;
        String audioCodec;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        JSONObject jSONObject = new JSONObject();
        String str = "unknown";
        synchronized (this.f106242aA) {
            try {
                serverAddress = this.f106243aB ? "N/A" : getServerAddress();
            } finally {
            }
        }
        try {
            this.f106283c = KSYMediaMeta.parse(_getMediaMeta());
        } catch (Throwable th2) {
            this.f106283c = null;
            th2.printStackTrace();
        }
        KSYMediaMeta kSYMediaMeta = this.f106283c;
        if (kSYMediaMeta != null) {
            String streamId = kSYMediaMeta.getStreamId();
            this.f106273ap = streamId;
            if (TextUtils.isEmpty(streamId)) {
                this.f106273ap = "";
            }
            int firstDataTime = this.f106283c.getFirstDataTime();
            if (firstDataTime < 0) {
                firstDataTime = 0;
            }
            int prepareCostTime = this.f106283c.getPrepareCostTime();
            int prepareReadBytes = this.f106283c.getPrepareReadBytes();
            int parserInfoStatus = this.f106283c.getParserInfoStatus();
            int openStreamCostTime = this.f106283c.getOpenStreamCostTime();
            String streamType = this.f106283c.getStreamType();
            videoCodec = this.f106283c.getVideoCodec();
            audioCodec = this.f106283c.getAudioCodec();
            i11 = firstDataTime;
            str = streamType;
            i15 = openStreamCostTime;
            i14 = parserInfoStatus;
            i13 = prepareReadBytes;
            i12 = prepareCostTime;
        } else {
            videoCodec = "N/A";
            audioCodec = "N/A";
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        try {
            jSONObject.put("_id", this.f106270am.toString());
            jSONObject.put("type", 100);
            jSONObject.put("body_type", C28264d.f106601aq);
            jSONObject.put("prepare_cost", i12);
            jSONObject.put("prepare_read_bytes", i13);
            jSONObject.put("parser_info_status", i14);
            jSONObject.put("open_stream_cost", i15);
            jSONObject.put("stream_type", str);
            jSONObject.put("vcodec", videoCodec);
            jSONObject.put("acodec", audioCodec);
            jSONObject.put("action_id", this.f106272ao);
            jSONObject.put("url", this.f106271an);
            jSONObject.put(C28264d.f106623s, getBufferTimeMax());
            jSONObject.put(C28264d.f106624t, "ok");
            jSONObject.put("fail_code", 0);
            jSONObject.put(C28264d.f106626v, i11);
            jSONObject.put("net_type", C28289c.m113726d(this.f106235T));
            jSONObject.put("net_des", C28289c.m113727e(this.f106235T));
            jSONObject.put("serverIp", serverAddress);
            jSONObject.put("date", System.currentTimeMillis());
            jSONObject.put(C28264d.f106619o, this.f106274aq);
            if (TextUtils.isEmpty(this.f106273ap)) {
                jSONObject.put("streamId", "");
            } else {
                jSONObject.put("streamId", this.f106273ap);
            }
            jSONObject.put(C28264d.f106570M, jSONObject.length() + 1);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        C28263c.m113633a().m113638a(jSONObject);
        if (this.f106269al) {
            notifyOnLogEvent(jSONObject.toString());
        }
        C28263c.m113633a().m113636a(this.f106237V);
    }

    private long getMediaDataSource() {
        return this.f106232Q;
    }

    private long getMediaPlayer() {
        return this.f106231P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m113471h() {
        boolean z11;
        String str = this.f106271an;
        if (str == null || str.startsWith("http")) {
            KSYMediaMeta kSYMediaMeta = this.f106283c;
            if (kSYMediaMeta != null) {
                int analyzeDnsTime = kSYMediaMeta.getAnalyzeDnsTime();
                int connectTime = this.f106283c.getConnectTime();
                int firstDataTime = this.f106283c.getFirstDataTime();
                synchronized (this.f106242aA) {
                    try {
                        if (this.f106243aB) {
                            return;
                        }
                        long downloadDataSize = getDownloadDataSize();
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.f106267aj;
                        long j11 = jCurrentTimeMillis > 0 ? (downloadDataSize * 1000) / jCurrentTimeMillis : 0L;
                        z11 = true;
                        boolean z12 = analyzeDnsTime > 80;
                        if (connectTime > 30) {
                            z12 = true;
                        }
                        if (firstDataTime > 100) {
                            z12 = true;
                        }
                        if (j11 > 0 && j11 < 200) {
                            z12 = true;
                        }
                        if (this.f106283c.getHttpCode() < 400) {
                            z11 = z12;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                z11 = false;
            }
            m113462a(z11, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m113472i() {
        JSONObject jSONObject = new JSONObject();
        String strM113466c = m113466c(f106206ax);
        if (strM113466c == null) {
            strM113466c = "unsupport";
        }
        try {
            jSONObject.put("_id", this.f106270am.toString());
            jSONObject.put("body_type", C28264d.f106604at);
            jSONObject.put("action_id", this.f106272ao);
            jSONObject.put("date", System.currentTimeMillis());
            jSONObject.put(C28264d.f106587ac, this.f106280aw);
            jSONObject.put(C28264d.f106590af, strM113466c);
            jSONObject.put(C28264d.f106588ad, this.f106282az);
            jSONObject.put(C28264d.f106619o, this.f106274aq);
            if (TextUtils.isEmpty(this.f106273ap)) {
                jSONObject.put("streamId", "");
            } else {
                jSONObject.put("streamId", this.f106273ap);
            }
            jSONObject.put(C28264d.f106570M, jSONObject.length() + 1);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        this.f106280aw = C28264d.f106600ap;
        f106206ax = null;
        C28263c.m113633a().m113638a(jSONObject);
    }

    private static void initNativeOnce() {
        synchronized (KSYMediaPlayer.class) {
            try {
                if (!f106205aK) {
                    native_init();
                    f106205aK = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m113473j() {
        if (this.f106269al) {
            String str_getLinkLatencyInfo = _getLinkLatencyInfo(this.f106274aq);
            C28263c.m113633a().m113637a(str_getLinkLatencyInfo);
            notifyOnLogEvent(str_getLinkLatencyInfo);
        }
    }

    public static void loadLibrariesOnce() {
        synchronized (KSYMediaPlayer.class) {
            try {
                if (!f106204aJ) {
                    if (TextUtils.isEmpty(KSYLibraryManager.getLocalLibraryPath())) {
                        if (!C28265e.m113640a("ksylive")) {
                            C28265e.m113640a("ksyplayer");
                        }
                    } else if (!C28265e.m113641a(KSYLibraryManager.getLocalLibraryPath(), "ksylive")) {
                        C28265e.m113641a(KSYLibraryManager.getLocalLibraryPath(), "ksyplayer");
                    }
                    f106204aJ = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC28254b
    private static boolean onNativeInvoke(Object obj, int i11, Bundle bundle) {
        InterfaceC28221d interfaceC28221d;
        C28258a.m113620b(f106208d, "onNativeInvoke %d", Integer.valueOf(i11));
        if (obj == null || !(obj instanceof WeakReference)) {
            throw new IllegalStateException("<null weakThiz>.onNativeInvoke()");
        }
        KSYMediaPlayer kSYMediaPlayer = (KSYMediaPlayer) ((WeakReference) obj).get();
        if (kSYMediaPlayer == null) {
            throw new IllegalStateException("<null weakPlayer>.onNativeInvoke()");
        }
        InterfaceC28223f interfaceC28223f = kSYMediaPlayer.f106252aM;
        if (interfaceC28223f != null && interfaceC28223f.m113476a(i11, bundle)) {
            return true;
        }
        if (i11 != 65536 || (interfaceC28221d = kSYMediaPlayer.f106251aL) == null) {
            return false;
        }
        int i12 = bundle.getInt("segment_index", -1);
        if (i12 < 0) {
            throw new InvalidParameterException("onNativeInvoke(invalid segment index)");
        }
        String strM113475a = interfaceC28221d.m113475a(i12);
        if (strM113475a == null) {
            throw new RuntimeException(new IOException("onNativeInvoke() = <NULL newUrl>"));
        }
        bundle.putString("url", strM113475a);
        return true;
    }

    @InterfaceC28254b
    private static void onVideoRawDataReady(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, long j11) {
        KSYMediaPlayer kSYMediaPlayer;
        Object obj2;
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference == null || (kSYMediaPlayer = (KSYMediaPlayer) weakReference.get()) == null || (obj2 = kSYMediaPlayer.f106247aF) == null) {
            return;
        }
        synchronized (obj2) {
            try {
                OnVideoRawDataListener onVideoRawDataListener = kSYMediaPlayer.f106257aR;
                if (onVideoRawDataListener != null) {
                    onVideoRawDataListener.onVideoRawDataAvailable(kSYMediaPlayer, bArr, i11, i12, i13, i14, j11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC28254b
    private static void postEventFromNative(Object obj, int i11, int i12, int i13, Object obj2) throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer;
        if (obj == null || (kSYMediaPlayer = (KSYMediaPlayer) ((WeakReference) obj).get()) == null) {
            return;
        }
        if (i11 == 200 && i12 == 2) {
            kSYMediaPlayer.start();
        }
        HandlerC28219b handlerC28219b = kSYMediaPlayer.f106237V;
        if (handlerC28219b != null) {
            kSYMediaPlayer.f106237V.sendMessage(handlerC28219b.obtainMessage(i11, i12, i13, obj2));
        }
    }

    private void setMediaDataSource(long j11) {
        this.f106232Q = j11;
    }

    private void setMediaPlayer(long j11) {
        this.f106231P = j11;
    }

    public void _onAudioPCMReady(ByteBuffer byteBuffer, long j11, int i11, int i12, int i13) {
        synchronized (this.f106248aG) {
            try {
                OnAudioPCMListener onAudioPCMListener = this.f106255aP;
                if (onAudioPCMListener != null) {
                    onAudioPCMListener.onAudioPCMAvailable(this, byteBuffer, j11, i12, i11, i13);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addMasterClock(KSYMediaPlayer kSYMediaPlayer) {
        if (kSYMediaPlayer == null || kSYMediaPlayer.equals(this)) {
            return;
        }
        native_addMasterClock(kSYMediaPlayer);
    }

    public int bufferEmptyCount() {
        return this.f106261ad;
    }

    public float bufferEmptyDuration() {
        return this.f106264ag / 1000;
    }

    public long getAudioCachedBytes() {
        return _getPropertyLong(20008, 0L);
    }

    public long getAudioCachedDuration() {
        return _getPropertyLong(20006, 0L);
    }

    public long getAudioCachedPackets() {
        return _getPropertyLong(20010, 0L);
    }

    public String getClientIP() {
        return this.f106276as;
    }

    public Context getContext() {
        return this.f106235T;
    }

    public long getCurrentPts() {
        return _getPropertyLong(f106200M, 0L);
    }

    public long getCurrentVideoPts() {
        return _getPropertyLong(f106201N, 0L);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public String getDataSource() {
        return this.f106271an;
    }

    public String getLocalDnsIP() {
        return this.f106277at;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        MediaInfo mediaInfo = new MediaInfo();
        mediaInfo.mMediaPlayerName = "ksyplayer";
        String str_getVideoCodecInfo = _getVideoCodecInfo();
        if (!TextUtils.isEmpty(str_getVideoCodecInfo)) {
            String[] strArrSplit = str_getVideoCodecInfo.split(",");
            if (strArrSplit.length >= 2) {
                mediaInfo.mVideoDecoder = strArrSplit[0];
                mediaInfo.mVideoDecoderImpl = strArrSplit[1];
            } else if (strArrSplit.length >= 1) {
                mediaInfo.mVideoDecoder = strArrSplit[0];
                mediaInfo.mVideoDecoderImpl = "";
            }
        }
        String str_getAudioCodecInfo = _getAudioCodecInfo();
        if (!TextUtils.isEmpty(str_getAudioCodecInfo)) {
            String[] strArrSplit2 = str_getAudioCodecInfo.split(",");
            if (strArrSplit2.length >= 2) {
                mediaInfo.mAudioDecoder = strArrSplit2[0];
                mediaInfo.mAudioDecoderImpl = strArrSplit2[1];
            } else if (strArrSplit2.length >= 1) {
                mediaInfo.mAudioDecoder = strArrSplit2[0];
                mediaInfo.mAudioDecoderImpl = "";
            }
        }
        try {
            mediaInfo.mMeta = KSYMediaMeta.parse(getMediaMeta());
            return mediaInfo;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return mediaInfo;
        }
    }

    public Bundle getMediaMeta() {
        if (this.f106269al) {
            return _getMediaMeta();
        }
        return null;
    }

    public Bitmap getScreenShot() {
        int i11;
        int i12 = this.f106241Z;
        if (i12 <= 0 || (i11 = this.f106258aa) <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i11, Bitmap.Config.RGB_565);
        _getScreenShot(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public float getSpeed() {
        return _getPropertyFloat(10003, 0.0f);
    }

    public long getStreamStartTime() {
        return _getPropertyLong(f106202O, 0L);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public KSYTrackInfo[] getTrackInfo() {
        KSYMediaMeta kSYMediaMeta;
        Bundle mediaMeta = getMediaMeta();
        if (mediaMeta == null || (kSYMediaMeta = KSYMediaMeta.parse(mediaMeta)) == null || kSYMediaMeta.mStreams == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<KSYMediaMeta.KSYStreamMeta> it = kSYMediaMeta.mStreams.iterator();
        while (it.hasNext()) {
            KSYMediaMeta.KSYStreamMeta next = it.next();
            KSYTrackInfo kSYTrackInfo = new KSYTrackInfo(next);
            if (next.mType.equalsIgnoreCase("video")) {
                kSYTrackInfo.setTrackType(1);
            } else if (next.mType.equalsIgnoreCase("audio")) {
                kSYTrackInfo.setTrackType(2);
            } else if (next.mType.equalsIgnoreCase("subtitle")) {
                kSYTrackInfo.setTrackType(3);
            } else if (next.mType.equalsIgnoreCase(KSYMediaMeta.IJKM_VAL_TYPE__EXTERNAL_TIMED_TEXT)) {
                kSYTrackInfo.setTrackType(100);
            }
            kSYTrackInfo.setTrackIndex(next.mIndex);
            arrayList.add(kSYTrackInfo);
        }
        return (KSYTrackInfo[]) arrayList.toArray(new KSYTrackInfo[arrayList.size()]);
    }

    public long getVideoCachedBytes() {
        return _getPropertyLong(20007, 0L);
    }

    public long getVideoCachedDuration() {
        return _getPropertyLong(20005, 0L);
    }

    public long getVideoCachedPackets() {
        return _getPropertyLong(20009, 0L);
    }

    public float getVideoDecodeFramesPerSecond() {
        return _getPropertyFloat(10001, 0.0f);
    }

    public int getVideoDecoder() {
        return (int) _getPropertyLong(20003, 0L);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.f106258aa;
    }

    public float getVideoOutputFramesPerSecond() {
        return _getPropertyFloat(10002, 0.0f);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return this.f106260ac;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return this.f106259ab;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.f106241Z;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        int iOrdinal = this.f106275ar.ordinal();
        EnumC28224g enumC28224g = EnumC28224g.STATE_PAUSED;
        if (iOrdinal < enumC28224g.ordinal()) {
            this.f106263af = System.currentTimeMillis();
        }
        m113461a(false);
        _pause();
        this.f106275ar = enumC28224g;
    }

    public void prepareSourceList(String str, boolean z11) {
        if (z11) {
            _setDataSourceList(str);
            _prepareAsync();
            this.f106275ar = EnumC28224g.STATE_PREPARING;
        } else {
            HandlerC28219b handlerC28219b = this.f106237V;
            if (handlerC28219b != null) {
                handlerC28219b.obtainMessage(100, IMediaPlayer.MEDIA_ERROR_INVALID_URL, 0).sendToTarget();
            }
        }
    }

    public void reload(String str, boolean z11, KSYReloadMode kSYReloadMode) throws IllegalStateException {
        _reload(str, z11, kSYReloadMode.ordinal());
    }

    public void seekTo(long j11, boolean z11) throws IllegalStateException {
        _seekTo(j11, z11);
    }

    public void setBufferSize(int i11) {
        if (i11 <= 0) {
            i11 = 0;
        }
        _setBufferSize(i11);
    }

    public void setBufferTimeMax(float f11) {
        this.f106279av = f11;
        _setPropertyFloat(40003, f11);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a A[PHI: r1
  0x009a: PHI (r1v11 android.content.res.AssetFileDescriptor) = (r1v9 android.content.res.AssetFileDescriptor), (r1v12 android.content.res.AssetFileDescriptor) binds: [B:48:0x009e, B:46:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    @Override // com.ksyun.media.player.IMediaPlayer
    @TargetApi(14)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setDataSource(Context context, Uri uri, Map<String, String> map) throws Throwable {
        Throwable th2;
        String scheme = uri.getScheme();
        if ("file".equals(scheme)) {
            setDataSource(uri.getPath());
            return;
        }
        if ("content".equals(scheme) && "settings".equals(uri.getAuthority()) && (uri = RingtoneManager.getActualDefaultRingtoneUri(context, RingtoneManager.getDefaultType(uri))) == null) {
            throw new FileNotFoundException("Failed to resolve default ringtone");
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = null;
        try {
            assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return;
                }
                return;
            }
            if (assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength() < 0) {
                try {
                    setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                } catch (IOException unused) {
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    }
                    Log.d(f106208d, "Couldn't open file on client side, trying server side");
                    setDataSource(uri.toString(), map);
                    return;
                } catch (SecurityException unused2) {
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    }
                    Log.d(f106208d, "Couldn't open file on client side, trying server side");
                    setDataSource(uri.toString(), map);
                    return;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    }
                }
            } else {
                try {
                    setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor(), assetFileDescriptorOpenAssetFileDescriptor.getStartOffset(), assetFileDescriptorOpenAssetFileDescriptor.getDeclaredLength());
                } catch (IOException unused3) {
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    }
                    Log.d(f106208d, "Couldn't open file on client side, trying server side");
                    setDataSource(uri.toString(), map);
                    return;
                } catch (SecurityException unused4) {
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    }
                    Log.d(f106208d, "Couldn't open file on client side, trying server side");
                    setDataSource(uri.toString(), map);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        throw th2;
                    }
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    throw th2;
                }
            }
            assetFileDescriptorOpenAssetFileDescriptor.close();
        } catch (IOException unused5) {
        } catch (SecurityException unused6) {
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public void setDecodeMode(KSYDecodeMode kSYDecodeMode) {
        int i11 = C282171.f106284a[kSYDecodeMode.ordinal()];
        if (i11 == 1) {
            this.f106280aw = C28264d.f106600ap;
        } else if (i11 == 2 || i11 == 3) {
            this.f106280aw = C28264d.f106599ao;
        }
        _setDecodeMode(kSYDecodeMode.ordinal());
    }

    public void setDeinterlaceMode(KSYDeinterlaceMode kSYDeinterlaceMode) {
        if (kSYDeinterlaceMode == KSYDeinterlaceMode.KSY_Deinterlace_Close || kSYDeinterlaceMode == KSYDeinterlaceMode.KSY_Deinterlace_Auto) {
            native_enableDeinterlace(false);
        } else {
            native_enableDeinterlace(true);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        this.f106236U = surfaceHolder;
        _setVideoSurface(surfaceHolder != null ? surfaceHolder.getSurface() : null);
        m113467d();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setLooping(boolean z11) {
        int i11 = !z11 ? 1 : 0;
        setOption(4, "loop", i11);
        _setLoopCount(i11);
    }

    public void setOnAudioPCMAvailableListener(OnAudioPCMListener onAudioPCMListener) {
        if (this.f106256aQ == null) {
            this.f106256aQ = ByteBuffer.allocate(176000);
        }
        if (onAudioPCMListener != null) {
            native_setPCMBuffer(getMediaPlayer(), this.f106256aQ);
        } else {
            native_setPCMBuffer(getMediaPlayer(), null);
        }
        synchronized (this.f106248aG) {
            this.f106255aP = onAudioPCMListener;
        }
    }

    public void setOnControlMessageListener(InterfaceC28221d interfaceC28221d) {
        this.f106251aL = interfaceC28221d;
    }

    public void setOnMediaCodecSelectListener(InterfaceC28222e interfaceC28222e) {
        this.f106253aN = interfaceC28222e;
    }

    public void setOnNativeInvokeListener(InterfaceC28223f interfaceC28223f) {
        this.f106252aM = interfaceC28223f;
    }

    public void setOnVideoTextureListener(OnVideoTextureListener onVideoTextureListener) {
        this.f106254aO = onVideoTextureListener;
    }

    public void setOption(int i11, String str, long j11) {
        _setOption(i11, str, j11);
    }

    public void setPlayableRanges(long j11, long j12) {
        if ((j11 >= 0 || j12 >= 0) && (j12 <= 0 || j11 <= j12)) {
            native_setPlayableRanges(j11, j12);
            return;
        }
        throw new IllegalArgumentException("Wrong Input Arguments, start time:" + j11 + ", end time:" + j12);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z11) {
        if (this.f106239X != z11) {
            if (z11 && this.f106236U == null) {
                C28258a.m113622c(f106208d, "setScreenOnWhilePlaying(true) is ineffective without a SurfaceHolder");
            }
            this.f106239X = z11;
            m113467d();
        }
    }

    public void setSpeed(float f11) {
        _setPropertyFloat(10003, f11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        if (this.f106239X && surface != null) {
            C28258a.m113622c(f106208d, "setScreenOnWhilePlaying(true) is ineffective for Surface");
        }
        this.f106236U = null;
        _setVideoSurface(surface);
        m113467d();
    }

    public void setTimeout(int i11, int i12) {
        if (i11 > 0 && i12 > 0) {
            this.f106245aD = i11;
            _setTimeout(i11, i12);
            return;
        }
        Log.w(f106208d, "Wrong parameters, prepareTimeout:" + i11 + ", readTimeout:" + i12);
    }

    public void setVideoOffset(float f11, float f12) {
        if (f11 < -1.0f) {
            f11 = -1.0f;
        }
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (f12 < -1.0f) {
            f12 = -1.0f;
        }
        native_setVideoOffset(f11, f12 <= 1.0f ? f12 : 1.0f);
    }

    public void setVideoRawDataListener(OnVideoRawDataListener onVideoRawDataListener) {
        if (onVideoRawDataListener == null) {
            native_enableVideoRawDataCallback(false);
        } else {
            native_enableVideoRawDataCallback(true);
        }
        synchronized (this.f106247aF) {
            this.f106257aR = onVideoRawDataListener;
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    @SuppressLint({"Wakelock"})
    public void setWakeMode(Context context, int i11) {
        boolean z11;
        PowerManager.WakeLock wakeLock = this.f106238W;
        if (wakeLock != null) {
            if (wakeLock.isHeld()) {
                this.f106238W.release();
                z11 = true;
            } else {
                z11 = false;
            }
            this.f106238W = null;
        } else {
            z11 = false;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(i11 | 536870912, KSYMediaPlayer.class.getName());
        this.f106238W = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        if (z11) {
            this.f106238W.acquire();
        }
    }

    public void shouldAutoPlay(boolean z11) {
        setOption(4, "start-on-prepared", z11 ? 1L : 0L);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        int iOrdinal = this.f106275ar.ordinal();
        EnumC28224g enumC28224g = EnumC28224g.STATE_PAUSED;
        if (iOrdinal == enumC28224g.ordinal()) {
            this.f106262ae += (int) (System.currentTimeMillis() - this.f106263af);
        }
        m113461a(true);
        _start();
        EnumC28224g enumC28224g2 = this.f106275ar;
        if (enumC28224g2 == EnumC28224g.STATE_PREPARED || enumC28224g2 == enumC28224g) {
            this.f106275ar = EnumC28224g.STATE_PLAYING;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public static int checkMediaCodecSupportedResolution(MediaCodecInfo mediaCodecInfo, String str, int i11, int i12) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        if (!videoCapabilities.getSupportedWidths().contains((Range<Integer>) Integer.valueOf(i11)) || !videoCapabilities.getSupportedHeights().contains((Range<Integer>) Integer.valueOf(i12))) {
            return -1;
        }
        return 0;
    }

    public static String getColorFormatName(int i11) {
        return _getColorFormatName(i11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void addTimedTextSource(String str) {
        if (!TextUtils.isEmpty(str)) {
            native_addTimedTextSource(str);
            return;
        }
        throw new IllegalArgumentException("Wrong Input Argument, path can't be NULL!");
    }

    public void addVideoRawBuffer(byte[] bArr) {
        native_addVideoRawBuffer(bArr);
    }

    @TargetApi(14)
    public SurfaceTexture createSurfaceTexture() {
        this.f106249aH = C28287a.m113716a(36197);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f106249aH);
        surfaceTexture.setOnFrameAvailableListener(this.f106250aI);
        return surfaceTexture;
    }

    public void enableFastPlayMode(boolean z11) {
        native_enableFastPlayMode(z11);
    }

    public void finalize() throws Throwable {
        super.finalize();
        native_finalize();
    }

    public float getBufferTimeMax() {
        return _getPropertyFloat(40003, 0.0f);
    }

    public long getDecodedDataSize() {
        return _getPropertyLong(f106228x, 0L);
    }

    public long getDownloadDataSize() {
        return _getPropertyLong(f106229y, 0L);
    }

    public String getServerAddress() {
        return _getPropertyString(50001);
    }

    public KSYQosInfo getStreamQosInfo() {
        Bundle bundle_getQosInfo = _getQosInfo();
        if (bundle_getQosInfo != null && this.f106269al) {
            KSYQosInfo kSYQosInfo = new KSYQosInfo();
            kSYQosInfo.audioBufferByteLength = bundle_getQosInfo.getInt(KSYQosInfo.AUDIO_BUFFER_BYTE, 0);
            kSYQosInfo.audioBufferTimeLength = bundle_getQosInfo.getInt(KSYQosInfo.AUDIO_BUFFER_TIME, 0);
            kSYQosInfo.audioTotalDataSize = bundle_getQosInfo.getLong(KSYQosInfo.AUDIO_TOTAL_DATA_SIZE, 0L);
            kSYQosInfo.videoBufferByteLength = bundle_getQosInfo.getInt(KSYQosInfo.VIDEO_BUFFER_BYTE, 0);
            kSYQosInfo.videoBufferTimeLength = bundle_getQosInfo.getInt(KSYQosInfo.VIDEO_BUFFER_TIME, 0);
            kSYQosInfo.videoTotalDataSize = bundle_getQosInfo.getLong(KSYQosInfo.VIDEO_TOTAL_DATA_SIZE, 0L);
            kSYQosInfo.totalDataSize = bundle_getQosInfo.getLong(KSYQosInfo.TOTAL_DATA_BYTES, 0L);
            return kSYQosInfo;
        }
        return null;
    }

    public void initRecorderMuxer(String str, int i11, int i12) {
        native_initRecorder(str, i11, i12);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public boolean isLooping() {
        if (_getLoopCount() != 1) {
            return true;
        }
        return false;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        m113459a();
        setOption(1, "user-agent", m113468e());
        C28263c.m113633a().m113635a(this.f106235T, this.f106237V, getVersion());
        this.f106272ao = C28289c.m113724b(this.f106271an + String.valueOf(System.currentTimeMillis()));
        this.f106274aq = C28289c.m113724b(this.f106271an + String.valueOf(System.currentTimeMillis()) + C28289c.m113720a(this.f106235T));
        this.f106267aj = System.currentTimeMillis();
        this.f106268ak = false;
        List<String> list = this.f106244aC;
        if (list != null && !list.isEmpty()) {
            this.f106246aE.m113697a(this.f106245aD);
            this.f106246aE.m113698a(this, this.f106267aj);
        } else {
            _prepareAsync();
            this.f106275ar = EnumC28224g.STATE_PREPARING;
        }
    }

    @Override // com.ksyun.media.player.AbstractC28252a
    public void resetListeners() {
        super.resetListeners();
        this.f106253aN = null;
        this.f106256aQ = null;
    }

    public boolean setMirror(boolean z11) {
        return _setMirror(z11);
    }

    public void setPlayerMute(int i11) {
        _setPlayerMute(i11);
    }

    public boolean setRotateDegree(int i11) {
        return _setRotateDegree(i11);
    }

    public void setVideoScalingMode(int i11) {
        _setVideoScalingMode(i11);
    }

    @TargetApi(16)
    /* renamed from: c */
    private String m113466c(String str) {
        String[] supportedTypes;
        C28268f c28268fM113655a;
        String str2 = this.f106281ay;
        if (str2 != null) {
            return str2;
        }
        new ArrayList();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i11 = 0; i11 < codecCount; i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (!codecInfoAt.isEncoder() && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                for (String str3 : supportedTypes) {
                    if (!TextUtils.isEmpty(str3) && ((str3.equalsIgnoreCase("video/avc") || str3.equalsIgnoreCase("video/hevc")) && (c28268fM113655a = C28268f.m113655a(codecInfoAt, str3)) != null && c28268fM113655a.f106688j != 200)) {
                        String name = codecInfoAt.getName();
                        if (str != null && str.equalsIgnoreCase(name)) {
                            name = name + "*";
                        }
                        if (!name.isEmpty()) {
                            String str4 = this.f106281ay;
                            if (str4 == null) {
                                this.f106281ay = name;
                            } else if (str4.isEmpty()) {
                                this.f106281ay = name;
                            } else {
                                this.f106281ay += "," + name;
                            }
                        }
                    }
                }
            }
        }
        return this.f106281ay;
    }

    /* renamed from: b */
    private void m113464b(String str) {
        _setPropertyString(f106189B, str);
    }

    @TargetApi(13)
    /* renamed from: a */
    private int m113458a(FileDescriptor fileDescriptor) throws IllegalStateException, IOException, IllegalArgumentException {
        return ParcelFileDescriptor.dup(fileDescriptor).getFd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Wakelock"})
    /* renamed from: a */
    public void m113461a(boolean z11) {
        PowerManager.WakeLock wakeLock = this.f106238W;
        if (wakeLock != null) {
            if (z11 && !wakeLock.isHeld()) {
                this.f106238W.acquire();
            } else if (!z11 && this.f106238W.isHeld()) {
                this.f106238W.release();
            }
        }
        this.f106240Y = z11;
        m113467d();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f106271an = str;
        _setDataSource(str, null, null);
        this.f106275ar = EnumC28224g.STATE_INITIALIZED;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setAudioStreamType(int i11) {
    }

    public void setDataSource(String str, Map<String, String> map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append(Constants.COLON_SEPARATOR);
                if (!TextUtils.isEmpty(entry.getValue())) {
                    sb2.append(" " + entry.getValue());
                }
                sb2.append("\r\n");
                setOption(1, "headers", sb2.toString());
            }
        }
        setDataSource(str);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setKeepInBackground(boolean z11) {
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setLogEnabled(boolean z11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113462a(boolean z11, int i11) {
        String str = this.f106271an;
        if ((str == null || str.startsWith("http")) && !this.f106278au) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f106267aj;
            int i12 = (int) (jCurrentTimeMillis2 / 1000);
            synchronized (this.f106242aA) {
                try {
                    if (this.f106243aB) {
                        return;
                    }
                    long downloadDataSize = getDownloadDataSize();
                    String serverAddress = getServerAddress();
                    int i13 = (int) ((downloadDataSize * 1000) / jCurrentTimeMillis2);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("domain", new URL(this.f106271an).getHost());
                        jSONObject.put("_id", this.f106270am.toString());
                        jSONObject.put("type", 100);
                        jSONObject.put("body_type", C28264d.f106603as);
                        jSONObject.put("action_id", this.f106272ao);
                        jSONObject.put(C28264d.f106571N, 0);
                        jSONObject.put("date", jCurrentTimeMillis);
                        jSONObject.put(C28264d.f106573P, i12);
                        jSONObject.put(C28264d.f106574Q, i13);
                        jSONObject.put("serverIp", serverAddress);
                        jSONObject.put(C28264d.f106561D, this.f106276as);
                        jSONObject.put(C28264d.f106563F, this.f106277at);
                        jSONObject.put("platform", "android");
                        jSONObject.put("os_ver", Build.VERSION.RELEASE);
                        jSONObject.put("dev_model", Build.MODEL);
                        jSONObject.put(C28264d.f106619o, this.f106274aq);
                        if (!TextUtils.isEmpty(this.f106273ap)) {
                            jSONObject.put("streamId", this.f106273ap);
                        } else {
                            jSONObject.put("streamId", "");
                        }
                        jSONObject.put("net_type", C28289c.m113726d(this.f106235T));
                        KSYMediaMeta kSYMediaMeta = this.f106283c;
                        if (kSYMediaMeta != null) {
                            jSONObject.put("connectDt", kSYMediaMeta.getConnectTime());
                            jSONObject.put(C28264d.f106576S, this.f106283c.getFirstDataTime());
                            jSONObject.put(C28264d.f106575R, this.f106283c.getAnalyzeDnsTime());
                            jSONObject.put(C28264d.f106577T, this.f106283c.getHttpCode());
                        } else if (i11 > 0) {
                            jSONObject.put(C28264d.f106577T, i11);
                        }
                        jSONObject.put(C28264d.f106570M, jSONObject.length() + 1);
                    } catch (MalformedURLException e11) {
                        e11.printStackTrace();
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                    C28263c.m113633a().m113639a(jSONObject, z11);
                    if (this.f106269al) {
                        notifyOnLogEvent(jSONObject.toString());
                    }
                    this.f106278au = true;
                } finally {
                }
            }
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    @TargetApi(13)
    public void setDataSource(FileDescriptor fileDescriptor) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f106271an = fileDescriptor.toString();
        _setDataSourceFd(m113458a(fileDescriptor), 0L, 0L);
        this.f106275ar = EnumC28224g.STATE_INITIALIZED;
    }

    public void setDataSource(FileDescriptor fileDescriptor, long j11, long j12) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f106271an = fileDescriptor.toString();
        _setDataSourceFd(m113458a(fileDescriptor), j11, j12);
        this.f106275ar = EnumC28224g.STATE_INITIALIZED;
    }

    public void setDataSource(List<String> list, Map<String, String> map) throws IllegalStateException, IOException, IllegalArgumentException {
        if (list != null && !list.isEmpty()) {
            if (this.f106246aE == null) {
                this.f106246aE = new C28285d();
            }
            if (this.f106244aC == null) {
                this.f106244aC = new ArrayList();
            }
            this.f106244aC.clear();
            this.f106244aC.addAll(list);
            this.f106271an = this.f106244aC.get(0);
            if (map != null && !map.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    sb2.append(entry.getKey());
                    sb2.append(Constants.COLON_SEPARATOR);
                    if (!TextUtils.isEmpty(entry.getValue())) {
                        sb2.append(" " + entry.getValue());
                    }
                    sb2.append("\r\n");
                }
                setOption(1, "headers", sb2.toString());
            }
            this.f106246aE.m113699a(this.f106244aC, map);
            return;
        }
        throw new IllegalArgumentException("Empty Input Source List.");
    }

    @Override // com.ksyun.media.player.AbstractC28252a, com.ksyun.media.player.IMediaPlayer
    public void setDataSource(IMediaDataSource iMediaDataSource) throws IllegalStateException, SecurityException, IllegalArgumentException {
        _setDataSource(iMediaDataSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113460a(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f106276as = jSONObject.getString("ClientIP");
                this.f106277at = jSONObject.getString("LocalDnsIP");
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        this.f106237V.obtainMessage(501, 2, 0).sendToTarget();
    }
}
