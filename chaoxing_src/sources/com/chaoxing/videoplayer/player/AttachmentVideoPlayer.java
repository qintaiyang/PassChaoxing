package com.chaoxing.videoplayer.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;
import com.chaoxing.videoplayer.base.ABSVideoPlayer;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.view.DialogC25042a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p791nt.InterfaceC38013f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttachmentVideoPlayer extends ExtendVideoPlayer {

    /* renamed from: o3 */
    public DialogC25042a f95268o3;

    /* renamed from: p3 */
    public boolean f95269p3;

    /* renamed from: q3 */
    public ImageView f95270q3;

    /* renamed from: r3 */
    public ImageView f95271r3;

    /* renamed from: s3 */
    public View f95272s3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.player.AttachmentVideoPlayer$a */
    public class C24988a implements DialogC25042a.e {
        public C24988a() {
        }

        @Override // com.chaoxing.videoplayer.view.DialogC25042a.e
        /* renamed from: a */
        public void mo102477a(VideoItem videoItem) {
            if (videoItem == null) {
                return;
            }
            AttachmentVideoPlayer attachmentVideoPlayer = AttachmentVideoPlayer.this;
            attachmentVideoPlayer.m102526M2(videoItem, attachmentVideoPlayer.f95213q, videoItem.getName());
        }

        @Override // com.chaoxing.videoplayer.view.DialogC25042a.e
        /* renamed from: b */
        public void mo102478b(SpeedItem speedItem) {
            if (speedItem == null) {
                return;
            }
            AttachmentVideoPlayer.this.m102322f0(speedItem.getSpeed(), true);
        }

        @Override // com.chaoxing.videoplayer.view.DialogC25042a.e
        /* renamed from: c */
        public void mo102479c(ClarityItem clarityItem) {
            if (clarityItem == null) {
                return;
            }
            AttachmentVideoPlayer.this.m102532v2(clarityItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.player.AttachmentVideoPlayer$b */
    public class ViewOnClickListenerC24989b implements View.OnClickListener {
        public ViewOnClickListenerC24989b() {
        }

        public /* synthetic */ ViewOnClickListenerC24989b(AttachmentVideoPlayer attachmentVideoPlayer, C24988a c24988a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoPlayer attachmentVideoPlayer = AttachmentVideoPlayer.this;
            if (v11 == attachmentVideoPlayer.f95300N2) {
                attachmentVideoPlayer.m102473d3();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
        this.f95269p3 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d3 */
    public void m102473d3() {
        if (this.f95268o3 == null) {
            this.f95268o3 = new DialogC25042a(getContext(), C24946R.style.settingDialog);
            VideoItem videoItemM163939j = this.f95306T2.m163939j();
            this.f95268o3.m102682l((videoItemM163939j == null || videoItemM163939j.getAddress() == null || videoItemM163939j.getAddress().getCarityList() == null) ? new ArrayList<>() : videoItemM163939j.getAddress().getCarityList(), this.f95306T2.m163931b());
            this.f95268o3.m102683m(getVideoList());
            this.f95268o3.m102684n(new C24988a());
        }
        if (this.f95268o3.isShowing()) {
            return;
        }
        this.f95268o3.show();
    }

    /* renamed from: c3 */
    public void m102476c3() {
        this.f95118U1.setVisibility(4);
        this.f95120V1.setVisibility(4);
        this.f95176y1.setVisibility(0);
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomPortViewId() {
        return C24946R.layout.view_video_port_attachement_bottom;
    }

    public ImageView getCenterPlayNext() {
        return this.f95271r3;
    }

    public ImageView getCenterPlayPre() {
        return this.f95270q3;
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getControlContainerId() {
        return C24946R.layout.view_video_attachment_control;
    }

    public ImageView getMoreButton() {
        return this.f95300N2;
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getTopViewId() {
        return C24946R.layout.view_video_attachment_top;
    }

    public List<VideoItem> getVideoList() {
        ArrayList arrayList = new ArrayList();
        VideoItem videoItemM163939j = this.f95306T2.m163939j();
        if (videoItemM163939j != null) {
            arrayList.add(videoItemM163939j);
        }
        return arrayList;
    }

    public void setCenterControlVisibility(boolean isShow) {
        View view = this.f95272s3;
        if (view != null) {
            view.setVisibility(isShow ? 0 : 8);
        }
    }

    public void setShowMoreButton(boolean isShow) {
        this.f95269p3 = isShow;
        ImageView imageView = this.f95300N2;
        if (imageView != null) {
            imageView.setVisibility(isShow ? 0 : 8);
        }
    }

    public AttachmentVideoPlayer(Context context) {
        super(context);
        this.f95269p3 = true;
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        super.mo81224F(context);
        this.f95300N2.setOnClickListener(new ViewOnClickListenerC24989b(this, null));
        this.f95270q3 = (ImageView) findViewById(C24946R.id.iv_center_play_pre);
        this.f95271r3 = (ImageView) findViewById(C24946R.id.iv_center_play_next);
        this.f95272s3 = findViewById(C24946R.id.layout_center_control);
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: Y1 */
    public void mo102232Y1(View oldF, ViewGroup vp2, ABSVideoPlayer gsyVideoPlayer) {
        int i11;
        super.mo102232Y1(oldF, vp2, gsyVideoPlayer);
        ImageView imageView = this.f95300N2;
        if (this.f95269p3) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        setShotscreenEnable(Boolean.FALSE);
    }

    /* renamed from: a3 */
    public void m102474a3(AttachmentVideoPlayer currentPlayer) {
        m102227U1(currentPlayer);
        this.f95203g = getVideoManager().mo102345j();
        InterfaceC38013f interfaceC38013f = this.f95198K;
        if (currentPlayer.f95092c.getChildCount() > 0) {
            currentPlayer.f95092c.removeAllViews();
        }
        mo102213G1(currentPlayer, this);
        this.f95198K = interfaceC38013f;
        m102237q();
        getVideoManager().mo102352q(getVideoManager().mo102346k());
        getVideoManager().mo102353r(null);
        setStateAndUi(this.f95203g);
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: b2 */
    public ABSBaseVideoPlayer mo81230b2(Context context, boolean actionBar, boolean statusBar) {
        AttachmentVideoPlayer attachmentVideoPlayer = (AttachmentVideoPlayer) super.mo81230b2(context, actionBar, statusBar);
        if (attachmentVideoPlayer != null) {
            attachmentVideoPlayer.setShotscreenEnable(Boolean.TRUE);
            attachmentVideoPlayer.f95297K2.setVisibility(this.f95297K2.getVisibility());
            attachmentVideoPlayer.f95300N2.setVisibility(8);
            if (m102223Q1()) {
                attachmentVideoPlayer.f95131a2.setVisibility(0);
                TextView textView = attachmentVideoPlayer.f95105I1;
                if (textView != null) {
                    textView.setVisibility(8);
                } else {
                    View view = attachmentVideoPlayer.f95295I2;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }
            } else {
                attachmentVideoPlayer.f95134b2.setVisibility(0);
            }
            attachmentVideoPlayer.getShotScreenButton().setVisibility(0);
        }
        return attachmentVideoPlayer;
    }

    /* renamed from: b3 */
    public AttachmentVideoPlayer m102475b3(Context context) {
        m102228V1();
        if (this.f95092c.getChildCount() > 0) {
            this.f95092c.removeAllViews();
        }
        m102291v0();
        AttachmentVideoPlayer attachmentVideoPlayer = new AttachmentVideoPlayer(context);
        attachmentVideoPlayer.setIfCurrentIsFullscreen(true);
        attachmentVideoPlayer.f95131a2.setVisibility(8);
        attachmentVideoPlayer.f95134b2.setVisibility(0);
        mo102213G1(this, attachmentVideoPlayer);
        attachmentVideoPlayer.setFullscreenButtonImage(getShrinkImageRes());
        attachmentVideoPlayer.m102237q();
        attachmentVideoPlayer.m102292v1();
        getVideoManager().mo102353r(this);
        getVideoManager().mo102352q(attachmentVideoPlayer);
        m102211E1();
        return attachmentVideoPlayer;
    }

    public AttachmentVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95269p3 = true;
    }
}
