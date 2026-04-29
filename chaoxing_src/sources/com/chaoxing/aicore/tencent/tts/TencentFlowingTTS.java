package com.chaoxing.aicore.tencent.tts;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.chaoxing.aicore.config.C5689c;
import com.tencent.cloud.stream.tts.FlowingSpeechSynthesizer;
import com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerRequest;
import com.tencent.cloud.stream.tts.core.p444ws.Credential;
import com.tencent.cloud.stream.tts.core.p444ws.SpeechClient;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;
import p1008v4.C40644a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TencentFlowingTTS {

    /* renamed from: h */
    public static final String f17407h = "tencent_tts";

    /* renamed from: i */
    public static final TencentFlowingTTS f17408i = new TencentFlowingTTS();

    /* renamed from: j */
    public static final SpeechClient f17409j = new SpeechClient();

    /* renamed from: c */
    public volatile FlowingSpeechSynthesizer f17412c;

    /* renamed from: g */
    public C5689c f17416g;

    /* renamed from: a */
    public final List<InterfaceC5931a> f17410a = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final AtomicReference<State> f17413d = new AtomicReference<>(State.non);

    /* renamed from: e */
    public final C5933b f17414e = new C5933b();

    /* renamed from: f */
    public StringBuffer f17415f = new StringBuffer();

    /* renamed from: b */
    public final ExecutorService f17411b = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.chaoxing.aicore.tencent.tts.f
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return TencentFlowingTTS.m20163c(runnable);
        }
    });

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        non,
        start,
        end,
        cancel,
        failed
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tencent.tts.TencentFlowingTTS$a */
    public interface InterfaceC5931a {
        /* renamed from: a */
        void mo20177a(String sessionId, State state);
    }

    @WorkerThread
    /* renamed from: f */
    public synchronized void m20167f() {
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (this.f17412c != null) {
            C40644a.m165326a(f17407h, "cancelSync");
            this.f17412c.cancel();
            this.f17412c = null;
            this.f17414e.m20180c();
        } else {
            this.f17414e.m20180c();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m20162b(TencentFlowingTTS tencentFlowingTTS, String str, String str2, TencentTimbre tencentTimbre) {
        if (tencentFlowingTTS.f17413d.get() == State.start) {
            tencentFlowingTTS.m20167f();
        }
        try {
            C40644a.m165326a(f17407h, "startStream");
            tencentFlowingTTS.f17413d.set(State.non);
            StringBuffer stringBuffer = new StringBuffer();
            tencentFlowingTTS.f17415f = stringBuffer;
            if (str != null) {
                stringBuffer.append(str);
            }
            tencentFlowingTTS.f17412c = tencentFlowingTTS.m20168g(str2, tencentTimbre, tencentFlowingTTS.f17416g);
            tencentFlowingTTS.f17412c.start();
        } catch (Exception e11) {
            C40644a.m165326a(f17407h, "startStream failed:" + e11.getMessage());
            tencentFlowingTTS.m20171k(str2, State.failed);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ Thread m20163c(Runnable runnable) {
        return new Thread(runnable, f17407h);
    }

    /* renamed from: j */
    public static TencentFlowingTTS m20164j() {
        return f17408i;
    }

    /* renamed from: d */
    public void m20165d(InterfaceC5931a callback) {
        if (this.f17410a.contains(callback)) {
            return;
        }
        this.f17410a.add(callback);
    }

    /* renamed from: e */
    public void m20166e() {
        this.f17411b.execute(new Runnable() { // from class: com.chaoxing.aicore.tencent.tts.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f17427a.m20167f();
            }
        });
    }

    /* renamed from: g */
    public final FlowingSpeechSynthesizer m20168g(String uuid, TencentTimbre timbre, C5689c mediaConfig) throws Exception {
        Credential credential = new Credential(mediaConfig.m19031f() + "", mediaConfig.m19032g(), mediaConfig.m19033h(), "");
        FlowingSpeechSynthesizerRequest flowingSpeechSynthesizerRequest = new FlowingSpeechSynthesizerRequest();
        Float fValueOf = Float.valueOf(0.0f);
        flowingSpeechSynthesizerRequest.setVolume(fValueOf);
        flowingSpeechSynthesizerRequest.setSpeed(fValueOf);
        flowingSpeechSynthesizerRequest.setCodec("pcm");
        flowingSpeechSynthesizerRequest.setSampleRate(16000);
        flowingSpeechSynthesizerRequest.setVoiceType(Integer.valueOf(timbre.f17417id));
        flowingSpeechSynthesizerRequest.setEnableSubtitle(Boolean.TRUE);
        flowingSpeechSynthesizerRequest.setSessionId(uuid);
        return new FlowingSpeechSynthesizer(f17409j, credential, flowingSpeechSynthesizerRequest, new C5932a(this.f17414e));
    }

    /* renamed from: h */
    public void m20169h() {
        this.f17411b.execute(new Runnable() { // from class: com.chaoxing.aicore.tencent.tts.d
            @Override // java.lang.Runnable
            public final void run() {
                TencentFlowingTTS.m20161a(this.f17426a);
            }
        });
    }

    /* renamed from: i */
    public final void m20170i() {
        String string = this.f17415f.toString();
        if (TextUtils.isEmpty(string) || this.f17412c == null) {
            return;
        }
        try {
            C40644a.m165326a(f17407h, "handleWaitContent:" + string);
            this.f17412c.process(string);
        } catch (Exception e11) {
            C40644a.m165326a(f17407h, "handleWaitContent failed:" + e11.getMessage());
        }
    }

    /* renamed from: k */
    public void m20171k(String sessionId, State state) {
        if (state == State.start) {
            m20170i();
        } else if (state == State.failed) {
            m20167f();
        }
        this.f17413d.set(state);
        for (InterfaceC5931a interfaceC5931a : this.f17410a) {
            if (interfaceC5931a != null) {
                interfaceC5931a.mo20177a(sessionId, state);
            }
        }
    }

    @WorkerThread
    /* renamed from: m */
    public void m20173m(String append) {
        if (TextUtils.isEmpty(append) || this.f17412c == null) {
            return;
        }
        try {
            if (this.f17413d.get() == State.start) {
                C40644a.m165326a(f17407h, "processStream:" + append);
                this.f17412c.process(append);
                return;
            }
            this.f17415f.append(append);
            C40644a.m165326a(f17407h, "processStream_waitContent:" + ((Object) this.f17415f));
        } catch (Exception e11) {
            C40644a.m165326a(f17407h, "processStream failed:" + e11.getMessage());
        }
    }

    /* renamed from: n */
    public void m20174n(InterfaceC5931a callback) {
        this.f17410a.remove(callback);
    }

    /* renamed from: o */
    public void m20175o(C5689c mediaConfig) {
        this.f17416g = mediaConfig;
    }

    /* renamed from: p */
    public void m20176p(final String uuid, final TencentTimbre timbre, final String content) {
        this.f17411b.execute(new Runnable() { // from class: com.chaoxing.aicore.tencent.tts.c
            @Override // java.lang.Runnable
            public final void run() {
                TencentFlowingTTS.m20162b(this.f17422a, content, uuid, timbre);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m20161a(TencentFlowingTTS tencentFlowingTTS) {
        tencentFlowingTTS.getClass();
        try {
            if (tencentFlowingTTS.f17412c != null) {
                C40644a.m165326a(f17407h, "endStream");
                tencentFlowingTTS.f17412c.stop();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public void m20172l(String uuid, TencentTimbre timbre, String content) {
        m20176p(uuid, timbre, content);
        m20169h();
    }
}
