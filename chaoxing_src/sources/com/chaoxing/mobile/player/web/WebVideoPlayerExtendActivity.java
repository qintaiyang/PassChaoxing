package com.chaoxing.mobile.player.web;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import au.InterfaceC2809b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.player.dot.DotViewModel;
import com.chaoxing.mobile.player.dot.SubjectDotType;
import com.chaoxing.mobile.player.web.C20700a;
import com.chaoxing.mobile.player.web.model.VideoSeriesExtendInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.ListVideoPlayer;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p791nt.C38014g;
import p791nt.InterfaceC38010c;
import tt.C40351b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WebVideoPlayerExtendActivity extends BaseActivity {

    /* renamed from: b */
    public ListVideoPlayer f76010b;

    /* renamed from: c */
    public C41769g f76011c;

    /* renamed from: d */
    public C20700a f76012d;

    /* renamed from: e */
    public WebViewModel f76013e;

    /* renamed from: f */
    public DotViewModel f76014f;

    /* renamed from: h */
    public VideoSeriesExtendInfo f76016h;

    /* renamed from: a */
    public final int f76009a = 5000;

    /* renamed from: g */
    public List<VideoSeriesItem> f76015g = new ArrayList();

    /* renamed from: i */
    public String f76017i = "";

    /* renamed from: j */
    public Handler f76018j = new Handler();

    /* renamed from: k */
    public Runnable f76019k = new RunnableC20697g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$a */
    public class C20691a implements Observer<String> {
        public C20691a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String s11) {
            if (C26117w.m106865q(s11)) {
                return;
            }
            WebVideoPlayerExtendActivity.this.f76010b.m102262V0(s11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$b */
    public class ViewOnClickListenerC20692b implements View.OnClickListener {
        public ViewOnClickListenerC20692b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebVideoPlayerExtendActivity.this.f76011c.m168974y();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$c */
    public class C20693c implements InterfaceC38010c {
        public C20693c() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
            WebVideoPlayerExtendActivity.this.f76011c.m168958C(!lock);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$d */
    public class ViewOnClickListenerC20694d implements View.OnClickListener {
        public ViewOnClickListenerC20694d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebVideoPlayerExtendActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$e */
    public class C20695e implements InterfaceC2809b {
        public C20695e() {
        }

        @Override // au.InterfaceC2809b
        /* renamed from: a */
        public void mo2947a(VideoItem videoItem, int position) {
            String subtitleUrl = ((VideoSeriesItem) WebVideoPlayerExtendActivity.this.f76015g.get(position)).getSubtitleUrl();
            if (!C26117w.m106865q(subtitleUrl)) {
                WebVideoPlayerExtendActivity.this.f76013e.m81840c(WebVideoPlayerExtendActivity.this.getApplicationContext(), subtitleUrl);
            }
            WebVideoPlayerExtendActivity webVideoPlayerExtendActivity = WebVideoPlayerExtendActivity.this;
            webVideoPlayerExtendActivity.f76017i = ((VideoSeriesItem) webVideoPlayerExtendActivity.f76015g.get(position)).getVideoId();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$f */
    public class C20696f implements C20700a.c {
        public C20696f() {
        }

        @Override // com.chaoxing.mobile.player.web.C20700a.c
        /* renamed from: a */
        public void mo81817a(VideoSeriesInfo seriesInfo, List<VideoSeriesItem> videos) {
            if (videos == null) {
                return;
            }
            VideoSeriesExtendInfo videoSeriesExtendInfo = (VideoSeriesExtendInfo) seriesInfo;
            WebVideoPlayerExtendActivity.this.f76016h = videoSeriesExtendInfo;
            WebVideoPlayerExtendActivity.this.f76015g.clear();
            WebVideoPlayerExtendActivity.this.f76015g.addAll(videos);
            WebVideoPlayerExtendActivity webVideoPlayerExtendActivity = WebVideoPlayerExtendActivity.this;
            List<VideoItem> listM81830j5 = webVideoPlayerExtendActivity.m81830j5(webVideoPlayerExtendActivity.f76015g);
            if (listM81830j5 == null || listM81830j5.isEmpty()) {
                return;
            }
            if (listM81830j5.size() == 1) {
                WebVideoPlayerExtendActivity.this.f76010b.setCollectionButtonVisibility(false);
            }
            WebVideoPlayerExtendActivity.this.f76010b.m102490c3(listM81830j5, CacheConfig.noCache());
            int playPosition = videoSeriesExtendInfo.getPlayPosition();
            WebVideoPlayerExtendActivity webVideoPlayerExtendActivity2 = WebVideoPlayerExtendActivity.this;
            webVideoPlayerExtendActivity2.f76017i = ((VideoSeriesItem) webVideoPlayerExtendActivity2.f76015g.get(playPosition)).getVideoId();
            WebVideoPlayerExtendActivity.this.f76010b.setPlayingPosition(playPosition);
            String subtitleUrl = ((VideoSeriesItem) WebVideoPlayerExtendActivity.this.f76015g.get(playPosition)).getSubtitleUrl();
            if (!C26117w.m106865q(subtitleUrl)) {
                WebVideoPlayerExtendActivity.this.f76013e.m81840c(WebVideoPlayerExtendActivity.this.getApplicationContext(), subtitleUrl);
            }
            WebVideoPlayerExtendActivity.this.f76010b.mo102327n0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$g */
    public class RunnableC20697g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20697g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            WebVideoPlayerExtendActivity.this.m81834q5();
            WebVideoPlayerExtendActivity.this.f76018j.postDelayed(WebVideoPlayerExtendActivity.this.f76019k, 5000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity$h */
    public class C20698h extends C38014g {
        public C20698h() {
        }

        public /* synthetic */ C20698h(WebVideoPlayerExtendActivity webVideoPlayerExtendActivity, C20691a c20691a) {
            this();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: D */
        public void mo80944D(String url, Object... objects) {
            super.mo80944D(url, objects);
            WebVideoPlayerExtendActivity.this.m81836t5();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            super.mo80637b(url, objects);
            WebVideoPlayerExtendActivity.this.m81836t5();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            super.mo80640h(url, objects);
            WebVideoPlayerExtendActivity.this.m81835s5();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: i */
        public void mo80945i(String url, Object... objects) {
            super.mo80945i(url, objects);
            WebVideoPlayerExtendActivity.this.m81836t5();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: r */
        public void mo80949r(String url, Object... objects) {
            super.mo80949r(url, objects);
            WebVideoPlayerExtendActivity.this.m81835s5();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: x */
        public void mo80951x(String url, Object... objects) {
            super.mo80951x(url, objects);
            WebVideoPlayerExtendActivity.this.m81836t5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public List<VideoItem> m81830j5(List<VideoSeriesItem> seriesItems) {
        if (seriesItems == null || seriesItems.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (VideoSeriesItem videoSeriesItem : seriesItems) {
            VideoItem videoItem = new VideoItem((String) null);
            videoItem.setName(videoSeriesItem.getVideoName());
            VideoAddress videoAddress = new VideoAddress();
            List<ClarityItem> clarityList = videoSeriesItem.getClarityList();
            if (clarityList == null) {
                clarityList = new ArrayList<>();
            }
            if (clarityList.isEmpty() && !C26117w.m106865q(videoSeriesItem.getVideoUrl())) {
                ClarityItem clarityItem = new ClarityItem();
                clarityItem.setType(ClarityItem.f95263HD);
                clarityItem.setUrl(videoSeriesItem.getVideoUrl());
                clarityItem.setClarityString(getString(C24946R.string.clarity_HD));
                clarityList.add(clarityItem);
            }
            videoAddress.setCarityList(clarityList);
            videoItem.setAddress(videoAddress);
            arrayList.add(videoItem);
        }
        return arrayList;
    }

    private void initView() {
        this.f76010b = (ListVideoPlayer) findViewById(C8207R.id.lvPlayer);
        this.f76013e = (WebViewModel) new ViewModelProvider(this).get(WebViewModel.class);
        this.f76014f = (DotViewModel) new ViewModelProvider(this).get(DotViewModel.class);
        this.f76013e.m81839b().observe(this, new C20691a());
        this.f76011c = new C41769g(this, this.f76010b);
        new C40351b().m163901j(4000).m163866J(true).m163895g(new ViewOnClickListenerC20694d()).m163909p(true).m163915v(true).m163912s(false).m163864H(false).m163911r(new C20693c()).m163877U(true).m163872P(true).m163905l(new ViewOnClickListenerC20692b()).m163892e0(new C20698h(this, null)).m163869M(true).m163887c(this.f76010b, CacheConfig.noCache());
        this.f76010b.setRightTabListener(new C20695e());
    }

    /* renamed from: n5 */
    private void m81831n5() {
        this.f76012d = new C20700a();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f76012d.m81844c(extras.getString("videoListString"), new C20696f());
    }

    /* renamed from: u5 */
    private void m81832u5(String objectId) {
        C18599q.m73237z(this, null, 11, objectId, null, false, true, true, true, false, null, false, -1, "", null, null, "", "", "", C10883e.f36854f0);
    }

    /* renamed from: l5 */
    public final void m81833l5(int type) {
        this.f76014f.m81729b(this.f76016h, this.f76017i, this.f76010b.getDuration() / 1000, type);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C41769g c41769g = this.f76011c;
        if (c41769g != null && c41769g.m168965p() == 0) {
            this.f76010b.performClick();
        }
        this.f76010b.setVideoAllCallBack(null);
        super.onBackPressed();
    }

    /* renamed from: q5 */
    public final void m81834q5() {
        m81833l5(SubjectDotType.TYPE_PLAYING.ordinal());
    }

    /* renamed from: s5 */
    public final void m81835s5() {
        m81833l5(SubjectDotType.TYPE_START.ordinal());
        this.f76018j.postDelayed(this.f76019k, 5000L);
    }

    /* renamed from: t5 */
    public final void m81836t5() {
        m81833l5(SubjectDotType.TYPE_STOP.ordinal());
        this.f76018j.removeCallbacksAndMessages(null);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31317j(getWindow(), -16777216, false);
        setContentView(C8207R.layout.layout_web_video_player);
        initView();
        m81831n5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f76010b.mo81228Z();
        C41769g c41769g = this.f76011c;
        if (c41769g != null) {
            c41769g.m168973x();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f76010b.mo81229a();
        if (this.f76010b.m102307L()) {
            m81836t5();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f76010b.mo81239n();
        if (this.f76010b.m102305J()) {
            m81835s5();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
