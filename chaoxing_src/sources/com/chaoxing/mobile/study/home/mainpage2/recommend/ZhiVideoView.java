package com.chaoxing.mobile.study.home.mainpage2.recommend;

import android.content.Context;
import android.content.Intent;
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
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.ImageItem;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoView extends RelativeLayout {

    /* renamed from: a */
    public float f82856a;

    /* renamed from: b */
    public RoundedImageView f82857b;

    /* renamed from: c */
    public TextView f82858c;

    public ZhiVideoView(Context context) {
        this(context, null);
    }

    public ZhiVideoView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final GradientDrawable m89649b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 6.0f));
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* renamed from: c */
    public final GradientDrawable m89650c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#80000000"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 10.0f));
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    /* renamed from: e */
    public final void m89652e(Attachment attachment) {
        Intent intent = new Intent(getContext(), (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", attachment);
        getContext().startActivity(intent);
    }

    public ZhiVideoView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82856a = 1.8548387f;
        m89651d();
    }

    /* renamed from: a */
    public static /* synthetic */ void m89648a(ZhiVideoView zhiVideoView, ImageItem imageItem, View view) {
        zhiVideoView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        zhiVideoView.m89652e(imageItem.getAttachment());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public final void m89651d() {
        View.inflate(getContext(), C8207R.layout.view_main_recommend_zhi_video_cover, this);
        this.f82857b = (RoundedImageView) findViewById(C8207R.id.iv_cover);
        TextView textView = (TextView) findViewById(C8207R.id.tv_cover_time);
        this.f82858c = textView;
        textView.setBackground(m89650c());
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(widthMeasureSpec) / this.f82856a), 1073741824));
    }

    public void setData(final ImageItem item) {
        if (item.getAttachment() != null && item.getAttachment().getAtt_video() != null) {
            AttVideo att_video = item.getAttachment().getAtt_video();
            if (att_video.getVideoWidth() > 0 && att_video.getVideoHeight() > att_video.getVideoWidth()) {
                this.f82857b.setCornerRadius(0.0f);
                this.f82857b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                setBackground(m89649b());
            } else {
                this.f82857b.setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.f82857b.setCornerRadius(C6514d.m23592a(getContext(), 6.0f));
                setBackground(null);
            }
            C26119y.m106942q(getContext(), item.getUrl(), this.f82857b, C8207R.drawable.bg_img_default);
            this.f82858c.setText(TimeFormatter.m31327f(att_video.getVideoLength() * 1000, TimeFormatter.Format.TT, 2));
            setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.recommend.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZhiVideoView.m89648a(this.f82869a, item, view);
                }
            });
            return;
        }
        setOnClickListener(null);
    }
}
