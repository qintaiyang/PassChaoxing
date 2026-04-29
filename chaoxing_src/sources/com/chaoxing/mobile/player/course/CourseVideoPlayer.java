package com.chaoxing.mobile.player.course;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.player.course.DialogC20560i;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.mobile.player.course.view.CXMoreView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.chaoxing.videoplayer.danmu.C24975b;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.StandardVideoPlayer;
import com.chaoxing.videoplayer.view.CXSpeedView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import m70.C37690b;
import master.flame.danmaku.p765ui.widget.DanmakuView;
import p540e9.SharedPreferencesC32779b;
import p995up.C40551a;
import st.InterfaceC40091a;
import yt.C41763a;
import yt.C41764b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseVideoPlayer extends StandardVideoPlayer {

    /* renamed from: A3 */
    public InterfaceC20514f f75459A3;

    /* renamed from: d3 */
    public boolean f75460d3;

    /* renamed from: e3 */
    public int f75461e3;

    /* renamed from: f3 */
    public int f75462f3;

    /* renamed from: g3 */
    public boolean f75463g3;

    /* renamed from: h3 */
    public InterfaceC20561j f75464h3;

    /* renamed from: i3 */
    public View f75465i3;

    /* renamed from: j3 */
    public String f75466j3;

    /* renamed from: k3 */
    public ImageView f75467k3;

    /* renamed from: l3 */
    public TextView f75468l3;

    /* renamed from: m3 */
    public TextView f75469m3;

    /* renamed from: n3 */
    public DialogC20560i f75470n3;

    /* renamed from: o3 */
    public LinearLayout f75471o3;

    /* renamed from: p3 */
    public ImageView f75472p3;

    /* renamed from: q3 */
    public TextView f75473q3;

    /* renamed from: r3 */
    public DanmakuView f75474r3;

    /* renamed from: s3 */
    public InterfaceC40091a f75475s3;

    /* renamed from: t3 */
    public C24975b f75476t3;

    /* renamed from: u3 */
    public boolean f75477u3;

    /* renamed from: v3 */
    public boolean f75478v3;

    /* renamed from: w3 */
    public boolean f75479w3;

    /* renamed from: x3 */
    public Handler f75480x3;

    /* renamed from: y3 */
    public boolean f75481y3;

    /* renamed from: z3 */
    public boolean f75482z3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CourseVideoPlayer$a */
    public class ViewOnClickListenerC20509a implements View.OnClickListener {
        public ViewOnClickListenerC20509a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6518a.m23606k(CourseVideoPlayer.this.getContext(), CourseVideoPlayer.this.getContext().getString(C8207R.string.course_player_speed_tips)).m23623s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CourseVideoPlayer$b */
    public class ViewOnClickListenerC20510b implements View.OnClickListener {
        public ViewOnClickListenerC20510b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseVideoPlayer.this.mo102287r1();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CourseVideoPlayer$c */
    public class RunnableC20511c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20511c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CourseVideoPlayer.this.f75464h3 != null) {
                CourseVideoPlayer.this.f75464h3.mo80928f();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CourseVideoPlayer$d */
    public class C20512d implements DialogC20560i.f {

        /* renamed from: a */
        public final /* synthetic */ Map f75485a;

        public C20512d(final Map val$videoMap) {
            this.f75485a = val$videoMap;
        }

        @Override // com.chaoxing.mobile.player.course.DialogC20560i.f
        /* renamed from: b */
        public void mo81258b(SpeedItem speedItem) {
            if (speedItem == null) {
                return;
            }
            if (CourseVideoPlayer.this.f75463g3 || CourseVideoPlayer.this.getCurrentPositionWhenPlaying() < CourseVideoPlayer.this.f75461e3) {
                CourseVideoPlayer.this.m102322f0(speedItem.getSpeed(), true);
                CourseVideoPlayer.this.f95306T2.m163941l(speedItem);
            } else {
                C6518a.m23606k(CourseVideoPlayer.this.getContext(), CourseVideoPlayer.this.getContext().getString(C8207R.string.course_player_speed_tips)).m23623s();
            }
            CourseVideoPlayer.this.f75470n3.dismiss();
        }

        @Override // com.chaoxing.mobile.player.course.DialogC20560i.f
        /* renamed from: c */
        public void mo81259c(ClarityItem clarityItem) {
            if (clarityItem == null) {
                return;
            }
            CourseVideoPlayer.this.m102532v2(clarityItem);
            CourseVideoPlayer.this.f75470n3.dismiss();
        }

        @Override // com.chaoxing.mobile.player.course.DialogC20560i.f
        /* renamed from: e */
        public void mo81261e(VideoItem videoItem) {
            if (videoItem == null) {
                return;
            }
            CourseVideoPlayer courseVideoPlayer = CourseVideoPlayer.this;
            courseVideoPlayer.m102526M2(videoItem, courseVideoPlayer.f95213q, videoItem.getName());
            if (CourseVideoPlayer.this.f95213q != null && CourseVideoPlayer.this.f95213q.enableCache()) {
                CourseVideoPlayer.this.m102298B();
            }
            CourseVideoPlayer.this.f75470n3.dismiss();
        }

        @Override // com.chaoxing.mobile.player.course.DialogC20560i.f
        /* renamed from: d */
        public void mo81260d(String videoItem) {
            String clarityString;
            Map map;
            if (C33960f.m137137m(videoItem) && (clarityString = CourseVideoPlayer.this.f95306T2.m163931b().getClarityString()) != null && (map = (Map) this.f75485a.get(videoItem)) != null) {
                VideoLineBean videoLineBean = (VideoLineBean) map.get(CourseVideoPlayer.this.f95306T2.m163931b().getClarityString());
                CourseVideoPlayer.this.f95306T2.m163943n(videoLineBean);
                if (CourseVideoPlayer.this.f75459A3 != null) {
                    CourseVideoPlayer.this.f75459A3.mo81126a(videoLineBean);
                }
                SharedPreferencesC32779b.m133260k(CourseVideoPlayer.this.getContext(), LineAndClarityView.f75511g + AccountManager.m97946E().m97969F().getPuid()).edit().putInt(LineAndClarityView.f75512h, ((VideoLineBean) map.get(clarityString)).getNetworkType()).apply();
                ClarityItem clarityItem = new ClarityItem();
                clarityItem.setUrl(videoLineBean.getLineUrl());
                clarityItem.setClarityString(clarityString);
                CourseVideoPlayer.this.m102532v2(clarityItem);
            }
            CourseVideoPlayer.this.f75470n3.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.CourseVideoPlayer$e */
    public class ViewOnClickListenerC20513e implements View.OnClickListener {
        public ViewOnClickListenerC20513e() {
        }

        public /* synthetic */ ViewOnClickListenerC20513e(CourseVideoPlayer courseVideoPlayer, ViewOnClickListenerC20509a viewOnClickListenerC20509a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == CourseVideoPlayer.this.f75472p3) {
                CourseVideoPlayer.this.m81247t3();
                CourseVideoPlayer courseVideoPlayer = CourseVideoPlayer.this;
                InterfaceC40091a interfaceC40091a = courseVideoPlayer.f75475s3;
                if (interfaceC40091a != null) {
                    interfaceC40091a.mo80646a(courseVideoPlayer.f75479w3);
                }
            } else if (v11 == CourseVideoPlayer.this.f75473q3) {
                InterfaceC40091a interfaceC40091a2 = CourseVideoPlayer.this.f75475s3;
                if (interfaceC40091a2 != null) {
                    interfaceC40091a2.mo80647b();
                }
            } else if (v11 == CourseVideoPlayer.this.f75467k3) {
                CourseVideoPlayer.this.m81255y3();
            } else if (v11 == CourseVideoPlayer.this.f75468l3) {
                if (CourseVideoPlayer.this.f75464h3 != null) {
                    CourseVideoPlayer.this.f75464h3.mo80927e();
                }
            } else if (v11 == CourseVideoPlayer.this.f75469m3 && CourseVideoPlayer.this.f75464h3 != null) {
                CourseVideoPlayer.this.f75464h3.mo80926d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CourseVideoPlayer$f */
    public interface InterfaceC20514f {
        /* renamed from: a */
        void mo81126a(VideoLineBean videoLine);
    }

    public CourseVideoPlayer(Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f95170t1 = true;
        this.f75462f3 = seekBar.getProgress();
        super.onStartTrackingTouch(seekBar);
    }

    public CourseVideoPlayer(Context context, AttributeSet attrs) throws Resources.NotFoundException, NumberFormatException {
        super(context, attrs);
        this.f75460d3 = true;
        this.f75462f3 = 0;
        this.f75463g3 = true;
        this.f75477u3 = false;
        this.f75478v3 = true;
        this.f75479w3 = false;
        this.f75481y3 = false;
        this.f75482z3 = false;
        m81245r3();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: A1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo81216A1() {
        int i11;
        InterfaceC20561j interfaceC20561j;
        this.f75480x3.removeCallbacksAndMessages(null);
        if (this.f95142f1 && getVideoManager() != null && ((i11 = this.f95203g) == 2 || i11 == 5)) {
            boolean z11 = false;
            this.f95138d1 = false;
            if (this.f75460d3) {
                super.mo81216A1();
            } else {
                int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
                int i12 = this.f95098C0;
                int i13 = this.f75461e3;
                if (i12 < i13 || (i12 == i13 && currentPositionWhenPlaying != i12)) {
                    super.mo81216A1();
                } else {
                    if (i12 > i13) {
                        this.f95098C0 = i13;
                        m81257z3(i13);
                        if ((this.f95098C0 / 1000) - (currentPositionWhenPlaying / 1000) > 0) {
                            super.mo81216A1();
                        } else {
                            mo102250I0();
                        }
                    } else {
                        mo102250I0();
                    }
                    interfaceC20561j = this.f75464h3;
                    if (interfaceC20561j != null) {
                        interfaceC20561j.mo80925c(z11, this.f95098C0);
                        this.f75464h3.mo80924b(this.f95098C0);
                    }
                    this.f75480x3.postDelayed(new RunnableC20511c(), C37690b.f138800r);
                }
            }
            z11 = true;
            interfaceC20561j = this.f75464h3;
            if (interfaceC20561j != null) {
            }
            this.f75480x3.postDelayed(new RunnableC20511c(), C37690b.f138800r);
        }
        super.mo81216A1();
    }

    /* renamed from: A3 */
    public boolean m81217A3() {
        return this.f75460d3 && !m102258R0();
    }

    /* renamed from: B3 */
    public void m81219B3(CourseVideo courseVideo) {
        if (courseVideo == null) {
            return;
        }
        DialogC20560i dialogC20560i = this.f75470n3;
        if (dialogC20560i == null || !dialogC20560i.isShowing()) {
            if (this.f75470n3 == null) {
                this.f75470n3 = new DialogC20560i(getContext(), C24946R.style.settingDialog);
                ArrayList arrayList = new ArrayList();
                Map<String, Map<String, VideoLineBean>> mapM81238m3 = m81238m3(courseVideo.getVideoLines());
                List<String> arrayList2 = new ArrayList<>(mapM81238m3.keySet());
                int i11 = SharedPreferencesC32779b.m133260k(getContext(), LineAndClarityView.f75511g + AccountManager.m97946E().m97969F().getPuid()).getInt(LineAndClarityView.f75512h, -1);
                String str = arrayList2.get(0);
                for (String str2 : arrayList2) {
                    if (i11 == 1 && C33960f.m137137m(str2) && str2.contains("本校")) {
                        arrayList2.indexOf(str2);
                    } else if (i11 == 2 && C33960f.m137137m(str2) && str2.contains("公网")) {
                        arrayList2.indexOf(str2);
                    }
                    str = str2;
                }
                Map<String, VideoLineBean> map = mapM81238m3.get(str);
                for (String str3 : map.keySet()) {
                    ClarityItem clarityItem = new ClarityItem();
                    clarityItem.setClarityString(str3);
                    clarityItem.setUrl(map.get(str3).getLineUrl());
                    arrayList.add(clarityItem);
                }
                this.f75470n3.m81395l(arrayList, this.f95306T2.m163931b());
                this.f75470n3.m81396m(m81240n3(mapM81238m3));
                this.f75470n3.m81398o(arrayList2);
                this.f75470n3.m81401r(new C20512d(mapM81238m3));
            }
            this.f75470n3.m81397n(getLastSpeedPosition());
            this.f75470n3.m81399p(this.f95306T2.m163931b());
            if (this.f95306T2.m163933d() instanceof VideoLineBean) {
                this.f75470n3.m81400q((VideoLineBean) this.f95306T2.m163933d());
            }
            this.f75470n3.show();
        }
    }

    /* renamed from: C3 */
    public void m81220C3() {
        View view = this.f75465i3;
        if ((view instanceof CXMoreView) && ((CXMoreView) view).getRvSubtitle() != null) {
            ((CXMoreView) this.f75465i3).getRvSubtitle().setVisibility(0);
        }
        setShowSubtitle(true);
    }

    /* renamed from: D3 */
    public final void m81221D3() {
        if (!this.f75479w3) {
            ImageView imageView = this.f75472p3;
            if (imageView != null) {
                imageView.setImageResource(C24946R.drawable.video_danmu_close);
            }
            m102283n1(this.f75473q3, 8);
            this.f75476t3.m102411i();
            return;
        }
        this.f75472p3.setImageResource(C24946R.drawable.video_danmu_open);
        if (this.f75477u3) {
            m102283n1(this.f75473q3, 8);
        } else if (this.f75478v3) {
            m102283n1(this.f75473q3, 0);
        }
        this.f75476t3.m102420r();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomLandViewId() {
        return C8207R.layout.view_course_video_land_extend_bottom;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getBottomPortViewId() {
        return C8207R.layout.view_video_course_port_bottom;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getControlContainerId() {
        return C8207R.layout.view_course_video_control;
    }

    public C24975b getDanmuManager() {
        return this.f75476t3;
    }

    public String getDefaultSubTitlesUrl() {
        return this.f75466j3;
    }

    public ImageView getIvMore() {
        return this.f75467k3;
    }

    public int getLastPlayedProgressMax() {
        return this.f75461e3;
    }

    public LinearLayout getLlTopRight() {
        return this.f75471o3;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    public int getTopViewId() {
        return C8207R.layout.view_video_course_top;
    }

    public TextView getTvDontUnderstand() {
        return this.f75468l3;
    }

    public TextView getTvInterpret() {
        return this.f75469m3;
    }

    /* renamed from: l3 */
    public void m81237l3(boolean isOpen) {
        if (this.f75477u3 || this.f75478v3) {
            this.f75479w3 = isOpen;
            m81221D3();
        }
    }

    /* renamed from: m3 */
    public final Map<String, Map<String, VideoLineBean>> m81238m3(List<VideoLineBean> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null && list.size() != 0) {
            for (VideoLineBean videoLineBean : list) {
                if (linkedHashMap.containsKey(videoLineBean.getLine())) {
                    ((Map) linkedHashMap.get(videoLineBean.getLine())).put(videoLineBean.getPx(), videoLineBean);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put(videoLineBean.getPx(), videoLineBean);
                    linkedHashMap.put(videoLineBean.getLine(), linkedHashMap2);
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: n3 */
    public List<VideoItem> m81240n3(Map<String, Map<String, VideoLineBean>> videoMap) {
        ArrayList arrayList = new ArrayList();
        for (String str : videoMap.keySet()) {
            VideoItem videoItem = new VideoItem((String) null);
            videoItem.setName(str);
            arrayList.add(videoItem);
        }
        return arrayList;
    }

    /* renamed from: o3 */
    public void m81241o3() {
        View view = this.f75465i3;
        if ((view instanceof CXMoreView) && ((CXMoreView) view).getRvSubtitle() != null) {
            ((CXMoreView) this.f75465i3).getRvSubtitle().setVisibility(8);
        }
        setShowSubtitle(false);
    }

    /* renamed from: p3 */
    public void m81242p3(boolean isVerticalShow, boolean isFullShow) {
        this.f75477u3 = isVerticalShow;
        this.f75478v3 = isFullShow;
        if (this.f75474r3 == null || this.f75472p3 == null || this.f75473q3 == null) {
            return;
        }
        m81223E3();
    }

    /* renamed from: q3 */
    public final void m81244q3() {
        ImageView imageView = this.f75467k3;
        ViewOnClickListenerC20509a viewOnClickListenerC20509a = null;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC20513e(this, viewOnClickListenerC20509a));
        }
        ImageView imageView2 = this.f75472p3;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC20513e(this, viewOnClickListenerC20509a));
        }
        TextView textView = this.f75468l3;
        if (textView != null) {
            textView.setOnClickListener(new ViewOnClickListenerC20513e(this, viewOnClickListenerC20509a));
        }
        TextView textView2 = this.f75469m3;
        if (textView2 != null) {
            textView2.setOnClickListener(new ViewOnClickListenerC20513e(this, viewOnClickListenerC20509a));
        }
        TextView textView3 = this.f75473q3;
        if (textView3 != null) {
            textView3.setOnClickListener(new ViewOnClickListenerC20513e(this, viewOnClickListenerC20509a));
        }
    }

    /* renamed from: s3 */
    public void m81246s3() {
        this.f95078F2.m168974y();
    }

    public void setCanSpeed(boolean canSpeed) {
        this.f75463g3 = canSpeed;
    }

    public void setCanTraceAfter(boolean canTraceAfter) {
        this.f75460d3 = canTraceAfter;
    }

    public void setDanmuListener(InterfaceC40091a danmuListener) {
        this.f75475s3 = danmuListener;
    }

    public void setDefaultSubTitles(String subTitlesUrl) {
        this.f75466j3 = subTitlesUrl;
    }

    public void setLastPlayedProgressMax(int lastPlayedProgressMax) {
        this.f75461e3 = lastPlayedProgressMax;
    }

    public void setMoreView(View moreView) {
        this.f75465i3 = moreView;
    }

    public void setOnLineSync(InterfaceC20514f onLineSync) {
        this.f75459A3 = onLineSync;
    }

    public void setOnTouchSurfaceListener(InterfaceC20561j surfaceListener) {
        this.f75464h3 = surfaceListener;
    }

    public void setShowAIInterpret(boolean showAIInterpret) {
        this.f75482z3 = showAIInterpret;
        m81252w3();
    }

    public void setShowAiUnderstand(boolean showAiUnderstand) {
        this.f75481y3 = showAiUnderstand;
        m81254x3();
    }

    public void setShowDanmu(boolean showDanmu) {
        if (showDanmu) {
            m102283n1(this.f75472p3, 0);
            m102283n1(this.f75473q3, 0);
            m102283n1(this.f75474r3, 0);
        } else {
            m102283n1(this.f75472p3, 8);
            m102283n1(this.f75473q3, 8);
            m102283n1(this.f75474r3, 8);
        }
    }

    public void setTopPadding(int topPadding) {
        ViewGroup viewGroup = this.f95118U1;
        if (viewGroup != null) {
            viewGroup.setPadding(0, (int) C6514d.m23592a(getContext(), topPadding), 0, 0);
        }
    }

    /* renamed from: t3 */
    public void m81247t3() {
        this.f75479w3 = !this.f75479w3;
        m81221D3();
    }

    /* renamed from: u3 */
    public final void m81249u3(int progress, SeekBar seekBar) {
        if (seekBar != null) {
            seekBar.setProgress(progress);
        }
    }

    /* renamed from: v3 */
    public boolean m81250v3(ClarityItem clarityItem, CacheConfig cacheConfig, String title) {
        if (clarityItem == null) {
            return false;
        }
        this.f95306T2.m163940k(clarityItem);
        boolean zMo102275h0 = mo102275h0(clarityItem.getUrl(), cacheConfig, title);
        if (cacheConfig != null && cacheConfig.enableCache()) {
            m102298B();
        }
        return zMo102275h0;
    }

    /* renamed from: w3 */
    public final void m81252w3() {
        TextView textView = this.f75469m3;
        if (textView == null) {
            return;
        }
        if (this.f75482z3) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: x1 */
    public void mo81253x1(float x11, float y11) {
        InterfaceC20561j interfaceC20561j = this.f75464h3;
        if (interfaceC20561j != null) {
            interfaceC20561j.mo80923a();
        }
        super.mo81253x1(x11, y11);
    }

    /* renamed from: x3 */
    public final void m81254x3() {
        TextView textView = this.f75468l3;
        if (textView == null) {
            return;
        }
        if (this.f75481y3) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    /* renamed from: y3 */
    public void m81255y3() {
        if (this.f75465i3 != null) {
            mo81227M0();
            ViewGroup rightContainer = getRightContainer();
            if (rightContainer.getVisibility() == 0) {
                rightContainer.setVisibility(8);
                return;
            }
            if (rightContainer.getChildCount() > 0) {
                for (int i11 = 0; i11 < rightContainer.getChildCount(); i11++) {
                    if (rightContainer.getChildAt(i11) instanceof CXMoreView) {
                        break;
                    }
                }
                rightContainer.addView(this.f75465i3, new ViewGroup.LayoutParams((int) C6514d.m23592a(getContext(), 264.0f), -1));
            } else {
                rightContainer.addView(this.f75465i3, new ViewGroup.LayoutParams((int) C6514d.m23592a(getContext(), 264.0f), -1));
            }
            rightContainer.setVisibility(0);
        }
    }

    /* renamed from: z3 */
    public final void m81257z3(int time) {
        if (time != this.f75461e3 || this.f75460d3) {
            return;
        }
        C6518a.m23606k(getContext(), getContext().getString(C8207R.string.course_player_drag_tips)).m23623s();
    }

    private int getLastSpeedPosition() throws Resources.NotFoundException {
        String[] stringArray = getContext().getResources().getStringArray(C24946R.array.video_speed_float);
        Float fValueOf = Float.valueOf(this.f95306T2.m163937h().getSpeed());
        for (int i11 = 0; i11 < stringArray.length; i11++) {
            if (Objects.equals(fValueOf + "", stringArray[i11])) {
                return i11;
            }
        }
        return 0;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: B0 */
    public void mo81218B0() {
        int i11;
        int i12;
        super.mo81218B0();
        View rewindNextButton = getRewindNextButton();
        int i13 = 8;
        if (m81217A3()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        m102283n1(rewindNextButton, i11);
        View rewindPreButton = getRewindPreButton();
        if (m81217A3()) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        m102283n1(rewindPreButton, i12);
        View startButton = getStartButton();
        if (m102258R0()) {
            i13 = 0;
        }
        m102283n1(startButton, i13);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: E0 */
    public void mo81222E0() {
        if (getVideoManager() != null) {
            long currentPosition = getVideoManager().getCurrentPosition();
            this.f95210n = currentPosition;
            try {
                if (currentPosition >= this.f75461e3 && !this.f75460d3) {
                    getVideoManager().seekTo(this.f75461e3);
                } else {
                    long j11 = currentPosition + 15000;
                    this.f95210n = j11;
                    if (j11 >= getVideoManager().getDuration()) {
                        this.f95210n = getVideoManager().getDuration();
                    }
                    getVideoManager().seekTo(this.f95210n);
                }
                InterfaceC20561j interfaceC20561j = this.f75464h3;
                if (interfaceC20561j != null) {
                    interfaceC20561j.mo80924b(this.f95210n);
                }
                m102278k1();
            } catch (Exception e11) {
                C41764b.m168905j(e11.toString());
            }
        }
    }

    /* renamed from: E3 */
    public void m81223E3() {
        boolean zM168881g = C41763a.m168881g((Activity) getActivityContext());
        if (this.f75477u3) {
            this.f75472p3.setImageResource(C24946R.drawable.video_danmu_close);
            m102283n1(this.f75472p3, 0);
        }
        if (this.f75478v3 && zM168881g) {
            this.f75472p3.setImageResource(C24946R.drawable.video_danmu_close);
            m102283n1(this.f75472p3, 0);
        } else {
            m102283n1(this.f75472p3, 8);
            m102283n1(this.f75473q3, 8);
            m102283n1(this.f75474r3, 8);
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: F */
    public void mo81224F(Context context) {
        super.mo81224F(context);
        SeekBar seekBar = this.f95103G1;
        if (seekBar != null) {
            seekBar.setImportantForAccessibility(2);
        }
        C41769g c41769g = new C41769g((Activity) context, this);
        this.f95078F2 = c41769g;
        c41769g.m168958C(false);
        this.f95078F2.m168960E(false);
        this.f75480x3 = new Handler(Looper.getMainLooper());
        this.f75474r3 = (DanmakuView) findViewById(C8207R.id.danmu);
        this.f75472p3 = (ImageView) findViewById(C8207R.id.ivDanmu);
        this.f75473q3 = (TextView) findViewById(C8207R.id.land_danmu_write);
        this.f75471o3 = (LinearLayout) findViewById(C8207R.id.llTopRight);
        this.f75467k3 = (ImageView) findViewById(C8207R.id.ivMore);
        TextView textView = (TextView) findViewById(C8207R.id.iv_dont_understand);
        this.f75468l3 = textView;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.ic_course_player_dont_understand, 0, 0);
        TextView textView2 = (TextView) findViewById(C8207R.id.iv_interpret);
        this.f75469m3 = textView2;
        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, C8207R.drawable.ic_course_player_interpret, 0, 0);
        m81254x3();
        m81252w3();
        this.f75467k3.setVisibility(0);
        this.f75467k3.setImageResource(C24946R.drawable.video_setting_more);
        m81244q3();
        C24975b c24975bM102405e = C24975b.m102405e();
        this.f75476t3 = c24975bM102405e;
        c24975bM102405e.m102419q(this.f75474r3);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: F0 */
    public void mo81225F0() {
        if (getVideoManager() != null) {
            long currentPosition = getVideoManager().getCurrentPosition() - 15000;
            try {
                this.f95210n = currentPosition;
                if (currentPosition <= 0) {
                    this.f95210n = 0L;
                }
                getVideoManager().seekTo(this.f95210n);
                InterfaceC20561j interfaceC20561j = this.f75464h3;
                if (interfaceC20561j != null) {
                    interfaceC20561j.mo80924b(this.f95210n);
                }
                m102278k1();
            } catch (Exception e11) {
                C41764b.m168905j(e11.toString());
            }
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: G0 */
    public void mo81226G0() {
        super.mo81226G0();
        int i11 = this.f95203g;
        if (i11 == 2) {
            this.f75476t3.m102416n();
        } else if (i11 == 5) {
            this.f75476t3.m102413k();
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: M0 */
    public void mo81227M0() {
        super.mo81227M0();
        InterfaceC20561j interfaceC20561j = this.f75464h3;
        if (interfaceC20561j != null) {
            interfaceC20561j.mo80928f();
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView
    /* renamed from: Z */
    public void mo81228Z() {
        super.mo81228Z();
        C41769g c41769g = this.f95078F2;
        if (c41769g != null) {
            c41769g.m168973x();
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: a */
    public void mo81229a() {
        super.mo81229a();
        this.f75476t3.m102413k();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSBaseVideoPlayer
    /* renamed from: b2 */
    public ABSBaseVideoPlayer mo81230b2(Context context, boolean actionBar, boolean statusBar) {
        return (CourseVideoPlayer) super.mo81230b2(context, actionBar, statusBar);
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: d */
    public void mo81231d() {
        super.mo81231d();
        this.f75476t3.m102413k();
    }

    public long getCurrentPosition() {
        return getVideoManager().getCurrentPosition();
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: h */
    public void mo81232h(boolean forceRelease) {
        super.mo81232h(forceRelease);
        this.f75476t3.m102413k();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: h1 */
    public void mo81233h1(int progress, int currentTime, int totalTime) {
        ViewParent parent;
        C6335d.m22919d().mo22905d("testplayer", "setProgressAndTime **");
        if (currentTime >= this.f75461e3 && !this.f75463g3) {
            C6335d.m22919d().mo22905d("testplayer", "setProgressAndTime  &&");
            m102322f0(1.0f, true);
            this.f95306T2.m163941l(new SpeedItem("正常", 1.0f));
            this.f95104H1.setEnabled(true);
            this.f95104H1.setTextColor(Color.parseColor("#66FFFFFF"));
            View view = this.f95295I2;
            if (view == null) {
                parent = null;
            } else {
                parent = view.getParent();
            }
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f95295I2);
            }
            this.f95104H1.setOnClickListener(new ViewOnClickListenerC20509a());
        } else {
            this.f95104H1.setEnabled(true);
            this.f95104H1.setTextColor(getResources().getColor(C8207R.color.white));
            this.f95104H1.setOnClickListener(new ViewOnClickListenerC20510b());
        }
        if ((this.f95295I2 instanceof CXSpeedView) && this.f95306T2.m163938i() != null) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f95306T2.m163938i().size()) {
                    break;
                }
                if (getSpeed() == this.f95306T2.m163938i().get(i11).getSpeed()) {
                    ((CXSpeedView) this.f95295I2).setSelectedPosition(i11);
                    DialogC20560i dialogC20560i = this.f75470n3;
                    if (dialogC20560i != null) {
                        dialogC20560i.m81397n(i11);
                    }
                } else {
                    i11++;
                }
            }
        }
        if (this.f75461e3 < currentTime) {
            this.f75461e3 = currentTime;
        }
        if (!this.f95170t1) {
            super.mo81233h1(progress, currentTime, totalTime);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: i */
    public void mo81234i() {
        super.mo81234i();
        int progress = this.f95102F1.getProgress();
        if (this.f95217u) {
            this.f75476t3.m102417o(progress);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: j */
    public void mo81235j(boolean seek) {
        super.mo81235j(seek);
        this.f75476t3.m102416n();
    }

    /* renamed from: k3 */
    public final void m81236k3(VideoCache videoCache) {
        getVideoManager().mo102342g(getContext(), videoCache);
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoView, p791nt.InterfaceC38009b
    /* renamed from: n */
    public void mo81239n() {
        super.mo81239n();
        this.f75476t3.m102416n();
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        C6335d.m22919d().mo22905d("testplayer", "onProgressChanged   " + progress);
        int i11 = this.f75461e3;
        if (progress > i11 && !this.f75460d3) {
            m81249u3(i11, seekBar);
            if (i11 > 0) {
                TextView textView = this.f95110N1;
                if (textView != null) {
                    textView.setText(C41763a.m168895u(i11));
                }
                if (this.f95114Q1 != null) {
                    this.f95113P1.setText(C41763a.m168895u(i11));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStopTrackingTouch(SeekBar seekBar) {
        boolean z11;
        int progress = seekBar.getProgress();
        if (getVideoManager() != null && this.f95217u) {
            try {
                if (progress > this.f75461e3 && !this.f75460d3) {
                    getVideoManager().seekTo(this.f75461e3);
                    InterfaceC20561j interfaceC20561j = this.f75464h3;
                    if (interfaceC20561j != null) {
                        interfaceC20561j.mo80924b(this.f75461e3);
                    }
                } else {
                    m81257z3(progress);
                    long j11 = progress;
                    getVideoManager().seekTo(j11);
                    InterfaceC20561j interfaceC20561j2 = this.f75464h3;
                    if (interfaceC20561j2 != null) {
                        interfaceC20561j2.mo80924b(j11);
                    }
                }
                if (this.f75462f3 != progress) {
                    z11 = true;
                }
            } catch (Exception e11) {
                C41764b.m168905j(e11.toString());
            }
        } else {
            z11 = false;
        }
        if (this.f95198K != null && m102303H()) {
            if (m102304I()) {
                C41764b.m168903h("onClickSeekbarFullscreen");
                this.f95198K.mo80950v(this.f95193F, Integer.valueOf(progress), Boolean.valueOf(z11));
            } else {
                C41764b.m168903h("onClickSeekbar");
                this.f95198K.mo80948n(this.f95193F, Integer.valueOf(progress), Boolean.valueOf(z11));
            }
        }
        this.f95170t1 = false;
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: q1 */
    public void mo81243q1(float deltaX, String seekTime, int seekTimePosition, String totalTime, int totalTimeDuration) {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        if (this.f75461e3 < currentPositionWhenPlaying) {
            this.f75461e3 = currentPositionWhenPlaying;
        }
        if (Math.abs(currentPositionWhenPlaying - this.f75461e3) < 1000 && deltaX > 0.0f && !this.f75460d3) {
            mo102250I0();
        } else {
            super.mo81243q1(deltaX, seekTime, seekTimePosition, totalTime, totalTimeDuration);
        }
    }

    /* renamed from: r3 */
    public final void m81245r3() throws Resources.NotFoundException, NumberFormatException {
        String[] stringArray = getContext().getResources().getStringArray(C24946R.array.video_speed_float);
        String[] stringArray2 = getContext().getResources().getStringArray(C24946R.array.video_speed_string);
        if (stringArray != null && stringArray2 != null && stringArray.length == stringArray2.length) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < stringArray.length; i11++) {
                arrayList.add(new SpeedItem(stringArray2[i11], Float.parseFloat(stringArray[i11])));
            }
            this.f95306T2.m163944o(arrayList);
        }
    }

    @Override // com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: u1 */
    public void mo81248u1() {
        if (!C40551a.m164958a(getContext())) {
            super.mo81248u1();
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer
    /* renamed from: w2 */
    public void mo81251w2() {
        super.mo81251w2();
        if (C40551a.m164958a(getContext())) {
            m102283n1(this.f95118U1, 0);
            m102283n1(this.f95120V1, 0);
        }
    }

    @Override // com.chaoxing.videoplayer.player.StandardVideoPlayer, com.chaoxing.videoplayer.base.ABSVideoControlView
    /* renamed from: z0 */
    public void mo81256z0() {
        int i11;
        int i12;
        super.mo81256z0();
        View rewindNextButton = getRewindNextButton();
        int i13 = 8;
        if (m81217A3()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        m102283n1(rewindNextButton, i11);
        View rewindPreButton = getRewindPreButton();
        if (m81217A3()) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        m102283n1(rewindPreButton, i12);
        View startButton = getStartButton();
        if (m102258R0()) {
            i13 = 0;
        }
        m102283n1(startButton, i13);
    }
}
