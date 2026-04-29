package com.chaoxing.mobile.study.home.mainpage2.videodetail.player;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoNextPreview extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f83171a;

    /* renamed from: b */
    public View f83172b;

    /* renamed from: c */
    public TextView f83173c;

    /* renamed from: d */
    public ImageView f83174d;

    /* renamed from: e */
    public ImageView f83175e;

    /* renamed from: f */
    public TextView f83176f;

    /* renamed from: g */
    public TextView f83177g;

    /* renamed from: h */
    public TextView f83178h;

    /* renamed from: i */
    public TextView f83179i;

    /* renamed from: j */
    public TextView f83180j;

    /* renamed from: k */
    public InterfaceC22538c f83181k;

    /* renamed from: l */
    public RunnableC22537b f83182l;

    /* renamed from: m */
    public int f83183m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoNextPreview$b */
    public class RunnableC22537b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int time;

        private RunnableC22537b() {
        }

        public void setCountdownTime(int time) {
            this.time = time;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.time;
            if (i11 <= 0) {
                VideoNextPreview.this.m90043i();
            } else {
                VideoNextPreview videoNextPreview = VideoNextPreview.this;
                int i12 = i11 - 1;
                this.time = i12;
                videoNextPreview.m90045k(i12);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoNextPreview$c */
    public interface InterfaceC22538c {
        /* renamed from: Y */
        void mo90047Y();

        /* renamed from: a */
        void mo90048a();
    }

    public VideoNextPreview(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m90037c(boolean isPort) {
        if (isPort) {
            if (this.f83171a.getVisibility() == 8) {
                m90041g(this.f83171a);
                this.f83171a.setVisibility(0);
                this.f83172b.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f83172b.getVisibility() == 8) {
            m90041g(this.f83172b);
            this.f83171a.setVisibility(8);
            this.f83172b.setVisibility(0);
        }
    }

    /* renamed from: h */
    public final void m90042h() {
        setClickable(true);
        setBackgroundColor(Color.parseColor("#FF000000"));
        View.inflate(getContext(), C8207R.layout.view_main_video_next, this);
        View.inflate(getContext(), C8207R.layout.view_main_video_next_land, this);
        this.f83171a = findViewById(C8207R.id.rl_port);
        this.f83172b = findViewById(C8207R.id.rl_land);
        this.f83171a.setVisibility(0);
        this.f83172b.setVisibility(8);
        m90041g(this.f83171a);
    }

    public VideoNextPreview(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public final GradientDrawable m90038d() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 15.0f));
        gradientDrawable.setColor(Color.parseColor("#00000000"));
        gradientDrawable.setStroke((int) C6514d.m23592a(getContext(), 1.0f), Color.parseColor("#FFFFFF"));
        return gradientDrawable;
    }

    /* renamed from: e */
    public final GradientDrawable m90039e() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 15.0f));
        gradientDrawable.setColor(Color.parseColor("#4CFFFFFF"));
        return gradientDrawable;
    }

    /* renamed from: f */
    public final GradientDrawable m90040f() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 10.0f));
        gradientDrawable.setColor(Color.parseColor("#80000000"));
        return gradientDrawable;
    }

    /* renamed from: g */
    public final void m90041g(View parent) {
        ((TextView) parent.findViewById(C8207R.id.tv_countdown_prefix)).setText("下一个视频将");
        ((TextView) parent.findViewById(C8207R.id.tv_countdown_suffix)).setText("秒播放");
        this.f83173c = (TextView) parent.findViewById(C8207R.id.tv_countdown);
        this.f83174d = (ImageView) parent.findViewById(C8207R.id.iv_close);
        this.f83175e = (ImageView) parent.findViewById(C8207R.id.iv_video);
        TextView textView = (TextView) parent.findViewById(C8207R.id.tv_video_time);
        this.f83176f = textView;
        textView.setBackground(m90040f());
        this.f83177g = (TextView) parent.findViewById(C8207R.id.tv_title);
        this.f83178h = (TextView) parent.findViewById(C8207R.id.tv_anchor);
        TextView textView2 = (TextView) parent.findViewById(C8207R.id.tv_cancel);
        this.f83179i = textView2;
        textView2.setText(EditorForHtmlFragment.f41743O1);
        this.f83179i.setBackground(m90038d());
        TextView textView3 = (TextView) parent.findViewById(C8207R.id.tv_play);
        this.f83180j = textView3;
        textView3.setBackground(m90039e());
        this.f83180j.setText("继续播放");
        this.f83174d.setOnClickListener(this);
        this.f83179i.setOnClickListener(this);
        this.f83180j.setOnClickListener(this);
    }

    /* renamed from: j */
    public void m90044j(VideoItem videoItem, int countdownTime) {
        if (videoItem == null) {
            return;
        }
        if (!TextUtils.isEmpty(videoItem.getCoverUrl())) {
            C33962h.m137153b(getContext(), videoItem.getCoverUrl(), this.f83175e, C8207R.drawable.ic_default_image_bg);
        }
        AttVideo attVideoInfo = videoItem.getAttVideoInfo();
        if (attVideoInfo != null) {
            this.f83176f.setText(TimeFormatter.m31327f(attVideoInfo.getVideoLength() * 1000, TimeFormatter.Format.TT, 2));
            this.f83176f.setVisibility(0);
        } else {
            this.f83176f.setVisibility(8);
        }
        this.f83177g.setText(videoItem.getTitle());
        this.f83178h.setText(videoItem.getCreatorName());
        setVisibility(0);
        m90045k(countdownTime);
    }

    /* renamed from: k */
    public void m90045k(int second) {
        this.f83183m = second;
        if (second > 0) {
            this.f83173c.setText(String.valueOf(second));
        }
        if (this.f83182l == null) {
            this.f83182l = new RunnableC22537b();
        }
        this.f83182l.setCountdownTime(second);
        postDelayed(this.f83182l, 1000L);
    }

    /* renamed from: l */
    public void m90046l() {
        removeCallbacks(this.f83182l);
    }

    public void setVideoNextViewCallback(InterfaceC22538c callback) {
        this.f83181k = callback;
    }

    public VideoNextPreview(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83183m = 0;
        m90042h();
    }

    /* renamed from: b */
    public final void m90036b() {
        m90046l();
        InterfaceC22538c interfaceC22538c = this.f83181k;
        if (interfaceC22538c != null) {
            interfaceC22538c.mo90047Y();
        }
    }

    /* renamed from: i */
    public final void m90043i() {
        m90046l();
        InterfaceC22538c interfaceC22538c = this.f83181k;
        if (interfaceC22538c != null) {
            interfaceC22538c.mo90048a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83174d || v11 == this.f83179i) {
            m90036b();
        } else if (v11 == this.f83180j) {
            m90043i();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
