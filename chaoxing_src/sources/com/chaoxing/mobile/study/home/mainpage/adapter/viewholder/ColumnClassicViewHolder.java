package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnInfo;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColumnClassicViewHolder extends AbsHomeRecommendViewHolder {

    /* renamed from: d */
    public View f81834d;

    /* renamed from: e */
    public AppCompatTextView f81835e;

    /* renamed from: f */
    public AppCompatTextView f81836f;

    /* renamed from: g */
    public LinearLayout f81837g;

    /* renamed from: h */
    public float f81838h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnClassicViewHolder$a */
    public class ViewOnClickListenerC22197a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81839a;

        public ViewOnClickListenerC22197a(final RecommendData val$data) {
            this.f81839a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnClassicViewHolder.this.f81795a != null) {
                ColumnClassicViewHolder.this.f81795a.mo88674c(this.f81839a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnClassicViewHolder$b */
    public class ViewOnClickListenerC22198b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f81841a;

        public ViewOnClickListenerC22198b(final ColumnData val$data) {
            this.f81841a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnClassicViewHolder.this.f81795a != null) {
                ColumnClassicViewHolder.this.f81795a.mo88672a(this.f81841a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: t */
    private void m88378t(View itemView) {
        this.f81834d = itemView.findViewById(C8207R.id.rl_container);
        this.f81835e = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_title);
        this.f81836f = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_more);
        this.f81837g = (LinearLayout) itemView.findViewById(C8207R.id.ll_items);
    }

    /* renamed from: v */
    private void m88379v(RecommendData data) {
        this.f81836f.setOnClickListener(new ViewOnClickListenerC22197a(data));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        this.f81834d.setVisibility(8);
        this.f81836f.setVisibility(8);
        if (data == null) {
            return;
        }
        this.f81834d.setVisibility(0);
        this.f81837g.removeAllViews();
        this.f81835e.setText(data.getTitle());
        if (data.getMoreType() == 1) {
            this.f81836f.setVisibility(0);
            m88379v(data);
        }
        List<ColumnData> data2 = data.getData();
        if (data2 == null || data2.isEmpty()) {
            return;
        }
        for (ColumnData columnData : data2) {
            View viewInflate = LayoutInflater.from(this.f81837g.getContext()).inflate(C8207R.layout.item_home_classics_style1, (ViewGroup) null);
            RoundedImageView roundedImageView = (RoundedImageView) viewInflate.findViewById(C8207R.id.iv_img);
            m88380u(viewInflate, columnData);
            ColumnInfo info = columnData.getInfo();
            if (info != null) {
                int width = (int) (C6515e.m23597b(C6515e.m23600e(roundedImageView.getContext())).getWidth() - C6514d.m23592a(roundedImageView.getContext(), 30.0f));
                int i11 = (int) (width * this.f81838h);
                ViewGroup.LayoutParams layoutParams = roundedImageView.getLayoutParams();
                layoutParams.height = i11;
                roundedImageView.setLayoutParams(layoutParams);
                C26119y.m106942q(roundedImageView.getContext(), ImageUrlBuilder.m98169l(info.getThumb()).m98180k(width).m98174e(i11).m98171b(), roundedImageView, C8207R.drawable.bg_img_default);
            }
            this.f81837g.addView(viewInflate);
        }
    }

    /* renamed from: u */
    public final void m88380u(View view, ColumnData data) {
        view.setOnClickListener(new ViewOnClickListenerC22198b(data));
    }

    public ColumnClassicViewHolder(View itemView) {
        super(itemView);
        this.f81838h = 0.3478261f;
        m88378t(itemView);
    }
}
