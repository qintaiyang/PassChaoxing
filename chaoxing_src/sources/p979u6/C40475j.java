package p979u6;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.chaoxing.aicore.config.C5689c;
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
import p734l5.InterfaceC37325b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u6.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40475j {

    /* renamed from: m */
    public static final String f147745m = "tencent_asr::";

    /* renamed from: n */
    public static final C40475j f147746n = new C40475j();

    /* renamed from: a */
    public boolean f147747a;

    /* renamed from: b */
    public AAIClient f147748b;

    /* renamed from: c */
    public AudioRecognizeRequest f147749c;

    /* renamed from: d */
    public AudioRecognizeConfiguration f147750d;

    /* renamed from: e */
    public final C40466a f147751e = new C40466a(this);

    /* renamed from: f */
    public final C40468c f147752f = new C40468c(this);

    /* renamed from: g */
    public final AtomicBoolean f147753g = new AtomicBoolean(false);

    /* renamed from: h */
    public final AtomicBoolean f147754h = new AtomicBoolean(false);

    /* renamed from: i */
    public final LinkedHashMap<String, String> f147755i = new LinkedHashMap<>();

    /* renamed from: j */
    public final ExecutorService f147756j = Executors.newSingleThreadExecutor();

    /* renamed from: k */
    public final Handler f147757k = new Handler(Looper.getMainLooper());

    /* renamed from: l */
    public final List<InterfaceC37325b> f147758l = new CopyOnWriteArrayList();

    /* renamed from: s */
    public static void m164555s(Context appContext) {
        AAILogger.setNeedLogFile(false, appContext);
        AAILogger.setLogLevel(4);
        AAILogger.setLoggerListener(new a());
    }

    @WorkerThread
    /* renamed from: e */
    public synchronized void m164557e() {
        Log.d(f147745m, "cancel");
        AAIClient aAIClient = this.f147748b;
        if (aAIClient != null) {
            aAIClient.cancelAudioRecognize();
        }
    }

    @WorkerThread
    /* renamed from: t */
    public synchronized void m164570t() {
        if (this.f147753g.get()) {
            m164558f();
            return;
        }
        Log.d(f147745m, "start");
        this.f147755i.clear();
        if (this.f147748b != null) {
            this.f147754h.set(false);
            this.f147748b.startAudioRecognize(this.f147749c, this.f147751e, this.f147752f, this.f147750d);
        }
    }

    @WorkerThread
    /* renamed from: v */
    public synchronized void m164572v() {
        if (!this.f147753g.get()) {
            m164558f();
            return;
        }
        Log.d(f147745m, "stop");
        AAIClient aAIClient = this.f147748b;
        if (aAIClient != null) {
            aAIClient.stopAudioRecognize();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m164551a(C40475j c40475j, int i11) {
        Iterator<InterfaceC37325b> it = c40475j.f147758l.iterator();
        while (it.hasNext()) {
            it.next().mo20705c(i11);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m164552b(C40475j c40475j, int i11) {
        Iterator<InterfaceC37325b> it = c40475j.f147758l.iterator();
        while (it.hasNext()) {
            it.next().mo20704b(i11, "");
        }
        c40475j.m164563l();
    }

    /* renamed from: c */
    public static /* synthetic */ void m164553c(C40475j c40475j, String str) {
        Iterator<InterfaceC37325b> it = c40475j.f147758l.iterator();
        while (it.hasNext()) {
            it.next().mo20703a(str, true);
        }
    }

    /* renamed from: g */
    public static C40475j m164554g() {
        return f147746n;
    }

    /* renamed from: d */
    public void m164556d(InterfaceC37325b listener) {
        if (this.f147758l.contains(listener)) {
            return;
        }
        this.f147758l.add(listener);
    }

    /* renamed from: f */
    public void m164558f() {
        this.f147756j.execute(new Runnable() { // from class: u6.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f147743a.m164557e();
            }
        });
    }

    /* renamed from: h */
    public Map<String, String> m164559h() {
        return this.f147755i;
    }

    /* renamed from: i */
    public final void m164560i(Context appContext, @NonNull C5689c mediaConfig) {
        this.f147748b = new AAIClient(appContext, mediaConfig.m19031f(), 0, mediaConfig.m19032g(), new LocalCredentialProvider(mediaConfig.m19033h()));
        this.f147749c = new AudioRecognizeRequest.Builder().pcmAudioDataSource(new AudioRecordDataSource(false)).setEngineModelType("16k_zh_large").setFilterDirty(0).setFilterModal(0).setFilterPunc(0).setConvert_num_mode(1).setNeedvad(1).build();
        this.f147750d = new AudioRecognizeConfiguration.Builder().setSilentDetectTimeOut(false).setSilentDetectTimeOutAutoStop(false).audioFlowSilenceTimeOut(5000).minVolumeCallbackTime(80).build();
    }

    /* renamed from: j */
    public boolean m164561j() {
        return this.f147754h.get();
    }

    /* renamed from: k */
    public Handler m164562k() {
        return this.f147757k;
    }

    /* renamed from: m */
    public void m164564m(final int code) {
        this.f147754h.set(false);
        this.f147757k.post(new Runnable() { // from class: u6.e
            @Override // java.lang.Runnable
            public final void run() {
                C40475j.m164552b(this.f147737a, code);
            }
        });
    }

    /* renamed from: n */
    public void m164565n(final String content) {
        this.f147754h.set(false);
        this.f147757k.post(new Runnable() { // from class: u6.f
            @Override // java.lang.Runnable
            public final void run() {
                C40475j.m164553c(this.f147739a, content);
            }
        });
    }

    /* renamed from: o */
    public void m164566o(final int db2) {
        this.f147757k.post(new Runnable() { // from class: u6.g
            @Override // java.lang.Runnable
            public final void run() {
                C40475j.m164551a(this.f147741a, db2);
            }
        });
    }

    /* renamed from: p */
    public void m164567p(InterfaceC37325b listener) {
        this.f147758l.remove(listener);
    }

    /* renamed from: q */
    public void m164568q(boolean isRecognizing) {
        this.f147753g.set(isRecognizing);
    }

    /* renamed from: r */
    public void m164569r(@NonNull Context appContext, @NonNull C5689c mediaConfig) {
        if (this.f147747a) {
            return;
        }
        try {
            m164560i(appContext, mediaConfig);
            m164555s(appContext);
            this.f147747a = true;
        } catch (Exception unused) {
            Log.d(f147745m, "init error");
        }
    }

    /* renamed from: u */
    public void m164571u() {
        this.f147756j.execute(new Runnable() { // from class: u6.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f147736a.m164570t();
            }
        });
    }

    /* renamed from: w */
    public void m164573w(boolean isCancel) {
        this.f147754h.set(!isCancel);
        this.f147756j.execute(new Runnable() { // from class: u6.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f147744a.m164572v();
            }
        });
    }

    /* renamed from: l */
    public final void m164563l() {
        m164558f();
        Iterator<InterfaceC37325b> it = this.f147758l.iterator();
        while (it.hasNext()) {
            it.next().mo153590d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u6.j$a */
    public class a implements LoggerListener {
        @Override // com.tencent.aai.log.LoggerListener
        public void onLogInfo(String s11) {
        }
    }
}
