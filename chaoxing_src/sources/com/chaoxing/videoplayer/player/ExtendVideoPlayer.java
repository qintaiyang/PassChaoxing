package com.chaoxing.videoplayer.player;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;
import com.chaoxing.videoplayer.base.ABSVideoPlayer;
import com.chaoxing.videoplayer.danmu.C24975b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import master.flame.danmaku.p765ui.widget.DanmakuView;
import st.InterfaceC40091a;
import yt.C41763a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ExtendVideoPlayer extends StandardVideoPlayer {

    /* renamed from: d3 */
    public ImageView f95275d3;

    /* renamed from: e3 */
    public ImageView f95276e3;

    /* renamed from: f3 */
    public ImageView f95277f3;

    /* renamed from: g3 */
    public TextView f95278g3;

    /* renamed from: h3 */
    public TextView f95279h3;

    /* renamed from: i3 */
    public DanmakuView f95280i3;

    /* renamed from: j3 */
    public InterfaceC40091a f95281j3;

    /* renamed from: k3 */
    public C24975b f95282k3;

    /* renamed from: l3 */
    public boolean f95283l3;

    /* renamed from: m3 */
    public boolean f95284m3;

    /* renamed from: n3 */
    public boolean f95285n3;

    public ExtendVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
        this.f95283l3 = true;
        this.f95284m3 = true;
        this.f95285n3 = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.player.ExtendVideoPlayer$b */
    public class ViewOnClickListenerC24991b implements View.OnClickListener {
        public ViewOnClickListenerC24991b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ExtendVideoPlayer extendVideoPlayer = ExtendVideoPlayer.this;
            if (v11 != extendVideoPlayer.f95275d3 && v11 != extendVideoPlayer.f95276e3) {
                if (v11 != extendVideoPlayer.f95278g3 && v11 != extendVideoPlayer.f95279h3) {
                    ImageView imageView = extendVideoPlayer.f95277f3;
                } else {
                    InterfaceC40091a interfaceC40091a = extendVideoPlayer.f95281j3;
                    if (interfaceC40091a != null) {
                        interfaceC40091a.mo80647b();
                    }
                }
            } else {
                extendVideoPlayer.m102484V2();
                ExtendVideoPlayer extendVideoPlayer2 = ExtendVideoPlayer.this;
                InterfaceC40091a interfaceC40091a2 = extendVideoPlayer2.f95281j3;
                if (interfaceC40091a2 != null) {
                    interfaceC40091a2.mo80646a(extendVideoPlayer2.f95285n3);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: W2 */
    private void m102480W2() {
        if (!this.f95285n3) {
            ImageView imageView = this.f95275d3;
            if (imageView != null) {
                imageView.setImageResource(C24946R.drawable.video_danmu_close);
            }
            ImageView imageView2 = this.f95276e3;
            if (imageView2 != null) {
                imageView2.setImageResource(C24946R.drawable.video_danmu_close);
            }
            m102283n1(this.f95278g3, 8);
            m102283n1(this.f95279h3, 8);
            this.f95282k3.m102411i();
            return;
        }
        ImageView imageView3 = this.f95275d3;
        if (imageView3 != null) {
            imageView3.setImageResource(C24946R.drawable.video_danmu_open);
        }
        ImageView imageView4 = this.f95276e3;
        if (imageView4 != null) {
            imageView4.setImageResource(C24946R.drawable.video_danmu_open);
        }
        if (this.f95283l3 && m102258R0()) {
            m102283n1(this.f95278g3, 0);
            m102283n1(this.f95279h3, 8);
        } else {
            m102283n1(this.f95278g3, 8);
            m102283n1(this.f95279h3, 0);
        }
        this.f95282k3.m102420r();
    }

    /* renamed from: S2 */
    public void m102481S2(boolean isOpen) {
        if (this.f95283l3 || this.f95284m3) {
            this.f95285n3 = isOpen;
            m102480W2();
        }
    }

    /* renamed from: T2 */
    public void m102482T2(boolean isVerticalShow, boolean isFullShow) {
        this.f95283l3 = isVerticalShow;
        this.f95284m3 = isFullShow;
        if (this.f95280i3 == null || this.f95275d3 == null || this.f95276e3 == null || this.f95278g3 == null || this.f95279h3 == null) {
            return;
        }
        m102485X2();
    }

    /* renamed from: U2 */
    public final void m102483U2() {
        this.f95275d3 = (ImageView) findViewById(C24946R.id.ivDanmu);
        this.f95276e3 = (ImageView) findViewById(C24946R.id.ivDanmuLand);
        this.f95277f3 = (ImageView) findViewById(C24946R.id.ivDanmuSetting);
        this.f95278g3 = (TextView) findViewById(C24946R.id.danmu_write);
        this.f95279h3 = (TextView) findViewById(C24946R.id.land_danmu_write);
        this.f95300N2.setVisibility(8);
        this.f95280i3 = (DanmakuView) findViewById(C24946R.id.danmu);
        ImageView imageView = this.f95275d3;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC24991b());
        }
        ImageView imageView2 = this.f95276e3;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC24991b());
        }
        ImageView imageView3 = this.f95277f3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new ViewOnClickListenerC24991b());
        }
        TextView textView = this.f95278g3;
        if (textView != null) {
            textView.setOnClickListener(new ViewOnClickListenerC24991b());
        }
        TextView textView2 = this.f95279h3;
        if (textView2 != null) {
            textView2.setOnClickListener(new ViewOnClickListenerC24991b());
        }
        C24975b c24975bM102405e = C24975b.m102405e();
        this.f95282k3 = c24975bM102405e;
        c24975bM102405e.m102419q(this.f95280i3);
        m102482T2(true, true);
    }

    /* renamed from: V2 */
    public void m102484V2() {
        boolean z11 = this.f95285n3;
        this.f95285n3 = !z11;
        if (z11) {
            ImageView imageView = this.f95275d3;
            if (imageView != null) {
                imageView.setImageResource(C24946R.drawable.video_danmu_close);
            }
            ImageView imageView2 = this.f95276e3;
            if (imageView2 != null) {
                imageView2.setImageResource(C24946R.drawable.video_danmu_close);
            }
            TextView textView = this.f95278g3;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f95279h3;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView3 = this.f95275d3;
        if (imageView3 != null) {
            imageView3.setImageResource(C24946R.drawable.video_danmu_open);
        }
        ImageView imageView4 = this.f95276e3;
        if (imageView4 != null) {
            imageView4.setImageResource(C24946R.drawable.video_danmu_open);
        }
        TextView textView3 = this.f95278g3;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.f95279h3;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomLandViewId() {
        return C24946R.layout.view_video_land_extend_bottom;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomPortViewId() {
        return C24946R.layout.view_video_extend_port_bottom;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getControlContainerId() {
        return C24946R.layout.view_video_extend_control;
    }

    public C24975b getDanmuManager() {
        return this.f95282k3;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getTopViewId() {
        return C24946R.layout.view_video_extend_top;
    }

    public void setDanmuListener(InterfaceC40091a danmuListener) {
        this.f95281j3 = danmuListener;
    }

    @Override // com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: C1 */
    public void mo90099C1(boolean isPort) {
        super.mo90099C1(isPort);
        m102485X2();
        m102480W2();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        super.mo81224F(context);
        m102483U2();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: G0 */
    public void mo81226G0() {
        super.mo81226G0();
        int i11 = this.f95203g;
        if (i11 == 2) {
            this.f95282k3.m102416n();
        } else if (i11 == 5) {
            this.f95282k3.m102413k();
        }
    }

    /* renamed from: X2 */
    public void m102485X2() {
        boolean zM168881g = C41763a.m168881g((Activity) getActivityContext());
        if (this.f95283l3 && !zM168881g) {
            ImageView imageView = this.f95275d3;
            if (imageView != null) {
                imageView.setImageResource(C24946R.drawable.video_danmu_close);
            }
            m102283n1(this.f95275d3, 0);
            m102283n1(this.f95276e3, 8);
            return;
        }
        if (this.f95284m3 && zM168881g) {
            m102283n1(this.f95276e3, 0);
            ImageView imageView2 = this.f95276e3;
            if (imageView2 != null) {
                imageView2.setImageResource(C24946R.drawable.video_danmu_close);
            }
            m102283n1(this.f95275d3, 8);
            return;
        }
        m102283n1(this.f95275d3, 8);
        m102283n1(this.f95276e3, 8);
        m102283n1(this.f95278g3, 8);
        m102283n1(this.f95279h3, 8);
        m102283n1(this.f95280i3, 8);
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: Y1 */
    public void mo102232Y1(View oldF, ViewGroup vp2, ABSVideoPlayer gsyVideoPlayer) {
        int i11;
        super.mo102232Y1(oldF, vp2, gsyVideoPlayer);
        if (gsyVideoPlayer != null) {
            ExtendVideoPlayer extendVideoPlayer = (ExtendVideoPlayer) gsyVideoPlayer;
            ImageView imageView = this.f95275d3;
            if (this.f95283l3) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            m102283n1(imageView, i11);
            m102283n1(this.f95276e3, 8);
            if (this.f95283l3) {
                getDanmuManager().m102419q(this.f95280i3);
                getDanmuManager().m102417o(getCurrentPositionWhenPlaying());
                m102481S2(extendVideoPlayer.f95285n3);
            }
            if (extendVideoPlayer.f95284m3) {
                extendVideoPlayer.f95282k3.m102415m();
            }
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: a */
    public void mo81229a() {
        super.mo81229a();
        this.f95282k3.m102413k();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: b2 */
    public ABSBaseVideoPlayer mo81230b2(Context context, boolean actionBar, boolean statusBar) {
        int i11;
        ExtendVideoPlayer extendVideoPlayer = (ExtendVideoPlayer) super.mo81230b2(context, actionBar, statusBar);
        if (extendVideoPlayer != null) {
            ImageView imageView = extendVideoPlayer.f95276e3;
            if (this.f95284m3) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            m102283n1(imageView, i11);
            m102283n1(extendVideoPlayer.f95275d3, 8);
            if (this.f95284m3) {
                extendVideoPlayer.getDanmuManager().m102419q(extendVideoPlayer.f95280i3);
                extendVideoPlayer.m102482T2(this.f95283l3, this.f95284m3);
                extendVideoPlayer.setDanmuListener(this.f95281j3);
                extendVideoPlayer.f95282k3.m102412j(getContext(), this.f95282k3.m102410h());
                int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
                if (extendVideoPlayer.f95282k3.m102410h() != null) {
                    extendVideoPlayer.f95282k3.m102410h().m102388g(currentPositionWhenPlaying);
                }
                extendVideoPlayer.f95282k3.m102417o(currentPositionWhenPlaying);
                extendVideoPlayer.m102481S2(this.f95285n3);
            }
        }
        return extendVideoPlayer;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: d */
    public void mo81231d() {
        super.mo81231d();
        this.f95282k3.m102413k();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: h */
    public void mo81232h(boolean forceRelease) {
        super.mo81232h(forceRelease);
        this.f95282k3.m102413k();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: i */
    public void mo81234i() {
        super.mo81234i();
        int progress = this.f95102F1.getProgress();
        if (this.f95217u) {
            this.f95282k3.m102417o(progress);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: n */
    public void mo81239n() {
        super.mo81239n();
        this.f95282k3.m102416n();
    }

    public ExtendVideoPlayer(Context context) {
        super(context);
        this.f95283l3 = true;
        this.f95284m3 = true;
        this.f95285n3 = false;
    }

    public ExtendVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95283l3 = true;
        this.f95284m3 = true;
        this.f95285n3 = false;
    }
}
