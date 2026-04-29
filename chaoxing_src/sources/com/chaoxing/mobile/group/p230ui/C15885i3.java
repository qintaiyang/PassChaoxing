package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.note.views.ReplyItemView;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22806z;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.widget.C23409j;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p540e9.C32778a;
import p584ft.C33141a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.i3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15885i3 extends BaseAdapter {

    /* renamed from: q */
    public static final long f56131q = 360000;

    /* renamed from: r */
    public static int f56132r = C8207R.layout.item_topic_reply;

    /* renamed from: a */
    public String f56133a;

    /* renamed from: b */
    public InterfaceC14165e f56134b;

    /* renamed from: c */
    public Context f56135c;

    /* renamed from: d */
    public LayoutInflater f56136d;

    /* renamed from: e */
    public OperationAuth f56137e;

    /* renamed from: f */
    public long f56138f;

    /* renamed from: g */
    public C24207u f56139g;

    /* renamed from: h */
    public Topic f56140h;

    /* renamed from: i */
    public Group f56141i;

    /* renamed from: j */
    public boolean f56142j;

    /* renamed from: k */
    public List<TopicReply> f56143k;

    /* renamed from: l */
    public List<TopicReply> f56144l;

    /* renamed from: m */
    public Handler f56145m;

    /* renamed from: n */
    public Map<Long, Boolean> f56146n;

    /* renamed from: o */
    public boolean f56147o;

    /* renamed from: p */
    public boolean f56148p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$a */
    public class a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56149a;

        /* renamed from: b */
        public final /* synthetic */ l0 f56150b;

        /* renamed from: c */
        public final /* synthetic */ int f56151c;

        public a(final TopicReply val$reply, final l0 val$viewHolder, final int val$position) {
            this.f56149a = val$reply;
            this.f56150b = val$viewHolder;
            this.f56151c = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C15885i3 c15885i3 = C15885i3.this;
            TopicReply topicReply = this.f56149a;
            l0 l0Var = this.f56150b;
            c15885i3.mo61337p(topicReply, null, l0Var.f56225m, null, l0Var.f56228p, this.f56151c);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$a0 */
    public class a0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f56153a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56154b;

        public a0(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f56153a = val$pw;
            this.f56154b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f56153a.dismiss();
            C15885i3.this.f56134b.mo54568b(this.f56154b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$b */
    public class b implements C26101g.d {
        public b() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
            C15885i3.this.m61335n(email);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(C15885i3.this.f56135c, link);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
            C15885i3.this.m61336o(phone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$b0 */
    public class b0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f56157a;

        public b0(final CustomerDialog val$cd) {
            this.f56157a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f56157a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$c */
    public class c implements C26101g.d {
        public c() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
            C15885i3.this.m61335n(email);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(C15885i3.this.f56135c, link);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
            C15885i3.this.m61336o(phone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$c0 */
    public class c0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56160a;

        public c0(final TopicReply val$reply) {
            this.f56160a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C15885i3.this.f56134b.mo54570d(this.f56160a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$d */
    public class d extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f56162a;

        public d(final AtToInfo val$info) {
            this.f56162a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C15885i3.this.f56134b.mo54578l(this.f56162a.getUid(), this.f56162a.getPuid());
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$d0 */
    public class d0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56164a;

        public d0(final TopicReply val$reply) {
            this.f56164a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C15885i3.this.f56134b;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54571e(this.f56164a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56166a;

        /* renamed from: b */
        public final /* synthetic */ int f56167b;

        public e(final TopicReply val$reply, final int val$position) {
            this.f56166a = val$reply;
            this.f56167b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                InterfaceC14165e interfaceC14165e = C15885i3.this.f56134b;
                if (interfaceC14165e != null) {
                    interfaceC14165e.mo54567a(this.f56166a, this.f56167b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$e0 */
    public class e0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56169a;

        /* renamed from: b */
        public final /* synthetic */ int f56170b;

        public e0(final TopicReply val$item, final int val$position) {
            this.f56169a = val$item;
            this.f56170b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C15885i3.this.f56134b.mo54567a(this.f56169a, this.f56170b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$f */
    public class f implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f56172a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56173b;

        /* renamed from: c */
        public final /* synthetic */ int f56174c;

        public f(final List val$topicImages, final TopicReply val$reply, final int val$position) {
            this.f56172a = val$topicImages;
            this.f56173b = val$reply;
            this.f56174c = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            C15885i3.this.m61338q(this.f56172a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            C15885i3.this.mo61337p(this.f56173b, null, view, topicImage, null, this.f56174c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$f0 */
    public class f0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56176a;

        /* renamed from: b */
        public final /* synthetic */ int f56177b;

        public f0(final TopicReply val$item, final int val$position) {
            this.f56176a = val$item;
            this.f56177b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C15885i3.this.f56134b.mo54567a(this.f56176a, this.f56177b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56179a;

        /* renamed from: b */
        public final /* synthetic */ int f56180b;

        public g(final TopicReply val$reply, final int val$position) {
            this.f56179a = val$reply;
            this.f56180b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C15885i3.this.f56134b.mo54567a(this.f56179a, this.f56180b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$g0 */
    public class g0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56182a;

        /* renamed from: b */
        public final /* synthetic */ int f56183b;

        public g0(final TopicReply val$item, final int val$position) {
            this.f56182a = val$item;
            this.f56183b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C15885i3.this.f56134b.mo54567a(this.f56182a, this.f56183b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56185a;

        /* renamed from: b */
        public final /* synthetic */ int f56186b;

        public h(final TopicReply val$reply, final int val$position) {
            this.f56185a = val$reply;
            this.f56186b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C15885i3.this.f56134b.mo54567a(this.f56185a, this.f56186b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$h0 */
    public class h0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56188a;

        /* renamed from: b */
        public final /* synthetic */ int f56189b;

        public h0(final TopicReply val$item, final int val$pos) {
            this.f56188a = val$item;
            this.f56189b = val$pos;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C15885i3.this.f56134b;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54573g(this.f56188a, this.f56189b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$i */
    public class i implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56191a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56192b;

        /* renamed from: c */
        public final /* synthetic */ TextView f56193c;

        /* renamed from: d */
        public final /* synthetic */ View f56194d;

        /* renamed from: e */
        public final /* synthetic */ int f56195e;

        public i(final TopicReply val$reply, final TopicReply val$parentReply, final TextView val$tvReply, final View val$viewCover, final int val$position) {
            this.f56191a = val$reply;
            this.f56192b = val$parentReply;
            this.f56193c = val$tvReply;
            this.f56194d = val$viewCover;
            this.f56195e = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C15885i3.this.mo61337p(this.f56191a, this.f56192b, this.f56193c, null, this.f56194d, this.f56195e);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$i0 */
    public class i0 implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56197a;

        /* renamed from: b */
        public final /* synthetic */ int f56198b;

        public i0(final TopicReply val$reply, final int val$position) {
            this.f56197a = val$reply;
            this.f56198b = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            C15885i3.this.mo61337p(this.f56197a, null, attachmentView, null, null, this.f56198b);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56200a;

        public j(final TopicReply val$parentReply) {
            this.f56200a = val$parentReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C15885i3.this.f56134b;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54576j(this.f56200a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$j0 */
    public class j0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56202a;

        public j0(final TopicReply val$reply) {
            this.f56202a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C15885i3.this.f56134b.mo54572f(this.f56202a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56204a;

        public k(final TopicReply val$item) {
            this.f56204a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C15885i3.this.f56134b.mo54578l(this.f56204a.getCreater_id() + "", this.f56204a.getCreaterPuid() + "");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$k0 */
    public class k0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56206a;

        /* renamed from: b */
        public final /* synthetic */ int f56207b;

        public k0(final TopicReply val$reply, final int val$position) {
            this.f56206a = val$reply;
            this.f56207b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C15885i3.this.f56134b.mo54567a(this.f56206a, this.f56207b);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$l */
    public class l implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56209a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56210b;

        /* renamed from: c */
        public final /* synthetic */ int f56211c;

        public l(final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f56209a = val$reply;
            this.f56210b = val$parentReply;
            this.f56211c = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            C15885i3.this.mo61337p(this.f56209a, this.f56210b, attachmentView, null, null, this.f56211c);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$l0 */
    public static final class l0 {

        /* renamed from: a */
        public CircleImageView f56213a;

        /* renamed from: b */
        public TextView f56214b;

        /* renamed from: c */
        public TextView f56215c;

        /* renamed from: d */
        public StatisUserDataView f56216d;

        /* renamed from: e */
        public Button f56217e;

        /* renamed from: f */
        public TextView f56218f;

        /* renamed from: g */
        public Button f56219g;

        /* renamed from: h */
        public TextView f56220h;

        /* renamed from: i */
        public TextView f56221i;

        /* renamed from: j */
        public RelativeLayout f56222j;

        /* renamed from: k */
        public RelativeLayout f56223k;

        /* renamed from: l */
        public ReplyItemView f56224l;

        /* renamed from: m */
        public TextView f56225m;

        /* renamed from: n */
        public ReplyItemImageLayout f56226n;

        /* renamed from: o */
        public TextView f56227o;

        /* renamed from: p */
        public View f56228p;

        /* renamed from: q */
        public LinearLayout f56229q;

        /* renamed from: r */
        public TextView f56230r;

        /* renamed from: s */
        public TextView f56231s;

        /* renamed from: t */
        public RelativeLayout f56232t;

        /* renamed from: u */
        public RelativeLayout f56233u;

        /* renamed from: v */
        public TextView f56234v;

        /* renamed from: w */
        public ImageView f56235w;

        /* renamed from: x */
        public TextView f56236x;

        /* renamed from: y */
        public LinearLayout f56237y;

        /* renamed from: z */
        public AttachmentViewLayout f56238z;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$m */
    public class m extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56239a;

        public m(final TopicReply val$reply) {
            this.f56239a = val$reply;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C15885i3.this.f56134b.mo54578l(this.f56239a.getCreater_id() + "", this.f56239a.getCreaterPuid() + "");
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.bgColor = Color.parseColor("#00000000");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$n */
    public class n extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56241a;

        public n(final TopicReply val$replyTo) {
            this.f56241a = val$replyTo;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C15885i3.this.f56134b.mo54578l(this.f56241a.getReplyToUid() + "", this.f56241a.getReplyToPuid() + "");
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.bgColor = Color.parseColor("#00000000");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$o */
    public class o implements C26101g.d {
        public o() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
            C15885i3.this.m61335n(email);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(C15885i3.this.f56135c, link);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
            C15885i3.this.m61336o(phone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$p */
    public class p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C15885i3.this.f56147o = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$q */
    public class q implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ String f56244a;

        public q(final String val$phone) {
            this.f56244a = val$phone;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            C15885i3.this.m61330i(this.f56244a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            C15885i3.this.m61329h(this.f56244a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$r */
    public class r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56246a;

        /* renamed from: b */
        public final /* synthetic */ int f56247b;

        public r(final TopicReply val$reply, final int val$position) {
            this.f56246a = val$reply;
            this.f56247b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15885i3.this.f56147o) {
                C15885i3.this.f56147o = false;
                NBSActionInstrumentation.onClickEventExit();
            } else {
                InterfaceC14165e interfaceC14165e = C15885i3.this.f56134b;
                if (interfaceC14165e != null) {
                    interfaceC14165e.mo54567a(this.f56246a, this.f56247b);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$s */
    public class s implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f56249a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56250b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f56251c;

        /* renamed from: d */
        public final /* synthetic */ int f56252d;

        public s(final List val$topicImages, final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f56249a = val$topicImages;
            this.f56250b = val$reply;
            this.f56251c = val$parentReply;
            this.f56252d = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            C15885i3.this.m61338q(this.f56249a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            C15885i3.this.mo61337p(this.f56250b, this.f56251c, view, topicImage, null, this.f56252d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.i3$t */
    public class t implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f56254a;

        public t(final View val$viewCover) {
            this.f56254a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f56254a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$u */
    public class u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f56256a;

        /* renamed from: b */
        public final /* synthetic */ View f56257b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f56258c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f56259d;

        public u(final PopupWindow val$pw, final View val$viewContent, final TopicReply val$reply, final TopicImage val$topicImage) {
            this.f56256a = val$pw;
            this.f56257b = val$viewContent;
            this.f56258c = val$reply;
            this.f56259d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f56256a.dismiss();
            View view = this.f56257b;
            if (view instanceof TextView) {
                C32778a.m133243c(C15885i3.this.f56135c).m133251i(ClipData.newPlainText(null, this.f56258c.getContent()));
                C6518a.m23605j(C15885i3.this.f56135c, C8207R.string.copy_success_tip).m23623s();
            } else if (view instanceof ImageView) {
                TopicImage topicImage = this.f56259d;
                if (topicImage != null) {
                    C17351f.m67371g(C15885i3.this.f56135c, topicImage.getImgUrl());
                }
            } else if (view instanceof AttachmentView) {
                C17351f.m67369e(C15885i3.this.f56135c, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$v */
    public class v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56261a;

        /* renamed from: b */
        public final /* synthetic */ int f56262b;

        /* renamed from: c */
        public final /* synthetic */ ImageView f56263c;

        /* renamed from: d */
        public final /* synthetic */ TextView f56264d;

        public v(final TopicReply val$item, final int val$position, final ImageView val$icScreen, final TextView val$tvScreen) {
            this.f56261a = val$item;
            this.f56262b = val$position;
            this.f56263c = val$icScreen;
            this.f56264d = val$tvScreen;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            boolean zBooleanValue;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15885i3.this.f56146n.get(Long.valueOf(this.f56261a.getId())) == null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = ((Boolean) C15885i3.this.f56146n.get(Long.valueOf(this.f56261a.getId()))).booleanValue();
            }
            C15885i3.this.f56146n.put(Long.valueOf(this.f56261a.getId()), Boolean.valueOf(!zBooleanValue));
            InterfaceC14165e interfaceC14165e = C15885i3.this.f56134b;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54585s(this.f56262b, this.f56261a, !zBooleanValue);
                C15885i3.this.m61317I(this.f56263c, this.f56264d, !zBooleanValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$w */
    public class w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f56266a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56267b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f56268c;

        /* renamed from: d */
        public final /* synthetic */ int f56269d;

        public w(final PopupWindow val$pw, final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f56266a = val$pw;
            this.f56267b = val$reply;
            this.f56268c = val$parentReply;
            this.f56269d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f56266a.dismiss();
            C15885i3.this.f56134b.mo54575i(this.f56267b, this.f56268c, this.f56269d);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$x */
    public class x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f56271a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56272b;

        public x(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f56271a = val$pw;
            this.f56272b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f56271a.dismiss();
            InterfaceC14165e interfaceC14165e = C15885i3.this.f56134b;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54582p(this.f56272b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$y */
    public class y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f56274a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f56275b;

        public y(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f56274a = val$pw;
            this.f56275b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f56274a.dismiss();
            C15885i3.this.m61331j(this.f56275b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.i3$z */
    public class z implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f56277a;

        /* renamed from: b */
        public final /* synthetic */ View f56278b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f56279c;

        public z(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f56277a = val$pw;
            this.f56278b = val$viewContent;
            this.f56279c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f56277a.dismiss();
            View view = this.f56278b;
            if (view instanceof ImageView) {
                C17351f.m67382r(C15885i3.this.f56135c, this.f56279c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(C15885i3.this.f56135c, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public C15885i3(Context context, List<TopicReply> replyList, OperationAuth operationAuth) {
        this(context, replyList, null, operationAuth);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: k */
    public int m61332k() {
        for (int i11 = 0; i11 < this.f56143k.size() + this.f56144l.size(); i11++) {
            long id2 = ((TopicReply) getItem(i11)).getId();
            if (this.f56146n.get(Long.valueOf(id2)) != null && this.f56146n.get(Long.valueOf(id2)).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    public C15885i3(Context context, List<TopicReply> replyList, List<TopicReply> topReplys, OperationAuth operationAuth) {
        this.f56145m = new Handler();
        this.f56146n = new HashMap();
        this.f56147o = false;
        this.f56144l = replyList;
        this.f56135c = context;
        this.f56136d = LayoutInflater.from(context);
        this.f56143k = topReplys;
        this.f56137e = operationAuth;
        this.f56139g = C24207u.m98746M(context);
        if (this.f56144l == null) {
            this.f56144l = new ArrayList();
        }
        if (this.f56143k == null) {
            this.f56143k = new ArrayList();
        }
    }

    /* renamed from: A */
    public final void m61309A(l0 viewHolder, final TopicReply reply) {
        viewHolder.f56218f.setText(reply.getShowSpraisecount());
        if (reply.getIsPraise() == 0) {
            viewHolder.f56218f.setCompoundDrawablesWithIntrinsicBounds(this.f56135c.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
            viewHolder.f56218f.setTextColor(Color.parseColor("#FF999999"));
        } else {
            viewHolder.f56218f.setCompoundDrawablesWithIntrinsicBounds(this.f56135c.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
            viewHolder.f56218f.setTextColor(Color.parseColor(WheelView.f45509w));
        }
        viewHolder.f56218f.setOnClickListener(new j0(reply));
    }

    /* renamed from: C */
    public void m61311C(long replyMeId) {
        this.f56138f = replyMeId;
    }

    /* renamed from: E */
    public final void m61313E(final l0 viewHolder, final TopicReply reply, final int position) {
        viewHolder.f56224l.setTopicReply(reply);
        if ((reply.getAtTo() == null || reply.getAtTo().isEmpty()) && C26117w.m106865q(reply.getContent())) {
            viewHolder.f56225m.setVisibility(8);
            viewHolder.f56225m.setText("");
            viewHolder.f56225m.setOnClickListener(null);
            viewHolder.f56225m.setOnLongClickListener(null);
            return;
        }
        try {
            m61312D(viewHolder, reply);
            viewHolder.f56225m.setOnClickListener(new k0(reply, position));
            viewHolder.f56225m.setOnLongClickListener(new a(reply, viewHolder, position));
            viewHolder.f56225m.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: F */
    public final void m61314F(l0 viewHolder, TopicReply reply) {
        viewHolder.f56221i.setText(C26119y.m106918e(reply.getCreate_time()));
        if (System.currentTimeMillis() - reply.getCreate_time() > 360000) {
            viewHolder.f56221i.setTextColor(Color.parseColor("#FF999999"));
        } else {
            viewHolder.f56221i.setTextColor(Color.parseColor("#FFFF3333"));
        }
    }

    /* renamed from: G */
    public void m61315G(boolean screenShowOrHide) {
        this.f56148p = screenShowOrHide;
    }

    /* renamed from: H */
    public void m61316H(long replyId, boolean check) {
        this.f56146n.clear();
        this.f56146n.put(Long.valueOf(replyId), Boolean.valueOf(check));
    }

    /* renamed from: J */
    public void m61318J(String searchContent) {
        this.f56133a = searchContent;
    }

    /* renamed from: K */
    public final void m61319K(l0 viewHolder, final TopicReply parentReply, final int position) throws Resources.NotFoundException {
        C15885i3 c15885i3 = this;
        int i11 = position;
        List<TopicReply> second_data = parentReply.getSecond_data();
        viewHolder.f56230r.setVisibility(8);
        viewHolder.f56229q.removeAllViews();
        if (second_data == null || second_data.isEmpty()) {
            viewHolder.f56229q.setVisibility(8);
            return;
        }
        if (!parentReply.isExpend() && second_data.size() > 5) {
            second_data = second_data.subList(0, 5);
        }
        List<TopicReply> list = second_data;
        int i12 = 0;
        while (i12 < list.size()) {
            TopicReply topicReply = list.get(i12);
            View viewInflate = c15885i3.f56136d.inflate(C8207R.layout.item_sub_reply, (ViewGroup) null);
            if (topicReply.getId() == c15885i3.f56138f) {
                viewInflate.setBackgroundResource(C8207R.drawable.sub_reply_bg);
            } else {
                viewInflate.setBackgroundResource(0);
            }
            viewInflate.setOnClickListener(c15885i3.new g(topicReply, i11));
            viewHolder.f56229q.addView(viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvReply);
            ReplyItemImageLayout replyItemImageLayout = (ReplyItemImageLayout) viewInflate.findViewById(C8207R.id.rlImage);
            View viewFindViewById = viewInflate.findViewById(C8207R.id.viewCover);
            viewFindViewById.setVisibility(8);
            TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvReplyEditTip);
            c15885i3.m61322N(textView, topicReply);
            textView.setOnClickListener(c15885i3.new h(topicReply, i11));
            textView.setOnLongClickListener(new i(topicReply, parentReply, textView, viewFindViewById, i11));
            if (C26117w.m106865q(topicReply.getUpdateText())) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(topicReply.getUpdateText());
                textView2.setVisibility(0);
            }
            c15885i3 = this;
            c15885i3.m61321M(topicReply, position, parentReply, replyItemImageLayout, viewInflate, textView, viewFindViewById);
            c15885i3.m61320L(topicReply, parentReply, viewInflate, viewFindViewById, textView, position);
            i12++;
            i11 = position;
        }
        if (!parentReply.isExpend() && parentReply.getSecond_data() != null && parentReply.getSecond_data().size() > 5) {
            viewHolder.f56230r.setOnClickListener(c15885i3.new j(parentReply));
            viewHolder.f56230r.setVisibility(0);
        }
        viewHolder.f56229q.setVisibility(0);
    }

    /* renamed from: L */
    public final void m61320L(final TopicReply reply, final TopicReply parentReply, View viewParent, View viewCover, TextView tvReply, int position) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) viewParent.findViewById(C8207R.id.attachmentLayout);
        if (reply.getAttachment() == null || reply.getAttachment().isEmpty()) {
            attachmentViewLayout.setVisibility(8);
            return;
        }
        List<Attachment> attachment = reply.getAttachment();
        attachmentViewLayout.setShowTailView(false);
        attachmentViewLayout.setAttachmentList(attachment);
        attachmentViewLayout.setOnItemLongClickListener(new l(reply, parentReply, position));
        attachmentViewLayout.setVisibility(0);
    }

    /* renamed from: N */
    public final void m61322N(TextView tvReply, final TopicReply reply) throws Resources.NotFoundException {
        String replyToName;
        String string;
        String creater_name = reply.getCreater_name();
        if (C26117w.m106867s(creater_name)) {
            creater_name = "  ";
        }
        TopicReply replyTo = reply.getReplyTo();
        if (replyTo == null || (reply.getCreater_id() == replyTo.getReplyToUid() && reply.getCreaterPuid() == replyTo.getReplyToPuid())) {
            replyToName = "";
            string = "";
        } else {
            replyToName = replyTo.getReplyToName();
            if (C26117w.m106867s(replyToName)) {
                replyToName = "  ";
            }
            string = this.f56135c.getResources().getString(C8207R.string.topiclist_code_reply);
        }
        String str = creater_name + string + replyToName + ": " + reply.getContent() + "  ";
        String strM106920f = C26119y.m106920f(reply.getCreate_time());
        boolean z11 = System.currentTimeMillis() - reply.getCreate_time() <= 360000;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + strM106920f);
        spannableStringBuilder.setSpan(new m(reply), 0, creater_name.length(), 17);
        spannableStringBuilder.setSpan(new n(replyTo), (creater_name + string).length(), (creater_name + string + replyToName).length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, creater_name.length(), 33);
        boolean z12 = z11;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ff474747")), creater_name.length(), (creater_name + string).length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), (creater_name + string).length(), (creater_name + string + replyToName + ": ").length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ff474747")), (creater_name + string + replyToName + ": ").length(), str.length(), 33);
        C23409j c23409j = new C23409j(this.f56135c);
        c23409j.m93936n(12.0f);
        if (z12) {
            c23409j.m93932j(Color.parseColor("#FFFF3333"));
        } else {
            c23409j.m93932j(Color.parseColor("#FF999999"));
        }
        c23409j.m93930h(strM106920f);
        c23409j.setBounds(0, 0, c23409j.getIntrinsicWidth(), c23409j.getIntrinsicHeight() + ((int) C6514d.m23592a(this.f56135c, 3.0f)));
        spannableStringBuilder.setSpan(new ImageSpan(this.f56135c, C33141a.m134557a(c23409j)), str.length(), (str + strM106920f).length(), 17);
        SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f56133a, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilderM106863o, new o(), C22806z.f84259a);
        if (reply.getAtTo() != null && !reply.getAtTo().isEmpty()) {
            m61339r(spannableStringBuilderM106863o, reply.getAtTo());
        }
        tvReply.setText(SmileUtils.getSmiledText(this.f56135c, spannableStringBuilderM106863o));
        tvReply.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: O */
    public void m61323O(int margin, l0 viewHolder) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f56233u.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(this.f56135c, margin);
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        viewHolder.f56215c.setPadding(0, 0, iM23592a, 0);
        marginLayoutParams.leftMargin = -iM23592a;
        viewHolder.f56233u.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: P */
    public void mo61324P(l0 viewHolder, TopicReply topicReply) {
        viewHolder.f56231s.setVisibility(topicReply.getTop() == 1 ? 0 : 8);
    }

    /* renamed from: Q */
    public void m61325Q(Topic topic) {
        this.f56140h = topic;
    }

    /* renamed from: R */
    public void m61326R(InterfaceC14165e topicReplyListener) {
        this.f56134b = topicReplyListener;
    }

    /* renamed from: S */
    public final void m61327S(l0 viewHolder, TopicReply reply) {
        viewHolder.f56216d.setVisibility(8);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f56143k.size() + this.f56144l.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (position < this.f56143k.size()) {
            return this.f56143k.get(position);
        }
        List<TopicReply> list = this.f56144l;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f56144l.get(position - this.f56143k.size());
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        l0 l0Var;
        View viewInflate;
        Group group;
        String strM98815b0;
        if (convertView == null) {
            l0Var = new l0();
            viewInflate = this.f56136d.inflate(f56132r, (ViewGroup) null);
            l0Var.f56213a = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar);
            l0Var.f56214b = (TextView) viewInflate.findViewById(C8207R.id.tvAuthor);
            l0Var.f56215c = (TextView) viewInflate.findViewById(C8207R.id.tvOrganization);
            l0Var.f56216d = (StatisUserDataView) viewInflate.findViewById(C8207R.id.userFlower);
            l0Var.f56217e = (Button) viewInflate.findViewById(C8207R.id.btnFriends);
            l0Var.f56218f = (TextView) viewInflate.findViewById(C8207R.id.btnPraise);
            l0Var.f56219g = (Button) viewInflate.findViewById(C8207R.id.btnReply);
            l0Var.f56220h = (TextView) viewInflate.findViewById(C8207R.id.tvFloor);
            l0Var.f56221i = (TextView) viewInflate.findViewById(C8207R.id.tvReplyTime);
            l0Var.f56222j = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlReply);
            l0Var.f56223k = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlReplyContent);
            l0Var.f56225m = (TextView) viewInflate.findViewById(C8207R.id.tvReplyContent);
            l0Var.f56224l = (ReplyItemView) viewInflate.findViewById(C8207R.id.vReplyContent);
            l0Var.f56226n = (ReplyItemImageLayout) viewInflate.findViewById(C8207R.id.llReplyImage);
            l0Var.f56231s = (TextView) viewInflate.findViewById(C8207R.id.tvTopTag);
            l0Var.f56232t = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlBottom);
            l0Var.f56233u = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlTag);
            l0Var.f56227o = (TextView) viewInflate.findViewById(C8207R.id.tvReplyEditTip);
            l0Var.f56228p = viewInflate.findViewById(C8207R.id.viewCover);
            l0Var.f56229q = (LinearLayout) viewInflate.findViewById(C8207R.id.llSubReplies);
            l0Var.f56230r = (TextView) viewInflate.findViewById(C8207R.id.tvReplyMore);
            l0Var.f56234v = (TextView) viewInflate.findViewById(C8207R.id.ivMark);
            l0Var.f56235w = (ImageView) viewInflate.findViewById(C8207R.id.iv_screen);
            l0Var.f56236x = (TextView) viewInflate.findViewById(C8207R.id.tv_screen);
            l0Var.f56237y = (LinearLayout) viewInflate.findViewById(C8207R.id.ll_screen);
            l0Var.f56238z = (AttachmentViewLayout) viewInflate.findViewById(C8207R.id.attachmentLayout);
            viewInflate.setTag(l0Var);
        } else {
            l0Var = (l0) convertView.getTag();
            viewInflate = convertView;
        }
        TopicReply topicReply = (TopicReply) getItem(position);
        C26119y.m106942q(this.f56135c, topicReply.getPhoto(), l0Var.f56213a, C25727R.drawable.icon_user_head_portrait);
        l0Var.f56213a.setOnClickListener(new k(topicReply));
        if (this.f56139g != null) {
            if (topicReply.getCreaterPuid() != 0) {
                strM98815b0 = this.f56139g.m98813Z(topicReply.getCreaterPuid() + "", topicReply.getCreater_name());
            } else {
                strM98815b0 = this.f56139g.m98815b0(topicReply.getCreater_id() + "", topicReply.getCreater_name());
            }
            m61346y(l0Var, strM98815b0);
        } else {
            m61346y(l0Var, topicReply.getCreater_name());
        }
        m61323O(0, l0Var);
        if (C26117w.m106867s(topicReply.getCreaterFacility()) || C26117w.m106852d("超星集团", topicReply.getCreaterFacility()) || (group = this.f56141i) == null || group.getIsShowCompanyValue() != 1) {
            l0Var.f56215c.setVisibility(8);
        } else {
            l0Var.f56215c.setText(topicReply.getCreaterFacility());
            l0Var.f56215c.setVisibility(0);
            m61323O(110, l0Var);
        }
        ImageView imageView = l0Var.f56235w;
        if (this.f56148p) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        TextView textView = l0Var.f56236x;
        LinearLayout linearLayout = l0Var.f56237y;
        m61317I(imageView, textView, this.f56146n.get(Long.valueOf(topicReply.getId())) == null ? false : this.f56146n.get(Long.valueOf(topicReply.getId())).booleanValue());
        linearLayout.setOnClickListener(new v(topicReply, position, imageView, textView));
        m61327S(l0Var, topicReply);
        m61341t(l0Var, topicReply);
        l0Var.f56220h.setText(topicReply.getFloor());
        m61314F(l0Var, topicReply);
        m61309A(l0Var, topicReply);
        l0Var.f56219g.setOnClickListener(new e0(topicReply, position));
        l0Var.f56222j.setOnClickListener(new f0(topicReply, position));
        m61313E(l0Var, topicReply, position);
        m61310B(l0Var, topicReply, position);
        if (C26117w.m106865q(topicReply.getUpdateText())) {
            l0Var.f56227o.setVisibility(8);
            l0Var.f56227o.setText("");
        } else {
            l0Var.f56227o.setText(topicReply.getUpdateText());
            l0Var.f56227o.setVisibility(0);
        }
        l0Var.f56228p.setVisibility(8);
        m61319K(l0Var, topicReply, position);
        viewInflate.setOnClickListener(new g0(topicReply, position));
        mo61324P(l0Var, topicReply);
        m61340s(topicReply, l0Var, position);
        Topic topic = this.f56140h;
        if (topic != null) {
            m61345x(l0Var, topicReply, topic, position);
        }
        m61344w(l0Var, viewInflate);
        return viewInflate;
    }

    /* renamed from: h */
    public final void m61329h(String mphone) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mphone));
        intent.addFlags(268435456);
        this.f56135c.startActivity(intent);
    }

    /* renamed from: i */
    public final void m61330i(String text) {
        C32778a.m133243c(this.f56135c).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this.f56135c, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: j */
    public void m61331j(final TopicReply reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f56135c);
        customerDialog.m24858C((reply.getSecond_data() == null || reply.getSecond_data().size() == 0) ? "真的要删除此回复吗？" : this.f56135c.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new b0(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new c0(reply));
        customerDialog.show();
    }

    /* renamed from: o */
    public void m61336o(final String phone) {
        this.f56145m.postDelayed(new p(), 1000L);
        this.f56147o = true;
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f56135c);
        viewOnClickListenerC18493b0.m72525a(this.f56135c.getResources().getString(C8207R.string.chat_phone_call));
        viewOnClickListenerC18493b0.m72528d(this.f56135c.getResources().getString(C8207R.string.chat_phone_copy));
        viewOnClickListenerC18493b0.m72527c(new q(phone));
        InterfaceC14165e interfaceC14165e = this.f56134b;
        if (interfaceC14165e != null) {
            viewOnClickListenerC18493b0.showAtLocation(interfaceC14165e.mo54566S(), 80, 0, 0);
        }
        C6778g.m24682d().m24684b(viewOnClickListenerC18493b0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012c  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo61337p(final TopicReply reply, final TopicReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        boolean z12;
        TopicReply topicReply;
        View viewInflate = this.f56136d.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f56135c.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new t(viewCover));
        Topic topic = this.f56140h;
        ReplyAuth replyAuth = (topic == null || topic.getUserAuth() == null) ? null : this.f56140h.getUserAuth().getReplyAuth();
        if (replyAuth == null) {
            replyAuth = new ReplyAuth();
        }
        ReplyAuth replyAuth2 = replyAuth;
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(this.f56135c.getString(C8207R.string.topiclist_code_Copy));
        button.setOnClickListener(new u(popupWindow, viewContent, reply, topicImage));
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || replyAuth2.getUpdate() == 1;
        }
        if (!this.f56142j) {
            if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(reply.getCreaterPuid());
                sb3.append("");
                z12 = C26117w.m106852d(sb3.toString(), AccountManager.m97946E().m97969F().getPuid()) || replyAuth2.getDelete() == 1;
            }
        }
        boolean zM106852d = C26117w.m106852d(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid());
        if (z11) {
            View viewInflate2 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
            viewInflate2.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate2);
            button2.setText(this.f56135c.getString(C8207R.string.topiclist_code_Edit));
            topicReply = reply;
            button2.setOnClickListener(new w(popupWindow, topicReply, parentReply, position));
        } else {
            topicReply = reply;
        }
        if (replyAuth2.getTopSet() == 1 && parentReply == null) {
            View viewInflate3 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            linearLayout.addView(viewInflate3);
            viewInflate3.findViewById(C8207R.id.show_divler);
            Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
            int top2 = topicReply.getTop();
            if (top2 == 0) {
                button3.setText(this.f56135c.getString(C8207R.string.topic_Top));
            } else if (top2 == 1) {
                button3.setText(this.f56135c.getString(C8207R.string.topic_Unpin));
            }
            button3.setOnClickListener(new x(popupWindow, topicReply));
        }
        if (z12) {
            View viewInflate4 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate4);
            viewInflate4.findViewById(C8207R.id.show_divler);
            button4.setText(this.f56135c.getString(C8207R.string.topiclist_code_Delete));
            button4.setOnClickListener(new y(popupWindow, topicReply));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate5 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate5);
            button5.setText(this.f56135c.getString(C8207R.string.forward_shard));
            button5.setOnClickListener(new z(popupWindow, viewContent, topicImage));
        }
        if (!zM106852d) {
            View viewInflate6 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button6 = (Button) viewInflate6.findViewById(C8207R.id.btn1);
            button6.setText(this.f56135c.getString(C8207R.string.topic_Report));
            button6.setOnClickListener(new a0(popupWindow, topicReply));
            viewInflate6.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate6);
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (viewContent != null) {
            viewContent.getGlobalVisibleRect(rect);
            int width = C6515e.m23597b(C6515e.m23600e(this.f56135c)).getWidth();
            int iM23592a = (int) C6514d.m23592a(this.f56135c, 15.0f);
            int i11 = rect.right;
            int i12 = rect.left;
            int i13 = i11 - i12;
            int i14 = (i11 + i12) / 2;
            int i15 = measuredWidth / 2;
            int i16 = i14 - i15;
            int i17 = (i16 <= iM23592a || i14 + i15 >= width - iM23592a) ? i16 < iM23592a ? iM23592a - i12 : ((width - iM23592a) - measuredWidth) - i12 : (i13 - measuredWidth) / 2;
            View viewFindViewById = viewInflate.findViewById(C8207R.id.vArrow);
            ((LinearLayout.LayoutParams) viewFindViewById.getLayoutParams()).leftMargin = ((i13 / 2) - i17) - (viewFindViewById.getMeasuredWidth() / 2);
            popupWindow.showAsDropDown(viewContent, i17, (-viewContent.getHeight()) - measuredHeight);
            C6778g.m24682d().m24684b(popupWindow);
            if (viewCover != null) {
                viewCover.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m61341t(l0 viewHolder, final TopicReply reply) {
        boolean z11;
        viewHolder.f56217e.setVisibility(8);
        C24207u c24207u = this.f56139g;
        if (c24207u == null) {
            return;
        }
        boolean z12 = true;
        if (!c24207u.m98821i0(reply.getCreater_id() + "")) {
            C24207u c24207u2 = this.f56139g;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = c24207u2.m98822j0(sb2.toString());
        }
        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), reply.getCreater_id() + "")) {
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), reply.getCreaterPuid() + "")) {
                z12 = false;
            }
        }
        if (z11 || z12) {
            return;
        }
        viewHolder.f56217e.setVisibility(0);
        viewHolder.f56217e.setOnClickListener(new d0(reply));
    }

    /* renamed from: u */
    public void m61342u(Group pGroup) {
        this.f56141i = pGroup;
    }

    /* renamed from: v */
    public void m61343v(boolean isSuperMan) {
        this.f56142j = isSuperMan;
    }

    /* renamed from: w */
    public final void m61344w(l0 viewHolder, View convertView) {
        if (this.f56135c == null) {
            return;
        }
        CharSequence text = viewHolder.f56214b.getText();
        CharSequence text2 = viewHolder.f56220h.getText();
        CharSequence text3 = viewHolder.f56225m.getText();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f56135c.getString(C8207R.string.message_tag_from));
        sb2.append(text);
        sb2.append(text2);
        sb2.append(text3);
        convertView.setContentDescription(sb2);
    }

    /* renamed from: x */
    public final void m61345x(l0 viewHolder, final TopicReply item, Topic topic, final int pos) {
        viewHolder.f56234v.setVisibility(8);
        viewHolder.f56234v.setText("");
        ScoreItem score = item.getScore();
        if (score != null) {
            if (score.getAvg_score() != 0.0d) {
                if (AccountManager.m97946E().m97969F().getUid().equals(item.getCreater_id() + "")) {
                    viewHolder.f56234v.setVisibility(0);
                }
                String strValueOf = String.valueOf(score.getAvg_score());
                if (strValueOf.endsWith(".0")) {
                    strValueOf = strValueOf.substring(0, strValueOf.indexOf(".0"));
                }
                viewHolder.f56234v.setText(score.getAvg_score() != 0.0d ? strValueOf : "");
                viewHolder.f56234v.setCompoundDrawablesWithIntrinsicBounds(this.f56135c.getResources().getDrawable(C8207R.drawable.icon_res_marked), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                viewHolder.f56234v.setCompoundDrawablesWithIntrinsicBounds(this.f56135c.getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
        if (topic.getUserAuth() == null || topic.getGroup() == null || topic.getGroup().getIsShowPrice() != 1 || topic.getUserAuth().getOperationAuth().getScoreSet() != 1) {
            return;
        }
        viewHolder.f56234v.setVisibility(0);
        viewHolder.f56234v.setOnClickListener(new h0(item, pos));
    }

    /* renamed from: z */
    public void m61347z(OperationAuth operationAuth) {
        this.f56137e = operationAuth;
    }

    /* renamed from: B */
    public final void m61310B(final l0 viewHolder, final TopicReply reply, final int position) {
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data != null && !img_data.isEmpty()) {
            viewHolder.f56226n.setVisibility(0);
            viewHolder.f56226n.setData(img_data);
            viewHolder.f56226n.setOnClickListener(new e(reply, position));
            viewHolder.f56226n.setOnClickAndLongClickListener(new f(img_data, reply, position));
            return;
        }
        viewHolder.f56226n.setVisibility(8);
    }

    /* renamed from: D */
    public final void m61312D(l0 viewHolder, TopicReply reply) {
        if (reply.getContent() == null) {
            reply.setContent("");
        }
        List<AtToInfo> atTo = reply.getAtTo();
        if (atTo != null && !atTo.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reply.getContent());
            m61339r(spannableStringBuilder, atTo);
            SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f56133a, Color.parseColor(WheelView.f45509w));
            viewHolder.f56225m.setText(spannableStringBuilderM106863o);
            C26101g.m106626d(spannableStringBuilderM106863o, new c(), C22806z.f84259a);
            Spannable smiledText = SmileUtils.getSmiledText(this.f56135c, spannableStringBuilderM106863o);
            viewHolder.f56225m.setMovementMethod(LinkMovementMethod.getInstance());
            viewHolder.f56225m.setText(smiledText);
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(reply.getContent());
        C26117w.m106863o(spannableStringBuilder2, this.f56133a, Color.parseColor(WheelView.f45509w));
        C26101g.m106626d(spannableStringBuilder2, new b(), C22806z.f84259a);
        Spannable smiledText2 = SmileUtils.getSmiledText(this.f56135c, spannableStringBuilder2);
        viewHolder.f56225m.setMovementMethod(LinkMovementMethod.getInstance());
        viewHolder.f56225m.setText(smiledText2);
    }

    /* renamed from: I */
    public final void m61317I(ImageView icScreen, TextView tvScreen, boolean state) {
        icScreen.setSelected(state);
        if (state) {
            tvScreen.setVisibility(0);
        } else {
            tvScreen.setVisibility(8);
        }
    }

    /* renamed from: M */
    public final void m61321M(final TopicReply reply, final int position, final TopicReply parentReply, ReplyItemImageLayout replyItemImageLayout, final View viewParent, final TextView tvText, final View viewCover) {
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data != null && !img_data.isEmpty()) {
            replyItemImageLayout.setVisibility(0);
            replyItemImageLayout.setData(img_data);
            replyItemImageLayout.setOnClickListener(new r(reply, position));
            replyItemImageLayout.setOnClickAndLongClickListener(new s(img_data, reply, parentReply, position));
            return;
        }
        replyItemImageLayout.setVisibility(8);
    }

    /* renamed from: l */
    public final SpannableStringBuilder m61333l(String content) {
        SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        spannableStringBuilder.setSpan(null, 0, content.length(), 33);
        if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() > 0) {
            for (int i11 = 0; i11 < sparseIntArrayM106688h.size(); i11++) {
                int iKeyAt = sparseIntArrayM106688h.keyAt(i11);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iKeyAt, sparseIntArrayM106688h.get(iKeyAt), 33);
            }
        }
        return spannableStringBuilder;
    }

    /* renamed from: m */
    public final void m61334m(ImageView ivImage, int width, int height) {
        ViewGroup.LayoutParams layoutParams = ivImage.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        ivImage.setLayoutParams(layoutParams);
    }

    /* renamed from: n */
    public void m61335n(String email) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{email});
        intent.addFlags(268435456);
        this.f56135c.startActivity(Intent.createChooser(intent, "发送"));
    }

    /* renamed from: q */
    public final void m61338q(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f56135c, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: r */
    public final void m61339r(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        for (AtToInfo atToInfo : atToList) {
            for (String str : atToInfo.getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    ss2.setSpan(new d(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }

    /* renamed from: s */
    public final void m61340s(final TopicReply reply, final l0 holder, int position) throws Resources.NotFoundException {
        if (reply.getAttachment() != null && !reply.getAttachment().isEmpty()) {
            List<Attachment> attachment = reply.getAttachment();
            holder.f56238z.setShowTailView(false);
            holder.f56238z.setAttachmentList(attachment);
            holder.f56238z.setOnItemLongClickListener(new i0(reply, position));
            holder.f56238z.setVisibility(0);
            return;
        }
        holder.f56238z.setVisibility(8);
    }

    /* renamed from: y */
    public final void m61346y(l0 viewHolder, String content) {
        if (!C26117w.m106865q(content)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            C26117w.m106863o(spannableStringBuilder, this.f56133a, Color.parseColor(WheelView.f45509w));
            viewHolder.f56214b.setText(SmileUtils.getSmiledText(this.f56135c, spannableStringBuilder));
        }
    }

    /* renamed from: T */
    public void m61328T(boolean viewProfile) {
    }
}
