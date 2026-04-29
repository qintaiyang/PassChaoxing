package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnGroupViewHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HDecoration;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1021vm.InterfaceC40762a;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColumnGroupViewHolder extends AbsHomeRecommendViewHolder implements InterfaceC40548b, HomeHorizontalView.InterfaceC22344c {

    /* renamed from: d */
    public TextView f81843d;

    /* renamed from: e */
    public TextView f81844e;

    /* renamed from: f */
    public HomeHorizontalView f81845f;

    /* renamed from: g */
    public LinearLayout f81846g;

    /* renamed from: h */
    public TextView f81847h;

    /* renamed from: i */
    public TextView f81848i;

    /* renamed from: j */
    public RelativeLayout f81849j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnGroupViewHolder$a */
    public class C22199a extends HomeHorizontalView.HViewHolder {

        /* renamed from: b */
        public RelativeLayout f81850b;

        /* renamed from: c */
        public RoundedImageView f81851c;

        /* renamed from: d */
        public AppCompatTextView f81852d;

        /* renamed from: e */
        public AppCompatTextView f81853e;

        /* renamed from: f */
        public AppCompatTextView f81854f;

        public C22199a(View itemView) {
            super(itemView);
            this.f81850b = (RelativeLayout) itemView.findViewById(C8207R.id.rl_container);
            this.f81851c = (RoundedImageView) itemView.findViewById(C8207R.id.iv_group_avatar);
            this.f81852d = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_group_title);
            this.f81853e = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_group_creator);
            this.f81854f = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_group_join);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(C6514d.m23592a(C8104e.m30969l().m30979m(), 6.0f));
            gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
            gradientDrawable.setStroke((int) C6514d.m23592a(C8104e.m30969l().m30979m(), 0.0f), Color.parseColor("#E3E4E8"));
            this.f81850b.setBackground(gradientDrawable);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.HViewHolder
        /* renamed from: j */
        public void mo88372j(Object data, HRecyclerView.Mode mode, int position) {
            if (data instanceof ColumnData) {
                ColumnData columnData = (ColumnData) data;
                m88393m(columnData);
                if (columnData.getInfo() != null) {
                    C26119y.m106942q(this.f81851c.getContext(), columnData.getInfo().getThumb(), this.f81851c, C8207R.drawable.bg_img_default);
                    this.f81852d.setText(columnData.getInfo().getTitle());
                    this.f81853e.setText(columnData.getInfo().getAuthor());
                }
                this.f81854f.setVisibility(0);
                boolean z11 = columnData.getStatus() == ColumnData.STATUS_YES;
                this.f81854f.setText(z11 ? C8207R.string.string_home_group_joined : C8207R.string.string_home_group_join);
                this.f81854f.setTextColor(Color.parseColor(z11 ? "#B1B2B3" : WheelView.f45509w));
                m88394n(z11);
            }
        }

        /* renamed from: m */
        public final void m88393m(final ColumnData columnData) {
            this.f81851c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ColumnGroupViewHolder.C22199a.m88392l(this.f81985a, columnData, view);
                }
            });
            this.f81854f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ColumnGroupViewHolder.C22199a.m88391k(this.f81987a, columnData, view);
                }
            });
        }

        /* renamed from: n */
        public final void m88394n(boolean isJoin) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(C6514d.m23592a(C8104e.m30969l().m30979m(), 15.0f));
            if (isJoin) {
                gradientDrawable.setColor(Color.parseColor("#F5F6F7"));
            } else {
                gradientDrawable.setColor(Color.parseColor("#1A0099FF"));
            }
            this.f81854f.setBackground(gradientDrawable);
        }

        /* renamed from: k */
        public static /* synthetic */ void m88391k(C22199a c22199a, ColumnData columnData, View view) {
            c22199a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ColumnGroupViewHolder.this.f81795a != null) {
                if (columnData.getStatus() == 1) {
                    ColumnGroupViewHolder.this.f81795a.mo88676e(columnData);
                } else {
                    ColumnGroupViewHolder.this.f81795a.mo88675d(columnData);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: l */
        public static /* synthetic */ void m88392l(C22199a c22199a, ColumnData columnData, View view) {
            c22199a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ColumnGroupViewHolder.this.f81795a != null) {
                ColumnGroupViewHolder.this.f81795a.mo88676e(columnData);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: e */
    public float mo88366e() {
        return 0.0f;
    }

    /* renamed from: v */
    private void m88387v() {
        this.f81843d = (TextView) this.itemView.findViewById(C8207R.id.tv_column_title);
        this.f81844e = (TextView) this.itemView.findViewById(C8207R.id.tv_column_more);
        this.f81845f = (HomeHorizontalView) this.itemView.findViewById(C8207R.id.view_column_horizontal);
        m88388w(20, 25);
        this.f81846g = (LinearLayout) this.itemView.findViewById(C8207R.id.ll_column_desc);
        this.f81847h = (TextView) this.itemView.findViewById(C8207R.id.tv_column_desc);
        this.f81848i = (TextView) this.itemView.findViewById(C8207R.id.tv_column_desc2);
        this.f81849j = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_column_title);
        this.f81844e.setVisibility(8);
        this.f81846g.setVisibility(8);
        this.f81845f.setVHCreator(this);
        this.itemView.setBackgroundColor(Color.parseColor("#FFF5F6F7"));
    }

    /* renamed from: w */
    private void m88388w(int top2, int bottom) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81845f.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        layoutParams.topMargin = (int) C6514d.m23592a(this.itemView.getContext(), top2);
        layoutParams.bottomMargin = (int) C6514d.m23592a(this.itemView.getContext(), bottom);
        this.f81845f.setLayoutParams(layoutParams);
    }

    /* renamed from: x */
    private void m88389x(final RecommendData data) {
        this.f81844e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColumnGroupViewHolder.m88381p(this.f81983a, data, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
    /* renamed from: g */
    public HomeHorizontalView.HViewHolder mo88367g(ViewGroup parent) {
        return new C22199a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_home_recommend_column_group, parent, false));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData recommendData) {
        this.f81843d.setText(recommendData.getTitle());
        this.f81844e.setVisibility(recommendData.getMoreType() == 1 ? 0 : 8);
        m88389x(recommendData);
        this.f81845f.setMode(HRecyclerView.Mode.LINEAR);
        int iM23592a = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
        this.f81845f.setHDecoration(new HDecoration(iM23592a, (int) C6514d.m23592a(this.itemView.getContext(), 10.0f), iM23592a));
        this.f81845f.setData(recommendData.getData());
    }

    /* renamed from: y */
    public final void m88390y() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81849j.getLayoutParams();
        layoutParams.leftMargin = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
        layoutParams.rightMargin = (int) C6514d.m23592a(this.itemView.getContext(), 15.0f);
        this.f81849j.setLayoutParams(layoutParams);
    }

    public ColumnGroupViewHolder(View itemView) {
        super(itemView);
        m88387v();
    }

    /* renamed from: p */
    public static /* synthetic */ void m88381p(ColumnGroupViewHolder columnGroupViewHolder, RecommendData recommendData, View view) {
        columnGroupViewHolder.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC40762a interfaceC40762a = columnGroupViewHolder.f81795a;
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
