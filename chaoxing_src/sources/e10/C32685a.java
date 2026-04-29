package e10;

import android.content.Context;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.rtcengine.device.impl.C29936b;
import h10.C33504b;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import l00.C37291c;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32685a {

    /* renamed from: a */
    public static final C32685a f126205a = new C32685a();

    /* renamed from: b */
    public static final InterfaceC32690f f126206b = new C33504b();

    /* renamed from: c */
    public static final InterfaceC32691g f126207c = new C29936b();

    /* renamed from: d */
    public static volatile boolean f126208d;

    @InterfaceC38930o
    /* renamed from: a */
    public static final void m132891a(int i11) {
        f126207c.mo121293c(i11);
    }

    @InterfaceC38930o
    /* renamed from: b */
    public static final synchronized void m132892b(Context context, String crashDir) {
        try {
            C35645f0.m144276p(context, "context");
            C35645f0.m144276p(crashDir, "crashDir");
            if (f126208d) {
                C37291c.m153268j("RKDeviceManager", "RKDeviceManager  is already create");
            } else {
                C37291c.m153262d("RKDeviceManager", "RKDeviceManager  create");
                f126208d = true;
                f126207c.mo121290a(context, crashDir);
                f126206b.mo132911b(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @InterfaceC38930o
    /* renamed from: c */
    public static final synchronized void m132893c() {
        try {
            if (f126208d) {
                C37291c.m153262d("RKDeviceManager", "RKDeviceManager  destroy");
                f126208d = false;
                f126206b.release();
                f126207c.destroy();
            } else {
                C37291c.m153268j("RKDeviceManager", "RKDeviceManager  is already destroy");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public static final InterfaceC32690f m132894e() {
        return f126206b;
    }

    @InterfaceC38930o
    /* renamed from: g */
    public static final AudioSpeakModel m132896g() {
        return f126207c.mo121289a();
    }

    /* renamed from: h */
    public static final InterfaceC32691g m132897h() {
        return f126207c;
    }

    @InterfaceC38930o
    /* renamed from: j */
    public static final void m132899j(Context context) {
        C35645f0.m144276p(context, "context");
        f126206b.mo132911b(context);
    }

    @InterfaceC38930o
    /* renamed from: k */
    public static final void m132900k(InterfaceC32688d callback) {
        C35645f0.m144276p(callback, "callback");
        f126207c.mo121291a(callback);
        f126206b.mo132914c(callback);
    }

    @InterfaceC38930o
    /* renamed from: l */
    public static final void m132901l(InterfaceC32688d callback) {
        C35645f0.m144276p(callback, "callback");
        f126207c.mo121292b(callback);
        f126206b.mo132912b(callback);
    }

    /* renamed from: d */
    public final List<AudioSpeakModel> m132903d() {
        return f126207c.getAudioRoutes();
    }

    @InterfaceC38930o
    /* renamed from: m */
    public static final boolean m132902m(AudioSpeakModel speakModel) {
        C35645f0.m144276p(speakModel, "speakModel");
        return f126207c.mo121294d(speakModel);
    }

    @InterfaceC38930o
    /* renamed from: f */
    public static /* synthetic */ void m132895f() {
    }

    @InterfaceC38930o
    /* renamed from: i */
    public static /* synthetic */ void m132898i() {
    }
}
