package com.chaoxing.mobile.study.home.mainpage2.video.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.AttachmentVideoPlayer;
import com.chaoxing.webkit.layer.data.VideoData;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import p791nt.C38014g;
import p791nt.InterfaceC38015h;
import tt.C40351b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainZhiVideoPlayer extends RelativeLayout {

    /* renamed from: a */
    public MainListVideoPlayer f83034a;

    /* renamed from: b */
    public ProgressBar f83035b;

    /* renamed from: c */
    public C22513a f83036c;

    /* renamed from: d */
    public InterfaceC22508b f83037d;

    /* renamed from: e */
    public InterfaceC38015h f83038e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MainListVideoPlayer extends AttachmentVideoPlayer {
        public MainListVideoPlayer(Context context, Boolean fullFlag) {
            super(context, fullFlag);
        }

        public MainListVideoPlayer(Context context) {
            super(context);
        }

        public MainListVideoPlayer(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
        /* renamed from: w1 */
        public void mo89883w1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoPlayer$a */
    public class C22507a implements InterfaceC38015h {
        public C22507a() {
        }

        @Override // p791nt.InterfaceC38015h
        /* renamed from: a */
        public void mo89884a(int seProgress) {
            if (MainZhiVideoPlayer.this.f83035b != null) {
                MainZhiVideoPlayer.this.f83035b.setSecondaryProgress(seProgress);
            }
        }

        @Override // p791nt.InterfaceC38015h
        /* renamed from: b */
        public void mo80710b(int progress, int currentPosition, int duration) {
            if (MainZhiVideoPlayer.this.f83035b != null) {
                MainZhiVideoPlayer.this.f83035b.setProgress((currentPosition * 100) / duration);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoPlayer$b */
    public interface InterfaceC22508b {
        /* renamed from: d */
        void mo89885d();

        void onComplete();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.player.MainZhiVideoPlayer$c */
    public class C22509c extends C38014g {
        public C22509c() {
        }

        public /* synthetic */ C22509c(MainZhiVideoPlayer mainZhiVideoPlayer, C22507a c22507a) {
            this();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            if (MainZhiVideoPlayer.this.f83037d != null) {
                MainZhiVideoPlayer.this.f83037d.onComplete();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: m */
        public void mo80641m(String url, Object... objects) {
            if (MainZhiVideoPlayer.this.f83037d != null) {
                MainZhiVideoPlayer.this.f83037d.mo89885d();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            super.mo80640h(url, objects);
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: e */
        public void mo80709e(String url, Object... objects) {
        }
    }

    public MainZhiVideoPlayer(Context context) {
        this(context, null);
    }

    public MainZhiVideoPlayer(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m89873c() {
        MainListVideoPlayer mainListVideoPlayer = this.f83034a;
        if (mainListVideoPlayer != null) {
            mainListVideoPlayer.m102248D0();
        }
    }

    /* renamed from: d */
    public final VideoItem m89874d(String name, VideoData data, String puid) {
        VideoItem videoItem = new VideoItem(data.getObjectid());
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(data.getHd());
        clarityItem.setClarityString(getContext().getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        if (!C26117w.m106867s(data.getSd())) {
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

    /* renamed from: e */
    public final void m89875e() {
        MainListVideoPlayer mainListVideoPlayer = new MainListVideoPlayer(getContext());
        this.f83034a = mainListVideoPlayer;
        addView(mainListVideoPlayer, new ViewGroup.LayoutParams(-1, -1));
        View.inflate(getContext(), C8207R.layout.view_main_page_video, this);
        this.f83035b = (ProgressBar) findViewById(C8207R.id.pb_main_video);
        new C40351b().m163866J(false).m163909p(false).m163915v(true).m163912s(false).m163864H(false).m163877U(false).m163871O(false).m163893f(true).m163858B(false).m163872P(false).m163868L(true).m163873Q(false).m163874R(true).m163860D(true).m163867K(false).m163892e0(new C22509c(this, null)).m163898h0(this.f83038e).m163883a(this.f83034a, CacheConfig.noCache());
    }

    /* renamed from: f */
    public void m89876f() {
        InterfaceC22508b interfaceC22508b = this.f83037d;
        if (interfaceC22508b != null) {
            interfaceC22508b.onComplete();
        }
    }

    /* renamed from: g */
    public void m89877g() {
        MainListVideoPlayer mainListVideoPlayer = this.f83034a;
        if (mainListVideoPlayer == null || !mainListVideoPlayer.m102308M()) {
            return;
        }
        this.f83034a.mo81229a();
    }

    public C22513a getHolder() {
        return this.f83036c;
    }

    /* renamed from: h */
    public void m89878h() {
        MainListVideoPlayer mainListVideoPlayer = this.f83034a;
        if (mainListVideoPlayer != null) {
            mainListVideoPlayer.mo81239n();
        }
    }

    /* renamed from: i */
    public void m89879i() {
        MainListVideoPlayer mainListVideoPlayer = this.f83034a;
        if (mainListVideoPlayer != null) {
            mainListVideoPlayer.mo102327n0();
        }
    }

    /* renamed from: j */
    public void m89880j() {
        MainListVideoPlayer mainListVideoPlayer = this.f83034a;
        if (mainListVideoPlayer != null) {
            mainListVideoPlayer.mo81228Z();
        }
        this.f83037d = null;
    }

    /* renamed from: k */
    public void m89881k(long time) {
        MainListVideoPlayer mainListVideoPlayer = this.f83034a;
        if (mainListVideoPlayer != null) {
            if (mainListVideoPlayer.m102305J()) {
                this.f83034a.m102320c0(time);
            } else {
                this.f83034a.setSeekOnStart(time);
                this.f83034a.mo102327n0();
            }
        }
    }

    /* renamed from: l */
    public void m89882l(VideoData data, String videoName) {
        if (data == null) {
            return;
        }
        ProgressBar progressBar = this.f83035b;
        if (progressBar != null) {
            progressBar.setProgress(0);
            this.f83035b.setSecondaryProgress(0);
        }
        VideoItem videoItemM89874d = m89874d(videoName, data, AccountManager.m97946E().m97969F().getPuid());
        this.f83034a.m102526M2(videoItemM89874d, CacheConfig.noCache(), videoItemM89874d.getName());
        this.f83034a.m102476c3();
        this.f83034a.mo102327n0();
    }

    public void setHolder(C22513a holder) {
        this.f83036c = holder;
    }

    public void setMainVideoCallback(InterfaceC22508b callback) {
        this.f83037d = callback;
    }

    public MainZhiVideoPlayer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83038e = new C22507a();
        m89875e();
    }
}
