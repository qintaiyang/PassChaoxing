package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnBookViewHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HDecoration;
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
public class ColumnBookViewHolder extends AbsHomeRecommendViewHolder implements InterfaceC40548b, HomeHorizontalView.InterfaceC22344c {

    /* renamed from: d */
    public TextView f81824d;

    /* renamed from: e */
    public TextView f81825e;

    /* renamed from: f */
    public HomeHorizontalView f81826f;

    /* renamed from: g */
    public LinearLayout f81827g;

    /* renamed from: h */
    public TextView f81828h;

    /* renamed from: i */
    public TextView f81829i;

    /* renamed from: j */
    public LinearLayout f81830j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnBookViewHolder$a */
    public class C22196a extends HomeHorizontalView.HViewHolder {

        /* renamed from: b */
        public ImageView f81831b;

        /* renamed from: c */
        public TextView f81832c;

        public C22196a(View itemView) {
            super(itemView);
            this.f81831b = (ImageView) itemView.findViewById(C8207R.id.iv_column_book);
            this.f81832c = (TextView) itemView.findViewById(C8207R.id.tv_column_book_title);
        }

        /* renamed from: l */
        public final void m88373l(final Object data) {
            if (data instanceof ColumnData) {
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ColumnBookViewHolder.C22196a.m88371k(this.f81981a, data, view);
                    }
                });
            } else {
                this.itemView.setOnClickListener(null);
            }
        }

        /* renamed from: k */
        public static /* synthetic */ void m88371k(C22196a c22196a, Object obj, View view) {
            c22196a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ColumnBookViewHolder.this.f81795a != null) {
                ColumnBookViewHolder.this.f81795a.mo88672a((ColumnData) obj);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.HViewHolder
        /* renamed from: j */
        public void mo88372j(Object data, HRecyclerView.Mode mode, int position) {
            int i11;
            m88373l(data);
            TextView textView = this.f81832c;
            if (HRecyclerView.Mode.LINEAR == mode) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            if (data instanceof ColumnData) {
                ColumnData columnData = (ColumnData) data;
                if (columnData.getInfo() != null) {
                    C26119y.m106942q(this.f81831b.getContext(), columnData.getInfo().getThumb(), this.f81831b, C8207R.drawable.bg_img_default);
                    this.f81832c.setText(columnData.getInfo().getTitle());
                    return;
                }
            }
            this.f81831b.setImageResource(C8207R.drawable.bg_img_default);
            this.f81832c.setText("");
        }
    }

    /* renamed from: s */
    private void m88364s() {
        this.f81824d = (TextView) this.itemView.findViewById(C8207R.id.tv_column_title);
        this.f81825e = (TextView) this.itemView.findViewById(C8207R.id.tv_column_more);
        this.f81826f = (HomeHorizontalView) this.itemView.findViewById(C8207R.id.view_column_horizontal);
        this.f81827g = (LinearLayout) this.itemView.findViewById(C8207R.id.ll_column_desc);
        this.f81828h = (TextView) this.itemView.findViewById(C8207R.id.tv_column_desc);
        this.f81829i = (TextView) this.itemView.findViewById(C8207R.id.tv_column_desc2);
        this.f81830j = (LinearLayout) this.itemView.findViewById(C8207R.id.ll_container);
        this.f81825e.setVisibility(8);
        this.f81827g.setVisibility(8);
        this.f81826f.setVHCreator(this);
        this.itemView.setBackgroundResource(C8207R.drawable.bg_home__white);
    }

    /* renamed from: v */
    private void m88365v(final RecommendData data) {
        this.f81825e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColumnBookViewHolder.m88361p(this.f81979a, data, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: g */
    public HomeHorizontalView.HViewHolder mo88367g(ViewGroup parent) {
        return new C22196a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_home_recommend_column_book, parent, false));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: i */
    public void mo88368i(HomeHorizontalView.HViewHolder holder, Object data, int position) {
        if (data instanceof ColumnData) {
            ColumnData columnData = (ColumnData) data;
            if (columnData.getInfo() != null) {
                this.f81828h.setText(columnData.getInfo().getTitle());
                this.f81829i.setText(columnData.getInfo().getIntro());
                return;
            }
        }
        this.f81828h.setText("");
        this.f81829i.setText("");
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData recommendData) {
        this.f81824d.setText(recommendData.getTitle());
        this.f81825e.setVisibility(recommendData.getMoreType() == 1 ? 0 : 8);
        m88365v(recommendData);
        if ("1".equals(recommendData.getStyleType())) {
            m88370u(20, 25);
            this.f81826f.setMode(HRecyclerView.Mode.LINEAR);
            int iM23592a = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
            this.f81826f.setHDecoration(new HDecoration(iM23592a, (int) C6514d.m23592a(this.itemView.getContext(), 10.0f), iM23592a));
            this.f81827g.setVisibility(8);
        } else {
            m88370u(20, 0);
            this.f81826f.setMode(HRecyclerView.Mode.PAGE_SCALE);
            this.f81827g.setVisibility(0);
        }
        this.f81826f.setData(recommendData.getData());
    }

    /* renamed from: t */
    public final void m88369t() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81830j.getLayoutParams();
        layoutParams.leftMargin = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
        layoutParams.rightMargin = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
        this.f81830j.setLayoutParams(layoutParams);
    }

    /* renamed from: u */
    public final void m88370u(int top2, int bottom) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81826f.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        layoutParams.topMargin = (int) C6514d.m23592a(this.itemView.getContext(), top2);
        layoutParams.bottomMargin = (int) C6514d.m23592a(this.itemView.getContext(), bottom);
        this.f81826f.setLayoutParams(layoutParams);
    }

    public ColumnBookViewHolder(View itemView) {
        super(itemView);
        m88364s();
    }

    /* renamed from: p */
    public static /* synthetic */ void m88361p(ColumnBookViewHolder columnBookViewHolder, RecommendData recommendData, View view) {
        columnBookViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC40762a interfaceC40762a = columnBookViewHolder.f81795a;
        if (interfaceC40762a != null) {
            interfaceC40762a.mo88674c(recommendData);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: e */
    public float mo88366e() {
        return 1.3f;
    }
}
