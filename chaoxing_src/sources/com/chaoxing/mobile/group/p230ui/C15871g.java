package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.bean.AttactionItem;
import com.chaoxing.mobile.group.bean.CateBean;
import com.chaoxing.mobile.group.bean.CommentValudateBean;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15871g extends BaseAdapter {

    /* renamed from: a */
    public Context f55866a;

    /* renamed from: b */
    public ArrayList<CommentValudateBean> f55867b;

    /* renamed from: c */
    public ArrayList<CateBean> f55868c;

    /* renamed from: d */
    public List<UserFlower> f55869d;

    /* renamed from: e */
    public List<AttactionItem> f55870e;

    /* renamed from: f */
    public t0 f55871f;

    /* renamed from: g */
    public List<View> f55872g;

    /* renamed from: h */
    public int f55873h;

    /* renamed from: i */
    public CommentValudateBean f55874i;

    /* renamed from: j */
    public int f55875j;

    /* renamed from: k */
    public int f55876k;

    /* renamed from: l */
    public int f55877l;

    /* renamed from: m */
    public int f55878m;

    /* renamed from: n */
    public C24207u f55879n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55880a;

        public a(final CommentValudateBean val$item) {
            this.f55880a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55880a.getStatus() != 0 && this.f55880a.getStatus() != -1 && this.f55880a.getStatus() != -2 && C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56578h(this.f55880a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$a0 */
    public class a0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55882a;

        /* renamed from: b */
        public final /* synthetic */ u0 f55883b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.g$a0$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (C15871g.this.f55871f != null) {
                    a0 a0Var = a0.this;
                    C15871g.this.m61180A(a0Var.f55883b);
                    C15871g.this.f55871f.mo56573c(a0.this.f55882a, 1);
                }
            }
        }

        public a0(final CommentValudateBean val$item, final u0 val$viewHolder) {
            this.f55882a = val$item;
            this.f55883b = val$viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55882a.getIscheck() != 1) {
                C14125v.m54297l(C15871g.this.f55866a, this.f55882a.getGid() + "", null, null, this.f55882a.getId() + "");
            } else {
                CustomerDialog customerDialog = new CustomerDialog(C15871g.this.f55866a);
                customerDialog.m24858C(C15871g.this.f55866a.getString(C8207R.string.commentvalidate_isprivateg_group));
                customerDialog.m24869N(C15871g.this.f55866a.getString(C8207R.string.validate_listview_Sure), new a()).m24864I(C15871g.this.f55866a.getString(C8207R.string.validate_listview_Cancel), null);
                customerDialog.show();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55886a;

        public b(final CommentValudateBean val$item) {
            this.f55886a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55886a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$b0 */
    public class b0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55888a;

        /* renamed from: b */
        public final /* synthetic */ u0 f55889b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.g$b0$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (C15871g.this.f55871f != null) {
                    b0 b0Var = b0.this;
                    C15871g.this.m61180A(b0Var.f55889b);
                    C15871g.this.f55871f.mo56573c(b0.this.f55888a, 1);
                }
            }
        }

        public b0(final CommentValudateBean val$item, final u0 val$viewHolder) {
            this.f55888a = val$item;
            this.f55889b = val$viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55888a.getIscheck() != 1) {
                C14125v.m54297l(C15871g.this.f55866a, this.f55888a.getGid() + "", null, null, this.f55888a.getId() + "");
            } else {
                CustomerDialog customerDialog = new CustomerDialog(C15871g.this.f55866a);
                customerDialog.m24858C(C15871g.this.f55866a.getString(C8207R.string.commentvalidate_isprivateg_group));
                customerDialog.m24869N(C15871g.this.f55866a.getString(C8207R.string.validate_listview_Sure), new a()).m24864I(C15871g.this.f55866a.getString(C8207R.string.validate_listview_Cancel), null);
                customerDialog.show();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55892a;

        public c(final CommentValudateBean val$item) {
            this.f55892a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55892a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$c0 */
    public class c0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55894a;

        public c0(final CommentValudateBean val$item) {
            this.f55894a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55894a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55896a;

        public d(final CommentValudateBean val$item) {
            this.f55896a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55896a.getStatus() != 0 && this.f55896a.getStatus() != -1 && this.f55896a.getStatus() != -2 && C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56578h(this.f55896a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$d0 */
    public class d0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55898a;

        public d0(final CommentValudateBean val$item) {
            this.f55898a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55898a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55900a;

        public e(final CommentValudateBean val$item) {
            this.f55900a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55900a.getStatus() != 0 && this.f55900a.getStatus() != -1 && this.f55900a.getStatus() != -2 && C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56578h(this.f55900a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$e0 */
    public class e0 extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55902a;

        public e0(final CommentValudateBean val$item) {
            this.f55902a = val$item;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C14125v.m54297l(C15871g.this.f55866a, this.f55902a.getGid() + "", null, null, this.f55902a.getId() + "");
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55904a;

        public f(final CommentValudateBean val$item) {
            this.f55904a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56574d(this.f55904a.getSender(), this.f55904a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$f0 */
    public class f0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55906a;

        public f0(final CommentValudateBean val$item) {
            this.f55906a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55906a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55908a;

        public g(final CommentValudateBean val$item) {
            this.f55908a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56574d(this.f55908a.getSender(), this.f55908a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$g0 */
    public class g0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55910a;

        public g0(final CommentValudateBean val$item) {
            this.f55910a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56574d(this.f55910a.getSender(), this.f55910a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$h0 */
    public class h0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55913a;

        public h0(final CommentValudateBean val$item) {
            this.f55913a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55913a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55915a;

        public i(final CommentValudateBean val$item) {
            this.f55915a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55915a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$i0 */
    public class i0 extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55917a;

        public i0(final CommentValudateBean val$item) {
            this.f55917a = val$item;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C14125v.m54297l(C15871g.this.f55866a, this.f55917a.getGid() + "", null, null, this.f55917a.getId() + "");
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55919a;

        public j(final CommentValudateBean val$item) {
            this.f55919a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55919a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$j0 */
    public class j0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ u0 f55921a;

        /* renamed from: b */
        public final /* synthetic */ CommentValudateBean f55922b;

        public j0(final u0 val$viewHolder, final CommentValudateBean val$item) {
            this.f55921a = val$viewHolder;
            this.f55922b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.m61180A(this.f55921a);
                C15871g.this.f55871f.mo56576f(this.f55922b, -1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55924a;

        public k(final CommentValudateBean val$item) {
            this.f55924a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.f55871f.mo56571a(this.f55924a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$k0 */
    public class k0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ u0 f55926a;

        /* renamed from: b */
        public final /* synthetic */ CommentValudateBean f55927b;

        public k0(final u0 val$viewHolder, final CommentValudateBean val$item) {
            this.f55926a = val$viewHolder;
            this.f55927b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.m61180A(this.f55926a);
                C15871g.this.f55871f.mo56573c(this.f55927b, 1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55929a;

        /* renamed from: b */
        public final /* synthetic */ u0 f55930b;

        public l(final CommentValudateBean val$item, final u0 val$viewHolder) {
            this.f55929a = val$item;
            this.f55930b = val$viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55929a.getIsread() == 0) {
                this.f55930b.f55982n.setVisibility(8);
            }
            C14125v.m54296k(C15871g.this.f55866a, this.f55929a.getGid() + "", "", this.f55929a.getGname());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$l0 */
    public class l0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ u0 f55932a;

        /* renamed from: b */
        public final /* synthetic */ CommentValudateBean f55933b;

        public l0(final u0 val$viewHolder, final CommentValudateBean val$item) {
            this.f55932a = val$viewHolder;
            this.f55933b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.m61180A(this.f55932a);
                C15871g.this.f55871f.mo56573c(this.f55933b, 1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55935a;

        public m(final CommentValudateBean val$item) {
            this.f55935a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14125v.m54296k(C15871g.this.f55866a, this.f55935a.getGid() + "", "", this.f55935a.getGname());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.g$m0 */
    public class m0 implements SwipeLeftDeleteItem.InterfaceC12066b {
        public m0() {
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: a */
        public void mo729a(SwipeLeftDeleteItem layout) {
            C15871g.this.f55872g.add(layout);
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: b */
        public void mo730b(SwipeLeftDeleteItem layout) {
            Iterator it = C15871g.this.f55872g.iterator();
            while (it.hasNext()) {
                ((SwipeLeftDeleteItem) ((View) it.next())).m46525g(true);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: c */
        public void mo731c(SwipeLeftDeleteItem layout) {
            C15871g.this.f55872g.remove(layout);
        }

        @Override // com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem.InterfaceC12066b
        /* renamed from: d */
        public void mo732d(SwipeLeftDeleteItem layout) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55938a;

        public n(final CommentValudateBean val$item) {
            this.f55938a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55938a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$n0 */
    public class n0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55940a;

        /* renamed from: b */
        public final /* synthetic */ int f55941b;

        public n0(final CommentValudateBean val$item, final int val$stute) {
            this.f55940a = val$item;
            this.f55941b = val$stute;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56572b(this.f55940a, this.f55941b);
                C15871g.this.f55874i = this.f55940a;
                int i11 = this.f55941b;
                if (i11 == 1) {
                    C15871g.this.f55875j = 3;
                } else if (i11 == 2) {
                    C15871g.this.f55875j = 4;
                } else if (i11 == 3) {
                    C15871g.this.f55875j = 1;
                } else if (i11 == 4) {
                    C15871g.this.f55875j = 2;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$o */
    public class o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55943a;

        public o(final CommentValudateBean val$item) {
            this.f55943a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55943a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$o0 */
    public class o0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55945a;

        /* renamed from: b */
        public final /* synthetic */ int f55946b;

        public o0(final CommentValudateBean val$item, final int val$stute) {
            this.f55945a = val$item;
            this.f55946b = val$stute;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56572b(this.f55945a, this.f55946b);
                C15871g.this.f55874i = this.f55945a;
                int i11 = this.f55946b;
                if (i11 == 1) {
                    C15871g.this.f55875j = 3;
                } else if (i11 == 2) {
                    C15871g.this.f55875j = 4;
                } else if (i11 == 3) {
                    C15871g.this.f55875j = 1;
                } else if (i11 == 4) {
                    C15871g.this.f55875j = 2;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$p */
    public class p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55948a;

        /* renamed from: b */
        public final /* synthetic */ u0 f55949b;

        public p(final CommentValudateBean val$item, final u0 val$viewHolder) {
            this.f55948a = val$item;
            this.f55949b = val$viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55948a.getIsread() == 0) {
                this.f55949b.f55982n.setVisibility(8);
            }
            C14125v.m54296k(C15871g.this.f55866a, this.f55948a.getGid() + "", "", this.f55948a.getGname());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$p0 */
    public class p0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55951a;

        public p0(final CommentValudateBean val$item) {
            this.f55951a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55951a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$q */
    public class q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55953a;

        public q(final CommentValudateBean val$item) {
            this.f55953a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55953a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$q0 */
    public class q0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55955a;

        public q0(final CommentValudateBean val$item) {
            this.f55955a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55955a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$r */
    public class r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55957a;

        public r(final CommentValudateBean val$item) {
            this.f55957a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55957a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$r0 */
    public class r0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55959a;

        public r0(final CommentValudateBean val$item) {
            this.f55959a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55959a.getStatus() != 0 && this.f55959a.getStatus() != -1 && this.f55959a.getStatus() != -2 && C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56578h(this.f55959a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$s */
    public class s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55961a;

        public s(final CommentValudateBean val$item) {
            this.f55961a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15871g.this.m61228w(this.f55961a.getSender());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$s0 */
    public class s0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55963a;

        public s0(final CommentValudateBean val$item) {
            this.f55963a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f55963a.getStatus() != 0 && this.f55963a.getStatus() != -1 && this.f55963a.getStatus() != -2 && C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56578h(this.f55963a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$t */
    public class t implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55965a;

        public t(final CommentValudateBean val$item) {
            this.f55965a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56574d(this.f55965a.getSender(), null);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.g$t0 */
    public interface t0 {
        /* renamed from: a */
        void mo56571a(CommentValudateBean item);

        /* renamed from: b */
        void mo56572b(CommentValudateBean item, int state);

        /* renamed from: c */
        void mo56573c(CommentValudateBean commentValudateBean, int agree);

        /* renamed from: d */
        void mo56574d(int uid, CommentValudateBean validMsg);

        /* renamed from: e */
        void mo56575e(CommentValudateBean item);

        /* renamed from: f */
        void mo56576f(CommentValudateBean commentValudateBean, int refule);

        /* renamed from: g */
        void mo56577g(CommentValudateBean item);

        /* renamed from: h */
        void mo56578h(CommentValudateBean item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$u */
    public class u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55967a;

        public u(final CommentValudateBean val$item) {
            this.f55967a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56575e(this.f55967a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.g$u0 */
    public class u0 {

        /* renamed from: a */
        public final TextView f55969a;

        /* renamed from: b */
        public final TextView f55970b;

        /* renamed from: c */
        public final RelativeLayout f55971c;

        /* renamed from: d */
        public TextView f55972d;

        /* renamed from: e */
        public TextView f55973e;

        /* renamed from: f */
        public StatisUserDataView f55974f;

        /* renamed from: g */
        public TextView f55975g;

        /* renamed from: h */
        public TextView f55976h;

        /* renamed from: i */
        public TextView f55977i;

        /* renamed from: j */
        public TextView f55978j;

        /* renamed from: k */
        public TextView f55979k;

        /* renamed from: l */
        public TextView f55980l;

        /* renamed from: m */
        public ConversationAvatar2 f55981m;

        /* renamed from: n */
        public ImageView f55982n;

        /* renamed from: o */
        public RelativeLayout f55983o;

        /* renamed from: p */
        public RelativeLayout f55984p;

        /* renamed from: q */
        public LinearLayout f55985q;

        /* renamed from: r */
        public TextView f55986r;

        /* renamed from: s */
        public RelativeLayout f55987s;

        /* renamed from: t */
        public ConversationAvatar2 f55988t;

        public u0(View convertView) {
            this.f55981m = (ConversationAvatar2) convertView.findViewById(C8207R.id.ivAvatar);
            this.f55973e = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            this.f55974f = (StatisUserDataView) convertView.findViewById(C8207R.id.statisDataView);
            this.f55975g = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            this.f55976h = (TextView) convertView.findViewById(C8207R.id.tvRequestTime);
            this.f55977i = (TextView) convertView.findViewById(C8207R.id.tvRequest);
            this.f55978j = (TextView) convertView.findViewById(C8207R.id.tvCateList);
            this.f55979k = (TextView) convertView.findViewById(C8207R.id.tvRequestContent);
            this.f55980l = (TextView) convertView.findViewById(C8207R.id.button);
            this.f55972d = (TextView) convertView.findViewById(C8207R.id.button2);
            this.f55985q = (LinearLayout) convertView.findViewById(C8207R.id.linearl_attention);
            this.f55969a = (TextView) convertView.findViewById(C8207R.id.tvAdmin);
            this.f55970b = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f55982n = (ImageView) convertView.findViewById(C8207R.id.tvCircleRead);
            this.f55983o = (RelativeLayout) convertView.findViewById(C8207R.id.rlUserLeft);
            this.f55984p = (RelativeLayout) convertView.findViewById(C8207R.id.rlUserInfo);
            this.f55971c = (RelativeLayout) convertView.findViewById(C8207R.id.rlContainer);
            this.f55986r = (TextView) convertView.findViewById(C8207R.id.btnAttachment);
            this.f55987s = (RelativeLayout) convertView.findViewById(C8207R.id.rlImgRoom);
            this.f55988t = (ConversationAvatar2) convertView.findViewById(C8207R.id.ivAttachmentUserAvatar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$v */
    public class v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55990a;

        public v(final CommentValudateBean val$item) {
            this.f55990a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56574d(this.f55990a.getSender(), this.f55990a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$w */
    public class w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55992a;

        public w(final CommentValudateBean val$item) {
            this.f55992a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56574d(this.f55992a.getSender(), null);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$x */
    public class x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55994a;

        public x(final CommentValudateBean val$item) {
            this.f55994a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56574d(this.f55994a.getSender(), null);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$y */
    public class y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55996a;

        public y(final CommentValudateBean val$item) {
            this.f55996a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15871g.this.f55871f != null) {
                C15871g.this.f55871f.mo56575e(this.f55996a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.g$z */
    public class z extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ CommentValudateBean f55998a;

        public z(final CommentValudateBean val$item) {
            this.f55998a = val$item;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C14125v.m54297l(C15871g.this.f55866a, this.f55998a.getGid() + "", null, null, this.f55998a.getId() + "");
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
            ds2.setUnderlineText(false);
        }
    }

    public C15871g() {
        this.f55867b = new ArrayList<>();
        this.f55868c = new ArrayList<>();
        this.f55869d = new ArrayList();
        this.f55870e = new ArrayList();
        this.f55872g = new ArrayList();
        this.f55873h = C25727R.drawable.default_content_center;
        this.f55875j = 0;
        this.f55878m = 0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: l */
    public final UserFlower m61217l(String puid) {
        for (int i11 = 0; i11 < this.f55869d.size(); i11++) {
            if (C26117w.m106852d(this.f55869d.get(i11).getPuid(), puid)) {
                return this.f55869d.get(i11);
            }
        }
        return null;
    }

    /* renamed from: u */
    public final void m61226u(u0 viewHolder) {
        try {
            ((ViewGroup.MarginLayoutParams) viewHolder.f55973e.getLayoutParams()).topMargin = 0;
        } catch (Exception unused) {
        }
        try {
            ((ViewGroup.MarginLayoutParams) viewHolder.f55980l.getLayoutParams()).topMargin = 0;
        } catch (Exception unused2) {
        }
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f55986r.getLayoutParams();
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.rightMargin = 0;
        } catch (Exception unused3) {
        }
    }

    /* renamed from: C */
    public void m61182C(int from) {
        this.f55878m = from;
    }

    /* renamed from: F */
    public void m61185F(final CommentValudateBean item, String allText, final u0 viewHolder) {
        if (allText != null) {
            SpannableString spannableString = new SpannableString(allText);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, item.getSendername().length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF333333")), item.getSendername().length(), allText.length(), 33);
            viewHolder.f55977i.setVisibility(0);
            viewHolder.f55977i.setText(spannableString);
            viewHolder.f55977i.setOnClickListener(new i(item));
        }
    }

    /* renamed from: I */
    public final void m61188I(CommentValudateBean item, u0 viewHolder) {
        UserFlower userFlowerM61217l = m61217l(item.getSender() + "");
        if (userFlowerM61217l != null) {
            viewHolder.f55974f.m83334k(userFlowerM61217l.getCount(), m61212g0(item));
            viewHolder.f55974f.setVisibility(0);
        }
        viewHolder.f55974f.setVisibility(8);
    }

    /* renamed from: J */
    public void m61189J(t0 validateMessageListener) {
        this.f55871f = validateMessageListener;
    }

    /* renamed from: c0 */
    public final void m61208c0(u0 viewHolder, int stute) {
        if (stute == 0) {
            viewHolder.f55986r.setVisibility(8);
            return;
        }
        if (stute == 1) {
            viewHolder.f55986r.setVisibility(0);
            viewHolder.f55986r.setText(C8207R.string.pcenter_contents_addFocus);
            viewHolder.f55986r.setBackgroundResource(C8207R.drawable.blue_btn_border_5);
            viewHolder.f55986r.setTextColor(Color.parseColor("#FF0099FF"));
            m61230y(viewHolder, true);
            return;
        }
        if (stute == 2) {
            viewHolder.f55986r.setVisibility(0);
            viewHolder.f55986r.setText(C8207R.string.pcenter_contents_RemoveFocus);
            viewHolder.f55986r.setBackgroundResource(C8207R.drawable.gray_btn_border_5_validate);
            viewHolder.f55986r.setTextColor(Color.parseColor("#FF999999"));
            m61230y(viewHolder, false);
            return;
        }
        if (stute == 3) {
            viewHolder.f55986r.setVisibility(0);
            viewHolder.f55986r.setText(C8207R.string.pcenter_contents_focus_each);
            viewHolder.f55986r.setBackgroundResource(C8207R.drawable.gray_btn_border_5_validate);
            viewHolder.f55986r.setTextColor(Color.parseColor("#FF999999"));
            m61230y(viewHolder, false);
            return;
        }
        if (stute != 4) {
            viewHolder.f55986r.setVisibility(8);
            return;
        }
        viewHolder.f55986r.setVisibility(0);
        viewHolder.f55986r.setText(C8207R.string.pcenter_contents_addFocus);
        viewHolder.f55986r.setBackgroundResource(C8207R.drawable.blue_btn_border_5);
        viewHolder.f55986r.setTextColor(Color.parseColor("#FF0099FF"));
        m61230y(viewHolder, true);
    }

    /* renamed from: g0 */
    public final Account m61212g0(CommentValudateBean item) {
        if (item == null) {
            return null;
        }
        Account account = new Account();
        if (item.getMsgtype() == 0) {
            account.setPuid(item.getSender() + "");
            account.setName(item.getSendername());
            return account;
        }
        if (item.getMsgtype() == 2) {
            account.setPuid(item.getSender() + "");
            account.setName(item.getSendername());
            return account;
        }
        if (item.getMsgtype() == 3) {
            account.setPuid(item.getSender() + "");
            account.setName(item.getSendername());
            return account;
        }
        if (item.getCataid() == 1) {
            account.setPuid(item.getSender() + "");
            account.setName(item.getSendername());
            return account;
        }
        if (item.getMsgtype() == 1) {
            account.setPuid(item.getSender() + "");
            account.setName(item.getSendername());
            return account;
        }
        if (item.getCataid() == 4) {
            account.setPuid(item.getSender() + "");
            account.setName(item.getSendername());
        }
        return account;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<CommentValudateBean> arrayList = this.f55867b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f55867b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        u0 u0Var;
        if (convertView == null) {
            convertView = View.inflate(this.f55866a, C8207R.layout.item_commentvalidatemsg, null);
            u0Var = new u0(convertView);
            convertView.setTag(u0Var);
        } else {
            u0Var = (u0) convertView.getTag();
        }
        if (u0Var == null) {
            return convertView;
        }
        m61229x(convertView);
        CommentValudateBean commentValudateBean = this.f55867b.get(position);
        m61226u(u0Var);
        m61222q(commentValudateBean);
        m61224s(u0Var);
        m61223r(u0Var, commentValudateBean);
        int cataid = commentValudateBean.getCataid();
        if (cataid == 2) {
            m61221p(commentValudateBean, u0Var);
        } else if (cataid == 1) {
            m61220o(commentValudateBean, u0Var);
        } else if (cataid == 3) {
            m61219n(commentValudateBean, u0Var);
        } else if (cataid == 4) {
            m61227v(commentValudateBean, u0Var);
        } else if (cataid == 5) {
            m61218m(commentValudateBean, u0Var);
        } else if (cataid == 6) {
            m61225t(commentValudateBean, u0Var);
        }
        u0Var.f55975g.setText("");
        return convertView;
    }

    /* renamed from: h */
    public void m61213h() {
        if (this.f55874i == null) {
            return;
        }
        for (AttactionItem attactionItem : this.f55870e) {
            if (attactionItem.getPuid().equals(this.f55874i.getSender() + "")) {
                attactionItem.setState(this.f55875j);
                this.f55874i.setIsread(1);
                return;
            }
        }
        this.f55875j = 0;
        this.f55874i = null;
    }

    /* renamed from: i */
    public void m61214i(AttactionItem item, int state) {
        for (AttactionItem attactionItem : this.f55870e) {
            if (attactionItem.getPuid().equals(item.getPuid())) {
                attactionItem.setState(state);
                return;
            }
        }
    }

    /* renamed from: k */
    public final int m61216k(String puid) {
        if (this.f55870e.isEmpty()) {
            return C24207u.m98746M(this.f55866a).m98820h0(puid) == 0 ? 1 : 2;
        }
        for (AttactionItem attactionItem : this.f55870e) {
            if (attactionItem.getPuid().equals(puid)) {
                return attactionItem.getState();
            }
        }
        return 0;
    }

    /* renamed from: r */
    public final void m61223r(u0 viewHolder, final CommentValudateBean item) {
        if (this.f55871f != null) {
            viewHolder.f55970b.setOnClickListener(new k(item));
        }
    }

    /* renamed from: w */
    public final void m61228w(int uId) {
        Intent intentM101054a = C24702w.m101054a(this.f55866a, uId + "");
        intentM101054a.putExtra("puid", uId + "");
        if (!Activity.class.isInstance(this.f55866a)) {
            intentM101054a.addFlags(268435456);
        }
        this.f55866a.startActivity(intentM101054a);
    }

    /* renamed from: x */
    public final void m61229x(View convertView) {
        if (convertView instanceof SwipeLeftDeleteItem) {
            ((SwipeLeftDeleteItem) convertView).setOnSwipeListener(new m0());
        }
    }

    /* renamed from: A */
    public final void m61180A(u0 viewHolder) {
        viewHolder.f55972d.setClickable(false);
        viewHolder.f55980l.setClickable(false);
    }

    /* renamed from: B */
    public final void m61181B(CommentValudateBean item, u0 viewHolder, String requestName) {
        String gname = item.getGname();
        if (C26117w.m106867s(gname)) {
            return;
        }
        viewHolder.f55977i.setVisibility(0);
        String str = requestName + Constants.COLON_SEPARATOR;
        String str2 = str + gname;
        SpannableString spannableString = new SpannableString(str2);
        if (item.getStatus() == 1) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), str.length(), str2.length(), 33);
        } else {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF333333")), str.length(), str2.length(), 33);
        }
        viewHolder.f55977i.setText(spannableString);
        viewHolder.f55977i.setOnClickListener(new u(item));
    }

    /* renamed from: D */
    public void m61183D(final CommentValudateBean item, final u0 viewHolder) {
        SpannableString spannableString;
        viewHolder.f55977i.setVisibility(0);
        String str = this.f55866a.getString(C8207R.string.validate_listview_Applyfor) + item.getGname();
        int length = this.f55866a.getString(C8207R.string.validate_listview_Applyfor).length();
        String name = item.getName();
        if (!TextUtils.isEmpty(name)) {
            spannableString = new SpannableString(str + name);
        } else {
            spannableString = new SpannableString(str);
        }
        spannableString.setSpan(new z(item), length, item.getGname().length() + length, 34);
        if (!TextUtils.isEmpty(name)) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), str.length(), (str + name).length(), 33);
            viewHolder.f55977i.setOnClickListener(new a0(item, viewHolder));
        }
        viewHolder.f55977i.setText(spannableString);
        viewHolder.f55977i.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: E */
    public void m61184E(final CommentValudateBean item, final u0 viewHolder, String requestName) {
        String name = item.getName();
        if (!TextUtils.isEmpty(name)) {
            String str = requestName + name;
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), requestName.length(), str.length(), 33);
            viewHolder.f55977i.setVisibility(0);
            viewHolder.f55977i.setText(spannableString);
            viewHolder.f55977i.setOnClickListener(new b0(item, viewHolder));
        }
    }

    /* renamed from: G */
    public final void m61186G(u0 viewHolder) {
        ((ViewGroup.MarginLayoutParams) viewHolder.f55980l.getLayoutParams()).topMargin = (int) C6514d.m23592a(this.f55866a, -4.0f);
    }

    /* renamed from: H */
    public final void m61187H(u0 viewHolder, boolean isAction) {
        float f11;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f55973e.getLayoutParams();
        Context context = this.f55866a;
        if (isAction) {
            f11 = -1.0f;
        } else {
            f11 = -4.0f;
        }
        marginLayoutParams.topMargin = (int) C6514d.m23592a(context, f11);
    }

    /* renamed from: K */
    public final void m61190K(u0 viewHolder) {
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
        m61186G(viewHolder);
        viewHolder.f55980l.setText(this.f55866a.getString(C8207R.string.validate_listview_Accepted));
        viewHolder.f55980l.setTextColor(Color.parseColor("#FF999999"));
        viewHolder.f55980l.setBackgroundColor(this.f55866a.getResources().getColor(R.color.transparent));
        viewHolder.f55980l.setVisibility(0);
    }

    /* renamed from: L */
    public final void m61191L(u0 viewHolder) {
        viewHolder.f55980l.setText(this.f55866a.getString(C8207R.string.validate_listview_Dissmissed));
        viewHolder.f55978j.setVisibility(8);
        m61186G(viewHolder);
        m61187H(viewHolder, false);
        viewHolder.f55980l.setTextColor(Color.parseColor("#FF999999"));
        viewHolder.f55980l.setBackgroundColor(this.f55866a.getResources().getColor(R.color.transparent));
        viewHolder.f55980l.setVisibility(0);
        viewHolder.f55972d.setVisibility(8);
    }

    /* renamed from: M */
    public final void m61192M(u0 viewHolder) {
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setText(this.f55866a.getString(C8207R.string.validate_listview_Refuseed));
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
        m61186G(viewHolder);
        viewHolder.f55980l.setTextColor(Color.parseColor("#FF999999"));
        viewHolder.f55980l.setBackgroundColor(this.f55866a.getResources().getColor(R.color.transparent));
        viewHolder.f55980l.setVisibility(0);
    }

    /* renamed from: N */
    public final void m61193N(final CommentValudateBean item, final u0 viewHolder) {
        m61231z(viewHolder);
        viewHolder.f55980l.setVisibility(0);
        viewHolder.f55980l.setText(this.f55866a.getString(C8207R.string.validate_listview_Refuse));
        viewHolder.f55980l.setTextColor(Color.parseColor("#FF999999"));
        viewHolder.f55980l.setBackgroundResource(C8207R.drawable.bg_btn_common_border_white_with3dp);
        viewHolder.f55980l.setOnClickListener(new j0(viewHolder, item));
        viewHolder.f55972d.setVisibility(0);
        viewHolder.f55972d.setText(this.f55866a.getString(C8207R.string.validate_listview_Accept));
        viewHolder.f55972d.setTextColor(Color.parseColor("#FF0099FF"));
        viewHolder.f55972d.setBackgroundResource(C8207R.drawable.bg_btn_common_border_white_with3dp);
        viewHolder.f55972d.setOnClickListener(new k0(viewHolder, item));
        viewHolder.f55985q.setOnClickListener(new l0(viewHolder, item));
    }

    /* renamed from: O */
    public final void m61194O(final u0 viewHolder, final int stute, final CommentValudateBean item) {
        viewHolder.f55986r.setOnClickListener(new n0(item, stute));
        viewHolder.f55985q.setOnClickListener(new o0(item, stute));
    }

    /* renamed from: P */
    public final void m61195P(final CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55973e.setOnClickListener(new s0(item));
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setVisibility(8);
        viewHolder.f55977i.setVisibility(8);
        viewHolder.f55976h.setText(C26119y.m106920f(item.getDisposetime()));
        viewHolder.f55979k.setVisibility(0);
        viewHolder.f55979k.setText(item.getMsg());
        viewHolder.f55981m.setOnClickListener(new a(item));
    }

    /* renamed from: Q */
    public final void m61196Q(final CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55975g.setText(C26119y.m106920f(item.getSendtime()));
        viewHolder.f55976h.setVisibility(8);
        viewHolder.f55977i.setVisibility(0);
        String string = this.f55866a.getString(C8207R.string.validate_course_content);
        viewHolder.f55973e.setText(item.getSendername());
        if (!C26117w.m106867s(item.getMsg())) {
            viewHolder.f55979k.setText(this.f55866a.getString(C8207R.string.validate_listview_CourseRequestInfo) + item.getMsg());
            viewHolder.f55979k.setVisibility(0);
        }
        viewHolder.f55981m.setOnClickListener(new d(item));
        String str = string + ": " + item.getGname();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, string.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF333333")), item.getGname().length(), str.length(), 33);
        viewHolder.f55977i.setVisibility(0);
        viewHolder.f55977i.setText(spannableString);
        viewHolder.f55977i.setOnClickListener(new e(item));
    }

    /* renamed from: R */
    public final void m61197R(final CommentValudateBean item, u0 viewHolder) {
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getSenderlogo());
            viewHolder.f55981m.setOnClickListener(new b(item));
        } else if (item.getLogos() != null && !item.getLogos().isEmpty()) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getLogos().get(0));
            viewHolder.f55981m.setOnClickListener(new c(item));
        }
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setVisibility(8);
        viewHolder.f55977i.setVisibility(8);
        viewHolder.f55976h.setText(C26119y.m106920f(item.getDisposetime()));
        viewHolder.f55979k.setVisibility(0);
        viewHolder.f55979k.setText(item.getMsg());
        m61188I(item, viewHolder);
    }

    /* renamed from: S */
    public final void m61198S(final CommentValudateBean item, u0 viewHolder) {
        m61180A(viewHolder);
        viewHolder.f55981m.setVisibility(0);
        if (item.getMsg() == null) {
            item.setMsg("");
        }
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(item.getSenderlogo());
            viewHolder.f55981m.setImage(arrayList);
        } else if (item.getLogos() != null) {
            viewHolder.f55981m.setImage(item.getLogos());
        }
        viewHolder.f55978j.setVisibility(0);
        viewHolder.f55978j.setText(item.getCataname());
        viewHolder.f55978j.setBackgroundResource(C8207R.drawable.bg_validate_course);
        viewHolder.f55973e.setText(item.getName());
        viewHolder.f55973e.setOnClickListener(new q0(item));
        viewHolder.f55974f.setVisibility(8);
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55971c.setOnClickListener(new r0(item));
        if (item.getIsread() == 0) {
            viewHolder.f55982n.setVisibility(0);
        } else {
            viewHolder.f55982n.setVisibility(8);
        }
    }

    /* renamed from: T */
    public final void m61199T(final CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55981m.setVisibility(0);
        viewHolder.f55978j.setVisibility(0);
        viewHolder.f55978j.setText(item.getCataname());
        viewHolder.f55978j.setBackgroundResource(C8207R.drawable.bg_validate_firend);
        viewHolder.f55977i.setVisibility(8);
        m61180A(viewHolder);
        if (item.getMsg() == null) {
            item.setMsg("");
        }
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            viewHolder.f55981m.setImage(item.getSenderlogo());
        } else if (item.getLogos() != null && !item.getLogos().isEmpty()) {
            viewHolder.f55981m.setImage(item.getLogos().get(0));
        }
        viewHolder.f55981m.setOnClickListener(new f(item));
        if (C26117w.m106867s(item.getSendername())) {
            item.setSendername("未知");
        }
        viewHolder.f55973e.setText(item.getSendername());
        viewHolder.f55973e.setOnClickListener(new g(item));
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55976h.setText(C26119y.m106920f(item.getSendtime()));
        viewHolder.f55979k.setText(this.f55866a.getString(C8207R.string.validate_listview_RequestInfo) + item.getMsg());
        viewHolder.f55969a.setVisibility(8);
        if (item.getIsread() == 0) {
            viewHolder.f55982n.setVisibility(0);
        } else {
            viewHolder.f55982n.setVisibility(8);
        }
    }

    /* renamed from: U */
    public final void m61200U(final CommentValudateBean item, u0 viewHolder, boolean showLightName) {
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getSenderlogo());
            viewHolder.f55981m.setOnClickListener(new f0(item));
        } else if (item.getLogos() != null && !item.getLogos().isEmpty()) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getLogos().get(0));
            viewHolder.f55981m.setOnClickListener(new h0(item));
        }
        viewHolder.f55977i.setVisibility(0);
        String str = this.f55866a.getString(C8207R.string.validate_listview_Applyfor) + item.getGname();
        if (showLightName) {
            int length = this.f55866a.getString(C8207R.string.validate_listview_Applyfor).length();
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new i0(item), length, item.getGname().length() + length, 34);
            viewHolder.f55977i.setText(spannableString);
            viewHolder.f55977i.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            viewHolder.f55977i.setText(str);
        }
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55976h.setText(C26119y.m106920f(item.getSendtime()));
        viewHolder.f55979k.setVisibility(0);
        viewHolder.f55979k.setText(this.f55866a.getString(C8207R.string.validate_listview_RequestInfo) + item.getMsg());
    }

    /* renamed from: V */
    public final void m61201V(final CommentValudateBean item, u0 viewHolder, boolean showLightName) {
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getSenderlogo());
            viewHolder.f55981m.setOnClickListener(new c0(item));
        } else if (item.getLogos() != null && !item.getLogos().isEmpty()) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getLogos().get(0));
            viewHolder.f55981m.setOnClickListener(new d0(item));
        }
        viewHolder.f55977i.setVisibility(0);
        String str = this.f55866a.getString(C8207R.string.validate_listview_Applyfor) + item.getGname();
        if (showLightName) {
            int length = this.f55866a.getString(C8207R.string.validate_listview_Applyfor).length();
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new e0(item), length, item.getGname().length() + length, 34);
            viewHolder.f55977i.setText(spannableString);
            viewHolder.f55977i.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            viewHolder.f55977i.setText(str);
        }
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55976h.setText(C26119y.m106920f(item.getSendtime()));
        viewHolder.f55979k.setVisibility(0);
        viewHolder.f55979k.setText(this.f55866a.getString(C8207R.string.validate_listview_RequestInfo) + item.getMsg());
    }

    /* renamed from: W */
    public final void m61202W(final CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setVisibility(8);
        viewHolder.f55977i.setVisibility(8);
        viewHolder.f55976h.setText(C26119y.m106920f(item.getDisposetime()));
        viewHolder.f55979k.setVisibility(0);
        viewHolder.f55979k.setText(item.getMsg());
        viewHolder.f55979k.setOnClickListener(new l(item, viewHolder));
        viewHolder.f55973e.setOnClickListener(null);
        viewHolder.f55981m.setOnClickListener(new m(item));
    }

    /* renamed from: X */
    public final void m61203X(final CommentValudateBean item, u0 viewHolder) {
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getSenderlogo());
            viewHolder.f55981m.setOnClickListener(new n(item));
        } else if (item.getLogos() != null && !item.getLogos().isEmpty()) {
            viewHolder.f55981m.setVisibility(0);
            viewHolder.f55981m.setImage(item.getLogos().get(0));
            viewHolder.f55981m.setOnClickListener(new o(item));
        }
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setVisibility(8);
        viewHolder.f55977i.setVisibility(8);
        viewHolder.f55976h.setText(C26119y.m106920f(item.getDisposetime()));
        viewHolder.f55979k.setVisibility(0);
        viewHolder.f55979k.setText(item.getMsg());
        viewHolder.f55979k.setOnClickListener(new p(item, viewHolder));
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
        viewHolder.f55973e.setOnClickListener(new q(item));
        m61188I(item, viewHolder);
    }

    /* renamed from: Y */
    public final void m61204Y(final CommentValudateBean item, u0 viewHolder) {
        String str;
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55976h.setText(C26119y.m106920f(item.getSendtime()));
        viewHolder.f55977i.setVisibility(8);
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55973e.setText(item.getSendername());
        viewHolder.f55973e.setOnClickListener(new r(item));
        viewHolder.f55981m.setOnClickListener(new s(item));
        C6784m.m24779o(viewHolder.f55978j, false);
        m61187H(viewHolder, false);
        viewHolder.f55977i.setText(this.f55866a.getString(C8207R.string.validate_group_content));
        viewHolder.f55977i.setVisibility(0);
        String string = this.f55866a.getString(C8207R.string.validate_listview_CourseRequestInfo);
        if (!C26117w.m106865q(item.getMsg()) && !item.getMsg().equals("null")) {
            str = string + item.getMsg();
        } else {
            str = string + this.f55866a.getString(C8207R.string.validate_listview_Null);
        }
        viewHolder.f55979k.setText(str);
        viewHolder.f55979k.setVisibility(0);
    }

    /* renamed from: Z */
    public final void m61205Z(final CommentValudateBean item, u0 viewHolder) {
        m61180A(viewHolder);
        viewHolder.f55981m.setVisibility(0);
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(item.getSenderlogo());
            viewHolder.f55981m.setImage(arrayList);
        } else if (item.getLogos() != null) {
            viewHolder.f55981m.setImage(item.getLogos());
        }
        if (item.getMsg() == null) {
            item.setMsg("");
        }
        viewHolder.f55978j.setVisibility(0);
        viewHolder.f55978j.setText(item.getCataname());
        viewHolder.f55978j.setBackgroundResource(C8207R.drawable.bg_validate_group);
        if (C26117w.m106867s(item.getName())) {
            item.setName("未知");
        }
        viewHolder.f55973e.setText(item.getName());
        viewHolder.f55973e.setOnClickListener(new j(item));
        viewHolder.f55974f.setVisibility(8);
        viewHolder.f55969a.setVisibility(8);
        if (item.getIsread() == 0) {
            viewHolder.f55982n.setVisibility(0);
        } else {
            viewHolder.f55982n.setVisibility(8);
        }
    }

    /* renamed from: a0 */
    public final void m61206a0(final CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55976h.setText(C26119y.m106920f(item.getSendtime()));
        viewHolder.f55977i.setVisibility(8);
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55981m.setOnClickListener(new h());
        String string = this.f55866a.getString(C8207R.string.validate_group_wfwmang);
        viewHolder.f55977i.setVisibility(0);
        m61185F(item, string + item.getSendername() + "邀请你加入" + item.getName(), viewHolder);
        viewHolder.f55979k.setVisibility(8);
    }

    /* renamed from: b0 */
    public final void m61207b0(final CommentValudateBean item, u0 viewHolder) {
        m61180A(viewHolder);
        viewHolder.f55981m.setVisibility(0);
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(item.getSenderlogo());
            viewHolder.f55981m.setImage(arrayList);
        } else if (item.getLogos() != null) {
            viewHolder.f55981m.setImage(item.getLogos());
        }
        if (item.getMsg() == null) {
            item.setMsg("");
        }
        viewHolder.f55978j.setVisibility(0);
        viewHolder.f55978j.setText(item.getCataname());
        viewHolder.f55978j.setBackgroundResource(C8207R.drawable.bg_validate_microservice);
        if (C26117w.m106867s(item.getName())) {
            item.setName("未知");
        }
        viewHolder.f55973e.setText(this.f55866a.getString(C8207R.string.validatemsg_microservice));
        viewHolder.f55974f.setVisibility(8);
        viewHolder.f55969a.setVisibility(8);
        if (item.getIsread() == 0) {
            viewHolder.f55982n.setVisibility(0);
        } else {
            viewHolder.f55982n.setVisibility(8);
        }
    }

    /* renamed from: d0 */
    public final void m61209d0(final CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55978j.setVisibility(0);
        viewHolder.f55978j.setText(item.getCataname());
        viewHolder.f55978j.setBackgroundResource(C8207R.drawable.bg_validate_wechat);
        m61180A(viewHolder);
        if (item.getMsg() == null) {
            item.setMsg("");
        }
        viewHolder.f55981m.setImageResource(this.f55873h);
        viewHolder.f55981m.setVisibility(0);
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(item.getSenderlogo());
            viewHolder.f55981m.setImage(arrayList);
        } else if (item.getLogos() != null) {
            viewHolder.f55981m.setImage(item.getLogos());
        }
        viewHolder.f55981m.setOnClickListener(new w(item));
        if (C26117w.m106867s(item.getSendername())) {
            item.setSendername("未知");
        }
        viewHolder.f55973e.setText(item.getSendername());
        viewHolder.f55973e.setOnClickListener(new x(item));
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55976h.setText(C26119y.m106920f(item.getSendtime()));
        if (C26117w.m106867s(item.getGname())) {
            viewHolder.f55979k.setVisibility(8);
        } else {
            viewHolder.f55979k.setVisibility(0);
            viewHolder.f55979k.setText(item.getGname());
            viewHolder.f55979k.setTextColor(Color.parseColor(WheelView.f45509w));
            viewHolder.f55979k.setOnClickListener(new y(item));
        }
        viewHolder.f55969a.setVisibility(8);
        if (item.getIsread() == 0) {
            viewHolder.f55982n.setVisibility(0);
        } else {
            viewHolder.f55982n.setVisibility(8);
        }
        viewHolder.f55979k.setVisibility(8);
    }

    /* renamed from: e0 */
    public final void m61210e0(CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55977i.setVisibility(0);
        viewHolder.f55977i.setText(this.f55866a.getString(C8207R.string.validate_wechat_content_apply));
        viewHolder.f55979k.setText(item.getMsg());
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setVisibility(8);
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
    }

    /* renamed from: f0 */
    public final void m61211f0(CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55977i.setVisibility(0);
        viewHolder.f55977i.setText(this.f55866a.getString(C8207R.string.validate_wechat_content));
        viewHolder.f55979k.setText(item.getMsg());
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setVisibility(8);
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, false);
    }

    /* renamed from: m */
    public final void m61218m(final CommentValudateBean item, u0 viewHolder) {
        viewHolder.f55981m.setVisibility(4);
        viewHolder.f55988t.setVisibility(0);
        viewHolder.f55978j.setVisibility(0);
        viewHolder.f55978j.setText(item.getCataname());
        viewHolder.f55978j.setBackgroundResource(C8207R.drawable.bg_validate_firend);
        viewHolder.f55977i.setVisibility(8);
        viewHolder.f55985q.setVisibility(0);
        m61180A(viewHolder);
        if (item.getMsg() == null) {
            item.setMsg("");
        }
        if (!TextUtils.isEmpty(item.getSenderlogo())) {
            viewHolder.f55988t.setImage(item.getSenderlogo());
        } else if (item.getLogos() != null && !item.getLogos().isEmpty()) {
            viewHolder.f55988t.setImage(item.getLogos().get(0));
        }
        viewHolder.f55988t.setOnClickListener(new v(item));
        if (C26117w.m106867s(item.getSendername())) {
            item.setSendername("未知");
        }
        viewHolder.f55973e.setText(this.f55879n.m98813Z(item.getSender() + "", item.getSendername()));
        viewHolder.f55973e.setOnClickListener(new g0(item));
        viewHolder.f55975g.setText(item.getFname());
        viewHolder.f55976h.setText(C26119y.m106920f(item.getSendtime()));
        viewHolder.f55969a.setVisibility(8);
        viewHolder.f55979k.setText(item.getMsg());
        viewHolder.f55972d.setVisibility(8);
        viewHolder.f55980l.setVisibility(8);
        viewHolder.f55978j.setVisibility(8);
        m61187H(viewHolder, true);
        if (item.getIsread() == 0) {
            viewHolder.f55982n.setVisibility(0);
        } else {
            viewHolder.f55982n.setVisibility(8);
        }
        m61188I(item, viewHolder);
        int iM61216k = m61216k(item.getSender() + "");
        m61194O(viewHolder, iM61216k, item);
        m61208c0(viewHolder, iM61216k);
        int width = viewHolder.f55983o.getWidth();
        int width2 = viewHolder.f55984p.getWidth();
        int iM23592a = (int) C6514d.m23592a(this.f55866a, 14.0f);
        if (width + iM23592a > width2) {
            ViewGroup.LayoutParams layoutParams = viewHolder.f55983o.getLayoutParams();
            layoutParams.width = width2 - iM23592a;
            viewHolder.f55983o.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: n */
    public final void m61219n(final CommentValudateBean item, final u0 viewHolder) {
        m61198S(item, viewHolder);
        if (item.getMsgtype() == 2) {
            m61200U(item, viewHolder, false);
            if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
            } else if (item.getStatus() == -1) {
                m61192M(viewHolder);
            } else if (item.getStatus() == 1 || item.getStatus() == 2) {
                viewHolder.f55973e.setText(item.getSendername());
                m61190K(viewHolder);
            } else if (item.getStatus() == -2) {
                m61192M(viewHolder);
            }
            m61188I(item, viewHolder);
            return;
        }
        if (item.getMsgtype() == 1) {
            m61196Q(item, viewHolder);
            if (item.getStatus() == 3) {
                viewHolder.f55981m.setOnClickListener(null);
                m61191L(viewHolder);
            } else if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
            } else if (item.getStatus() == 1) {
                m61190K(viewHolder);
                viewHolder.f55973e.setOnClickListener(new p0(item));
            } else if (item.getStatus() == -1) {
                m61192M(viewHolder);
            }
            m61188I(item, viewHolder);
            return;
        }
        if (item.getMsgtype() == 3) {
            m61197R(item, viewHolder);
        } else if (item.getMsgtype() == 4) {
            m61195P(item, viewHolder);
        }
    }

    /* renamed from: o */
    public final void m61220o(final CommentValudateBean item, final u0 viewHolder) {
        m61199T(item, viewHolder);
        if (item.getMsgtype() == 3) {
            viewHolder.f55979k.setText(item.getMsg());
            viewHolder.f55972d.setVisibility(8);
            viewHolder.f55980l.setVisibility(8);
            viewHolder.f55978j.setVisibility(8);
            m61187H(viewHolder, false);
        } else if (item.getStatus() == 0) {
            m61193N(item, viewHolder);
        } else if (item.getStatus() == 1) {
            m61190K(viewHolder);
        } else if (item.getStatus() == -1) {
            m61192M(viewHolder);
        } else if (item.getStatus() == 4) {
            viewHolder.f55972d.setVisibility(8);
            viewHolder.f55978j.setVisibility(8);
            m61187H(viewHolder, false);
            viewHolder.f55980l.setVisibility(8);
            viewHolder.f55979k.setText(item.getMsg());
        }
        m61188I(item, viewHolder);
    }

    /* renamed from: p */
    public final void m61221p(final CommentValudateBean item, final u0 viewHolder) {
        m61205Z(item, viewHolder);
        if (item.getMsgtype() == 2) {
            m61201V(item, viewHolder, true);
            if (item.getStatus() == 3) {
                viewHolder.f55981m.setOnClickListener(null);
                m61191L(viewHolder);
                m61183D(item, viewHolder);
            } else if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
            } else if (item.getStatus() == -1) {
                m61192M(viewHolder);
            } else if (item.getStatus() == 1 || item.getStatus() == 2) {
                m61190K(viewHolder);
            } else if (item.getStatus() == -2) {
                m61192M(viewHolder);
            }
            m61188I(item, viewHolder);
            return;
        }
        if (item.getMsgtype() == 1) {
            m61204Y(item, viewHolder);
            String string = viewHolder.f55977i.getText().toString();
            if (item.getStatus() == 3) {
                m61191L(viewHolder);
                m61184E(item, viewHolder, string);
            } else if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
                m61184E(item, viewHolder, string);
                m61215j(item, viewHolder);
            } else if (item.getStatus() == 1) {
                m61190K(viewHolder);
                m61184E(item, viewHolder, string);
            } else if (item.getStatus() == -1) {
                m61192M(viewHolder);
                m61184E(item, viewHolder, string);
            }
            m61188I(item, viewHolder);
            return;
        }
        if (item.getMsgtype() == 3) {
            m61203X(item, viewHolder);
        } else if (item.getMsgtype() == 4) {
            m61202W(item, viewHolder);
        }
    }

    /* renamed from: q */
    public final void m61222q(CommentValudateBean item) {
        if (item.getCataid() != 4 && C26117w.m106867s(item.getGname())) {
            item.setGname("");
        }
        if (C26117w.m106867s(item.getName())) {
            item.setName("");
        }
        if (C26117w.m106867s(item.getReceivename())) {
            item.setReceivename("");
        }
        if (C26117w.m106867s(item.getSendername())) {
            item.setSendername("");
        }
    }

    /* renamed from: s */
    public void m61224s(u0 viewHolder) {
        viewHolder.f55981m.setVisibility(8);
        viewHolder.f55973e.setOnClickListener(null);
        viewHolder.f55981m.setOnClickListener(null);
        viewHolder.f55979k.setOnClickListener(null);
        viewHolder.f55972d.setText(this.f55866a.getString(C8207R.string.validate_listview_Accept));
        viewHolder.f55972d.setTextColor(Color.parseColor("#FF999999"));
        viewHolder.f55972d.setBackgroundResource(C8207R.drawable.bg_btn_common_border_white_with3dp);
        viewHolder.f55982n.setVisibility(8);
        viewHolder.f55971c.setOnClickListener(null);
        viewHolder.f55986r.setVisibility(8);
        viewHolder.f55988t.setVisibility(8);
        viewHolder.f55985q.setVisibility(8);
        viewHolder.f55979k.setTextColor(Color.parseColor("#FF333333"));
        viewHolder.f55979k.setVisibility(0);
        viewHolder.f55976h.setVisibility(0);
    }

    /* renamed from: t */
    public final void m61225t(final CommentValudateBean item, final u0 viewHolder) {
        m61207b0(item, viewHolder);
        if (item.getMsgtype() == 2) {
            m61201V(item, viewHolder, true);
            if (item.getStatus() == 3) {
                viewHolder.f55981m.setOnClickListener(null);
                m61191L(viewHolder);
                return;
            }
            if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
                return;
            }
            if (item.getStatus() == -1) {
                m61192M(viewHolder);
                return;
            }
            if (item.getStatus() == 1) {
                m61190K(viewHolder);
                return;
            } else if (item.getStatus() == 2) {
                m61190K(viewHolder);
                return;
            } else {
                if (item.getStatus() == -2) {
                    m61192M(viewHolder);
                    return;
                }
                return;
            }
        }
        if (item.getMsgtype() == 1) {
            m61206a0(item, viewHolder);
            if (item.getStatus() == 3) {
                m61191L(viewHolder);
                return;
            }
            if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
                m61215j(item, viewHolder);
                return;
            } else if (item.getStatus() == 1) {
                m61190K(viewHolder);
                return;
            } else {
                if (item.getStatus() == -1) {
                    m61192M(viewHolder);
                    return;
                }
                return;
            }
        }
        if (item.getMsgtype() == 3) {
            m61203X(item, viewHolder);
        } else if (item.getMsgtype() == 4) {
            m61202W(item, viewHolder);
        }
    }

    /* renamed from: v */
    public final void m61227v(final CommentValudateBean item, final u0 viewHolder) {
        m61209d0(item, viewHolder);
        if (item.getMsgtype() == 3) {
            m61211f0(item, viewHolder);
        } else if (item.getMsgtype() == 1) {
            String string = this.f55866a.getString(C8207R.string.validate_wechat_content);
            viewHolder.f55977i.setVisibility(0);
            viewHolder.f55977i.setText(string);
            if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
                m61181B(item, viewHolder, string);
            } else if (item.getStatus() == 1) {
                m61190K(viewHolder);
                m61181B(item, viewHolder, string);
            } else if (item.getStatus() == -1) {
                m61192M(viewHolder);
                m61181B(item, viewHolder, string);
            } else if (item.getStatus() == 4) {
                viewHolder.f55972d.setVisibility(8);
                viewHolder.f55978j.setVisibility(8);
                m61187H(viewHolder, false);
                viewHolder.f55980l.setVisibility(8);
                m61181B(item, viewHolder, string);
            } else if (item.getStatus() == 3) {
                m61191L(viewHolder);
            }
        } else if (item.getMsgtype() == 2) {
            String string2 = this.f55866a.getString(C8207R.string.validate_wechat_content_apply);
            viewHolder.f55977i.setVisibility(0);
            viewHolder.f55977i.setText(string2);
            viewHolder.f55981m.setOnClickListener(new t(item));
            if (item.getStatus() == 0) {
                m61193N(item, viewHolder);
                m61181B(item, viewHolder, string2);
            } else if (item.getStatus() == 1) {
                m61190K(viewHolder);
                m61181B(item, viewHolder, string2);
            } else if (item.getStatus() == -1) {
                m61192M(viewHolder);
                m61181B(item, viewHolder, string2);
            } else if (item.getStatus() == 4) {
                viewHolder.f55972d.setVisibility(8);
                viewHolder.f55978j.setVisibility(8);
                m61187H(viewHolder, false);
                viewHolder.f55980l.setVisibility(8);
            } else if (item.getStatus() == 3) {
                m61191L(viewHolder);
            }
        } else if (item.getMsgtype() == 4) {
            m61210e0(item, viewHolder);
        }
        m61188I(item, viewHolder);
    }

    /* renamed from: y */
    public final void m61230y(u0 viewHolder, boolean isAction) {
        float f11;
        float f12;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f55986r.getLayoutParams();
        Context context = this.f55866a;
        if (isAction) {
            f11 = 3.0f;
        } else {
            f11 = -4.0f;
        }
        marginLayoutParams.topMargin = (int) C6514d.m23592a(context, f11);
        Context context2 = this.f55866a;
        if (isAction) {
            f12 = 6.0f;
        } else {
            f12 = 0.0f;
        }
        marginLayoutParams.rightMargin = (int) C6514d.m23592a(context2, f12);
    }

    /* renamed from: z */
    public void m61231z(u0 viewHolder) {
        viewHolder.f55972d.setClickable(true);
        viewHolder.f55980l.setClickable(true);
    }

    public C15871g(ArrayList<CommentValudateBean> commentValudates, ArrayList<CateBean> cates, List<UserFlower> staticDataList, Context context, List<AttactionItem> attDateList) {
        this.f55867b = new ArrayList<>();
        this.f55868c = new ArrayList<>();
        this.f55869d = new ArrayList();
        this.f55870e = new ArrayList();
        this.f55872g = new ArrayList();
        this.f55873h = C25727R.drawable.default_content_center;
        this.f55875j = 0;
        this.f55878m = 0;
        this.f55867b = commentValudates;
        this.f55868c = cates;
        this.f55869d = staticDataList;
        this.f55870e = attDateList;
        this.f55879n = C24207u.m98746M(context);
        this.f55866a = context;
        this.f55876k = context.getResources().getDimensionPixelSize(C8207R.dimen.validate_itemicon_width);
        this.f55877l = context.getResources().getDimensionPixelSize(C8207R.dimen.validate_itemicon_height);
    }

    /* renamed from: j */
    public final void m61215j(final CommentValudateBean item, final u0 viewHolder) {
    }
}
