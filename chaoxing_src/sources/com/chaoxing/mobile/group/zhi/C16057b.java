package com.chaoxing.mobile.group.zhi;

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
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import bi.C2979d;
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
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1099xu.AbstractC41484a;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.zhi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16057b extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: j */
    public static final long f57402j = 360000;

    /* renamed from: c */
    public InterfaceC16056a f57403c;

    /* renamed from: d */
    public String f57404d;

    /* renamed from: e */
    public ReplyAuth f57405e;

    /* renamed from: f */
    public LayoutInflater f57406f;

    /* renamed from: g */
    public int f57407g;

    /* renamed from: h */
    public UserAuth f57408h;

    /* renamed from: i */
    public Map<Long, Boolean> f57409i = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.b$a */
    public class a implements C26101g.d {
        public a() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(C16057b.this.f150820a, link);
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
    /* renamed from: com.chaoxing.mobile.group.zhi.b$b */
    public class b implements C26101g.d {

        /* renamed from: a */
        public final /* synthetic */ TextView f57411a;

        public b(final TextView val$tvReplyContent) {
            this.f57411a = val$tvReplyContent;
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            if (this.f57411a.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C23366y.m93668b(C16057b.this.f150820a, link);
            }
            this.f57411a.setTag(C25727R.id.tag_on_long_clicked, null);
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
    /* renamed from: com.chaoxing.mobile.group.zhi.b$c */
    public class c implements C26101g.d {

        /* renamed from: a */
        public final /* synthetic */ TextView f57413a;

        public c(final TextView val$tvReplyContent) {
            this.f57413a = val$tvReplyContent;
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            if (this.f57413a.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C23366y.m93668b(C16057b.this.f150820a, link);
            }
            this.f57413a.setTag(C25727R.id.tag_on_long_clicked, null);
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
    /* renamed from: com.chaoxing.mobile.group.zhi.b$d */
    public class d extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f57415a;

        public d(final AtToInfo val$info) {
            this.f57415a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62140l(this.f57415a.getUid(), this.f57415a.getPuid());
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
    /* renamed from: com.chaoxing.mobile.group.zhi.b$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57417a;

        /* renamed from: b */
        public final /* synthetic */ int f57418b;

        public e(final ReplyInfoBean val$reply, final int val$position) {
            this.f57417a = val$reply;
            this.f57418b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62130b(this.f57417a, this.f57418b, false, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.b$f */
    public class f implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f57420a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57421b;

        /* renamed from: c */
        public final /* synthetic */ int f57422c;

        public f(final List val$topicImages, final ReplyInfoBean val$reply, final int val$position) {
            this.f57420a = val$topicImages;
            this.f57421b = val$reply;
            this.f57422c = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            C16057b.this.m62162m(this.f57420a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            C16057b.this.m62170l(this.f57421b, null, view, topicImage, null, this.f57422c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.b$g */
    public class g implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f57424a;

        public g(final View val$viewCover) {
            this.f57424a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f57424a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57426a;

        /* renamed from: b */
        public final /* synthetic */ View f57427b;

        /* renamed from: c */
        public final /* synthetic */ ReplyInfoBean f57428c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f57429d;

        public h(final PopupWindow val$pw, final View val$viewContent, final ReplyInfoBean val$reply, final TopicImage val$topicImage) {
            this.f57426a = val$pw;
            this.f57427b = val$viewContent;
            this.f57428c = val$reply;
            this.f57429d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f57426a.dismiss();
            View view2 = this.f57427b;
            if (view2 instanceof TextView) {
                C32778a.m133243c(C16057b.this.f150820a).m133251i(ClipData.newPlainText(null, this.f57428c.getContent()));
                C6518a.m23605j(C16057b.this.f150820a, C8207R.string.copy_success_tip).m23623s();
            } else if (view2 instanceof ImageView) {
                TopicImage topicImage = this.f57429d;
                if (topicImage != null) {
                    C17351f.m67371g(C16057b.this.f150820a, topicImage.getImgUrl());
                }
            } else if (view2 instanceof AttachmentView) {
                C17351f.m67369e(C16057b.this.f150820a, ((AttachmentView) view2).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57431a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57432b;

        /* renamed from: c */
        public final /* synthetic */ ReplyInfoBean f57433c;

        /* renamed from: d */
        public final /* synthetic */ int f57434d;

        public i(final PopupWindow val$pw, final ReplyInfoBean val$reply, final ReplyInfoBean val$parentReply, final int val$position) {
            this.f57431a = val$pw;
            this.f57432b = val$reply;
            this.f57433c = val$parentReply;
            this.f57434d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57431a.dismiss();
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62133e(this.f57432b, this.f57433c, this.f57434d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57436a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57437b;

        public j(final PopupWindow val$pw, final ReplyInfoBean val$reply) {
            this.f57436a = val$pw;
            this.f57437b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f57436a.dismiss();
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62132d(this.f57437b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57439a;

        public k(final ReplyInfoBean val$item) {
            this.f57439a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C16057b.this.f57403c.mo62140l("", this.f57439a.getCreatorPuid() + "");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57441a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57442b;

        public l(final PopupWindow val$pw, final ReplyInfoBean val$reply) {
            this.f57441a = val$pw;
            this.f57442b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57441a.dismiss();
            C16057b.this.m62167i(this.f57442b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57444a;

        /* renamed from: b */
        public final /* synthetic */ View f57445b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f57446c;

        public m(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f57444a = val$pw;
            this.f57445b = val$viewContent;
            this.f57446c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57444a.dismiss();
            View view = this.f57445b;
            if (view instanceof ImageView) {
                C17351f.m67382r(C16057b.this.f150820a, this.f57446c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(C16057b.this.f150820a, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57448a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57449b;

        public n(final PopupWindow val$pw, final ReplyInfoBean val$reply) {
            this.f57448a = val$pw;
            this.f57449b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f57448a.dismiss();
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62142n(this.f57449b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.b$o */
    public class o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f57451a;

        public o(final CustomerDialog val$cd) {
            this.f57451a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f57451a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.b$p */
    public class p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57453a;

        public p(final ReplyInfoBean val$reply) {
            this.f57453a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62136h(this.f57453a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$q */
    public class q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57455a;

        /* renamed from: b */
        public final /* synthetic */ int f57456b;

        public q(final ReplyInfoBean val$item, final int val$position) {
            this.f57455a = val$item;
            this.f57456b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C16057b.this.f57403c.mo62130b(this.f57455a, this.f57456b, false, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$r */
    public class r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57458a;

        /* renamed from: b */
        public final /* synthetic */ int f57459b;

        public r(final ReplyInfoBean val$item, final int val$position) {
            this.f57458a = val$item;
            this.f57459b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C16057b.this.f57403c.mo62130b(this.f57458a, this.f57459b, false, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$s */
    public class s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57461a;

        /* renamed from: b */
        public final /* synthetic */ int f57462b;

        public s(final ReplyInfoBean val$item, final int val$position) {
            this.f57461a = val$item;
            this.f57462b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62130b(this.f57461a, this.f57462b, false, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.b$t */
    public class t implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57464a;

        /* renamed from: b */
        public final /* synthetic */ int f57465b;

        public t(final ReplyInfoBean val$reply, final int val$positon) {
            this.f57464a = val$reply;
            this.f57465b = val$positon;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            C16057b.this.m62170l(this.f57464a, null, attachmentView, null, null, this.f57465b);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$u */
    public class u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57467a;

        public u(final ReplyInfoBean val$reply) {
            this.f57467a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62138j(this.f57467a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$v */
    public class v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57469a;

        /* renamed from: b */
        public final /* synthetic */ int f57470b;

        public v(final ReplyInfoBean val$reply, final int val$position) {
            this.f57469a = val$reply;
            this.f57470b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62130b(this.f57469a, this.f57470b, false, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$w */
    public class w implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57472a;

        /* renamed from: b */
        public final /* synthetic */ TextView f57473b;

        /* renamed from: c */
        public final /* synthetic */ View f57474c;

        /* renamed from: d */
        public final /* synthetic */ int f57475d;

        public w(final ReplyInfoBean val$reply, final TextView val$tvReplyContent, final View val$viewCover, final int val$position) {
            this.f57472a = val$reply;
            this.f57473b = val$tvReplyContent;
            this.f57474c = val$viewCover;
            this.f57475d = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C16057b.this.m62170l(this.f57472a, null, this.f57473b, null, this.f57474c, this.f57475d);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.b$x */
    public class x extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57477a;

        public x(final ReplyInfoBean val$reply) {
            this.f57477a = val$reply;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && C16057b.this.f57403c != null) {
                C16057b.this.f57403c.mo62140l("", this.f57477a.getCommentCreatorPuid() + "");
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

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 1;
    }

    /* renamed from: j */
    public int m62168j() {
        for (int i11 = 0; i11 < this.f150821b.size(); i11++) {
            Parcelable parcelable = (Parcelable) this.f150821b.get(r1.size() - 1);
            if (parcelable instanceof TopicReply) {
                if (this.f57409i.get(Long.valueOf(((TopicReply) parcelable).getId())).booleanValue()) {
                    return i11;
                }
            }
        }
        return -1;
    }

    /* renamed from: A */
    public void m62164A(InterfaceC16056a topicReplyListener) {
        this.f57403c = topicReplyListener;
    }

    /* renamed from: B */
    public void m62165B(UserAuth userAuth) {
        this.f57408h = userAuth;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_topic_main_newreply;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int position) throws Resources.NotFoundException {
        this.f57406f = LayoutInflater.from(this.f150820a);
        m62172p((ReplyInfoBean) parcelable, baseViewHolder, position);
    }

    /* renamed from: i */
    public void m62167i(final ReplyInfoBean reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f150820a);
        customerDialog.m24858C(this.f150820a.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new o(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new p(reply));
        customerDialog.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0118  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m62170l(final ReplyInfoBean reply, final ReplyInfoBean parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        ReplyInfoBean replyInfoBean;
        ReplyAuth replyAuth;
        ReplyAuth replyAuth2;
        View viewInflate = this.f57406f.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f150820a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new g(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(C8207R.string.topiclist_code_Copy);
        button.setOnClickListener(new h(popupWindow, viewContent, reply, topicImage));
        UserAuth userAuth = this.f57408h;
        if (userAuth != null) {
            this.f57405e = userAuth.getReplyAuth();
        }
        if (!C26117w.m106852d(reply.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreatorPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth2 = this.f57405e) != null && replyAuth2.getDelete() == 1);
        }
        if (!C26117w.m106852d(reply.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (C26117w.m106852d(reply.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth = this.f57405e) != null && replyAuth.getUpdate() == 1)) {
                View viewInflate2 = this.f57406f.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                viewInflate2.findViewById(C8207R.id.show_divler);
                linearLayout.addView(viewInflate2);
                button2.setText(C8207R.string.topiclist_code_Edit);
                replyInfoBean = reply;
                button2.setOnClickListener(new i(popupWindow, replyInfoBean, parentReply, position));
            } else {
                replyInfoBean = reply;
            }
        }
        ReplyAuth replyAuth3 = this.f57405e;
        if (replyAuth3 != null) {
            if (replyAuth3.getTopSet() == 1 && parentReply == null) {
                View viewInflate3 = this.f57406f.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                linearLayout.addView(viewInflate3);
                viewInflate3.findViewById(C8207R.id.show_divler);
                Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
                int isTop = replyInfoBean.getIsTop();
                if (isTop == 0) {
                    button3.setText(this.f150820a.getString(C8207R.string.topic_Top));
                } else if (isTop == 1) {
                    button3.setText(this.f150820a.getString(C8207R.string.topic_Unpin));
                }
                button3.setOnClickListener(new j(popupWindow, replyInfoBean));
            }
        }
        if (z11) {
            View viewInflate4 = this.f57406f.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            viewInflate4.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate4);
            button4.setText(C25727R.string.common_delete);
            button4.setOnClickListener(new l(popupWindow, replyInfoBean));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate5 = this.f57406f.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate5);
            button5.setText(this.f150820a.getString(C8207R.string.forward_shard));
            button5.setOnClickListener(new m(popupWindow, viewContent, topicImage));
        }
        View viewInflate6 = this.f57406f.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button6 = (Button) viewInflate6.findViewById(C8207R.id.btn1);
        button6.setText(this.f150820a.getString(C8207R.string.topic_Report));
        viewInflate6.findViewById(C8207R.id.show_divler);
        button6.setOnClickListener(new n(popupWindow, replyInfoBean));
        if (!C26117w.m106852d(replyInfoBean.getDataCreatorPuid() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (!C26117w.m106852d(replyInfoBean.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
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
            if (this.f57403c == null || !popupWindow.isShowing()) {
                return;
            }
            this.f57403c.mo62127F(popupWindow);
        }
    }

    /* renamed from: o */
    public final void m62171o(final ReplyInfoBean reply, BaseViewHolder baseViewHolder, int positon) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.attachmentLayout);
        if (reply.getAttachment() == null || reply.getAttachment().isEmpty()) {
            attachmentViewLayout.setVisibility(8);
            return;
        }
        List<Attachment> attachment = reply.getAttachment();
        attachmentViewLayout.setShowTailView(false);
        attachmentViewLayout.setAttachmentList(attachment);
        attachmentViewLayout.setOnItemLongClickListener(new t(reply, positon));
        attachmentViewLayout.setVisibility(0);
    }

    /* renamed from: p */
    public void m62172p(final ReplyInfoBean item, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        C26119y.m106942q(this.f150820a, item.getCreatorPhoto(), (ImageView) baseViewHolder.m18688t(C8207R.id.ivAvatar), C25727R.drawable.icon_user_head_portrait);
        baseViewHolder.m18688t(C8207R.id.ivAvatar).setOnClickListener(new k(item));
        baseViewHolder.m18675W(C8207R.id.tvAuthor, item.getCreatorName());
        m62178v(item, baseViewHolder);
        m62173q(item, baseViewHolder);
        baseViewHolder.m18688t(C8207R.id.rlReply).setOnClickListener(new q(item, position));
        baseViewHolder.m18688t(C8207R.id.rlReplyHeader).setOnClickListener(new r(item, position));
        m62176t(item, baseViewHolder, position);
        m62174r(item, baseViewHolder, position);
        baseViewHolder.m18679a0(C8207R.id.viewCover, false);
        baseViewHolder.m18685q().setOnClickListener(new s(item, position));
        m62182z(item, baseViewHolder);
        m62171o(item, baseViewHolder, position);
    }

    /* renamed from: q */
    public final void m62173q(final ReplyInfoBean reply, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.btnPraise);
        if (reply.getIsPraise() == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (reply.getPraiseCount() <= 0) {
            textView.setText("");
        } else {
            textView.setText(C2979d.m4410a(reply.getPraiseCount()));
        }
        textView.setOnClickListener(new u(reply));
    }

    /* renamed from: s */
    public void m62175s(int replyMeId) {
        this.f57407g = replyMeId;
    }

    /* renamed from: t */
    public final void m62176t(final ReplyInfoBean reply, BaseViewHolder baseViewHolder, int position) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        if ((reply.getAtTo() == null || reply.getAtTo().isEmpty()) && C26117w.m106865q(reply.getContent())) {
            textView.setVisibility(8);
            textView.setText("");
            textView.setOnClickListener(null);
            textView.setOnLongClickListener(null);
            return;
        }
        try {
            View viewM18688t = baseViewHolder.m18688t(C8207R.id.viewCover);
            if (C26117w.m106867s(reply.getLastLevelUuid())) {
                m62177u(reply, baseViewHolder);
            } else {
                m62181y(reply, baseViewHolder);
            }
            textView.setOnClickListener(new v(reply, position));
            textView.setOnLongClickListener(new w(reply, textView, viewM18688t, position));
            textView.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: v */
    public final void m62178v(ReplyInfoBean reply, BaseViewHolder baseViewHolder) {
        ((TextView) baseViewHolder.m18688t(C8207R.id.tvReplyTime)).setText(C26119y.m106920f(reply.getInsertTime()));
    }

    /* renamed from: w */
    public void m62179w(long replyId, boolean check) {
        this.f57409i.clear();
        this.f57409i.put(Long.valueOf(replyId), Boolean.valueOf(check));
    }

    /* renamed from: x */
    public void m62180x(String searchContent) {
        this.f57404d = searchContent;
    }

    /* renamed from: y */
    public final void m62181y(ReplyInfoBean reply, BaseViewHolder baseViewHolder) {
        String str;
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        String commentCreatorName = reply.getCommentCreatorName();
        if (C26117w.m106867s(reply.getLastLevelUuid())) {
            commentCreatorName = "";
            str = "";
        } else {
            if (reply.getCreatorPuid() == reply.getCommentCreatorPuid()) {
                commentCreatorName = reply.getCreatorName();
            }
            if (C26117w.m106867s(commentCreatorName)) {
                commentCreatorName = "  ";
            }
            str = this.f150820a.getResources().getString(C8207R.string.topiclist_code_reply) + " ";
        }
        String str2 = str + commentCreatorName + ": \n" + reply.getContent() + "  ";
        System.currentTimeMillis();
        reply.getInsertTime();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        spannableStringBuilder.setSpan(new x(reply), str.length(), (str + commentCreatorName).length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), str.length(), (str + commentCreatorName + ": ").length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), (str + commentCreatorName + ": ").length(), str2.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), str2.length(), str2.length(), 17);
        SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f57404d, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilderM106863o, new a(), null);
        if (reply.getAtTo() != null && !reply.getAtTo().isEmpty()) {
            m62163n(spannableStringBuilderM106863o, reply.getAtTo());
        }
        textView.setText(SmileUtils.getSmiledText(this.f150820a, spannableStringBuilderM106863o));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: z */
    public void m62182z(ReplyInfoBean topicReply, BaseViewHolder baseViewHolder) {
        baseViewHolder.m18688t(C8207R.id.tvTopTag).setVisibility(topicReply.getIsTop() == 1 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m62162m(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f150820a, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: n */
    private void m62163n(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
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

    /* renamed from: r */
    public final void m62174r(final ReplyInfoBean reply, BaseViewHolder baseViewHolder, int position) {
        String contentImgs = reply.getContentImgs();
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(contentImgs)) {
            for (String str : contentImgs.split(";")) {
                TopicImage topicImage = new TopicImage();
                topicImage.setImgUrl(str);
                arrayList.add(topicImage);
            }
        }
        ReplyItemImageLayout replyItemImageLayout = (ReplyItemImageLayout) baseViewHolder.m18688t(C8207R.id.ll_ReplyImage);
        if (arrayList.isEmpty()) {
            replyItemImageLayout.setVisibility(8);
            return;
        }
        replyItemImageLayout.setVisibility(0);
        replyItemImageLayout.setData(arrayList);
        replyItemImageLayout.setOnClickListener(new e(reply, position));
        replyItemImageLayout.setOnClickAndLongClickListener(new f(arrayList, reply, position));
    }

    /* renamed from: u */
    public final void m62177u(ReplyInfoBean reply, BaseViewHolder baseViewHolder) {
        if (reply.getContent() == null) {
            reply.setContent("");
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        List<AtToInfo> atTo = reply.getAtTo();
        if (atTo != null && !atTo.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reply.getContent());
            m62163n(spannableStringBuilder, atTo);
            SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f57404d, Color.parseColor("#FFFF0000"));
            textView.setText(spannableStringBuilderM106863o);
            C26101g.m106626d(spannableStringBuilderM106863o, new c(textView), null);
            Spannable smiledText = SmileUtils.getSmiledText(this.f150820a, spannableStringBuilderM106863o);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(smiledText);
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(reply.getContent());
        C26117w.m106863o(spannableStringBuilder2, this.f57404d, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilder2, new b(textView), null);
        Spannable smiledText2 = SmileUtils.getSmiledText(this.f150820a, spannableStringBuilder2);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(smiledText2);
    }

    /* renamed from: k */
    public void m62169k() {
    }
}
