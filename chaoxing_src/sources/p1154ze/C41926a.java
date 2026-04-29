package p1154ze;

import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.aicore.asr.core.AiAsrConfig;
import com.chaoxing.android.log.C6335d;
import p505d5.C32391a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ze.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41926a implements C32391a.a {

    /* renamed from: c */
    public static final String f152244c = "a";

    /* renamed from: d */
    public static final String f152245d = "2pass";

    /* renamed from: e */
    public static final String f152246e = "offline";

    /* renamed from: a */
    public C32391a f152247a;

    /* renamed from: b */
    public a f152248b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ze.a$a */
    public interface a {
        /* renamed from: a */
        void mo34343a(String text, boolean isEnd);

        /* renamed from: b */
        void mo34344b(int code, String reason);

        /* renamed from: c */
        void mo34345c();
    }

    /* renamed from: a */
    public void m169645a() {
        C32391a c32391a = this.f152247a;
        if (c32391a != null) {
            c32391a.m131963d();
        }
    }

    /* renamed from: b */
    public void m169646b() {
        try {
            if (this.f152247a.m131965f()) {
                this.f152247a.m131969j();
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f152244c, "onAsrAutoEnd error:", e11);
        }
    }

    @Override // p505d5.C32391a.a
    /* renamed from: c */
    public void mo5150c() {
        a aVar = this.f152248b;
        if (aVar != null) {
            aVar.mo34345c();
        }
        Log.d(f152244c, "asr open");
    }

    @Override // p505d5.C32391a.a
    /* renamed from: d */
    public void mo5151d(int code, String reason) {
        Log.d(f152244c, "asr err code:" + code + " reason:" + reason);
        a aVar = this.f152248b;
        if (aVar != null) {
            aVar.mo34344b(code, reason);
        }
    }

    @Override // p505d5.C32391a.a
    /* renamed from: e */
    public void mo5152e(String text, boolean isFinal) {
        a aVar;
        Log.d(f152244c, "onAsrResult:" + text + " " + isFinal);
        if (TextUtils.isEmpty(text) || (aVar = this.f152248b) == null) {
            return;
        }
        aVar.mo34343a(text, isFinal);
    }

    /* renamed from: f */
    public void m169647f(byte[] data, int length) {
        try {
            C32391a c32391a = this.f152247a;
            if (c32391a == null || !c32391a.m131965f()) {
                return;
            }
            this.f152247a.m131968i(data, length);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f152244c, "onAudioData error:", e11);
        }
    }

    @Override // p505d5.C32391a.a
    /* renamed from: g */
    public void mo5154g() {
        Log.d(f152244c, "asr close");
    }

    /* renamed from: j */
    public void m169650j(a mOnRecognizeListener) {
        this.f152248b = mOnRecognizeListener;
    }

    /* renamed from: k */
    public final void m169651k(String mode) {
        AiAsrConfig aiAsrConfig = new AiAsrConfig();
        aiAsrConfig.mode = mode;
        aiAsrConfig.chunk_size = new int[]{5, 10, 5};
        aiAsrConfig.chunk_interval = 10;
        aiAsrConfig.wav_name = "android";
        aiAsrConfig.wav_format = "pcm";
        aiAsrConfig.audio_fs = 16000;
        aiAsrConfig.is_speaking = true;
        C32391a c32391a = new C32391a(aiAsrConfig);
        this.f152247a = c32391a;
        c32391a.m131971l(this);
    }

    /* renamed from: l */
    public void m169652l() {
        try {
            C32391a c32391a = this.f152247a;
            if (c32391a == null || c32391a.m131965f()) {
                return;
            }
            m169645a();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f152244c, "startRecognize error:", e11);
        }
    }

    /* renamed from: m */
    public void m169653m() {
        C32391a c32391a = this.f152247a;
        if (c32391a != null) {
            c32391a.m131962c();
        }
    }

    public C41926a(String mode) {
        m169651k(mode);
    }

    /* renamed from: h */
    public void m169648h() {
        m169646b();
    }

    /* renamed from: i */
    public void m169649i() {
        m169653m();
        this.f152248b = null;
        this.f152247a = null;
    }
}
