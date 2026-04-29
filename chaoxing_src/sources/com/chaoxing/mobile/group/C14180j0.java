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
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.resource.flower.UserFlower;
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
import java.util.List;
import java.util.concurrent.Executor;
import p1099xu.AbstractC41484a;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14180j0 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: j */
    public static final long f48885j = 360000;

    /* renamed from: k */
    public static Executor f48886k = C10881c.m41487g();

    /* renamed from: c */
    public InterfaceC14165e f48887c;

    /* renamed from: d */
    public String f48888d;

    /* renamed from: e */
    public UserAuth f48889e;

    /* renamed from: f */
    public ReplyAuth f48890f;

    /* renamed from: g */
    public LayoutInflater f48891g;

    /* renamed from: h */
    public OperationAuth f48892h;

    /* renamed from: i */
    public long f48893i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.j0$a */
    public class a implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f48894a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48895b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f48896c;

        /* renamed from: d */
        public final /* synthetic */ int f48897d;

        public a(final List val$topicImages, final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f48894a = val$topicImages;
            this.f48895b = val$reply;
            this.f48896c = val$parentReply;
            this.f48897d = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            C14180j0.this.m54743m(this.f48894a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            C14180j0.this.m54751l(this.f48895b, this.f48896c, view, topicImage, null, this.f48897d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48899a;

        /* renamed from: b */
        public final /* synthetic */ int f48900b;

        public b(final TopicReply val$reply, final int val$position) {
            this.f48899a = val$reply;
            this.f48900b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C14180j0.this.f48887c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f48899a, this.f48900b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.j0$c */
    public class c implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f48902a;

        public c(final View val$viewCover) {
            this.f48902a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f48902a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48904a;

        /* renamed from: b */
        public final /* synthetic */ View f48905b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f48906c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f48907d;

        public d(final PopupWindow val$pw, final View val$viewContent, final TopicReply val$reply, final TopicImage val$topicImage) {
            this.f48904a = val$pw;
            this.f48905b = val$viewContent;
            this.f48906c = val$reply;
            this.f48907d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f48904a.dismiss();
            View view2 = this.f48905b;
            if (view2 instanceof TextView) {
                C32778a.m133243c(C14180j0.this.f150820a).m133251i(ClipData.newPlainText(null, this.f48906c.getContent()));
                C6518a.m23605j(C14180j0.this.f150820a, C8207R.string.copy_success_tip).m23623s();
            } else if (view2 instanceof ImageView) {
                TopicImage topicImage = this.f48907d;
                if (topicImage != null) {
                    C17351f.m67371g(C14180j0.this.f150820a, topicImage.getImgUrl());
                }
            } else if (view2 instanceof AttachmentView) {
                C17351f.m67369e(C14180j0.this.f150820a, ((AttachmentView) view2).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48909a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48910b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f48911c;

        /* renamed from: d */
        public final /* synthetic */ int f48912d;

        public e(final PopupWindow val$pw, final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f48909a = val$pw;
            this.f48910b = val$reply;
            this.f48911c = val$parentReply;
            this.f48912d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f48909a.dismiss();
            InterfaceC14165e interfaceC14165e = C14180j0.this.f48887c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54575i(this.f48910b, this.f48911c, this.f48912d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48914a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48915b;

        public f(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f48914a = val$pw;
            this.f48915b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f48914a.dismiss();
            C14180j0.this.m54748i(this.f48915b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48917a;

        /* renamed from: b */
        public final /* synthetic */ View f48918b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f48919c;

        public g(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f48917a = val$pw;
            this.f48918b = val$viewContent;
            this.f48919c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f48917a.dismiss();
            View view = this.f48918b;
            if (view instanceof ImageView) {
                C17351f.m67382r(C14180j0.this.f150820a, this.f48919c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(C14180j0.this.f150820a, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48921a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48922b;

        public h(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f48921a = val$pw;
            this.f48922b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f48921a.dismiss();
            InterfaceC14165e interfaceC14165e = C14180j0.this.f48887c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54568b(this.f48922b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.j0$i */
    public class i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f48924a;

        public i(final CustomerDialog val$cd) {
            this.f48924a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f48924a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.j0$j */
    public class j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48926a;

        public j(final TopicReply val$reply) {
            this.f48926a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC14165e interfaceC14165e = C14180j0.this.f48887c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54570d(this.f48926a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$k */
    public class k extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f48928a;

        public k(final AtToInfo val$info) {
            this.f48928a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14165e interfaceC14165e;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14165e = C14180j0.this.f48887c) != null) {
                interfaceC14165e.mo54578l(this.f48928a.getUid(), this.f48928a.getPuid());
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
    /* renamed from: com.chaoxing.mobile.group.j0$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48930a;

        /* renamed from: b */
        public final /* synthetic */ int f48931b;

        public l(final TopicReply val$reply, final int val$position) {
            this.f48930a = val$reply;
            this.f48931b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C14180j0.this.f48887c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f48930a, this.f48931b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48933a;

        /* renamed from: b */
        public final /* synthetic */ int f48934b;

        public m(final TopicReply val$reply, final int val$position) {
            this.f48933a = val$reply;
            this.f48934b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C14180j0.this.f48887c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f48933a, this.f48934b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$n */
    public class n implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48936a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48937b;

        /* renamed from: c */
        public final /* synthetic */ TextView f48938c;

        /* renamed from: d */
        public final /* synthetic */ View f48939d;

        /* renamed from: e */
        public final /* synthetic */ int f48940e;

        public n(final TopicReply val$reply, final TopicReply val$parentReply, final TextView val$tvReply, final View val$viewCover, final int val$position) {
            this.f48936a = val$reply;
            this.f48937b = val$parentReply;
            this.f48938c = val$tvReply;
            this.f48939d = val$viewCover;
            this.f48940e = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C14180j0.this.m54751l(this.f48936a, this.f48937b, this.f48938c, null, this.f48939d, this.f48940e);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$o */
    public class o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48942a;

        public o(final TopicReply val$reply) {
            this.f48942a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C14180j0.this.f48887c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54572f(this.f48942a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.j0$p */
    public class p implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48944a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48945b;

        /* renamed from: c */
        public final /* synthetic */ int f48946c;

        public p(final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f48944a = val$reply;
            this.f48945b = val$parentReply;
            this.f48946c = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            C14180j0.this.m54751l(this.f48944a, this.f48945b, attachmentView, null, null, this.f48946c);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.j0$q */
    public class q extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48948a;

        public q(final TopicReply val$reply) {
            this.f48948a = val$reply;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && C14180j0.this.f48887c != null && this.f48948a.getIsAnonymous() != 1) {
                C14180j0.this.f48887c.mo54578l(this.f48948a.getCreater_id() + "", this.f48948a.getCreaterPuid() + "");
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
    /* renamed from: com.chaoxing.mobile.group.j0$r */
    public class r extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f48950a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f48951b;

        public r(final TopicReply val$reply, final TopicReply val$replyTo) {
            this.f48950a = val$reply;
            this.f48951b = val$replyTo;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && C14180j0.this.f48887c != null) {
                TopicReply topicReplyM54749j = C14180j0.this.m54749j(this.f48950a.getParent_id());
                if (topicReplyM54749j != null) {
                    List<TopicReply> second_data = topicReplyM54749j.getSecond_data();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= second_data.size()) {
                            break;
                        }
                        TopicReply topicReply = second_data.get(i11);
                        if (this.f48951b.getReplyToPuid() == topicReply.getCreaterPuid()) {
                            if (topicReply.getIsAnonymous() == 1) {
                                NBSActionInstrumentation.onClickEventExit();
                                return;
                            }
                        } else {
                            i11++;
                        }
                    }
                }
                if (this.f48951b.getIsAnonymous() != 1) {
                    C14180j0.this.f48887c.mo54578l(this.f48951b.getReplyToUid() + "", this.f48951b.getReplyToPuid() + "");
                }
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
    /* renamed from: com.chaoxing.mobile.group.j0$s */
    public class s implements C26101g.d {
        public s() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(C14180j0.this.f150820a, link);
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
    /* renamed from: com.chaoxing.mobile.group.j0$t */
    public interface t {
        /* renamed from: a */
        void m54761a(TopicReply reply, int position);

        /* renamed from: b */
        void m54762b(TopicReply reply);

        /* renamed from: c */
        void m54763c(TopicReply editReply, TopicReply parentReply);

        /* renamed from: d */
        void m54764d(TopicReply reply);

        /* renamed from: e */
        void m54765e(TopicReply reply);

        /* renamed from: f */
        void m54766f(TopicReply reply);

        /* renamed from: g */
        void m54767g(TopicReply reply, int postion);

        /* renamed from: h */
        void m54768h(TopicReply reply);

        /* renamed from: i */
        UserFlower m54769i(TopicReply reply);

        /* renamed from: j */
        void m54770j(TopicReply editReply, int parentId);

        /* renamed from: l */
        void m54771l(String userId, String puid);

        /* renamed from: r */
        void m54772r();
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 2;
    }

    /* renamed from: p */
    private void m54745p(final TopicReply reply, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.btnPraise);
        if (reply.getIsPraise() == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        textView.setText(reply.getShowSpraisecount());
        textView.setOnClickListener(new o(reply));
        baseViewHolder.m18688t(C8207R.id.rlBottom).setVisibility(0);
    }

    /* renamed from: r */
    private void m54746r(TopicReply reply, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyTime);
        textView.setText(C26119y.m106920f(reply.getCreate_time()));
        if (System.currentTimeMillis() - reply.getCreate_time() > 360000) {
            textView.setTextColor(Color.parseColor("#FF999999"));
        } else {
            textView.setTextColor(Color.parseColor("#FFFF3333"));
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_topic_sub_reply;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) throws Resources.NotFoundException {
        this.f48891g = LayoutInflater.from(this.f150820a);
        m54755t((TopicReply) parcelable, baseViewHolder, i11);
    }

    /* renamed from: j */
    public final TopicReply m54749j(long parent_id) {
        TopicReply topicReply = null;
        if (parent_id < 0) {
            return null;
        }
        List<T> list = this.f150821b;
        if (list != 0 && !list.isEmpty()) {
            for (T t11 : this.f150821b) {
                if (t11 instanceof TopicReply) {
                    TopicReply topicReply2 = (TopicReply) t11;
                    if (topicReply2.getId() == parent_id) {
                        topicReply = topicReply2;
                    }
                }
            }
        }
        return topicReply;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011e  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m54751l(final TopicReply reply, final TopicReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        boolean z12;
        boolean z13;
        TopicReply topicReply;
        OperationAuth operationAuth;
        OperationAuth operationAuth2;
        View viewInflate = this.f48891g.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        boolean z14 = true;
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f150820a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new c(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(C8207R.string.topiclist_code_Copy);
        button.setOnClickListener(new d(popupWindow, viewContent, reply, topicImage));
        UserAuth userAuth = this.f48889e;
        if (userAuth != null) {
            this.f48890f = userAuth.getReplyAuth();
            this.f48892h = this.f48889e.getOperationAuth();
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((operationAuth2 = this.f48892h) != null && operationAuth2.getDelete() == 1);
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(reply.getCreaterPuid());
            sb3.append("");
            z12 = C26117w.m106852d(sb3.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((operationAuth = this.f48892h) != null && operationAuth.getUpdate() == 1);
        }
        if (C17116d.m66319d().m66322f() == 1) {
            z13 = true;
        } else {
            z13 = z11;
            z14 = z12;
        }
        if (z14) {
            View viewInflate2 = this.f48891g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
            viewInflate2.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate2);
            button2.setText(C8207R.string.topiclist_code_Edit);
            topicReply = reply;
            button2.setOnClickListener(new e(popupWindow, topicReply, parentReply, position));
        } else {
            topicReply = reply;
        }
        if (z13) {
            View viewInflate3 = this.f48891g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
            viewInflate3.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate3);
            button3.setText(C25727R.string.common_delete);
            button3.setOnClickListener(new f(popupWindow, topicReply));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate4 = this.f48891g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate4);
            button4.setText(this.f150820a.getString(C8207R.string.forward_shard));
            button4.setOnClickListener(new g(popupWindow, viewContent, topicImage));
        }
        View viewInflate5 = this.f48891g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
        button5.setText(this.f150820a.getString(C8207R.string.topic_Report));
        viewInflate5.findViewById(C8207R.id.show_divler);
        button5.setOnClickListener(new h(popupWindow, topicReply));
        if (!C26117w.m106852d(topicReply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (!C26117w.m106852d(topicReply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                linearLayout.addView(viewInflate5);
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
        }
    }

    /* renamed from: o */
    public final void m54752o(final TopicReply reply, final TopicReply parentReply, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.attachmentLayout);
        if (reply.getAttachment() == null || reply.getAttachment().isEmpty()) {
            attachmentViewLayout.setVisibility(8);
            return;
        }
        List<Attachment> attachment = reply.getAttachment();
        attachmentViewLayout.setShowTailView(false);
        attachmentViewLayout.setAttachmentList(attachment);
        attachmentViewLayout.setOnItemLongClickListener(new p(reply, parentReply, position));
        attachmentViewLayout.setVisibility(0);
    }

    /* renamed from: q */
    public void m54753q(long replyMeId) {
        this.f48893i = replyMeId;
    }

    /* renamed from: s */
    public void m54754s(String searchContent) {
        this.f48888d = searchContent;
    }

    /* renamed from: t */
    public final void m54755t(final TopicReply reply, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        baseViewHolder.m18679a0(C8207R.id.bottomline, false);
        List<T> list = this.f150821b;
        if (list != 0 && !list.isEmpty()) {
            List<T> list2 = this.f150821b;
            Parcelable parcelable = (Parcelable) list2.get(list2.size() - 1);
            if (parcelable instanceof TopicReply) {
                if (((TopicReply) parcelable).getId() == reply.getId()) {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, true);
                } else {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, false);
                }
            }
        }
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.rl_sub);
        if (reply.getId() == this.f48893i) {
            viewM18688t.setBackgroundResource(C8207R.drawable.sub_reply_bg);
        } else {
            viewM18688t.setBackgroundResource(0);
        }
        viewM18688t.setOnClickListener(new l(reply, position));
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReply);
        View viewM18688t2 = baseViewHolder.m18688t(C8207R.id.viewCover);
        baseViewHolder.m18679a0(C8207R.id.viewCover, false);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyEditTip);
        m54757v(baseViewHolder, reply);
        textView.setOnClickListener(new m(reply, position));
        TopicReply topicReplyM54749j = m54749j(reply.getParent_id());
        textView.setOnLongClickListener(new n(reply, topicReplyM54749j, textView, viewM18688t2, position));
        if (C26117w.m106865q(reply.getUpdateText())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(reply.getUpdateText());
            textView2.setVisibility(0);
        }
        m54756u(reply, topicReplyM54749j, baseViewHolder, position);
        m54752o(reply, topicReplyM54749j, baseViewHolder, position);
        m54745p(reply, baseViewHolder);
        m54746r(reply, baseViewHolder);
    }

    /* renamed from: u */
    public final void m54756u(final TopicReply reply, final TopicReply parentReply, BaseViewHolder baseViewHolder, int position) {
        ReplyItemImageLayout replyItemImageLayout = (ReplyItemImageLayout) baseViewHolder.m18688t(C8207R.id.ll_ReplyImage);
        replyItemImageLayout.setVisibility(8);
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.isEmpty()) {
            return;
        }
        replyItemImageLayout.setVisibility(0);
        replyItemImageLayout.setData(img_data);
        replyItemImageLayout.setOnClickAndLongClickListener(new a(img_data, reply, parentReply, position));
        replyItemImageLayout.setOnClickListener(new b(reply, position));
    }

    /* renamed from: v */
    public final void m54757v(BaseViewHolder baseViewHolder, final TopicReply reply) throws Resources.NotFoundException {
        String replyToName;
        String string;
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReply);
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
            string = this.f150820a.getResources().getString(C8207R.string.topiclist_code_reply);
        }
        String str = creater_name + string + replyToName + ": " + reply.getContent() + "  ";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new q(reply), 0, creater_name.length(), 17);
        spannableStringBuilder.setSpan(new r(reply, replyTo), (creater_name + string).length(), (creater_name + string + replyToName).length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, creater_name.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ff474747")), creater_name.length(), (creater_name + string).length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), (creater_name + string).length(), (creater_name + string + replyToName + ": ").length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ff474747")), (creater_name + string + replyToName + ": ").length(), str.length(), 33);
        SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f48888d, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilderM106863o, new s(), null);
        if (reply.getAtTo() != null && !reply.getAtTo().isEmpty()) {
            m54744n(spannableStringBuilderM106863o, reply.getAtTo());
        }
        textView.setText(SmileUtils.getSmiledText(this.f150820a, spannableStringBuilderM106863o));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: w */
    public void m54758w(InterfaceC14165e replyListener) {
        this.f48887c = replyListener;
    }

    /* renamed from: x */
    public void m54759x(UserAuth userAuth) {
        this.f48889e = userAuth;
    }

    /* renamed from: y */
    public void m54760y(OperationAuth mOperationAuth) {
        this.f48892h = mOperationAuth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m54743m(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f150820a, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: n */
    private void m54744n(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        for (AtToInfo atToInfo : atToList) {
            for (String str : atToInfo.getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    ss2.setSpan(new k(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }

    /* renamed from: i */
    public void m54748i(final TopicReply reply) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        UserAuth userAuth = this.f48889e;
        if (userAuth != null && userAuth.getGroupAuth() != null && this.f48889e.getGroupAuth().getShowDelReason() == 1) {
            if (!TextUtils.equals(puid, reply.getCreaterPuid() + "")) {
                InterfaceC14165e interfaceC14165e = this.f48887c;
                if (interfaceC14165e != null) {
                    interfaceC14165e.mo54580n(reply);
                    return;
                }
                return;
            }
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f150820a);
        customerDialog.m24858C(this.f150820a.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new i(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new j(reply));
        customerDialog.show();
    }

    /* renamed from: k */
    public final void m54750k(ImageView ivImage, int width, int height) {
        ViewGroup.LayoutParams layoutParams = ivImage.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        ivImage.setLayoutParams(layoutParams);
    }
}
