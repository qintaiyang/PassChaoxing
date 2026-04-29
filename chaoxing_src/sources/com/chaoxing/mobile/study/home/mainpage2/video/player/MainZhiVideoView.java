package com.chaoxing.mobile.study.home.mainpage2.video.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.player.C22513a;
import com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoPlayer;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoCoverView;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoTipView;
import com.chaoxing.webkit.layer.data.VideoData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainZhiVideoView extends FrameLayout implements VideoTipView.InterfaceC22544a {

    /* renamed from: h */
    public static final float f83041h = 1.7777778f;

    /* renamed from: a */
    public VideoCoverView f83042a;

    /* renamed from: b */
    public VideoTipView f83043b;

    /* renamed from: c */
    public MainZhiVideoPlayer f83044c;

    /* renamed from: d */
    public C22513a f83045d;

    /* renamed from: e */
    public InterfaceC22512c f83046e;

    /* renamed from: f */
    public final C22513a.a f83047f;

    /* renamed from: g */
    public final MainZhiVideoPlayer.InterfaceC22508b f83048g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoView$a */
    public class C22510a implements C22513a.a {
        public C22510a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.video.player.C22513a.a
        /* renamed from: a */
        public void mo89895a() {
            MainZhiVideoView.this.f83044c = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoView$b */
    public class C22511b implements MainZhiVideoPlayer.InterfaceC22508b {
        public C22511b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoPlayer.InterfaceC22508b
        /* renamed from: d */
        public void mo89885d() {
            if (MainZhiVideoView.this.f83046e != null) {
                MainZhiVideoView.this.f83046e.mo89849d();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoPlayer.InterfaceC22508b
        public void onComplete() {
            if (MainZhiVideoView.this.f83044c != null) {
                MainZhiVideoView.this.f83044c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoView$c */
    public interface InterfaceC22512c {
        /* renamed from: d */
        void mo89849d();

        /* renamed from: h */
        void mo89850h();
    }

    public MainZhiVideoView(@NonNull Context context) {
        this(context, null);
    }

    public MainZhiVideoView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoTipView.InterfaceC22544a
    /* renamed from: b */
    public void mo89890b(View view) {
        InterfaceC22512c interfaceC22512c = this.f83046e;
        if (interfaceC22512c != null) {
            interfaceC22512c.mo89850h();
        }
    }

    /* renamed from: f */
    public final void m89891f() {
        VideoCoverView videoCoverView = new VideoCoverView(getContext());
        this.f83042a = videoCoverView;
        addView(videoCoverView, new ViewGroup.LayoutParams(-1, -1));
    }

    /* renamed from: g */
    public final void m89892g() {
        VideoTipView videoTipView = new VideoTipView(getContext());
        this.f83043b = videoTipView;
        videoTipView.setVideoTipCallback(this);
        addView(this.f83043b, new ViewGroup.LayoutParams(-1, -1));
        this.f83043b.m90072b();
    }

    /* renamed from: h */
    public void m89893h() {
        C22513a c22513a = this.f83045d;
        if (c22513a == null || !c22513a.m89901a()) {
            return;
        }
        C22513a.m89897d();
    }

    /* renamed from: i */
    public void m89894i(VideoData data) {
        if (data == null || data.getResult() == 0) {
            this.f83043b.m90076f();
            return;
        }
        this.f83043b.m90072b();
        if (this.f83045d == null) {
            C22513a c22513a = new C22513a();
            this.f83045d = c22513a;
            c22513a.m89903g(this.f83047f);
        }
        if (!this.f83045d.m89901a()) {
            MainZhiVideoPlayer mainZhiVideoPlayerM89902b = this.f83045d.m89902b(getContext());
            this.f83044c = mainZhiVideoPlayerM89902b;
            addView(mainZhiVideoPlayerM89902b, new ViewGroup.LayoutParams(-1, -1));
        }
        MainZhiVideoPlayer mainZhiVideoPlayer = this.f83044c;
        if (mainZhiVideoPlayer != null) {
            mainZhiVideoPlayer.setMainVideoCallback(this.f83048g);
            this.f83044c.m89873c();
            this.f83044c.m89882l(data, "");
            this.f83044c.setVisibility(0);
        }
    }

    public void setOnMainVideoCallback(InterfaceC22512c onMainVideoCallback) {
        this.f83046e = onMainVideoCallback;
    }

    public void setVideoCoverData(VideoItem videoItem) {
        this.f83042a.m90034c(videoItem);
        this.f83043b.m90072b();
    }

    public MainZhiVideoView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83047f = new C22510a();
        this.f83048g = new C22511b();
        m89891f();
        m89892g();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(widthMeasureSpec) / 1.7777778f), 1073741824));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoTipView.InterfaceC22544a
    /* renamed from: a */
    public void mo89889a(View view) {
    }
}
