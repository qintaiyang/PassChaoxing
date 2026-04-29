package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnInfo;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendVideo;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1021vm.InterfaceC40762a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomeVideoView1 extends LinearLayout {

    /* renamed from: a */
    public HomeVideoImageView f82213a;

    /* renamed from: b */
    public AppCompatTextView f82214b;

    /* renamed from: c */
    public AppCompatTextView f82215c;

    /* renamed from: d */
    public LinearLayout f82216d;

    /* renamed from: e */
    public LinearLayout f82217e;

    /* renamed from: f */
    public InterfaceC40762a f82218f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.HomeVideoView1$a */
    public class ViewOnClickListenerC22310a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82219a;

        public ViewOnClickListenerC22310a(final ColumnData val$data) {
            this.f82219a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HomeVideoView1.this.f82218f != null) {
                HomeVideoView1.this.f82218f.mo88672a(this.f82219a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public HomeVideoView1(Context context) {
        this(context, null);
    }

    public HomeVideoView1(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m88828b(List<ColumnData> items) {
        if (items == null || items.isEmpty()) {
            return;
        }
        this.f82217e.removeAllViews();
        if (items.size() > 3) {
            items = items.subList(0, 3);
        }
        ColumnData columnData = items.get(0);
        if (columnData != null) {
            ColumnInfo info = columnData.getInfo();
            if (info != null) {
                this.f82214b.setText(info.getField1());
                this.f82215c.setText((info.getField2() == null ? "" : info.getField2()) + " " + (info.getField3() == null ? "" : info.getField3()));
                m88832f(info.getField4(), m88829c(info.getThumb(), (int) (((float) C6515e.m23597b(C6515e.m23600e(getContext())).getWidth()) - C6514d.m23592a(getContext(), 30.0f)), (int) C6514d.m23592a(getContext(), 175.0f)), this.f82213a);
            }
            m88831e(this.f82216d, columnData);
        }
        for (int i11 = 1; i11 < items.size(); i11++) {
            ColumnData columnData2 = items.get(i11);
            if (columnData2 != null) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.item_home_video_style1, (ViewGroup) null);
                HomeVideoImageView homeVideoImageView = (HomeVideoImageView) viewInflate.findViewById(C8207R.id.v_video);
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_title);
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_content);
                m88831e(viewInflate, columnData2);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C6514d.m23592a(getContext(), 20.0f);
                this.f82217e.addView(viewInflate, layoutParams);
                ColumnInfo info2 = columnData2.getInfo();
                if (info2 != null) {
                    appCompatTextView.setText(info2.getField1());
                    appCompatTextView2.setText((info2.getField2() == null ? "" : info2.getField2()) + " " + (info2.getField3() == null ? "" : info2.getField3()));
                    m88832f(info2.getField4(), m88829c(info2.getThumb(), (int) C6514d.m23592a(getContext(), 112.0f), (int) C6514d.m23592a(getContext(), 75.0f)), homeVideoImageView);
                }
            }
        }
    }

    /* renamed from: e */
    public final void m88831e(View view, final ColumnData data) {
        view.setOnClickListener(new ViewOnClickListenerC22310a(data));
    }

    /* renamed from: f */
    public final void m88832f(String duration, String imageUrl, HomeVideoImageView videoView) {
        RecommendVideo recommendVideo = new RecommendVideo();
        recommendVideo.setImageUrl(imageUrl);
        recommendVideo.setDuration(duration);
        videoView.m88824b(recommendVideo);
    }

    public void setListener(InterfaceC40762a mListener) {
        this.f82218f = mListener;
    }

    public HomeVideoView1(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m88830d();
    }

    /* renamed from: c */
    public final String m88829c(String imageUrl, int width, int height) {
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    /* renamed from: d */
    public final void m88830d() {
        View.inflate(getContext(), C8207R.layout.home_video_style1, this);
        setOrientation(1);
        this.f82213a = (HomeVideoImageView) findViewById(C8207R.id.v_video1);
        this.f82216d = (LinearLayout) findViewById(C8207R.id.ll_item1);
        this.f82214b = (AppCompatTextView) findViewById(C8207R.id.tv_item1_title);
        this.f82215c = (AppCompatTextView) findViewById(C8207R.id.tv_item1_content);
        this.f82217e = (LinearLayout) findViewById(C8207R.id.ll_items);
    }
}
