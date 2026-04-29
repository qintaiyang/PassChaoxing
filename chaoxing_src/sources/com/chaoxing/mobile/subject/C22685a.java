package com.chaoxing.mobile.subject;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6366c;
import com.chaoxing.android.media.audioplayer.InterfaceC6367d;
import com.chaoxing.android.media.audioplayer.InterfaceC6373j;
import com.chaoxing.android.media.audioplayer.InterfaceC6374k;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.InterfaceC6378o;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.subject.C22697f;
import com.chaoxing.mobile.subject.C22702k;
import com.chaoxing.mobile.subject.audioplayer.AudioList;
import com.chaoxing.mobile.subject.audioplayer.ControlConfig;
import com.chaoxing.mobile.subject.audioplayer.PlayStatus;
import com.chaoxing.mobile.subject.audioplayer.SubjectAudioProfile;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p011aa.C0117a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.subject.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22685a {

    /* renamed from: h */
    public static final String f83811h = "NoWindowAudioPlayerHelper";

    /* renamed from: i */
    public static volatile C22685a f83812i;

    /* renamed from: a */
    public final Context f83813a;

    /* renamed from: b */
    public AudioList f83814b;

    /* renamed from: c */
    public CxAudioPlayer f83815c;

    /* renamed from: d */
    public final InterfaceC6374k f83816d = new c();

    /* renamed from: e */
    public final InterfaceC6376m f83817e = new d();

    /* renamed from: f */
    public final InterfaceC6378o f83818f = new e();

    /* renamed from: g */
    public final InterfaceC6373j f83819g = new f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.a$a */
    public class a implements InterfaceC6367d {
        public a() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6367d
        @NonNull
        /* renamed from: a */
        public InterfaceC6366c mo23161a(@NonNull Audio audio) {
            return new C22702k.g(audio);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.a$b */
    public class b implements C22697f.b {
        public b() {
        }

        @Override // com.chaoxing.mobile.subject.C22697f.b
        /* renamed from: a */
        public void mo90930a(@Nullable String message, @Nullable Throwable tr2) {
            if (message != null) {
                message = "获取音频列表失败";
            }
            C6335d.m22919d().m23008u().mo22906d(C22685a.f83811h, message, tr2);
        }

        @Override // com.chaoxing.mobile.subject.C22697f.b
        /* renamed from: b */
        public void mo90931b(@NonNull String playerId, @NonNull List<SubjectAudioProfile> playlist) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            C22685a.this.m90929k(playerId, playlist);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.a$c */
    public class c implements InterfaceC6374k {
        public c() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: a */
        public void mo23169a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
            C22685a.this.m90927i(1);
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: b */
        public void mo23170b(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
            C22685a.this.m90927i(2);
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: c */
        public void mo23171c(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
            if (C22685a.this.f83814b == null || C22685a.this.f83814b.getRecordPosition() != 1) {
                return;
            }
            C22702k.m90963r(C22685a.this.f83813a, (SubjectAudioProfile) audio.getObject(), 0);
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6374k
        /* renamed from: d */
        public void mo23172d(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.a$d */
    public class d implements InterfaceC6376m {
        public d() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            if (C22685a.this.f83814b == null || C22685a.this.f83814b.getRecordPosition() != 1) {
                return;
            }
            C22702k.m90963r(C22685a.this.f83813a, (SubjectAudioProfile) audio.getObject(), position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.a$e */
    public class e implements InterfaceC6378o {
        public e() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6378o
        /* renamed from: a */
        public void mo23176a(@NonNull CxAudioPlayer player) {
            if (C22685a.this.f83814b != null) {
                C22685a.this.m90927i(0);
                C22685a.this.f83814b = null;
                C22685a.this.f83815c = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.subject.a$f */
    public class f implements InterfaceC6373j {
        public f() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6373j
        /* renamed from: a */
        public void mo23168a(@NonNull CxAudioPlayer player, String message) {
            C6335d.m22919d().m23008u().mo22952m(message);
            C6518a.m23606k(C22685a.this.f83813a, message).m23623s();
        }
    }

    /* renamed from: l */
    public static C22685a m90923l(@NonNull Context context) {
        if (f83812i == null) {
            synchronized (C22702k.class) {
                try {
                    if (f83812i == null) {
                        f83812i = new C22685a(context);
                    }
                } finally {
                }
            }
        }
        return f83812i;
    }

    /* renamed from: f */
    public PlayStatus m90924f() {
        CxAudioPlayer cxAudioPlayer;
        if (this.f83814b == null || (cxAudioPlayer = this.f83815c) == null) {
            return null;
        }
        Audio audioM23057F = cxAudioPlayer.m23057F();
        return C22693b.m90946a(this.f83814b, audioM23057F != null ? ((SubjectAudioProfile) audioM23057F.getObject()).getMediaId() : null, this.f83815c.m23064M(), this.f83815c.m23055D());
    }

    /* renamed from: g */
    public void m90925g(@NonNull AudioList audioList) {
        CxAudioPlayer cxAudioPlayer = this.f83815c;
        if (cxAudioPlayer != null) {
            this.f83814b = null;
            cxAudioPlayer.m23104q0();
            this.f83815c = null;
        }
        if (audioList.getList().isEmpty()) {
            C6518a.m23606k(this.f83813a, "播放列表为空").m23623s();
            C22693b.m90947b(this.f83813a, audioList, null, 0, 0);
            return;
        }
        this.f83814b = audioList;
        List<Audio> listM90965w = C22702k.m90965w(audioList.getList());
        CxAudioPlayer cxAudioPlayerM23142C = CxAudioPlayer.m23051r0(this.f83813a).m23153N(audioList.getTitle()).m23150K(listM90965w, audioList.getActiveIndex()).m23152M(audioList.getRecordPosition() == 1 ? C22702k.m90961k(this.f83813a, (SubjectAudioProfile) listM90965w.get(audioList.getActiveIndex()).getObject()) : 0).m23147H(C22702k.m90960i()).m23148I(C22702k.m90962l(this.f83813a)).m23158x(this.f83816d).m23159y(this.f83817e).m23140A(this.f83818f).m23157w(this.f83819g).m23146G(new a()).m23142C();
        this.f83815c = cxAudioPlayerM23142C;
        cxAudioPlayerM23142C.m23067P();
        String playlist = audioList.getPlaylist();
        if (C0117a.m582d(playlist)) {
            return;
        }
        new C22697f(this.f83815c.m23056E()).m90951d(playlist, new b());
    }

    /* renamed from: h */
    public void m90926h(PlayStatus status) {
        ControlConfig controlConfig;
        if (status == null || this.f83815c == null || (controlConfig = status.getControlConfig()) == null) {
            return;
        }
        if (controlConfig.getPlayState() != -1) {
            if (controlConfig.getPlayState() == 0) {
                this.f83815c.m23066O();
            } else if (controlConfig.getPlayState() == 1) {
                if (!this.f83815c.m23064M()) {
                    this.f83815c.m23067P();
                }
            } else if (controlConfig.getPlayState() == 2) {
                this.f83815c.m23104q0();
            }
        }
        int loopMode = controlConfig.getLoopMode();
        if (loopMode != -1) {
            if (loopMode == 0) {
                this.f83815c.m23090j0(0);
            } else if (loopMode == 1) {
                this.f83815c.m23090j0(1);
            } else if (loopMode == 2) {
                this.f83815c.m23090j0(2);
            }
        }
    }

    /* renamed from: i */
    public void m90927i(int state) {
        int iM23055D;
        if (this.f83814b != null) {
            CxAudioPlayer cxAudioPlayer = this.f83815c;
            if (cxAudioPlayer != null) {
                Audio audioM23057F = cxAudioPlayer.m23057F();
                mediaId = audioM23057F != null ? ((SubjectAudioProfile) audioM23057F.getObject()).getMediaId() : null;
                iM23055D = this.f83815c.m23055D();
            } else {
                iM23055D = 0;
            }
            C22693b.m90947b(this.f83813a, this.f83814b, mediaId, state, iM23055D);
        }
    }

    /* renamed from: j */
    public void m90928j() {
        CxAudioPlayer cxAudioPlayer = this.f83815c;
        if (cxAudioPlayer != null) {
            cxAudioPlayer.m23104q0();
        }
    }

    /* renamed from: k */
    public final void m90929k(String playerId, List<SubjectAudioProfile> audioList) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        CxAudioPlayer cxAudioPlayer = this.f83815c;
        if (cxAudioPlayer == null || !Objects.equals(playerId, cxAudioPlayer.m23056E())) {
            return;
        }
        List<Audio> listM90965w = C22702k.m90965w(audioList);
        if (listM90965w.isEmpty()) {
            return;
        }
        boolean zM23064M = this.f83815c.m23064M();
        this.f83815c.m23069R(listM90965w);
        if (zM23064M) {
            return;
        }
        this.f83815c.m23066O();
    }

    public C22685a(Context context) {
        this.f83813a = context.getApplicationContext();
    }
}
