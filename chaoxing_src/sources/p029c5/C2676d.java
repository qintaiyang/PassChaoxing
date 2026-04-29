package p029c5;

import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.aicore.asr.audio.RunnableC5147a;
import com.chaoxing.aicore.asr.core.AiAsrConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import p029c5.RunnableC2675c;
import p183d5.C5700a;
import p267l5.C6133a;
import p267l5.InterfaceC6134b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2676d implements RunnableC5147a.a, C5700a.a, RunnableC2675c.a {

    /* renamed from: e */
    public static final String f2226e = "d";

    /* renamed from: f */
    public static final C2676d f2227f = new C2676d();

    /* renamed from: a */
    public C5700a f2228a;

    /* renamed from: b */
    public RunnableC5147a f2229b;

    /* renamed from: c */
    public final RunnableC2675c f2230c;

    /* renamed from: d */
    public final List<InterfaceC6134b> f2231d;

    @Override // com.chaoxing.aicore.asr.audio.RunnableC5147a.a
    /* renamed from: a */
    public void mo2188a(int db) {
        Log.d(f2226e, "asr audio volume:" + db);
        Iterator<InterfaceC6134b> it = this.f2231d.iterator();
        while (it.hasNext()) {
            it.next().mo17446c(db);
        }
        this.f2230c.voiceCheck(db);
    }

    @Override // p029c5.RunnableC2675c.a
    /* renamed from: b */
    public void mo2187b() throws JSONException {
        if (this.f2228a.m19208f()) {
            this.f2228a.m19212j();
        }
    }

    @Override // p183d5.C5700a.a
    /* renamed from: c */
    public void mo2189c() {
        Log.d(f2226e, "asr open");
        this.f2230c.timeCheck();
    }

    @Override // p183d5.C5700a.a
    /* renamed from: d */
    public void mo2190d(int code, String reason) throws IllegalStateException {
        Log.d(f2226e, "asr err code:" + code + " reason:" + reason);
        Iterator<InterfaceC6134b> it = this.f2231d.iterator();
        while (it.hasNext()) {
            it.next().mo17445b(code, reason);
        }
        m2197k();
    }

    @Override // p183d5.C5700a.a
    /* renamed from: e */
    public void mo2191e(String text, boolean isFinal) {
        Log.d(f2226e, "onAsrResult:" + text + " " + isFinal);
        if (!TextUtils.isEmpty(text)) {
            text = text.replaceAll("[\\p{Punct}]$", "").replaceAll("小心小心", "小星小星");
            m2198l(text, false);
        }
        if (!isFinal) {
            this.f2230c.timeCheck();
        } else if (text.length() == 4 && C6133a.m20597f().m20603g()) {
            C6133a.m20597f().m20608l();
        } else {
            m2198l(text, true);
        }
    }

    @Override // com.chaoxing.aicore.asr.audio.RunnableC5147a.a
    /* renamed from: f */
    public void mo2192f(byte[] data, int length) {
        if (this.f2228a.m19208f()) {
            this.f2228a.m19211i(data, length);
        }
    }

    @Override // p183d5.C5700a.a
    /* renamed from: g */
    public void mo2193g() {
        Log.d(f2226e, "asr close");
    }

    @Override // com.chaoxing.aicore.asr.audio.RunnableC5147a.a
    /* renamed from: h */
    public void mo2194h(int code, String reason, Throwable tr) {
        Log.d(f2226e, "asr audio err:" + code + " reason:" + reason);
    }

    /* renamed from: i */
    public void m2195i(InterfaceC6134b listener) {
        if (this.f2231d.contains(listener)) {
            return;
        }
        this.f2231d.add(listener);
    }

    /* renamed from: j */
    public C2676d m2196j() {
        return f2227f;
    }

    /* renamed from: l */
    public final void m2198l(String text, boolean isEnd) {
        Iterator<InterfaceC6134b> it = this.f2231d.iterator();
        while (it.hasNext()) {
            it.next().mo17444a(text, isEnd);
        }
    }

    /* renamed from: m */
    public void m2199m(InterfaceC6134b listener) {
        this.f2231d.remove(listener);
    }

    /* renamed from: n */
    public final void m2200n() {
        AiAsrConfig aiAsrConfig = new AiAsrConfig();
        aiAsrConfig.mode = "2pass";
        aiAsrConfig.chunk_size = new int[]{5, 10, 5};
        aiAsrConfig.chunk_interval = 10;
        aiAsrConfig.wav_name = "android";
        aiAsrConfig.wav_format = "pcm";
        aiAsrConfig.audio_fs = 16000;
        aiAsrConfig.is_speaking = true;
        C5700a c5700a = new C5700a(aiAsrConfig);
        this.f2228a = c5700a;
        c5700a.m19214l(this);
    }

    /* renamed from: o */
    public final void m2201o() {
        RunnableC5147a runnableC5147a = new RunnableC5147a();
        this.f2229b = runnableC5147a;
        runnableC5147a.setAudioCallback(this);
    }

    /* renamed from: p */
    public void m2202p() {
        if (this.f2229b.start()) {
            this.f2228a.m19206d();
        }
    }

    /* renamed from: q */
    public void m2203q() throws IllegalStateException {
        this.f2230c.stopCheck();
        this.f2229b.stop();
        this.f2228a.m19205c();
    }

    public C2676d() {
        RunnableC2675c runnableC2675c = new RunnableC2675c(12);
        this.f2230c = runnableC2675c;
        this.f2231d = new CopyOnWriteArrayList();
        m2201o();
        m2200n();
        runnableC2675c.setCallback(this);
    }

    /* renamed from: k */
    public final void m2197k() throws IllegalStateException {
        m2203q();
        Iterator<InterfaceC6134b> it = this.f2231d.iterator();
        while (it.hasNext()) {
            it.next().mo20615d();
        }
    }
}
