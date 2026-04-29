package com.chaoxing.mobile.player.resource;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.player.resource.ResourceVideoPlayer;
import com.chaoxing.mobile.player.resource.model.PlayerViewModel;
import com.chaoxing.mobile.player.resource.model.VideoData;
import com.chaoxing.mobile.player.resource.view.CXVideoRightTab;
import com.chaoxing.mobile.player.web.model.VideoSeriesInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.connect.share.QzonePublish;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p791nt.C38014g;
import p791nt.C38016i;
import p791nt.InterfaceC38010c;
import tt.C40351b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourcePlayerActivity extends BaseActivity {

    /* renamed from: i */
    public static final String f75915i = "subscription";

    /* renamed from: j */
    public static final String f75916j = "opencource";

    /* renamed from: k */
    public static final String f75917k = "tittlevideo";

    /* renamed from: l */
    public static final String f75918l = "webapp";

    /* renamed from: m */
    public static final int f75919m = 2000;

    /* renamed from: a */
    public ResourceVideoPlayer f75920a;

    /* renamed from: b */
    public C41769g f75921b;

    /* renamed from: d */
    public VideoSeriesInfo f75923d;

    /* renamed from: e */
    public PlayerViewModel f75924e;

    /* renamed from: f */
    public CXVideoRightTab f75925f;

    /* renamed from: g */
    public boolean f75926g;

    /* renamed from: c */
    public Bundle f75922c = null;

    /* renamed from: h */
    public int f75927h = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$a */
    public class C20658a implements InterfaceC38010c {
        public C20658a() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$b */
    public class ViewOnClickListenerC20659b implements View.OnClickListener {
        public ViewOnClickListenerC20659b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourcePlayerActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$c */
    public class C20660c implements CXVideoRightTab.InterfaceC20680c {
        public C20660c() {
        }

        @Override // com.chaoxing.mobile.player.resource.view.CXVideoRightTab.InterfaceC20680c
        /* renamed from: a */
        public void mo81749a(VideoSeriesItem videoItem, int position) {
            ResourcePlayerActivity.this.f75924e.m81768g(ResourcePlayerActivity.this.f75923d);
            ResourcePlayerActivity.this.m81748u5(videoItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$d */
    public class C20661d implements Observer<C32518b<List<VideoSeriesItem>>> {
        public C20661d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<VideoSeriesItem>> apiResponse) {
            if (apiResponse.m132376g()) {
                ResourcePlayerActivity.this.m81746s5(apiResponse.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$e */
    public class C20662e implements Observer<C32518b<VideoData>> {
        public C20662e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<VideoData> apiResponse) {
            VideoData videoData;
            if (apiResponse.m132376g() && (videoData = apiResponse.f125855c) != null && videoData.getResult() == 1) {
                ResourcePlayerActivity.this.m81746s5(videoData.getItemList());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$f */
    public class C20663f implements Observer<List<VideoSeriesItem>> {
        public C20663f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<VideoSeriesItem> videoItems) {
            ResourcePlayerActivity.this.m81746s5(videoItems);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$g */
    public class C20664g implements Observer<Map<String, Object>> {

        /* renamed from: a */
        public final /* synthetic */ VideoSeriesItem f75934a;

        public C20664g(final VideoSeriesItem val$video) {
            this.f75934a = val$video;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Map<String, Object> map) {
            if (ResourcePlayerActivity.this.f75920a.getTvClarity() != null) {
                ResourcePlayerActivity.this.f75920a.getTvClarity().setVisibility(8);
            }
            String str = (String) map.get(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH);
            ResourcePlayerActivity.this.f75926g = ((Boolean) map.get("isEncrypt")).booleanValue();
            ResourcePlayerActivity.this.f75920a.mo102275h0("file://" + str, CacheConfig.noCache(), this.f75934a.getVideoName());
            ResourcePlayerActivity.this.m81747t5(this.f75934a);
            ResourcePlayerActivity.this.f75920a.mo102327n0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$h */
    public class C20665h implements ResourceVideoPlayer.InterfaceC20670c {
        public C20665h() {
        }

        public /* synthetic */ C20665h(ResourcePlayerActivity resourcePlayerActivity, C20658a c20658a) {
            this();
        }

        @Override // com.chaoxing.mobile.player.resource.ResourceVideoPlayer.InterfaceC20670c
        /* renamed from: a */
        public boolean mo81754a() {
            return ResourcePlayerActivity.this.f75925f.getSelectedPosition() >= ResourcePlayerActivity.this.f75925f.getVideoCount();
        }

        @Override // com.chaoxing.mobile.player.resource.ResourceVideoPlayer.InterfaceC20670c
        /* renamed from: b */
        public boolean mo81755b() {
            ResourcePlayerActivity.this.f75924e.m81768g(ResourcePlayerActivity.this.f75923d);
            int selectedPosition = ResourcePlayerActivity.this.f75925f.getSelectedPosition() + 1;
            if (selectedPosition >= ResourcePlayerActivity.this.f75925f.getVideoCount()) {
                return false;
            }
            ResourcePlayerActivity.this.f75925f.setSelectedPosition(selectedPosition);
            ResourcePlayerActivity.this.m81748u5(ResourcePlayerActivity.this.f75925f.m81798g(selectedPosition));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$i */
    public class C20666i extends C38016i {
        public C20666i() {
        }

        public /* synthetic */ C20666i(ResourcePlayerActivity resourcePlayerActivity, C20658a c20658a) {
            this();
        }

        @Override // p791nt.C38016i, p791nt.InterfaceC38015h
        /* renamed from: b */
        public void mo80710b(int progress, int currentPosition, int duration) {
            if (Math.abs(currentPosition - ResourcePlayerActivity.this.f75927h) >= 2000) {
                int videoCount = ResourcePlayerActivity.this.f75925f.getVideoCount();
                int selectedPosition = ResourcePlayerActivity.this.f75925f.getSelectedPosition();
                VideoSeriesItem videoSeriesItemM81798g = ResourcePlayerActivity.this.f75925f.m81798g(selectedPosition);
                videoSeriesItemM81798g.setModuleId(ResourcePlayerActivity.this.f75923d.getModuleId());
                ResourcePlayerActivity.this.f75924e.m81778q(videoSeriesItemM81798g, currentPosition, duration, videoCount, selectedPosition + 1);
                ResourcePlayerActivity.this.f75927h = currentPosition;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.ResourcePlayerActivity$j */
    public class C20667j extends C38014g {
        public C20667j() {
        }

        public /* synthetic */ C20667j(ResourcePlayerActivity resourcePlayerActivity, C20658a c20658a) {
            this();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            super.mo80637b(url, objects);
            ResourcePlayerActivity.this.f75924e.m81767f(ResourcePlayerActivity.this.f75926g);
        }
    }

    /* renamed from: u5 */
    public final void m81748u5(VideoSeriesItem video) {
        this.f75926g = false;
        String strM81771j = this.f75924e.m81771j(video);
        if (C26117w.m106865q(strM81771j) ? false : new File(strM81771j).exists()) {
            this.f75924e.m81766e(new File(strM81771j).getAbsolutePath()).observe(this, new C20664g(video));
            return;
        }
        this.f75920a.m102526M2(this.f75924e.m81763b(video), CacheConfig.noCache(), video.getVideoName());
        m81747t5(video);
        this.f75920a.mo102327n0();
    }

    private void initData() {
        this.f75924e = (PlayerViewModel) new ViewModelProvider(this).get(PlayerViewModel.class);
        Bundle extras = getIntent().getExtras();
        this.f75922c = extras;
        this.f75923d = (VideoSeriesInfo) extras.getParcelable("seriesInfo");
        String string = this.f75922c.getString("from");
        if (C26117w.m106852d("subscription", string)) {
            m81743l5();
            return;
        }
        if (C26117w.m106852d("opencource", string)) {
            m81741i5();
        } else if (C26117w.m106852d("tittlevideo", string)) {
            m81744n5();
        } else {
            m81742j5();
        }
    }

    private void initView() {
        this.f75920a = (ResourceVideoPlayer) findViewById(C8207R.id.lvPlayer);
        this.f75925f = m81745q5();
        C20658a c20658a = null;
        new C40351b().m163901j(4000).m163866J(true).m163895g(new ViewOnClickListenerC20659b()).m163909p(true).m163915v(true).m163912s(false).m163864H(false).m163911r(new C20658a()).m163877U(true).m163872P(false).m163868L(true).m163869M(true).m163892e0(new C20667j(this, c20658a)).m163898h0(new C20666i(this, c20658a)).m163885b(this.f75920a, CacheConfig.noCache());
        this.f75920a.setRightMenu(this.f75925f);
        this.f75920a.setPlayerLisener(new C20665h(this, c20658a));
    }

    /* renamed from: i5 */
    public final void m81741i5() {
        VideoSeriesInfo videoSeriesInfo = this.f75923d;
        if (videoSeriesInfo == null || C33960f.m137127c(videoSeriesInfo.getSeriesid())) {
            return;
        }
        String string = this.f75922c.getString("videoListUrl");
        if (C33960f.m137127c(string)) {
            return;
        }
        this.f75924e.m81772k(string, this, new C20662e());
    }

    /* renamed from: j5 */
    public final void m81742j5() {
        VideoSeriesInfo videoSeriesInfo = this.f75923d;
        if (videoSeriesInfo == null || C33960f.m137127c(videoSeriesInfo.getSeriesid())) {
            return;
        }
        this.f75924e.m81774m(this.f75923d.getSeriesid()).observe(this, new C20663f());
    }

    /* renamed from: l5 */
    public final void m81743l5() {
        VideoSeriesInfo videoSeriesInfo = this.f75923d;
        if (videoSeriesInfo == null || C33960f.m137127c(videoSeriesInfo.getSeriesid())) {
            return;
        }
        this.f75924e.m81775n(this.f75923d.getSeriesid(), this, new C20661d());
    }

    /* renamed from: n5 */
    public final void m81744n5() {
        VideoSeriesItem videoSeriesItem = (VideoSeriesItem) this.f75922c.getParcelable("playItem");
        ArrayList arrayList = new ArrayList();
        arrayList.add(videoSeriesItem);
        m81746s5(arrayList);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f75920a.mo81228Z();
        this.f75924e.m81767f(this.f75926g);
        super.onDestroy();
    }

    /* renamed from: q5 */
    public final CXVideoRightTab m81745q5() {
        CXVideoRightTab cXVideoRightTab = new CXVideoRightTab(getApplicationContext());
        cXVideoRightTab.setChangedListener(new C20660c());
        return cXVideoRightTab;
    }

    /* renamed from: s5 */
    public final void m81746s5(List<VideoSeriesItem> videoList) {
        if (videoList == null || videoList.isEmpty()) {
            return;
        }
        VideoData videoData = new VideoData();
        videoData.setItemList(videoList);
        videoData.setVideo(this.f75923d);
        int iM81773l = this.f75924e.m81773l(getIntent().getIntExtra("position", 0), this.f75923d);
        if (iM81773l > videoList.size()) {
            iM81773l = videoList.size();
        }
        int i11 = iM81773l - 1;
        this.f75925f.setDataList(videoData);
        this.f75925f.setSelectedPosition(i11);
        m81748u5(videoList.get(i11));
    }

    /* renamed from: t5 */
    public final void m81747t5(VideoSeriesItem video) {
        this.f75920a.setSeekOnStart(this.f75924e.m81765d(video, this.f75925f.getSelectedPosition() + 1, this.f75923d.getTitle()));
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
        setContentView(C8207R.layout.layout_resource_player);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f75920a.m102308M()) {
            this.f75920a.mo81229a();
        }
        int videoCount = this.f75925f.getVideoCount();
        int selectedPosition = this.f75925f.getSelectedPosition();
        VideoSeriesItem videoSeriesItemM81798g = this.f75925f.m81798g(selectedPosition);
        videoSeriesItemM81798g.setModuleId(this.f75923d.getModuleId());
        int currentPositionWhenPlaying = this.f75920a.getCurrentPositionWhenPlaying();
        int duration = this.f75920a.getDuration();
        if (this.f75920a.getCurrentState() == 6) {
            currentPositionWhenPlaying = this.f75920a.getDuration();
        }
        this.f75924e.m81778q(videoSeriesItemM81798g, currentPositionWhenPlaying, duration, videoCount, selectedPosition + 1);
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
        this.f75920a.mo81239n();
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
