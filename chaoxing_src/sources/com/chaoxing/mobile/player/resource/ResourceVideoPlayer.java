package com.chaoxing.mobile.player.resource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.player.ExtendVideoPlayer;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceVideoPlayer extends ExtendVideoPlayer {

    /* renamed from: o3 */
    public TextView f75939o3;

    /* renamed from: p3 */
    public ImageView f75940p3;

    /* renamed from: q3 */
    public View f75941q3;

    /* renamed from: r3 */
    public InterfaceC20670c f75942r3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourceVideoPlayer$c */
    public interface InterfaceC20670c {
        /* renamed from: a */
        boolean mo81754a();

        /* renamed from: b */
        boolean mo81755b();
    }

    public ResourceVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.resource.ResourceVideoPlayer$b */
    public class ViewOnClickListenerC20669b implements View.OnClickListener {
        public ViewOnClickListenerC20669b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == ResourceVideoPlayer.this.f75939o3) {
                ResourceVideoPlayer.this.m81761d3();
            } else if (v11 == ResourceVideoPlayer.this.f75940p3) {
                ResourceVideoPlayer.this.m81760c3();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ResourceVideoPlayer(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c3 */
    public boolean m81760c3() {
        InterfaceC20670c interfaceC20670c = this.f75942r3;
        if (interfaceC20670c == null) {
            return false;
        }
        return interfaceC20670c.mo81755b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d3 */
    public void m81761d3() {
        if (this.f75941q3 == null || this.f95124X1 == null) {
            return;
        }
        mo81227M0();
        this.f95124X1.removeAllViews();
        this.f95124X1.addView(this.f75941q3);
        this.f95124X1.setVisibility(0);
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomLandViewId() {
        return C24946R.layout.view_video_land_list_bottom;
    }

    public void setCollectionButtonVisibility(boolean visibility) {
        TextView textView = this.f75939o3;
        if (textView != null) {
            textView.setVisibility(visibility ? 0 : 8);
        }
    }

    public void setPlayerLisener(InterfaceC20670c lisener) {
        this.f75942r3 = lisener;
    }

    public void setRightMenu(View rightMenu) {
        this.f75941q3 = rightMenu;
    }

    public ResourceVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        super.mo81224F(context);
        View view = this.f95134b2;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.f95131a2;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f75939o3 = (TextView) findViewById(C24946R.id.collection);
        this.f75940p3 = (ImageView) findViewById(C24946R.id.play_next);
        this.f75939o3.setOnClickListener(new ViewOnClickListenerC20669b());
        this.f75940p3.setOnClickListener(new ViewOnClickListenerC20669b());
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: d */
    public void mo81231d() {
        if (m81760c3()) {
            return;
        }
        super.mo81231d();
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: h */
    public void mo81232h(boolean forceRelease) {
        m102319a0();
        InterfaceC20670c interfaceC20670c = this.f75942r3;
        if (interfaceC20670c != null && !interfaceC20670c.mo81754a()) {
            return;
        }
        super.mo81232h(forceRelease);
    }
}
