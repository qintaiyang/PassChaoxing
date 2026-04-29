package com.chaoxing.mobile.group;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bi.C2979d;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.TopicKeyWordView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.bean.IaskInfo;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.bean.TopicRewardHeader;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.p230ui.PraiseUserActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import ml.C37777n;
import p1099xu.AbstractC41484a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14178i0 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public LayoutInflater f48851c;

    /* renamed from: d */
    public InterfaceC16019z f48852d;

    /* renamed from: e */
    public int f48853e;

    /* renamed from: f */
    public int f48854f;

    /* renamed from: g */
    public int f48855g;

    /* renamed from: h */
    public int f48856h = 8;

    /* renamed from: i */
    public int f48857i;

    /* renamed from: j */
    public int f48858j;

    /* renamed from: k */
    public boolean f48859k;

    /* renamed from: l */
    public String f48860l;

    /* renamed from: m */
    public int f48861m;

    /* renamed from: n */
    public boolean f48862n;

    /* renamed from: o */
    public TextView f48863o;

    /* renamed from: p */
    public View f48864p;

    /* renamed from: q */
    public TextView f48865q;

    /* renamed from: r */
    public IaskInfo f48866r;

    /* renamed from: s */
    public TopicKeyWordView f48867s;

    /* renamed from: t */
    public Topic f48868t;

    /* renamed from: u */
    public boolean f48869u;

    /* renamed from: v */
    public String f48870v;

    /* renamed from: w */
    public Button f48871w;

    /* renamed from: x */
    public int f48872x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14178i0.this.f48852d != null) {
                C14178i0.this.f48852d.mo59973k(C14178i0.this.f48857i);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14178i0.this.f48852d != null) {
                C14178i0.this.f48852d.mo59971i();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC16019z unused = C14178i0.this.f48852d;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicBody f48876a;

        public d(final TopicBody val$topicBody) {
            this.f48876a = val$topicBody;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(C14178i0.this.f150820a, (Class<?>) PraiseUserActivity.class);
            intent.putExtra("topicId", this.f48876a.getId());
            intent.putExtra(C37777n.f139416o, this.f48876a.getPraise_count());
            intent.putExtra("s_praiseCount", this.f48876a.getS_praiseCount2());
            if (C14178i0.this.f48868t != null && C14178i0.this.f48868t.getGroup() != null) {
                intent.putExtra("bbsid", C14178i0.this.f48868t.getGroup().getBbsid());
            }
            if (!Activity.class.isInstance(C14178i0.this.f150820a)) {
                intent.addFlags(268435456);
            }
            C14178i0.this.f150820a.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14178i0.this.f48852d != null) {
                C14178i0.this.f48852d.mo59970h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14178i0.this.f48852d != null) {
                C14178i0.this.f48852d.mo59968d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$g */
    public class g extends ClickableSpan {
        public g() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            InterfaceC16019z unused = C14178i0.this.f48852d;
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ BaseViewHolder val$baseViewHolder;

        public h(final BaseViewHolder val$baseViewHolder) {
            this.val$baseViewHolder = val$baseViewHolder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$baseViewHolder.itemView.invalidate();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.i0$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14178i0.this.f48852d != null) {
                C14178i0.this.f48852d.mo59969g();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 0;
    }

    /* renamed from: A */
    public void m54711A(int visibility) {
        this.f48872x = visibility;
    }

    /* renamed from: C */
    public void m54713C(Topic topic) {
        this.f48868t = topic;
    }

    /* renamed from: D */
    public void m54714D(InterfaceC16019z topicBodyRewordListener) {
        this.f48852d = topicBodyRewordListener;
    }

    /* renamed from: E */
    public final void m54715E(BaseViewHolder baseViewHolder) {
        if (C26117w.m106867s(this.f48870v)) {
            return;
        }
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.TvTopicClazzLine);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.TvTopicClazzInfo);
        viewM18688t.setVisibility(0);
        textView.setVisibility(0);
        textView.setText(this.f48870v);
    }

    /* renamed from: F */
    public void m54716F(BaseViewHolder baseViewHolder) {
        baseViewHolder.m18688t(C8207R.id.btnReplyOrder).setOnClickListener(new a());
        baseViewHolder.m18688t(C8207R.id.btnBatchSorce).setOnClickListener(new b());
        baseViewHolder.m18688t(C8207R.id.btnReward).setOnClickListener(new c());
    }

    /* renamed from: G */
    public void m54717G(boolean show) {
        this.f48859k = show;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.view_topic_reward;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m54723n(((TopicRewardHeader) parcelable).getTopicBody(), baseViewHolder);
    }

    /* renamed from: j */
    public IaskInfo m54719j() {
        return this.f48866r;
    }

    /* renamed from: k */
    public View m54720k() {
        return this.f48871w;
    }

    /* renamed from: l */
    public void m54721l(int visibility) {
        this.f48855g = visibility;
    }

    /* renamed from: m */
    public void m54722m(String clazzInfo) {
        this.f48870v = clazzInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00c3  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m54723n(final TopicBody topicBody, BaseViewHolder baseViewHolder) {
        if (topicBody == null) {
            return;
        }
        m54716F(baseViewHolder);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.m18688t(C8207R.id.llPraiseUser);
        if (topicBody.getClickPraise() == 1) {
            linearLayout.setOnClickListener(new d(topicBody));
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.TvTopicEditTip);
        if (C26117w.m106865q(topicBody.getUpdateText())) {
            textView.setVisibility(8);
        } else {
            textView.setText(topicBody.getUpdateText());
            textView.setVisibility(0);
        }
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.report);
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.report_img);
        if (!(AccountManager.m97946E().m97969F().getUid() + "").equals(topicBody.getCreaterId() + "")) {
            if ((AccountManager.m97946E().m97969F().getPuid() + "").equals(topicBody.getCreaterPuid() + "")) {
                textView2.setVisibility(8);
                imageView.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                imageView.setVisibility(0);
            }
        }
        textView2.setOnClickListener(new e());
        m54715E(baseViewHolder);
        Button button = (Button) baseViewHolder.m18688t(C8207R.id.btnReplyOrder);
        this.f48871w = (Button) baseViewHolder.m18688t(C8207R.id.btnBatchSorce);
        int i11 = this.f48857i;
        if (i11 == 0) {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_topic_reply_position), (Drawable) null, (Drawable) null, (Drawable) null);
            button.setText(C8207R.string.topic_body_order_tag_time);
            button.setContentDescription("时间排序");
        } else if (i11 == 1) {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_topic_reply_invert), (Drawable) null, (Drawable) null, (Drawable) null);
            button.setText(C8207R.string.topic_body_order_tag_time);
            button.setContentDescription("时间排序");
        } else {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_topic_reply_position), (Drawable) null, (Drawable) null, (Drawable) null);
            button.setText(C8207R.string.topic_body_order_tag_parise);
        }
        if (topicBody.getShowPraise() == 1) {
            linearLayout.setVisibility(this.f48854f);
        } else {
            linearLayout.setVisibility(8);
        }
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.viewLoadAll);
        viewM18688t.setVisibility(this.f48856h);
        viewM18688t.setOnClickListener(new f());
        baseViewHolder.m18688t(C8207R.id.bottom_padding_bg).setVisibility(this.f48855g);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyCount);
        baseViewHolder.m18675W(C8207R.id.tvReplyCount, this.f150820a.getResources().getString(C8207R.string.topiclist_code_reply) + C2979d.m4410a(this.f48858j));
        textView3.setVisibility(8);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.m18688t(C8207R.id.rlPraiseUser);
        Topic topic = this.f48868t;
        if (topic != null && topic.getGroup() != null && this.f48868t.getUserAuth() != null && this.f48868t.getGroup().getIsShowPrice() == 1) {
            int scoreSet = this.f48868t.getUserAuth().getOperationAuth().getScoreSet();
            if (this.f48868t.getGroup().getDeptId() == 10000 && scoreSet == 1) {
                Button button2 = (Button) baseViewHolder.m18688t(C8207R.id.btnBatchSorce);
                this.f48871w = button2;
                button2.setVisibility(0);
                button.setVisibility(8);
            }
        }
        if (this.f48853e == 14) {
            button.setVisibility(8);
            this.f48871w.setVisibility(8);
        } else {
            Topic topic2 = this.f48868t;
            if (topic2 == null || topic2.getGroup() == null || this.f48868t.getUserAuth() == null || this.f48868t.getGroup().getIsShowPrice() != 1) {
                button.setVisibility(this.f48859k ? 0 : 8);
            } else {
                int scoreSet2 = this.f48868t.getUserAuth().getOperationAuth().getScoreSet();
                if (this.f48868t.getGroup().getDeptId() == 10000 && scoreSet2 == 1) {
                    this.f48871w.setVisibility(this.f48859k ? 0 : 8);
                } else {
                    button.setVisibility(this.f48859k ? 0 : 8);
                }
            }
        }
        if (this.f48859k) {
            relativeLayout.setVisibility(0);
        } else if (linearLayout.getVisibility() == 8) {
            relativeLayout.setVisibility(8);
        }
        TextView textView4 = (TextView) baseViewHolder.m18688t(C8207R.id.tvRewardTag);
        if (this.f48861m == 0) {
            textView4.setVisibility(8);
        } else {
            String str = this.f48860l;
            String str2 = str + String.format(this.f150820a.getString(C8207R.string.how_user_reward), Integer.valueOf(this.f48861m));
            g gVar = new g();
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(gVar, str.length(), str2.length(), 33);
            textView4.setText(spannableString);
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
            textView4.setVisibility(0);
        }
        button.setEnabled(this.f48862n);
        if (this.f48853e == C10883e.f36861j) {
            relativeLayout.setVisibility(8);
        } else {
            m54730u(topicBody, baseViewHolder);
        }
        if (!C39327a.f143035m) {
            baseViewHolder.m18688t(C8207R.id.btnReward).setVisibility(8);
        }
        this.f48863o = (TextView) baseViewHolder.m18688t(C8207R.id.tvMark);
        this.f48867s = (TopicKeyWordView) baseViewHolder.m18688t(C8207R.id.keyWordView);
        m54726q(topicBody);
        m54712B(topicBody);
        baseViewHolder.itemView.post(new h(baseViewHolder));
        this.f48864p = baseViewHolder.m18688t(C8207R.id.rl_aiwen);
        this.f48865q = (TextView) baseViewHolder.m18688t(C8207R.id.tv_aiwen_hint);
        if (this.f48855g <= 0 || this.f48866r == null) {
            this.f48864p.setVisibility(8);
        } else {
            this.f48864p.setVisibility(0);
            this.f48865q.setText(this.f48866r.getTipMsg());
        }
        ((LinearLayout) baseViewHolder.m18688t(C8207R.id.rlContent)).setVisibility(this.f48872x);
    }

    /* renamed from: o */
    public void m54724o(int from) {
        this.f48853e = from;
    }

    /* renamed from: p */
    public void m54725p(IaskInfo pIaskInfo) {
        this.f48866r = pIaskInfo;
    }

    /* renamed from: q */
    public final void m54726q(TopicBody topicBody) {
        this.f48867s.setTopicId(topicBody.getId());
        Topic topic = this.f48868t;
        if (topic == null || topic.getGroup() == null || this.f48868t.getGroup().getShowWordCloud() != 1) {
            return;
        }
        if (!this.f48869u || C14108f0.m54200m(this.f48868t)) {
            this.f48867s.setVisibility(8);
            return;
        }
        this.f48867s.setVisibility(0);
        TopicKeyWordView topicKeyWordView = this.f48867s;
        topicKeyWordView.m25945c(topicKeyWordView.f22104f);
    }

    /* renamed from: r */
    public void m54727r(int visibility) {
        this.f48856h = visibility;
    }

    /* renamed from: s */
    public void m54728s(double score) {
        if (score != 0.0d) {
            this.f48863o.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_marked), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f48863o.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        String strValueOf = String.valueOf(score);
        if (strValueOf.endsWith(".0")) {
            strValueOf = this.f150820a.getString(C8207R.string.topiclist_rate) + Constants.COLON_SEPARATOR + strValueOf.substring(0, strValueOf.indexOf(".0"));
        }
        if (score == 0.0d) {
            strValueOf = this.f150820a.getString(C8207R.string.topiclist_rate);
        }
        this.f48863o.setText(strValueOf);
    }

    /* renamed from: t */
    public void m54729t(int visibility) {
        this.f48854f = visibility;
    }

    /* renamed from: u */
    public void m54730u(TopicBody topicBody, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvPraiseUser);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvPraiseCount);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.m18688t(C8207R.id.llPraiseUser);
        Button button = (Button) baseViewHolder.m18688t(C8207R.id.btnReplyOrder);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.m18688t(C8207R.id.rlPraiseUser);
        List<PraiseUser> praise_users = topicBody.getPraise_users();
        String str = "";
        if (praise_users == null || praise_users.isEmpty() || topicBody.getShowPraise() == 0) {
            textView.setText("");
            textView2.setText("");
            linearLayout.setVisibility(8);
            if (button.getVisibility() == 8 && this.f48871w.getVisibility() == 8) {
                relativeLayout.setVisibility(8);
                return;
            }
            return;
        }
        linearLayout.setVisibility(0);
        for (int i11 = 0; i11 < praise_users.size() && i11 < 3; i11++) {
            String uname = praise_users.get(i11).getUname();
            if (uname != null) {
                str = (i11 >= 2 || i11 >= praise_users.size() - 1) ? str + uname : str + uname + "、";
            }
        }
        textView.setText(str + " ");
        if (topicBody.getPraise_count() <= 3) {
            textView2.setText(topicBody.getPraise_count() + " " + (topicBody.getPraise_count() == 1 ? this.f150820a.getString(C8207R.string.pcenter_contents_peoplelikethis1) : this.f150820a.getString(C8207R.string.pcenter_contents_peoplelikethis)));
        } else {
            textView2.setText(this.f150820a.getString(C8207R.string.pcenter_contents_and) + topicBody.getS_praiseCount2() + " " + this.f150820a.getString(C8207R.string.pcenter_contents_peoplelikethis));
        }
        relativeLayout.setVisibility(0);
    }

    /* renamed from: v */
    public void m54731v(boolean replyContent) {
        this.f48869u = replyContent;
    }

    /* renamed from: w */
    public void m54732w(int count) {
        this.f48858j = count;
    }

    /* renamed from: x */
    public void m54733x(int order) {
        this.f48857i = order;
    }

    /* renamed from: y */
    public void m54734y(boolean enable) {
        this.f48862n = enable;
    }

    /* renamed from: z */
    public void m54735z(String personText, int count) {
        this.f48861m = count;
        this.f48860l = personText;
    }

    /* renamed from: B */
    public final void m54712B(TopicBody topicBody) {
        Topic topic;
        ScoreItem score = topicBody.getScore();
        if (score != null) {
            if (score.getAvg_score() > 0.0d) {
                if (AccountManager.m97946E().m97969F().getPuid().equals(String.valueOf(topicBody.getCreaterId()))) {
                    this.f48863o.setVisibility(0);
                }
                String strValueOf = String.valueOf(score.getAvg_score());
                if (strValueOf.endsWith(".0")) {
                    strValueOf = strValueOf.substring(0, strValueOf.indexOf(".0"));
                }
                String string = this.f150820a.getString(C8207R.string.topiclist_rate) + Constants.COLON_SEPARATOR + strValueOf;
                if (score.getAvg_score() == 0.0d) {
                    string = this.f150820a.getString(C8207R.string.topiclist_rate);
                }
                this.f48863o.setText(string);
                if (score.getMy_score() > 0.0f) {
                    this.f48863o.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_marked), (Drawable) null, (Drawable) null, (Drawable) null);
                } else {
                    this.f48863o.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
                }
            } else {
                this.f48863o.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (score.getTotal_num() > 0) {
                this.f48863o.setVisibility(0);
            }
        } else {
            this.f48863o.setVisibility(8);
        }
        if (topicBody.getUserAuth() != null && (topic = this.f48868t) != null && topic.getGroup() != null && this.f48868t.getGroup().getIsShowPrice() == 1) {
            if (topicBody.getUserAuth().getOperationAuth().getScoreSet() == 1) {
                this.f48863o.setVisibility(0);
                this.f48863o.setOnClickListener(new i());
                return;
            } else if (score.getTotal_num() > 0) {
                this.f48863o.setVisibility(0);
                return;
            } else {
                this.f48863o.setVisibility(8);
                return;
            }
        }
        this.f48863o.setVisibility(8);
    }
}
