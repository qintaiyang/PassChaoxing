package com.chaoxing.mobile.study.home.mainpage2.videodetail.player;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoCoverView extends RelativeLayout {

    /* renamed from: a */
    public ImageView f83166a;

    /* renamed from: b */
    public ImageView f83167b;

    /* renamed from: c */
    public TextView f83168c;

    /* renamed from: d */
    public boolean f83169d;

    /* renamed from: e */
    public boolean f83170e;

    public VideoCoverView(Context context) {
        this(context, null);
    }

    public VideoCoverView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final GradientDrawable m90032a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#80000000"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 10.0f));
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* renamed from: c */
    public void m90034c(VideoItem video) {
        String coverUrl = video != null ? video.getCoverUrl() : "";
        long videoLength = (video == null || video.getAttVideoInfo() == null) ? 0L : video.getAttVideoInfo().getVideoLength() * 1000;
        C33962h.m137153b(getContext(), coverUrl, this.f83166a, C8207R.drawable.ic_default_image_bg);
        this.f83167b.setVisibility(this.f83170e ? 0 : 8);
        if (!this.f83169d || videoLength <= 0) {
            this.f83168c.setVisibility(8);
        } else {
            this.f83168c.setText(TimeFormatter.m31327f(videoLength, TimeFormatter.Format.TT, 2));
            this.f83168c.setVisibility(0);
        }
        setVisibility(0);
    }

    public void setShowPlay(boolean isShowPlay) {
        this.f83170e = isShowPlay;
    }

    public void setShowTime(boolean isShowTime) {
        this.f83169d = isShowTime;
    }

    public VideoCoverView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83169d = true;
        this.f83170e = true;
        m90033b();
    }

    /* renamed from: b */
    public final void m90033b() {
        View.inflate(getContext(), C8207R.layout.view_main_video_cover, this);
        this.f83166a = (ImageView) findViewById(C8207R.id.iv_cover);
        this.f83167b = (ImageView) findViewById(C8207R.id.iv_cover_play);
        TextView textView = (TextView) findViewById(C8207R.id.tv_cover_time);
        this.f83168c = textView;
        textView.setBackground(m90032a());
    }
}
