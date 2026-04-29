package com.umeng.message.proguard;

import android.app.Application;
import android.media.MediaPlayer;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.NodeType;
import com.umeng.message.push.C31318R;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.h7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31117h7 extends AbstractC31110h0 {

    /* renamed from: c */
    public final C31257u4 f119936c;

    /* renamed from: d */
    public final FrameLayout f119937d;

    /* renamed from: e */
    public SurfaceHolderCallbackC31224r4 f119938e;

    /* renamed from: f */
    public C31116h6 f119939f;

    /* renamed from: g */
    public ImageView f119940g;

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: a */
    public final void mo126741a() {
        C31257u4 c31257u4 = this.f119936c;
        c31257u4.f120263e = true;
        c31257u4.m126834b();
        m126745a(true);
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: b */
    public final View mo126737b() {
        return this.f119937d;
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: c */
    public final void mo126738c() {
        if (this.f119939f == null) {
            AbstractC31135j3.m126758a(this.f119930b.f119925a);
            this.f119939f = new C31116h6();
        }
        this.f119936c.f120271m = new C31111h1(this);
        C31249t7.m126827a(true, this.f119930b.f119925a.f119945b.optString("v_url"), new C31112h2(this));
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: d */
    public final void mo126742d() {
        C31119h9 c31119h9 = this.f119930b.f119925a;
        C31257u4 c31257u4 = this.f119936c;
        MediaPlayer mediaPlayer = c31257u4.f120260b;
        boolean zIsPlaying = false;
        if (mediaPlayer != null) {
            try {
                c31257u4.f120262d = mediaPlayer.getCurrentPosition();
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("getCurrentPosition error:", th2.getMessage()));
            }
        }
        int i11 = c31257u4.f120262d;
        C31257u4 c31257u42 = this.f119936c;
        synchronized (c31257u42) {
            try {
                MediaPlayer mediaPlayer2 = c31257u42.f120260b;
                if (mediaPlayer2 != null) {
                    try {
                        zIsPlaying = mediaPlayer2.isPlaying();
                    } catch (Throwable th3) {
                        C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("isPlaying error:", th3.getMessage()));
                    }
                }
                if (zIsPlaying) {
                    c31257u42.m126835b(i11);
                    c31257u42.m126831a(i11);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        C31257u4 c31257u43 = this.f119936c;
        boolean z11 = c31257u43.f120267i;
        int i12 = c31257u43.f120266h;
        long j11 = c31257u43.f120268j;
        c31119h9.f119949f = i11;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("v_play", z11 ? 1 : 0);
            jSONObject.put("v_play_t", i11);
            jSONObject.put("v_duration", i12);
            jSONObject.put("v_view_t", j11);
        } catch (Exception unused) {
        }
        C31132j0.m126755a().getClass();
        AbstractC31172m7.m126776b(new RunnableC31130i9(c31119h9, 6001, jSONObject));
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: e */
    public final void mo126739e() {
        C31119h9 c31119h9 = this.f119930b.f119925a;
        C31257u4 c31257u4 = this.f119936c;
        MediaPlayer mediaPlayer = c31257u4.f120260b;
        boolean zIsPlaying = false;
        if (mediaPlayer != null) {
            try {
                c31257u4.f120262d = mediaPlayer.getCurrentPosition();
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("getCurrentPosition error:", th2.getMessage()));
            }
        }
        int i11 = c31257u4.f120262d;
        c31119h9.f119949f = i11;
        C31257u4 c31257u42 = this.f119936c;
        synchronized (c31257u42) {
            try {
                MediaPlayer mediaPlayer2 = c31257u42.f120260b;
                if (mediaPlayer2 != null) {
                    try {
                        zIsPlaying = mediaPlayer2.isPlaying();
                    } catch (Throwable th3) {
                        C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("isPlaying error:", th3.getMessage()));
                    }
                }
                if (zIsPlaying) {
                    c31257u42.m126835b(i11);
                    c31257u42.m126831a(i11);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        C31257u4 c31257u43 = this.f119936c;
        boolean z11 = c31257u43.f120267i;
        int i12 = c31257u43.f120266h;
        long j11 = c31257u43.f120268j;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("v_play", z11 ? 1 : 0);
            jSONObject.put("v_play_t", i11);
            jSONObject.put("v_duration", i12);
            jSONObject.put("v_view_t", j11);
        } catch (Exception unused) {
        }
        C31132j0.m126755a().getClass();
        AbstractC31172m7.m126776b(new RunnableC31130i9(c31119h9, NodeType.E_OP_POI, jSONObject));
    }

    @Override // com.umeng.message.proguard.AbstractC31110h0
    /* renamed from: f */
    public final void mo126740f() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        EnumC31232s1 enumC31232s1M126758a = AbstractC31135j3.m126758a(this.f119930b.f119925a);
        boolean z11 = enumC31232s1M126758a != null && enumC31232s1M126758a == EnumC31232s1.f120227b;
        if (this.f119938e == null) {
            SurfaceHolderCallbackC31224r4 surfaceHolderCallbackC31224r4 = new SurfaceHolderCallbackC31224r4(this.f119929a);
            this.f119938e = surfaceHolderCallbackC31224r4;
            surfaceHolderCallbackC31224r4.setVideoPlayer(this.f119936c);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            this.f119938e.setLayoutParams(layoutParams);
        }
        ViewParent parent = this.f119938e.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.f119938e);
        }
        this.f119937d.addView(this.f119938e);
        if (z11) {
            if (this.f119940g == null) {
                this.f119940g = new ImageView(this.f119929a);
                int iM126813a = AbstractC31231s0.m126813a(4.0f);
                int i16 = iM126813a * 10;
                int i17 = iM126813a * 3;
                int i18 = iM126813a * 2;
                this.f119940g.setPadding(i17, i17, i18, i18);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i16, i16);
                layoutParams2.gravity = 8388659;
                this.f119940g.setLayoutParams(layoutParams2);
                this.f119940g.setOnClickListener(new ViewOnClickListenerC31113h3(this));
            }
            m126745a(this.f119936c.f120263e);
            ViewParent parent2 = this.f119940g.getParent();
            if (parent2 != null) {
                ((ViewGroup) parent2).removeView(this.f119940g);
            }
            this.f119937d.addView(this.f119940g);
        }
        EnumC31232s1 enumC31232s1M126758a2 = AbstractC31135j3.m126758a(this.f119930b.f119925a);
        EnumC31232s1 enumC31232s1 = EnumC31232s1.f120227b;
        if (enumC31232s1M126758a2 == enumC31232s1) {
            DisplayMetrics displayMetrics = this.f119929a.getResources().getDisplayMetrics();
            boolean z12 = displayMetrics.widthPixels < displayMetrics.heightPixels;
            C31257u4 c31257u4 = this.f119936c;
            int i19 = c31257u4.f120269k;
            int i21 = c31257u4.f120270l;
            float f11 = (i19 <= 0 || i21 <= 0) ? 0.5625f : (i19 * 1.0f) / i21;
            int iM126813a2 = AbstractC31231s0.m126813a(72.0f);
            int iM126813a3 = AbstractC31231s0.m126813a(144.0f);
            if (z12) {
                i15 = displayMetrics.widthPixels - iM126813a2;
                i14 = (int) (i15 / f11);
                int i22 = displayMetrics.heightPixels - iM126813a3;
                if (i14 > i22) {
                    i15 = (int) (i22 * f11);
                    i14 = i22;
                }
            } else {
                i11 = displayMetrics.heightPixels - iM126813a3;
                i12 = (int) (i11 * f11);
                int i23 = displayMetrics.widthPixels - iM126813a2;
                if (i12 > i23) {
                    i14 = i11;
                    i15 = i23;
                } else {
                    i13 = i12;
                    if (i12 <= i11) {
                        i12 = i11;
                    }
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f119938e.getLayoutParams();
                    layoutParams3.width = i13;
                    layoutParams3.height = i11;
                    this.f119938e.setLayoutParams(layoutParams3);
                    this.f119937d.setLayoutParams(new FrameLayout.LayoutParams(i12, i11));
                }
            }
            i13 = i15;
            i12 = i13;
            i11 = i14;
            FrameLayout.LayoutParams layoutParams32 = (FrameLayout.LayoutParams) this.f119938e.getLayoutParams();
            layoutParams32.width = i13;
            layoutParams32.height = i11;
            this.f119938e.setLayoutParams(layoutParams32);
            this.f119937d.setLayoutParams(new FrameLayout.LayoutParams(i12, i11));
        }
        if (enumC31232s1M126758a2 == enumC31232s1 || this.f119930b.f119925a.f119945b.optInt("auto_play", 1) == 1) {
            C31249t7.m126827a(false, this.f119930b.f119925a.f119945b.optString("v_url"), new C31115h5(this));
        }
    }

    public C31117h7(Application application, C31107g8 c31107g8) {
        super(application, c31107g8);
        this.f119936c = new C31257u4();
        this.f119937d = new FrameLayout(application);
    }

    /* renamed from: a */
    public final void m126745a(boolean z11) {
        ImageView imageView = this.f119940g;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(z11 ? C31318R.drawable.umeng_p_sound_off : C31318R.drawable.umeng_p_sound_on);
    }
}
