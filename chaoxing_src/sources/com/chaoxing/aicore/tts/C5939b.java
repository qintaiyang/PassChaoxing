package com.chaoxing.aicore.tts;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.aicore.config.C5689c;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechSynthesizer;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.tts.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5939b {

    /* renamed from: k */
    public static final String f17430k = "TTSManager";

    /* renamed from: l */
    public static volatile C5939b f17431l;

    /* renamed from: a */
    public File f17432a;

    /* renamed from: b */
    public SpeechSynthesizer f17433b;

    /* renamed from: d */
    public File f17435d;

    /* renamed from: e */
    public File f17436e;

    /* renamed from: h */
    public C5689c f17439h;

    /* renamed from: i */
    public AbstractC40454m f17440i;

    /* renamed from: c */
    public String[] f17434c = {"x4_yezi", "xiaoyan", "aisjiuxu", "aisbabyxu"};

    /* renamed from: f */
    public CopyOnWriteArrayList<g> f17437f = new CopyOnWriteArrayList<>();

    /* renamed from: g */
    public Handler f17438g = new Handler(Looper.getMainLooper());

    /* renamed from: j */
    public InitListener f17441j = new f();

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
    public class c extends C5938a {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$d */
    public class d extends C5938a {

        /* renamed from: a */
        public final /* synthetic */ g f17443a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40454m f17444b;

        public d(final g val$listener, final AbstractC40454m val$message) {
            this.f17443a = val$listener;
            this.f17444b = val$message;
        }

        @Override // com.chaoxing.aicore.tts.C5938a, com.iflytek.cloud.SynthesizerListener
        public void onCompleted(SpeechError speechError) {
            String str;
            g gVar = this.f17443a;
            if (gVar != null) {
                AbstractC40454m abstractC40454m = this.f17444b;
                if (speechError == null) {
                    str = "tts播放异常";
                } else {
                    str = speechError.getErrorCode() + Constants.COLON_SEPARATOR + speechError.getErrorDescription();
                }
                gVar.m20209b(abstractC40454m, str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$e */
    public class e extends C5938a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40454m f17446a;

        public e(final AbstractC40454m val$message) {
            this.f17446a = val$message;
        }

        @Override // com.chaoxing.aicore.tts.C5938a, com.iflytek.cloud.SynthesizerListener
        public void onCompleted(SpeechError speechError) {
            super.onCompleted(speechError);
            C5939b.this.m20194i(this.f17446a, speechError);
        }

        @Override // com.chaoxing.aicore.tts.C5938a, com.iflytek.cloud.SynthesizerListener
        public void onSpeakBegin() {
            super.onSpeakBegin();
            C5939b.this.m20197l(this.f17446a);
        }

        @Override // com.chaoxing.aicore.tts.C5938a, com.iflytek.cloud.SynthesizerListener
        public void onSpeakPaused() {
            super.onSpeakPaused();
            C5939b.this.m20195j(this.f17446a);
        }

        @Override // com.chaoxing.aicore.tts.C5938a, com.iflytek.cloud.SynthesizerListener
        public void onSpeakResumed() {
            super.onSpeakResumed();
            C5939b.this.m20196k(this.f17446a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$f */
    public class f implements InitListener {
        public f() {
        }

        @Override // com.iflytek.cloud.InitListener
        public void onInit(int code) {
            if (code != 0) {
                C5939b c5939b = C5939b.this;
                c5939b.m20194i(c5939b.f17440i, new SpeechError(code, "初始化失败"));
                Log.e(C5939b.f17430k, "初始化失败,错误码：" + code + ",请点击网址https://www.xfyun.cn/document/error-code查询解决方案");
            }
        }
    }

    /* renamed from: g */
    public static C5939b m20191g() {
        if (f17431l == null) {
            synchronized (C5939b.class) {
                f17431l = new C5939b();
            }
        }
        return f17431l;
    }

    /* renamed from: f */
    public void m20192f(g listener) {
        if (this.f17437f.contains(listener)) {
            return;
        }
        this.f17437f.add(listener);
    }

    /* renamed from: h */
    public void m20193h(Context context, C5689c mediaConfig) {
        if (this.f17433b != null || mediaConfig.m19034i() == null) {
            Log.e(f17430k, "TTS初始化失败");
            return;
        }
        this.f17439h = mediaConfig;
        SpeechUtility.createUtility(context, "appid=" + mediaConfig.m19034i());
        this.f17433b = SpeechSynthesizer.createSynthesizer(context, this.f17441j);
        this.f17432a = new File(context.getCacheDir(), "audio");
        this.f17436e = new File(this.f17432a, SpeechConstant.MODE_MSC);
        if (!this.f17432a.exists()) {
            this.f17432a.mkdirs();
        }
        if (!this.f17436e.exists()) {
            this.f17436e.mkdirs();
        }
        this.f17435d = new File(this.f17432a, "tts_pcmFile.pcm");
        this.f17436e = new File(this.f17436e, "/tts.pcm");
        m20202q();
    }

    /* renamed from: i */
    public final void m20194i(AbstractC40454m message, SpeechError error) {
        if (this.f17437f.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f17437f.size(); i11++) {
            g gVar = this.f17437f.get(i11);
            if (gVar != null) {
                gVar.m20209b(message, error == null ? "tts播放异常" : error.getErrorCode() + Constants.COLON_SEPARATOR + error.getErrorDescription());
            }
        }
    }

    /* renamed from: j */
    public final void m20195j(AbstractC40454m message) {
        if (this.f17437f.isEmpty()) {
            return;
        }
        Iterator<g> it = this.f17437f.iterator();
        while (it.hasNext()) {
            it.next().m20212e(message);
        }
    }

    /* renamed from: k */
    public final void m20196k(AbstractC40454m message) {
        if (this.f17437f.isEmpty()) {
            return;
        }
        Iterator<g> it = this.f17437f.iterator();
        while (it.hasNext()) {
            it.next().m20214g(message);
        }
    }

    /* renamed from: l */
    public final void m20197l(AbstractC40454m message) {
        if (this.f17437f.isEmpty()) {
            return;
        }
        Iterator<g> it = this.f17437f.iterator();
        while (it.hasNext()) {
            it.next().m20211d(message);
        }
    }

    /* renamed from: m */
    public void m20198m() {
        SpeechSynthesizer speechSynthesizer = this.f17433b;
        if (speechSynthesizer != null) {
            speechSynthesizer.stopSpeaking();
            this.f17433b.destroy();
        }
    }

    /* renamed from: n */
    public void m20199n() {
        SpeechSynthesizer speechSynthesizer = this.f17433b;
        if (speechSynthesizer != null) {
            speechSynthesizer.pauseSpeaking();
            this.f17438g.removeCallbacksAndMessages(null);
            this.f17438g.postDelayed(new b(), 400L);
        }
    }

    /* renamed from: o */
    public void m20200o(g listener) {
        this.f17437f.remove(listener);
    }

    /* renamed from: p */
    public void m20201p() {
        SpeechSynthesizer speechSynthesizer = this.f17433b;
        if (speechSynthesizer != null) {
            speechSynthesizer.resumeSpeaking();
        }
    }

    /* renamed from: q */
    public final void m20202q() {
        SpeechSynthesizer speechSynthesizer = this.f17433b;
        if (speechSynthesizer != null) {
            speechSynthesizer.setParameter("params", null);
            this.f17433b.setParameter(SpeechConstant.ENGINE_TYPE, "cloud");
            this.f17433b.setParameter(SpeechConstant.TTS_DATA_NOTIFY, "1");
            C5689c c5689c = this.f17439h;
            int i11 = 0;
            int iM19035j = c5689c == null ? 0 : c5689c.m19035j();
            if (iM19035j >= 0 && iM19035j <= this.f17434c.length - 1) {
                i11 = iM19035j;
            }
            this.f17433b.setParameter(SpeechConstant.VOICE_NAME, this.f17434c[i11]);
            this.f17433b.setParameter(SpeechConstant.SPEED, "58");
            this.f17433b.setParameter(SpeechConstant.PITCH, "58");
            this.f17433b.setParameter(SpeechConstant.VOLUME, "58");
            this.f17433b.setParameter("stream_type", "3");
            this.f17433b.setParameter(SpeechConstant.KEY_REQUEST_FOCUS, "false");
            this.f17433b.setParameter(SpeechConstant.AUDIO_FORMAT, "pcm");
            this.f17433b.setParameter(SpeechConstant.TTS_AUDIO_PATH, this.f17436e.getAbsolutePath() + "/tts.pcm");
        }
    }

    /* renamed from: r */
    public void m20203r(int index) {
        if (index < 0 || index > this.f17434c.length - 1) {
            index = 0;
        }
        SpeechSynthesizer speechSynthesizer = this.f17433b;
        if (speechSynthesizer != null) {
            speechSynthesizer.setParameter(SpeechConstant.VOICE_NAME, this.f17434c[index]);
        }
    }

    /* renamed from: t */
    public void m20205t(AbstractC40454m message) {
        this.f17440i = message;
        String strMo164403q = message.mo164403q();
        if (TextUtils.isEmpty(strMo164403q)) {
            m20194i(message, new SpeechError(0, "文本为空"));
            return;
        }
        this.f17435d.delete();
        int iStartSpeaking = this.f17433b.startSpeaking(strMo164403q, new e(message));
        if (iStartSpeaking != 0) {
            m20194i(message, new SpeechError(iStartSpeaking, "合成失败"));
            Log.e(f17430k, "语音合成失败,错误码: " + iStartSpeaking + ",请点击网址https://www.xfyun.cn/document/error-code查询解决方案");
        }
    }

    /* renamed from: v */
    public void m20207v() {
        SpeechSynthesizer speechSynthesizer = this.f17433b;
        if (speechSynthesizer != null) {
            speechSynthesizer.stopSpeaking();
            this.f17438g.removeCallbacksAndMessages(null);
            this.f17438g.postDelayed(new a(), 400L);
        }
    }

    /* renamed from: s */
    public void m20204s(String text) {
        if (!TextUtils.isEmpty(text)) {
            this.f17435d.delete();
            int iStartSpeaking = this.f17433b.startSpeaking(text, new c());
            if (iStartSpeaking != 0) {
                m20194i(null, new SpeechError(iStartSpeaking, "合成失败"));
                Log.e(f17430k, "语音合成失败,错误码: " + iStartSpeaking + ",请点击网址https://www.xfyun.cn/document/error-code查询解决方案");
            }
        }
    }

    /* renamed from: u */
    public void m20206u(AbstractC40454m message, g listener) {
        String strMo164403q = message.mo164403q();
        if (!TextUtils.isEmpty(strMo164403q)) {
            this.f17440i = message;
            this.f17435d.delete();
            int iStartSpeaking = this.f17433b.startSpeaking(strMo164403q, new d(listener, message));
            if (iStartSpeaking != 0) {
                m20194i(message, new SpeechError(iStartSpeaking, "合成失败"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.tts.b$g */
    public static abstract class g {
        /* renamed from: d */
        public void m20211d(AbstractC40454m message) {
        }

        /* renamed from: e */
        public void m20212e(AbstractC40454m message) {
        }

        /* renamed from: g */
        public void m20214g(AbstractC40454m message) {
        }

        /* renamed from: b */
        public void m20209b(AbstractC40454m message, String error) {
        }

        /* renamed from: f */
        public void m20213f(int i11, int i12, int i22, AbstractC40454m message) {
        }

        /* renamed from: a */
        public void m20208a(int i11, int i12, int i22, String s11, AbstractC40454m message) {
        }

        /* renamed from: c */
        public void m20210c(int i11, int i12, int i22, Bundle bundle, AbstractC40454m message) {
        }
    }
}
