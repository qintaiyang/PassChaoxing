package com.chaoxing.mobile.study.home.mainpage2.videodetail.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoDecorateView;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.widget.VideoSpeedView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.player.AttachmentVideoPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import p791nt.InterfaceC38017j;
import tt.C40351b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoPlayer extends AttachmentVideoPlayer implements ZhiVideoDecorateView.InterfaceC22547c {

    /* renamed from: A3 */
    public final VideoSettingDialog.InterfaceC22543a f83219A3;

    /* renamed from: B3 */
    public boolean f83220B3;

    /* renamed from: C3 */
    public final Runnable f83221C3;

    /* renamed from: t3 */
    public ZhiVideoDecorateView f83222t3;

    /* renamed from: u3 */
    public VideoSpeedView f83223u3;

    /* renamed from: v3 */
    public float f83224v3;

    /* renamed from: w3 */
    public VideoItem f83225w3;

    /* renamed from: x3 */
    public VideoSettingDialog f83226x3;

    /* renamed from: y3 */
    public InterfaceC22551a f83227y3;

    /* renamed from: z3 */
    public final View.OnClickListener f83228z3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoPlayer$a */
    public class C22548a implements VideoSettingDialog.InterfaceC22543a {
        public C22548a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog.InterfaceC22543a
        /* renamed from: a */
        public void mo90068a() {
            ZhiVideoPlayer.this.m90109p3();
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog.InterfaceC22543a
        /* renamed from: b */
        public void mo90069b(SpeedItem speedItem) {
            if (speedItem != null) {
                ZhiVideoPlayer.this.m102322f0(speedItem.getSpeed(), true);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoSettingDialog.InterfaceC22543a
        /* renamed from: c */
        public void mo90070c(ClarityItem clarityItem) {
            if (clarityItem != null) {
                ZhiVideoPlayer.this.m102532v2(clarityItem);
            }
        }
    }

    public ZhiVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
        this.f83224v3 = 1.0f;
        this.f83228z3 = new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZhiVideoPlayer.m90093f3(this.f83246a, view);
            }
        };
        this.f83219A3 = new C22548a();
        this.f83221C3 = new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f83247a.m90119x3();
            }
        };
        m90106l3(fullFlag.booleanValue());
        m90095m3();
    }

    /* renamed from: A3 */
    public void m90096A3() {
        this.f83220B3 = false;
        removeCallbacks(this.f83221C3);
        ZhiVideoDecorateView zhiVideoDecorateView = this.f83222t3;
        if (zhiVideoDecorateView != null) {
            zhiVideoDecorateView.m90088k();
        }
    }

    /* renamed from: y3 */
    public void m90122y3(int countdown) {
        this.f83220B3 = false;
        if (this.f83222t3 == null || this.f83227y3 == null) {
            return;
        }
        m90105k3();
        VideoItem videoItemMo90016r1 = this.f83227y3.mo90016r1();
        ZhiVideoDecorateView zhiVideoDecorateView = this.f83222t3;
        if (countdown <= 0) {
            countdown = 8;
        }
        zhiVideoDecorateView.m90087j(videoItemMo90016r1, countdown);
        setCenterControlVisibility(false);
        setTopbarVisibility(false);
        setBottombarVisibility(false);
        setDecorateViewVisibility(true);
    }

    /* renamed from: e3 */
    public static /* synthetic */ void m90092e3(ZhiVideoPlayer zhiVideoPlayer, Bitmap bitmap) {
        InterfaceC22551a interfaceC22551a = zhiVideoPlayer.f83227y3;
        if (interfaceC22551a != null) {
            interfaceC22551a.mo89994F3(bitmap);
        }
    }

    /* renamed from: m3 */
    private void m90095m3() {
        ImageView imageView = this.f95300N2;
        if (imageView != null) {
            imageView.setOnClickListener(this.f83228z3);
        }
        ImageView imageView2 = this.f95297K2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.f83228z3);
        }
        ImageView imageView3 = this.f95301O2;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this.f83228z3);
        }
        if (getWriteNoteButton() != null) {
            getWriteNoteButton().setOnClickListener(this.f83228z3);
        }
        View view = this.f95137c2;
        if (view != null) {
            view.setOnClickListener(this.f83228z3);
        }
        ImageView imageView4 = this.f95270q3;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this.f83228z3);
        }
        ImageView imageView5 = this.f95271r3;
        if (imageView5 != null) {
            imageView5.setOnClickListener(this.f83228z3);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: A1 */
    public void mo81216A1() {
        if (this.f95215s && m90107n3()) {
            m90104j3();
        } else {
            super.mo81216A1();
        }
    }

    /* renamed from: B3 */
    public final void m90097B3() {
        InterfaceC22551a interfaceC22551a = this.f83227y3;
        if (interfaceC22551a != null) {
            interfaceC22551a.mo90014h3(this.f83225w3);
        }
    }

    /* renamed from: d3 */
    public final void m90100d3() {
        if (this.f83226x3 == null) {
            this.f83226x3 = new VideoSettingDialog(getContext(), C24946R.style.settingDialog);
        }
        com.chaoxing.videoplayer.model.VideoItem videoItemM163939j = getVideoSource().m163939j();
        this.f83226x3.m90056h((videoItemM163939j == null || videoItemM163939j.getAddress() == null || videoItemM163939j.getAddress().getCarityList() == null) ? new ArrayList<>() : videoItemM163939j.getAddress().getCarityList(), getVideoSource().m163931b());
        this.f83226x3.m90057i(this.f83219A3);
        if (this.f83226x3.isShowing()) {
            return;
        }
        this.f83226x3.show();
    }

    /* renamed from: h3 */
    public void m90102h3(boolean isPort) {
        if (this.f95078F2 == null || this.f83225w3 == null || isPort == m102224R1()) {
            return;
        }
        this.f95078F2.m168963n();
    }

    /* renamed from: i3 */
    public final void m90103i3() {
        InterfaceC22551a interfaceC22551a = this.f83227y3;
        if (interfaceC22551a != null) {
            interfaceC22551a.mo90003P3(this.f83225w3);
        }
    }

    /* renamed from: j3 */
    public void m90104j3() {
        ViewGroup viewGroup = this.f95122W1;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            this.f95122W1.removeAllViews();
            this.f95122W1.setVisibility(8);
            this.f95122W1.setBackgroundColor(Color.parseColor("#E61F1F1F"));
            setSpeed(this.f83224v3);
        }
        ViewGroup viewGroup2 = this.f95124X1;
        if (viewGroup2 == null || viewGroup2.getVisibility() != 0) {
            return;
        }
        this.f95124X1.removeAllViews();
        this.f95124X1.setVisibility(8);
        this.f95124X1.setBackgroundColor(Color.parseColor("#E61F1F1F"));
        setSpeed(this.f83224v3);
    }

    /* renamed from: k3 */
    public final void m90105k3() {
        ImageView imageView = this.f95109M1;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.f95137c2;
        if (view != null) {
            view.setVisibility(8);
        }
        if (getWriteNoteButton() != null) {
            getWriteNoteButton().setVisibility(8);
        }
    }

    /* renamed from: l3 */
    public final void m90106l3(boolean isFullScreen) {
        new C40351b().m163866J(true).m163909p(false).m163915v(true).m163912s(true).m163916w(false).m163864H(false).m163877U(true).m163871O(false).m163893f(true).m163858B(false).m163872P(true).m163868L(true).m163873Q(!isFullScreen).m163874R(true).m163860D(false).m163869M(isFullScreen).m163875S(isFullScreen).m163864H(isFullScreen).m163876T(isFullScreen).m163911r(null).m163883a(this, CacheConfig.noCache());
        m90111r3();
        if (getSelfLayout() != null) {
            ZhiVideoDecorateView zhiVideoDecorateView = new ZhiVideoDecorateView(getContext());
            this.f83222t3 = zhiVideoDecorateView;
            zhiVideoDecorateView.setDecorateViewCallback(this);
            getSelfLayout().addView(this.f83222t3, new ViewGroup.LayoutParams(-1, -1));
            getSelfLayout().setVisibility(0);
        }
    }

    /* renamed from: n3 */
    public final boolean m90107n3() {
        VideoSpeedView videoSpeedView = this.f83223u3;
        if (videoSpeedView == null || videoSpeedView.getVisibility() != 0) {
            return false;
        }
        ViewGroup viewGroup = this.f95122W1;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            return true;
        }
        ViewGroup viewGroup2 = this.f95124X1;
        return viewGroup2 != null && viewGroup2.getVisibility() == 0;
    }

    /* renamed from: p3 */
    public final void m90109p3() {
        InterfaceC22551a interfaceC22551a = this.f83227y3;
        if (interfaceC22551a != null) {
            interfaceC22551a.mo89997I0(this.f83225w3);
        }
    }

    /* renamed from: q3 */
    public void m90110q3(ZhiVideoPlayer oldPlayer) {
        if (oldPlayer != null) {
            if (oldPlayer.getCurrentState() == 6) {
                mo90116w0();
            }
            if (oldPlayer.f83220B3) {
                oldPlayer.m90096A3();
                m90123z3();
                return;
            }
            ZhiVideoDecorateView zhiVideoDecorateView = oldPlayer.f83222t3;
            if (zhiVideoDecorateView != null) {
                int i11 = zhiVideoDecorateView.f83213d;
                if (i11 == 1) {
                    m90114u3();
                    return;
                }
                if (i11 == 2) {
                    m90122y3(zhiVideoDecorateView.getNextPreviewCountdownTime());
                } else if (i11 == 3) {
                    m90117w3();
                } else if (i11 == 4) {
                    m90115v3();
                }
            }
        }
    }

    /* renamed from: r3 */
    public final void m90111r3() {
        if (this.f95297K2 != null) {
            ViewGroup.LayoutParams layoutParams = getShareButton().getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = 16;
                layoutParams2.rightMargin = (int) C6514d.m23592a(getContext(), 14.0f);
                this.f95297K2.setLayoutParams(layoutParams2);
            }
        }
        if (this.f95301O2 != null) {
            ViewGroup.LayoutParams layoutParams3 = getShareButton().getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.gravity = 16;
                layoutParams4.rightMargin = (int) C6514d.m23592a(getContext(), 9.0f);
                this.f95301O2.setLayoutParams(layoutParams4);
            }
        }
        if (getWriteNoteButton() != null) {
            ViewGroup.LayoutParams layoutParams5 = getWriteNoteButton().getLayoutParams();
            if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
                marginLayoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 8.0f);
                getWriteNoteButton().setLayoutParams(marginLayoutParams);
            }
        }
        if (this.f95137c2 != null) {
            ViewGroup.LayoutParams layoutParams6 = getShotScreenButton().getLayoutParams();
            if (layoutParams6 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
                marginLayoutParams2.rightMargin = (int) C6514d.m23592a(getContext(), 8.0f);
                this.f95137c2.setLayoutParams(marginLayoutParams2);
            }
        }
    }

    /* renamed from: s3 */
    public final void m90112s3() {
        m102527N2(new InterfaceC38017j() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.h
            @Override // p791nt.InterfaceC38017j
            /* renamed from: a */
            public final void mo69072a(Bitmap bitmap) {
                ZhiVideoPlayer.m90092e3(this.f83248a, bitmap);
            }
        });
    }

    public void setDecorateViewVisibility(boolean show) {
        ZhiVideoDecorateView zhiVideoDecorateView = this.f83222t3;
        if (zhiVideoDecorateView != null) {
            zhiVideoDecorateView.setVisibility(show ? 0 : 8);
        }
    }

    public void setPlayerEventCallback(InterfaceC22551a callback) {
        this.f83227y3 = callback;
    }

    public void setVideoInfo(VideoItem videoItem) {
        this.f83225w3 = videoItem;
        setCenterControlVisibility(false);
        m90114u3();
        if (C33960f.m137135k(getContext())) {
            m90117w3();
        }
    }

    /* renamed from: u3 */
    public void m90114u3() {
        if (this.f83222t3 != null) {
            m90105k3();
            this.f83222t3.m90084g(this.f83225w3);
            setDecorateViewVisibility(true);
        }
    }

    /* renamed from: v3 */
    public void m90115v3() {
        if (this.f83222t3 != null) {
            m90105k3();
            this.f83222t3.m90085h();
            setCenterControlVisibility(false);
            setTopbarVisibility(true);
            setBottombarVisibility(false);
            setDecorateViewVisibility(true);
        }
    }

    /* renamed from: w3 */
    public void m90117w3() {
        if (this.f83222t3 == null || this.f83225w3 == null) {
            return;
        }
        m90105k3();
        this.f83222t3.m90086i(this.f83225w3.getAttVideoInfo().getFileLength());
        setCenterControlVisibility(false);
        setTopbarVisibility(true);
        setBottombarVisibility(false);
        setDecorateViewVisibility(true);
    }

    /* renamed from: x3 */
    public void m90119x3() {
        m90122y3(8);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: y1 */
    public void mo90121y1(float deltaX, float deltaY, float y11) {
        if (this.f95215s && m90107n3()) {
            return;
        }
        super.mo90121y1(deltaX, deltaY, y11);
    }

    /* renamed from: z3 */
    public void m90123z3() {
        if (this.f83222t3 != null) {
            this.f83220B3 = true;
            postDelayed(this.f83221C3, 3000L);
        }
    }

    /* renamed from: f3 */
    public static /* synthetic */ void m90093f3(ZhiVideoPlayer zhiVideoPlayer, View view) {
        zhiVideoPlayer.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == zhiVideoPlayer.f95300N2) {
            zhiVideoPlayer.m90100d3();
        } else if (view == zhiVideoPlayer.f95297K2) {
            zhiVideoPlayer.m90103i3();
        } else if (view == zhiVideoPlayer.f95301O2) {
            zhiVideoPlayer.m90109p3();
        } else if (view == zhiVideoPlayer.getWriteNoteButton()) {
            zhiVideoPlayer.m90097B3();
        } else if (view == zhiVideoPlayer.f95137c2) {
            zhiVideoPlayer.m90112s3();
        } else if (view == zhiVideoPlayer.f95270q3) {
            zhiVideoPlayer.m90108o3();
        } else if (view == zhiVideoPlayer.f95271r3) {
            zhiVideoPlayer.mo90089e0();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: B0 */
    public void mo81218B0() {
        super.mo81218B0();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: C0 */
    public void mo90098C0() {
        super.mo90098C0();
        View view = this.f95176y1;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageResource(C24946R.drawable.video_play_start);
        }
        ImageView imageView = this.f95270q3;
        int i11 = 8;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.f95271r3;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (getWriteNoteButton() != null) {
            View writeNoteButton = getWriteNoteButton();
            if (this.f95215s) {
                i11 = 0;
            }
            writeNoteButton.setVisibility(i11);
        }
        TextView textView = this.f95105I1;
        if (textView != null) {
            textView.setEnabled(true);
        }
        setCenterControlVisibility(true);
        setTopbarVisibility(true);
        setBottombarVisibility(true);
        setDecorateViewVisibility(false);
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: C1 */
    public void mo90099C1(boolean isPort) {
        super.mo90099C1(isPort);
        ZhiVideoDecorateView zhiVideoDecorateView = this.f83222t3;
        if (zhiVideoDecorateView != null) {
            zhiVideoDecorateView.m90080c(isPort);
        }
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: G0 */
    public void mo81226G0() {
        m90096A3();
        super.mo81226G0();
    }

    @Override // com.chaoxing.videoplayer.player.AttachmentVideoPlayer, com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: b2 */
    public ABSBaseVideoPlayer mo81230b2(Context context, boolean actionBar, boolean statusBar) {
        ZhiVideoPlayer zhiVideoPlayer = (ZhiVideoPlayer) super.mo81230b2(context, actionBar, statusBar);
        if (zhiVideoPlayer != null) {
            zhiVideoPlayer.f83225w3 = this.f83225w3;
            ImageView imageView = zhiVideoPlayer.f95297K2;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (zhiVideoPlayer.getWriteNoteButton() != null) {
                zhiVideoPlayer.getWriteNoteButton().setVisibility(0);
            }
            TextView textView = zhiVideoPlayer.f95105I1;
            if (textView != null) {
                textView.setEnabled(true);
                zhiVideoPlayer.f95105I1.setVisibility(0);
            }
            TextView textView2 = zhiVideoPlayer.f95104H1;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            zhiVideoPlayer.f95131a2.setVisibility(8);
            zhiVideoPlayer.f95134b2.setVisibility(0);
        }
        return zhiVideoPlayer;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoDecorateView.InterfaceC22547c
    /* renamed from: e0 */
    public void mo90089e0() {
        m90096A3();
        InterfaceC22551a interfaceC22551a = this.f83227y3;
        if (interfaceC22551a != null) {
            interfaceC22551a.mo90012e0();
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, p791nt.InterfaceC38009b
    /* renamed from: f */
    public void mo90101f() {
        super.mo90101f();
        View view = this.f95134b2;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f95131a2;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        setBottombarVisibility(true);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoDecorateView.InterfaceC22547c
    /* renamed from: g0 */
    public void mo90090g0() {
        m90096A3();
        m102248D0();
        InterfaceC22551a interfaceC22551a = this.f83227y3;
        if (interfaceC22551a != null) {
            interfaceC22551a.mo90013g0();
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoDecorateView.InterfaceC22547c
    /* renamed from: m */
    public void mo90091m() {
        mo90116w0();
    }

    /* renamed from: o3 */
    public final void m90108o3() {
        m90096A3();
        InterfaceC22551a interfaceC22551a = this.f83227y3;
        if (interfaceC22551a != null) {
            interfaceC22551a.mo90006U3();
        }
    }

    /* renamed from: t3 */
    public void m90113t3(boolean isLeft) {
        mo81227M0();
        mo102250I0();
        if (isLeft) {
            if (this.f95122W1 != null) {
                VideoSpeedView videoSpeedView = new VideoSpeedView(getContext());
                this.f83223u3 = videoSpeedView;
                videoSpeedView.setDirection(VideoSpeedView.Direction.RIGHT);
                this.f95122W1.removeAllViews();
                this.f95122W1.addView(this.f83223u3);
                this.f95122W1.setBackgroundColor(0);
                this.f95122W1.setVisibility(0);
                this.f83224v3 = getSpeed();
                setSpeed(3.0f);
                return;
            }
            return;
        }
        if (this.f95124X1 != null) {
            VideoSpeedView videoSpeedView2 = new VideoSpeedView(getContext());
            this.f83223u3 = videoSpeedView2;
            videoSpeedView2.setDirection(VideoSpeedView.Direction.LEFT);
            this.f95124X1.removeAllViews();
            this.f95124X1.addView(this.f83223u3);
            this.f95124X1.setBackgroundColor(0);
            this.f95124X1.setVisibility(0);
            this.f83224v3 = getSpeed();
            setSpeed(3.0f);
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: w0 */
    public void mo90116w0() {
        super.mo90116w0();
        View view = this.f95176y1;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageResource(C24946R.drawable.video_center_refresh);
        }
        View view2 = this.f95176y1;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ImageView imageView = this.f95270q3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f95271r3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        setTopbarVisibility(true);
        setBottombarVisibility(true);
        setCenterControlVisibility(true);
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer
    /* renamed from: x2 */
    public void mo90118x2() {
        ImageView imageView;
        super.mo90118x2();
        if ((this.f95176y1 instanceof ImageView) && (imageView = this.f95270q3) != null && imageView.getVisibility() == 0) {
            ((ImageView) this.f95176y1).setImageResource(C24946R.drawable.video_center_refresh);
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: y0 */
    public void mo90120y0() {
        super.mo90120y0();
    }

    public ZhiVideoPlayer(Context context) {
        super(context);
        this.f83224v3 = 1.0f;
        this.f83228z3 = new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZhiVideoPlayer.m90093f3(this.f83246a, view);
            }
        };
        this.f83219A3 = new C22548a();
        this.f83221C3 = new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f83247a.m90119x3();
            }
        };
        m90106l3(false);
        m90095m3();
    }

    public ZhiVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f83224v3 = 1.0f;
        this.f83228z3 = new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZhiVideoPlayer.m90093f3(this.f83246a, view);
            }
        };
        this.f83219A3 = new C22548a();
        this.f83221C3 = new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f83247a.m90119x3();
            }
        };
        m90106l3(false);
        m90095m3();
    }
}
