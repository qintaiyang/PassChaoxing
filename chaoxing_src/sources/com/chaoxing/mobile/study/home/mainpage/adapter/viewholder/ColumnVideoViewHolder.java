package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.view.HomeVideoView1;
import com.chaoxing.mobile.study.home.mainpage.view.HomeVideoView2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColumnVideoViewHolder extends AbsHomeRecommendViewHolder {

    /* renamed from: d */
    public View f81878d;

    /* renamed from: e */
    public AppCompatTextView f81879e;

    /* renamed from: f */
    public AppCompatTextView f81880f;

    /* renamed from: g */
    public HomeVideoView1 f81881g;

    /* renamed from: h */
    public HomeVideoView2 f81882h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnVideoViewHolder$a */
    public class ViewOnClickListenerC22204a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81883a;

        public ViewOnClickListenerC22204a(final RecommendData val$data) {
            this.f81883a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ColumnVideoViewHolder.this.f81795a != null) {
                ColumnVideoViewHolder.this.f81795a.mo88674c(this.f81883a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: r */
    private void m88417r(View itemView) {
        this.f81878d = itemView.findViewById(C8207R.id.ll_container);
        this.f81879e = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_title);
        this.f81880f = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_column_more);
        this.f81881g = (HomeVideoView1) itemView.findViewById(C8207R.id.video_style1);
        this.f81882h = (HomeVideoView2) itemView.findViewById(C8207R.id.video_style2);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        this.f81878d.setVisibility(8);
        this.f81880f.setVisibility(8);
        this.f81881g.setVisibility(8);
        this.f81882h.setVisibility(8);
        if (data == null) {
            return;
        }
        this.f81878d.setVisibility(0);
        this.f81879e.setText(data.getTitle());
        if (data.getMoreType() == 1) {
            this.f81880f.setVisibility(0);
            m88418s(data);
        }
        List<ColumnData> data2 = data.getData();
        if (data2 == null || data2.isEmpty()) {
            return;
        }
        if ("1".equals(data.getStyleType())) {
            this.f81881g.m88828b(data2);
            this.f81881g.setListener(this.f81795a);
            this.f81881g.setVisibility(0);
        } else {
            this.f81882h.m88835b(data2);
            this.f81882h.setListener(this.f81795a);
            this.f81882h.setVisibility(0);
        }
    }

    /* renamed from: s */
    public final void m88418s(final RecommendData data) {
        this.f81880f.setOnClickListener(new ViewOnClickListenerC22204a(data));
    }

    public ColumnVideoViewHolder(View itemView) {
        super(itemView);
        m88417r(itemView);
    }
}
