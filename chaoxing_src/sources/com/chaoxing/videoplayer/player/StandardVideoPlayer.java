package com.chaoxing.videoplayer.player;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;
import com.chaoxing.videoplayer.base.ABSVideoPlayer;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.p270db.C24978a;
import com.chaoxing.videoplayer.player.StandardVideoPlayer;
import com.chaoxing.videoplayer.playermanager.C25003e;
import com.chaoxing.videoplayer.view.CXClarityView;
import com.chaoxing.videoplayer.view.CXSpeedView;
import com.chaoxing.videoplayer.view.LanguageListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32522f;
import ie.C33960f;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import org.apache.http.HttpHeaders;
import p1027vt.DialogC40804a;
import p1027vt.DialogC40805b;
import p1027vt.DialogC40806c;
import p1061wt.C41235b;
import p791nt.C38011d;
import p791nt.InterfaceC38008a;
import p791nt.InterfaceC38009b;
import p791nt.InterfaceC38017j;
import p791nt.InterfaceC38018k;
import p998ut.InterfaceC40564b;
import pt.C39134c;
import tt.C40353d;
import yt.C41764b;
import yt.C41768f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StandardVideoPlayer extends ABSVideoPlayer {

    /* renamed from: I2 */
    public View f95295I2;

    /* renamed from: J2 */
    public View f95296J2;

    /* renamed from: K2 */
    public ImageView f95297K2;

    /* renamed from: L2 */
    public View f95298L2;

    /* renamed from: M2 */
    public View f95299M2;

    /* renamed from: N2 */
    public ImageView f95300N2;

    /* renamed from: O2 */
    public ImageView f95301O2;

    /* renamed from: P2 */
    public DialogC8106g f95302P2;

    /* renamed from: Q2 */
    public InterfaceC40564b f95303Q2;

    /* renamed from: R2 */
    public InterfaceC38008a f95304R2;

    /* renamed from: S2 */
    public View.OnClickListener f95305S2;

    /* renamed from: T2 */
    public C40353d f95306T2;

    /* renamed from: U2 */
    public C25003e f95307U2;

    /* renamed from: V2 */
    public TextView f95308V2;

    /* renamed from: W2 */
    public LanguageListView f95309W2;

    /* renamed from: X2 */
    public LanguageListView.AbstractC25035b f95310X2;

    /* renamed from: Y2 */
    public String f95311Y2;

    /* renamed from: Z2 */
    public DialogC40805b f95312Z2;

    /* renamed from: a3 */
    public DialogC40806c f95313a3;

    /* renamed from: b3 */
    public DialogC40804a f95314b3;

    /* renamed from: c3 */
    public InterfaceC38009b f95315c3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.player.StandardVideoPlayer$a */
    public class DialogInterfaceOnClickListenerC24994a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24994a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (StandardVideoPlayer.this.m102307L() && StandardVideoPlayer.this.f95217u && StandardVideoPlayer.this.f95222z) {
                StandardVideoPlayer.this.mo81239n();
            } else {
                StandardVideoPlayer.this.mo102327n0();
            }
            if (StandardVideoPlayer.this.f95303Q2 != null) {
                StandardVideoPlayer.this.f95303Q2.mo80644a();
            }
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.player.StandardVideoPlayer$b */
    public class DialogInterfaceOnClickListenerC24995b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24995b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (StandardVideoPlayer.this.f95303Q2 != null) {
                StandardVideoPlayer.this.f95303Q2.mo80645b();
            }
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.player.StandardVideoPlayer$c */
    public class C24996c implements CXSpeedView.InterfaceC25016b {
        public C24996c() {
        }

        @Override // com.chaoxing.videoplayer.view.CXSpeedView.InterfaceC25016b
        /* renamed from: a */
        public void mo102535a(SpeedItem speed) {
            StandardVideoPlayer.this.m102322f0(speed.getSpeed(), true);
            StandardVideoPlayer.this.f95306T2.m163941l(speed);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.player.StandardVideoPlayer$d */
    public class C24997d implements CXClarityView.InterfaceC25014b {
        public C24997d() {
        }

        @Override // com.chaoxing.videoplayer.view.CXClarityView.InterfaceC25014b
        /* renamed from: a */
        public void mo102536a(ClarityItem clarityItem) {
            if (clarityItem == null) {
                return;
            }
            StandardVideoPlayer.this.m102532v2(clarityItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.player.StandardVideoPlayer$e */
    public class C24998e extends C38011d {
        public C24998e() {
        }

        @Override // p791nt.C38011d, p791nt.InterfaceC38009b
        /* renamed from: i */
        public void mo81234i() {
            if (StandardVideoPlayer.this.f95307U2 != null) {
                C25003e c25003eM102582c0 = C25003e.m102582c0();
                C25003e.m102581b0(StandardVideoPlayer.this.f95307U2);
                StandardVideoPlayer.this.f95307U2.mo102352q(c25003eM102582c0.mo102359x());
                StandardVideoPlayer.this.f95307U2.mo102353r(c25003eM102582c0.mo102346k());
                if (StandardVideoPlayer.this.f95090a == null || !StandardVideoPlayer.this.f95090a.isValid()) {
                    TextureView textureView = (TextureView) StandardVideoPlayer.this.f95091b.m170024f();
                    if (textureView == null || textureView.getSurfaceTexture() == null) {
                        return;
                    }
                    StandardVideoPlayer.this.f95090a = new Surface(textureView.getSurfaceTexture());
                    StandardVideoPlayer.this.f95307U2.mo102354s(StandardVideoPlayer.this.f95090a);
                } else {
                    StandardVideoPlayer.this.f95307U2.mo102354s(StandardVideoPlayer.this.f95090a);
                }
                StandardVideoPlayer.this.f95203g = 2;
                StandardVideoPlayer.this.f95307U2.mo102334A(StandardVideoPlayer.this.f95203g);
                StandardVideoPlayer.this.m102514A2();
                StandardVideoPlayer.this.m102520G2();
                c25003eM102582c0.mo102360y();
                StandardVideoPlayer.this.m102292v1();
                StandardVideoPlayer standardVideoPlayer = StandardVideoPlayer.this;
                InterfaceC38008a interfaceC38008a = standardVideoPlayer.f95304R2;
                if (interfaceC38008a != null) {
                    interfaceC38008a.mo80937a(standardVideoPlayer.f95306T2.m163931b());
                }
            }
        }

        @Override // p791nt.C38011d, p791nt.InterfaceC38009b
        /* renamed from: o */
        public void mo102284o(int what, int extra) {
            if (StandardVideoPlayer.this.f95306T2.m163932c() != null) {
                C40353d c40353d = StandardVideoPlayer.this.f95306T2;
                c40353d.m163940k(c40353d.m163932c());
                if (StandardVideoPlayer.this.f95307U2 != null) {
                    StandardVideoPlayer.this.f95307U2.mo102360y();
                }
                StandardVideoPlayer.this.m102520G2();
                if (StandardVideoPlayer.this.getVideoManager().mo102345j() == 5) {
                    StandardVideoPlayer.this.getVideoManager().start();
                }
                StandardVideoPlayer.this.f95203g = 2;
                StandardVideoPlayer.this.getVideoManager().mo102334A(StandardVideoPlayer.this.f95203g);
                StandardVideoPlayer.this.m102292v1();
                StandardVideoPlayer.this.m102514A2();
            } else if (StandardVideoPlayer.this.f95307U2 != null) {
                StandardVideoPlayer.this.f95307U2.mo102360y();
            }
            StandardVideoPlayer standardVideoPlayer = StandardVideoPlayer.this;
            InterfaceC38008a interfaceC38008a = standardVideoPlayer.f95304R2;
            if (interfaceC38008a != null) {
                interfaceC38008a.mo80938b(standardVideoPlayer.f95306T2.m163932c());
            }
            C6518a.m23606k(StandardVideoPlayer.this.f95192E, "切换失败").m23617m(1).m23623s();
        }

        @Override // p791nt.C38011d, p791nt.InterfaceC38009b
        public void onPrepared() {
            if (StandardVideoPlayer.this.f95307U2 != null) {
                StandardVideoPlayer.this.f95307U2.start();
                StandardVideoPlayer.this.f95307U2.seekTo(StandardVideoPlayer.this.getCurrentPositionWhenPlaying());
            }
        }
    }

    public StandardVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
        this.f95311Y2 = "StandardVideoPlayer";
        this.f95315c3 = new C24998e();
        this.f95306T2 = new C40353d();
    }

    /* renamed from: I2 */
    public void m102522I2(final File file, InterfaceC38018k videoShotSaveListener) {
        m102523J2(file, false, videoShotSaveListener);
    }

    /* renamed from: N2 */
    public void m102527N2(InterfaceC38017j videoShotListener) {
        m102528O2(videoShotListener, false);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: o1 */
    public void mo102285o1(float percent) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        if (this.f95314b3 == null) {
            this.f95314b3 = new DialogC40804a(getActivityContext());
        }
        this.f95314b3.m165736c(getWidth(), getHeight(), iArr);
        this.f95314b3.m165735b(percent);
        if (this.f95314b3.isShowing()) {
            return;
        }
        this.f95314b3.show();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: q1 */
    public void mo81243q1(float deltaX, String seekTime, int seekTimePosition, String totalTime, int totalTimeDuration) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        if (this.f95312Z2 == null) {
            this.f95312Z2 = new DialogC40805b(getActivityContext());
        }
        this.f95312Z2.m165742f(getWidth(), getHeight(), iArr);
        this.f95312Z2.m165740d(seekTime, totalTime);
        this.f95312Z2.m165741e(deltaX);
        if (this.f95312Z2.isShowing()) {
            return;
        }
        this.f95312Z2.show();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: s1 */
    public void mo102288s1(float deltaY, int volumePercent) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        if (this.f95313a3 == null) {
            this.f95313a3 = new DialogC40806c(getActivityContext());
        }
        this.f95313a3.m165745c(getWidth(), getHeight(), iArr);
        this.f95313a3.m165744b(volumePercent);
        if (this.f95313a3.isShowing()) {
            return;
        }
        this.f95313a3.show();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: A0 */
    public void mo102247A0() {
        C41764b.m168903h("changeUiToPlayingBufferingShow");
        m102283n1(this.f95118U1, this.f95173v1 ? 0 : 8);
        m102283n1(this.f95120V1, this.f95174w1 ? 0 : 8);
        m102283n1(this.f95176y1, 4);
        View view = this.f95096A1;
        m102283n1(view, view != null ? view.getVisibility() : 8);
        View view2 = this.f95177z1;
        m102283n1(view2, view2 != null ? view2.getVisibility() : 8);
        m102283n1(this.f95101E1, 0);
        m102283n1(this.f95128Z1, 4);
        m102283n1(this.f95109M1, 8);
        m102283n1(this.f95137c2, this.f95166r1 ? 0 : 8);
        m102283n1(this.f95298L2, 0);
    }

    /* renamed from: A2 */
    public void m102514A2() {
        C41764b.m168903h("changeUiToPlayingClear");
        mo81251w2();
        m102283n1(this.f95176y1, (this.f95168s1 || m102258R0()) ? 0 : 8);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95177z1, 4);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: B0 */
    public void mo81218B0() {
        C41764b.m168903h("changeUiToPlayingShow");
        m102283n1(this.f95118U1, this.f95173v1 ? 0 : 8);
        m102283n1(this.f95120V1, this.f95174w1 ? 0 : 8);
        m102283n1(this.f95176y1, (this.f95168s1 || m102258R0()) ? 0 : 8);
        m102283n1(this.f95096A1, 0);
        m102283n1(this.f95177z1, 0);
        m102283n1(this.f95101E1, 4);
        m102283n1(this.f95128Z1, 4);
        m102283n1(this.f95122W1, 4);
        m102283n1(this.f95124X1, 4);
        m102283n1(this.f95109M1, (this.f95215s && this.f95162p1) ? 0 : 8);
        m102283n1(this.f95137c2, this.f95166r1 ? 0 : 8);
        m102283n1(this.f95298L2, 0);
        m102531R2();
    }

    /* renamed from: B2 */
    public void m102515B2() {
        C41764b.m168903h("changeUiToPrepareingClear");
        mo81251w2();
        m102283n1(this.f95176y1, 4);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95177z1, 4);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: C0 */
    public void mo90098C0() {
        C41764b.m168903h("changeUiToPreparingShow");
        m102283n1(this.f95118U1, this.f95173v1 ? 0 : 8);
        m102283n1(this.f95120V1, this.f95174w1 ? 0 : 8);
        m102283n1(this.f95176y1, 4);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95177z1, 4);
        m102283n1(this.f95101E1, 0);
        m102283n1(this.f95109M1, 8);
        m102283n1(this.f95137c2, 8);
        m102283n1(this.f95298L2, 0);
        m102282m1(this.f95104H1, true);
        m102282m1(this.f95105I1, true);
        m102282m1(this.f95308V2, true);
    }

    /* renamed from: C2 */
    public void m102516C2() {
        C41235b c41235b = this.f95157m2;
        if (c41235b != null) {
            c41235b.m166762o();
        }
    }

    /* renamed from: D2 */
    public void m102517D2() {
        ViewGroup viewGroup = this.f95124X1;
        if (viewGroup == null) {
            return;
        }
        if (viewGroup.getVisibility() == 0) {
            this.f95124X1.setVisibility(8);
            return;
        }
        mo81227M0();
        this.f95124X1.removeAllViews();
        if (this.f95309W2 == null) {
            this.f95309W2 = new LanguageListView(getContext());
        }
        this.f95124X1.addView(this.f95309W2);
        this.f95124X1.setVisibility(0);
        this.f95309W2.setDataSource(this.f95310X2);
        this.f95309W2.m102655g();
    }

    /* renamed from: E2 */
    public final void m102518E2() {
        C25003e c25003e = this.f95307U2;
        if (c25003e != null) {
            c25003e.mo102360y();
            this.f95307U2 = null;
        }
    }

    /* renamed from: F2 */
    public final void m102519F2(String url) {
        if (this.f95307U2 != null) {
            this.f95193F = url;
            this.f95194G = url;
        }
    }

    /* renamed from: G2 */
    public final void m102520G2() {
        TextView textView = this.f95105I1;
        if (textView != null) {
            textView.setText(this.f95306T2.m163930a());
        }
        m102519F2(this.f95306T2.m163931b() == null ? "" : this.f95306T2.m163931b().getUrl());
        m102283n1(this.f95101E1, 8);
        this.f95307U2 = null;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: H0 */
    public void mo102249H0() {
        DialogC40804a dialogC40804a = this.f95314b3;
        if (dialogC40804a != null) {
            dialogC40804a.dismiss();
            this.f95314b3 = null;
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: I0 */
    public void mo102250I0() {
        DialogC40805b dialogC40805b = this.f95312Z2;
        if (dialogC40805b != null) {
            dialogC40805b.dismiss();
            this.f95312Z2 = null;
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: J0 */
    public void mo102251J0() {
        DialogC40806c dialogC40806c = this.f95313a3;
        if (dialogC40806c != null) {
            dialogC40806c.dismiss();
            this.f95313a3 = null;
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: M0 */
    public void mo81227M0() {
        m102283n1(this.f95120V1, 4);
        m102283n1(this.f95118U1, 4);
        m102283n1(this.f95176y1, 4);
        m102283n1(this.f95177z1, 4);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95137c2, 8);
        m102283n1(this.f95298L2, 8);
    }

    /* renamed from: M2 */
    public boolean m102526M2(VideoItem item, CacheConfig cacheConfig, String title) {
        this.f95306T2.m163945p(item);
        String strM163936g = this.f95306T2.m163936g();
        TextView textView = this.f95105I1;
        if (textView != null) {
            textView.setText(this.f95306T2.m163930a());
        }
        return mo102275h0(strM163936g, cacheConfig, title);
    }

    /* renamed from: P2 */
    public void m102529P2() {
        View view = this.f95296J2;
        if (view instanceof CXClarityView) {
            CXClarityView cXClarityView = (CXClarityView) view;
            VideoItem videoItemM163939j = this.f95306T2.m163939j();
            if (videoItemM163939j == null || videoItemM163939j.getAddress() == null || videoItemM163939j.getAddress().getCarityList() == null) {
                return;
            }
            cXClarityView.setClarityData(videoItemM163939j.getAddress().getCarityList());
            cXClarityView.setSelectedClarity(this.f95306T2.m163931b());
        }
    }

    /* renamed from: Q2 */
    public final void m102530Q2() {
        View view = this.f95177z1;
        if (view instanceof TextView) {
            View view2 = this.f95096A1;
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view;
                TextView textView2 = (TextView) view2;
                int i11 = this.f95203g;
                if (i11 == 2) {
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds(C24946R.drawable.ic_rewind_pre, 0, 0, 0);
                    textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, C24946R.drawable.ic_rewind_next, 0);
                } else if (i11 == 7) {
                    m102283n1(view, 4);
                    m102283n1(this.f95096A1, 4);
                } else {
                    m102283n1(view, 4);
                    m102283n1(this.f95096A1, 4);
                }
            }
        }
    }

    /* renamed from: R2 */
    public void m102531R2() {
        View view = this.f95176y1;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            int i11 = this.f95203g;
            if (i11 == 2) {
                imageView.setImageResource(C24946R.drawable.video_click_pause);
                imageView.setContentDescription(getResources().getString(C24946R.string.accessibility_pause_content_description));
            } else if (i11 == 7) {
                imageView.setContentDescription(getResources().getString(C24946R.string.accessibility_error_content_description));
                imageView.setImageResource(C24946R.drawable.video_click_error_selector);
                m102283n1(this.f95177z1, 4);
                m102283n1(this.f95096A1, 4);
            } else {
                imageView.setImageResource(C24946R.drawable.video_play_start);
                imageView.setContentDescription(getResources().getString(C24946R.string.accessibility_play_content_description));
                m102283n1(this.f95177z1, 4);
                m102283n1(this.f95096A1, 4);
            }
        }
        View view2 = this.f95097B1;
        if (view2 instanceof ImageView) {
            ImageView imageView2 = (ImageView) view2;
            int i12 = this.f95203g;
            if (i12 == 2) {
                imageView2.setImageResource(C24946R.drawable.video_click_pause);
                imageView2.setContentDescription(getResources().getString(C24946R.string.accessibility_play_content_description));
            } else if (i12 == 7) {
                imageView2.setImageResource(C24946R.drawable.video_play_start);
                imageView2.setContentDescription(getResources().getString(C24946R.string.accessibility_pause_content_description));
            } else {
                imageView2.setImageResource(C24946R.drawable.video_play_start);
                imageView2.setContentDescription(getResources().getString(C24946R.string.accessibility_pause_content_description));
            }
        }
        View view3 = this.f95099C1;
        if (view3 instanceof ImageView) {
            ImageView imageView3 = (ImageView) view3;
            int i13 = this.f95203g;
            if (i13 == 2) {
                imageView3.setImageResource(C24946R.drawable.video_click_pause);
                imageView3.setContentDescription(getResources().getString(C24946R.string.accessibility_play_content_description));
            } else if (i13 == 7) {
                imageView3.setImageResource(C24946R.drawable.video_play_start);
                imageView3.setContentDescription(getResources().getString(C24946R.string.accessibility_pause_content_description));
            } else {
                imageView3.setImageResource(C24946R.drawable.video_play_start);
                imageView3.setContentDescription(getResources().getString(C24946R.string.accessibility_pause_content_description));
            }
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: b1 */
    public void mo102269b1() {
        ViewGroup viewGroup;
        if (this.f95215s && this.f95160o1 && this.f95162p1) {
            m102283n1(this.f95109M1, 0);
            return;
        }
        int i11 = this.f95203g;
        if (i11 == 1) {
            ViewGroup viewGroup2 = this.f95120V1;
            if (viewGroup2 != null) {
                if (viewGroup2.getVisibility() == 0) {
                    m102515B2();
                    return;
                } else {
                    mo90098C0();
                    return;
                }
            }
            return;
        }
        if (i11 == 2) {
            ViewGroup viewGroup3 = this.f95120V1;
            if (viewGroup3 != null) {
                if (viewGroup3.getVisibility() == 0) {
                    m102514A2();
                    return;
                } else {
                    mo81218B0();
                    return;
                }
            }
            return;
        }
        if (i11 == 5) {
            ViewGroup viewGroup4 = this.f95120V1;
            if (viewGroup4 != null) {
                if (viewGroup4.getVisibility() == 0) {
                    m102533y2();
                    return;
                } else {
                    mo81256z0();
                    return;
                }
            }
            return;
        }
        if (i11 == 6) {
            ViewGroup viewGroup5 = this.f95120V1;
            if (viewGroup5 != null) {
                if (viewGroup5.getVisibility() == 0) {
                    mo90118x2();
                    return;
                } else {
                    mo90116w0();
                    return;
                }
            }
            return;
        }
        if (i11 != 3 || (viewGroup = this.f95120V1) == null) {
            return;
        }
        if (viewGroup.getVisibility() == 0) {
            m102534z2();
        } else {
            mo102247A0();
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomLandViewId() {
        return C24946R.layout.view_video_land_extend_bottom;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomPortViewId() {
        return C24946R.layout.view_video_port_bottom;
    }

    public CXClarityView.InterfaceC25014b getClarityListener() {
        return new C24997d();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getControlContainerId() {
        return C24946R.layout.view_video_control;
    }

    public View getDefaultClarityView() {
        CXClarityView cXClarityView = new CXClarityView(getContext());
        cXClarityView.setClarityListener(getClarityListener());
        return cXClarityView;
    }

    public ImageView getReportButton() {
        return this.f95301O2;
    }

    public ImageView getShareButton() {
        return this.f95297K2;
    }

    public View getSpeedView() {
        CXSpeedView cXSpeedView = new CXSpeedView(getContext());
        if (this.f95306T2.m163938i() != null && !this.f95306T2.m163938i().isEmpty()) {
            cXSpeedView.setSpeedList(this.f95306T2.m163938i());
        }
        if (cXSpeedView.getLastSpeedPosition() > 0) {
            cXSpeedView.setSelectedPosition(cXSpeedView.getLastSpeedPosition());
        }
        cXSpeedView.setSpeedListener(new C24996c());
        return cXSpeedView;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getTopViewId() {
        return C24946R.layout.view_video_top;
    }

    public TextView getTvClarity() {
        return this.f95105I1;
    }

    public TextView getTvTranslate() {
        return this.f95308V2;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    public C40353d getVideoSource() {
        return this.f95306T2;
    }

    public View getWriteNoteButton() {
        return this.f95299M2;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: n0 */
    public void mo102327n0() {
        if (this.f95198K != null) {
            C41764b.m168903h("onClickStartThumb");
            this.f95198K.mo156591A(this.f95193F, this.f95195H, this);
        }
        mo102265Y();
        mo81248u1();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: p1 */
    public void mo102286p1() {
        ViewGroup viewGroup = this.f95124X1;
        if (viewGroup != null) {
            if (viewGroup.getVisibility() == 0) {
                this.f95124X1.setVisibility(8);
                return;
            }
            mo81227M0();
            this.f95124X1.removeAllViews();
            if (this.f95296J2 == null) {
                this.f95296J2 = getDefaultClarityView();
            }
            m102529P2();
            this.f95124X1.addView(this.f95296J2);
            this.f95124X1.setVisibility(0);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: r1 */
    public void mo102287r1() {
        ViewGroup viewGroup;
        if (this.f95217u && (viewGroup = this.f95124X1) != null) {
            if (viewGroup.getVisibility() == 0) {
                this.f95124X1.setVisibility(8);
                return;
            }
            mo81227M0();
            this.f95124X1.removeAllViews();
            if (this.f95295I2 == null) {
                this.f95295I2 = getSpeedView();
            }
            this.f95124X1.addView(this.f95295I2);
            this.f95124X1.setVisibility(0);
        }
    }

    public void setClarityChangeListener(InterfaceC38008a clarityChangeListener) {
        this.f95304R2 = clarityChangeListener;
    }

    public void setClarityView(View clarityView) {
        this.f95296J2 = clarityView;
    }

    public void setDefaultClarity(String defaultClarity) {
        this.f95306T2.m163942m(defaultClarity);
    }

    public void setLanguageDataSource(LanguageListView.AbstractC25035b source) {
        this.f95310X2 = source;
    }

    public void setShareButtonClickListener(View.OnClickListener sharebuttonClickListener) {
        this.f95305S2 = sharebuttonClickListener;
        ImageView imageView = this.f95297K2;
        if (imageView != null) {
            imageView.setOnClickListener(sharebuttonClickListener);
        }
    }

    public void setSpeedData(List<SpeedItem> speedItems) {
        this.f95306T2.m163944o(speedItems);
    }

    public void setSpeedView(View speedView) {
        this.f95295I2 = speedView;
    }

    public void setUpperView(View upperView) {
        RelativeLayout relativeLayout = this.f95139d2;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.f95139d2.addView(upperView);
            this.f95139d2.setVisibility(0);
        }
    }

    public void setWifiDialogClickListener(InterfaceC40564b wifiDialogClickListener) {
        this.f95303Q2 = wifiDialogClickListener;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: t1 */
    public void mo102289t1() {
        if (!C41768f.m168940g(this.f95192E)) {
            if (m102307L()) {
                mo81239n();
                return;
            } else {
                mo102327n0();
                return;
            }
        }
        Context activityContext = getActivityContext();
        if (activityContext == null) {
            return;
        }
        if (activityContext instanceof Activity) {
            Activity activity = (Activity) activityContext;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        if (C33960f.m137137m(this.f95193F)) {
            if (this.f95193F.startsWith("https") || this.f95193F.startsWith("http")) {
                if (this.f95302P2 == null) {
                    DialogC8106g dialogC8106g = new DialogC8106g(getActivityContext());
                    this.f95302P2 = dialogC8106g;
                    dialogC8106g.m31017B(getResources().getString(C24946R.string.tips_not_wifi));
                    this.f95302P2.m31028M(getResources().getString(C24946R.string.tips_not_wifi_confirm), new DialogInterfaceOnClickListenerC24994a());
                    this.f95302P2.m31023H(getResources().getString(C24946R.string.tips_not_wifi_cancel), new DialogInterfaceOnClickListenerC24995b());
                }
                if (this.f95302P2.isShowing()) {
                    return;
                }
                this.f95302P2.show();
            }
        }
    }

    /* renamed from: v2 */
    public void m102532v2(ClarityItem clarityItem) {
        int i11 = this.f95203g;
        if (i11 == 2 || i11 == 5) {
            m102283n1(this.f95101E1, 0);
            m102291v0();
            mo81227M0();
            this.f95306T2.m163940k(clarityItem);
            TextView textView = this.f95105I1;
            if (textView != null) {
                textView.setText(this.f95306T2.m163930a());
            }
            C25003e c25003e = this.f95307U2;
            if (c25003e != null) {
                c25003e.mo102360y();
            }
            C25003e c25003eM102588i0 = C25003e.m102588i0(this.f95315c3);
            this.f95307U2 = c25003eM102588i0;
            c25003eM102588i0.m102550P(getContext().getApplicationContext());
            m102519F2(clarityItem.getUrl());
            VideoCache videoCacheM159353j = C39134c.m159353j(getContext(), getVideoSource(), this.f95193F, this.f95213q);
            this.f95214r = videoCacheM159353j;
            this.f95307U2.mo102351p(this.f95194G, this.f95199L, this.f95216t, this.f95212p, videoCacheM159353j, null);
            getVideoManager().mo102334A(this.f95203g);
            mo102247A0();
        }
        this.f95124X1.setVisibility(8);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: w0 */
    public void mo90116w0() {
        C41764b.m168903h("changeUiToCompleteShow");
        m102283n1(this.f95118U1, this.f95173v1 ? 0 : 8);
        m102283n1(this.f95120V1, this.f95174w1 ? 0 : 8);
        m102283n1(this.f95176y1, (this.f95168s1 || m102258R0()) ? 0 : 8);
        m102283n1(this.f95177z1, 4);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95101E1, 4);
        m102283n1(this.f95128Z1, 0);
        m102283n1(this.f95109M1, (this.f95215s && this.f95162p1) ? 0 : 8);
        m102282m1(this.f95104H1, false);
        m102282m1(this.f95105I1, false);
        m102282m1(this.f95308V2, false);
        m102283n1(this.f95137c2, 8);
        m102283n1(this.f95122W1, 8);
        m102283n1(this.f95124X1, 8);
        m102283n1(this.f95298L2, 0);
        m102531R2();
    }

    /* renamed from: w2 */
    public void mo81251w2() {
        C41764b.m168903h("changeUiToClear");
        m102283n1(this.f95118U1, 4);
        m102283n1(this.f95120V1, 4);
        m102283n1(this.f95101E1, 4);
        m102283n1(this.f95128Z1, 4);
        m102283n1(this.f95109M1, 8);
        m102283n1(this.f95137c2, 8);
        m102283n1(this.f95298L2, 8);
        m102283n1(this.f95176y1, 8);
        m102283n1(this.f95177z1, 8);
        m102283n1(this.f95096A1, 8);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: x0 */
    public void mo102293x0() {
        C41764b.m168903h("changeUiToError");
        m102283n1(this.f95118U1, this.f95173v1 ? 0 : 8);
        m102283n1(this.f95120V1, this.f95174w1 ? 0 : 8);
        m102283n1(this.f95176y1, (this.f95168s1 || m102258R0()) ? 0 : 8);
        m102283n1(this.f95096A1, 0);
        m102283n1(this.f95177z1, 0);
        m102283n1(this.f95101E1, 4);
        m102283n1(this.f95128Z1, 4);
        m102283n1(this.f95109M1, (this.f95215s && this.f95162p1) ? 0 : 8);
        m102283n1(this.f95137c2, 8);
        m102283n1(this.f95298L2, 8);
        m102531R2();
    }

    /* renamed from: x2 */
    public void mo90118x2() {
        C41764b.m168903h("changeUiToCompleteClear");
        m102283n1(this.f95118U1, 4);
        m102283n1(this.f95120V1, 4);
        m102283n1(this.f95176y1, (this.f95168s1 || m102258R0()) ? 0 : 8);
        m102283n1(this.f95177z1, 4);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95101E1, 4);
        m102283n1(this.f95128Z1, 0);
        m102283n1(this.f95109M1, (this.f95215s && this.f95162p1) ? 0 : 8);
        m102283n1(this.f95137c2, 8);
        m102531R2();
        m102530Q2();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: y0 */
    public void mo90120y0() {
        C41764b.m168903h("changeUiToNormal");
        m102283n1(this.f95118U1, this.f95173v1 ? 0 : 8);
        m102283n1(this.f95120V1, this.f95174w1 ? 0 : 8);
        m102283n1(this.f95176y1, (this.f95168s1 || m102258R0()) ? 0 : 8);
        m102283n1(this.f95177z1, 4);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95101E1, 4);
        m102283n1(this.f95128Z1, 0);
        m102283n1(this.f95109M1, (this.f95215s && this.f95162p1) ? 0 : 8);
        m102283n1(this.f95137c2, 8);
        m102283n1(this.f95298L2, 0);
        m102531R2();
    }

    /* renamed from: y2 */
    public void m102533y2() {
        C41764b.m168903h("changeUiToPauseClear");
        mo81251w2();
        m102331q0();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: z0 */
    public void mo81256z0() {
        C41764b.m168903h("changeUiToPauseShow");
        m102283n1(this.f95118U1, this.f95173v1 ? 0 : 8);
        m102283n1(this.f95120V1, this.f95174w1 ? 0 : 8);
        m102283n1(this.f95176y1, (this.f95168s1 || m102258R0()) ? 0 : 8);
        m102283n1(this.f95177z1, this.f95168s1 ? 0 : 8);
        m102283n1(this.f95096A1, this.f95168s1 ? 0 : 8);
        m102283n1(this.f95101E1, 4);
        m102283n1(this.f95128Z1, 4);
        m102283n1(this.f95109M1, (this.f95215s && this.f95162p1) ? 0 : 8);
        m102283n1(this.f95137c2, this.f95166r1 ? 0 : 8);
        m102283n1(this.f95122W1, 8);
        m102283n1(this.f95124X1, 8);
        m102283n1(this.f95298L2, 0);
        m102531R2();
        m102331q0();
    }

    /* renamed from: z2 */
    public void m102534z2() {
        C41764b.m168903h("changeUiToPlayingBufferingClear");
        m102283n1(this.f95118U1, 4);
        m102283n1(this.f95120V1, 4);
        m102283n1(this.f95176y1, 4);
        m102283n1(this.f95096A1, 4);
        m102283n1(this.f95177z1, 4);
        m102283n1(this.f95101E1, 0);
        m102283n1(this.f95128Z1, 4);
        m102283n1(this.f95109M1, 8);
        m102283n1(this.f95137c2, 8);
        m102531R2();
    }

    /* renamed from: c2 */
    public static /* synthetic */ void m102495c2(StandardVideoPlayer standardVideoPlayer, View view) {
        standardVideoPlayer.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        ViewGroup viewGroup = standardVideoPlayer.f95124X1;
        if (viewGroup == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (viewGroup.getVisibility() != 0) {
            standardVideoPlayer.m102517D2();
        } else {
            standardVideoPlayer.f95124X1.setVisibility(8);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        super.mo81224F(context);
        this.f95176y1.setVisibility(8);
        this.f95297K2 = (ImageView) findViewById(C24946R.id.ivShare);
        this.f95298L2 = findViewById(C24946R.id.right_button);
        this.f95299M2 = findViewById(C24946R.id.write_note);
        ImageView imageView = (ImageView) findViewById(C24946R.id.ivMore);
        this.f95300N2 = imageView;
        imageView.setVisibility(0);
        this.f95301O2 = (ImageView) findViewById(C24946R.id.ivReport);
        HashMap map = new HashMap();
        map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
        setMapHeadData(map);
        TextView textView = (TextView) findViewById(C24946R.id.tv_translate);
        this.f95308V2 = textView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: ut.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StandardVideoPlayer.m102495c2(this.f147966a, view);
                }
            });
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: G1 */
    public void mo102213G1(ABSBaseVideoPlayer from, ABSBaseVideoPlayer to2) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        SeekBar seekBar;
        SeekBar seekBar2;
        super.mo102213G1(from, to2);
        StandardVideoPlayer standardVideoPlayer = (StandardVideoPlayer) from;
        StandardVideoPlayer standardVideoPlayer2 = (StandardVideoPlayer) to2;
        standardVideoPlayer2.f95306T2 = standardVideoPlayer.f95306T2;
        SeekBar seekBar3 = standardVideoPlayer2.f95102F1;
        if (seekBar3 != null && (seekBar2 = standardVideoPlayer.f95102F1) != null) {
            seekBar3.setMax(seekBar2.getMax());
            standardVideoPlayer2.f95102F1.setProgress(standardVideoPlayer.f95102F1.getProgress());
            standardVideoPlayer2.f95102F1.setSecondaryProgress(standardVideoPlayer.f95102F1.getSecondaryProgress());
            standardVideoPlayer2.f95102F1.setEnabled(standardVideoPlayer.f95102F1.isEnabled());
        }
        SeekBar seekBar4 = standardVideoPlayer2.f95103G1;
        if (seekBar4 != null && (seekBar = standardVideoPlayer.f95103G1) != null) {
            seekBar4.setMax(seekBar.getMax());
            standardVideoPlayer2.f95103G1.setProgress(standardVideoPlayer.f95103G1.getProgress());
            standardVideoPlayer2.f95103G1.setSecondaryProgress(standardVideoPlayer.f95103G1.getSecondaryProgress());
            standardVideoPlayer2.f95103G1.setEnabled(standardVideoPlayer.f95103G1.isEnabled());
        }
        TextView textView5 = standardVideoPlayer2.f95111O1;
        if (textView5 != null && (textView4 = standardVideoPlayer.f95111O1) != null) {
            textView5.setText(textView4.getText());
        }
        TextView textView6 = standardVideoPlayer2.f95110N1;
        if (textView6 != null && (textView3 = standardVideoPlayer.f95110N1) != null) {
            textView6.setText(textView3.getText());
        }
        TextView textView7 = standardVideoPlayer2.f95114Q1;
        if (textView7 != null && (textView2 = standardVideoPlayer.f95114Q1) != null) {
            textView7.setText(textView2.getText());
        }
        TextView textView8 = standardVideoPlayer2.f95113P1;
        if (textView8 != null && (textView = standardVideoPlayer.f95113P1) != null) {
            textView8.setText(textView.getText());
        }
    }

    /* renamed from: H2 */
    public void m102521H2() {
        m102292v1();
        mo81248u1();
    }

    /* renamed from: J2 */
    public void m102523J2(final File file, final boolean high, final InterfaceC38018k videoShotSaveListener) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m170031n(file, high, videoShotSaveListener);
        }
    }

    /* renamed from: K2 */
    public final void m102524K2() {
        if (C24978a.m102440b().m102443d()) {
            VideoItem videoItemM163939j = this.f95306T2.m163939j();
            int duration = getDuration();
            int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
            if (getCurrentState() == 6) {
                currentPositionWhenPlaying = duration;
            }
            C24978a.m102440b().m102444e(getContext(), videoItemM163939j, currentPositionWhenPlaying, duration);
        }
    }

    /* renamed from: L2 */
    public final void m102525L2() {
        if (C24978a.m102440b().m102443d()) {
            int iM102442c = C24978a.m102440b().m102442c(getContext(), this.f95306T2.m163939j());
            if (iM102442c >= 0) {
                this.f95209m = iM102442c;
            }
        }
    }

    /* renamed from: O2 */
    public void m102528O2(InterfaceC38017j videoShotListener, boolean high) {
        if (getCurrentPlayer().getRenderProxy() != null) {
            getCurrentPlayer().getRenderProxy().m170036s(videoShotListener, high);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: Y1 */
    public void mo102232Y1(View oldF, ViewGroup vp2, ABSVideoPlayer gsyVideoPlayer) {
        super.mo102232Y1(oldF, vp2, gsyVideoPlayer);
        if (gsyVideoPlayer != null) {
            TextView textView = this.f95105I1;
            if (textView != null) {
                textView.setText(this.f95306T2.m163930a());
            }
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: a */
    public void mo81229a() {
        super.mo81229a();
        m102524K2();
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: b2 */
    public ABSBaseVideoPlayer mo81230b2(Context context, boolean actionBar, boolean statusBar) throws NoSuchMethodException, SecurityException {
        ABSBaseVideoPlayer aBSBaseVideoPlayerMo81230b2 = super.mo81230b2(context, actionBar, statusBar);
        if (aBSBaseVideoPlayerMo81230b2 != null) {
            StandardVideoPlayer standardVideoPlayer = (StandardVideoPlayer) aBSBaseVideoPlayerMo81230b2;
            standardVideoPlayer.setLockClickListener(this.f95151j2);
            standardVideoPlayer.setShotScreenButtonListener(this.f95161o2);
            standardVideoPlayer.setNeedLockFull(m102256P0());
            standardVideoPlayer.f95104H1.setVisibility(this.f95104H1.getVisibility());
            TextView textView = standardVideoPlayer.f95105I1;
            if (textView != null) {
                textView.setText(this.f95306T2.m163930a());
                standardVideoPlayer.f95105I1.setEnabled(this.f95105I1.isEnabled());
            }
            standardVideoPlayer.f95297K2.setVisibility(this.f95297K2.getVisibility());
            standardVideoPlayer.f95297K2.setOnClickListener(this.f95305S2);
        }
        return aBSBaseVideoPlayerMo81230b2;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: c1 */
    public void mo102270c1() {
        m102524K2();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: d */
    public void mo81231d() {
        super.mo81231d();
        m102524K2();
        m102518E2();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: h */
    public void mo81232h(boolean forceRelease) {
        super.mo81232h(forceRelease);
        m102518E2();
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    public void onPrepared() {
        m102525L2();
        super.onPrepared();
    }

    public void setSavePlayRecord(boolean savePlayRecord) {
        C24978a.m102440b().m102445f(savePlayRecord);
    }

    public StandardVideoPlayer(Context context) {
        super(context);
        this.f95311Y2 = "StandardVideoPlayer";
        this.f95315c3 = new C24998e();
        this.f95306T2 = new C40353d();
    }

    public StandardVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95311Y2 = "StandardVideoPlayer";
        this.f95315c3 = new C24998e();
        this.f95306T2 = new C40353d();
    }
}
