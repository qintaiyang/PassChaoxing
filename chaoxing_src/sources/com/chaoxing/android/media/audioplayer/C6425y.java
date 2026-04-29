package com.chaoxing.android.media.audioplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ba.C2934b;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.media.audioplayer.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6425y {

    /* renamed from: G */
    public static final String f19779G = "Player";

    /* renamed from: A */
    public BroadcastReceiver f19780A;

    /* renamed from: B */
    public boolean f19781B;

    /* renamed from: C */
    public boolean f19782C;

    /* renamed from: D */
    public boolean f19783D;

    /* renamed from: E */
    public boolean f19784E;

    /* renamed from: F */
    public final Runnable f19785F;

    /* renamed from: b */
    public final Context f19787b;

    /* renamed from: c */
    public final MediaPlayer f19788c;

    /* renamed from: d */
    public AudioAttributes f19789d;

    /* renamed from: e */
    public int f19790e;

    /* renamed from: f */
    public AudioFocusRequest f19791f;

    /* renamed from: h */
    public j f19793h;

    /* renamed from: i */
    public int f19794i;

    /* renamed from: j */
    public C6371h f19795j;

    /* renamed from: k */
    public boolean f19796k;

    /* renamed from: l */
    public boolean f19797l;

    /* renamed from: m */
    public boolean f19798m;

    /* renamed from: n */
    public boolean f19799n;

    /* renamed from: o */
    public final MediaPlayer.OnPreparedListener f19800o;

    /* renamed from: p */
    public final MediaPlayer.OnBufferingUpdateListener f19801p;

    /* renamed from: q */
    public final MediaPlayer.OnSeekCompleteListener f19802q;

    /* renamed from: r */
    public final MediaPlayer.OnInfoListener f19803r;

    /* renamed from: s */
    public final MediaPlayer.OnErrorListener f19804s;

    /* renamed from: t */
    public final MediaPlayer.OnCompletionListener f19805t;

    /* renamed from: u */
    public boolean f19806u;

    /* renamed from: v */
    public boolean f19807v;

    /* renamed from: w */
    public final AudioManager.OnAudioFocusChangeListener f19808w;

    /* renamed from: x */
    public boolean f19809x;

    /* renamed from: y */
    public boolean f19810y;

    /* renamed from: z */
    public final PhoneStateListener f19811z;

    /* renamed from: a */
    public final Handler f19786a = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    public final Map<String, String> f19792g = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$a */
    public class a implements MediaPlayer.OnPreparedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            if (C6425y.this.f19799n) {
                return;
            }
            C6425y.this.f19798m = true;
            if (C6425y.this.f19794i > 0) {
                if (C6425y.this.f19794i <= mediaPlayer.getDuration()) {
                    C6425y.this.f19788c.seekTo(C6425y.this.f19794i);
                }
                C6425y.this.f19794i = 0;
            }
            if (C6425y.this.f19793h != null) {
                C6425y.this.f19793h.mo23115b(C6425y.this);
            }
            if (C6425y.this.f19796k) {
                C6425y.this.f19788c.start();
            }
            C6425y.this.m23345G();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$b */
    public class b implements MediaPlayer.OnBufferingUpdateListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i11) {
            boolean unused = C6425y.this.f19799n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$c */
    public class c implements MediaPlayer.OnSeekCompleteListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            if (!C6425y.this.f19799n && C6425y.this.f19797l) {
                C6425y.this.m23345G();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$d */
    public class d implements MediaPlayer.OnInfoListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
            return !C6425y.this.f19799n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$e */
    public class e implements MediaPlayer.OnErrorListener {
        public e() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i11, int i12) throws IllegalStateException {
            if (C6425y.this.f19799n) {
                return false;
            }
            C6425y.this.m23347I();
            if (C6425y.this.f19793h == null) {
                return true;
            }
            C6425y.this.f19793h.mo23119f(C6425y.this, "what: " + i11 + " extra: " + i12);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$f */
    public class f implements MediaPlayer.OnCompletionListener {
        public f() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
            if (C6425y.this.f19799n) {
                return;
            }
            C6425y.this.f19796k = false;
            C6425y.this.f19788c.seekTo(0);
            if (C6425y.this.f19793h != null) {
                C6425y.this.f19793h.mo23114a(C6425y.this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$g */
    public class g implements AudioManager.OnAudioFocusChangeListener {
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i11) throws IllegalStateException {
            if (i11 == -3 || i11 == -2) {
                C6425y.this.m23347I();
                C6425y.this.f19807v = true;
            } else if (i11 == -1) {
                C6425y.this.m23347I();
            } else if (i11 == 1 && C6425y.this.f19807v) {
                C6425y.this.m23355Q();
            }
        }

        public g() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$h */
    public class h extends PhoneStateListener {
        public h() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i11, String str) throws IllegalStateException {
            C6425y.this.m23364x(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$i */
    public class i extends BroadcastReceiver {
        public i() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws IllegalStateException {
            String action = intent.getAction();
            if (Objects.equals(action, "android.intent.action.HEADSET_PLUG")) {
                if (intent.hasExtra("state")) {
                    if (C6425y.this.f19783D) {
                        C6425y.this.f19783D = false;
                        return;
                    }
                    int intExtra = intent.getIntExtra("state", -1);
                    if (intExtra == 0) {
                        C6425y.this.m23347I();
                        C6425y.this.f19781B = true;
                        return;
                    } else {
                        if (intExtra == 1) {
                            boolean unused = C6425y.this.f19781B;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (Objects.equals(action, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") && intent.hasExtra("android.bluetooth.profile.extra.STATE")) {
                if (C6425y.this.f19784E) {
                    C6425y.this.f19784E = false;
                    return;
                }
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                if (intExtra2 == 0) {
                    C6425y.this.m23347I();
                    C6425y.this.f19782C = true;
                } else if (intExtra2 == 2) {
                    boolean unused2 = C6425y.this.f19782C;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.y$j */
    public interface j {
        /* renamed from: a */
        void mo23114a(@NonNull C6425y c6425y);

        /* renamed from: b */
        void mo23115b(@NonNull C6425y c6425y);

        /* renamed from: c */
        void mo23116c(@NonNull C6425y c6425y);

        /* renamed from: d */
        void mo23117d(@NonNull C6425y c6425y);

        /* renamed from: e */
        void mo23118e(@NonNull C6425y c6425y);

        /* renamed from: f */
        void mo23119f(@NonNull C6425y c6425y, String str);

        /* renamed from: g */
        void mo23120g(@NonNull C6425y c6425y, int i11, int i12);
    }

    @Nullable
    /* renamed from: A */
    public Map<String, String> m23339A() {
        return this.f19792g;
    }

    /* renamed from: B */
    public j m23340B() {
        return this.f19793h;
    }

    /* renamed from: C */
    public boolean m23341C() {
        return this.f19797l;
    }

    /* renamed from: D */
    public boolean m23342D() {
        return this.f19796k;
    }

    /* renamed from: E */
    public boolean m23343E() {
        return this.f19798m;
    }

    /* renamed from: F */
    public boolean m23344F() {
        return this.f19799n;
    }

    /* renamed from: I */
    public void m23347I() throws IllegalStateException {
        if (!this.f19799n && this.f19796k) {
            if (this.f19797l) {
                this.f19788c.pause();
            }
            this.f19796k = false;
            this.f19807v = false;
            this.f19810y = false;
            m23363b();
            m23362X();
            m23361W();
            if (this.f19798m) {
                m23353O();
            }
            j jVar = this.f19793h;
            if (jVar != null) {
                jVar.mo23116c(this);
            }
        }
    }

    /* renamed from: J */
    public void m23348J(@NonNull Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (this.f19799n || this.f19797l) {
            return;
        }
        try {
            if (!this.f19796k) {
                m23354P();
                m23351M();
                m23350L();
            }
            if (this.f19792g.isEmpty()) {
                this.f19788c.setDataSource(this.f19787b, uri);
            } else {
                this.f19788c.setDataSource(this.f19787b, uri, this.f19792g);
            }
            this.f19788c.prepareAsync();
            this.f19797l = true;
            this.f19796k = true;
            this.f19798m = false;
            j jVar = this.f19793h;
            if (jVar != null) {
                jVar.mo23117d(this);
            }
        } catch (IOException e11) {
            e11.printStackTrace();
            j jVar2 = this.f19793h;
            if (jVar2 != null) {
                jVar2.mo23119f(this, "出错了");
            }
        }
    }

    /* renamed from: K */
    public void m23349K(@NonNull InterfaceC6366c interfaceC6366c) {
        if (this.f19799n || this.f19797l) {
            return;
        }
        if (!this.f19796k) {
            m23354P();
            m23351M();
            m23350L();
        }
        this.f19797l = false;
        this.f19796k = true;
        this.f19798m = false;
        C6371h c6371h = this.f19795j;
        if (c6371h != null) {
            c6371h.m23165d();
        }
        C6371h c6371h2 = new C6371h(this, interfaceC6366c);
        this.f19795j = c6371h2;
        c6371h2.m23166e();
        j jVar = this.f19793h;
        if (jVar != null) {
            jVar.mo23117d(this);
        }
    }

    /* renamed from: L */
    public final void m23350L() {
        if (this.f19780A == null) {
            this.f19780A = new i();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            this.f19787b.registerReceiver(this.f19780A, intentFilter);
        }
    }

    /* renamed from: M */
    public final void m23351M() {
        if (this.f19809x) {
            return;
        }
        try {
            ((TelephonyManager) this.f19787b.getSystemService("phone")).listen(this.f19811z, 32);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f19809x = true;
    }

    /* renamed from: N */
    public void m23352N() throws IllegalStateException {
        if (this.f19799n) {
            return;
        }
        C6371h c6371h = this.f19795j;
        if (c6371h != null) {
            c6371h.m23165d();
            this.f19795j = null;
        }
        if (this.f19798m) {
            m23353O();
        }
        this.f19788c.stop();
        this.f19796k = false;
        this.f19797l = false;
        this.f19798m = false;
        this.f19799n = true;
        try {
            try {
                this.f19788c.release();
            } catch (Exception e11) {
                e11.printStackTrace();
                j jVar = this.f19793h;
                if (jVar != null) {
                }
            }
        } finally {
            j jVar2 = this.f19793h;
            if (jVar2 != null) {
                jVar2.mo23118e(this);
            }
            this.f19793h = null;
            m23361W();
            m23362X();
            m23363b();
        }
    }

    /* renamed from: O */
    public final void m23353O() {
        this.f19786a.removeCallbacks(this.f19785F);
    }

    /* renamed from: P */
    public final void m23354P() {
        int iRequestAudioFocus;
        if (this.f19806u) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f19787b.getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.f19791f == null) {
                AudioAttributes audioAttributes = this.f19789d;
                C6423w.m23316a();
                AudioFocusRequest.Builder builderM23315a = C6422v.m23315a(this.f19790e);
                if (audioAttributes != null) {
                    builderM23315a.setAudioAttributes(audioAttributes);
                }
                this.f19791f = builderM23315a.setOnAudioFocusChangeListener(this.f19808w, this.f19786a).build();
            }
            iRequestAudioFocus = audioManager.requestAudioFocus(this.f19791f);
        } else {
            iRequestAudioFocus = audioManager.requestAudioFocus(this.f19808w, 3, this.f19790e);
        }
        this.f19806u = iRequestAudioFocus == 1;
    }

    /* renamed from: Q */
    public void m23355Q() throws IllegalStateException {
        if (this.f19799n || this.f19796k) {
            return;
        }
        this.f19796k = true;
        m23354P();
        m23351M();
        m23350L();
        if (!this.f19797l) {
            C6371h c6371h = this.f19795j;
            if (c6371h != null) {
                c6371h.m23166e();
            }
        } else if (this.f19798m) {
            if (!this.f19788c.isPlaying()) {
                this.f19788c.start();
            }
            m23345G();
        } else {
            try {
                this.f19788c.prepareAsync();
            } catch (Exception e11) {
                e11.printStackTrace();
                C2934b.m4126j().m4162i(f19779G).m4157d("resumePlay", e11);
                m23346H("播放失败");
            }
        }
        j jVar = this.f19793h;
        if (jVar != null) {
            jVar.mo23117d(this);
        }
    }

    /* renamed from: R */
    public void m23356R(int i11) throws IllegalStateException {
        if (this.f19799n) {
            return;
        }
        if (this.f19797l && this.f19798m) {
            this.f19788c.seekTo(i11);
        } else {
            this.f19794i = i11;
        }
    }

    /* renamed from: S */
    public void m23357S(@NonNull AudioAttributes audioAttributes) throws IllegalArgumentException {
        this.f19789d = audioAttributes;
        this.f19788c.setAudioAttributes(audioAttributes);
    }

    /* renamed from: T */
    public void m23358T(int i11) {
        this.f19790e = i11;
        if (m23342D()) {
            if (this.f19806u) {
                m23363b();
            }
            m23354P();
        }
    }

    /* renamed from: U */
    public void m23359U(@Nullable Map<String, String> map) {
        this.f19792g.clear();
        if (map != null) {
            this.f19792g.putAll(map);
        }
    }

    /* renamed from: V */
    public void m23360V(@Nullable j jVar) {
        this.f19793h = jVar;
    }

    /* renamed from: W */
    public final void m23361W() {
        BroadcastReceiver broadcastReceiver = this.f19780A;
        if (broadcastReceiver != null) {
            this.f19787b.unregisterReceiver(broadcastReceiver);
        }
        this.f19780A = null;
    }

    /* renamed from: b */
    public final void m23363b() {
        AudioManager audioManager = (AudioManager) this.f19787b.getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.f19791f;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            audioManager.abandonAudioFocus(this.f19808w);
        }
        this.f19806u = false;
    }

    /* renamed from: x */
    public final void m23364x(int i11) throws IllegalStateException {
        if (i11 == 0) {
            if (this.f19810y) {
                m23355Q();
            }
        } else if (i11 == 1 || i11 == 2) {
            m23347I();
            this.f19810y = true;
        }
    }

    /* renamed from: y */
    public int m23365y() {
        if (this.f19798m) {
            return this.f19788c.getCurrentPosition();
        }
        return 0;
    }

    /* renamed from: z */
    public int m23366z() {
        if (this.f19798m) {
            return this.f19788c.getDuration();
        }
        return 0;
    }

    public C6425y(@NonNull Context context, @NonNull AudioAttributes audioAttributes, int i11) throws IllegalArgumentException {
        a aVar = new a();
        this.f19800o = aVar;
        b bVar = new b();
        this.f19801p = bVar;
        c cVar = new c();
        this.f19802q = cVar;
        d dVar = new d();
        this.f19803r = dVar;
        e eVar = new e();
        this.f19804s = eVar;
        f fVar = new f();
        this.f19805t = fVar;
        this.f19808w = new g();
        this.f19811z = new h();
        this.f19783D = true;
        this.f19784E = true;
        this.f19785F = new Runnable() { // from class: com.chaoxing.android.media.audioplayer.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f19778a.m23345G();
            }
        };
        this.f19787b = context.getApplicationContext();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f19788c = mediaPlayer;
        mediaPlayer.setOnPreparedListener(aVar);
        mediaPlayer.setOnBufferingUpdateListener(bVar);
        mediaPlayer.setOnSeekCompleteListener(cVar);
        mediaPlayer.setOnInfoListener(dVar);
        mediaPlayer.setOnErrorListener(eVar);
        mediaPlayer.setOnCompletionListener(fVar);
        this.f19789d = audioAttributes;
        this.f19790e = i11;
        mediaPlayer.setAudioAttributes(audioAttributes);
    }

    /* renamed from: G */
    public final void m23345G() {
        m23353O();
        if (this.f19798m) {
            int currentPosition = this.f19788c.getCurrentPosition();
            int duration = this.f19788c.getDuration();
            if (currentPosition > duration) {
                currentPosition = duration;
            }
            j jVar = this.f19793h;
            if (jVar != null) {
                jVar.mo23120g(this, currentPosition, duration);
            }
            if (this.f19796k) {
                this.f19786a.postDelayed(this.f19785F, 1000L);
            }
        }
    }

    /* renamed from: H */
    public void m23346H(@Nullable String str) throws IllegalStateException {
        m23347I();
        j jVar = this.f19793h;
        if (jVar != null) {
            jVar.mo23119f(this, str);
        }
    }

    /* renamed from: X */
    public final void m23362X() {
    }
}
