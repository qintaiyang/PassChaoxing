package com.chaoxing.mobile.player.web;

import android.os.Bundle;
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
import com.chaoxing.mobile.player.web.C20700a;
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
import java.util.ArrayList;
import java.util.List;
import p791nt.InterfaceC38010c;
import p998ut.InterfaceC40564b;
import tt.C40351b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WebVideoPlayerActivity extends BaseActivity {

    /* renamed from: a */
    public ListVideoPlayer f75997a;

    /* renamed from: b */
    public C41769g f75998b;

    /* renamed from: c */
    public C20700a f75999c;

    /* renamed from: d */
    public WebViewModel f76000d;

    /* renamed from: e */
    public List<VideoSeriesItem> f76001e = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerActivity$a */
    public class C20684a implements Observer<String> {
        public C20684a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String s11) {
            if (C26117w.m106865q(s11)) {
                return;
            }
            WebVideoPlayerActivity.this.f75997a.m102262V0(s11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerActivity$b */
    public class ViewOnClickListenerC20685b implements View.OnClickListener {
        public ViewOnClickListenerC20685b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebVideoPlayerActivity.this.f75998b.m168974y();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerActivity$c */
    public class C20686c implements InterfaceC38010c {
        public C20686c() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
            WebVideoPlayerActivity.this.f75998b.m168958C(!lock);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerActivity$d */
    public class ViewOnClickListenerC20687d implements View.OnClickListener {
        public ViewOnClickListenerC20687d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebVideoPlayerActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerActivity$e */
    public class C20688e implements InterfaceC2809b {
        public C20688e() {
        }

        @Override // au.InterfaceC2809b
        /* renamed from: a */
        public void mo2947a(VideoItem videoItem, int position) {
            String subtitleUrl = ((VideoSeriesItem) WebVideoPlayerActivity.this.f76001e.get(position)).getSubtitleUrl();
            if (C26117w.m106865q(subtitleUrl)) {
                return;
            }
            WebVideoPlayerActivity.this.f76000d.m81840c(WebVideoPlayerActivity.this.getApplicationContext(), subtitleUrl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerActivity$f */
    public class C20689f implements InterfaceC40564b {
        public C20689f() {
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: b */
        public void mo80645b() {
            WebVideoPlayerActivity.this.finish();
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: a */
        public void mo80644a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.web.WebVideoPlayerActivity$g */
    public class C20690g implements C20700a.c {
        public C20690g() {
        }

        @Override // com.chaoxing.mobile.player.web.C20700a.c
        /* renamed from: a */
        public void mo81817a(VideoSeriesInfo seriesInfo, List<VideoSeriesItem> videos) {
            if (videos == null) {
                return;
            }
            WebVideoPlayerActivity.this.f76001e.clear();
            WebVideoPlayerActivity.this.f76001e.addAll(videos);
            WebVideoPlayerActivity webVideoPlayerActivity = WebVideoPlayerActivity.this;
            List<VideoItem> listM81814b5 = webVideoPlayerActivity.m81814b5(webVideoPlayerActivity.f76001e);
            if (listM81814b5 == null || listM81814b5.isEmpty()) {
                return;
            }
            if (listM81814b5.size() == 1) {
                WebVideoPlayerActivity.this.f75997a.setCollectionButtonVisibility(false);
            }
            WebVideoPlayerActivity.this.f75997a.m102490c3(listM81814b5, CacheConfig.noCache());
            int playPosition = seriesInfo.getPlayPosition();
            WebVideoPlayerActivity.this.f75997a.setPlayingPosition(playPosition);
            String subtitleUrl = ((VideoSeriesItem) WebVideoPlayerActivity.this.f76001e.get(playPosition)).getSubtitleUrl();
            if (!C26117w.m106865q(subtitleUrl)) {
                WebVideoPlayerActivity.this.f76000d.m81840c(WebVideoPlayerActivity.this.getApplicationContext(), subtitleUrl);
            }
            WebVideoPlayerActivity.this.f75997a.mo102327n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b5 */
    public List<VideoItem> m81814b5(List<VideoSeriesItem> seriesItems) {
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
            if (clarityList.isEmpty()) {
                String videoUrl = !C26117w.m106865q(videoSeriesItem.getVideoUrl()) ? videoSeriesItem.getVideoUrl() : !C26117w.m106865q(videoSeriesItem.getM3u8Url()) ? videoSeriesItem.getM3u8Url() : "";
                ClarityItem clarityItem = new ClarityItem();
                clarityItem.setType(ClarityItem.f95263HD);
                clarityItem.setUrl(videoUrl);
                clarityItem.setClarityString(getString(C24946R.string.clarity_HD));
                clarityList.add(clarityItem);
            }
            videoAddress.setCarityList(clarityList);
            videoItem.setAddress(videoAddress);
            arrayList.add(videoItem);
        }
        return arrayList;
    }

    /* renamed from: c5 */
    private void m81815c5() {
        this.f75999c = new C20700a();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f75999c.m81845d(extras.getString("videoListString"), new C20690g());
    }

    private void initView() {
        this.f75997a = (ListVideoPlayer) findViewById(C8207R.id.lvPlayer);
        WebViewModel webViewModel = (WebViewModel) new ViewModelProvider(this).get(WebViewModel.class);
        this.f76000d = webViewModel;
        webViewModel.m81839b().observe(this, new C20684a());
        this.f75998b = new C41769g(this, this.f75997a);
        new C40351b().m163901j(4000).m163866J(true).m163895g(new ViewOnClickListenerC20687d()).m163909p(true).m163915v(true).m163912s(false).m163864H(false).m163911r(new C20686c()).m163877U(true).m163872P(true).m163869M(true).m163905l(new ViewOnClickListenerC20685b()).m163887c(this.f75997a, CacheConfig.noCache());
        this.f75997a.setRightTabListener(new C20688e());
        this.f75997a.setWifiDialogClickListener(new C20689f());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        C41769g c41769g = this.f75998b;
        if (c41769g != null && c41769g.m168965p() == 0) {
            this.f75997a.performClick();
        }
        this.f75997a.setVideoAllCallBack(null);
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31317j(getWindow(), -16777216, false);
        setContentView(C8207R.layout.layout_web_video_player);
        initView();
        m81815c5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f75997a.mo81228Z();
        C41769g c41769g = this.f75998b;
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
        this.f75997a.mo81229a();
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
        this.f75997a.mo81239n();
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
