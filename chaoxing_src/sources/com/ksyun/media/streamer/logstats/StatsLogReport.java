package com.ksyun.media.streamer.logstats;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.ksy.statlibrary.interval.IntervalResultListener;
import com.ksy.statlibrary.log.LogClient;
import com.ksy.statlibrary.log.LogParams;
import com.ksy.statlibrary.util.PreferenceUtil;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.ksyun.media.streamer.util.C28420a;
import com.ksyun.media.streamer.util.StringWrapper;
import com.ksyun.media.streamer.util.TimeDeltaUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StatsLogReport {
    public static final int ERROR_MODEL_TYPE_AUDIOCAPTURE = 1;
    public static final int ERROR_MODEL_TYPE_CAMERACAPTURE = 2;
    public static final int ERROR_MODEL_TYPE_ENCODE_AUDIO = 3;
    public static final int ERROR_MODEL_TYPE_ENCODE_VIDEO = 4;
    public static final int ERROR_MODEL_TYPE_PUBLISH = 5;

    /* renamed from: aj */
    private static StatsLogReport f107853aj = null;

    /* renamed from: b */
    private static final int f107854b = 44100;

    /* renamed from: f */
    private static final int f107855f = 0;

    /* renamed from: g */
    private static final int f107856g = 1;

    /* renamed from: h */
    private static final int f107857h = 2;

    /* renamed from: B */
    private float f107859B;

    /* renamed from: C */
    private int f107860C;

    /* renamed from: D */
    private int f107861D;

    /* renamed from: E */
    private int f107862E;

    /* renamed from: F */
    private int f107863F;

    /* renamed from: G */
    private int f107864G;

    /* renamed from: H */
    private int f107865H;

    /* renamed from: K */
    private int f107868K;

    /* renamed from: L */
    private int f107869L;

    /* renamed from: N */
    private int f107871N;

    /* renamed from: P */
    private int f107873P;

    /* renamed from: R */
    private int f107875R;

    /* renamed from: S */
    private float f107876S;

    /* renamed from: T */
    private String f107877T;

    /* renamed from: U */
    private int f107878U;

    /* renamed from: V */
    private String f107879V;

    /* renamed from: W */
    private long f107880W;

    /* renamed from: X */
    private int f107881X;

    /* renamed from: Y */
    private int f107882Y;

    /* renamed from: Z */
    private int f107883Z;

    /* renamed from: aa */
    private int f107885aa;

    /* renamed from: ab */
    private float f107886ab;

    /* renamed from: e */
    private Thread f107897e;

    /* renamed from: j */
    private String f107899j;

    /* renamed from: k */
    private String f107900k;

    /* renamed from: l */
    private String f107901l;

    /* renamed from: m */
    private String f107902m;

    /* renamed from: n */
    private volatile boolean f107903n;

    /* renamed from: o */
    private volatile boolean f107904o;

    /* renamed from: q */
    private JSONObject f107906q;

    /* renamed from: r */
    private C28408d f107907r;

    /* renamed from: s */
    private Timer f107908s;

    /* renamed from: w */
    private OnLogEventListener f107912w;

    /* renamed from: x */
    private int f107913x;

    /* renamed from: z */
    private boolean f107915z;

    /* renamed from: c */
    private final String f107895c = "StatsLogReport";

    /* renamed from: i */
    private volatile int f107898i = 0;

    /* renamed from: p */
    private StringBuffer f107905p = new StringBuffer();

    /* renamed from: u */
    private boolean f107910u = true;

    /* renamed from: v */
    private boolean f107911v = false;

    /* renamed from: y */
    private boolean f107914y = true;

    /* renamed from: A */
    private boolean f107858A = false;

    /* renamed from: I */
    private String f107866I = "0x0";

    /* renamed from: J */
    private String f107867J = "UNKNOWN";

    /* renamed from: M */
    private String f107870M = "UNKNOWN";

    /* renamed from: O */
    private String f107872O = "UNKNOWN";

    /* renamed from: Q */
    private String f107874Q = "UNKNOWN";

    /* renamed from: ac */
    private int f107887ac = 9999;

    /* renamed from: ad */
    private long f107888ad = 0;

    /* renamed from: ae */
    private int f107889ae = 0;

    /* renamed from: af */
    private int f107890af = 0;

    /* renamed from: ag */
    private int f107891ag = 0;

    /* renamed from: ah */
    private int f107892ah = 0;

    /* renamed from: ai */
    private boolean f107893ai = false;

    /* renamed from: a */
    Runnable f107884a = new Runnable() { // from class: com.ksyun.media.streamer.logstats.StatsLogReport.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (StatsLogReport.this.f107909t == null) {
                Log.i("StatsLogReport", "init log client failed because the context is null");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Log.i("StatsLogReport", "init log client begin");
            JSONObject jSONObjectM114368a = C28405a.m114368a(StatsLogReport.this.f107909t);
            if (StatsLogReport.this.f107911v) {
                Log.i("StatsLogReport", "***initLog header : " + jSONObjectM114368a.toString());
            }
            LogClient.getInstance(StatsLogReport.this.f107909t).addReportParam(new LogParams(jSONObjectM114368a, StatsLogReport.this.f107896d.getStringInfo(StringWrapper.LOG_ACCESS_KEY), StatsLogReport.this.f107896d.getStringInfo(StringWrapper.LOG_SECRET_KEY), C28407c.m114434a()));
            StatsLogReport.this.m114337b(jSONObjectM114368a.toString());
            LogClient.getInstance(StatsLogReport.this.f107909t).sendIntervalRequest(StatsLogReport.this.f107894ak, C28407c.m114434a());
            LogClient.getInstance(StatsLogReport.this.f107909t).start();
            StatsLogReport.this.f107898i = 2;
            Log.i("StatsLogReport", "init log cleint end");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* renamed from: ak */
    private IntervalResultListener f107894ak = new IntervalResultListener() { // from class: com.ksyun.media.streamer.logstats.StatsLogReport.2
        @Override // com.ksy.statlibrary.interval.IntervalResultListener
        public void onGetIntervalFailure(int i11, String str) {
            Log.w("StatsLogReport", "get interval failed retCode:" + i11);
            StatsLogReport.this.f107887ac = 9999;
        }

        @Override // com.ksy.statlibrary.interval.IntervalResultListener
        public void onGetIntervalSuccess(int i11, int i12) {
            if (i11 == 0) {
                Log.d("StatsLogReport", "get interval from server: " + i12);
            } else if (i11 == -1000) {
                Log.d("StatsLogReport", "get interval from local sharepreference : " + i12);
            }
            StatsLogReport.this.f107887ac = i12;
        }
    };

    /* renamed from: d */
    private StringWrapper f107896d = StringWrapper.getInstance();

    /* renamed from: t */
    private Context f107909t = C28420a.m114520a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnLogEventListener {
        void onLogEvent(StringBuilder sb2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.streamer.logstats.StatsLogReport$a */
    public class AsyncTaskC28404a extends AsyncTask<String, Void, Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private AsyncTaskC28404a() {
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(String[] strArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(strArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        /* JADX WARN: Not initialized variable reg: 1, insn: 0x0045: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:12:0x0045 */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Void doInBackground2(String... strArr) throws Throwable {
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2;
            NBSRunnableInstrumentation.preRunMethod(this);
            int responseCode = -1;
            HttpURLConnection httpURLConnection3 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(StatsConstant.REQUEST_URL).openConnection());
                    try {
                        httpURLConnection.setConnectTimeout(5000);
                        responseCode = httpURLConnection.getResponseCode();
                        if (responseCode == 200) {
                            InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                            StringBuilder sb2 = new StringBuilder("");
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                            }
                            StatsLogReport.this.m114328a(sb2.toString());
                            inputStreamReader.close();
                            bufferedReader.close();
                        }
                        httpURLConnection.disconnect();
                    } catch (MalformedURLException e11) {
                        e = e11;
                        e.printStackTrace();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        Log.i("StatsLogReport", "dns check result:" + responseCode);
                        StatsLogReport.this.m114349f();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    } catch (IOException e12) {
                        e = e12;
                        e.printStackTrace();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        Log.i("StatsLogReport", "dns check result:" + responseCode);
                        StatsLogReport.this.m114349f();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection3 = httpURLConnection2;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
                }
            } catch (MalformedURLException e13) {
                e = e13;
                httpURLConnection = null;
            } catch (IOException e14) {
                e = e14;
                httpURLConnection = null;
            } catch (Throwable th3) {
                th = th3;
                if (httpURLConnection3 != null) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th;
            }
            httpURLConnection.disconnect();
            Log.i("StatsLogReport", "dns check result:" + responseCode);
            StatsLogReport.this.m114349f();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: a */
    private boolean m114333a(int i11, int i12) {
        return i11 >= 80 || i12 >= 30;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void reportError(int i11, int i12) {
        int i13;
        this.f107893ai = true;
        if (this.f107898i == 2) {
            if (i12 == 1) {
                i13 = (i11 == -2005 || i11 != -2003) ? -2005 : -2003;
            } else if (i12 == 2) {
                i13 = i11 != -2006 ? i11 != -2002 ? -2001 : -2002 : -2006;
            } else if (i12 == 3) {
                i13 = i11 != -1002 ? StreamerConstants.KSY_STREAMER_AUDIO_ENCODER_ERROR_UNKNOWN : -1008;
            } else if (i12 == 4) {
                i13 = i11 != -1002 ? -1003 : -1004;
            } else if (i12 == 5) {
                if (i11 == -3020) {
                    i13 = -1007;
                } else if (i11 != -2004) {
                    switch (i11) {
                        case -3012:
                            i13 = -1010;
                            break;
                        case -3011:
                            i13 = StreamerConstants.KSY_STREAMER_ERROR_CONNECT_FAILED;
                            break;
                        case -3010:
                            i13 = StreamerConstants.KSY_STREAMER_ERROR_DNS_PARSE_FAILED;
                            break;
                        default:
                            i13 = i11;
                            break;
                    }
                } else {
                    i13 = -2004;
                }
            }
            C28406b.m114396a().m114432v();
            JSONObject jSONObjectM114342c = m114342c(C28405a.m114374a(this.f107877T, this.f107900k, this.f107899j, this.f107909t, i13, this.f107879V, m114352h()));
            if (this.f107911v) {
                Log.i("StatsLogReport", "***reportError : " + jSONObjectM114342c.toString());
            }
            m114339b(jSONObjectM114342c, false);
        }
    }

    public synchronized void setContext(Context context) {
        if (context != null) {
            if (this.f107909t == null) {
                this.f107909t = context;
                m114357j();
            }
        }
    }

    public void startRecordSuccess() {
        this.f107904o = true;
        if (this.f107903n) {
            updateFunctionPoint(StatsConstant.FUNCTION_STREAMERRECORDER);
        }
    }

    public void stopRecord() {
        this.f107904o = false;
    }

    /* renamed from: c */
    private void m114343c() {
        if (this.f107908s == null) {
            Timer timer = new Timer("NetworkStatusStat");
            this.f107908s = timer;
            timer.schedule(new TimerTask() { // from class: com.ksyun.media.streamer.logstats.StatsLogReport.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (StatsLogReport.this.f107903n) {
                        C28406b.m114396a().m114413e();
                        C28406b.m114396a().m114407c();
                        if (C28406b.m114396a().m114415f() % 5 == 0 && StatsLogReport.this.f107903n) {
                            StatsLogReport.this.m114339b(C28405a.m114371a(StatsLogReport.this.f107900k, StatsLogReport.this.f107899j, StatsLogReport.this.f107878U, StatsLogReport.this.f107880W, StatsLogReport.this.f107881X, StatsLogReport.this.f107882Y, StatsLogReport.this.m114352h()), false);
                        }
                    }
                }
            }, 300L, 1000L);
        }
    }

    /* renamed from: d */
    private void m114345d() {
        Timer timer = this.f107908s;
        if (timer != null) {
            timer.cancel();
            this.f107908s = null;
        }
    }

    /* renamed from: e */
    private synchronized void m114346e() {
        Log.i("StatsLogReport", "begin dns check");
        new AsyncTaskC28404a().execute(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m114349f() {
        int i11 = this.f107883Z;
        int i12 = this.f107885aa;
        m114339b(C28405a.m114373a(this.f107900k, this.f107899j, this.f107902m, i11, i12, m114352h()), m114333a(i11, i12));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m114351g() {
        int i11 = this.f107868K;
        if (i11 == 1) {
            this.f107867J = StatsConstant.ENCODE_SOFT264;
            int i12 = this.f107869L;
            if (i12 == 1) {
                this.f107867J = StatsConstant.ENCODE_SOFT264;
            } else if (i12 == 2) {
                this.f107867J = StatsConstant.ENCODE_SOFT265;
            }
            int i13 = this.f107871N;
            if (i13 == 4) {
                this.f107870M = StatsConstant.AUDIO_ENCODE_PROFILE_SOFT_HE;
            } else if (i13 == 28) {
                this.f107870M = StatsConstant.AUDIO_ENCODE_PROFILE_SOFT_HEHE_V2;
            } else if (i13 == 1) {
                this.f107870M = StatsConstant.AUDIO_ENCODE_PROFILE_SOFT_LOW;
            }
        } else if (i11 == 2) {
            this.f107867J = StatsConstant.ENCODE_HARD264;
            int i14 = this.f107869L;
            if (i14 == 1) {
                this.f107867J = StatsConstant.ENCODE_HARD264;
            } else if (i14 == 2) {
                this.f107867J = StatsConstant.ENCODE_HARD265;
            }
            int i15 = this.f107871N;
            if (i15 == 4) {
                this.f107870M = StatsConstant.AUDIO_ENCODE_PROFILE_HARD_HE;
            } else if (i15 == 28) {
                this.f107870M = StatsConstant.AUDIO_ENCODE_PROFILE_HARD_HEHE_V2;
            } else if (i15 == 1) {
                this.f107870M = StatsConstant.AUDIO_ENCODE_PROFILE_HARD_LOW;
            }
        } else if (i11 == 3) {
        }
        if (i11 != 2) {
            int i16 = this.f107873P;
            if (i16 == 3) {
                this.f107872O = StatsConstant.ENCODE_PROFILE_LOWPOWER;
            } else if (i16 == 2) {
                this.f107872O = StatsConstant.ENCODE_PROFILE_BALANCE;
            } else if (i16 == 1) {
                this.f107872O = StatsConstant.ENCODE_PROFILE_HIGH;
            } else if (i16 == 0) {
                this.f107872O = "Default";
            }
        } else {
            this.f107872O = "UNKNOWN";
        }
        if (i11 == 2) {
            this.f107874Q = "UNKNOWN";
            return;
        }
        int i17 = this.f107875R;
        if (i17 == 0) {
            this.f107874Q = "Default";
        } else if (i17 == 2) {
            this.f107874Q = StatsConstant.ENCODE_SCENCE_GAME;
        } else if (i17 == 1) {
            this.f107874Q = StatsConstant.ENCODE_SCENCE_SHOWSELF;
        }
    }

    public static StatsLogReport getInstance() {
        if (f107853aj == null) {
            synchronized (StatsLogReport.class) {
                try {
                    if (f107853aj == null) {
                        f107853aj = new StatsLogReport();
                    }
                } finally {
                }
            }
        }
        return f107853aj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public long m114352h() {
        if (!this.f107903n) {
            return 0L;
        }
        long timeDelta = TimeDeltaUtil.getInstance().getTimeDelta();
        return System.currentTimeMillis() + (timeDelta != Long.MAX_VALUE ? timeDelta : 0L);
    }

    /* renamed from: i */
    private long m114354i() {
        long timeDelta = TimeDeltaUtil.getInstance().getTimeDelta();
        if (timeDelta == Long.MAX_VALUE) {
            timeDelta = 0;
        }
        return System.currentTimeMillis() + timeDelta;
    }

    /* renamed from: j */
    private void m114357j() {
        C28408d c28408d = this.f107907r;
        if (c28408d == null || c28408d.m114460b() == null) {
            this.f107907r = new C28408d(this.f107909t, this.f107896d);
        }
        m114335b();
    }

    /* renamed from: k */
    private void m114359k() {
        this.f107886ab = 0.0f;
        this.f107889ae = 0;
        this.f107890af = 0;
        this.f107888ad = 0L;
    }

    /* renamed from: l */
    private boolean m114361l() {
        return this.f107868K == 2;
    }

    public static void uninitInstance() {
        StatsLogReport statsLogReport = f107853aj;
        if (statsLogReport != null) {
            statsLogReport.m114325a();
            f107853aj = null;
        }
    }

    public void estBitrateDrop(int i11, long j11) {
        if (this.f107898i != 2) {
            Log.i("StatsLogReport", "the log client is not been init");
            return;
        }
        if (i11 < 0 || j11 < 0) {
            Log.w("StatsLogReport", "estBitrateRaise the input param is wrong. do not report. currentBitrate:" + i11 + "; estimateBandWidth:" + j11);
            return;
        }
        JSONObject jSONObjectM114376a = C28405a.m114376a(this.f107877T, this.f107900k, this.f107899j, this.f107909t, this.f107879V, false, i11, j11, this.f107863F, m114352h());
        if (jSONObjectM114376a == null) {
            if (this.f107911v) {
                Log.w("StatsLogReport", "***estBitrateDrop the wrong notify");
                return;
            }
            return;
        }
        JSONObject jSONObjectM114342c = m114342c(jSONObjectM114376a);
        if (this.f107911v) {
            Log.i("StatsLogReport", "***estBitrateDrop : " + jSONObjectM114342c.toString());
        }
        m114339b(jSONObjectM114342c, false);
    }

    public void estBitrateRaise(int i11, long j11) {
        if (this.f107898i != 2) {
            Log.i("StatsLogReport", "the log client is not been init");
            return;
        }
        if (i11 < 0 || j11 < 0) {
            Log.w("StatsLogReport", " estBitrateRaise the input param is wrong, do not report. currentBitrate:" + i11 + "; estimateBandWidth:" + j11);
            return;
        }
        JSONObject jSONObjectM114376a = C28405a.m114376a(this.f107877T, this.f107900k, this.f107899j, this.f107909t, this.f107879V, true, i11, j11, this.f107863F, m114352h());
        if (jSONObjectM114376a == null) {
            if (this.f107911v) {
                Log.w("StatsLogReport", "***estBitrateRaise the wrong notify");
                return;
            }
            return;
        }
        JSONObject jSONObjectM114342c = m114342c(jSONObjectM114376a);
        if (this.f107911v) {
            Log.i("StatsLogReport", "***estBitrateRaise : " + jSONObjectM114342c.toString());
        }
        m114339b(jSONObjectM114342c, false);
    }

    public boolean getEnableDebugLog() {
        return this.f107911v;
    }

    public long getLogInterval() {
        return this.f107887ac;
    }

    public void initLogReport(Context context) {
        this.f107909t = context;
        m114357j();
    }

    public boolean isPermitLogReport() {
        return this.f107910u;
    }

    public void setAudioBitrate(int i11) {
        this.f107865H = i11 / 1000;
    }

    public void setAudioChannels(int i11) {
        this.f107913x = i11;
    }

    public void setAudioEncodeProfile(int i11) {
        this.f107871N = i11;
    }

    public void setAudioFrameNum(int i11) {
        this.f107889ae = i11;
    }

    public void setAudioPts(long j11) {
        long j12;
        long j13;
        this.f107888ad = j11;
        if (this.f107903n && this.f107910u && TimeDeltaUtil.getInstance().getTimeDelta() != Long.MAX_VALUE) {
            if (C28406b.m114396a().m114429s() == 0) {
                C28406b.m114396a().m114409c(m114352h());
            }
            if (this.f107888ad - C28406b.m114396a().m114428r() < this.f107887ac || !this.f107903n) {
                return;
            }
            if (m114361l()) {
                j12 = this.f107889ae;
                j13 = 1024000;
            } else {
                j12 = this.f107889ae;
                j13 = 2048000;
            }
            m114339b(C28405a.m114369a(this.f107899j, this.f107888ad, (j12 * j13) / 44100, this.f107890af, this.f107892ah, this.f107891ag, m114352h()), false);
        }
    }

    public void setAudioSampleRateInHz(int i11) {
        this.f107864G = i11;
    }

    public void setAudioSendDelay(int i11) {
        this.f107891ag = i11;
    }

    public void setAutoAdjustVideoBitrate(boolean z11) {
        this.f107914y = z11;
    }

    public void setBwEstStrategy(int i11) {
        this.f107863F = i11;
    }

    public void setConnectTime(int i11) {
        this.f107885aa = i11;
    }

    public void setCurrentBitrate(float f11) {
        this.f107886ab = f11;
    }

    public void setDnsParseTime(int i11) {
        this.f107883Z = i11;
    }

    public void setEnableDebugLog(boolean z11) {
        this.f107911v = z11;
    }

    public void setEncodeDroppedFrameCount(int i11) {
        this.f107882Y = i11;
    }

    public void setEncodeFormat(int i11) {
        this.f107869L = i11;
    }

    public void setEncodeMethod(int i11) {
        this.f107868K = i11;
    }

    public void setEncodedFrames(long j11) {
        this.f107880W = j11;
    }

    public void setFrameRate(float f11) {
        this.f107876S = f11;
    }

    public void setIFrameIntervalSec(float f11) {
        this.f107859B = f11;
    }

    public void setInitVideoBitrate(int i11) {
        this.f107860C = i11 / 1000;
    }

    public void setIsFrontCameraMirror(boolean z11) {
        this.f107858A = z11;
    }

    public void setIsLandscape(boolean z11) {
        this.f107915z = z11;
    }

    public void setMaxVideoBitrate(int i11) {
        this.f107861D = i11 / 1000;
    }

    public void setMinVideoBitrate(int i11) {
        this.f107862E = i11 / 1000;
    }

    public void setOnLogEventListener(OnLogEventListener onLogEventListener) {
        this.f107912w = onLogEventListener;
    }

    public void setRtmpDroppedFrameCount(int i11) {
        this.f107881X = i11;
    }

    public void setRtmpHostIp(String str) {
        this.f107879V = str;
    }

    public void setTargetResolution(int i11, int i12) {
        this.f107866I = String.valueOf(i11) + "x" + String.valueOf(i12);
    }

    public void setUploadedKBytes(int i11) {
        this.f107878U = i11;
    }

    public void setUrl(String str) {
        this.f107877T = str;
    }

    public void setVideoEncodeDelay(int i11) {
        this.f107892ah = i11;
    }

    public void setVideoEncodeProfile(int i11) {
        this.f107873P = i11;
    }

    public void setVideoEncodeScence(int i11) {
        this.f107875R = i11;
    }

    public void setVideoFrameNum(int i11) {
        this.f107890af = i11;
    }

    public void startStreamSuccess() {
        if (this.f107898i != 2) {
            Log.i("StatsLogReport", "the log client is not been init or disable logreport");
            return;
        }
        this.f107903n = true;
        this.f107907r.m114459a();
        C28406b.m114396a().m114432v();
        C28406b.m114396a().m114402a(this.f107886ab);
        JSONObject jSONObjectM114342c = m114342c(C28405a.m114375a(this.f107877T, this.f107900k, this.f107899j, this.f107909t, this.f107879V, m114352h()));
        this.f107906q = jSONObjectM114342c;
        if (this.f107911v) {
            Log.i("StatsLogReport", "***startStreamSuccess : " + jSONObjectM114342c.toString());
        }
        m114339b(jSONObjectM114342c, false);
        if (this.f107910u) {
            m114343c();
            m114346e();
        }
        if (this.f107904o) {
            updateFunctionPoint(StatsConstant.FUNCTION_STREAMERRECORDER);
        }
    }

    public void stopStream() {
        Log.d("StatsLogReport", "stopStream :" + this.f107893ai);
        if (this.f107898i == 2) {
            this.f107906q = null;
            if (!this.f107893ai) {
                JSONObject jSONObjectM114342c = m114342c(C28405a.m114372a(this.f107900k, this.f107899j, this.f107909t, 0, this.f107878U, this.f107880W, this.f107881X, this.f107882Y, m114352h()));
                if (this.f107911v) {
                    Log.i("StatsLogReport", "***stopStream : " + jSONObjectM114342c.toString());
                }
                m114339b(jSONObjectM114342c, false);
            }
            m114345d();
            C28406b.m114396a().m114432v();
            m114359k();
            this.f107903n = false;
        }
        this.f107893ai = false;
    }

    public void updateAudioFilterType(String... strArr) {
        if (this.f107898i != 2) {
            Log.i("StatsLogReport", "the log client is not been init or disable logreport");
            return;
        }
        JSONObject jSONObjectM114381b = C28405a.m114381b(m114354i(), this.f107909t, strArr);
        if (jSONObjectM114381b != null) {
            m114339b(jSONObjectM114381b, false);
        } else if (this.f107911v) {
            Log.w("StatsLogReport", "***updateAudioFilterType report error");
        }
    }

    public void updateBeautyType(String... strArr) {
        if (this.f107898i != 2) {
            Log.i("StatsLogReport", "the log client is not been init or disable logreport");
            return;
        }
        JSONObject jSONObjectM114367a = C28405a.m114367a(m114354i(), this.f107909t, strArr);
        if (jSONObjectM114367a != null) {
            m114339b(jSONObjectM114367a, false);
        } else if (this.f107911v) {
            Log.w("StatsLogReport", "***updateBeautyType report error");
        }
    }

    public void updateFunctionPoint(String str) {
        if (this.f107898i != 2) {
            Log.i("StatsLogReport", "the log client is not been init or disable logreport");
            return;
        }
        JSONObject jSONObjectM114370a = C28405a.m114370a(str, this.f107909t, m114354i());
        if (jSONObjectM114370a != null) {
            m114339b(jSONObjectM114370a, false);
        } else if (this.f107911v) {
            Log.w("StatsLogReport", "***updateFunctionPoint report error");
        }
    }

    private StatsLogReport() {
        LogClient.getInstance();
        m114357j();
    }

    public void frameDataSendSlow() {
        C28406b.m114396a().m114418h();
    }

    public void startStream(String str, String str2) {
        TimeDeltaUtil.getInstance().getTimeDelta();
        this.f107899j = str2;
        this.f107900k = UUID.randomUUID().toString();
        this.f107877T = str;
        this.f107878U = 0;
        this.f107879V = null;
        this.f107880W = 0L;
        this.f107881X = 0;
        this.f107882Y = 0;
        this.f107883Z = 0;
        this.f107885aa = 0;
        this.f107886ab = 0.0f;
        this.f107888ad = 0L;
        this.f107889ae = 0;
        this.f107890af = 0;
        this.f107891ag = 0;
        this.f107892ah = 0;
        this.f107893ai = false;
    }

    /* renamed from: b */
    private void m114335b() {
        if (this.f107909t != null && this.f107898i == 0) {
            PreferenceUtil.init(this.f107909t);
            this.f107887ac = PreferenceUtil.getIntervalTime();
            Thread thread = new Thread(this.f107884a);
            this.f107897e = thread;
            thread.start();
            this.f107898i = 1;
            return;
        }
        if (this.f107909t == null) {
            Log.i("StatsLogReport", "the user did not set context");
            return;
        }
        Log.i("StatsLogReport", "mLogClientInitState:" + this.f107898i);
    }

    /* renamed from: c */
    private JSONObject m114342c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            jSONObject.put(StatsConstant.AUDIO_CHANNELS, this.f107913x);
            jSONObject.put(StatsConstant.AUTO_ADJUST_BITRATE, this.f107914y);
            jSONObject.put(StatsConstant.IS_LANDSPACE, this.f107915z);
            jSONObject.put(StatsConstant.IS_FRONT_MIRROR, this.f107858A);
            jSONObject.put(StatsConstant.IFRAME_INTERVAL, this.f107859B);
            jSONObject.put(StatsConstant.MAX_VIDEO_BITRATE, this.f107861D);
            jSONObject.put(StatsConstant.MIN_VIDEO_BITRATE, this.f107862E);
            jSONObject.put(StatsConstant.VIDEO_BITRATE, this.f107860C);
            jSONObject.put(StatsConstant.SAMPLE_AUDIO_RATE, this.f107864G);
            jSONObject.put(StatsConstant.AUDIO_BITRATE, this.f107865H);
            jSONObject.put("resolution", this.f107866I);
            jSONObject.put(StatsConstant.FRAME_RATE, this.f107876S);
            m114351g();
            jSONObject.put(StatsConstant.VIDEO_ENCODE_TYPE, this.f107867J);
            jSONObject.put(StatsConstant.AUDIO_ENCODE_TYPE, this.f107870M);
            jSONObject.put(StatsConstant.VIDEO_ENCODE_PROFILE, this.f107872O);
            jSONObject.put(StatsConstant.VIDEO_SCENCE, this.f107874Q);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    private void m114325a() {
        this.f107912w = null;
        this.f107906q = null;
        this.f107898i = 0;
        C28406b.m114397b();
        StringWrapper.unInitInstance();
    }

    /* renamed from: a */
    private void m114332a(boolean z11) {
        this.f107910u = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m114328a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f107901l = jSONObject.getString("ClientIP");
            this.f107902m = jSONObject.getString("LocalDnsIP");
            Log.i("StatsLogReport", "dns check ClientIP:" + this.f107901l);
            Log.i("StatsLogReport", "dns check LocalDnsIp:" + this.f107902m);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m114337b(String str) {
        if (!this.f107910u || this.f107912w == null || str == null) {
            return;
        }
        StringBuffer stringBuffer = this.f107905p;
        if (stringBuffer != null && stringBuffer.length() > 0) {
            StringBuffer stringBuffer2 = this.f107905p;
            stringBuffer2.delete(0, stringBuffer2.length());
        } else {
            this.f107905p = new StringBuffer();
        }
        this.f107905p.append(str);
        this.f107912w.onLogEvent(new StringBuilder(this.f107905p));
    }

    /* renamed from: a */
    private void m114330a(JSONObject jSONObject) {
        if (!this.f107910u || this.f107912w == null || jSONObject == null) {
            return;
        }
        StringBuffer stringBuffer = this.f107905p;
        if (stringBuffer != null && stringBuffer.length() > 0) {
            StringBuffer stringBuffer2 = this.f107905p;
            stringBuffer2.delete(0, stringBuffer2.length());
        } else {
            this.f107905p = new StringBuffer();
        }
        this.f107905p.append(jSONObject.toString());
        this.f107912w.onLogEvent(new StringBuilder(this.f107905p));
    }

    /* renamed from: b */
    private void m114338b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            LogClient.getInstance().put(jSONObject.toString(), C28407c.m114434a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m114339b(JSONObject jSONObject, boolean z11) {
        m114331a(jSONObject, z11);
        m114330a(jSONObject);
    }

    /* renamed from: a */
    private void m114331a(JSONObject jSONObject, boolean z11) {
        if (jSONObject == null) {
            return;
        }
        try {
            LogClient.getInstance().put(jSONObject.toString(), C28407c.m114434a(), z11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m114329a(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            LogClient.getInstance().put(str, C28407c.m114434a(), z11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
