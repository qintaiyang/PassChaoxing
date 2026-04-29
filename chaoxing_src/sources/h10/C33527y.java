package h10;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.rtcengine.device.media.video.C29959k;
import com.rkcloud.rtcengine.device.media.video.C29960l;
import e10.C32685a;
import e10.C32689e;
import e10.C32694j;
import e10.InterfaceC32686b;
import e10.InterfaceC32690f;
import e10.InterfaceC32692h;
import f10.C32943c;
import f10.C32945e;
import f10.InterfaceC32946f;
import g10.C33211f;
import g10.InterfaceC33208c;
import g10.InterfaceC33215j;
import i10.C33771f;
import i10.InterfaceC33775h;
import i10.InterfaceC33776h0;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.C35487h2;
import kotlin.collections.C35378g0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l00.C37291c;
import l00.InterfaceC37290b;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.CapturerObserver;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaSource;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.ScreenCapture;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
import org.webrtc.audio.AudioDeviceModuleAndroid;
import p951t.C40111a;
import t00.C40116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h10.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C33527y implements InterfaceC32692h, InterfaceC33775h {

    /* renamed from: x */
    public static final a f128307x = new a(null);

    /* renamed from: a */
    public final InterfaceC32690f f128308a;

    /* renamed from: b */
    public final InterfaceC37290b f128309b;

    /* renamed from: c */
    public final boolean f128310c;

    /* renamed from: d */
    public final InterfaceC32686b f128311d;

    /* renamed from: e */
    public final Lock f128312e;

    /* renamed from: f */
    public boolean f128313f;

    /* renamed from: g */
    public C29960l f128314g;

    /* renamed from: h */
    public AudioDeviceModuleAndroid f128315h;

    /* renamed from: i */
    public PeerConnectionFactory f128316i;

    /* renamed from: j */
    public volatile boolean f128317j;

    /* renamed from: k */
    public final ConcurrentHashMap f128318k;

    /* renamed from: l */
    public C33771f f128319l;

    /* renamed from: m */
    public ScreenCapture f128320m;

    /* renamed from: n */
    public int f128321n;

    /* renamed from: o */
    public int f128322o;

    /* renamed from: p */
    public int f128323p;

    /* renamed from: q */
    public String f128324q;

    /* renamed from: r */
    public AudioManager f128325r;

    /* renamed from: s */
    public Handler f128326s;

    /* renamed from: t */
    public int f128327t;

    /* renamed from: u */
    public final b f128328u;

    /* renamed from: v */
    public final List f128329v;

    /* renamed from: w */
    public int f128330w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h10.y$b */
    public static final class b implements InterfaceC33776h0 {
        @Override // i10.InterfaceC33776h0
        /* renamed from: a */
        public boolean mo135713a(ByteBuffer byteBuffer, int i11, int i12, int i13) {
            C35645f0.m144276p(byteBuffer, "byteBuffer");
            return C33527y.this.m135702B().startLoopbackRecording(byteBuffer, i11, i12, i13);
        }

        public b() {
        }

        @Override // i10.InterfaceC33776h0
        /* renamed from: a */
        public void mo135712a(int i11) {
            C33527y.this.m135702B().loopbackRecordedDataIsAvaileable(i11);
        }
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: a */
    public void mo132929a(boolean z11) {
        C29960l c29960l = this.f128314g;
        if (c29960l != null) {
            c29960l.m121398d(z11);
        }
    }

    @Override // i10.InterfaceC33775h
    /* renamed from: g */
    public void mo135706g() {
        m135710y("onAudioTrackStart");
        this.f128327t = 0;
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: h */
    public boolean mo132932h() {
        return m135702B().loopbackRecording();
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: k */
    public boolean mo132935k() {
        return m135702B().startRecording();
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: l */
    public boolean mo132937l() {
        return m135702B().stopRecording();
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: m */
    public void mo132938m() {
        ScreenCapture screenCapture = this.f128320m;
        if (screenCapture != null) {
            m135710y("disposeShareTrack " + screenCapture.hashCode());
            this.f128308a.mo132909a(this.f128324q);
            ScreenCapture screenCapture2 = this.f128320m;
            if (screenCapture2 != null) {
                screenCapture2.stopCapture();
            }
            this.f128320m = null;
        }
    }

    @Override // g10.InterfaceC33206a
    /* renamed from: q */
    public void mo134904q(double d11) {
        if (d11 == 0.0d) {
            int i11 = this.f128330w + 1;
            this.f128330w = i11;
            if (i11 > 5) {
                mo134905g(C33211f.f127623a);
                this.f128330w = 0;
            }
        }
        if (d11 > 0.0d) {
            this.f128330w = 0;
        }
    }

    public C33527y(InterfaceC32690f capture, InterfaceC37290b interfaceC37290b, boolean z11, InterfaceC32686b interfaceC32686b) {
        C35645f0.m144276p(capture, "capture");
        this.f128308a = capture;
        this.f128309b = interfaceC37290b;
        this.f128310c = z11;
        this.f128311d = interfaceC32686b;
        this.f128312e = new ReentrantLock();
        this.f128318k = new ConcurrentHashMap();
        this.f128321n = 1280;
        this.f128322o = 720;
        this.f128323p = 10;
        this.f128324q = "";
        this.f128328u = new b();
        this.f128329v = C35378g0.m142517l("");
    }

    /* renamed from: A */
    public final PeerConnectionFactory m135701A() {
        m135710y("createPeerConnectionFactory: ");
        PeerConnectionFactory.Builder builder = PeerConnectionFactory.builder();
        this.f128314g = new C29960l(C32689e.m132907a(), false, false, 6, null);
        C29959k c29959k = new C29959k(C32689e.m132907a());
        C29960l c29960l = this.f128314g;
        if (c29960l != null) {
            c29960l.m121398d(m135703C());
        }
        PeerConnectionFactory peerConnectionFactoryCreatePeerConnectionFactory = builder.setAudioDeviceModule(this.f128315h).setVideoEncoderFactory(this.f128314g).setVideoDecoderFactory(c29959k).createPeerConnectionFactory();
        C35645f0.m144275o(peerConnectionFactoryCreatePeerConnectionFactory, "createPeerConnectionFactory(...)");
        return peerConnectionFactoryCreatePeerConnectionFactory;
    }

    /* renamed from: B */
    public final AudioDeviceModuleAndroid m135702B() {
        AudioDeviceModuleAndroid audioDeviceModuleAndroid = this.f128315h;
        C35645f0.m144273m(audioDeviceModuleAndroid);
        return audioDeviceModuleAndroid;
    }

    /* renamed from: C */
    public boolean m135703C() {
        return this.f128313f;
    }

    /* renamed from: D */
    public final MediaConstraints m135704D() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googEchoCancellation", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googEchoCancellation2", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googDAEchoCancellation", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googAutoGainControl", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googAutoGainControl2", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googNoiseSuppression", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googNoiseSuppression2", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googTypingNoiseDetection", C40111a.f146200j));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googAudioMirroring", "false"));
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("googHighpassFilter", C40111a.f146200j));
        return mediaConstraints;
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: a */
    public PeerConnectionFactory mo132927a() {
        PeerConnectionFactory peerConnectionFactory = this.f128316i;
        C35645f0.m144273m(peerConnectionFactory);
        return peerConnectionFactory;
    }

    @Override // i10.InterfaceC33775h
    /* renamed from: d */
    public void mo135705d() {
        m135711z("onAudioTrackStop");
    }

    @Override // e10.InterfaceC32692h
    public void dispose() {
        this.f128312e.lock();
        if (this.f128317j) {
            m135710y("dispose:");
            this.f128317j = false;
            C33771f c33771f = this.f128319l;
            if (c33771f != null) {
                c33771f.m136734l();
            }
            synchronized (this.f128318k) {
                try {
                    for (Map.Entry entry : this.f128318k.entrySet()) {
                        ((C32943c) entry.getValue()).m133977a();
                        this.f128308a.mo132909a((String) entry.getKey());
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f128318k.clear();
            mo132938m();
            PeerConnectionFactory peerConnectionFactory = this.f128316i;
            if (peerConnectionFactory != null) {
                peerConnectionFactory.dispose();
            }
            this.f128316i = null;
            this.f128315h = null;
            this.f128326s = null;
        }
        this.f128312e.unlock();
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: e */
    public boolean mo132931e() {
        this.f128308a.mo132922i(this.f128328u);
        return true;
    }

    @Override // g10.InterfaceC33216k
    /* renamed from: h */
    public void mo134906h(final InterfaceC33215j error) {
        C35645f0.m144276p(error, "error");
        Handler handler = this.f128326s;
        if (handler != null) {
            handler.post(new Runnable() { // from class: h10.x
                @Override // java.lang.Runnable
                public final void run() {
                    C33527y.m135700u(this.f128305a, error);
                }
            });
        }
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: j */
    public boolean mo132933j() {
        this.f128308a.mo132923j(this.f128328u);
        return m135702B().stopLoopbackRecording();
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: k */
    public void mo132934k(String id2, InterfaceC32946f type) {
        C35645f0.m144276p(id2, "id");
        C35645f0.m144276p(type, "type");
        String str = id2 + "_" + type.mo133976a();
        m135710y("disposeTrack: : " + str);
        synchronized (this.f128318k) {
            try {
                C32943c c32943c = (C32943c) this.f128318k.get(str);
                if (c32943c != null) {
                    c32943c.m133977a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f128308a.mo132909a(str);
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: l */
    public VideoTrack mo132936l(String id2, InterfaceC32946f type) {
        C35645f0.m144276p(id2, "id");
        C35645f0.m144276p(type, "type");
        String str = id2 + "_" + type.mo133976a();
        m135710y("videoTrack: " + str);
        C32943c c32943cM135708w = (C32943c) this.f128318k.get(str);
        if (c32943cM135708w == null) {
            c32943cM135708w = m135708w(str);
        }
        MediaSource mediaSourceM133978b = c32943cM135708w.m133978b();
        C35645f0.m144274n(mediaSourceM133978b, "null cannot be cast to non-null type org.webrtc.VideoSource");
        InterfaceC32690f interfaceC32690f = this.f128308a;
        CapturerObserver capturerObserver = ((VideoSource) mediaSourceM133978b).getCapturerObserver();
        C35645f0.m144275o(capturerObserver, "getCapturerObserver(...)");
        interfaceC32690f.mo132926r(str, capturerObserver, type);
        MediaStreamTrack mediaStreamTrackM133979c = c32943cM135708w.m133979c();
        C35645f0.m144274n(mediaStreamTrackM133979c, "null cannot be cast to non-null type org.webrtc.VideoTrack");
        return (VideoTrack) mediaStreamTrackM133979c;
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: n */
    public MediaStreamTrack mo132940n(String id2, int i11, int i12, int i13) {
        CapturerObserver capturerObserver;
        C35645f0.m144276p(id2, "id");
        C32945e c32945e = C32945e.f126943a;
        String str = id2 + "_" + c32945e.mo133976a();
        this.f128324q = str;
        m135710y("shareTrack: " + str + " width:" + i11 + " height:" + i12 + " fps:" + i13);
        if (this.f128320m == null) {
            this.f128320m = new ScreenCapture(mo132927a());
        }
        ScreenCapture screenCapture = this.f128320m;
        if (screenCapture != null && (capturerObserver = screenCapture.getCapturerObserver()) != null) {
            this.f128308a.mo132926r(this.f128324q, capturerObserver, c32945e);
        }
        this.f128321n = Math.max(i11, i12);
        this.f128322o = Math.min(i11, i12);
        this.f128323p = i13;
        ScreenCapture screenCapture2 = this.f128320m;
        C35645f0.m144273m(screenCapture2);
        return screenCapture2.startCapture(id2, this.f128321n, this.f128322o, i13);
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: s */
    public AudioTrack mo132941s(String id2, InterfaceC32946f type) {
        C35645f0.m144276p(id2, "id");
        C35645f0.m144276p(type, "type");
        String str = id2 + "_" + type.mo133976a();
        m135710y("audioTrack: " + str);
        C32943c c32943cM135707v = (C32943c) this.f128318k.get(str);
        if (c32943cM135707v == null) {
            c32943cM135707v = m135707v(str);
        }
        MediaStreamTrack mediaStreamTrackM133979c = c32943cM135707v.m133979c();
        C35645f0.m144274n(mediaStreamTrackM133979c, "null cannot be cast to non-null type org.webrtc.AudioTrack");
        return (AudioTrack) mediaStreamTrackM133979c;
    }

    /* renamed from: v */
    public final C32943c m135707v(String str) {
        this.f128312e.lock();
        m135710y("createAudioTrack--enter userId = " + str + " ");
        Object obj = this.f128318k.get(str);
        if (obj == null) {
            AudioSource audioSourceCreateAudioSource = mo132927a().createAudioSource(m135704D());
            AudioTrack audioTrackCreateAudioTrack = mo132927a().createAudioTrack(str, audioSourceCreateAudioSource);
            C35645f0.m144273m(audioSourceCreateAudioSource);
            C35645f0.m144273m(audioTrackCreateAudioTrack);
            C32943c c32943c = new C32943c(str, audioSourceCreateAudioSource, audioTrackCreateAudioTrack);
            this.f128318k.put(str, c32943c);
            obj = c32943c;
        }
        this.f128312e.unlock();
        return (C32943c) obj;
    }

    /* renamed from: w */
    public final C32943c m135708w(String str) {
        C32943c c32943c;
        m135710y("createVideoTrack--enter userId = " + str);
        Object obj = this.f128318k.get(str);
        if (obj == null) {
            synchronized (this.f128318k) {
                VideoSource videoSourceCreateVideoSource = mo132927a().createVideoSource(false);
                VideoTrack videoTrackCreateVideoTrack = mo132927a().createVideoTrack(str, videoSourceCreateVideoSource);
                C35645f0.m144273m(videoSourceCreateVideoSource);
                C35645f0.m144273m(videoTrackCreateVideoTrack);
                c32943c = new C32943c(str, videoSourceCreateVideoSource, videoTrackCreateVideoTrack);
                this.f128318k.put(str, c32943c);
                C35487h2 c35487h2 = C35487h2.f133515a;
            }
            obj = c32943c;
        }
        m135710y("createVideoTrack--end ");
        return (C32943c) obj;
    }

    /* renamed from: x */
    public final boolean m135709x(String str) {
        Object next;
        Iterator it = this.f128329v.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C35645f0.m144267g((String) next, str)) {
                break;
            }
        }
        return next != null;
    }

    /* renamed from: y */
    public final void m135710y(String str) {
        InterfaceC37290b interfaceC37290b = this.f128309b;
        if (interfaceC37290b != null) {
            interfaceC37290b.mo153259d("RkPeerConnectionHandlerImpl", str);
        } else {
            C37291c.m153262d("RkPeerConnectionHandlerImpl", str);
        }
    }

    /* renamed from: z */
    public final void m135711z(String str) {
        InterfaceC37290b interfaceC37290b = this.f128309b;
        if (interfaceC37290b != null) {
            interfaceC37290b.mo153258c("RkPeerConnectionHandlerImpl", str);
        } else {
            C37291c.m153268j("RkPeerConnectionHandlerImpl", str);
        }
    }

    /* renamed from: u */
    public static final void m135700u(C33527y c33527y, InterfaceC33215j interfaceC33215j) {
        c33527y.m135711z("onAudioTrackError " + interfaceC33215j.getMessage());
        if (!c33527y.f128317j) {
            c33527y.m135711z("onAudioTrackError factoryInit == false");
            return;
        }
        int i11 = c33527y.f128327t + 1;
        c33527y.f128327t = i11;
        if (i11 > 5) {
            c33527y.m135711z("onAudioTrackError audioTrackErrorCount =" + i11 + " ,report");
            InterfaceC32686b interfaceC32686b = c33527y.f128311d;
            if (interfaceC32686b != null) {
                interfaceC32686b.mo4916d(interfaceC33215j.getMessage());
                return;
            }
            return;
        }
        c33527y.m135711z("onAudioTrackError audioTrackErrorCount =" + i11 + " , rkAudioTrack.restart");
        C33771f c33771f = c33527y.f128319l;
        if (c33771f != null) {
            c33771f.m136734l();
        }
        C33771f c33771f2 = c33527y.f128319l;
        if (c33771f2 != null) {
            c33771f2.m136733k();
        }
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: a */
    public void mo132928a(Context context) {
        C35645f0.m144276p(context, "context");
        this.f128312e.lock();
        if (!this.f128317j) {
            this.f128317j = true;
            m135710y("initFactory: ");
            if (this.f128310c && this.f128315h == null) {
                Looper looperM132947d = C32694j.f126211a.m132947d();
                this.f128326s = looperM132947d != null ? new Handler(looperM132947d) : null;
                this.f128315h = AudioDeviceModuleAndroid.builder(context).setCaptureCallback(this.f128308a).setUseHardwareNoiseSuppressor(false).setUseHardwareAcousticEchoCanceler(false).createAudioDeviceModule();
                this.f128319l = new C33771f(context, this, this);
                m135702B().setAudioRender(this.f128319l);
                C33771f c33771f = this.f128319l;
                if (c33771f != null) {
                    c33771f.m136733k();
                }
                this.f128325r = (AudioManager) ContextCompat.getSystemService(context, AudioManager.class);
            }
            if (this.f128316i == null) {
                this.f128316i = m135701A();
            }
        } else {
            m135711z("initFactory:  factory is created return");
        }
        this.f128312e.unlock();
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: b */
    public boolean mo132930b() {
        return m135702B().recording();
    }

    @Override // g10.InterfaceC33209d
    /* renamed from: g */
    public void mo134905g(InterfaceC33208c error) {
        AudioManager audioManager;
        C35645f0.m144276p(error, "error");
        m135711z("onAudioRecordError " + error.getMessage());
        if (!(error instanceof C33211f) || C32685a.m132896g() != AudioSpeakModel.BLUETOOTH || (audioManager = this.f128325r) == null || audioManager.isMicrophoneMute() || System.currentTimeMillis() - C40116a.f146223a.m163093a() >= 20) {
            return;
        }
        String MODEL = Build.MODEL;
        C35645f0.m144275o(MODEL, "MODEL");
        if (m135709x(MODEL)) {
            m135711z("onAudioRecordError execute capture.onAudioRecordError ");
            this.f128308a.mo134905g(error);
        }
    }

    @Override // e10.InterfaceC32692h
    /* renamed from: m */
    public boolean mo132939m(int i11, int i12, int i13) {
        m135710y("updateShareFormat:  width:" + i11 + " height:" + i12 + " fps:" + i13);
        this.f128321n = Math.max(i11, i12);
        int iMin = Math.min(i11, i12);
        this.f128322o = iMin;
        this.f128323p = i13;
        ScreenCapture screenCapture = this.f128320m;
        if (screenCapture != null) {
            screenCapture.updateOutFormat(this.f128321n, iMin, i13);
            return true;
        }
        m135711z("updateShareFormat:  fail");
        return false;
    }
}
