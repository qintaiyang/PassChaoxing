package com.chaoxing.mobile.study.home.mainpage2.videodetail.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoNextPreview;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoTipView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoDecorateView extends FrameLayout {

    /* renamed from: h */
    public static final int f83206h = 1;

    /* renamed from: i */
    public static final int f83207i = 2;

    /* renamed from: j */
    public static final int f83208j = 3;

    /* renamed from: k */
    public static final int f83209k = 4;

    /* renamed from: a */
    public VideoCoverView f83210a;

    /* renamed from: b */
    public VideoNextPreview f83211b;

    /* renamed from: c */
    public VideoTipView f83212c;

    /* renamed from: d */
    public int f83213d;

    /* renamed from: e */
    public InterfaceC22547c f83214e;

    /* renamed from: f */
    public final VideoNextPreview.InterfaceC22538c f83215f;

    /* renamed from: g */
    public final VideoTipView.InterfaceC22544a f83216g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoDecorateView$a */
    public class C22545a implements VideoNextPreview.InterfaceC22538c {
        public C22545a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoNextPreview.InterfaceC22538c
        /* renamed from: Y */
        public void mo90047Y() {
            ZhiVideoDecorateView.this.setVisibility(8);
            if (ZhiVideoDecorateView.this.f83214e != null) {
                ZhiVideoDecorateView.this.f83214e.mo90091m();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoNextPreview.InterfaceC22538c
        /* renamed from: a */
        public void mo90048a() {
            ZhiVideoDecorateView.this.setVisibility(8);
            if (ZhiVideoDecorateView.this.f83214e != null) {
                ZhiVideoDecorateView.this.f83214e.mo90089e0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoDecorateView$b */
    public class C22546b implements VideoTipView.InterfaceC22544a {
        public C22546b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoTipView.InterfaceC22544a
        /* renamed from: a */
        public void mo89889a(View view) {
            ZhiVideoDecorateView.this.f83212c.m90072b();
            if (ZhiVideoDecorateView.this.f83214e != null) {
                ZhiVideoDecorateView.this.f83214e.mo90090g0();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoTipView.InterfaceC22544a
        /* renamed from: b */
        public void mo89890b(View view) {
            mo89889a(view);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoDecorateView$c */
    public interface InterfaceC22547c {
        /* renamed from: e0 */
        void mo90089e0();

        /* renamed from: g0 */
        void mo90090g0();

        /* renamed from: m */
        void mo90091m();
    }

    public ZhiVideoDecorateView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public void m90084g(VideoItem videoItem) {
        this.f83213d = 1;
        this.f83210a.setShowPlay(false);
        this.f83210a.setShowTime(false);
        this.f83210a.m90034c(videoItem);
        setVisibility(0);
    }

    /* renamed from: h */
    public void m90085h() {
        this.f83213d = 4;
        this.f83211b.setVisibility(8);
        this.f83212c.m90076f();
        setVisibility(0);
    }

    /* renamed from: i */
    public void m90086i(long videoSize) {
        this.f83213d = 3;
        this.f83211b.setVisibility(8);
        this.f83212c.m90077g(videoSize);
        setVisibility(0);
    }

    /* renamed from: j */
    public void m90087j(VideoItem videoItem, int countdown) {
        this.f83213d = 2;
        this.f83211b.m90044j(videoItem, countdown);
        this.f83212c.setVisibility(8);
        setVisibility(0);
    }

    public ZhiVideoDecorateView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m90080c(boolean isPort) {
        this.f83211b.m90037c(isPort);
    }

    /* renamed from: d */
    public final void m90081d() {
        VideoCoverView videoCoverView = new VideoCoverView(getContext());
        this.f83210a = videoCoverView;
        addView(videoCoverView, new ViewGroup.LayoutParams(-1, -1));
        this.f83210a.setVisibility(8);
    }

    /* renamed from: e */
    public final void m90082e() {
        VideoNextPreview videoNextPreview = new VideoNextPreview(getContext());
        this.f83211b = videoNextPreview;
        videoNextPreview.setVideoNextViewCallback(this.f83215f);
        addView(this.f83211b, new ViewGroup.LayoutParams(-1, -1));
        this.f83211b.setVisibility(8);
    }

    /* renamed from: f */
    public final void m90083f() {
        VideoTipView videoTipView = new VideoTipView(getContext());
        this.f83212c = videoTipView;
        videoTipView.setVideoTipCallback(this.f83216g);
        addView(this.f83212c, new ViewGroup.LayoutParams(-1, -1));
        this.f83212c.setVisibility(8);
    }

    public int getNextPreviewCountdownTime() {
        return this.f83211b.f83183m;
    }

    /* renamed from: k */
    public void m90088k() {
        this.f83211b.m90046l();
    }

    public void setDecorateViewCallback(InterfaceC22547c decorateViewCallback) {
        this.f83214e = decorateViewCallback;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        if (visibility == 8) {
            this.f83213d = 0;
        }
        super.setVisibility(visibility);
    }

    public ZhiVideoDecorateView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83215f = new C22545a();
        this.f83216g = new C22546b();
        m90081d();
        m90082e();
        m90083f();
    }
}
