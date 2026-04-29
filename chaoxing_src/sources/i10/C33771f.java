package i10;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import e10.C32694j;
import g10.C33214i;
import g10.C33217l;
import g10.C33218m;
import g10.C33219n;
import g10.InterfaceC33216k;
import java.nio.ByteBuffer;
import kotlin.C35487h2;
import kotlin.concurrent.C35438b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l00.C37291c;
import org.webrtc.ThreadUtils;
import org.webrtc.audio.AudioRender;
import org.webrtc.audio.BufferCallback;
import org.webrtc.audio.WebRtcAudioManager;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i10.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C33771f implements AudioRender {

    /* renamed from: r */
    public static final a f129107r = new a(null);

    /* renamed from: s */
    public static final int f129108s = 1;

    /* renamed from: t */
    public static final long f129109t = 3000;

    /* renamed from: a */
    public final Context f129110a;

    /* renamed from: b */
    public final InterfaceC33775h f129111b;

    /* renamed from: c */
    public final InterfaceC33216k f129112c;

    /* renamed from: d */
    public final AudioManager f129113d;

    /* renamed from: e */
    public AudioTrack f129114e;

    /* renamed from: f */
    public Thread f129115f;

    /* renamed from: g */
    public volatile boolean f129116g;

    /* renamed from: h */
    public final ByteBuffer f129117h;

    /* renamed from: i */
    public final byte[] f129118i;

    /* renamed from: j */
    public int f129119j;

    /* renamed from: k */
    public int f129120k;

    /* renamed from: l */
    public int f129121l;

    /* renamed from: m */
    public int f129122m;

    /* renamed from: n */
    public final int f129123n;

    /* renamed from: o */
    public volatile boolean f129124o;

    /* renamed from: p */
    public Handler f129125p;

    /* renamed from: q */
    public BufferCallback f129126q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i10.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C33771f(Context context) {
        this(context, null, null, 6, null);
        C35645f0.m144276p(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C33771f(Context context, InterfaceC33775h interfaceC33775h) {
        this(context, interfaceC33775h, null, 4, null);
        C35645f0.m144276p(context, "context");
    }

    /* renamed from: b */
    public static final C35487h2 m136723b(C33771f c33771f) throws InterruptedException, SecurityException, IllegalArgumentException {
        Process.setThreadPriority(-19);
        C37291c.m153262d("RkAudioTrack", C33793q.f129164a.m136775a());
        c33771f.m136726c();
        return C35487h2.f133515a;
    }

    /* renamed from: d */
    public static final boolean m136724d(C33771f c33771f, Message it) {
        InterfaceC33216k interfaceC33216k;
        C35645f0.m144276p(it, "it");
        if (1 != it.what || (interfaceC33216k = c33771f.f129112c) == null) {
            return false;
        }
        interfaceC33216k.mo134906h(C33218m.f127638a);
        return false;
    }

    /* renamed from: a */
    public final AudioTrack m136725a(int i11, int i12, int i13) {
        C37291c.m153262d("RkAudioTrack", "createAudioTrackOnLollipopOrHigher");
        int nativeOutputSampleRate = AudioTrack.getNativeOutputSampleRate(0);
        C37291c.m153262d("RkAudioTrack", "nativeOutputSampleRate: " + nativeOutputSampleRate);
        if (i11 != nativeOutputSampleRate) {
            C37291c.m153268j("RkAudioTrack", "Unable to use fast mode since requested sample rate is not native");
        }
        return new AudioTrack(new AudioAttributes.Builder().setUsage(2).setContentType(1).build(), new AudioFormat.Builder().setEncoding(2).setSampleRate(i11).setChannelMask(i12).build(), i13, 1, 0);
    }

    @Override // org.webrtc.audio.AudioRender
    public void addCallback(BufferCallback callback) {
        C35645f0.m144276p(callback, "callback");
        this.f129126q = callback;
        callback.buffer(this.f129117h);
        callback.framesPerBuffer(this.f129122m);
    }

    /* renamed from: c */
    public final void m136726c() throws InterruptedException {
        Handler handler;
        C37291c.m153262d("RkAudioTrack", "handleAudio: start");
        InterfaceC33775h interfaceC33775h = this.f129111b;
        if (interfaceC33775h != null) {
            interfaceC33775h.mo135706g();
        }
        int iCapacity = this.f129117h.capacity();
        ThreadLocal threadLocal = new ThreadLocal();
        threadLocal.set(Boolean.TRUE);
        while (this.f129124o && C35645f0.m144267g(threadLocal.get(), Boolean.TRUE)) {
            BufferCallback bufferCallback = this.f129126q;
            boolean z11 = bufferCallback != null && bufferCallback.data(iCapacity);
            if (iCapacity > this.f129117h.remaining()) {
                C37291c.m153268j("RkAudioTrack", "bytes > byteBuffer.remaining()  bytes = " + iCapacity + " remaining =" + this.f129117h.remaining());
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                    C37291c.m153268j("RkAudioTrack", "handleAudio: bytes >  remaining InterruptedException ");
                }
            } else {
                if (this.f129116g) {
                    this.f129117h.clear();
                    this.f129117h.put(this.f129118i);
                    this.f129117h.position(0);
                }
                if (!z11) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused2) {
                        C37291c.m153268j("RkAudioTrack", "handleAudio: enable = false InterruptedException ");
                    }
                    this.f129117h.clear();
                    this.f129117h.put(this.f129118i);
                    this.f129117h.position(0);
                }
                if (this.f129124o && (handler = this.f129125p) != null) {
                    handler.sendEmptyMessageDelayed(1, 3000L);
                }
                AudioTrack audioTrack = this.f129114e;
                int iWrite = audioTrack != null ? audioTrack.write(this.f129117h, iCapacity, 0) : -1;
                Handler handler2 = this.f129125p;
                if (handler2 != null) {
                    handler2.removeMessages(1);
                }
                if (iWrite != iCapacity) {
                    C37291c.m153265g("RkAudioTrack", "AudioTrack.write played invalid number of bytes: " + iWrite);
                    if (iWrite < 0) {
                        threadLocal.set(Boolean.FALSE);
                        C37291c.m153265g("RkAudioTrack", "AudioTrack.write failed: " + iWrite);
                        if (this.f129124o) {
                            this.f129124o = false;
                            InterfaceC33216k interfaceC33216k = this.f129112c;
                            if (interfaceC33216k != null) {
                                interfaceC33216k.mo134906h(C33219n.f127641a);
                            }
                        }
                    }
                }
                this.f129117h.rewind();
            }
        }
        C37291c.m153262d("RkAudioTrack", "handleAudio: end");
    }

    /* renamed from: e */
    public final void m136727e() {
        if (Build.VERSION.SDK_INT >= 24) {
            AudioTrack audioTrack = this.f129114e;
            C37291c.m153262d("RkAudioTrack", "AudioTrack: buffer capacity in frames: " + (audioTrack != null ? Integer.valueOf(audioTrack.getBufferCapacityInFrames()) : null));
        }
    }

    /* renamed from: f */
    public final void m136728f() {
        if (Build.VERSION.SDK_INT >= 23) {
            AudioTrack audioTrack = this.f129114e;
            C37291c.m153262d("RkAudioTrack", "AudioTrack: buffer size in frames: " + (audioTrack != null ? Integer.valueOf(audioTrack.getBufferSizeInFrames()) : null));
        }
    }

    /* renamed from: g */
    public final void m136729g() {
        AudioTrack audioTrack = this.f129114e;
        if (audioTrack != null) {
            C37291c.m153262d("RkAudioTrack", "AudioTrack: session ID: " + audioTrack.getAudioSessionId() + ", channels: " + audioTrack.getChannelCount() + ", sample rate: " + audioTrack.getSampleRate() + ", max gain: " + AudioTrack.getMaxVolume());
        }
    }

    /* renamed from: i */
    public final void m136731i() {
        this.f129115f = C35438b.m143489c(true, false, null, "RkAudioTrack", 0, new InterfaceC39199a() { // from class: i10.e
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C33771f.m136723b(this.f129105a);
            }
        }, 22, null);
        if (Build.VERSION.SDK_INT >= 31) {
            C33793q.f129164a.m136778d(this.f129110a);
        }
    }

    /* renamed from: j */
    public final void m136732j(boolean z11) {
        C37291c.m153268j("RkAudioTrack", "setSpeakerMute(" + z11 + ")");
        this.f129116g = z11;
    }

    /* renamed from: k */
    public final boolean m136733k() {
        C37291c.m153262d("RkAudioTrack", "startPlay(sampleRate=" + this.f129119j + ", channels=" + this.f129120k + ")");
        this.f129124o = true;
        int i11 = this.f129120k == 1 ? 4 : 12;
        int minBufferSize = AudioTrack.getMinBufferSize(this.f129119j, i11, 2);
        C37291c.m153262d("RkAudioTrack", "startPlay: minBufferSize==" + minBufferSize);
        C37291c.m153262d("RkAudioTrack", "startPlay: byteBuffer.capacity == " + this.f129117h.capacity());
        if (minBufferSize < this.f129117h.capacity()) {
            C37291c.m153265g("RkAudioTrack", "AudioTrack.getMinBufferSize returns an invalid value.");
            InterfaceC33216k interfaceC33216k = this.f129112c;
            if (interfaceC33216k != null) {
                interfaceC33216k.mo134906h(C33214i.f127632a);
            }
            return false;
        }
        AudioTrack audioTrackM136725a = m136725a(this.f129119j, i11, minBufferSize);
        this.f129114e = audioTrackM136725a;
        if (audioTrackM136725a == null || audioTrackM136725a.getState() != 1) {
            C37291c.m153265g("RkAudioTrack", "Initialization of audio track failed.");
            InterfaceC33216k interfaceC33216k2 = this.f129112c;
            if (interfaceC33216k2 != null) {
                interfaceC33216k2.mo134906h(C33217l.f127635a);
            }
            AudioTrack audioTrack = this.f129114e;
            if (audioTrack != null) {
                audioTrack.release();
            }
            this.f129114e = null;
            return false;
        }
        m136729g();
        m136730h();
        try {
            AudioTrack audioTrack2 = this.f129114e;
            if (audioTrack2 != null) {
                audioTrack2.play();
            }
            AudioTrack audioTrack3 = this.f129114e;
            if (audioTrack3 != null && audioTrack3.getPlayState() == 3) {
                m136731i();
                return true;
            }
            C37291c.m153265g("RkAudioTrack", "playState error.");
            InterfaceC33216k interfaceC33216k3 = this.f129112c;
            if (interfaceC33216k3 != null) {
                interfaceC33216k3.mo134906h(C33217l.f127635a);
            }
            AudioTrack audioTrack4 = this.f129114e;
            if (audioTrack4 != null) {
                audioTrack4.release();
            }
            this.f129114e = null;
            return false;
        } catch (Exception unused) {
            C37291c.m153265g("RkAudioTrack", "play audio track failed.");
            InterfaceC33216k interfaceC33216k4 = this.f129112c;
            if (interfaceC33216k4 != null) {
                interfaceC33216k4.mo134906h(C33217l.f127635a);
            }
            AudioTrack audioTrack5 = this.f129114e;
            if (audioTrack5 != null) {
                audioTrack5.release();
            }
            this.f129114e = null;
            return false;
        }
    }

    public C33771f(Context context, InterfaceC33775h interfaceC33775h, InterfaceC33216k interfaceC33216k) {
        C35645f0.m144276p(context, "context");
        this.f129110a = context;
        this.f129111b = interfaceC33775h;
        this.f129112c = interfaceC33216k;
        Object systemService = context.getSystemService("audio");
        C35645f0.m144274n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.f129113d = audioManager;
        this.f129119j = 48000;
        this.f129120k = 1;
        this.f129124o = true;
        int sampleRate = WebRtcAudioManager.getSampleRate(audioManager);
        this.f129119j = sampleRate;
        int i11 = this.f129120k * 2;
        this.f129121l = i11;
        int i12 = sampleRate / 100;
        this.f129122m = i12;
        int i13 = i11 * i12;
        this.f129123n = i13;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i13);
        this.f129117h = byteBufferAllocateDirect;
        this.f129118i = new byte[byteBufferAllocateDirect.capacity()];
        Looper looperM132946c = C32694j.f126211a.m132946c();
        this.f129125p = looperM132946c != null ? new Handler(looperM132946c, new Handler.Callback() { // from class: i10.d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return C33771f.m136724d(this.f129104a, message);
            }
        }) : null;
    }

    /* renamed from: h */
    public final void m136730h() {
        m136728f();
        m136727e();
    }

    /* renamed from: l */
    public final int m136734l() {
        Integer numValueOf;
        C37291c.m153262d("RkAudioTrack", "stopPlay: start");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            AudioTrack audioTrack = this.f129114e;
            if (audioTrack != null) {
                numValueOf = Integer.valueOf(audioTrack.getUnderrunCount());
            } else {
                numValueOf = null;
            }
            C37291c.m153262d("RkAudioTrack", "underrun count: " + numValueOf);
        }
        if (i11 >= 31) {
            C33793q.f129164a.m136778d(this.f129110a);
        }
        this.f129124o = false;
        C37291c.m153262d("RkAudioTrack", "Stopping the AudioTrack-Thread...");
        Thread thread = this.f129115f;
        if (thread != null) {
            thread.interrupt();
        }
        Thread thread2 = this.f129115f;
        if (thread2 != null && !ThreadUtils.joinUninterruptibly(thread2, C23470c.f86893b)) {
            C37291c.m153265g("RkAudioTrack", "Join of AudioTrack-Thread timed out");
            C33793q.f129164a.m136782h("RkAudioTrack", this.f129110a, this.f129113d);
        }
        C37291c.m153262d("RkAudioTrack", "AudioTrack-Thread has now been stopped.");
        try {
            C37291c.m153262d("RkAudioTrack", "Calling AudioTrack.stop...");
            AudioTrack audioTrack2 = this.f129114e;
            if (audioTrack2 != null) {
                audioTrack2.stop();
            }
            C37291c.m153262d("RkAudioTrack", "AudioTrack.stop is done.");
            AudioTrack audioTrack3 = this.f129114e;
            if (audioTrack3 != null) {
                audioTrack3.release();
            }
            this.f129114e = null;
            InterfaceC33775h interfaceC33775h = this.f129111b;
            if (interfaceC33775h != null) {
                interfaceC33775h.mo135705d();
            }
        } catch (Exception e11) {
            C37291c.m153265g("RkAudioTrack", "release: " + e11.getMessage());
        }
        this.f129115f = null;
        C37291c.m153262d("RkAudioTrack", "stopPlay: end");
        return 0;
    }

    public /* synthetic */ C33771f(Context context, InterfaceC33775h interfaceC33775h, InterfaceC33216k interfaceC33216k, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : interfaceC33775h, (i11 & 4) != 0 ? null : interfaceC33216k);
    }
}
