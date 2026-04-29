package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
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
public class HomeVideoView2 extends ConstraintLayout {

    /* renamed from: a */
    public View f82221a;

    /* renamed from: b */
    public View f82222b;

    /* renamed from: c */
    public View f82223c;

    /* renamed from: d */
    public View f82224d;

    /* renamed from: e */
    public int f82225e;

    /* renamed from: f */
    public int f82226f;

    /* renamed from: g */
    public InterfaceC40762a f82227g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.HomeVideoView2$a */
    public class ViewOnClickListenerC22311a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82228a;

        public ViewOnClickListenerC22311a(final ColumnData val$data) {
            this.f82228a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HomeVideoView2.this.f82227g != null) {
                HomeVideoView2.this.f82227g.mo88672a(this.f82228a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public HomeVideoView2(Context context) {
        this(context, null);
    }

    public HomeVideoView2(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m88835b(List<ColumnData> items) {
        if (items == null || items.isEmpty()) {
            return;
        }
        View[] viewArr = {this.f82221a, this.f82222b, this.f82223c, this.f82224d};
        if (items.size() > 4) {
            items = items.subList(0, 4);
        }
        for (int i11 = 0; i11 < items.size(); i11++) {
            ColumnData columnData = items.get(i11);
            if (columnData != null) {
                View view = viewArr[i11];
                HomeVideoImageView homeVideoImageView = (HomeVideoImageView) view.findViewById(C8207R.id.v_video);
                AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(C8207R.id.tv_title);
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(C8207R.id.tv_content1);
                m88837e(view, columnData);
                ColumnInfo info = columnData.getInfo();
                if (info == null) {
                    return;
                }
                appCompatTextView.setText(info.getField1());
                appCompatTextView2.setText(info.getField2() + " " + info.getField3());
                String field4 = info.getField4();
                String strM88836c = m88836c(info.getThumb(), this.f82225e, this.f82226f);
                RecommendVideo recommendVideo = new RecommendVideo();
                recommendVideo.setImageUrl(strM88836c);
                recommendVideo.setDuration(field4);
                homeVideoImageView.m88824b(recommendVideo);
            }
        }
    }

    /* renamed from: e */
    public final void m88837e(View view, final ColumnData data) {
        view.setOnClickListener(new ViewOnClickListenerC22311a(data));
    }

    public void setListener(InterfaceC40762a mListener) {
        this.f82227g = mListener;
    }

    public HomeVideoView2(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m88834d();
    }

    /* renamed from: d */
    private void m88834d() {
        View.inflate(getContext(), C8207R.layout.home_video_style2, this);
        this.f82221a = findViewById(C8207R.id.item1);
        this.f82222b = findViewById(C8207R.id.item2);
        this.f82223c = findViewById(C8207R.id.item3);
        this.f82224d = findViewById(C8207R.id.item4);
        this.f82225e = (((int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 30.0f))) - ((int) getResources().getDimension(C8207R.dimen.home_image_divider))) / 2;
        this.f82226f = (int) getResources().getDimension(C8207R.dimen.home_image_Medium_height);
    }

    /* renamed from: c */
    public final String m88836c(String imageUrl, int width, int height) {
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }
}
