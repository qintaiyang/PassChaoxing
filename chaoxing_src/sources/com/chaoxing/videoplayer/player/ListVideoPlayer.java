package com.chaoxing.videoplayer.player;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import au.InterfaceC2809b;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;
import com.chaoxing.videoplayer.base.ABSVideoPlayer;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.view.CXVideoRightTab;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ListVideoPlayer extends ExtendVideoPlayer {

    /* renamed from: o3 */
    public TextView f95287o3;

    /* renamed from: p3 */
    public ImageView f95288p3;

    /* renamed from: q3 */
    public View f95289q3;

    /* renamed from: r3 */
    public List<VideoItem> f95290r3;

    /* renamed from: s3 */
    public int f95291s3;

    /* renamed from: t3 */
    public InterfaceC2809b f95292t3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.player.ListVideoPlayer$a */
    public class C24992a implements CXVideoRightTab.InterfaceC25020c {
        public C24992a() {
        }

        @Override // com.chaoxing.videoplayer.view.CXVideoRightTab.InterfaceC25020c
        /* renamed from: a */
        public void mo102494a(VideoItem videoItem, int position) {
            ListVideoPlayer.this.m102489b3(videoItem);
            ListVideoPlayer.this.f95291s3 = position;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.player.ListVideoPlayer$b */
    public class ViewOnClickListenerC24993b implements View.OnClickListener {
        public ViewOnClickListenerC24993b() {
        }

        public /* synthetic */ ViewOnClickListenerC24993b(ListVideoPlayer listVideoPlayer, C24992a c24992a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == ListVideoPlayer.this.f95287o3) {
                ListVideoPlayer.this.m102493f3();
            } else if (v11 == ListVideoPlayer.this.f95288p3) {
                ListVideoPlayer.this.m102488a3();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ListVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
        this.f95290r3 = new ArrayList();
        this.f95291s3 = 0;
    }

    /* renamed from: c3 */
    public boolean m102490c3(List<VideoItem> items, CacheConfig cacheConfig) {
        return m102491d3(items, cacheConfig, 0);
    }

    /* renamed from: d3 */
    public boolean m102491d3(List<VideoItem> items, CacheConfig cacheConfig, int position) {
        return m102492e3(items, cacheConfig, position, true);
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: Y1 */
    public void mo102232Y1(View oldF, ViewGroup vp2, ABSVideoPlayer absVideoPlayer) {
        if (absVideoPlayer != null) {
            VideoItem videoItem = this.f95290r3.get(this.f95291s3);
            if (!TextUtils.isEmpty(videoItem.getName())) {
                this.f95115R1.setText(videoItem.getName());
            }
        }
        super.mo102232Y1(oldF, vp2, absVideoPlayer);
    }

    /* renamed from: a3 */
    public boolean m102488a3() {
        if (this.f95291s3 >= this.f95290r3.size() - 1) {
            return false;
        }
        int i11 = this.f95291s3 + 1;
        this.f95291s3 = i11;
        VideoItem videoItem = this.f95290r3.get(i11);
        this.f95211o = 0L;
        m102526M2(videoItem, this.f95213q, videoItem.getName());
        if (!TextUtils.isEmpty(videoItem.getName())) {
            this.f95115R1.setText(videoItem.getName());
        }
        mo102327n0();
        View view = this.f95289q3;
        if (view instanceof CXVideoRightTab) {
            ((CXVideoRightTab) view).setSelectedPosition(this.f95291s3);
        }
        InterfaceC2809b interfaceC2809b = this.f95292t3;
        if (interfaceC2809b != null) {
            interfaceC2809b.mo2947a(videoItem, this.f95291s3);
        }
        return true;
    }

    /* renamed from: b3 */
    public boolean m102489b3(VideoItem videoItem) {
        if (this.f95291s3 >= this.f95290r3.size()) {
            return false;
        }
        this.f95211o = 0L;
        m102526M2(videoItem, this.f95213q, videoItem.getName());
        if (!TextUtils.isEmpty(videoItem.getName())) {
            this.f95115R1.setText(videoItem.getName());
        }
        mo102327n0();
        InterfaceC2809b interfaceC2809b = this.f95292t3;
        if (interfaceC2809b == null) {
            return true;
        }
        interfaceC2809b.mo2947a(videoItem, this.f95291s3);
        return true;
    }

    /* renamed from: e3 */
    public boolean m102492e3(List<VideoItem> items, CacheConfig cacheConfig, int position, boolean changeState) {
        this.f95290r3.clear();
        this.f95290r3.addAll(items);
        this.f95291s3 = position;
        VideoItem videoItem = this.f95290r3.get(position);
        boolean zM102526M2 = m102526M2(videoItem, cacheConfig, videoItem.getName());
        if (!TextUtils.isEmpty(videoItem.getName())) {
            this.f95115R1.setText(videoItem.getName());
        }
        return zM102526M2;
    }

    /* renamed from: f3 */
    public void m102493f3() {
        if (this.f95289q3 == null) {
            CXVideoRightTab cXVideoRightTab = new CXVideoRightTab(getContext());
            cXVideoRightTab.setChangedListener(new C24992a());
            cXVideoRightTab.setDataList(this.f95290r3);
            cXVideoRightTab.setSelectedPosition(this.f95291s3);
            this.f95289q3 = cXVideoRightTab;
        }
        ViewGroup viewGroup = this.f95124X1;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.f95124X1.addView(this.f95289q3);
            this.f95124X1.setVisibility(0);
        }
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomLandViewId() {
        return C24946R.layout.view_video_land_list_bottom;
    }

    public int getPlayingPosition() {
        return this.f95291s3;
    }

    public void setCollectionButtonVisibility(boolean visibility) {
        TextView textView = this.f95287o3;
        if (textView != null) {
            textView.setVisibility(visibility ? 0 : 8);
        }
    }

    public void setPlayingPosition(int playingPosition) {
        this.f95291s3 = playingPosition;
    }

    public void setRightMenu(View rightMenu) {
        this.f95289q3 = rightMenu;
    }

    public void setRightTabListener(InterfaceC2809b rightTabListener) {
        this.f95292t3 = rightTabListener;
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        super.mo81224F(context);
        this.f95287o3 = (TextView) findViewById(C24946R.id.collection);
        this.f95288p3 = (ImageView) findViewById(C24946R.id.play_next);
        C24992a c24992a = null;
        this.f95287o3.setOnClickListener(new ViewOnClickListenerC24993b(this, c24992a));
        this.f95288p3.setOnClickListener(new ViewOnClickListenerC24993b(this, c24992a));
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: G1 */
    public void mo102213G1(ABSBaseVideoPlayer from, ABSBaseVideoPlayer to2) {
        super.mo102213G1(from, to2);
        ListVideoPlayer listVideoPlayer = (ListVideoPlayer) from;
        ListVideoPlayer listVideoPlayer2 = (ListVideoPlayer) to2;
        listVideoPlayer2.f95291s3 = listVideoPlayer.f95291s3;
        listVideoPlayer2.f95290r3 = listVideoPlayer.f95290r3;
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: Y */
    public void mo102265Y() {
        super.mo102265Y();
        if (this.f95217u && this.f95291s3 < this.f95290r3.size()) {
            m102283n1(this.f95101E1, 0);
        }
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: b2 */
    public ABSBaseVideoPlayer mo81230b2(Context context, boolean actionBar, boolean statusBar) {
        ABSBaseVideoPlayer aBSBaseVideoPlayerMo81230b2 = super.mo81230b2(context, actionBar, statusBar);
        if (aBSBaseVideoPlayerMo81230b2 != null) {
            ListVideoPlayer listVideoPlayer = (ListVideoPlayer) aBSBaseVideoPlayerMo81230b2;
            VideoItem videoItem = this.f95290r3.get(this.f95291s3);
            if (!TextUtils.isEmpty(videoItem.getName())) {
                listVideoPlayer.f95115R1.setText(videoItem.getName());
            }
        }
        return aBSBaseVideoPlayerMo81230b2;
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: d */
    public void mo81231d() {
        if (m102488a3()) {
            return;
        }
        super.mo81231d();
    }

    @Override // com.chaoxing.videoplayer.player.ExtendVideoPlayer, com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: h */
    public void mo81232h(boolean forceRelease) {
        m102319a0();
        if (!forceRelease && this.f95291s3 < this.f95290r3.size() - 1) {
            return;
        }
        super.mo81232h(forceRelease);
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    public void onPrepared() {
        super.onPrepared();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: y0 */
    public void mo90120y0() {
        super.mo90120y0();
        if (this.f95217u && this.f95291s3 < this.f95290r3.size()) {
            m102283n1(this.f95128Z1, 8);
            m102283n1(this.f95118U1, 4);
            m102283n1(this.f95120V1, 4);
            m102283n1(this.f95176y1, 8);
            m102283n1(this.f95101E1, 0);
            m102283n1(this.f95109M1, 8);
        }
    }

    public ListVideoPlayer(Context context) {
        super(context);
        this.f95290r3 = new ArrayList();
        this.f95291s3 = 0;
    }

    public ListVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95290r3 = new ArrayList();
        this.f95291s3 = 0;
    }
}
