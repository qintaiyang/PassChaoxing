package com.chaoxing.study.screencast.controllerpanel;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatSwitch;
import com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatWindow;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MediaPanelController {

    /* renamed from: A */
    public static final int f94053A = 2;

    /* renamed from: B */
    public static final int f94054B = 3;

    /* renamed from: r */
    public static volatile MediaPanelController f94055r = null;

    /* renamed from: s */
    public static final int f94056s = 0;

    /* renamed from: t */
    public static final int f94057t = 1;

    /* renamed from: u */
    public static final int f94058u = 2;

    /* renamed from: v */
    public static final int f94059v = 0;

    /* renamed from: w */
    public static final int f94060w = 1;

    /* renamed from: x */
    public static final int f94061x = 2;

    /* renamed from: y */
    public static final int f94062y = 0;

    /* renamed from: z */
    public static final int f94063z = 1;

    /* renamed from: b */
    public MediaPlayerFloatWindow f94065b;

    /* renamed from: c */
    public MediaPlayerFloatSwitch f94066c;

    /* renamed from: h */
    public int f94071h;

    /* renamed from: i */
    public long f94072i;

    /* renamed from: j */
    public String f94073j;

    /* renamed from: k */
    public AbstractC24770b f94074k;

    /* renamed from: l */
    public InterfaceC24780k f94075l;

    /* renamed from: a */
    public Handler f94064a = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public List<MediaData> f94067d = new ArrayList();

    /* renamed from: e */
    public Map<Integer, Integer> f94068e = new HashMap();

    /* renamed from: f */
    public int f94069f = -1;

    /* renamed from: g */
    public boolean f94070g = true;

    /* renamed from: m */
    public int f94076m = 0;

    /* renamed from: n */
    public InterfaceC8103d f94077n = new C24752b();

    /* renamed from: o */
    public InterfaceC24778i f94078o = new C24753c();

    /* renamed from: p */
    public InterfaceC24776g f94079p = new C24754d();

    /* renamed from: q */
    public MediaPlayerFloatSwitch.InterfaceC24760d f94080q = new C24755e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum WindowId {
        PLAYER_WINDOW,
        SWITCH_WINDOW
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPanelController$a */
    public class C24751a implements MediaPlayerFloatWindow.InterfaceC24765e {
        public C24751a() {
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatWindow.InterfaceC24765e
        /* renamed from: a */
        public void mo101200a(boolean z11) {
            if (MediaPanelController.this.f94066c != null) {
                if (z11) {
                    MediaPanelController.this.f94066c.m101224n();
                } else {
                    MediaPanelController.this.f94066c.m101221k();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPanelController$b */
    public class C24752b extends C8115p {
        public C24752b() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (MediaPanelController.this.f94066c != null) {
                MediaPanelController.this.f94066c.m101223m();
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (MediaPanelController.this.f94066c != null) {
                MediaPanelController.this.f94066c.m101217g();
            }
            if (MediaPanelController.this.f94065b != null) {
                MediaPanelController.this.f94065b.m101234i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPanelController$c */
    public class C24753c implements InterfaceC24778i {
        public C24753c() {
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24778i
        /* renamed from: l0 */
        public void mo101201l0() {
            MediaPanelController.this.m101172A();
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24778i
        /* renamed from: m0 */
        public void mo101202m0(int i11) {
            MediaPanelController.this.m101197x(i11);
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24778i
        public void onPlay() {
            if (MediaPanelController.this.f94071h == 1) {
                MediaPanelController.this.f94071h = 2;
            } else if (MediaPanelController.this.f94071h == 2 || MediaPanelController.this.f94071h == 0) {
                MediaPanelController.this.f94071h = 1;
            }
            C24772c.m101263c().m101270j();
            MediaPanelController.this.m101182K();
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24778i
        /* renamed from: p */
        public void mo101204p() {
            MediaPanelController.this.m101193t();
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24778i
        /* renamed from: n0 */
        public void mo101203n0(int i11) {
            C24772c.m101263c().m101266f(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPanelController$d */
    public class C24754d implements InterfaceC24776g {
        public C24754d() {
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24776g
        /* renamed from: a */
        public void mo101205a(boolean z11) {
            if (MediaPanelController.this.f94075l != null) {
                MediaPanelController.this.f94075l.mo101306a(3);
            }
            MediaPanelController.this.m101174C();
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24776g
        /* renamed from: b */
        public void mo101206b() {
            MediaPanelController.this.f94065b.m101234i();
            if (MediaPanelController.this.f94066c != null) {
                MediaPanelController.this.f94066c.m101223m();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPanelController$e */
    public class C24755e implements MediaPlayerFloatSwitch.InterfaceC24760d {
        public C24755e() {
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatSwitch.InterfaceC24760d
        /* renamed from: a */
        public void mo101207a() {
            MediaPanelController.this.f94066c.m101217g();
            if (MediaPanelController.this.f94065b != null) {
                MediaPanelController.this.f94065b.m101245t();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPanelController$f */
    public class C24756f implements InterfaceC24769a {
        public C24756f() {
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24769a
        /* renamed from: a */
        public void mo101208a(long j11, int i11, MediaExtField mediaExtField) {
            Log.d("PLAYER_DEBUG", "onCompleted 1");
            if (MediaPanelController.this.f94071h == 1 && j11 == MediaPanelController.this.f94072i) {
                Log.d("PLAYER_DEBUG", "onCompleted 2");
                MediaData mediaData = (MediaData) MediaPanelController.this.f94067d.get(i11);
                mediaData.setMediaPath(mediaExtField.getUrl());
                if (mediaExtField.getDuration() > 0) {
                    mediaData.setDuration(mediaExtField.getDuration());
                }
                if (MediaPanelController.this.f94069f == i11 && MediaPanelController.this.f94071h == 1) {
                    if (mediaData.getMediaPath() == null || mediaData.getMediaPath().trim().length() == 0) {
                        MediaPanelController.this.m101195v();
                    } else {
                        C24772c.m101263c().m101271k(mediaData.getMediaPath());
                    }
                }
            }
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24769a
        /* renamed from: b */
        public void mo101209b(long j11, int i11, Exception exc, String str) {
            if (j11 == MediaPanelController.this.f94072i && MediaPanelController.this.f94069f == i11 && MediaPanelController.this.f94071h == 1) {
                MediaPanelController.this.m101195v();
            }
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.InterfaceC24769a
        /* renamed from: c */
        public void mo101210c(long j11, int i11) {
            long unused = MediaPanelController.this.f94072i;
        }
    }

    /* renamed from: o */
    public final int m101188o(int i11) {
        for (int i12 = 0; i12 < this.f94068e.size(); i12++) {
            if (this.f94068e.get(Integer.valueOf(i12)).intValue() == i11) {
                return i12;
            }
        }
        return 0;
    }

    /* renamed from: p */
    public void m101189p(long j11, String str, List<MediaData> list, int i11) {
        this.f94070g = true;
        this.f94072i = j11;
        this.f94073j = str;
        this.f94067d.clear();
        this.f94067d.addAll(list);
        this.f94065b.m101241p(this.f94073j, this.f94067d);
        if (i11 < 0) {
            i11 = 0;
        }
        if (i11 >= this.f94067d.size()) {
            i11 = -1;
        }
        this.f94069f = i11;
        m101184j();
    }

    /* renamed from: x */
    public void m101197x(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        if (i11 >= this.f94067d.size()) {
            i11 = -1;
        }
        this.f94069f = i11;
        if (i11 >= 0) {
            this.f94065b.m101244s();
            this.f94071h = 1;
            m101182K();
            MediaData mediaData = this.f94067d.get(this.f94069f);
            long duration = mediaData.getDuration();
            if (duration > 0) {
                this.f94065b.m101242q(0, (int) duration);
            }
            if (!C33960f.m137127c(mediaData.getMediaPath())) {
                C24772c.m101263c().m101271k(mediaData.getMediaPath());
                return;
            }
            AbstractC24770b abstractC24770b = this.f94074k;
            if (abstractC24770b != null) {
                abstractC24770b.mo101258a(this.f94072i, this.f94069f, new C24756f());
            }
        }
    }

    /* renamed from: m */
    public static MediaPanelController m101171m() {
        if (f94055r == null) {
            synchronized (MediaPanelController.class) {
                try {
                    if (f94055r == null) {
                        f94055r = new MediaPanelController();
                    }
                } finally {
                }
            }
        }
        return f94055r;
    }

    /* renamed from: A */
    public void m101172A() {
        if (this.f94067d.isEmpty()) {
            return;
        }
        if (this.f94070g || this.f94076m != 0) {
            m101173B();
        } else {
            m101194u();
        }
    }

    /* renamed from: B */
    public void m101173B() {
        if (this.f94067d.isEmpty()) {
            return;
        }
        int iM101188o = m101188o(this.f94069f) - 1;
        if (iM101188o < 0) {
            iM101188o = this.f94068e.size() - 1;
        }
        m101197x(this.f94068e.get(Integer.valueOf(iM101188o)).intValue());
    }

    /* renamed from: D */
    public void m101175D() {
        MediaPlayerFloatWindow mediaPlayerFloatWindow = this.f94065b;
        if (mediaPlayerFloatWindow != null) {
            mediaPlayerFloatWindow.m101243r();
        }
        MediaPlayerFloatSwitch mediaPlayerFloatSwitch = this.f94066c;
        if (mediaPlayerFloatSwitch != null) {
            mediaPlayerFloatSwitch.m101222l();
        }
        f94055r = null;
    }

    /* renamed from: E */
    public void m101176E(AbstractC24770b abstractC24770b) {
        this.f94074k = abstractC24770b;
    }

    /* renamed from: F */
    public void m101177F(InterfaceC24780k interfaceC24780k) {
        this.f94075l = interfaceC24780k;
    }

    /* renamed from: G */
    public void m101178G(Context context, int i11) {
        if (this.f94065b == null || this.f94066c == null) {
            m101185k(context);
        }
        if (this.f94065b.m101237l() || this.f94066c.m101220j()) {
            return;
        }
        if (i11 == 0) {
            this.f94065b.m101245t();
        } else if (i11 == 1) {
            this.f94066c.m101223m();
        }
    }

    /* renamed from: H */
    public void m101179H() {
        int i11 = this.f94076m;
        if (i11 == 0) {
            this.f94076m = 1;
        } else if (i11 == 1) {
            this.f94076m = 2;
        } else if (i11 == 2) {
            this.f94076m = 0;
        }
        m101184j();
        this.f94065b.m101248w(this.f94076m);
    }

    /* renamed from: I */
    public void m101180I() {
        MediaPlayerFloatWindow mediaPlayerFloatWindow = this.f94065b;
        if (mediaPlayerFloatWindow != null) {
            mediaPlayerFloatWindow.m101234i();
        }
        MediaPlayerFloatSwitch mediaPlayerFloatSwitch = this.f94066c;
        if (mediaPlayerFloatSwitch != null) {
            mediaPlayerFloatSwitch.m101223m();
        }
    }

    /* renamed from: J */
    public void m101181J(WindowId windowId) {
        MediaPlayerFloatSwitch mediaPlayerFloatSwitch;
        MediaPlayerFloatWindow mediaPlayerFloatWindow = this.f94065b;
        if (mediaPlayerFloatWindow == null || (mediaPlayerFloatSwitch = this.f94066c) == null) {
            return;
        }
        if (windowId == WindowId.PLAYER_WINDOW) {
            mediaPlayerFloatSwitch.m101217g();
            this.f94065b.m101245t();
        } else if (windowId == WindowId.SWITCH_WINDOW) {
            mediaPlayerFloatWindow.m101234i();
            this.f94066c.m101223m();
        }
    }

    /* renamed from: K */
    public final void m101182K() {
        int i11 = this.f94071h;
        if (i11 == 1) {
            this.f94065b.m101247v();
            this.f94065b.setItemTitle(this.f94067d.get(this.f94069f).getTitle());
            this.f94065b.m101238m();
            this.f94066c.m101224n();
            this.f94065b.m101250y(true);
            return;
        }
        if (i11 == 2) {
            this.f94065b.m101246u();
            this.f94066c.m101221k();
            this.f94065b.m101250y(false);
        } else if (i11 == 0) {
            this.f94065b.m101244s();
            this.f94066c.m101221k();
            this.f94065b.m101250y(false);
        }
    }

    /* renamed from: L */
    public void m101183L(int i11, int i12) {
        MediaPlayerFloatWindow mediaPlayerFloatWindow = this.f94065b;
        if (mediaPlayerFloatWindow != null) {
            mediaPlayerFloatWindow.m101242q(i11, i12);
        }
    }

    /* renamed from: j */
    public final void m101184j() {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < this.f94067d.size(); i12++) {
            arrayList.add(Integer.valueOf(i12));
        }
        if (this.f94076m != 2) {
            this.f94068e.clear();
            while (i11 < this.f94067d.size()) {
                this.f94068e.put(Integer.valueOf(i11), Integer.valueOf(i11));
                i11++;
            }
            return;
        }
        Random random = new Random();
        HashMap map = new HashMap();
        while (i11 < this.f94067d.size()) {
            int iNextInt = random.nextInt(arrayList.size());
            map.put(Integer.valueOf(i11), (Integer) arrayList.get(iNextInt));
            arrayList.remove(iNextInt);
            i11++;
        }
        this.f94068e.clear();
        this.f94068e.putAll(map);
        map.clear();
    }

    /* renamed from: k */
    public final void m101185k(Context context) throws Resources.NotFoundException {
        MediaPlayerFloatWindow mediaPlayerFloatWindow = new MediaPlayerFloatWindow(context.getApplicationContext());
        this.f94065b = mediaPlayerFloatWindow;
        mediaPlayerFloatWindow.setup(this);
        this.f94065b.setPlayCallbacks(this.f94078o);
        this.f94065b.setOperationCallbacks(this.f94079p);
        this.f94065b.m101233h(new C24751a());
        this.f94065b.m101234i();
        m101192s(context);
        C8104e.m30969l().m30971d(this.f94077n);
    }

    /* renamed from: l */
    public int m101186l() {
        return this.f94069f;
    }

    /* renamed from: n */
    public List<MediaData> m101187n() {
        return this.f94067d;
    }

    /* renamed from: q */
    public boolean m101190q() {
        return this.f94070g;
    }

    /* renamed from: r */
    public boolean m101191r() {
        MediaPlayerFloatWindow mediaPlayerFloatWindow = this.f94065b;
        if (mediaPlayerFloatWindow != null && mediaPlayerFloatWindow.m101237l()) {
            return true;
        }
        MediaPlayerFloatSwitch mediaPlayerFloatSwitch = this.f94066c;
        return mediaPlayerFloatSwitch != null && mediaPlayerFloatSwitch.m101220j();
    }

    /* renamed from: s */
    public final void m101192s(Context context) throws Resources.NotFoundException {
        MediaPlayerFloatSwitch mediaPlayerFloatSwitch = new MediaPlayerFloatSwitch(context.getApplicationContext());
        this.f94066c = mediaPlayerFloatSwitch;
        mediaPlayerFloatSwitch.setup(false);
        this.f94066c.setOnSwitchListener(this.f94080q);
        this.f94066c.m101217g();
    }

    /* renamed from: t */
    public void m101193t() {
        if (this.f94067d.isEmpty()) {
            return;
        }
        if (this.f94070g || this.f94076m != 0) {
            m101194u();
        } else {
            m101173B();
        }
    }

    /* renamed from: u */
    public void m101194u() {
        if (this.f94067d.isEmpty()) {
            return;
        }
        int iM101188o = m101188o(this.f94069f) + 1;
        if (iM101188o >= this.f94068e.size()) {
            iM101188o = 0;
        }
        m101197x(this.f94068e.get(Integer.valueOf(iM101188o)).intValue());
    }

    /* renamed from: w */
    public void m101196w() {
        m101197x(this.f94069f);
    }

    /* renamed from: z */
    public void m101199z() {
        int i11 = this.f94076m;
        if (i11 == 1) {
            m101197x(this.f94069f);
            return;
        }
        if (i11 != 0) {
            m101193t();
            return;
        }
        if (this.f94070g) {
            if (this.f94069f != this.f94067d.size() - 1) {
                m101193t();
                return;
            } else {
                C24772c.m101263c().m101265e();
                this.f94079p.mo101205a(false);
                return;
            }
        }
        if (this.f94069f > 0) {
            m101193t();
        } else {
            C24772c.m101263c().m101265e();
            this.f94079p.mo101205a(false);
        }
    }

    /* renamed from: C */
    public void m101174C() {
        C24772c.m101263c().m101265e();
        C24772c.m101263c().m101264d();
        this.f94064a.removeCallbacksAndMessages(null);
        m101175D();
        C8104e.m30969l().m30988v(this.f94077n);
    }

    /* renamed from: v */
    public void m101195v() {
        C24772c.m101263c().m101270j();
    }

    /* renamed from: y */
    public void m101198y(long j11, String str, List<MediaData> list, int i11) {
        m101189p(j11, str, list, i11);
        m101197x(i11);
    }
}
