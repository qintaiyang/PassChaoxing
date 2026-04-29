package p059c5;

import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.aicore.asr.audio.RunnableC5673a;
import com.chaoxing.aicore.asr.core.AiAsrConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p059c5.RunnableC3124c;
import p1154ze.C41926a;
import p505d5.C32391a;
import p734l5.C37324a;
import p734l5.InterfaceC37325b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3125d implements RunnableC5673a.a, C32391a.a, RunnableC3124c.a {

    /* renamed from: e */
    public static final String f3733e = "d";

    /* renamed from: f */
    public static final C3125d f3734f = new C3125d();

    /* renamed from: a */
    public C32391a f3735a;

    /* renamed from: b */
    public RunnableC5673a f3736b;

    /* renamed from: c */
    public final RunnableC3124c f3737c;

    /* renamed from: d */
    public final List<InterfaceC37325b> f3738d;

    @Override // com.chaoxing.aicore.asr.audio.RunnableC5673a.a
    /* renamed from: a */
    public void mo5149a(int db2) {
        Log.d(f3733e, "asr audio volume:" + db2);
        Iterator<InterfaceC37325b> it = this.f3738d.iterator();
        while (it.hasNext()) {
            it.next().mo20705c(db2);
        }
        this.f3737c.voiceCheck(db2);
    }

    @Override // p059c5.RunnableC3124c.a
    /* renamed from: b */
    public void mo5148b() {
        if (this.f3735a.m131965f()) {
            this.f3735a.m131969j();
        }
    }

    @Override // p505d5.C32391a.a
    /* renamed from: c */
    public void mo5150c() {
        Log.d(f3733e, "asr open");
        this.f3737c.timeCheck();
    }

    @Override // p505d5.C32391a.a
    /* renamed from: d */
    public void mo5151d(int code, String reason) throws IllegalStateException {
        Log.d(f3733e, "asr err code:" + code + " reason:" + reason);
        Iterator<InterfaceC37325b> it = this.f3738d.iterator();
        while (it.hasNext()) {
            it.next().mo20704b(code, reason);
        }
        m5158k();
    }

    @Override // p505d5.C32391a.a
    /* renamed from: e */
    public void mo5152e(String text, boolean isFinal) {
        Log.d(f3733e, "onAsrResult:" + text + " " + isFinal);
        if (!TextUtils.isEmpty(text)) {
            text = text.replaceAll("[\\p{Punct}]$", "").replaceAll("小心小心", "小星小星");
            m5159l(text, false);
        }
        if (!isFinal) {
            this.f3737c.timeCheck();
        } else if (text.length() == 4 && C37324a.m153572f().m153578g()) {
            C37324a.m153572f().m153583l();
        } else {
            m5159l(text, true);
        }
    }

    @Override // com.chaoxing.aicore.asr.audio.RunnableC5673a.a
    /* renamed from: f */
    public void mo5153f(byte[] data, int length) {
        if (this.f3735a.m131965f()) {
            this.f3735a.m131968i(data, length);
        }
    }

    @Override // p505d5.C32391a.a
    /* renamed from: g */
    public void mo5154g() {
        Log.d(f3733e, "asr close");
    }

    @Override // com.chaoxing.aicore.asr.audio.RunnableC5673a.a
    /* renamed from: h */
    public void mo5155h(int code, String reason, Throwable tr2) {
        Log.d(f3733e, "asr audio err:" + code + " reason:" + reason);
    }

    /* renamed from: i */
    public void m5156i(InterfaceC37325b listener) {
        if (this.f3738d.contains(listener)) {
            return;
        }
        this.f3738d.add(listener);
    }

    /* renamed from: j */
    public C3125d m5157j() {
        return f3734f;
    }

    /* renamed from: l */
    public final void m5159l(String text, boolean isEnd) {
        Iterator<InterfaceC37325b> it = this.f3738d.iterator();
        while (it.hasNext()) {
            it.next().mo20703a(text, isEnd);
        }
    }

    /* renamed from: m */
    public void m5160m(InterfaceC37325b listener) {
        this.f3738d.remove(listener);
    }

    /* renamed from: n */
    public final void m5161n() {
        AiAsrConfig aiAsrConfig = new AiAsrConfig();
        aiAsrConfig.mode = C41926a.f152245d;
        aiAsrConfig.chunk_size = new int[]{5, 10, 5};
        aiAsrConfig.chunk_interval = 10;
        aiAsrConfig.wav_name = "android";
        aiAsrConfig.wav_format = "pcm";
        aiAsrConfig.audio_fs = 16000;
        aiAsrConfig.is_speaking = true;
        C32391a c32391a = new C32391a(aiAsrConfig);
        this.f3735a = c32391a;
        c32391a.m131971l(this);
    }

    /* renamed from: o */
    public final void m5162o() {
        RunnableC5673a runnableC5673a = new RunnableC5673a();
        this.f3736b = runnableC5673a;
        runnableC5673a.setAudioCallback(this);
    }

    /* renamed from: p */
    public void m5163p() {
        if (this.f3736b.start()) {
            this.f3735a.m131963d();
        }
    }

    /* renamed from: q */
    public void m5164q() throws IllegalStateException {
        this.f3737c.stopCheck();
        this.f3736b.stop();
        this.f3735a.m131962c();
    }

    public C3125d() {
        RunnableC3124c runnableC3124c = new RunnableC3124c(12);
        this.f3737c = runnableC3124c;
        this.f3738d = new CopyOnWriteArrayList();
        m5162o();
        m5161n();
        runnableC3124c.setCallback(this);
    }

    /* renamed from: k */
    public final void m5158k() throws IllegalStateException {
        m5164q();
        Iterator<InterfaceC37325b> it = this.f3738d.iterator();
        while (it.hasNext()) {
            it.next().mo153590d();
        }
    }
}
