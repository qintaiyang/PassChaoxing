package com.chaoxing.mobile.group;

import android.R;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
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
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.views.ReplyItemView;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p1099xu.AbstractC41484a;
import p540e9.C32778a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14176h0 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: p */
    public static final long f48747p = 360000;

    /* renamed from: q */
    public static Executor f48748q = C10881c.m41487g();

    /* renamed from: c */
    public C24207u f48749c;

    /* renamed from: d */
    public InterfaceC14165e f48750d;

    /* renamed from: e */
    public String f48751e;

    /* renamed from: f */
    public ReplyAuth f48752f;

    /* renamed from: g */
    public LayoutInflater f48753g;

    /* renamed from: h */
    public OperationAuth f48754h;

    /* renamed from: i */
    public int f48755i;

    /* renamed from: j */
    public Topic f48756j;

    /* renamed from: k */
    public TextView f48757k;

    /* renamed from: l */
    public Group f48758l;

    /* renamed from: m */
    public TextView f48759m;

    /* renamed from: n */
    public Map<Long, Boolean> f48760n = new HashMap();

    /* renamed from: o */
    public boolean f48761o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48762a;

        /* renamed from: b */
        public final /* synthetic */ int f48763b;

        public a(final TopicReply val$item, final int val$pos) {
            this.f48762a = val$item;
            this.f48763b = val$pos;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54573g(this.f48762a, this.f48763b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$a0 */
    public class a0 implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48765a;

        /* renamed from: b */
        public final /* synthetic */ int f48766b;

        public a0(final TopicReply val$reply, final int val$positon) {
            this.f48765a = val$reply;
            this.f48766b = val$positon;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            C14176h0.this.m54686s(this.f48765a, null, attachmentView, null, null, this.f48766b);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48768a;

        /* renamed from: b */
        public final /* synthetic */ int f48769b;

        public b(final TopicReply val$reply, final int val$position) {
            this.f48768a = val$reply;
            this.f48769b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54567a(this.f48768a, this.f48769b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$b0 */
    public class b0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48771a;

        public b0(final TopicReply val$reply) {
            this.f48771a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54579m(this.f48771a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$c */
    public class c implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48773a;

        /* renamed from: b */
        public final /* synthetic */ TextView f48774b;

        /* renamed from: c */
        public final /* synthetic */ View f48775c;

        /* renamed from: d */
        public final /* synthetic */ int f48776d;

        public c(final TopicReply val$reply, final TextView val$tvReplyContent, final View val$viewCover, final int val$position) {
            this.f48773a = val$reply;
            this.f48774b = val$tvReplyContent;
            this.f48775c = val$viewCover;
            this.f48776d = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C14176h0.this.m54686s(this.f48773a, null, this.f48774b, null, this.f48775c, this.f48776d);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$c0 */
    public class c0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48778a;

        public c0(final TopicReply val$reply) {
            this.f48778a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54572f(this.f48778a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$d */
    public class d implements C26101g.d {

        /* renamed from: a */
        public final /* synthetic */ TextView f48780a;

        public d(final TextView val$tvReplyContent) {
            this.f48780a = val$tvReplyContent;
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            if (this.f48780a.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C23366y.m93668b(C14176h0.this.f150820a, link);
            }
            this.f48780a.setTag(C25727R.id.tag_on_long_clicked, null);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$e */
    public class e implements C26101g.d {

        /* renamed from: a */
        public final /* synthetic */ TextView f48782a;

        public e(final TextView val$tvReplyContent) {
            this.f48782a = val$tvReplyContent;
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            if (this.f48782a.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C23366y.m93668b(C14176h0.this.f150820a, link);
            }
            this.f48782a.setTag(C25727R.id.tag_on_long_clicked, null);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$f */
    public class f extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f48784a;

        public f(final AtToInfo val$info) {
            this.f48784a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54578l(this.f48784a.getUid(), this.f48784a.getPuid());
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
    /* renamed from: com.chaoxing.mobile.group.h0$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48786a;

        /* renamed from: b */
        public final /* synthetic */ int f48787b;

        public g(final TopicReply val$reply, final int val$position) {
            this.f48786a = val$reply;
            this.f48787b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54567a(this.f48786a, this.f48787b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$h */
    public class h implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f48789a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48790b;

        /* renamed from: c */
        public final /* synthetic */ int f48791c;

        public h(final List val$topicImages, final TopicReply val$reply, final int val$position) {
            this.f48789a = val$topicImages;
            this.f48790b = val$reply;
            this.f48791c = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            C14176h0.this.m54687t(this.f48789a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            C14176h0.this.m54686s(this.f48790b, null, view, topicImage, null, this.f48791c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$i */
    public class i implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f48793a;

        public i(final View val$viewCover) {
            this.f48793a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f48793a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48795a;

        /* renamed from: b */
        public final /* synthetic */ View f48796b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f48797c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f48798d;

        public j(final PopupWindow val$pw, final View val$viewContent, final TopicReply val$reply, final TopicImage val$topicImage) {
            this.f48795a = val$pw;
            this.f48796b = val$viewContent;
            this.f48797c = val$reply;
            this.f48798d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f48795a.dismiss();
            View view2 = this.f48796b;
            if (view2 instanceof TextView) {
                C32778a.m133243c(C14176h0.this.f150820a).m133251i(ClipData.newPlainText(null, this.f48797c.getContent()));
                C6518a.m23605j(C14176h0.this.f150820a, C8207R.string.copy_success_tip).m23623s();
            } else if (view2 instanceof ImageView) {
                TopicImage topicImage = this.f48798d;
                if (topicImage != null) {
                    C17351f.m67371g(C14176h0.this.f150820a, topicImage.getImgUrl());
                }
            } else if (view2 instanceof AttachmentView) {
                C17351f.m67369e(C14176h0.this.f150820a, ((AttachmentView) view2).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48800a;

        public k(final TopicReply val$item) {
            this.f48800a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (this.f48800a.getIsAnonymous() != 1) {
                C14176h0.this.f48750d.mo54578l(this.f48800a.getCreater_id() + "", this.f48800a.getCreaterPuid() + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48802a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48803b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f48804c;

        /* renamed from: d */
        public final /* synthetic */ int f48805d;

        public l(final PopupWindow val$pw, final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f48802a = val$pw;
            this.f48803b = val$reply;
            this.f48804c = val$parentReply;
            this.f48805d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f48802a.dismiss();
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54575i(this.f48803b, this.f48804c, this.f48805d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48807a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48808b;

        public m(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f48807a = val$pw;
            this.f48808b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f48807a.dismiss();
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54582p(this.f48808b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48810a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48811b;

        public n(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f48810a = val$pw;
            this.f48811b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f48810a.dismiss();
            C14176h0.this.m54681n(this.f48811b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$o */
    public class o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48813a;

        /* renamed from: b */
        public final /* synthetic */ View f48814b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f48815c;

        public o(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f48813a = val$pw;
            this.f48814b = val$viewContent;
            this.f48815c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f48813a.dismiss();
            View view = this.f48814b;
            if (view instanceof ImageView) {
                C17351f.m67382r(C14176h0.this.f150820a, this.f48815c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(C14176h0.this.f150820a, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$p */
    public class p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48817a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48818b;

        public p(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f48817a = val$pw;
            this.f48818b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f48817a.dismiss();
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54568b(this.f48818b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$q */
    public class q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f48820a;

        public q(final CustomerDialog val$cd) {
            this.f48820a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f48820a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$r */
    public class r implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48822a;

        public r(final TopicReply val$reply) {
            this.f48822a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54570d(this.f48822a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.h0$s */
    public class s implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48824a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f48825b;

        public s(final TopicReply val$reply, final BaseViewHolder val$baseViewHolder) {
            this.f48824a = val$reply;
            this.f48825b = val$baseViewHolder;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean friends) {
            C14176h0.this.m54676W(this.f48824a, this.f48825b, friends.booleanValue());
            C14176h0.this.m54666M(this.f48824a, this.f48825b);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$t */
    public class t implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48827a;

        public t(final TopicReply val$reply) {
            this.f48827a = val$reply;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x004c  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean m54700a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = 1;
            if (!C14176h0.this.f48749c.m98821i0(this.f48827a.getCreater_id() + "")) {
                if (!C14176h0.this.f48749c.m98822j0(this.f48827a.getCreaterPuid() + "")) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            }
            TopicReply topicReply = this.f48827a;
            if (z11) {
                i11 = 2;
            }
            topicReply.setAttentionStatus(i11);
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM54700a = m54700a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM54700a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$u */
    public class u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48829a;

        public u(final TopicReply val$reply) {
            this.f48829a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54571e(this.f48829a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$v */
    public class v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48831a;

        /* renamed from: b */
        public final /* synthetic */ int f48832b;

        /* renamed from: c */
        public final /* synthetic */ ImageView f48833c;

        public v(final TopicReply val$item, final int val$position, final ImageView val$icScreen) {
            this.f48831a = val$item;
            this.f48832b = val$position;
            this.f48833c = val$icScreen;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            boolean zBooleanValue;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14176h0.this.f48760n.get(Long.valueOf(this.f48831a.getId())) == null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = ((Boolean) C14176h0.this.f48760n.get(Long.valueOf(this.f48831a.getId()))).booleanValue();
            }
            C14176h0.this.f48760n.put(Long.valueOf(this.f48831a.getId()), Boolean.valueOf(!zBooleanValue));
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54585s(this.f48832b, this.f48831a, !zBooleanValue);
                C14176h0.this.m54664K(this.f48833c, !zBooleanValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$w */
    public class w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48835a;

        /* renamed from: b */
        public final /* synthetic */ int f48836b;

        public w(final TopicReply val$item, final int val$position) {
            this.f48835a = val$item;
            this.f48836b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C14176h0.this.f48750d.mo54567a(this.f48835a, this.f48836b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$x */
    public class x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48838a;

        /* renamed from: b */
        public final /* synthetic */ int f48839b;

        public x(final TopicReply val$item, final int val$position) {
            this.f48838a = val$item;
            this.f48839b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C14176h0.this.f48750d.mo54567a(this.f48838a, this.f48839b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$y */
    public class y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48841a;

        /* renamed from: b */
        public final /* synthetic */ int f48842b;

        public y(final TopicReply val$item, final int val$position) {
            this.f48841a = val$item;
            this.f48842b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C14176h0.this.f48750d.mo54567a(this.f48841a, this.f48842b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.h0$z */
    public class z implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48844a;

        /* renamed from: b */
        public final /* synthetic */ int f48845b;

        public z(final TopicReply val$item, final int val$position) {
            this.f48844a = val$item;
            this.f48845b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C14176h0.this.f48750d != null) {
                C14176h0.this.f48750d.mo54567a(this.f48844a, this.f48845b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 1;
    }

    /* renamed from: p */
    public int m54683p() {
        for (int i11 = 0; i11 < this.f150821b.size(); i11++) {
            Parcelable parcelable = (Parcelable) this.f150821b.get(i11);
            if (parcelable instanceof TopicReply) {
                long id2 = ((TopicReply) parcelable).getId();
                if (this.f48760n.get(Long.valueOf(id2)) != null && this.f48760n.get(Long.valueOf(id2)).booleanValue()) {
                    return i11;
                }
            }
        }
        return -1;
    }

    /* renamed from: A */
    public final void m54654A(final TopicReply item, Topic topic, final int pos) {
        this.f48757k.setVisibility(8);
        this.f48757k.setText("");
        ScoreItem score = item.getScore();
        if (score != null) {
            if (score.getAvg_score() != 0.0d) {
                if (AccountManager.m97946E().m97969F().getUid().equals(item.getCreater_id() + "")) {
                    this.f48757k.setVisibility(0);
                }
                String strValueOf = String.valueOf(score.getAvg_score());
                if (strValueOf.endsWith(".0")) {
                    strValueOf = strValueOf.substring(0, strValueOf.indexOf(".0"));
                }
                this.f48757k.setText(score.getAvg_score() != 0.0d ? strValueOf : "");
                if (score.getMy_score() != 0.0f) {
                    this.f48757k.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_marked), (Drawable) null, (Drawable) null, (Drawable) null);
                } else {
                    this.f48757k.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
                }
            } else {
                this.f48757k.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
        if (topic.getUserAuth() == null || topic.getGroup() == null || topic.getGroup().getIsShowPrice() != 1 || topic.getUserAuth().getOperationAuth().getScoreSet() != 1) {
            return;
        }
        this.f48757k.setVisibility(0);
        this.f48757k.setOnClickListener(new a(item, pos));
    }

    /* renamed from: C */
    public final void m54656C(final TopicReply reply, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.btnPraise);
        if (reply.getIsPraise() == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        textView.setText(reply.getShowSpraisecount());
        textView.setOnClickListener(new c0(reply));
    }

    /* renamed from: E */
    public void m54658E(int replyMeId) {
        this.f48755i = replyMeId;
    }

    /* renamed from: F */
    public final void m54659F(final TopicReply reply, BaseViewHolder baseViewHolder, int position) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        ((ReplyItemView) baseViewHolder.m18688t(C8207R.id.vReplyContent)).setTopicReply(reply);
        if ((reply.getAtTo() == null || reply.getAtTo().isEmpty()) && C26117w.m106865q(reply.getContent())) {
            textView.setVisibility(8);
            textView.setText("");
            textView.setOnClickListener(null);
            textView.setOnLongClickListener(null);
            return;
        }
        try {
            View viewM18688t = baseViewHolder.m18688t(C8207R.id.viewCover);
            m54660G(reply, baseViewHolder);
            textView.setOnClickListener(new b(reply, position));
            textView.setOnLongClickListener(new c(reply, textView, viewM18688t, position));
            textView.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public final void m54661H(TopicReply reply, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyTime);
        textView.setText(C26119y.m106920f(reply.getCreate_time()));
        if (System.currentTimeMillis() - reply.getCreate_time() > 360000) {
            textView.setTextColor(Color.parseColor("#FF999999"));
        } else {
            textView.setTextColor(Color.parseColor("#FFFF3333"));
        }
    }

    /* renamed from: I */
    public void m54662I(boolean screenShowOrHide) {
        this.f48761o = screenShowOrHide;
    }

    /* renamed from: J */
    public void m54663J(long replyId, boolean check) {
        this.f48760n.clear();
        this.f48760n.put(Long.valueOf(replyId), Boolean.valueOf(check));
    }

    /* renamed from: L */
    public void m54665L(String searchContent) {
        this.f48751e = searchContent;
    }

    /* renamed from: N */
    public void m54667N(int margin, BaseViewHolder baseViewHolder) {
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.m18688t(C8207R.id.rlTag);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) relativeLayout.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(this.f150820a, margin);
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        baseViewHolder.m18688t(C8207R.id.tvOrganization).setPadding(0, 0, iM23592a, 0);
        marginLayoutParams.leftMargin = -iM23592a;
        relativeLayout.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: O */
    public void m54668O(TopicReply topicReply, BaseViewHolder baseViewHolder) {
        baseViewHolder.m18688t(C8207R.id.tvTopTag).setVisibility(topicReply.getTop() == 1 ? 0 : 8);
    }

    /* renamed from: P */
    public void m54669P(Topic topic) {
        this.f48756j = topic;
    }

    /* renamed from: Q */
    public final void m54670Q(BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvAuthor);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvFloor);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.item_topic_main_reply);
        if (textView == null || textView2 == null || textView3 == null || viewM18688t == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("来自");
        sb2.append(textView.getText());
        sb2.append(textView2.getText());
        sb2.append(textView3.getText());
        viewM18688t.setContentDescription(sb2);
    }

    /* renamed from: R */
    public void m54671R(InterfaceC14165e topicReplyListener) {
        this.f48750d = topicReplyListener;
    }

    /* renamed from: S */
    public final void m54672S(TopicReply reply, BaseViewHolder baseViewHolder) {
        ((StatisUserDataView) baseViewHolder.m18688t(C8207R.id.userFlower)).setVisibility(8);
    }

    /* renamed from: U */
    public final void m54674U(BaseViewHolder holder, final TopicReply item) {
        if (item == null || item.getUserTitles() == null) {
            return;
        }
        List<UserTitle> userTitles = item.getUserTitles();
        if (userTitles.size() == 1) {
            m54673T((ImageView) holder.m18688t(C8207R.id.userTitle), userTitles.get(0));
        } else if (userTitles.size() > 1) {
            m54673T((ImageView) holder.m18688t(C8207R.id.userTitle), userTitles.get(0));
            m54673T((ImageView) holder.m18688t(C8207R.id.userTitles), userTitles.get(1));
        } else {
            holder.m18688t(C8207R.id.userTitle).setVisibility(8);
            holder.m18688t(C8207R.id.userTitles).setVisibility(8);
        }
    }

    /* renamed from: V */
    public final void m54675V(boolean isShow, final TopicReply reply, int attachmentsSize) {
        if (!isShow) {
            this.f48759m.setVisibility(8);
            return;
        }
        this.f48759m.setVisibility(0);
        if (reply.isAttachmentFold()) {
            this.f48759m.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_more_atts), (Drawable) null, this.f150820a.getResources().getDrawable(C8207R.drawable.blue_ic_up_reply), (Drawable) null);
        } else {
            this.f48759m.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_more_atts), (Drawable) null, this.f150820a.getResources().getDrawable(C8207R.drawable.blue_ic_down_reply), (Drawable) null);
        }
        this.f48759m.setText("共" + attachmentsSize + "个附件");
    }

    /* renamed from: W */
    public final void m54676W(TopicReply reply, BaseViewHolder baseViewHolder, boolean friends) {
        baseViewHolder.m18655C(C8207R.id.btnFriends, !friends);
        baseViewHolder.m18688t(C8207R.id.btnFriends).setOnClickListener(new u(reply));
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_topic_main_reply;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int position) throws Resources.NotFoundException {
        this.f48749c = C24207u.m98746M(this.f150820a);
        this.f48753g = LayoutInflater.from(this.f150820a);
        m54690w((TopicReply) parcelable, baseViewHolder, position);
    }

    /* renamed from: o */
    public final void m54682o(final TopicReply reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f150820a);
        customerDialog.m24858C(this.f150820a.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new q(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new r(reply));
        customerDialog.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0122  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m54686s(final TopicReply reply, final TopicReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        TopicReply topicReply;
        ReplyAuth replyAuth;
        ReplyAuth replyAuth2;
        View viewInflate = this.f48753g.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f150820a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new i(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(C8207R.string.topiclist_code_Copy);
        button.setOnClickListener(new j(popupWindow, viewContent, reply, topicImage));
        Topic topic = this.f48756j;
        if (topic != null) {
            UserAuth userAuth = topic.getUserAuth();
            this.f48752f = userAuth.getReplyAuth();
            this.f48754h = userAuth.getOperationAuth();
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth2 = this.f48752f) != null && replyAuth2.getDelete() == 1);
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (C26117w.m106852d(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth = this.f48752f) != null && replyAuth.getUpdate() == 1)) {
                View viewInflate2 = this.f48753g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                viewInflate2.findViewById(C8207R.id.show_divler);
                linearLayout.addView(viewInflate2);
                button2.setText(C8207R.string.topiclist_code_Edit);
                topicReply = reply;
                button2.setOnClickListener(new l(popupWindow, topicReply, parentReply, position));
            } else {
                topicReply = reply;
            }
        }
        ReplyAuth replyAuth3 = this.f48752f;
        if (replyAuth3 != null) {
            if (replyAuth3.getTopSet() == 1 && parentReply == null) {
                View viewInflate3 = this.f48753g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                linearLayout.addView(viewInflate3);
                viewInflate3.findViewById(C8207R.id.show_divler);
                Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
                int top2 = topicReply.getTop();
                if (top2 == 0) {
                    button3.setText(this.f150820a.getString(C8207R.string.topic_Top));
                } else if (top2 == 1) {
                    button3.setText(this.f150820a.getString(C8207R.string.topic_Unpin));
                }
                button3.setOnClickListener(new m(popupWindow, topicReply));
            }
        }
        if (z11) {
            View viewInflate4 = this.f48753g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            viewInflate4.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate4);
            button4.setText(C25727R.string.common_delete);
            button4.setOnClickListener(new n(popupWindow, topicReply));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate5 = this.f48753g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate5);
            button5.setText(this.f150820a.getString(C8207R.string.forward_shard));
            button5.setOnClickListener(new o(popupWindow, viewContent, topicImage));
        }
        View viewInflate6 = this.f48753g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button6 = (Button) viewInflate6.findViewById(C8207R.id.btn1);
        button6.setText(this.f150820a.getString(C8207R.string.topic_Report));
        viewInflate6.findViewById(C8207R.id.show_divler);
        button6.setOnClickListener(new p(popupWindow, topicReply));
        if (!C26117w.m106852d(topicReply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (!C26117w.m106852d(topicReply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                linearLayout.addView(viewInflate6);
            }
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (viewContent != null) {
            viewContent.getGlobalVisibleRect(rect);
            int width = C6515e.m23597b(C6515e.m23600e(this.f150820a)).getWidth();
            int iM23592a = (int) C6514d.m23592a(this.f150820a, 15.0f);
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
            if (viewCover != null) {
                viewCover.setVisibility(0);
            }
            C6778g.m24682d().m24684b(popupWindow);
            if (this.f48750d == null || !popupWindow.isShowing()) {
                return;
            }
            this.f48750d.mo54565F(popupWindow);
        }
    }

    /* renamed from: v */
    public final void m54689v(final TopicReply reply, BaseViewHolder baseViewHolder, int positon) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.attachmentLayout);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_fj_fold);
        this.f48759m = textView;
        textView.setVisibility(8);
        if (reply.getAttachment() == null || reply.getAttachment().isEmpty()) {
            attachmentViewLayout.setVisibility(8);
            return;
        }
        baseViewHolder.m18688t(C8207R.id.viewCover);
        List<Attachment> attachment = reply.getAttachment();
        attachmentViewLayout.setShowTailView(false);
        if (reply.isAttachmentFold()) {
            m54675V(true, reply, attachment.size());
            attachmentViewLayout.setAttachmentList(attachment);
        } else if (attachment == null || attachment.size() <= 1) {
            m54675V(false, reply, 0);
            attachmentViewLayout.setAttachmentList(attachment);
        } else {
            m54675V(true, reply, attachment.size());
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment.get(0));
            attachmentViewLayout.setAttachmentList(arrayList);
        }
        attachmentViewLayout.setOnItemLongClickListener(new a0(reply, positon));
        attachmentViewLayout.setVisibility(0);
        this.f48759m.setOnClickListener(new b0(reply));
    }

    /* renamed from: w */
    public void m54690w(final TopicReply item, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        Group group;
        String strM98815b0;
        TopicReply topicReply;
        baseViewHolder.m18679a0(C8207R.id.topline, false);
        baseViewHolder.m18679a0(C8207R.id.bottomline, false);
        baseViewHolder.m18679a0(C8207R.id.ivMark, true);
        this.f48757k = (TextView) baseViewHolder.m18688t(C8207R.id.ivMark);
        List<T> list = this.f150821b;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.f150821b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    topicReply = null;
                    break;
                }
                Parcelable parcelable = (Parcelable) it.next();
                if (parcelable instanceof TopicReply) {
                    topicReply = (TopicReply) parcelable;
                    break;
                }
            }
            if (topicReply == null || topicReply.getId() != item.getId()) {
                baseViewHolder.m18679a0(C8207R.id.topline, true);
            } else {
                baseViewHolder.m18679a0(C8207R.id.topline, false);
            }
            List<T> list2 = this.f150821b;
            Parcelable parcelable2 = (Parcelable) list2.get(list2.size() - 1);
            if (parcelable2 instanceof TopicReply) {
                if (((TopicReply) parcelable2).getId() == item.getId()) {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, true);
                } else {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, false);
                }
            }
        }
        C26119y.m106942q(this.f150820a, item.getPhoto(), (ImageView) baseViewHolder.m18688t(C8207R.id.ivAvatar), C25727R.drawable.icon_user_head_portrait);
        baseViewHolder.m18688t(C8207R.id.ivAvatar).setOnClickListener(new k(item));
        m54674U(baseViewHolder, item);
        if (this.f48749c != null) {
            if (item.getCreaterPuid() != 0) {
                strM98815b0 = this.f48749c.m98813Z(item.getCreaterPuid() + "", item.getCreater_name());
            } else {
                strM98815b0 = this.f48749c.m98815b0(item.getCreater_id() + "", item.getCreater_name());
            }
            m54655B(baseViewHolder, strM98815b0);
        } else {
            m54655B(baseViewHolder, item.getCreater_name());
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvOrganization);
        if (C26117w.m106867s(item.getCreaterFacility()) || C26117w.m106852d("超星集团", item.getCreaterFacility()) || (group = this.f48758l) == null || group.getIsShowCompanyValue() != 1) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(item.getCreaterFacility());
        }
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.m18688t(C8207R.id.ll_screen);
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.iv_screen);
        if (this.f48761o) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        m54664K(imageView, this.f48760n.get(Long.valueOf(item.getId())) == null ? false : this.f48760n.get(Long.valueOf(item.getId())).booleanValue());
        linearLayout.setOnClickListener(new v(item, position, imageView));
        m54672S(item, baseViewHolder);
        m54691x(item, baseViewHolder);
        Group group2 = this.f48758l;
        if (group2 == null || group2.getGroupAuth() == null || this.f48758l.getGroupAuth().getShowReplyByClass() != 1 || !TextUtils.equals(this.f48756j.getTags(), C14531c.a.f50189c)) {
            baseViewHolder.m18675W(C8207R.id.tvFloor, item.getFloor());
        } else {
            baseViewHolder.m18688t(C8207R.id.tvFloor).setVisibility(8);
        }
        m54661H(item, baseViewHolder);
        m54656C(item, baseViewHolder);
        Topic topic = this.f48756j;
        if (topic != null) {
            m54654A(item, topic, position);
        }
        baseViewHolder.m18688t(C8207R.id.btnReply).setOnClickListener(new w(item, position));
        baseViewHolder.m18688t(C8207R.id.rlReply).setOnClickListener(new x(item, position));
        baseViewHolder.m18688t(C8207R.id.rlReplyHeader).setOnClickListener(new y(item, position));
        m54659F(item, baseViewHolder, position);
        m54657D(item, baseViewHolder, position);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyEditTip);
        if (C26117w.m106865q(item.getUpdateText())) {
            textView2.setVisibility(8);
            textView2.setText("");
        } else {
            textView2.setText(item.getUpdateText());
            textView2.setVisibility(0);
        }
        baseViewHolder.m18679a0(C8207R.id.viewCover, false);
        baseViewHolder.m18685q().setOnClickListener(new z(item, position));
        m54689v(item, baseViewHolder, position);
        m54670Q(baseViewHolder);
    }

    /* renamed from: y */
    public void m54692y(Group pGroupInfo) {
        this.f48758l = pGroupInfo;
    }

    /* renamed from: z */
    public final void m54693z(final TopicReply reply, BaseViewHolder baseViewHolder) {
        int manager;
        Topic topic = this.f48756j;
        if (topic == null) {
            return;
        }
        Group group = topic.getGroup();
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_role);
        if (group == null) {
            textView.setVisibility(8);
            return;
        }
        if (group.getShowManager() != 1) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        List<ManagersBean> managers = group.getManagers();
        if (managers == null || managers.isEmpty()) {
            manager = 0;
        } else {
            int createrPuid = reply.getCreaterPuid();
            for (ManagersBean managersBean : managers) {
                if (TextUtils.equals(createrPuid + "", managersBean.getPuid())) {
                    manager = managersBean.getManager();
                    break;
                }
            }
            manager = 0;
        }
        if (manager == 5) {
            textView.setText(this.f150820a.getString(C8207R.string.topiclist_code_Owner));
            textView.setBackgroundResource(C8207R.drawable.radius_0099ff_bl_br_3dp);
            textView.setVisibility(0);
        } else {
            if (manager != 1) {
                textView.setVisibility(8);
                return;
            }
            textView.setText(this.f150820a.getString(C8207R.string.topiclist_code_Admin));
            textView.setBackgroundResource(C8207R.drawable.radius_ff9500_bl_br_3dp);
            textView.setVisibility(0);
        }
    }

    /* renamed from: B */
    public final void m54655B(BaseViewHolder holder, String content) {
        if (!C26117w.m106865q(content)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            C26117w.m106863o(spannableStringBuilder, this.f48751e, Color.parseColor(WheelView.f45509w));
            holder.m18675W(C8207R.id.tvAuthor, SmileUtils.getSmiledText(this.f150820a, spannableStringBuilder));
        }
    }

    /* renamed from: D */
    public final void m54657D(final TopicReply reply, BaseViewHolder baseViewHolder, int position) {
        List<TopicImage> img_data = reply.getImg_data();
        ReplyItemImageLayout replyItemImageLayout = (ReplyItemImageLayout) baseViewHolder.m18688t(C8207R.id.ll_ReplyImage);
        if (img_data != null && !img_data.isEmpty()) {
            replyItemImageLayout.setVisibility(0);
            replyItemImageLayout.setData(img_data);
            replyItemImageLayout.setOnClickListener(new g(reply, position));
            replyItemImageLayout.setOnClickAndLongClickListener(new h(img_data, reply, position));
            return;
        }
        replyItemImageLayout.setVisibility(8);
    }

    /* renamed from: G */
    public final void m54660G(TopicReply reply, BaseViewHolder baseViewHolder) {
        if (reply.getContent() == null) {
            reply.setContent("");
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        List<AtToInfo> atTo = reply.getAtTo();
        if (atTo != null && !atTo.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reply.getContent());
            m54688u(spannableStringBuilder, atTo);
            SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f48751e, Color.parseColor(WheelView.f45509w));
            textView.setText(spannableStringBuilderM106863o);
            C26101g.m106626d(spannableStringBuilderM106863o, new e(textView), null);
            Spannable smiledText = SmileUtils.getSmiledText(this.f150820a, spannableStringBuilderM106863o);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(smiledText);
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(reply.getContent());
        C26117w.m106863o(spannableStringBuilder2, this.f48751e, Color.parseColor(WheelView.f45509w));
        C26101g.m106626d(spannableStringBuilder2, new d(textView), null);
        Spannable smiledText2 = SmileUtils.getSmiledText(this.f150820a, spannableStringBuilder2);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(smiledText2);
    }

    /* renamed from: K */
    public final void m54664K(ImageView icScreen, boolean state) {
        icScreen.setSelected(state);
    }

    /* renamed from: M */
    public final void m54666M(final TopicReply item, BaseViewHolder baseViewHolder) {
        m54693z(item, baseViewHolder);
        m54668O(item, baseViewHolder);
    }

    /* renamed from: T */
    public final void m54673T(ImageView view, UserTitle userTitle) {
        if (!C26117w.m106867s(userTitle.getLogo())) {
            view.setVisibility(0);
            if (userTitle.getHeight() > 0 && userTitle.getWidth() > 0) {
                int width = (int) ((userTitle.getWidth() / userTitle.getHeight()) * C6514d.m23592a(this.f150820a, 18.0f));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = width;
                view.setLayoutParams(layoutParams);
                C26119y.m106942q(this.f150820a, userTitle.getLogo(), view, C25727R.drawable.icon_user_head_portrait);
                return;
            }
            view.setVisibility(8);
            return;
        }
        view.setVisibility(8);
    }

    /* renamed from: n */
    public void m54681n(final TopicReply reply) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        Group group = this.f48758l;
        if (group != null && group.getGroupAuth() != null) {
            if (this.f48758l.getGroupAuth().getShowDelReason() == 1) {
                if (!TextUtils.equals(puid, reply.getCreaterPuid() + "")) {
                    InterfaceC14165e interfaceC14165e = this.f48750d;
                    if (interfaceC14165e != null) {
                        interfaceC14165e.mo54580n(reply);
                        return;
                    }
                    return;
                }
            }
            m54682o(reply);
            return;
        }
        m54682o(reply);
    }

    /* renamed from: r */
    public final void m54685r(TopicReply reply, BaseViewHolder baseViewHolder) {
        C40496a.m164887c().m31224b(new t(reply), f48748q).mo31205b(new s(reply, baseViewHolder));
    }

    /* renamed from: t */
    public final void m54687t(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f150820a, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: u */
    public final void m54688u(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        for (AtToInfo atToInfo : atToList) {
            for (String str : atToInfo.getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    ss2.setSpan(new f(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }

    /* renamed from: x */
    public final void m54691x(final TopicReply reply, BaseViewHolder baseViewHolder) {
        if (reply.getIsAnonymous() == 1) {
            baseViewHolder.m18655C(C8207R.id.btnFriends, false);
            m54666M(reply, baseViewHolder);
            return;
        }
        if (this.f48749c == null) {
            return;
        }
        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), reply.getCreater_id() + "")) {
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), reply.getCreaterPuid() + "")) {
                m54685r(reply, baseViewHolder);
                return;
            }
        }
        baseViewHolder.m18655C(C8207R.id.btnFriends, false);
        m54666M(reply, baseViewHolder);
    }

    /* renamed from: q */
    public void m54684q() {
    }
}
