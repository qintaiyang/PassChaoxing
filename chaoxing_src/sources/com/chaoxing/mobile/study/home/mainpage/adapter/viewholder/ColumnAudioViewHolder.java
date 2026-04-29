package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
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
public class ColumnAudioViewHolder extends AbsHomeRecommendViewHolder {

    /* renamed from: d */
    public View f81809d;

    /* renamed from: e */
    public AppCompatTextView f81810e;

    /* renamed from: f */
    public AppCompatTextView f81811f;

    /* renamed from: g */
    public LinearLayout f81812g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnAudioViewHolder$a */
    public class ViewOnClickListenerC22193a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81813a;

        public ViewOnClickListenerC22193a(final RecommendData val$data) {
            this.f81813a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnAudioViewHolder.this.f81795a != null) {
                ColumnAudioViewHolder.this.f81795a.mo88674c(this.f81813a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnAudioViewHolder$b */
    public class ViewOnClickListenerC22194b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f81815a;

        public ViewOnClickListenerC22194b(final ColumnData val$data) {
            this.f81815a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnAudioViewHolder.this.f81795a != null) {
                ColumnAudioViewHolder.this.f81795a.mo88672a(this.f81815a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: t */
    private void m88353t(View itemView) {
        this.f81809d = itemView.findViewById(C8207R.id.rl_container);
        this.f81810e = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_title);
        this.f81811f = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_more);
        this.f81812g = (LinearLayout) itemView.findViewById(C8207R.id.ll_items);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        this.f81809d.setVisibility(8);
        this.f81811f.setVisibility(8);
        if (data == null) {
            return;
        }
        this.f81809d.setVisibility(0);
        this.f81812g.removeAllViews();
        this.f81810e.setText(data.getTitle());
        if (data.getMoreType() == 1) {
            this.f81811f.setVisibility(0);
            m88355v(data);
        }
        List<ColumnData> data2 = data.getData();
        if (data2 == null || data2.isEmpty()) {
            return;
        }
        for (ColumnData columnData : data2) {
            View viewInflate = LayoutInflater.from(this.f81812g.getContext()).inflate(C8207R.layout.item_home_audio_style1, (ViewGroup) null);
            RoundedImageView roundedImageView = (RoundedImageView) viewInflate.findViewById(C8207R.id.iv_img);
            AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_title);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_content1);
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_content2);
            m88354u(viewInflate, columnData);
            ColumnInfo info = columnData.getInfo();
            if (info != null) {
                int iM23592a = (int) C6514d.m23592a(roundedImageView.getContext(), 60.0f);
                C26119y.m106942q(roundedImageView.getContext(), ImageUrlBuilder.m98169l(info.getThumb()).m98180k(iM23592a).m98174e((int) C6514d.m23592a(roundedImageView.getContext(), 90.0f)).m98171b(), roundedImageView, C8207R.drawable.bg_img_default);
                appCompatTextView.setText(info.getTitle());
                appCompatTextView2.setText(info.getAuthor());
                appCompatTextView3.setText(info.getPlayer());
                this.f81812g.addView(viewInflate);
            }
        }
    }

    /* renamed from: u */
    public final void m88354u(View view, ColumnData data) {
        view.setOnClickListener(new ViewOnClickListenerC22194b(data));
    }

    /* renamed from: v */
    public final void m88355v(RecommendData data) {
        this.f81811f.setOnClickListener(new ViewOnClickListenerC22193a(data));
    }

    public ColumnAudioViewHolder(View itemView) {
        super(itemView);
        m88353t(itemView);
    }
}
