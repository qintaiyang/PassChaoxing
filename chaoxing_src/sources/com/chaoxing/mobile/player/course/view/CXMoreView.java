package com.chaoxing.mobile.player.course.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.SwitchCompat;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.player.course.CourseLanguageDataSource;
import com.chaoxing.mobile.player.course.LineAndClarityView;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.videoplayer.view.LanguageListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CXMoreView extends RelativeLayout {

    /* renamed from: a */
    public LanguageListView f75673a;

    /* renamed from: b */
    public LineAndClarityView f75674b;

    /* renamed from: c */
    public SwitchCompat f75675c;

    /* renamed from: d */
    public SwitchCompat f75676d;

    /* renamed from: e */
    public View f75677e;

    /* renamed from: f */
    public InterfaceC20579e f75678f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.view.CXMoreView$a */
    public class ViewOnClickListenerC20575a implements View.OnClickListener {
        public ViewOnClickListenerC20575a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CXMoreView.this.f75678f != null) {
                CXMoreView.this.f75678f.mo81118a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.CXMoreView$b */
    public class C20576b implements CompoundButton.OnCheckedChangeListener {
        public C20576b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CXMoreView.this.f75678f != null) {
                CXMoreView.this.f75678f.mo81119b(isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.CXMoreView$c */
    public class C20577c implements CompoundButton.OnCheckedChangeListener {
        public C20577c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CXMoreView.this.f75678f != null) {
                CXMoreView.this.f75678f.mo81120c(isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.CXMoreView$d */
    public class C20578d implements LineAndClarityView.InterfaceC20523c {
        public C20578d() {
        }

        @Override // com.chaoxing.mobile.player.course.LineAndClarityView.InterfaceC20523c
        /* renamed from: a */
        public void mo80939a(VideoLineBean bean) {
            if (CXMoreView.this.f75678f != null) {
                CXMoreView.this.f75678f.mo81121d(bean);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.view.CXMoreView$e */
    public interface InterfaceC20579e {
        /* renamed from: a */
        void mo81118a();

        /* renamed from: b */
        void mo81119b(boolean isChecked);

        /* renamed from: c */
        void mo81120c(boolean isChecked);

        /* renamed from: d */
        void mo81121d(VideoLineBean bean);
    }

    public CXMoreView(Context context) {
        super(context);
        m81465f(context);
    }

    /* renamed from: b */
    public final void m81461b(Context context) {
        LineAndClarityView lineAndClarityView = (LineAndClarityView) findViewById(C8207R.id.line_view);
        this.f75674b = lineAndClarityView;
        lineAndClarityView.setOnChangeVideoLineListener(new C20578d());
    }

    /* renamed from: c */
    public final void m81462c() {
        SwitchCompat switchCompat = (SwitchCompat) findViewById(C8207R.id.switch_hot);
        this.f75676d = switchCompat;
        switchCompat.setOnCheckedChangeListener(new C20577c());
    }

    /* renamed from: d */
    public final void m81463d() {
        findViewById(C8207R.id.tv_report).setOnClickListener(new ViewOnClickListenerC20575a());
    }

    /* renamed from: e */
    public final void m81464e() {
        this.f75677e = findViewById(C8207R.id.view_subtitle);
        this.f75673a = (LanguageListView) findViewById(C8207R.id.rvSubtitle);
        SwitchCompat switchCompat = (SwitchCompat) findViewById(C8207R.id.switch_subtitle);
        this.f75675c = switchCompat;
        switchCompat.setOnCheckedChangeListener(new C20576b());
    }

    /* renamed from: f */
    public void m81465f(Context context) {
        View.inflate(context, C8207R.layout.view_video_more, this);
        m81461b(context);
        m81462c();
        m81464e();
        m81463d();
    }

    public LanguageListView getRvSubtitle() {
        return this.f75673a;
    }

    public void setClickListener(InterfaceC20579e clickListener) {
        this.f75678f = clickListener;
    }

    public void setRvSubtitle(LanguageListView rvSubtitle) {
        this.f75673a = rvSubtitle;
    }

    public void setSubtitleViewVisible(boolean showSubtitle) {
        if (showSubtitle) {
            this.f75677e.setVisibility(0);
        } else {
            this.f75677e.setVisibility(8);
        }
    }

    public void setUpLanguageList(CourseLanguageDataSource languageDataSource) {
        LanguageListView languageListView = this.f75673a;
        if (languageListView != null) {
            languageListView.setDataSource(languageDataSource);
            this.f75673a.m102655g();
        }
    }

    public void setVideoData(CourseVideo courseVideo) {
        LineAndClarityView lineAndClarityView = this.f75674b;
        if (lineAndClarityView != null) {
            lineAndClarityView.setVideoData(courseVideo);
        }
    }

    public CXMoreView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m81465f(context);
    }

    public CXMoreView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m81465f(context);
    }
}
