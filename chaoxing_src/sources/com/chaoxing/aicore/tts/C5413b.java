package com.chaoxing.aicore.tts;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.aicore.config.C5163c;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechSynthesizer;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p347t.C7227a;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.tts.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5413b {

    /* renamed from: k */
    public static final String f15703k = "TTSManager";

    /* renamed from: l */
    public static volatile C5413b f15704l;

    /* renamed from: a */
    public File f15705a;

    /* renamed from: b */
    public SpeechSynthesizer f15706b;

    /* renamed from: d */
    public File f15708d;

    /* renamed from: e */
    public File f15709e;

    /* renamed from: h */
    public C5163c f15712h;

    /* renamed from: i */
    public AbstractC7384m f15713i;

    /* renamed from: c */
    public String[] f15707c = {"x4_yezi", "xiaoyan", "aisjiuxu", "aisbabyxu"};

    /* renamed from: f */
    public CopyOnWriteArrayList<g> f15710f = new CopyOnWriteArrayList<>();

    /* renamed from: g */
    public Handler f15711g = new Handler(Looper.getMainLooper());

    /* renamed from: j */
    public InitListener f15714j = new f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.tts.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.tts.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$c */
    public class c extends C5412a {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$d */
    public class d extends C5412a {

        /* renamed from: a */
        public final /* synthetic */ g f15716a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7384m f15717b;

        public d(final g val$listener, final AbstractC7384m val$message) {
            this.f15716a = val$listener;
            this.f15717b = val$message;
        }

        @Override // com.chaoxing.aicore.tts.C5412a
        public void onCompleted(SpeechError speechError) {
            String str;
            g gVar = this.f15716a;
            if (gVar != null) {
                AbstractC7384m abstractC7384m = this.f15717b;
                if (speechError == null) {
                    str = "tts播放异常";
                } else {
                    str = speechError.getErrorCode() + ":" + speechError.getErrorDescription();
                }
                gVar.m16950b(abstractC7384m, str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$e */
    public class e extends C5412a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7384m f15719a;

        public e(final AbstractC7384m val$message) {
            this.f15719a = val$message;
        }

        @Override // com.chaoxing.aicore.tts.C5412a
        public void onCompleted(SpeechError speechError) {
            super.onCompleted(speechError);
            C5413b.this.m16935i(this.f15719a, speechError);
        }

        @Override // com.chaoxing.aicore.tts.C5412a
        public void onSpeakBegin() {
            super.onSpeakBegin();
            C5413b.this.m16938l(this.f15719a);
        }

        @Override // com.chaoxing.aicore.tts.C5412a
        public void onSpeakPaused() {
            super.onSpeakPaused();
            C5413b.this.m16936j(this.f15719a);
        }

        @Override // com.chaoxing.aicore.tts.C5412a
        public void onSpeakResumed() {
            super.onSpeakResumed();
            C5413b.this.m16937k(this.f15719a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$f */
    public class f implements InitListener {
        public f() {
        }

        public void onInit(int code) {
            if (code != 0) {
                C5413b c5413b = C5413b.this;
                c5413b.m16935i(c5413b.f15713i, new SpeechError(code, "初始化失败"));
                Log.e(C5413b.f15703k, "初始化失败,错误码：" + code + ",请点击网址https://www.xfyun.cn/document/error-code查询解决方案");
            }
        }
    }

    /* renamed from: g */
    public static C5413b m16932g() {
        if (f15704l == null) {
            synchronized (C5413b.class) {
                f15704l = new C5413b();
            }
        }
        return f15704l;
    }

    /* renamed from: f */
    public void m16933f(g listener) {
        if (this.f15710f.contains(listener)) {
            return;
        }
        this.f15710f.add(listener);
    }

    /* renamed from: h */
    public void m16934h(Context context, C5163c mediaConfig) {
        if (this.f15706b != null || mediaConfig.m15774i() == null) {
            Log.e(f15703k, "TTS初始化失败");
            return;
        }
        this.f15712h = mediaConfig;
        SpeechUtility.createUtility(context, "appid=" + mediaConfig.m15774i());
        this.f15706b = SpeechSynthesizer.createSynthesizer(context, this.f15714j);
        this.f15705a = new File(context.getCacheDir(), "audio");
        this.f15709e = new File(this.f15705a, "msc");
        if (!this.f15705a.exists()) {
            this.f15705a.mkdirs();
        }
        if (!this.f15709e.exists()) {
            this.f15709e.mkdirs();
        }
        this.f15708d = new File(this.f15705a, "tts_pcmFile.pcm");
        this.f15709e = new File(this.f15709e, "/tts.pcm");
        m16943q();
    }

    /* renamed from: i */
    public final void m16935i(AbstractC7384m message, SpeechError error) {
        if (this.f15710f.isEmpty()) {
            return;
        }
        for (int i9 = 0; i9 < this.f15710f.size(); i9++) {
            g gVar = this.f15710f.get(i9);
            if (gVar != null) {
                gVar.m16950b(message, error == null ? "tts播放异常" : error.getErrorCode() + ":" + error.getErrorDescription());
            }
        }
    }

    /* renamed from: j */
    public final void m16936j(AbstractC7384m message) {
        if (this.f15710f.isEmpty()) {
            return;
        }
        Iterator<g> it = this.f15710f.iterator();
        while (it.hasNext()) {
            it.next().m16953e(message);
        }
    }

    /* renamed from: k */
    public final void m16937k(AbstractC7384m message) {
        if (this.f15710f.isEmpty()) {
            return;
        }
        Iterator<g> it = this.f15710f.iterator();
        while (it.hasNext()) {
            it.next().m16955g(message);
        }
    }

    /* renamed from: l */
    public final void m16938l(AbstractC7384m message) {
        if (this.f15710f.isEmpty()) {
            return;
        }
        Iterator<g> it = this.f15710f.iterator();
        while (it.hasNext()) {
            it.next().m16952d(message);
        }
    }

    /* renamed from: m */
    public void m16939m() {
        SpeechSynthesizer speechSynthesizer = this.f15706b;
        if (speechSynthesizer != null) {
            speechSynthesizer.stopSpeaking();
            this.f15706b.destroy();
        }
    }

    /* renamed from: n */
    public void m16940n() {
        SpeechSynthesizer speechSynthesizer = this.f15706b;
        if (speechSynthesizer != null) {
            speechSynthesizer.pauseSpeaking();
            this.f15711g.removeCallbacksAndMessages(null);
            this.f15711g.postDelayed(new b(), 400L);
        }
    }

    /* renamed from: o */
    public void m16941o(g listener) {
        this.f15710f.remove(listener);
    }

    /* renamed from: p */
    public void m16942p() {
        SpeechSynthesizer speechSynthesizer = this.f15706b;
        if (speechSynthesizer != null) {
            speechSynthesizer.resumeSpeaking();
        }
    }

    /* renamed from: q */
    public final void m16943q() {
        SpeechSynthesizer speechSynthesizer = this.f15706b;
        if (speechSynthesizer != null) {
            speechSynthesizer.setParameter("params", (String) null);
            this.f15706b.setParameter("engine_type", "cloud");
            this.f15706b.setParameter("tts_data_notify", "1");
            C5163c c5163c = this.f15712h;
            int i9 = 0;
            int iM15775j = c5163c == null ? 0 : c5163c.m15775j();
            if (iM15775j >= 0 && iM15775j <= this.f15707c.length - 1) {
                i9 = iM15775j;
            }
            this.f15706b.setParameter("voice_name", this.f15707c[i9]);
            this.f15706b.setParameter("speed", "58");
            this.f15706b.setParameter("pitch", "58");
            this.f15706b.setParameter("volume", "58");
            this.f15706b.setParameter("stream_type", "3");
            this.f15706b.setParameter("request_audio_focus", C7227a.f22671k);
            this.f15706b.setParameter("audio_format", "pcm");
            this.f15706b.setParameter("tts_audio_path", this.f15709e.getAbsolutePath() + "/tts.pcm");
        }
    }

    /* renamed from: r */
    public void m16944r(int index) {
        if (index < 0 || index > this.f15707c.length - 1) {
            index = 0;
        }
        SpeechSynthesizer speechSynthesizer = this.f15706b;
        if (speechSynthesizer != null) {
            speechSynthesizer.setParameter("voice_name", this.f15707c[index]);
        }
    }

    /* renamed from: t */
    public void m16946t(AbstractC7384m message) {
        this.f15713i = message;
        String strMo24625q = message.mo24625q();
        if (TextUtils.isEmpty(strMo24625q)) {
            m16935i(message, new SpeechError(0, "文本为空"));
            return;
        }
        this.f15708d.delete();
        int iStartSpeaking = this.f15706b.startSpeaking(strMo24625q, new e(message));
        if (iStartSpeaking != 0) {
            m16935i(message, new SpeechError(iStartSpeaking, "合成失败"));
            Log.e(f15703k, "语音合成失败,错误码: " + iStartSpeaking + ",请点击网址https://www.xfyun.cn/document/error-code查询解决方案");
        }
    }

    /* renamed from: v */
    public void m16948v() {
        SpeechSynthesizer speechSynthesizer = this.f15706b;
        if (speechSynthesizer != null) {
            speechSynthesizer.stopSpeaking();
            this.f15711g.removeCallbacksAndMessages(null);
            this.f15711g.postDelayed(new a(), 400L);
        }
    }

    /* renamed from: s */
    public void m16945s(String text) {
        if (!TextUtils.isEmpty(text)) {
            this.f15708d.delete();
            int iStartSpeaking = this.f15706b.startSpeaking(text, new c());
            if (iStartSpeaking != 0) {
                m16935i(null, new SpeechError(iStartSpeaking, "合成失败"));
                Log.e(f15703k, "语音合成失败,错误码: " + iStartSpeaking + ",请点击网址https://www.xfyun.cn/document/error-code查询解决方案");
            }
        }
    }

    /* renamed from: u */
    public void m16947u(AbstractC7384m message, g listener) {
        String strMo24625q = message.mo24625q();
        if (!TextUtils.isEmpty(strMo24625q)) {
            this.f15713i = message;
            this.f15708d.delete();
            int iStartSpeaking = this.f15706b.startSpeaking(strMo24625q, new d(listener, message));
            if (iStartSpeaking != 0) {
                m16935i(message, new SpeechError(iStartSpeaking, "合成失败"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$g */
    public static abstract class g {
        /* renamed from: d */
        public void m16952d(AbstractC7384m message) {
        }

        /* renamed from: e */
        public void m16953e(AbstractC7384m message) {
        }

        /* renamed from: g */
        public void m16955g(AbstractC7384m message) {
        }

        /* renamed from: b */
        public void m16950b(AbstractC7384m message, String error) {
        }

        /* renamed from: f */
        public void m16954f(int i9, int i12, int i22, AbstractC7384m message) {
        }

        /* renamed from: a */
        public void m16949a(int i9, int i12, int i22, String s9, AbstractC7384m message) {
        }

        /* renamed from: c */
        public void m16951c(int i9, int i12, int i22, Bundle bundle, AbstractC7384m message) {
        }
    }
}
