package com.chaoxing.android.media.audioplayer.p210ui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import ba.C2934b;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6372i;
import com.chaoxing.android.media.audioplayer.InterfaceC6373j;
import com.chaoxing.android.media.audioplayer.InterfaceC6374k;
import com.chaoxing.android.media.audioplayer.InterfaceC6375l;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.InterfaceC6377n;
import com.chaoxing.android.media.audioplayer.InterfaceC6378o;
import com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow;
import com.chaoxing.android.media.audioplayer.p210ui.MusicWindow;
import com.chaoxing.android.media.audioplayer.p210ui.PlaylistWindow;
import com.chaoxing.android.media.audioplayer.p210ui.TimerPickerWindow;
import com.chaoxing.android.widget.C6518a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import p045b9.C2920c;
import p045b9.C2927j;
import p045b9.InterfaceC2925h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.media.audioplayer.ui.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6414o {

    /* renamed from: D */
    public static final String f19712D = "AudioPlayerClient";

    /* renamed from: E */
    public static final Set<C6414o> f19713E = new CopyOnWriteArraySet();

    /* renamed from: F */
    public static final int f19714F = 0;

    /* renamed from: G */
    public static final int f19715G = 1;

    /* renamed from: H */
    public static final int f19716H = 2;

    /* renamed from: I */
    public static final long f19717I = 1000;

    /* renamed from: B */
    public long f19719B;

    /* renamed from: b */
    public final Context f19722b;

    /* renamed from: c */
    public CxAudioPlayer f19723c;

    /* renamed from: d */
    public AudioPlayerWindow f19724d;

    /* renamed from: e */
    public MusicWindow f19725e;

    /* renamed from: f */
    public PlaylistWindow f19726f;

    /* renamed from: g */
    public TimerPickerWindow f19727g;

    /* renamed from: h */
    public InterfaceC6418t f19728h;

    /* renamed from: i */
    public InterfaceC6415p f19729i;

    /* renamed from: k */
    public boolean f19731k;

    /* renamed from: l */
    public boolean f19732l;

    /* renamed from: a */
    public final Handler f19721a = new Handler(Looper.getMainLooper());

    /* renamed from: j */
    public int f19730j = 0;

    /* renamed from: m */
    public final InterfaceC2925h f19733m = new h();

    /* renamed from: n */
    public final Application.ActivityLifecycleCallbacks f19734n = new i();

    /* renamed from: o */
    public final AudioPlayerWindow.InterfaceC6389d f19735o = new j();

    /* renamed from: p */
    public final AudioPlayerWindow.InterfaceC6388c f19736p = new k();

    /* renamed from: q */
    public final MusicWindow.InterfaceC6391b f19737q = new l();

    /* renamed from: r */
    public final PlaylistWindow.InterfaceC6395d f19738r = new m();

    /* renamed from: s */
    public final PlaylistWindow.InterfaceC6393b f19739s = new n();

    /* renamed from: t */
    public final TimerPickerWindow.InterfaceC6399c f19740t = new o();

    /* renamed from: u */
    public final InterfaceC6375l f19741u = new p();

    /* renamed from: v */
    public final InterfaceC6374k f19742v = new a();

    /* renamed from: w */
    public final InterfaceC6376m f19743w = new b();

    /* renamed from: x */
    public final InterfaceC6378o f19744x = new c();

    /* renamed from: y */
    public final InterfaceC6373j f19745y = new d();

    /* renamed from: z */
    public final InterfaceC6372i f19746z = new e();

    /* renamed from: A */
    public final InterfaceC6377n f19718A = new f();

    /* renamed from: C */
    public final Runnable f19720C = new g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$a */
    public class a implements InterfaceC6374k {
        public a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: a */
        public void mo23169a(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
            C6414o.this.f19724d.setTitle(audio.getTitle());
            C6414o.this.f19724d.setPlayButton(true);
            C6414o.this.f19724d.setProgressMax(cxAudioPlayer.m23054C());
            C6414o.this.f19724d.setProgress(cxAudioPlayer.m23052A());
            C6414o.this.f19726f.setPlaying(audio);
            if (C6414o.this.f19725e.getVisibility() == 0) {
                C6414o.this.f19725e.m23217h();
            }
            if (C6414o.this.f19728h != null) {
                C6414o.this.f19728h.mo23312a(C6414o.this, 1);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: b */
        public void mo23170b(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
            C6414o.this.f19724d.setPlayButton(false);
            C6414o.this.f19726f.m23227l(audio);
            C6414o.this.f19725e.m23216g();
            if (C6414o.this.f19728h != null) {
                C6414o.this.f19728h.mo23312a(C6414o.this, 2);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: c */
        public void mo23171c(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
            C6414o.this.f19724d.setPlayButton(false);
            C6414o.this.f19724d.setProgressMax(cxAudioPlayer.m23054C());
            C6414o.this.f19724d.setProgress(cxAudioPlayer.m23052A());
            if (C6414o.this.f19728h != null) {
                C6414o.this.f19728h.mo23312a(C6414o.this, 2);
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: d */
        public void mo23172d(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio) {
            C6414o.this.f19724d.setProgressMax(cxAudioPlayer.m23054C());
            C6414o.this.f19724d.setProgress(cxAudioPlayer.m23052A());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$b */
    public class b implements InterfaceC6376m {
        public b() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer cxAudioPlayer, int i11, @NonNull Audio audio, int i12, int i13) {
            C6414o.this.f19724d.setProgressMax(i13);
            C6414o.this.f19724d.setProgress(i12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$c */
    public class c implements InterfaceC6378o {
        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6378o
        /* renamed from: a */
        public void mo23176a(@NonNull CxAudioPlayer cxAudioPlayer) {
            try {
                if (!C6414o.this.f19732l) {
                    try {
                        C2920c.m4104u(C6414o.this.f19733m);
                        ((Application) C6414o.this.f19722b.getApplicationContext()).unregisterActivityLifecycleCallbacks(C6414o.this.f19734n);
                        C6414o.this.f19721a.removeCallbacks(C6414o.this.f19720C);
                        C6414o.this.m23291I();
                        cxAudioPlayer.m23073V();
                        C6414o.this.f19730j = 0;
                        C6414o.this.f19731k = false;
                        C6414o.this.f19723c = null;
                        C6414o.f19713E.remove(C6414o.this);
                        if (C6414o.this.f19728h != null) {
                            C6414o.this.f19728h.mo23312a(C6414o.this, 0);
                        }
                    } catch (Throwable th2) {
                        C6414o.this.f19730j = 0;
                        C6414o.this.f19731k = false;
                        C6414o.this.f19723c = null;
                        C6414o.f19713E.remove(C6414o.this);
                        throw th2;
                    }
                }
                C6414o.this.f19732l = false;
            } catch (Throwable th3) {
                C6414o.this.f19732l = false;
                throw th3;
            }
        }

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$d */
    public class d implements InterfaceC6373j {
        public d() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6373j
        /* renamed from: a */
        public void mo23168a(@NonNull CxAudioPlayer cxAudioPlayer, String str) {
            C2934b.m4126j().m4162i(C6414o.f19712D).m4156c(str);
            C6518a.m23606k(C6414o.this.f19722b, str).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$e */
    public class e implements InterfaceC6372i {
        public e() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6372i
        /* renamed from: a */
        public void mo23167a(@NonNull CxAudioPlayer cxAudioPlayer, int i11) {
            C6414o.this.f19730j = i11;
            if (C6414o.this.f19726f != null) {
                C6414o.this.f19726f.setLoopMode(i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$f */
    public class f implements InterfaceC6377n {
        public f() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6377n
        /* renamed from: a */
        public void mo23175a(@NonNull CxAudioPlayer cxAudioPlayer, boolean z11) {
            C6414o.this.f19731k = z11;
            C6414o.this.f19726f.setReverse(cxAudioPlayer.m23065N());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6414o.m23272n(C6414o.this, 1000L);
            C6414o.this.m23298y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$h */
    public class h implements InterfaceC2925h {
        public h() {
        }

        @Override // p045b9.InterfaceC2925h
        /* renamed from: a */
        public void mo4110a(Activity activity) {
            C6414o.this.f19721a.postDelayed(new Runnable() { // from class: com.chaoxing.android.media.audioplayer.ui.n
                @Override // java.lang.Runnable
                public final void run() {
                    C6414o.this.m23295M();
                }
            }, 500L);
        }

        @Override // p045b9.InterfaceC2925h
        /* renamed from: b */
        public void mo4111b(Activity activity) {
            C6414o.this.m23286D();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$i */
    public class i extends C2927j {
        public i() {
        }

        @Override // p045b9.C2927j, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
            super.onActivityPaused(activity);
            C6414o.this.m23295M();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$j */
    public class j implements AudioPlayerWindow.InterfaceC6389d {
        public j() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6389d
        /* renamed from: h0 */
        public void mo23205h0() throws IllegalStateException {
            if (C6414o.this.f19723c != null) {
                C6414o.this.f19723c.m23104q0();
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6389d
        /* renamed from: i0 */
        public void mo23206i0() {
            C6414o.this.m23295M();
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6389d
        /* renamed from: j0 */
        public void mo23207j0() {
            if (C6414o.this.f19723c == null || C6414o.this.f19729i == null) {
                return;
            }
            InterfaceC6415p interfaceC6415p = C6414o.this.f19729i;
            C6414o c6414o = C6414o.this;
            interfaceC6415p.mo23301a(c6414o, c6414o.f19723c.m23057F());
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6389d
        /* renamed from: k0 */
        public void mo23208k0() {
            C6414o.this.f19726f.setVisibility(0);
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6389d
        /* renamed from: l0 */
        public void mo23209l0() {
            C6414o.this.f19727g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$k */
    public class k implements AudioPlayerWindow.InterfaceC6388c {
        public k() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6388c
        /* renamed from: a */
        public void mo23201a() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            if (C6414o.this.f19723c == null) {
                return;
            }
            if (C6414o.this.f19723c.m23061J()) {
                C6414o.this.f19723c.m23100o0();
            } else {
                C6518a.m23605j(C6414o.this.f19722b, C6396R.string.cx_audio_player_last_has_playing).m23623s();
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6388c
        /* renamed from: b */
        public void mo23202b(int i11) throws IllegalStateException {
            if (C6414o.this.f19723c == null) {
                return;
            }
            C6414o.this.f19723c.m23082e0(i11);
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6388c
        /* renamed from: c */
        public void mo23203c() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            if (C6414o.this.f19723c == null) {
                return;
            }
            if (C6414o.this.f19723c.m23062K()) {
                C6414o.this.f19723c.m23102p0();
            } else {
                C6518a.m23605j(C6414o.this.f19722b, C6396R.string.cx_audio_player_first_has_playing).m23623s();
            }
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.AudioPlayerWindow.InterfaceC6388c
        /* renamed from: d */
        public void mo23204d() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            if (C6414o.this.f19723c == null) {
                return;
            }
            if (C6414o.this.f19723c.m23064M()) {
                C6414o.this.f19723c.m23066O();
            } else {
                C6414o.this.f19723c.m23067P();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$l */
    public class l implements MusicWindow.InterfaceC6391b {
        public l() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.MusicWindow.InterfaceC6391b
        /* renamed from: a */
        public void mo23218a() {
            C6414o.this.f19725e.setVisibility(8);
            C6414o.this.f19725e.m23216g();
            C6414o.this.f19724d.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$m */
    public class m implements PlaylistWindow.InterfaceC6395d {
        public m() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.PlaylistWindow.InterfaceC6395d
        /* renamed from: a */
        public void mo23232a() {
            C6414o.this.f19726f.setVisibility(8);
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.PlaylistWindow.InterfaceC6395d
        /* renamed from: b */
        public void mo23233b() {
            if (C6414o.this.f19723c == null) {
                return;
            }
            C6414o.this.f19723c.m23092k0(!C6414o.this.f19723c.m23065N());
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.PlaylistWindow.InterfaceC6395d
        /* renamed from: c */
        public void mo23234c() {
            if (C6414o.this.f19723c == null) {
                return;
            }
            int iM23055D = C6414o.this.f19723c.m23055D();
            if (iM23055D == 0) {
                iM23055D = 1;
            } else if (iM23055D == 1) {
                iM23055D = 2;
            } else if (iM23055D == 2) {
                iM23055D = 0;
            }
            C6414o.this.f19723c.m23090j0(iM23055D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$n */
    public class n implements PlaylistWindow.InterfaceC6393b {
        public n() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.PlaylistWindow.InterfaceC6393b
        /* renamed from: a */
        public void mo23230a(Audio audio) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            C6414o.this.f19723c.m23098n0(audio);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$o */
    public class o implements TimerPickerWindow.InterfaceC6399c {
        public o() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.TimerPickerWindow.InterfaceC6399c
        /* renamed from: a */
        public void mo23244a() throws IllegalStateException {
            C6414o.this.f19727g.m23242k();
            C6414o.this.f19727g.setVisibility(8);
            C6414o.this.m23296N();
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.TimerPickerWindow.InterfaceC6399c
        /* renamed from: b */
        public void mo23245b() {
            C6414o.this.f19727g.m23240i();
            C6414o.this.f19727g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$p */
    public class p implements InterfaceC6375l {
        public p() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6375l
        /* renamed from: a */
        public void mo23173a(@NonNull CxAudioPlayer cxAudioPlayer) {
            if (C6414o.this.f19726f != null) {
                C6414o.this.f19726f.m23229n(cxAudioPlayer.m23059H(), cxAudioPlayer.m23058G());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.o$q */
    public @interface q {
    }

    /* renamed from: P */
    public static void m23258P() {
        for (C6414o c6414o : f19713E) {
            if (!c6414o.m23289G()) {
                c6414o.m23295M();
            }
        }
    }

    /* renamed from: n */
    public static /* synthetic */ long m23272n(C6414o c6414o, long j11) {
        long j12 = c6414o.f19719B - j11;
        c6414o.f19719B = j12;
        return j12;
    }

    /* renamed from: A */
    public int m23283A() {
        return this.f19730j;
    }

    /* renamed from: B */
    public InterfaceC6418t m23284B() {
        return this.f19728h;
    }

    /* renamed from: C */
    public int m23285C() {
        CxAudioPlayer cxAudioPlayer = this.f19723c;
        if (cxAudioPlayer == null) {
            return 0;
        }
        return cxAudioPlayer.m23064M() ? 1 : 2;
    }

    /* renamed from: D */
    public final void m23286D() {
        TimerPickerWindow timerPickerWindow = this.f19727g;
        if (timerPickerWindow != null) {
            timerPickerWindow.setVisibility(8);
        }
        PlaylistWindow playlistWindow = this.f19726f;
        if (playlistWindow != null) {
            playlistWindow.setVisibility(8);
        }
        MusicWindow musicWindow = this.f19725e;
        if (musicWindow != null) {
            musicWindow.setVisibility(8);
        }
        AudioPlayerWindow audioPlayerWindow = this.f19724d;
        if (audioPlayerWindow != null) {
            audioPlayerWindow.setVisibility(8);
        }
    }

    /* renamed from: E */
    public final void m23287E() {
        if (this.f19724d == null) {
            AudioPlayerWindow audioPlayerWindow = new AudioPlayerWindow(this.f19722b);
            audioPlayerWindow.setPlayClickListener(this.f19736p);
            audioPlayerWindow.setWindowClickListener(this.f19735o);
            audioPlayerWindow.mo23211a();
            this.f19724d = audioPlayerWindow;
            MusicWindow musicWindow = new MusicWindow(this.f19722b);
            musicWindow.setWindowClickListener(this.f19737q);
            musicWindow.setVisibility(8);
            musicWindow.mo23211a();
            this.f19725e = musicWindow;
            PlaylistWindow playlistWindow = new PlaylistWindow(this.f19722b);
            playlistWindow.setWindowClickListener(this.f19738r);
            playlistWindow.setOnAudioCheckedListener(this.f19739s);
            playlistWindow.setVisibility(8);
            playlistWindow.mo23211a();
            this.f19726f = playlistWindow;
            TimerPickerWindow timerPickerWindow = new TimerPickerWindow(this.f19722b);
            timerPickerWindow.setWindowClickListener(this.f19740t);
            timerPickerWindow.setVisibility(8);
            timerPickerWindow.mo23211a();
            this.f19727g = timerPickerWindow;
            C2920c.m4101o(null, this.f19733m);
            ((Application) this.f19722b.getApplicationContext()).registerActivityLifecycleCallbacks(this.f19734n);
        }
        Audio audioM23057F = this.f19723c.m23057F();
        if (audioM23057F != null) {
            this.f19724d.setTitle(audioM23057F.getTitle());
        }
        this.f19724d.setPlayButton(false);
        this.f19724d.setProgressMax(0L);
        this.f19724d.setProgress(0L);
        this.f19725e.m23216g();
        this.f19726f.setTitle(this.f19723c.m23060I());
        this.f19726f.m23229n(new ArrayList(this.f19723c.m23059H()), this.f19723c.m23058G());
        this.f19726f.m23227l(audioM23057F);
        this.f19730j = this.f19723c.m23055D();
        this.f19731k = this.f19723c.m23065N();
        this.f19726f.setLoopMode(this.f19730j);
        this.f19726f.setReverse(this.f19731k);
    }

    /* renamed from: F */
    public boolean m23288F() {
        return this.f19731k;
    }

    /* renamed from: G */
    public boolean m23289G() {
        return this.f19723c == null;
    }

    /* renamed from: H */
    public void m23290H(@NonNull CxAudioPlayer cxAudioPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        CxAudioPlayer cxAudioPlayer2 = this.f19723c;
        if (cxAudioPlayer2 == cxAudioPlayer) {
            cxAudioPlayer.m23081d0();
            return;
        }
        if (cxAudioPlayer2 != null) {
            this.f19732l = true;
            cxAudioPlayer2.m23104q0();
        }
        cxAudioPlayer.m23103q(this.f19741u);
        cxAudioPlayer.m23099o(this.f19742v);
        cxAudioPlayer.m23106s(this.f19743w);
        cxAudioPlayer.m23110w(this.f19744x);
        cxAudioPlayer.m23095m(this.f19745y);
        cxAudioPlayer.m23091k(this.f19746z);
        cxAudioPlayer.m23108u(this.f19718A);
        this.f19723c = cxAudioPlayer;
        m23287E();
        cxAudioPlayer.m23067P();
        if (Build.VERSION.SDK_INT >= 26) {
            C6417s.m23309j(this.f19722b).m23311i(cxAudioPlayer);
        }
        this.f19721a.post(new Runnable() { // from class: com.chaoxing.android.media.audioplayer.ui.m
            @Override // java.lang.Runnable
            public final void run() {
                C6414o.m23259a(this.f19710a);
            }
        });
        f19713E.add(this);
    }

    /* renamed from: I */
    public final void m23291I() {
        TimerPickerWindow timerPickerWindow = this.f19727g;
        if (timerPickerWindow != null) {
            timerPickerWindow.m23212c();
            this.f19727g = null;
        }
        PlaylistWindow playlistWindow = this.f19726f;
        if (playlistWindow != null) {
            playlistWindow.m23212c();
            this.f19726f = null;
        }
        MusicWindow musicWindow = this.f19725e;
        if (musicWindow != null) {
            musicWindow.m23212c();
            this.f19725e = null;
        }
        AudioPlayerWindow audioPlayerWindow = this.f19724d;
        if (audioPlayerWindow != null) {
            audioPlayerWindow.m23212c();
            this.f19724d = null;
        }
    }

    /* renamed from: K */
    public void m23293K(InterfaceC6415p interfaceC6415p) {
        this.f19729i = interfaceC6415p;
    }

    /* renamed from: L */
    public void m23294L(InterfaceC6418t interfaceC6418t) {
        this.f19728h = interfaceC6418t;
    }

    /* renamed from: M */
    public void m23295M() {
        TimerPickerWindow timerPickerWindow = this.f19727g;
        if (timerPickerWindow != null) {
            timerPickerWindow.m23240i();
            this.f19727g.setVisibility(8);
        }
        PlaylistWindow playlistWindow = this.f19726f;
        if (playlistWindow != null) {
            playlistWindow.setVisibility(8);
        }
        AudioPlayerWindow audioPlayerWindow = this.f19724d;
        if (audioPlayerWindow != null) {
            audioPlayerWindow.setVisibility(8);
        }
        MusicWindow musicWindow = this.f19725e;
        if (musicWindow != null) {
            musicWindow.setVisibility(0);
            CxAudioPlayer cxAudioPlayer = this.f19723c;
            if (cxAudioPlayer == null || !cxAudioPlayer.m23064M()) {
                return;
            }
            this.f19725e.m23217h();
        }
    }

    /* renamed from: N */
    public final void m23296N() throws IllegalStateException {
        this.f19721a.removeCallbacks(this.f19720C);
        long timeLength = this.f19727g.getTimeLength();
        this.f19719B = timeLength;
        if (timeLength <= 0) {
            this.f19724d.setTimer(timeLength);
        } else {
            m23298y();
        }
    }

    /* renamed from: O */
    public void m23297O() throws IllegalStateException {
        CxAudioPlayer cxAudioPlayer = this.f19723c;
        if (cxAudioPlayer != null) {
            cxAudioPlayer.m23104q0();
        }
    }

    /* renamed from: y */
    public final void m23298y() throws IllegalStateException {
        this.f19724d.setTimer(this.f19719B);
        this.f19721a.removeCallbacks(this.f19720C);
        if (this.f19719B >= 0) {
            this.f19721a.postDelayed(this.f19720C, 1000L);
            return;
        }
        CxAudioPlayer cxAudioPlayer = this.f19723c;
        if (cxAudioPlayer != null) {
            cxAudioPlayer.m23104q0();
        }
    }

    /* renamed from: z */
    public InterfaceC6415p m23299z() {
        return this.f19729i;
    }

    public C6414o(@NonNull Context context) {
        this.f19722b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static /* synthetic */ void m23259a(C6414o c6414o) {
        AudioPlayerWindow audioPlayerWindow;
        if (!c6414o.m23289G() && (audioPlayerWindow = c6414o.f19724d) != null && audioPlayerWindow.getVisibility() == 0) {
            c6414o.f19724d.m23200i();
        }
    }

    @NonNull
    /* renamed from: J */
    public CxAudioPlayer m23292J() {
        if (!m23289G()) {
            return this.f19723c;
        }
        throw new IllegalStateException("Player client " + this + " is stop.");
    }
}
