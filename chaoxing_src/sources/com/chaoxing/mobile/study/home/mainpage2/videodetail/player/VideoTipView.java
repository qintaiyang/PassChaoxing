package com.chaoxing.mobile.study.home.mainpage2.videodetail.player;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.webkit.layer.StorageUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoTipView extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f83199a;

    /* renamed from: b */
    public TextView f83200b;

    /* renamed from: c */
    public TextView f83201c;

    /* renamed from: d */
    public View f83202d;

    /* renamed from: e */
    public TextView f83203e;

    /* renamed from: f */
    public TextView f83204f;

    /* renamed from: g */
    public InterfaceC22544a f83205g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.player.VideoTipView$a */
    public interface InterfaceC22544a {
        /* renamed from: a */
        void mo89889a(View view);

        /* renamed from: b */
        void mo89890b(View view);
    }

    public VideoTipView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public final void m90075e() {
        setClickable(true);
        setBackgroundColor(Color.parseColor("#CC000000"));
        View.inflate(getContext(), C8207R.layout.view_main_video_tip, this);
        m90074d();
        m90073c();
    }

    public VideoTipView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final GradientDrawable m90071a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 21.0f));
        gradientDrawable.setColor(Color.parseColor("#FF0099FF"));
        return gradientDrawable;
    }

    /* renamed from: b */
    public void m90072b() {
        setVisibility(8);
    }

    /* renamed from: c */
    public final void m90073c() {
        this.f83202d = findViewById(C8207R.id.ll_tip_failed);
        TextView textView = (TextView) findViewById(C8207R.id.tv_tip_failed);
        this.f83203e = textView;
        textView.setText("视频加载失败，请稍后重试");
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_tip_failed_retry);
        this.f83204f = textView2;
        textView2.setText("点击重试");
        this.f83204f.setBackground(m90071a());
        this.f83204f.setOnClickListener(this);
    }

    /* renamed from: d */
    public final void m90074d() {
        this.f83199a = findViewById(C8207R.id.ll_tip_network);
        this.f83200b = (TextView) findViewById(C8207R.id.tv_tip_network);
        TextView textView = (TextView) findViewById(C8207R.id.tv_tip_network_continue);
        this.f83201c = textView;
        textView.setText("继续播放");
        this.f83201c.setBackground(m90071a());
        this.f83201c.setOnClickListener(this);
    }

    /* renamed from: f */
    public void m90076f() {
        this.f83199a.setVisibility(8);
        this.f83202d.setVisibility(0);
        setVisibility(0);
    }

    /* renamed from: g */
    public void m90077g(long videoSize) {
        this.f83199a.setVisibility(0);
        this.f83202d.setVisibility(8);
        this.f83200b.setText(String.format("当前非 WiFi 网络，播完预计消耗 %s 流量", StorageUnit.BYTES.size(videoSize)));
        setVisibility(0);
    }

    public void setVideoTipCallback(InterfaceC22544a callback) {
        this.f83205g = callback;
    }

    public VideoTipView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m90075e();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22544a interfaceC22544a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83201c) {
            InterfaceC22544a interfaceC22544a2 = this.f83205g;
            if (interfaceC22544a2 != null) {
                interfaceC22544a2.mo89889a(v11);
            }
        } else if (v11 == this.f83204f && (interfaceC22544a = this.f83205g) != null) {
            interfaceC22544a.mo89890b(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
