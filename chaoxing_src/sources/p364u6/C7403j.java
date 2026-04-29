package p364u6;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.arthenica.ffmpegkit.C4023g;
import com.chaoxing.aicore.config.C5163c;
import com.tencent.aai.AAIClient;
import com.tencent.aai.audio.data.AudioRecordDataSource;
import com.tencent.aai.auth.LocalCredentialProvider;
import com.tencent.aai.log.AAILogger;
import com.tencent.aai.log.LoggerListener;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import p267l5.InterfaceC6134b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u6.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7403j {

    /* renamed from: m */
    public static final String f23046m = "tencent_asr::";

    /* renamed from: n */
    public static final C7403j f23047n = new C7403j();

    /* renamed from: a */
    public boolean f23048a;

    /* renamed from: b */
    public AAIClient f23049b;

    /* renamed from: c */
    public AudioRecognizeRequest f23050c;

    /* renamed from: d */
    public AudioRecognizeConfiguration f23051d;

    /* renamed from: e */
    public final C7394a f23052e = new C7394a(this);

    /* renamed from: f */
    public final C7396c f23053f = new C7396c(this);

    /* renamed from: g */
    public final AtomicBoolean f23054g = new AtomicBoolean(false);

    /* renamed from: h */
    public final AtomicBoolean f23055h = new AtomicBoolean(false);

    /* renamed from: i */
    public final LinkedHashMap<String, String> f23056i = new LinkedHashMap<>();

    /* renamed from: j */
    public final ExecutorService f23057j = Executors.newSingleThreadExecutor();

    /* renamed from: k */
    public final Handler f23058k = new Handler(Looper.getMainLooper());

    /* renamed from: l */
    public final List<InterfaceC6134b> f23059l = new CopyOnWriteArrayList();

    /* renamed from: s */
    public static void m24769s(Context appContext) {
        AAILogger.setNeedLogFile(false, appContext);
        AAILogger.setLogLevel(4);
        AAILogger.setLoggerListener(new a());
    }

    @WorkerThread
    /* renamed from: e */
    public synchronized void m24771e() {
        Log.d(f23046m, "cancel");
        AAIClient aAIClient = this.f23049b;
        if (aAIClient != null) {
            aAIClient.cancelAudioRecognize();
        }
    }

    @WorkerThread
    /* renamed from: t */
    public synchronized void m24784t() {
        if (this.f23054g.get()) {
            m24772f();
            return;
        }
        Log.d(f23046m, C4023g.f8162d);
        this.f23056i.clear();
        if (this.f23049b != null) {
            this.f23055h.set(false);
            this.f23049b.startAudioRecognize(this.f23050c, this.f23052e, this.f23053f, this.f23051d);
        }
    }

    @WorkerThread
    /* renamed from: v */
    public synchronized void m24786v() {
        if (!this.f23054g.get()) {
            m24772f();
            return;
        }
        Log.d(f23046m, "stop");
        AAIClient aAIClient = this.f23049b;
        if (aAIClient != null) {
            aAIClient.stopAudioRecognize();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m24765a(C7403j c7403j, int i9) {
        Iterator<InterfaceC6134b> it = c7403j.f23059l.iterator();
        while (it.hasNext()) {
            it.next().mo17446c(i9);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m24766b(C7403j c7403j, int i9) {
        Iterator<InterfaceC6134b> it = c7403j.f23059l.iterator();
        while (it.hasNext()) {
            it.next().mo17445b(i9, "");
        }
        c7403j.m24777l();
    }

    /* renamed from: c */
    public static /* synthetic */ void m24767c(C7403j c7403j, String str) {
        Iterator<InterfaceC6134b> it = c7403j.f23059l.iterator();
        while (it.hasNext()) {
            it.next().mo17444a(str, true);
        }
    }

    /* renamed from: g */
    public static C7403j m24768g() {
        return f23047n;
    }

    /* renamed from: d */
    public void m24770d(InterfaceC6134b listener) {
        if (this.f23059l.contains(listener)) {
            return;
        }
        this.f23059l.add(listener);
    }

    /* renamed from: f */
    public void m24772f() {
        this.f23057j.execute(new Runnable() { // from class: u6.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f23044a.m24771e();
            }
        });
    }

    /* renamed from: h */
    public Map<String, String> m24773h() {
        return this.f23056i;
    }

    /* renamed from: i */
    public final void m24774i(Context appContext, @NonNull C5163c mediaConfig) {
        this.f23049b = new AAIClient(appContext, mediaConfig.m15771f(), 0, mediaConfig.m15772g(), new LocalCredentialProvider(mediaConfig.m15773h()));
        this.f23050c = new AudioRecognizeRequest.Builder().pcmAudioDataSource(new AudioRecordDataSource(false)).setEngineModelType("16k_zh_large").setFilterDirty(0).setFilterModal(0).setFilterPunc(0).setConvert_num_mode(1).setNeedvad(1).build();
        this.f23051d = new AudioRecognizeConfiguration.Builder().setSilentDetectTimeOut(false).setSilentDetectTimeOutAutoStop(false).audioFlowSilenceTimeOut(5000).minVolumeCallbackTime(80).build();
    }

    /* renamed from: j */
    public boolean m24775j() {
        return this.f23055h.get();
    }

    /* renamed from: k */
    public Handler m24776k() {
        return this.f23058k;
    }

    /* renamed from: m */
    public void m24778m(final int code) {
        this.f23055h.set(false);
        this.f23058k.post(new Runnable() { // from class: u6.e
            @Override // java.lang.Runnable
            public final void run() {
                C7403j.m24766b(this.f23038a, code);
            }
        });
    }

    /* renamed from: n */
    public void m24779n(final String content) {
        this.f23055h.set(false);
        this.f23058k.post(new Runnable() { // from class: u6.f
            @Override // java.lang.Runnable
            public final void run() {
                C7403j.m24767c(this.f23040a, content);
            }
        });
    }

    /* renamed from: o */
    public void m24780o(final int db) {
        this.f23058k.post(new Runnable() { // from class: u6.g
            @Override // java.lang.Runnable
            public final void run() {
                C7403j.m24765a(this.f23042a, db);
            }
        });
    }

    /* renamed from: p */
    public void m24781p(InterfaceC6134b listener) {
        this.f23059l.remove(listener);
    }

    /* renamed from: q */
    public void m24782q(boolean isRecognizing) {
        this.f23054g.set(isRecognizing);
    }

    /* renamed from: r */
    public void m24783r(@NonNull Context appContext, @NonNull C5163c mediaConfig) {
        if (this.f23048a) {
            return;
        }
        try {
            m24774i(appContext, mediaConfig);
            m24769s(appContext);
            this.f23048a = true;
        } catch (Exception unused) {
            Log.d(f23046m, "init error");
        }
    }

    /* renamed from: u */
    public void m24785u() {
        this.f23057j.execute(new Runnable() { // from class: u6.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f23037a.m24784t();
            }
        });
    }

    /* renamed from: w */
    public void m24787w(boolean isCancel) {
        this.f23055h.set(!isCancel);
        this.f23057j.execute(new Runnable() { // from class: u6.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f23045a.m24786v();
            }
        });
    }

    /* renamed from: l */
    public final void m24777l() {
        m24772f();
        Iterator<InterfaceC6134b> it = this.f23059l.iterator();
        while (it.hasNext()) {
            it.next().mo20615d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u6.j$a */
    public class a implements LoggerListener {
        public void onLogInfo(String s9) {
        }
    }
}
