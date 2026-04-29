package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter;
import com.chaoxing.mobile.study.home.mainpage.bean.OtherInfo;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.bean.ResourceInfo;
import com.chaoxing.mobile.study.home.mainpage.view.RecommendImageLayout;
import com.chaoxing.mobile.webapp.preload.task.C23293a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;
import p862pp.C39124d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendViewHolder extends AbsHomeRecommendViewHolder {

    /* renamed from: d */
    public LinearLayout f81931d;

    /* renamed from: e */
    public AppCompatTextView f81932e;

    /* renamed from: f */
    public AppCompatTextView f81933f;

    /* renamed from: g */
    public ImageView f81934g;

    /* renamed from: h */
    public RecommendImageLayout f81935h;

    /* renamed from: i */
    public View f81936i;

    /* renamed from: j */
    public View f81937j;

    /* renamed from: k */
    public RoundedImageView f81938k;

    /* renamed from: l */
    public AppCompatTextView f81939l;

    /* renamed from: m */
    public AppCompatTextView f81940m;

    /* renamed from: n */
    public AppCompatTextView f81941n;

    /* renamed from: o */
    public AppCompatTextView f81942o;

    /* renamed from: p */
    public View f81943p;

    /* renamed from: q */
    public RelativeLayout f81944q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder$a */
    public class ViewOnClickListenerC22213a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81945a;

        public ViewOnClickListenerC22213a(final RecommendData val$data) {
            this.f81945a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendViewHolder.this.f81796b != null) {
                RecommendViewHolder.this.f81796b.mo88681e(this.f81945a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder$b */
    public class ViewOnClickListenerC22214b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81947a;

        public ViewOnClickListenerC22214b(final RecommendData val$data) {
            this.f81947a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendViewHolder.this.f81796b != null) {
                RecommendViewHolder.this.f81796b.mo88679c(this.f81947a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder$c */
    public class ViewOnClickListenerC22215c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81949a;

        public ViewOnClickListenerC22215c(final RecommendData val$data) {
            this.f81949a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendViewHolder.this.f81796b != null) {
                RecommendViewHolder.this.f81796b.mo88678b(this.f81949a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder$d */
    public class ViewOnClickListenerC22216d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81951a;

        /* renamed from: b */
        public final /* synthetic */ int f81952b;

        public ViewOnClickListenerC22216d(final RecommendData val$data, final int val$status) {
            this.f81951a = val$data;
            this.f81952b = val$status;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendViewHolder.this.f81796b != null) {
                RecommendViewHolder.this.f81796b.mo88682f(this.f81951a, this.f81952b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder$e */
    public class ViewOnClickListenerC22217e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81954a;

        public ViewOnClickListenerC22217e(final RecommendData val$data) {
            this.f81954a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (RecommendViewHolder.this.f81796b != null) {
                RecommendViewHolder.this.f81796b.mo88683g(view, this.f81954a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder$f */
    public class ViewOnClickListenerC22218f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81956a;

        public ViewOnClickListenerC22218f(final RecommendData val$data) {
            this.f81956a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendViewHolder.this.f81796b != null) {
                RecommendViewHolder.this.f81796b.mo88677a(this.f81956a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendViewHolder$g */
    public class ViewOnClickListenerC22219g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81958a;

        public ViewOnClickListenerC22219g(final RecommendData val$data) {
            this.f81958a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendViewHolder.this.f81796b != null) {
                RecommendViewHolder.this.f81796b.mo88680d(this.f81958a.getCreatorPuid() + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: O */
    public final void m88478O(RecommendData data) {
        m88472I(38, 0, 4);
        TextView textView = (TextView) this.f81943p.findViewById(C8207R.id.tv_btn1);
        TextView textView2 = (TextView) this.f81943p.findViewById(C8207R.id.tv_btn2);
        ImageView imageView = (ImageView) this.f81943p.findViewById(C8207R.id.iv_btn2);
        textView.setText(data.getReplyCount() + "");
        textView2.setText(data.getPraiseCount() + "");
        imageView.setImageResource(data.getIsPraise() == RecommendData.PRAISE_NO ? C8207R.drawable.ic_main_recommend_prise : C8207R.drawable.ic_main_recommend_prised);
        this.f81943p.setVisibility(0);
        this.f81943p.findViewById(C8207R.id.rl_btn1).setOnClickListener(new ViewOnClickListenerC22213a(data));
        this.f81943p.findViewById(C8207R.id.rl_btn2).setOnClickListener(new ViewOnClickListenerC22214b(data));
        this.f81943p.findViewById(C8207R.id.rl_btn3).setOnClickListener(new ViewOnClickListenerC22215c(data));
    }

    /* renamed from: D */
    private void m88454D() {
        this.f81931d = (LinearLayout) this.itemView.findViewById(C8207R.id.ll_recommend_container);
        this.f81932e = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f81935h = (RecommendImageLayout) this.itemView.findViewById(C8207R.id.ll_images);
        this.f81933f = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_content);
        this.f81934g = (ImageView) this.itemView.findViewById(C8207R.id.iv_del);
        this.f81936i = this.itemView.findViewById(C8207R.id.view_divider);
        this.f81937j = this.itemView.findViewById(C8207R.id.ll_top);
        this.f81938k = (RoundedImageView) this.itemView.findViewById(C8207R.id.iv_avatar);
        this.f81939l = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_name);
        this.f81940m = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_info);
        this.f81941n = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_focus);
        this.f81942o = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_summary);
        this.f81943p = this.itemView.findViewById(C8207R.id.ll_buttons);
        this.f81944q = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_bottom);
    }

    /* renamed from: R */
    private void m88455R(RecommendData data) {
        MainPageListAdapter.InterfaceC22192b interfaceC22192b = this.f81797c;
        if (interfaceC22192b != null) {
            boolean zMo88348a = interfaceC22192b.mo88348a(data);
            this.f81932e.setTextColor(this.f81932e.getContext().getResources().getColor(zMo88348a ? C8207R.color.home_color_looked : C8207R.color.home_color_title));
            this.f81942o.setTextColor(this.f81942o.getContext().getResources().getColor(zMo88348a ? C8207R.color.home_color_looked : C8207R.color.home_color_content));
        }
    }

    /* renamed from: T */
    private void m88456T(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22217e(data));
    }

    /* renamed from: F */
    public final void m88469F(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22218f(data));
    }

    /* renamed from: H */
    public final void m88471H(boolean isOval, int width, int height, int cornerRadiu) {
        ViewGroup.LayoutParams layoutParams = this.f81938k.getLayoutParams();
        layoutParams.width = (int) C6514d.m23592a(this.f81938k.getContext(), width);
        layoutParams.height = (int) C6514d.m23592a(this.f81938k.getContext(), height);
        this.f81938k.setLayoutParams(layoutParams);
        this.f81938k.setOval(isOval);
        if (isOval) {
            return;
        }
        RoundedImageView roundedImageView = this.f81938k;
        roundedImageView.setCornerRadius(C6514d.m23592a(roundedImageView.getContext(), cornerRadiu));
    }

    /* renamed from: I */
    public final void m88472I(int height, int bottomMargin, int topMargin) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81944q.getLayoutParams();
        layoutParams.height = (int) C6514d.m23592a(this.f81944q.getContext(), height);
        layoutParams.bottomMargin = (int) C6514d.m23592a(this.f81944q.getContext(), bottomMargin);
        layoutParams.topMargin = (int) C6514d.m23592a(this.f81944q.getContext(), topMargin);
        this.f81944q.setLayoutParams(layoutParams);
    }

    /* renamed from: J */
    public final void m88473J(RecommendData data) {
        this.f81937j.setVisibility(0);
        if (data.getScholarStyle() == 1) {
            m88480Q(data);
        } else {
            m88477N(this.f81939l, 9.0f);
            C26119y.m106942q(this.f81937j.getContext(), ImageUrlBuilder.m98169l(data.getCover()).m98180k(120).m98171b(), this.f81938k, C8207R.drawable.bg_img_default);
            ResourceInfo info = data.getInfo();
            this.f81939l.setText(info == null ? "" : info.getSpecial());
        }
        m88469F(this.f81937j, data);
    }

    /* renamed from: L */
    public final void m88475L(RecommendData data, int status) {
        this.f81941n.setOnClickListener(new ViewOnClickListenerC22216d(data, status));
    }

    /* renamed from: M */
    public void m88476M(RecommendData data) {
        SourceConfig sourceConfig;
        this.f81937j.setVisibility(0);
        if (data.getScholarStyle() == 1) {
            m88480Q(data);
        } else {
            m88477N(this.f81939l, 9.0f);
            m88471H(false, 34, 45, 2);
            ResourceInfo info = data.getInfo();
            this.f81939l.setText(info == null ? "" : info.getJournal());
            Resource resource = data.getResource();
            if (resource != null) {
                Object contents = resource.getContents();
                if ((contents instanceof ResWeb) && (sourceConfig = ((ResWeb) contents).getSourceConfig()) != null) {
                    C26119y.m106942q(this.f81937j.getContext(), ImageUrlBuilder.m98169l(sourceConfig.getSubjectLogo()).m98180k(120).m98171b(), this.f81938k, C8207R.drawable.bg_img_default);
                    String year = sourceConfig.getYear() == null ? "" : sourceConfig.getYear();
                    String issue = sourceConfig.getIssue() != null ? sourceConfig.getIssue() : "";
                    String str = year + this.f81940m.getContext().getString(C8207R.string.string_commen_year) + " " + issue;
                    if (!C33960f.m137127c(str)) {
                        this.f81940m.setText(str);
                        this.f81940m.setVisibility(0);
                    }
                }
            }
        }
        m88469F(this.f81937j, data);
    }

    /* renamed from: P */
    public final void m88479P(RecommendData recommendData) {
        this.f81938k.setOval(false);
        RoundedImageView roundedImageView = this.f81938k;
        roundedImageView.setCornerRadius(C6514d.m23592a(roundedImageView.getContext(), 4.0f));
        OtherInfo other = recommendData.getOther();
        if (!C33960f.m137127c(other.getIsFocus()) && other.getIsFocus().equals("1")) {
            if (recommendData.getScholarStyle() == 1) {
                m88480Q(recommendData);
            } else {
                C26119y.m106942q(this.f81937j.getContext(), ImageUrlBuilder.m98169l(other.getAvatar()).m98180k(120).m98171b(), this.f81938k, C8207R.drawable.bg_img_default);
                this.f81939l.setText(recommendData.getInfo() == null ? "" : recommendData.getInfo().getAuthor());
                String field2 = recommendData.getInfo() == null ? "" : recommendData.getInfo().getField2();
                if (!C33960f.m137127c(field2)) {
                    this.f81940m.setText(field2);
                    this.f81940m.setVisibility(0);
                }
                m88468E(this.f81938k, recommendData);
                boolean zM98822j0 = C24207u.m98746M(this.f81937j.getContext()).m98822j0(recommendData.getCreatorPuid() + "");
                if (zM98822j0) {
                    this.f81941n.setText(this.f81937j.getContext().getString(C8207R.string.user_Focused));
                    this.f81941n.setTextColor(Color.parseColor("#CCCCCC"));
                    this.f81941n.setBackgroundResource(C8207R.drawable.bg_home_focus_yes);
                } else {
                    this.f81941n.setText("+" + this.f81937j.getContext().getString(C8207R.string.user_unFocus));
                    this.f81941n.setTextColor(Color.parseColor(WheelView.f45509w));
                    this.f81941n.setBackgroundResource(C8207R.drawable.bg_home_focus_no);
                }
                this.f81941n.setVisibility(0);
                m88475L(recommendData, zM98822j0 ? 1 : 0);
            }
            this.f81937j.setVisibility(0);
        }
        m88478O(recommendData);
    }

    /* renamed from: S */
    public final void m88481S(RecommendData data) {
        this.f81937j.setVisibility(0);
        C26119y.m106942q(this.f81937j.getContext(), ImageUrlBuilder.m98169l(data.getCover()).m98180k(120).m98171b(), this.f81938k, C8207R.drawable.bg_img_default);
        ResourceInfo info = data.getInfo();
        this.f81939l.setText(info == null ? "" : info.getGroup());
    }

    /* renamed from: U */
    public final void m88482U(RecommendData data) {
        if (RecommendType.InterfaceC22189g.f81787f.equals(data.getResourceType())) {
            m88473J(data);
        } else if (RecommendType.InterfaceC22189g.f81788g.equals(data.getResourceType())) {
            m88476M(data);
        } else if (RecommendType.InterfaceC22189g.f81789h.equals(data.getResourceType())) {
            m88481S(data);
        } else if (RecommendType.InterfaceC22189g.f81785d.equals(data.getResourceType())) {
            m88479P(data);
            m88470G(data);
        } else {
            this.f81933f.setText(data.getInfo2());
            this.f81933f.setVisibility(0);
        }
        m88474K(data);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData homeRecommend) {
        this.f81931d.setVisibility(8);
        this.f81937j.setVisibility(8);
        this.f81941n.setVisibility(8);
        this.f81942o.setVisibility(8);
        this.f81940m.setVisibility(8);
        this.f81943p.setVisibility(8);
        this.f81933f.setVisibility(8);
        this.f81937j.setClickable(false);
        m88472I(28, 7, 0);
        if (homeRecommend == null) {
            return;
        }
        this.f81931d.setVisibility(0);
        m88471H(true, 40, 40, 0);
        m88477N(this.f81939l, 15.0f);
        m88482U(homeRecommend);
        m88456T(this.f81934g, homeRecommend);
    }

    public RecommendViewHolder(View itemView) {
        super(itemView);
        m88454D();
    }

    /* renamed from: E */
    public final void m88468E(View view, RecommendData data) {
        if (data.getCreatorPuid() == 0) {
            return;
        }
        view.setOnClickListener(new ViewOnClickListenerC22219g(data));
    }

    /* renamed from: G */
    public final void m88470G(RecommendData data) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137137m(puid)) {
            if (!C26117w.m106852d(data.getCreatorPuid() + "", puid)) {
                C39124d.m159282d().m159283b(new C23293a(data.getResourceId(), 0, false));
            }
        }
    }

    /* renamed from: K */
    public final void m88474K(RecommendData data) {
        m88455R(data);
        this.f81932e.setText(data.getTitle());
        if (!C33960f.m137127c(data.getSummary())) {
            this.f81942o.setText(data.getSummary());
            this.f81942o.setVisibility(0);
        }
        m88483V(data);
    }

    /* renamed from: N */
    public final void m88477N(TextView tv2, float margin) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tv2.getLayoutParams();
        layoutParams.leftMargin = (int) C6514d.m23592a(tv2.getContext(), margin);
        tv2.setLayoutParams(layoutParams);
    }

    /* renamed from: Q */
    public final void m88480Q(RecommendData data) {
        String avatar;
        String field1;
        OtherInfo other = data.getOther();
        String field2 = "";
        if (other == null) {
            avatar = "";
        } else {
            avatar = other.getAvatar();
        }
        C26119y.m106942q(this.f81937j.getContext(), ImageUrlBuilder.m98169l(avatar).m98180k(120).m98171b(), this.f81938k, C8207R.drawable.bg_img_default);
        ResourceInfo info = data.getInfo();
        if (info == null) {
            field1 = "";
        } else {
            field1 = info.getField1();
        }
        if (info != null) {
            field2 = info.getField2();
        }
        this.f81939l.setText(field1);
        if (!C33960f.m137127c(field2)) {
            this.f81940m.setText(field2);
            this.f81940m.setVisibility(0);
        }
    }

    /* renamed from: V */
    public final void m88483V(RecommendData data) {
        if (data.getThumb() != null && !data.getThumb().isEmpty()) {
            List<String> thumb = data.getThumb();
            if (thumb.size() > 3) {
                thumb = thumb.subList(0, 3);
            }
            this.f81935h.m88870d(thumb, data.getStyleType());
            return;
        }
        this.f81935h.setVisibility(8);
    }
}
