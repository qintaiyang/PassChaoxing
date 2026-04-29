package x861x;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.SynthesizerListener;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import z861z.C7935d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7772e extends z963z implements C7935d.c {

    /* renamed from: g */
    public Context f23945g;

    /* renamed from: h */
    public C7935d f23946h;

    /* renamed from: i */
    public C7935d f23947i;

    @Override // z861z.C7935d.c
    /* renamed from: a */
    public void mo25538a() {
        synchronized (this) {
            try {
                C7935d c7935d = this.f23947i;
                if (c7935d != null) {
                    c7935d.m26313s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean destroy() {
        m25540g(false);
        super.destroy();
        return true;
    }

    /* renamed from: f */
    public final int m25539f(String str, SynthesizerListener synthesizerListener, String str2) {
        DebugLog.LogD("new Session Start");
        C7935d c7935d = new C7935d(this.f23945g);
        this.f23946h = c7935d;
        c7935d.m26311k(this);
        int iM26308g = this.f23946h.m26308g(str, ((z743z) this).mSessionParams, synthesizerListener, true, ((z743z) this).mSessionParams.m20749c("tts_audio_path"));
        if (!TextUtils.isEmpty(str2)) {
            C7935d c7935d2 = new C7935d(this.f23945g);
            this.f23947i = c7935d2;
            c7935d2.m26311k(this);
            this.f23947i.m26310j(str2, ((z743z) this).mSessionParams);
        }
        return iM26308g;
    }

    /* renamed from: g */
    public void m25540g(boolean z9) {
        DebugLog.LogD("stopSpeaking enter:" + z9);
        synchronized (this) {
            try {
                if (this.f23946h != null) {
                    DebugLog.LogD("-->stopSpeaking cur");
                    this.f23946h.cancel(z9);
                    this.f23946h = null;
                }
                if (this.f23947i != null) {
                    DebugLog.LogD("-->stopSpeaking cur next");
                    this.f23947i.cancel(false);
                    this.f23947i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("stopSpeaking leave");
    }

    /* renamed from: h */
    public int m25541h() {
        int iM26312p;
        DebugLog.LogD("getState enter");
        synchronized (this) {
            try {
                C7935d c7935d = this.f23946h;
                iM26312p = c7935d != null ? c7935d.m26312p() : 4;
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("getState leave");
        return iM26312p;
    }

    public boolean isSpeaking() {
        boolean zIsSpeaking;
        DebugLog.LogD("isSpeaking enter");
        synchronized (this) {
            try {
                C7935d c7935d = this.f23946h;
                zIsSpeaking = c7935d != null ? c7935d.isSpeaking() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("isSpeaking leave");
        return zIsSpeaking;
    }

    public void pauseSpeaking() {
        DebugLog.LogD("pauseSpeaking enter");
        synchronized (this) {
            try {
                C7935d c7935d = this.f23946h;
                if (c7935d != null) {
                    c7935d.pauseSpeaking();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("pauseSpeaking leave");
    }

    public void resumeSpeaking() {
        DebugLog.LogD("resumeSpeaking enter");
        synchronized (this) {
            try {
                C7935d c7935d = this.f23946h;
                if (c7935d != null) {
                    c7935d.resumeSpeaking();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("resumeSpeaking leave");
    }

    public int startSpeaking(String str, SynthesizerListener synthesizerListener) {
        int i9;
        int iM25539f;
        DebugLog.LogD("startSpeaking enter");
        synchronized (this) {
            try {
                String strM20764u = ((z743z) this).mSessionParams.m20764u("next_text");
                C7935d c7935d = this.f23946h;
                i9 = 0;
                if (c7935d != null && c7935d.isSpeaking()) {
                    this.f23946h.cancel(((z743z) this).mSessionParams.m20756j("tts_interrupt_error", false));
                }
                C7935d c7935d2 = this.f23947i;
                if (c7935d2 == null) {
                    iM25539f = m25539f(str, synthesizerListener, strM20764u);
                } else if (str.equals(c7935d2.f24841p)) {
                    C7935d c7935d3 = this.f23947i;
                    if (c7935d3.f24842q == null && c7935d3.f24839n) {
                        this.f23947i = null;
                        if (!TextUtils.isEmpty(strM20764u)) {
                            C7935d c7935d4 = new C7935d(this.f23945g);
                            this.f23947i = c7935d4;
                            c7935d4.m26311k(this);
                            this.f23947i.m26310j(strM20764u, ((z743z) this).mSessionParams);
                        }
                        this.f23946h = c7935d3;
                        c7935d3.m26309i(synthesizerListener);
                        this.f23946h.resumeSpeaking();
                        if (this.f23946h.f24840o) {
                            mo25538a();
                            DebugLog.LogD("startSpeaking NextSession pause");
                        }
                    }
                    c7935d3.cancel(false);
                    this.f23947i = null;
                    iM25539f = m25539f(str, synthesizerListener, strM20764u);
                } else {
                    this.f23947i.cancel(false);
                    this.f23947i = null;
                    iM25539f = m25539f(str, synthesizerListener, strM20764u);
                }
                i9 = iM25539f;
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("startSpeaking leave");
        return i9;
    }

    public int synthesizeToUri(String str, String str2, SynthesizerListener synthesizerListener) {
        int iM26307f;
        DebugLog.LogD("synthesizeToUri enter");
        synchronized (this) {
            try {
                C7935d c7935d = this.f23946h;
                if (c7935d != null && c7935d.isSpeaking()) {
                    this.f23946h.cancel(((z743z) this).mSessionParams.m20756j("tts_interrupt_error", false));
                }
                C7935d c7935d2 = new C7935d(this.f23945g);
                this.f23946h = c7935d2;
                iM26307f = c7935d2.m26307f(str, str2, ((z743z) this).mSessionParams, synthesizerListener);
            } catch (Throwable th) {
                throw th;
            }
        }
        DebugLog.LogD("synthesizeToUri leave");
        return iM26307f;
    }

    public C7772e(Context context) {
        super(context);
        this.f23945g = null;
        this.f23946h = null;
        this.f23947i = null;
        this.f23945g = context.getApplicationContext();
    }
}
