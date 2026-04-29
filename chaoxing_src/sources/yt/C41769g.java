package yt;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41769g {

    /* renamed from: a */
    public Activity f151505a;

    /* renamed from: b */
    public ABSBaseVideoPlayer f151506b;

    /* renamed from: c */
    public OrientationEventListener f151507c;

    /* renamed from: h */
    public boolean f151512h;

    /* renamed from: d */
    public int f151508d = 1;

    /* renamed from: f */
    public boolean f151510f = false;

    /* renamed from: g */
    public boolean f151511g = false;

    /* renamed from: i */
    public boolean f151513i = true;

    /* renamed from: j */
    public boolean f151514j = true;

    /* renamed from: e */
    public int f151509e = m168971v();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yt.g$a */
    public class a extends OrientationEventListener {
        public a(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int rotation) {
            if (Settings.System.getInt(C41769g.this.f151505a.getContentResolver(), "accelerometer_rotation", 0) == 1 && C41769g.this.f151514j) {
                if (C41769g.this.f151506b == null || !C41769g.this.f151506b.m102223Q1()) {
                    if ((rotation >= 0 && rotation <= 30) || rotation >= 330) {
                        if (C41769g.this.f151510f) {
                            if (C41769g.this.f151509e <= 0 || C41769g.this.f151511g) {
                                C41769g.this.f151512h = true;
                                C41769g.this.f151510f = false;
                                C41769g.this.f151509e = 0;
                                return;
                            }
                            return;
                        }
                        if (C41769g.this.f151509e > 0) {
                            C41769g.this.f151508d = 1;
                            C41769g.this.f151505a.setRequestedOrientation(1);
                            C41769g.this.f151506b.setIfCurrentIsFullscreen(false);
                            C41769g.this.f151506b.setFullscreenButtonImage(C41769g.this.f151506b.getEnlargeImageRes());
                            C41769g.this.f151506b.mo90099C1(true);
                            C41769g.this.f151509e = 0;
                            C41769g.this.f151510f = false;
                            return;
                        }
                        return;
                    }
                    if (rotation >= 230 && rotation <= 310) {
                        if (C41769g.this.f151510f) {
                            if (C41769g.this.f151509e == 1 || C41769g.this.f151512h) {
                                C41769g.this.f151511g = true;
                                C41769g.this.f151510f = false;
                                C41769g.this.f151509e = 1;
                                return;
                            }
                            return;
                        }
                        if (C41769g.this.f151509e != 1) {
                            C41769g.this.f151508d = 0;
                            C41769g.this.f151505a.setRequestedOrientation(0);
                            C41769g.this.f151506b.setFullscreenButtonImage(C41769g.this.f151506b.getShrinkImageRes());
                            C41769g.this.f151506b.mo90099C1(false);
                            C41769g.this.f151506b.setIfCurrentIsFullscreen(true);
                            C41769g.this.f151509e = 1;
                            C41769g.this.f151510f = false;
                            return;
                        }
                        return;
                    }
                    if (rotation <= 30 || rotation >= 95) {
                        return;
                    }
                    if (C41769g.this.f151510f) {
                        if (C41769g.this.f151509e == 2 || C41769g.this.f151512h) {
                            C41769g.this.f151511g = true;
                            C41769g.this.f151510f = false;
                            C41769g.this.f151509e = 2;
                            return;
                        }
                        return;
                    }
                    if (C41769g.this.f151509e != 2) {
                        C41769g.this.f151508d = 0;
                        C41769g.this.f151505a.setRequestedOrientation(8);
                        C41769g.this.f151506b.setFullscreenButtonImage(C41769g.this.f151506b.getShrinkImageRes());
                        C41769g.this.f151506b.mo90099C1(false);
                        C41769g.this.f151506b.setIfCurrentIsFullscreen(true);
                        C41769g.this.f151509e = 2;
                        C41769g.this.f151510f = false;
                    }
                }
            }
        }
    }

    /* renamed from: A */
    public void m168956A(boolean ClickLand) {
        this.f151511g = ClickLand;
    }

    /* renamed from: B */
    public void m168957B(boolean ClickPort) {
        this.f151512h = ClickPort;
    }

    /* renamed from: C */
    public void m168958C(boolean enable) {
        this.f151513i = enable;
        if (enable) {
            this.f151507c.enable();
        } else {
            this.f151507c.disable();
        }
    }

    /* renamed from: D */
    public void m168959D(int IsLand) {
        this.f151509e = IsLand;
    }

    /* renamed from: E */
    public void m168960E(boolean rotateWithSystem) {
        this.f151514j = rotateWithSystem;
    }

    /* renamed from: F */
    public void m168961F(int screenType) {
        this.f151508d = screenType;
    }

    /* renamed from: m */
    public int m168962m() {
        if (this.f151509e <= 0) {
            return 0;
        }
        this.f151510f = true;
        this.f151505a.setRequestedOrientation(1);
        ABSBaseVideoPlayer aBSBaseVideoPlayer = this.f151506b;
        if (aBSBaseVideoPlayer != null) {
            aBSBaseVideoPlayer.setFullscreenButtonImage(aBSBaseVideoPlayer.getEnlargeImageRes());
        }
        this.f151509e = 0;
        this.f151512h = false;
        return 500;
    }

    /* renamed from: n */
    public void m168963n() {
        if (this.f151509e == 0) {
            this.f151508d = 0;
            this.f151505a.setRequestedOrientation(0);
            ABSBaseVideoPlayer aBSBaseVideoPlayer = this.f151506b;
            aBSBaseVideoPlayer.setFullscreenButtonImage(aBSBaseVideoPlayer.getShrinkImageRes());
            this.f151506b.mo90099C1(false);
            this.f151509e = 1;
            this.f151511g = false;
            return;
        }
        this.f151508d = 1;
        this.f151505a.setRequestedOrientation(1);
        ABSBaseVideoPlayer aBSBaseVideoPlayer2 = this.f151506b;
        aBSBaseVideoPlayer2.setFullscreenButtonImage(aBSBaseVideoPlayer2.getEnlargeImageRes());
        this.f151506b.mo90099C1(true);
        this.f151509e = 0;
        this.f151512h = false;
    }

    /* renamed from: o */
    public int m168964o() {
        return this.f151509e;
    }

    /* renamed from: p */
    public int m168965p() {
        return this.f151508d;
    }

    /* renamed from: q */
    public final void m168966q() {
        a aVar = new a(this.f151505a.getApplicationContext());
        this.f151507c = aVar;
        aVar.enable();
    }

    /* renamed from: r */
    public boolean m168967r() {
        return this.f151510f;
    }

    /* renamed from: s */
    public boolean m168968s() {
        return this.f151511g;
    }

    /* renamed from: t */
    public boolean m168969t() {
        return this.f151512h;
    }

    /* renamed from: u */
    public boolean m168970u() {
        return this.f151513i;
    }

    /* renamed from: v */
    public final int m168971v() {
        int requestedOrientation = this.f151505a.getRequestedOrientation();
        return (requestedOrientation == 0 || requestedOrientation == 6 || requestedOrientation == 8 || requestedOrientation == 11) ? 1 : 0;
    }

    /* renamed from: w */
    public boolean m168972w() {
        return this.f151514j;
    }

    /* renamed from: x */
    public void m168973x() {
        OrientationEventListener orientationEventListener = this.f151507c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    /* renamed from: y */
    public void m168974y() {
        ABSBaseVideoPlayer aBSBaseVideoPlayer;
        if (this.f151509e == 0 && (aBSBaseVideoPlayer = this.f151506b) != null && aBSBaseVideoPlayer.m102223Q1()) {
            return;
        }
        this.f151510f = true;
        if (this.f151509e == 0) {
            this.f151508d = 0;
            this.f151505a.setRequestedOrientation(0);
            ABSBaseVideoPlayer aBSBaseVideoPlayer2 = this.f151506b;
            aBSBaseVideoPlayer2.setFullscreenButtonImage(aBSBaseVideoPlayer2.getShrinkImageRes());
            this.f151506b.mo90099C1(false);
            this.f151509e = 1;
            this.f151511g = false;
            return;
        }
        this.f151508d = 1;
        this.f151505a.setRequestedOrientation(1);
        ABSBaseVideoPlayer aBSBaseVideoPlayer3 = this.f151506b;
        aBSBaseVideoPlayer3.setFullscreenButtonImage(aBSBaseVideoPlayer3.getEnlargeImageRes());
        this.f151506b.mo90099C1(true);
        this.f151509e = 0;
        this.f151512h = false;
    }

    /* renamed from: z */
    public void m168975z(boolean Click) {
        this.f151510f = this.f151510f;
    }

    public C41769g(Activity activity, ABSBaseVideoPlayer gsyVideoPlayer) {
        this.f151505a = activity;
        this.f151506b = gsyVideoPlayer;
        m168966q();
    }
}
