package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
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
public class ColumnSubjectViewHolder extends AbsHomeRecommendViewHolder {

    /* renamed from: d */
    public View f81868d;

    /* renamed from: e */
    public AppCompatTextView f81869e;

    /* renamed from: f */
    public AppCompatTextView f81870f;

    /* renamed from: g */
    public LinearLayout f81871g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnSubjectViewHolder$a */
    public class ViewOnClickListenerC22201a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81872a;

        public ViewOnClickListenerC22201a(final RecommendData val$data) {
            this.f81872a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnSubjectViewHolder.this.f81795a != null) {
                ColumnSubjectViewHolder.this.f81795a.mo88674c(this.f81872a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnSubjectViewHolder$b */
    public class ViewOnClickListenerC22202b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f81874a;

        public ViewOnClickListenerC22202b(final ColumnData val$data) {
            this.f81874a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnSubjectViewHolder.this.f81795a != null) {
                ColumnSubjectViewHolder.this.f81795a.mo88672a(this.f81874a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnSubjectViewHolder$c */
    public class ViewOnClickListenerC22203c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f81876a;

        public ViewOnClickListenerC22203c(final ColumnData val$data) {
            this.f81876a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnSubjectViewHolder.this.f81795a != null) {
                ColumnSubjectViewHolder.this.f81795a.mo88673b(this.f81876a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: v */
    private void m88411v(View itemView) {
        this.f81868d = itemView.findViewById(C8207R.id.rl_container);
        this.f81869e = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_title);
        this.f81870f = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_more);
        this.f81871g = (LinearLayout) itemView.findViewById(C8207R.id.ll_items);
    }

    /* renamed from: w */
    private void m88412w(RecommendData data) {
        this.f81870f.setOnClickListener(new ViewOnClickListenerC22201a(data));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        this.f81868d.setVisibility(8);
        this.f81870f.setVisibility(8);
        if (data == null) {
            return;
        }
        this.f81868d.setVisibility(0);
        this.f81871g.removeAllViews();
        this.f81869e.setText(data.getTitle());
        if (data.getMoreType() == 1) {
            this.f81870f.setVisibility(0);
            m88412w(data);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81871g.getLayoutParams();
        layoutParams.topMargin = (int) C6514d.m23592a(this.f81871g.getContext(), 10.0f);
        layoutParams.bottomMargin = (int) C6514d.m23592a(this.f81871g.getContext(), 10.0f);
        this.f81871g.setLayoutParams(layoutParams);
        List<ColumnData> data2 = data.getData();
        if (data2 == null || data2.isEmpty()) {
            return;
        }
        for (ColumnData columnData : data2) {
            View viewInflate = LayoutInflater.from(this.f81871g.getContext()).inflate(C8207R.layout.item_home_subject, (ViewGroup) null);
            RoundedImageView roundedImageView = (RoundedImageView) viewInflate.findViewById(C8207R.id.iv_img);
            AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_title);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_content);
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_sub);
            m88414y(viewInflate, columnData);
            m88413x(appCompatTextView3, columnData);
            ColumnInfo info = columnData.getInfo();
            if (info != null) {
                int iM23592a = (int) C6514d.m23592a(roundedImageView.getContext(), 50.0f);
                C26119y.m106942q(roundedImageView.getContext(), ImageUrlBuilder.m98169l(info.getThumb()).m98180k(iM23592a).m98174e((int) C6514d.m23592a(roundedImageView.getContext(), 50.0f)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b(), roundedImageView, C8207R.drawable.bg_img_default);
                appCompatTextView.setText(info.getTitle());
                appCompatTextView2.setText(info.getAuthor());
                if (columnData.getStatus() == ColumnData.STATUS_YES) {
                    appCompatTextView3.setText(C8207R.string.added_subscription);
                    appCompatTextView3.setTextColor(Color.parseColor("#CCCCCC"));
                    appCompatTextView3.setBackgroundResource(C8207R.drawable.bg_home_focus_yes);
                } else {
                    appCompatTextView3.setText(C8207R.string.common_collection);
                    appCompatTextView3.setTextColor(Color.parseColor(WheelView.f45509w));
                    appCompatTextView3.setBackgroundResource(C8207R.drawable.bg_home_focus_no);
                }
                this.f81871g.addView(viewInflate);
            }
        }
    }

    /* renamed from: x */
    public final void m88413x(View view, ColumnData data) {
        view.setOnClickListener(new ViewOnClickListenerC22203c(data));
    }

    /* renamed from: y */
    public final void m88414y(View view, ColumnData data) {
        view.setOnClickListener(new ViewOnClickListenerC22202b(data));
    }

    public ColumnSubjectViewHolder(View itemView) {
        super(itemView);
        m88411v(itemView);
    }
}
