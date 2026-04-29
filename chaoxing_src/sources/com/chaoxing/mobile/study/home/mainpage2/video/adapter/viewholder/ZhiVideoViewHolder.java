package com.chaoxing.mobile.study.home.mainpage2.video.adapter.viewholder;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoView;
import com.chaoxing.webkit.layer.data.VideoData;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33962h;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoViewHolder extends RecyclerView.ViewHolder implements LifecycleOwner, MainZhiVideoView.InterfaceC22512c, View.OnClickListener {

    /* renamed from: a */
    public LifecycleRegistry f83019a;

    /* renamed from: b */
    public MainZhiVideoView f83020b;

    /* renamed from: c */
    public ImageView f83021c;

    /* renamed from: d */
    public TextView f83022d;

    /* renamed from: e */
    public TextView f83023e;

    /* renamed from: f */
    public TextView f83024f;

    /* renamed from: g */
    public TextView f83025g;

    /* renamed from: h */
    public TextView f83026h;

    /* renamed from: i */
    public TextView f83027i;

    /* renamed from: j */
    public ImageView f83028j;

    /* renamed from: k */
    public VideoItem f83029k;

    /* renamed from: l */
    public ZhiVideoListAdapter.InterfaceC22500a f83030l;

    /* renamed from: m */
    @SuppressLint({"SimpleDateFormat"})
    public final SimpleDateFormat f83031m;

    /* renamed from: j */
    private void m89847j() {
        this.f83021c.setOnClickListener(this);
        this.f83028j.setOnClickListener(this);
        this.f83020b.setOnMainVideoCallback(this);
        this.f83023e.setOnClickListener(this);
    }

    /* renamed from: k */
    private void m89848k() {
        this.f83020b = (MainZhiVideoView) this.itemView.findViewById(C8207R.id.view_video);
        this.f83021c = (ImageView) this.itemView.findViewById(C8207R.id.iv_avatar);
        this.f83022d = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f83023e = (TextView) this.itemView.findViewById(C8207R.id.tv_anchor);
        this.f83024f = (TextView) this.itemView.findViewById(C8207R.id.tv_divider1);
        this.f83025g = (TextView) this.itemView.findViewById(C8207R.id.tv_play_count);
        this.f83026h = (TextView) this.itemView.findViewById(C8207R.id.tv_divider2);
        this.f83027i = (TextView) this.itemView.findViewById(C8207R.id.tv_release_time);
        this.f83028j = (ImageView) this.itemView.findViewById(C8207R.id.iv_more);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoView.InterfaceC22512c
    /* renamed from: d */
    public void mo89849d() {
        this.itemView.performClick();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f83019a;
    }

    /* renamed from: l */
    public final void m89851l() {
        ZhiVideoListAdapter.InterfaceC22500a interfaceC22500a = this.f83030l;
        if (interfaceC22500a != null) {
            interfaceC22500a.mo89835j4(this.f83029k);
        }
    }

    /* renamed from: m */
    public final void m89852m() {
        ZhiVideoListAdapter.InterfaceC22500a interfaceC22500a = this.f83030l;
        if (interfaceC22500a != null) {
            interfaceC22500a.mo89833Z5(this.f83029k);
        }
    }

    /* renamed from: n */
    public final void m89853n() {
        ZhiVideoListAdapter.InterfaceC22500a interfaceC22500a = this.f83030l;
        if (interfaceC22500a != null) {
            interfaceC22500a.mo89834c9(this.f83029k);
        }
    }

    /* renamed from: o */
    public void m89854o() {
        this.f83019a.markState(Lifecycle.State.DESTROYED);
        this.f83029k = null;
        this.f83020b.m89893h();
    }

    /* renamed from: p */
    public void m89855p(VideoData videoData) {
        this.f83020b.m89894i(videoData);
    }

    /* renamed from: q */
    public void m89856q(VideoItem videoItem, int position) {
        this.f83019a.markState(Lifecycle.State.RESUMED);
        this.f83029k = videoItem;
        this.f83020b.setVideoCoverData(videoItem);
        C33962h.m137153b(this.itemView.getContext(), videoItem.getCreatorPhoto(), this.f83021c, C25727R.drawable.icon_user_head_portrait);
        this.f83022d.setText(videoItem.getTitle());
        m89857r(videoItem);
    }

    /* renamed from: r */
    public final void m89857r(VideoItem videoItem) {
        this.f83023e.setText(videoItem.getCreatorName());
        this.f83025g.setText(String.format("%d次观看", Long.valueOf(videoItem.getUsageCount())));
        this.f83027i.setText(this.f83031m.format(new Date(videoItem.getUpdateTime())));
    }

    /* renamed from: s */
    public void m89858s(ZhiVideoListAdapter.InterfaceC22500a onVideoItemCallback) {
        this.f83030l = onVideoItemCallback;
    }

    public ZhiVideoViewHolder(@NonNull View itemView) {
        super(itemView);
        this.f83019a = new LifecycleRegistry(this);
        this.f83031m = new SimpleDateFormat("MM-dd HH:mm");
        m89848k();
        m89847j();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoView.InterfaceC22512c
    /* renamed from: h */
    public void mo89850h() {
        m89853n();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 != this.f83021c && v11 != this.f83023e) {
            if (v11 == this.f83028j) {
                m89852m();
            }
        } else {
            m89851l();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
