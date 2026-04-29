package com.chaoxing.mobile.player.course;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateFormat;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.exam.collect.C12177a;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.player.C20334a;
import com.chaoxing.mobile.player.course.LineAndClarityView;
import com.chaoxing.mobile.player.course.model.CommiteProgressType;
import com.chaoxing.mobile.player.course.model.CourseDotRes;
import com.chaoxing.mobile.player.course.model.CoursePlayerData;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.mobile.player.course.model.NextPlayerVideo;
import com.chaoxing.mobile.player.course.model.TestItem;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;
import com.chaoxing.mobile.player.course.view.AudioView;
import com.chaoxing.mobile.player.course.view.VideoTestView;
import com.chaoxing.mobile.player.course.viewmodel.CourseViewModel;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.share.QzonePublish;
import ie.C33960f;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1082xd.C41380a;
import p20.C38875b;
import p20.C38876c;
import p540e9.SharedPreferencesC32779b;
import p620ha.C33617e;
import p694jt.AbstractC35199a;
import p791nt.C38014g;
import p791nt.C38016i;
import p791nt.InterfaceC38008a;
import p791nt.InterfaceC38010c;
import p791nt.InterfaceC38017j;
import p878q9.C39258a;
import p879qb.C39271f;
import p961t9.C40262a;
import p963tb.C40266a;
import p998ut.InterfaceC40564b;
import r40.InterfaceC39432g;
import tt.C40351b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CoursePlayerActivity extends BaseActivity {

    /* renamed from: I */
    public static final int f75219I = 35191;

    /* renamed from: J */
    public static final int f75220J = 0;

    /* renamed from: K */
    public static final int f75221K = 1;

    /* renamed from: L */
    public static final int f75222L = 2000;

    /* renamed from: A */
    public TestItem f75223A;

    /* renamed from: B */
    public CourseLanguageDataSource f75224B;

    /* renamed from: a */
    public CourseVideoPlayer f75231a;

    /* renamed from: b */
    public LineAndClarityView f75232b;

    /* renamed from: c */
    public AudioView f75233c;

    /* renamed from: d */
    public VideoTestView f75234d;

    /* renamed from: e */
    public CourseViewModel f75235e;

    /* renamed from: f */
    public BroadcastReceiver f75236f;

    /* renamed from: g */
    public BroadcastReceiver f75237g;

    /* renamed from: h */
    public CustomerDialog f75238h;

    /* renamed from: i */
    public String f75239i;

    /* renamed from: l */
    public String f75242l;

    /* renamed from: o */
    public String f75245o;

    /* renamed from: p */
    public int f75246p;

    /* renamed from: r */
    public CourseVideo f75248r;

    /* renamed from: t */
    public int f75250t;

    /* renamed from: u */
    public int f75251u;

    /* renamed from: v */
    public String f75252v;

    /* renamed from: j */
    public boolean f75240j = false;

    /* renamed from: k */
    public int f75241k = 0;

    /* renamed from: m */
    public int f75243m = 0;

    /* renamed from: n */
    public int f75244n = 0;

    /* renamed from: q */
    public int f75247q = 0;

    /* renamed from: s */
    public boolean f75249s = false;

    /* renamed from: w */
    public int f75253w = -1;

    /* renamed from: x */
    public Handler f75254x = new Handler(Looper.getMainLooper());

    /* renamed from: y */
    public InterfaceC38008a f75255y = new C20426j0();

    /* renamed from: z */
    public boolean f75256z = false;

    /* renamed from: C */
    public int f75225C = -1;

    /* renamed from: D */
    public int f75226D = 3;

    /* renamed from: E */
    public C39271f.f f75227E = new C20442u();

    /* renamed from: F */
    public InterfaceC20561j f75228F = new C20408a0();

    /* renamed from: G */
    public InterfaceC40564b f75229G = new C20410b0();

    /* renamed from: H */
    public boolean f75230H = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$a */
    public class C20407a implements C12177a.b {
        public C20407a() {
        }

        @Override // com.chaoxing.mobile.exam.collect.C12177a.b
        /* renamed from: a */
        public void mo46968a() {
            if (FaceCollectManager.m46881Z().m46940l0(System.currentTimeMillis())) {
                FaceCollectManager.m46881Z().m46953y0(false);
                CoursePlayerActivity coursePlayerActivity = CoursePlayerActivity.this;
                coursePlayerActivity.m80906h7(coursePlayerActivity.f75252v);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$a0 */
    public class C20408a0 implements InterfaceC20561j {
        public C20408a0() {
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: a */
        public void mo80923a() {
            CoursePlayerActivity coursePlayerActivity = CoursePlayerActivity.this;
            coursePlayerActivity.f75247q = coursePlayerActivity.f75231a.getCurrentPositionWhenPlaying();
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: c */
        public void mo80925c(boolean canTrace, int playTime) {
            if (canTrace) {
                if (playTime < 0) {
                    playTime = 0;
                }
                CoursePlayerActivity.this.m80874C6(playTime);
            }
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: b */
        public void mo80924b(long time) {
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: d */
        public void mo80926d() {
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: e */
        public void mo80927e() {
        }

        @Override // com.chaoxing.mobile.player.course.InterfaceC20561j
        /* renamed from: f */
        public void mo80928f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$b */
    public class RunnableC20409b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20409b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FaceCollectManager faceCollectManagerM46881Z = FaceCollectManager.m46881Z();
            String str = CoursePlayerActivity.this.f75245o;
            CoursePlayerActivity coursePlayerActivity = CoursePlayerActivity.this;
            faceCollectManagerM46881Z.m46925V(2, str, 1, coursePlayerActivity, coursePlayerActivity.f75248r.getCaptureConfig());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$b0 */
    public class C20410b0 implements InterfaceC40564b {
        public C20410b0() {
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: a */
        public void mo80644a() {
            CoursePlayerActivity.this.m80882H6();
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: b */
        public void mo80645b() {
            CoursePlayerActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$c */
    public class C20411c implements Observer<Result> {
        public C20411c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result == null || result.getStatus() != 1) {
                CoursePlayerActivity.this.m80883I7();
            } else {
                CoursePlayerActivity.this.m80888M7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$c0 */
    public class C20412c0 implements VideoTestView.InterfaceC20583c {
        public C20412c0() {
        }

        @Override // com.chaoxing.mobile.player.course.view.VideoTestView.InterfaceC20583c
        /* renamed from: a */
        public void mo80930a() {
            CoursePlayerActivity.this.f75231a.getUpperView().removeAllViews();
            CoursePlayerActivity.this.m80820O7();
        }

        @Override // com.chaoxing.mobile.player.course.view.VideoTestView.InterfaceC20583c
        /* renamed from: b */
        public void mo80931b(TestItem test, List<String> answerList) {
            CoursePlayerActivity.this.m80879F7(test);
            if (C26117w.m106852d(ChapterDetailActivity.f21979P, CoursePlayerActivity.this.f75239i)) {
                CoursePlayerActivity.this.m80912r7(test, answerList);
            }
        }

        @Override // com.chaoxing.mobile.player.course.view.VideoTestView.InterfaceC20583c
        /* renamed from: j */
        public void mo80932j() {
            CoursePlayerActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$d */
    public class C20413d implements Observer<Result> {
        public C20413d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result == null || result.getStatus() != 1 || CoursePlayerActivity.this.f75231a == null) {
                return;
            }
            CoursePlayerActivity.this.f75231a.setDefaultSubTitles((String) result.getData());
            CoursePlayerActivity.this.f75231a.m102262V0((String) result.getData());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$d0 */
    public class DialogInterfaceOnClickListenerC20414d0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TestItem f75263a;

        public DialogInterfaceOnClickListenerC20414d0(final TestItem val$test) {
            this.f75263a = val$test;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.m80889N6(this.f75263a.getErrorBackTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$e */
    public class C20415e implements InterfaceC22118e {
        public C20415e() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerActivity.this.m80902c7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$e0 */
    public class C20416e0 implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ TestItem f75266a;

        /* renamed from: b */
        public final /* synthetic */ List f75267b;

        public C20416e0(final TestItem val$test, final List val$answerList) {
            this.f75266a = val$test;
            this.f75267b = val$answerList;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerActivity.this.m80912r7(this.f75266a, this.f75267b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$f */
    public class C20417f implements InterfaceC22118e {
        public C20417f() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerActivity.this.m80903e7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$f0 */
    public class C20418f0 implements Observer<NextPlayerVideo> {
        public C20418f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NextPlayerVideo courseVideo) {
            if (courseVideo != null) {
                if (courseVideo.getNextvideo() != 1) {
                    C6518a.m23606k(CoursePlayerActivity.this, courseVideo.getMsg()).m23623s();
                } else if (courseVideo.getCourseVideo() != null) {
                    CoursePlayerActivity.this.m80908k7(courseVideo.getCourseVideo());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$g */
    public class C20419g implements Observer<Map<String, Object>> {
        public C20419g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Map<String, Object> map) {
            if (CoursePlayerActivity.this.f75231a.getTvClarity() != null) {
                CoursePlayerActivity.this.f75231a.getTvClarity().setVisibility(8);
            }
            String str = (String) map.get(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH);
            CoursePlayerActivity.this.f75240j = ((Boolean) map.get("isEncrypt")).booleanValue();
            CoursePlayerActivity.this.f75231a.mo102275h0("file://" + str, CacheConfig.noCache(), CoursePlayerActivity.this.f75235e.m81527u().getTitle());
            CoursePlayerActivity.this.f75231a.mo102327n0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$g0 */
    public class ViewOnClickListenerC20420g0 implements View.OnClickListener {
        public ViewOnClickListenerC20420g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C33960f.m137134j(1000L)) {
                CoursePlayerActivity.this.m80891P7();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$h */
    public class C20421h implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ int f75273a;

        /* renamed from: b */
        public final /* synthetic */ int f75274b;

        /* renamed from: c */
        public final /* synthetic */ int f75275c;

        public C20421h(final int val$type, final int val$progress, final int val$startDragTime) {
            this.f75273a = val$type;
            this.f75274b = val$progress;
            this.f75275c = val$startDragTime;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerActivity.this.m80876E6(this.f75273a, this.f75274b, this.f75275c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$h0 */
    public class ViewOnClickListenerC20422h0 implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$h0$a */
        public class a implements InterfaceC38017j {
            public a() {
            }

            @Override // p791nt.InterfaceC38017j
            /* renamed from: a */
            public void mo69072a(Bitmap bitmap) {
                if (bitmap != null) {
                    CoursePlayerActivity.this.m80866u7(bitmap);
                }
            }
        }

        public ViewOnClickListenerC20422h0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerActivity.this.f75231a.m102527N2(new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$i */
    public class C20423i implements Observer<CourseDotRes> {
        public C20423i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseDotRes result) throws Resources.NotFoundException {
            CoursePlayerActivity.this.m80880G6(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$i0 */
    public class ViewOnClickListenerC20424i0 implements View.OnClickListener {
        public ViewOnClickListenerC20424i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerActivity.this.m80898W6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$j */
    public class C20425j implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f75281a;

        public C20425j(final String val$url) {
            this.f75281a = val$url;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CoursePlayerActivity.this.m80878F6(this.f75281a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$j0 */
    public class C20426j0 implements InterfaceC38008a {
        public C20426j0() {
        }

        @Override // p791nt.InterfaceC38008a
        /* renamed from: a */
        public void mo80937a(ClarityItem clarityItem) {
            CoursePlayerActivity coursePlayerActivity = CoursePlayerActivity.this;
            coursePlayerActivity.f75243m = coursePlayerActivity.f75232b.getSelectLinePosition();
            CoursePlayerActivity coursePlayerActivity2 = CoursePlayerActivity.this;
            coursePlayerActivity2.f75244n = coursePlayerActivity2.f75232b.getSelectClarityPosition();
            int currentState = CoursePlayerActivity.this.f75231a.getCurrentState();
            if (CoursePlayerActivity.this.f75246p != currentState && CoursePlayerActivity.this.f75231a.m102308M()) {
                CoursePlayerActivity.this.m80882H6();
            }
            CoursePlayerActivity.this.f75246p = currentState;
        }

        @Override // p791nt.InterfaceC38008a
        /* renamed from: b */
        public void mo80938b(ClarityItem clarityItem) {
            CoursePlayerActivity.this.f75232b.setSelectLinePosition(CoursePlayerActivity.this.f75243m);
            CoursePlayerActivity.this.f75232b.setSelectClarityPosition(CoursePlayerActivity.this.f75244n);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$k */
    public class C20427k implements InterfaceC38010c {
        public C20427k() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$k0 */
    public class C20428k0 implements LineAndClarityView.InterfaceC20523c {
        public C20428k0() {
        }

        @Override // com.chaoxing.mobile.player.course.LineAndClarityView.InterfaceC20523c
        /* renamed from: a */
        public void mo80939a(VideoLineBean bean) {
            if (bean == null) {
                return;
            }
            SharedPreferencesC32779b.m133260k(CoursePlayerActivity.this, LineAndClarityView.f75511g + AccountManager.m97946E().m97969F().getPuid()).edit().putInt(LineAndClarityView.f75512h, bean.getNetworkType()).apply();
            if (CoursePlayerActivity.this.f75231a.m102307L() || CoursePlayerActivity.this.f75231a.m102308M()) {
                CoursePlayerActivity.this.f75231a.m102532v2(CoursePlayerActivity.this.m80913t6(bean));
            } else {
                CoursePlayerActivity.this.m80909m7(bean);
            }
            CoursePlayerActivity.this.f75231a.getTvClarity().setText(bean.getPx());
            CoursePlayerActivity coursePlayerActivity = CoursePlayerActivity.this;
            coursePlayerActivity.f75246p = coursePlayerActivity.f75231a.getCurrentState();
            if (bean.getSourcetype() == 1) {
                CoursePlayerActivity.this.m80899X6();
                CoursePlayerActivity.this.f75231a.setShowCenterPlayButton(false);
            } else {
                CoursePlayerActivity.this.f75231a.setShowCenterPlayButton(true);
                CoursePlayerActivity.this.f75231a.getSelfLayout().removeAllViews();
                CoursePlayerActivity.this.f75231a.getSelfLayout().setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$l */
    public class C20429l implements Observer<CourseDotRes> {
        public C20429l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseDotRes result) throws Resources.NotFoundException {
            CoursePlayerActivity.this.m80880G6(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$l0 */
    public class C20430l0 implements AudioView.InterfaceC20574b {
        public C20430l0() {
        }

        @Override // com.chaoxing.mobile.player.course.view.AudioView.InterfaceC20574b
        /* renamed from: a */
        public void mo80941a() {
            CoursePlayerActivity.this.m80914u6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$m */
    public class ViewOnClickListenerC20431m implements View.OnClickListener {
        public ViewOnClickListenerC20431m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerActivity.this.f75231a.setTopbarVisibility(true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$m0 */
    public class C20432m0 implements Observer<CourseVideo> {
        public C20432m0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseVideo video) {
            CoursePlayerActivity.this.m80908k7(video);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$n */
    public class DialogInterfaceOnClickListenerC20433n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20433n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$n0 */
    public class C20434n0 extends C38016i {
        public C20434n0() {
        }

        public /* synthetic */ C20434n0(CoursePlayerActivity coursePlayerActivity, C20427k c20427k) {
            this();
        }

        @Override // p791nt.C38016i, p791nt.InterfaceC38015h
        /* renamed from: b */
        public void mo80710b(int progress, int currentPosition, int duration) {
            CoursePlayerActivity.this.m80917w6(currentPosition, duration);
            List<TestItem> listM81500K = CoursePlayerActivity.this.f75235e.m81500K(currentPosition, CoursePlayerActivity.this.f75250t, CoursePlayerActivity.this.f75223A);
            if (C33960f.m137141q(listM81500K)) {
                Iterator<TestItem> it = listM81500K.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TestItem next = it.next();
                    if (next != null && !next.isFinished()) {
                        CoursePlayerActivity.this.f75235e.m81512W(next);
                        CoursePlayerActivity.this.m80818N7();
                        if ("QUIZ".equals(next.getStyle())) {
                            if (C33960f.m137137m(next.getUrl())) {
                                CoursePlayerActivity.this.m80907i7(next);
                            } else {
                                CoursePlayerActivity.this.m80900Y6();
                                CoursePlayerActivity.this.f75234d.setTestData(next);
                                CoursePlayerActivity.this.f75231a.getUpperView().removeAllViews();
                                CoursePlayerActivity.this.f75231a.setUpperView(CoursePlayerActivity.this.f75234d);
                            }
                        } else if (C33960f.m137137m(next.getUrl())) {
                            CoursePlayerActivity.this.m80907i7(next);
                        }
                    }
                }
            }
            if (Math.abs(currentPosition - CoursePlayerActivity.this.f75241k) >= 2000) {
                CoursePlayerActivity.this.f75235e.m81514Y(CoursePlayerActivity.this.getApplicationContext(), currentPosition, CoursePlayerActivity.this.f75231a.getLastPlayedProgressMax());
                CoursePlayerActivity.this.f75241k = currentPosition;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$o */
    public class DialogInterfaceOnClickListenerC20435o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f75292a;

        public DialogInterfaceOnClickListenerC20435o(final String val$url) {
            this.f75292a = val$url;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.m80837b6(CoursePlayerActivity.this);
            CoursePlayerActivity.this.m80878F6(this.f75292a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$o0 */
    public class C20436o0 extends C38014g {
        public C20436o0() {
        }

        public /* synthetic */ C20436o0(CoursePlayerActivity coursePlayerActivity, C20427k c20427k) {
            this();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: C */
        public void mo80943C(String url, Object... objects) {
            if (CoursePlayerActivity.this.f75231a.m102307L()) {
                CoursePlayerActivity.this.m80887L6();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: D */
        public void mo80944D(String url, Object... objects) {
            CoursePlayerActivity.this.m80887L6();
            FaceCollectManager.m46881Z().m46908A0(System.currentTimeMillis());
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            CoursePlayerActivity.this.m80877E7();
            CoursePlayerActivity.this.m80885K6();
            CoursePlayerActivity coursePlayerActivity = CoursePlayerActivity.this;
            coursePlayerActivity.f75243m = coursePlayerActivity.f75232b.getSelectLinePosition();
            CoursePlayerActivity coursePlayerActivity2 = CoursePlayerActivity.this;
            coursePlayerActivity2.f75244n = coursePlayerActivity2.f75232b.getSelectClarityPosition();
            if (CoursePlayerActivity.this.f75231a.getWriteNoteButton() != null) {
                CoursePlayerActivity.this.f75231a.getWriteNoteButton().setVisibility(0);
            }
            CoursePlayerActivity.this.f75231a.getShotScreenButton().setVisibility(0);
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: i */
        public void mo80945i(String url, Object... objects) {
            CoursePlayerActivity.this.m80887L6();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: k */
        public void mo80946k(String url, Object... objects) {
            CoursePlayerActivity.this.m80875D6(CommiteProgressType.TYPE_START.ordinal(), 0);
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: l */
        public void mo80947l(String url, Object... objects) {
            if (objects == null || objects.length <= 0) {
                return;
            }
            CoursePlayerActivity.this.f75247q = ((Integer) objects[0]).intValue();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: n */
        public void mo80948n(String url, Object... objects) {
            if (objects == null || objects.length <= 0) {
                return;
            }
            int iIntValue = ((Integer) objects[0]).intValue();
            if (((Boolean) objects[1]).booleanValue()) {
                CoursePlayerActivity.this.m80874C6(iIntValue);
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: r */
        public void mo80949r(String url, Object... objects) {
            CoursePlayerActivity.this.m80882H6();
            CoursePlayerActivity.this.m80920y6();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: v */
        public void mo80950v(String url, Object... objects) {
            if (objects == null || objects.length <= 0) {
                return;
            }
            int iIntValue = ((Integer) objects[0]).intValue();
            if (((Boolean) objects[1]).booleanValue()) {
                CoursePlayerActivity.this.m80874C6(iIntValue);
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: x */
        public void mo80951x(String url, Object... objects) {
            CoursePlayerActivity.this.m80882H6();
            CoursePlayerActivity.this.m80920y6();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            boolean z11;
            C20334a.m80572d().m80573c();
            C6335d.m22919d().m23008u().mo22905d(CoursePlayerActivity.this.m80823S6(), "remove_complete_" + CoursePlayerActivity.this.m80894T6());
            int duration = CoursePlayerActivity.this.f75231a.getDuration();
            List<TestItem> listM81500K = CoursePlayerActivity.this.f75235e.m81500K(duration, CoursePlayerActivity.this.f75250t, CoursePlayerActivity.this.f75223A);
            if (C33960f.m137141q(listM81500K)) {
                for (TestItem testItem : listM81500K) {
                    if (testItem != null && !testItem.isFinished()) {
                        CoursePlayerActivity.this.f75235e.m81512W(testItem);
                        if (C33960f.m137137m(testItem.getUrl())) {
                            CoursePlayerActivity.this.m80818N7();
                            CoursePlayerActivity.this.m80907i7(testItem);
                            z11 = false;
                            break;
                        }
                    }
                }
                z11 = true;
            } else {
                z11 = true;
            }
            CoursePlayerActivity.this.m80876E6(CommiteProgressType.TYPE_COMPLETE.ordinal(), duration, 0);
            CoursePlayerActivity.this.m80916v7();
            if (CoursePlayerActivity.this.f75248r.getVideoAutoPlay() == 1) {
                if (z11) {
                    CoursePlayerActivity.this.m80918x6();
                } else {
                    CoursePlayerActivity.this.f75235e.m81510U(true);
                }
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            C20334a.m80572d().m80573c();
            C6335d.m22919d().m23008u().mo22905d(CoursePlayerActivity.this.m80823S6(), "remove_error_" + CoursePlayerActivity.this.m80894T6());
            if (!C26117w.m106865q(url)) {
                Uri uri = Uri.parse(url);
                if (uri.getScheme() != null) {
                    if (uri.getScheme().equals("http") || uri.getScheme().equals("https")) {
                        CoursePlayerActivity.this.m80881G7();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$p */
    public class DialogInterfaceOnClickListenerC20437p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20437p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$q */
    public class DialogInterfaceOnClickListenerC20438q implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20438q() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.f75232b.setSelectLinePosition(CoursePlayerActivity.this.f75232b.getSelectLinePosition() + 1);
            VideoLineBean currentClarity = CoursePlayerActivity.this.f75232b.getCurrentClarity();
            if (currentClarity != null) {
                CoursePlayerActivity.this.m80909m7(currentClarity);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$r */
    public class DialogInterfaceOnClickListenerC20439r implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20439r() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$s */
    public class DialogInterfaceOnClickListenerC20440s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20440s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$t */
    public class C20441t implements C20334a.c {
        public C20441t() {
        }

        @Override // com.chaoxing.mobile.player.C20334a.c
        /* renamed from: a */
        public void mo80577a() {
            CoursePlayerActivity.this.m80873B6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$u */
    public class C20442u implements C39271f.f {
        public C20442u() {
        }

        @Override // p879qb.C39271f.f
        /* renamed from: a */
        public void mo25901a(String msg) throws Resources.NotFoundException {
            CoursePlayerActivity.this.m80905g7(msg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$v */
    public class ViewOnClickListenerC20443v implements View.OnClickListener {
        public ViewOnClickListenerC20443v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CoursePlayerActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$w */
    public class DialogInterfaceOnClickListenerC20444w implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20444w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$x */
    public class DialogInterfaceOnClickListenerC20445x implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC20445x() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CoursePlayerActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$y */
    public class C20446y extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$y$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Intent val$intent;

            public a(final Intent val$intent) {
                this.val$intent = val$intent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(this.val$intent.getAction()) && C26117w.m106852d(this.val$intent.getStringExtra(C8560b.f28065B), "homekey")) {
                    C39271f.m159822n().m159830u();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C20446y() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            CoursePlayerActivity.this.f75254x.post(new a(intent));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$z */
    public class C20447z extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.course.CoursePlayerActivity$z$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CoursePlayerActivity.this.finish();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C20447z() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CoursePlayerActivity.this.f75254x.post(new a());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (message != null) {
            try {
                JSONObject jSONObject = new JSONObject(message.getString("value"));
                String strOptString = jSONObject.optString("typeflag");
                this.f75256z = false;
                if (C23252g.f85773z.equals(strOptString)) {
                    if (jSONObject.optInt("continue", 0) != 1) {
                        finish();
                    } else if (this.f75249s) {
                        m80901Z6();
                        this.f75249s = false;
                    } else {
                        m80820O7();
                    }
                } else if (C23252g.f85744A.equals(strOptString)) {
                    int iOptInt = jSONObject.optInt("continue", 0);
                    int iOptInt2 = jSONObject.optInt("errorBack", 0);
                    int iOptInt3 = jSONObject.optInt("errorBackTime", 0);
                    if (iOptInt2 == 1) {
                        m80889N6(iOptInt3);
                    } else if (iOptInt == 1) {
                        m80820O7();
                    } else {
                        finish();
                    }
                } else {
                    ComponentCallbacks2 componentCallbacks2PreviousActivity = previousActivity();
                    if (componentCallbacks2PreviousActivity instanceof InterfaceC8100a) {
                        ((InterfaceC8100a) componentCallbacks2PreviousActivity).sendMessage(14720, message);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: D7 */
    public static void m80807D7(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        activity.getWindow().setNavigationBarColor(-16777216);
    }

    /* renamed from: L7 */
    private void m80816L7() {
        this.f75235e.m81502M().observe(this, new C20418f0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N7 */
    public void m80818N7() {
        this.f75231a.mo81229a();
        m80887L6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O7 */
    public void m80820O7() {
        this.f75235e.m81515Z();
        Iterator<TestItem> it = this.f75235e.m81499J().iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f75235e.m81519m();
                this.f75231a.mo81235j(false);
                m80882H6();
                break;
            } else {
                TestItem next = it.next();
                if (next != null && !next.isFinished()) {
                    this.f75235e.m81512W(next);
                    if (C33960f.m137137m(next.getUrl())) {
                        m80907i7(next);
                        break;
                    }
                }
            }
        }
        if (this.f75248r.getVideoAutoPlay() == 1 && this.f75235e.m81525s()) {
            m80918x6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S6 */
    public String m80823S6() {
        CourseVideo courseVideo = this.f75248r;
        return "course_payer_" + (courseVideo == null ? "" : courseVideo.getObjectid());
    }

    /* renamed from: b6 */
    public static /* synthetic */ int m80837b6(CoursePlayerActivity coursePlayerActivity) {
        int i11 = coursePlayerActivity.f75225C;
        coursePlayerActivity.f75225C = i11 + 1;
        return i11;
    }

    private void initView() {
        this.f75231a = (CourseVideoPlayer) findViewById(C8207R.id.cvPlayer);
        this.f75232b = m80890P6();
        C20427k c20427k = null;
        new C40351b().m163901j(4000).m163866J(true).m163895g(new ViewOnClickListenerC20443v()).m163909p(true).m163915v(true).m163912s(false).m163864H(false).m163911r(new C20427k()).m163877U(true).m163872P(false).m163868L(true).m163864H(true).m163892e0(new C20436o0(this, c20427k)).m163898h0(new C20434n0(this, c20427k)).m163897h(this.f75255y).m163889d(this.f75231a, CacheConfig.oneTimeCache());
        this.f75231a.setOnTouchSurfaceListener(this.f75228F);
        this.f75231a.setWifiDialogClickListener(this.f75229G);
        this.f75231a.m102276i1(650, 500);
        if (this.f75231a.getBackButton() != null) {
            this.f75231a.getBackButton().setFocusable(true);
            this.f75231a.getBackButton().setFocusableInTouchMode(true);
            this.f75231a.getBackButton().setContentDescription(getResources().getString(C8207R.string.accessibility_back_content_description));
        }
        if (this.f75231a.getWriteNoteButton() != null) {
            this.f75231a.getWriteNoteButton().setContentDescription(getResources().getString(C8207R.string.accessibility_write_note_content_description));
            this.f75231a.getWriteNoteButton().setOnClickListener(new ViewOnClickListenerC20420g0());
        }
        this.f75231a.getShotScreenButton().setContentDescription(getResources().getString(C8207R.string.accessibility_shot_image_content_description));
        this.f75231a.getShotScreenButton().setOnClickListener(new ViewOnClickListenerC20422h0());
        this.f75231a.setMoreView(m80893R6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u7 */
    public void m80866u7(final Bitmap bitmap) {
        new C38876c(this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.course.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                CoursePlayerActivity.m80824T4(this.f75562a, bitmap, (C38875b) obj);
            }
        });
    }

    /* renamed from: D6 */
    public final void m80875D6(int type, int startDragTime) {
        m80876E6(type, this.f75231a.getCurrentPositionWhenPlaying(), startDragTime);
    }

    /* renamed from: E7 */
    public final void m80877E7() {
        CoursePlayRecordNew coursePlayRecordNewM81493D = this.f75235e.m81493D(getApplicationContext());
        this.f75231a.setLastPlayedProgressMax(this.f75235e.m81531y(getApplicationContext(), coursePlayRecordNewM81493D));
        this.f75231a.setSeekOnStart(this.f75235e.m81495F(getApplicationContext(), coursePlayRecordNewM81493D, this.f75231a.getDuration()));
    }

    /* renamed from: F6 */
    public final void m80878F6(String url) {
        this.f75235e.m81509T(getApplicationContext(), url, this, new C20425j(url)).observe(this, new C20429l());
    }

    /* renamed from: G7 */
    public final void m80881G7() {
        if (this.f75238h == null) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            this.f75238h = customerDialog;
            customerDialog.setTitle(C8207R.string.video_play_tips);
            this.f75238h.m24883z(C8207R.string.please_check_network_or_change_line);
            this.f75238h.m24867L(C8207R.string.video_retry, new DialogInterfaceOnClickListenerC20438q());
            this.f75238h.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC20439r());
            this.f75238h.setCancelable(false);
        }
        if (this.f75238h.isShowing()) {
            return;
        }
        this.f75238h.show();
    }

    /* renamed from: I7 */
    public final void m80883I7() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setTitle(C8207R.string.tip_title);
        customerDialog.m24883z(C8207R.string.load_test_fail_tip);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC20440s());
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: M7 */
    public final void m80888M7() {
        String objectid = this.f75235e.m81527u().getObjectid();
        File file = new File(C39258a.m159707i(this, "video", new String[0]).getDirectory(), objectid + ".mp4");
        if (file.exists()) {
            this.f75235e.m81520n(file.getAbsolutePath()).observe(this, new C20419g());
            return;
        }
        if (this.f75231a.getTvClarity() != null) {
            this.f75231a.getTvClarity().setVisibility(0);
        }
        this.f75231a.setClarityView(this.f75232b);
        this.f75232b.setVideoData(this.f75235e.m81527u());
        VideoLineBean currentClarity = this.f75232b.getCurrentClarity();
        if (currentClarity != null) {
            m80909m7(currentClarity);
        }
    }

    /* renamed from: N6 */
    public final void m80889N6(int errorBackTime) {
        this.f75235e.m81515Z();
        for (TestItem testItem : this.f75235e.m81499J()) {
            if (testItem != null && !testItem.isFinished()) {
                this.f75235e.m81512W(testItem);
                if (C33960f.m137137m(testItem.getUrl())) {
                    m80907i7(testItem);
                    return;
                }
            }
        }
        this.f75235e.m81519m();
        long currentPositionWhenPlaying = this.f75231a.getCurrentPositionWhenPlaying() - (errorBackTime * 60000) < 0 ? 1L : this.f75231a.getCurrentPositionWhenPlaying() - r4;
        this.f75231a.setVideoPlayTime(currentPositionWhenPlaying);
        this.f75231a.setLastPlayedProgressMax((int) currentPositionWhenPlaying);
        this.f75231a.mo81235j(true);
        this.f75231a.getUpperView().removeAllViews();
        m80882H6();
    }

    /* renamed from: P6 */
    public final LineAndClarityView m80890P6() {
        LineAndClarityView lineAndClarityView = new LineAndClarityView(getApplicationContext());
        lineAndClarityView.setOnChangeVideoLineListener(new C20428k0());
        return lineAndClarityView;
    }

    /* renamed from: P7 */
    public final void m80891P7() {
        String strM81523q = this.f75235e.m81523q();
        if (C33960f.m137127c(strM81523q)) {
            return;
        }
        C18599q.m73199C(this, null, 11, this.f75235e.m81527u().getObjectid(), false, true, true, true, true, strM81523q);
    }

    /* renamed from: Q6 */
    public final String m80892Q6(CourseVideo video) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("objectId", video.getObjectid());
            jSONObject.put("name", video.getTitle());
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: T6 */
    public final String m80894T6() {
        CourseVideoPlayer courseVideoPlayer = this.f75231a;
        return (courseVideoPlayer != null ? courseVideoPlayer.getCurrentState() : -1) + "_" + DateFormat.format("yyyy-MM-dd HH:mm:ss", System.currentTimeMillis()).toString();
    }

    /* renamed from: U4 */
    public final TestItem m80895U4() {
        TestItem testItem = new TestItem();
        testItem.setItemType(1);
        return testItem;
    }

    /* renamed from: U6 */
    public final void m80896U6() {
        CourseVideo courseVideo = this.f75248r;
        if (courseVideo == null || !"1".equals(courseVideo.getChapterVideoTranslate())) {
            return;
        }
        if (this.f75224B == null) {
            this.f75224B = new CourseLanguageDataSource(this, this.f75231a, this.f75248r.getObjectid());
        }
        CourseVideoPlayer courseVideoPlayer = this.f75231a;
        if (courseVideoPlayer != null) {
            courseVideoPlayer.setLanguageDataSource(this.f75224B);
        }
        this.f75224B.m80799h();
    }

    /* renamed from: W6 */
    public final void m80898W6() {
        CourseVideo courseVideoM81527u = this.f75235e.m81527u();
        if (courseVideoM81527u == null) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", GroupReportActivity.f52555E);
        bundle.putString("sourceIdstr", courseVideoM81527u.getObjectid());
        bundle.putString("sourceContent", m80892Q6(courseVideoM81527u));
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: X6 */
    public final void m80899X6() {
        if (this.f75233c == null) {
            AudioView audioView = new AudioView(this);
            this.f75233c = audioView;
            audioView.setClickListener(new C20430l0());
        }
        this.f75231a.getSelfLayout().removeAllViews();
        this.f75231a.getSelfLayout().addView(this.f75233c);
        this.f75231a.getSelfLayout().setVisibility(0);
    }

    /* renamed from: Y6 */
    public final void m80900Y6() {
        if (this.f75234d == null) {
            VideoTestView videoTestView = new VideoTestView(getApplicationContext());
            this.f75234d = videoTestView;
            videoTestView.setCallBackListener(new C20412c0());
        }
    }

    /* renamed from: Z6 */
    public final void m80901Z6() {
        CourseVideo courseVideo = this.f75248r;
        if (courseVideo == null) {
            return;
        }
        this.f75231a.setCanTraceAfter(courseVideo.isFastforward());
        this.f75231a.setCanSpeed(this.f75235e.m81517k());
        m80872A6();
    }

    /* renamed from: c7 */
    public final void m80902c7() {
        this.f75235e.m81496G(getApplicationContext(), this, new C20415e()).observe(this, new C20413d());
    }

    /* renamed from: e7 */
    public final void m80903e7() {
        this.f75235e.m81504O(getApplicationContext(), this, new C20417f());
    }

    /* renamed from: f7 */
    public void m80904f7() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.setTitle(R.string.dialog_alert_title);
        customerDialog.m24883z(C8207R.string.course_play_network_tip);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC20445x());
        customerDialog.show();
    }

    /* renamed from: h7 */
    public final void m80906h7(String faceCollectUrl) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(faceCollectUrl);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 35191);
    }

    /* renamed from: i7 */
    public final void m80907i7(TestItem testItem) {
        if (this.f75256z || testItem.isFinished()) {
            return;
        }
        this.f75223A = testItem;
        this.f75256z = true;
        Intent intent = new Intent(this, (Class<?>) CourseVideoWebActivity.class);
        intent.putExtra("testItem", testItem);
        startActivity(intent);
        overridePendingTransition(0, 0);
    }

    /* renamed from: k7 */
    public final void m80908k7(CourseVideo video) {
        this.f75235e.m81510U(false);
        this.f75248r = video;
        m80896U6();
        m80919x7();
        m80922z6();
    }

    /* renamed from: o7 */
    public final void m80910o7() {
        IntentFilter intentFilter = new IntentFilter(C40266a.f146607f);
        this.f75237g = new C20447z();
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f75237g, intentFilter);
    }

    /* renamed from: p7 */
    public final void m80911p7() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        C20446y c20446y = new C20446y();
        this.f75236f = c20446y;
        registerReceiver(c20446y, intentFilter, C41380a.m167629a(this), null);
    }

    /* renamed from: r7 */
    public final void m80912r7(TestItem test, List<String> answerList) {
        this.f75235e.m81507R(getApplicationContext(), test, answerList, this.f75235e.m81527u().getClazzId(), this, new C20416e0(test, answerList));
    }

    /* renamed from: t6 */
    public final ClarityItem m80913t6(VideoLineBean bean) {
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setClarityString(bean.getPx());
        clarityItem.setUrl(bean.getLineUrl());
        clarityItem.setType(bean.getResolution() + "");
        return clarityItem;
    }

    /* renamed from: u6 */
    public final void m80914u6() {
        CourseVideo courseVideoM81527u = this.f75235e.m81527u();
        if (courseVideoM81527u != null) {
            if (C33960f.m137141q(courseVideoM81527u.getVideoLines())) {
                VideoLineBean videoLineBean = this.f75235e.m81527u().getVideoLines().get(0);
                this.f75232b.setSelectClarityPosition(0);
                this.f75232b.setSelectLinePosition(0);
                this.f75244n = 0;
                this.f75243m = 0;
                if (this.f75231a.m102307L() || this.f75231a.m102308M()) {
                    this.f75231a.m102532v2(m80913t6(videoLineBean));
                } else {
                    m80909m7(videoLineBean);
                }
            }
            this.f75231a.getSelfLayout().removeAllViews();
        }
    }

    /* renamed from: v6 */
    public final void m80915v6() {
        if (!C33960f.m137127c(this.f75248r.getCaptureConfig())) {
            this.f75254x.postDelayed(new RunnableC20409b(), 1000L);
        }
        m80901Z6();
    }

    /* renamed from: v7 */
    public final void m80916v7() {
        int currentPositionWhenPlaying = this.f75231a.getCurrentPositionWhenPlaying();
        if (this.f75231a.getCurrentState() == 6) {
            currentPositionWhenPlaying = this.f75231a.getDuration();
        }
        int lastPlayedProgressMax = this.f75231a.getLastPlayedProgressMax();
        if (lastPlayedProgressMax < currentPositionWhenPlaying) {
            lastPlayedProgressMax = currentPositionWhenPlaying;
        }
        this.f75235e.m81514Y(getApplicationContext(), currentPositionWhenPlaying, lastPlayedProgressMax);
    }

    /* renamed from: w6 */
    public final void m80917w6(int currentPosition, int duration) {
        if (this.f75230H || currentPosition < duration - 30000) {
            return;
        }
        this.f75230H = true;
        FaceCollectManager.m46881Z().m46920Q();
    }

    /* renamed from: x6 */
    public final void m80918x6() {
        C6518a.m23606k(this, getString(C8207R.string.course_player_auto_play_next)).m23623s();
        this.f75235e.m81518l();
    }

    /* renamed from: y6 */
    public final void m80920y6() {
        if (this.f75253w == 1 && C33960f.m137137m(this.f75252v) && this.f75251u == 1) {
            m80906h7(this.f75252v);
        } else {
            FaceCollectManager.m46881Z().m46921R();
        }
    }

    /* renamed from: y7 */
    public void m80921y7(String action, Bundle bundle) {
        Intent intent = new Intent();
        intent.setAction(action);
        if (bundle != null) {
            intent.putExtra("args", bundle);
        }
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: z6 */
    public final void m80922z6() {
        CourseVideo courseVideo = this.f75248r;
        if (courseVideo == null) {
            return;
        }
        if (C33960f.m137127c(courseVideo.getFaceRecConfig())) {
            if (C33960f.m137127c(this.f75248r.getCaptureConfig())) {
                m80901Z6();
                return;
            } else {
                m80915v6();
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(this.f75248r.getFaceRecConfig());
            this.f75253w = jSONObject.optInt("enable", -1);
            this.f75250t = jSONObject.optInt("ignoreFlag", -1);
            this.f75252v = jSONObject.optString("faceCollectUrl");
            this.f75251u = jSONObject.optInt("playAgainCapture", 0);
            long jOptLong = jSONObject.optLong("internalTime");
            if (this.f75253w != 1 || !C33960f.m137137m(this.f75252v) || jOptLong <= 0) {
                m80915v6();
                return;
            }
            this.f75248r.setCaptureConfig("");
            this.f75249s = true;
            C12177a.m46962e().m46965f(jOptLong);
            C12177a.m46962e().m46967h(new C20407a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: M6 */
    private void m80817M6() {
        initView();
        m80897V6();
        m80921y7(AbstractC35199a.f133013a, null);
        m80911p7();
        m80910o7();
        m80816L7();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m80824T4(CoursePlayerActivity coursePlayerActivity, Bitmap bitmap, C38875b c38875b) {
        coursePlayerActivity.getClass();
        if (c38875b.f141759b) {
            C33617e.m135919n(coursePlayerActivity, bitmap);
            C6518a.m23606k(coursePlayerActivity, coursePlayerActivity.getString(C8207R.string.shot_image_save)).m23623s();
        } else if (c38875b.f141760c) {
            C6518a.m23605j(coursePlayerActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
            coursePlayerActivity.finish();
        } else {
            C6518a.m23605j(coursePlayerActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
            coursePlayerActivity.finish();
        }
    }

    /* renamed from: j7 */
    private void m80851j7() {
        m80818N7();
        m80916v7();
    }

    /* renamed from: A6 */
    public final void m80872A6() {
        m80902c7();
        if (C33960f.m137136l(getApplicationContext())) {
            this.f75235e.m81501L().observe(this, new C20411c());
            m80903e7();
        } else {
            m80904f7();
        }
    }

    /* renamed from: B6 */
    public void m80873B6() {
        C6335d.m22919d().m23008u().mo22905d(m80823S6(), "dot_playing_" + m80894T6());
        CourseVideoPlayer courseVideoPlayer = this.f75231a;
        if (courseVideoPlayer != null && courseVideoPlayer.m102308M()) {
            C6335d.m22919d().m23008u().mo22905d(m80823S6(), "dot_delay_msg_" + m80894T6());
            m80875D6(CommiteProgressType.TYPE_PLAYING.ordinal(), 0);
        }
    }

    /* renamed from: C6 */
    public final void m80874C6(int progress) {
        C6335d.m22919d().m23008u().mo22905d(m80823S6(), "dot_drag_" + m80894T6());
        m80876E6(CommiteProgressType.TYPE_DRAG.ordinal(), progress, this.f75247q);
    }

    /* renamed from: E6 */
    public final void m80876E6(int type, int progress, int startDragTime) {
        C6335d.m22919d().mo22909i("coursePlayer", "course player   type:" + type + "      progress:" + progress + "    " + System.currentTimeMillis());
        this.f75235e.m81508S(getApplicationContext(), progress, type, startDragTime, this.f75239i, this, new C20421h(type, progress, startDragTime)).observe(this, new C20423i());
    }

    /* renamed from: F7 */
    public final void m80879F7(TestItem test) {
        if (test.getErrorBack() == 1) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.setCanceledOnTouchOutside(false);
            customerDialog.m24858C(getResources().getString(C8207R.string.answer_error_tip));
            customerDialog.m24866K(getResources().getString(C8207R.string.ok_button), new DialogInterfaceOnClickListenerC20414d0(test));
            customerDialog.show();
        }
    }

    /* renamed from: G6 */
    public final void m80880G6(CourseDotRes result) throws Resources.NotFoundException {
        long rollbackPoint;
        if (result.getResult() == 0) {
            if (!this.f75231a.m102307L()) {
                m80818N7();
            }
            String reportUrl = result.getReportUrl();
            this.f75231a.getLoadingContainer().setVisibility(0);
            this.f75231a.getStartButton().setVisibility(8);
            this.f75231a.getLoadingView().setVisibility(0);
            this.f75231a.getLoadingContainer().setOnClickListener(new ViewOnClickListenerC20431m());
            if (C33960f.m137137m(reportUrl)) {
                m80884J7(reportUrl);
                return;
            }
            return;
        }
        if (result.getResult() == 203) {
            if (result.isRollbackStatus() && result.getRollbackPoint() >= 0) {
                CourseVideoPlayer courseVideoPlayer = this.f75231a;
                if (result.getRollbackPoint() == 0) {
                    rollbackPoint = 1;
                } else {
                    rollbackPoint = result.getRollbackPoint() * 1000;
                }
                courseVideoPlayer.m102320c0(rollbackPoint);
            }
            this.f75231a.getLoadingContainer().setVisibility(8);
            this.f75231a.getLoadingView().setVisibility(8);
            C20537a c20537a = new C20537a();
            c20537a.m81327d(this.f75242l);
            c20537a.m81326c(C40262a.m163454g(result));
            EventBus.getDefault().post(c20537a);
            return;
        }
        if (result.getResult() == 1) {
            this.f75231a.getLoadingContainer().setVisibility(8);
            this.f75231a.getLoadingView().setVisibility(8);
            C20537a c20537a2 = new C20537a();
            c20537a2.m81327d(this.f75242l);
            c20537a2.m81326c(C40262a.m163454g(result));
            EventBus.getDefault().post(c20537a2);
        }
    }

    /* renamed from: H6 */
    public final void m80882H6() {
        C6335d.m22919d().m23008u().mo22905d(m80823S6(), "dot_resume_" + m80894T6());
        m80875D6(CommiteProgressType.TYPE_START.ordinal(), 0);
        if (this.f75235e.m81516j(this.f75235e.m81527u(), this.f75239i)) {
            m80886K7();
        }
    }

    /* renamed from: J7 */
    public final void m80884J7(String url) throws Resources.NotFoundException {
        String string = getResources().getString(C8207R.string.please_check_network);
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (this.f75225C >= this.f75226D) {
            customerDialog.m24865J(C8207R.string.positive, new DialogInterfaceOnClickListenerC20433n());
            string = "网络错误，请检查网络设置";
        } else {
            customerDialog.m24867L(C8207R.string.retry, new DialogInterfaceOnClickListenerC20435o(url));
            customerDialog.m24862G(C8207R.string.back, new DialogInterfaceOnClickListenerC20437p());
        }
        customerDialog.m24858C(string);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: K6 */
    public final void m80885K6() {
        C6335d.m22919d().m23008u().mo22905d(m80823S6(), "dot_start_" + m80894T6());
        m80876E6(CommiteProgressType.TYPE_START.ordinal(), (int) this.f75231a.getSeekOnStart(), 0);
        if (this.f75235e.m81516j(this.f75235e.m81527u(), this.f75239i)) {
            C6335d.m22919d().m23008u().mo22905d(m80823S6(), "dot_delay_msg_" + m80894T6());
            m80886K7();
        }
    }

    /* renamed from: K7 */
    public final void m80886K7() {
        C20334a.m80572d().m80574e(this.f75235e.m81494E());
        C20334a.m80572d().m80576g(new C20441t());
    }

    /* renamed from: L6 */
    public final void m80887L6() {
        C6335d.m22919d().m23008u().mo22905d(m80823S6(), "dot_pause_" + m80894T6());
        m80875D6(CommiteProgressType.TYPE_PAUSE.ordinal(), 0);
    }

    /* renamed from: R6 */
    public final View m80893R6() {
        View viewInflate = LayoutInflater.from(getApplicationContext()).inflate(C8207R.layout.view_courseplayer_report, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(C8207R.id.tvReport)).setOnClickListener(new ViewOnClickListenerC20424i0());
        return viewInflate;
    }

    /* renamed from: V6 */
    public final void m80897V6() {
        Object objM47321d = C12265d.m47318b().m47321d("CoursePlayer");
        C12265d.m47318b().m47320c("CoursePlayer");
        if (objM47321d == null) {
            finish();
            return;
        }
        CoursePlayerData coursePlayerData = (CoursePlayerData) objM47321d;
        String videoJson = coursePlayerData.getVideoJson();
        String videoTitle = coursePlayerData.getVideoTitle();
        this.f75239i = coursePlayerData.getComeFrom();
        this.f75235e.m81505P(videoJson, videoTitle).observe(this, new C20432m0());
        this.f75242l = videoJson;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g7 */
    public void m80905g7(String msg) throws Resources.NotFoundException {
        m80818N7();
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.setTitle(R.string.dialog_alert_title);
        if (C33960f.m137127c(msg)) {
            msg = getResources().getString(C8207R.string.page_only_one_client);
        }
        customerDialog.m24858C(msg);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC20444w());
        customerDialog.show();
    }

    /* renamed from: m7 */
    public final void m80909m7(VideoLineBean lineBean) {
        this.f75231a.m81250v3(m80913t6(lineBean), CacheConfig.oneTimeCache(), this.f75235e.m81527u().getTitle());
        this.f75231a.getTvClarity().setText(lineBean.getPx());
        this.f75231a.getTvClarity().setEnabled(true);
        this.f75231a.mo102327n0();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FaceCollectManager.m46881Z().m46941m0(requestCode, resultCode, data);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        m80807D7(this);
        setContentView(C8207R.layout.layout_course_video_player);
        this.f75235e = (CourseViewModel) new ViewModelProvider(this).get(CourseViewModel.class);
        this.f75245o = getIntent().getStringExtra("webPageId");
        m80817M6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        FaceCollectManager.m46881Z().m46942n0();
        FaceCollectManager.m46881Z().m46918O();
        C12177a.m46962e().m46963c();
        C20334a.m80572d().m80573c();
        this.f75235e.m81524r(this.f75240j);
        CourseVideoPlayer courseVideoPlayer = this.f75231a;
        if (courseVideoPlayer != null) {
            courseVideoPlayer.mo81228Z();
            this.f75231a.setVideoAllCallBack(null);
        }
        super.onDestroy();
        C39271f.m159822n().m159830u();
        BroadcastReceiver broadcastReceiver = this.f75236f;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        if (this.f75237g != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f75237g);
        }
        this.f75254x = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C20334a.m80572d().m80573c();
        C6335d.m22919d().m23008u().mo22905d(m80823S6(), "activity_on_pause_" + m80894T6());
        if (this.f75231a != null) {
            m80851j7();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        if (this.f75235e.m81527u() == null) {
            finish();
            NBSAppInstrumentation.activityRestartEndIns();
        } else {
            NBSAppInstrumentation.activityRestartEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        if (this.f75248r != null) {
            C6335d.m22919d().m23008u().mo22905d(m80823S6(), "activity_on_resume_" + m80894T6());
        }
        if (C26117w.m106852d(ChapterDetailActivity.f21979P, this.f75239i)) {
            C39271f.m159822n().m159828s(this.f75227E);
            if (this.f75231a != null) {
                m80886K7();
            }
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

    /* renamed from: x7 */
    public final void m80919x7() {
        String str;
        String str2;
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() == 1) {
            List<VideoLineBean> videoLines = this.f75235e.m81527u().getVideoLines();
            String lineUrl = "";
            if (videoLines == null) {
                str = "";
                str2 = str;
            } else {
                String lineUrl2 = "";
                String lineUrl3 = lineUrl2;
                for (VideoLineBean videoLineBean : videoLines) {
                    if (videoLineBean.getResolution() == 1) {
                        lineUrl3 = videoLineBean.getLineUrl();
                    } else if (videoLineBean.getResolution() == 2) {
                        lineUrl2 = videoLineBean.getLineUrl();
                    } else if (videoLineBean.getResolution() == 3) {
                        lineUrl = videoLineBean.getLineUrl();
                    }
                }
                str = lineUrl2;
                str2 = lineUrl3;
            }
            if (videoLines != null && !videoLines.isEmpty()) {
                classCastScreenManagerM101093h.m101115T(this, videoLines.get(0).getLineUrl(), lineUrl, str, str2, this.f75235e.m81527u().getTitle());
            }
            finish();
        }
    }
}
