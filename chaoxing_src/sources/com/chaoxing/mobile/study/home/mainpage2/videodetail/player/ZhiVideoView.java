package com.chaoxing.mobile.study.home.mainpage2.videodetail.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.webkit.layer.data.VideoData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import p791nt.C38014g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoView extends RelativeLayout {

    /* renamed from: a */
    public ZhiVideoPlayer f83230a;

    /* renamed from: b */
    public ZhiVideoPlayer f83231b;

    /* renamed from: c */
    public InterfaceC22551a f83232c;

    /* renamed from: d */
    public final C38014g f83233d;

    /* renamed from: e */
    public final View.OnClickListener f83234e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoView$a */
    public class C22549a extends C38014g {
        public C22549a() {
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: C */
        public void mo80943C(String url, Object... objects) {
            ZhiVideoPlayer curPlayer;
            if (!C33960f.m137135k(ZhiVideoView.this.getContext()) || (curPlayer = ZhiVideoView.this.getCurPlayer()) == null) {
                return;
            }
            curPlayer.m90117w3();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            ZhiVideoPlayer curPlayer = ZhiVideoView.this.getCurPlayer();
            if (curPlayer != null) {
                curPlayer.m90123z3();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            ZhiVideoPlayer curPlayer = ZhiVideoView.this.getCurPlayer();
            if (curPlayer != null) {
                curPlayer.m90115v3();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: c */
        public void mo80638c(MotionEvent e11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoView$b */
    public class ViewOnClickListenerC22550b implements View.OnClickListener {
        public ViewOnClickListenerC22550b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ZhiVideoView.this.m90134k()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ZhiVideoView.this.f83230a != null) {
                ZhiVideoView zhiVideoView = ZhiVideoView.this;
                zhiVideoView.f83231b = (ZhiVideoPlayer) zhiVideoView.f83230a.mo81230b2(ZhiVideoView.this.getContext(), false, true);
                if (ZhiVideoView.this.f83231b != null) {
                    ZhiVideoView zhiVideoView2 = ZhiVideoView.this;
                    zhiVideoView2.m90136m(zhiVideoView2.f83231b);
                    ZhiVideoView.this.m90141r();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ZhiVideoView(Context context) {
        this(context, null);
    }

    /* renamed from: p */
    public final boolean m90139p(ZhiVideoPlayer player, VideoData data) {
        if (player != null) {
            m90132i();
            if (data != null) {
                VideoItem videoItemM90133j = m90133j("", data, AccountManager.m97946E().m97969F().getPuid());
                player.m102526M2(videoItemM90133j, CacheConfig.noCache(), videoItemM90133j.getName());
                player.m102476c3();
                player.setDecorateViewVisibility(false);
                return true;
            }
        }
        return false;
    }

    public ZhiVideoView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m90124a(ZhiVideoView zhiVideoView) {
        ZhiVideoPlayer zhiVideoPlayer = zhiVideoView.f83231b;
        if (zhiVideoPlayer != null) {
            zhiVideoPlayer.m90110q3(zhiVideoView.f83230a);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m90125b(ZhiVideoView zhiVideoView) {
        ZhiVideoPlayer zhiVideoPlayer = zhiVideoView.f83230a;
        if (zhiVideoPlayer != null) {
            zhiVideoPlayer.m90110q3(zhiVideoView.f83231b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ZhiVideoPlayer getCurPlayer() {
        ZhiVideoPlayer zhiVideoPlayer = this.f83230a;
        return (zhiVideoPlayer == null || !zhiVideoPlayer.m102304I()) ? this.f83230a : this.f83231b;
    }

    /* renamed from: i */
    public void m90132i() {
        ZhiVideoPlayer zhiVideoPlayer = this.f83230a;
        if (zhiVideoPlayer != null) {
            zhiVideoPlayer.m102248D0();
            if (this.f83231b == null || !this.f83230a.m102304I()) {
                return;
            }
            this.f83231b.m102248D0();
        }
    }

    /* renamed from: j */
    public final VideoItem m90133j(String name, VideoData data, String puid) {
        VideoItem videoItem = new VideoItem(data.getObjectid());
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(data.getHd());
        clarityItem.setClarityString(getContext().getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        if (!C33960f.m137129e(data.getSd())) {
            ClarityItem clarityItem2 = new ClarityItem();
            clarityItem2.setType(ClarityItem.f95265SD);
            clarityItem2.setUrl(data.getSd());
            clarityItem2.setClarityString(getContext().getString(C24946R.string.clarity_SD));
            arrayList.add(clarityItem2);
        }
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName(name);
        videoItem.setId(data.getObjectid());
        videoItem.setPuid(puid);
        return videoItem;
    }

    /* renamed from: k */
    public boolean m90134k() {
        ZhiVideoPlayer zhiVideoPlayer = this.f83230a;
        if (zhiVideoPlayer == null || !zhiVideoPlayer.m102304I()) {
            return false;
        }
        this.f83230a.mo90101f();
        m90142s();
        return true;
    }

    /* renamed from: l */
    public final void m90135l() {
        ZhiVideoPlayer zhiVideoPlayer = new ZhiVideoPlayer(getContext());
        this.f83230a = zhiVideoPlayer;
        addView(zhiVideoPlayer, new ViewGroup.LayoutParams(-1, -1));
        m90136m(this.f83230a);
    }

    /* renamed from: m */
    public final void m90136m(ZhiVideoPlayer videoPlayer) {
        videoPlayer.setVideoAllCallBack(this.f83233d);
        videoPlayer.setPlayerEventCallback(this.f83232c);
        videoPlayer.setFullscreenButtonListener(this.f83234e);
        videoPlayer.setBackFromFullScreenListener(this.f83234e);
    }

    /* renamed from: q */
    public void m90140q() {
        ZhiVideoPlayer zhiVideoPlayer = this.f83230a;
        if (zhiVideoPlayer != null) {
            zhiVideoPlayer.setVideoAllCallBack(null);
            this.f83230a.setPlayerEventCallback(null);
            this.f83230a.setFullscreenButtonListener(null);
            this.f83230a.setBackFromFullScreenListener(null);
            this.f83230a.mo81228Z();
            this.f83230a = null;
        }
        ZhiVideoPlayer zhiVideoPlayer2 = this.f83231b;
        if (zhiVideoPlayer2 != null) {
            zhiVideoPlayer2.setVideoAllCallBack(null);
            this.f83231b.setPlayerEventCallback(null);
            this.f83231b.setFullscreenButtonListener(null);
            this.f83231b.setBackFromFullScreenListener(null);
            this.f83231b.mo81228Z();
            this.f83231b = null;
        }
    }

    /* renamed from: r */
    public final void m90141r() {
        post(new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.j
            @Override // java.lang.Runnable
            public final void run() {
                ZhiVideoView.m90124a(this.f83250a);
            }
        });
    }

    /* renamed from: s */
    public final void m90142s() {
        post(new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.i
            @Override // java.lang.Runnable
            public final void run() {
                ZhiVideoView.m90125b(this.f83249a);
            }
        });
    }

    public void setPlayerEventCallback(InterfaceC22551a playerEventCallback) {
        this.f83232c = playerEventCallback;
        ZhiVideoPlayer zhiVideoPlayer = this.f83230a;
        if (zhiVideoPlayer != null) {
            zhiVideoPlayer.setPlayerEventCallback(playerEventCallback);
        }
    }

    public void setVideoInfo(com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem videoItem) {
        ZhiVideoPlayer zhiVideoPlayer = this.f83230a;
        if (zhiVideoPlayer != null) {
            zhiVideoPlayer.setVideoInfo(videoItem);
            if (!this.f83230a.m102304I() || this.f83231b == null) {
                return;
            }
            this.f83231b.m90102h3((videoItem == null || videoItem.getAttVideoInfo() == null || videoItem.getAttVideoInfo().getVideoHeight() <= videoItem.getAttVideoInfo().getVideoWidth()) ? false : true);
            this.f83231b.setVideoInfo(videoItem);
        }
    }

    /* renamed from: t */
    public void m90143t(VideoData data) {
        ZhiVideoPlayer zhiVideoPlayer;
        ZhiVideoPlayer zhiVideoPlayer2 = this.f83230a;
        if (zhiVideoPlayer2 != null) {
            boolean zM90139p = m90139p(zhiVideoPlayer2, data);
            if (this.f83230a.m102304I() && (zhiVideoPlayer = this.f83231b) != null) {
                zM90139p = m90139p(zhiVideoPlayer, data);
                zhiVideoPlayer2 = this.f83231b;
            }
            if (zM90139p) {
                zhiVideoPlayer2.mo102327n0();
                zhiVideoPlayer2.setVisibility(0);
            }
        }
    }

    public ZhiVideoView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83233d = new C22549a();
        this.f83234e = new ViewOnClickListenerC22550b();
        m90135l();
    }

    /* renamed from: n */
    public void m90137n() {
        ZhiVideoPlayer curPlayer = getCurPlayer();
        if (curPlayer != null && curPlayer.m102308M()) {
            curPlayer.mo81229a();
        }
    }

    /* renamed from: o */
    public void m90138o() {
        ZhiVideoPlayer curPlayer = getCurPlayer();
        if (curPlayer != null) {
            curPlayer.mo81239n();
        }
    }
}
