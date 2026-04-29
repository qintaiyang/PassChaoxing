package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnJournalViewHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1021vm.InterfaceC40762a;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColumnJournalViewHolder extends AbsHomeRecommendViewHolder implements InterfaceC40548b, HomeHorizontalView.InterfaceC22344c {

    /* renamed from: d */
    public TextView f81856d;

    /* renamed from: e */
    public TextView f81857e;

    /* renamed from: f */
    public HomeHorizontalView f81858f;

    /* renamed from: g */
    public LinearLayout f81859g;

    /* renamed from: h */
    public TextView f81860h;

    /* renamed from: i */
    public TextView f81861i;

    /* renamed from: j */
    public RelativeLayout f81862j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnJournalViewHolder$a */
    public class C22200a extends HomeHorizontalView.HViewHolder {

        /* renamed from: b */
        public ImageView f81863b;

        /* renamed from: c */
        public TextView f81864c;

        /* renamed from: d */
        public TextView f81865d;

        /* renamed from: e */
        public LinearLayout f81866e;

        public C22200a(View itemView) {
            super(itemView);
            this.f81866e = (LinearLayout) itemView.findViewById(C8207R.id.ll_journal);
            this.f81863b = (ImageView) itemView.findViewById(C8207R.id.iv_journal);
            this.f81864c = (TextView) itemView.findViewById(C8207R.id.tv_journal_title);
            this.f81865d = (TextView) itemView.findViewById(C8207R.id.tv_journal_desc);
        }

        /* renamed from: m */
        private void m88403m(final Object data) {
            if (data instanceof ColumnData) {
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ColumnJournalViewHolder.C22200a.m88402k(this.f81991a, data, view);
                    }
                });
            } else {
                this.itemView.setOnClickListener(null);
            }
        }

        /* renamed from: l */
        public final void m88404l(int position) {
            if (position == this.f82385a - 1) {
                this.f81866e.setBackgroundResource(C8207R.drawable.ic_home_journal_end_bg);
            } else if (position == 0) {
                this.f81866e.setBackgroundResource(C8207R.drawable.ic_home_journal_start_bg);
            } else {
                this.f81866e.setBackgroundResource(C8207R.drawable.ic_home_journal_middle_bg);
            }
        }

        /* renamed from: k */
        public static /* synthetic */ void m88402k(C22200a c22200a, Object obj, View view) {
            c22200a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ColumnJournalViewHolder.this.f81795a != null) {
                ColumnJournalViewHolder.this.f81795a.mo88672a((ColumnData) obj);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.HViewHolder
        /* renamed from: j */
        public void mo88372j(Object data, HRecyclerView.Mode mode, int position) {
            m88404l(position);
            m88403m(data);
            if (data instanceof ColumnData) {
                ColumnData columnData = (ColumnData) data;
                if (columnData.getInfo() != null) {
                    C26119y.m106942q(this.f81863b.getContext(), columnData.getInfo().getThumb(), this.f81863b, C8207R.drawable.bg_img_default);
                    this.f81864c.setText(columnData.getInfo().getTitle());
                    this.f81865d.setText(columnData.getInfo().getIssue());
                    return;
                }
            }
            this.f81863b.setImageResource(C8207R.drawable.bg_img_default);
            this.f81864c.setText("");
            this.f81865d.setText("");
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: e */
    public float mo88366e() {
        return 0.0f;
    }

    /* renamed from: s */
    private void m88398s() {
        this.f81856d = (TextView) this.itemView.findViewById(C8207R.id.tv_column_title);
        this.f81857e = (TextView) this.itemView.findViewById(C8207R.id.tv_column_more);
        this.f81858f = (HomeHorizontalView) this.itemView.findViewById(C8207R.id.view_column_horizontal);
        m88399t(10, 10);
        this.f81859g = (LinearLayout) this.itemView.findViewById(C8207R.id.ll_column_desc);
        this.f81860h = (TextView) this.itemView.findViewById(C8207R.id.tv_column_desc);
        this.f81861i = (TextView) this.itemView.findViewById(C8207R.id.tv_column_desc2);
        this.f81862j = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_column_title);
        this.f81857e.setVisibility(8);
        this.f81859g.setVisibility(8);
        this.f81858f.setVHCreator(this);
        this.itemView.setBackgroundColor(-1);
    }

    /* renamed from: t */
    private void m88399t(int top2, int bottom) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81858f.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        layoutParams.topMargin = (int) C6514d.m23592a(this.itemView.getContext(), top2);
        layoutParams.bottomMargin = (int) C6514d.m23592a(this.itemView.getContext(), bottom);
        this.f81858f.setLayoutParams(layoutParams);
    }

    /* renamed from: u */
    private void m88400u(final RecommendData data) {
        this.f81857e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColumnJournalViewHolder.m88395p(this.f81989a, data, view);
            }
        });
    }

    /* renamed from: v */
    private void m88401v() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81862j.getLayoutParams();
        layoutParams.leftMargin = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
        layoutParams.rightMargin = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
        this.f81862j.setLayoutParams(layoutParams);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: g */
    public HomeHorizontalView.HViewHolder mo88367g(ViewGroup parent) {
        return new C22200a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_home_recommend_column_journal, parent, false));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData recommendData) {
        this.f81856d.setText(recommendData.getTitle());
        this.f81857e.setVisibility(recommendData.getMoreType() == 1 ? 0 : 8);
        m88400u(recommendData);
        this.f81858f.setMode(HRecyclerView.Mode.LINEAR);
        this.f81858f.setData(recommendData.getData());
    }

    public ColumnJournalViewHolder(View itemView) {
        super(itemView);
        m88398s();
    }

    /* renamed from: p */
    public static /* synthetic */ void m88395p(ColumnJournalViewHolder columnJournalViewHolder, RecommendData recommendData, View view) {
        columnJournalViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC40762a interfaceC40762a = columnJournalViewHolder.f81795a;
        if (interfaceC40762a != null) {
            interfaceC40762a.mo88674c(recommendData);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: i */
    public void mo88368i(HomeHorizontalView.HViewHolder holder, Object data, int position) {
    }
}
