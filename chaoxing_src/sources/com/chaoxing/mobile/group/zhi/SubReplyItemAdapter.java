package com.chaoxing.mobile.group.zhi;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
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
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SubReplyItemAdapter extends RecyclerView.Adapter {

    /* renamed from: k */
    public static final long f57260k = 360000;

    /* renamed from: a */
    public Context f57261a;

    /* renamed from: b */
    public List<ReplyInfoBean> f57262b;

    /* renamed from: c */
    public InterfaceC16056a f57263c;

    /* renamed from: d */
    public String f57264d;

    /* renamed from: e */
    public UserAuth f57265e;

    /* renamed from: f */
    public ReplyAuth f57266f;

    /* renamed from: g */
    public LayoutInflater f57267g;

    /* renamed from: h */
    public int f57268h;

    /* renamed from: i */
    public int f57269i;

    /* renamed from: j */
    public ReplyInfoBean f57270j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$a */
    public class ViewOnClickListenerC16020a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57271a;

        /* renamed from: b */
        public final /* synthetic */ int f57272b;

        public ViewOnClickListenerC16020a(final ReplyInfoBean val$reply, final int val$position) {
            this.f57271a = val$reply;
            this.f57272b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SubReplyItemAdapter subReplyItemAdapter = SubReplyItemAdapter.this;
            InterfaceC16056a interfaceC16056a = subReplyItemAdapter.f57263c;
            if (interfaceC16056a != null) {
                interfaceC16056a.mo62130b(this.f57271a, this.f57272b, true, subReplyItemAdapter.f57269i);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$b */
    public class C16021b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f57274a;

        public C16021b(final View val$viewCover) {
            this.f57274a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f57274a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$c */
    public class ViewOnClickListenerC16022c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57276a;

        /* renamed from: b */
        public final /* synthetic */ View f57277b;

        /* renamed from: c */
        public final /* synthetic */ ReplyInfoBean f57278c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f57279d;

        public ViewOnClickListenerC16022c(final PopupWindow val$pw, final View val$viewContent, final ReplyInfoBean val$reply, final TopicImage val$topicImage) {
            this.f57276a = val$pw;
            this.f57277b = val$viewContent;
            this.f57278c = val$reply;
            this.f57279d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f57276a.dismiss();
            View view2 = this.f57277b;
            if (view2 instanceof TextView) {
                C32778a.m133243c(C8104e.m30969l().m30979m()).m133251i(ClipData.newPlainText(null, this.f57278c.getContent()));
                C6518a.m23605j(SubReplyItemAdapter.this.f57261a, C8207R.string.copy_success_tip).m23623s();
            } else if (view2 instanceof ImageView) {
                if (this.f57279d != null) {
                    C17351f.m67371g(SubReplyItemAdapter.this.f57261a, this.f57279d.getImgUrl());
                }
            } else if (view2 instanceof AttachmentView) {
                C17351f.m67369e(SubReplyItemAdapter.this.f57261a, ((AttachmentView) this.f57277b).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$d */
    public class ViewOnClickListenerC16023d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57281a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57282b;

        /* renamed from: c */
        public final /* synthetic */ ReplyInfoBean f57283c;

        /* renamed from: d */
        public final /* synthetic */ int f57284d;

        public ViewOnClickListenerC16023d(final PopupWindow val$pw, final ReplyInfoBean val$reply, final ReplyInfoBean val$parentReply, final int val$position) {
            this.f57281a = val$pw;
            this.f57282b = val$reply;
            this.f57283c = val$parentReply;
            this.f57284d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57281a.dismiss();
            InterfaceC16056a interfaceC16056a = SubReplyItemAdapter.this.f57263c;
            if (interfaceC16056a != null) {
                interfaceC16056a.mo62133e(this.f57282b, this.f57283c, this.f57284d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$e */
    public class ViewOnClickListenerC16024e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57286a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57287b;

        public ViewOnClickListenerC16024e(final PopupWindow val$pw, final ReplyInfoBean val$reply) {
            this.f57286a = val$pw;
            this.f57287b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57286a.dismiss();
            SubReplyItemAdapter.this.m62040q(this.f57287b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$f */
    public class ViewOnClickListenerC16025f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57289a;

        /* renamed from: b */
        public final /* synthetic */ View f57290b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f57291c;

        public ViewOnClickListenerC16025f(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f57289a = val$pw;
            this.f57290b = val$viewContent;
            this.f57291c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f57289a.dismiss();
            View view = this.f57290b;
            if (view instanceof ImageView) {
                C17351f.m67382r(SubReplyItemAdapter.this.f57261a, this.f57291c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(SubReplyItemAdapter.this.f57261a, ((AttachmentView) this.f57290b).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$g */
    public class ViewOnClickListenerC16026g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f57293a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57294b;

        public ViewOnClickListenerC16026g(final PopupWindow val$pw, final ReplyInfoBean val$reply) {
            this.f57293a = val$pw;
            this.f57294b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f57293a.dismiss();
            InterfaceC16056a interfaceC16056a = SubReplyItemAdapter.this.f57263c;
            if (interfaceC16056a != null) {
                interfaceC16056a.mo62142n(this.f57294b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$h */
    public class DialogInterfaceOnClickListenerC16027h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f57296a;

        public DialogInterfaceOnClickListenerC16027h(final CustomerDialog val$cd) {
            this.f57296a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f57296a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$i */
    public class DialogInterfaceOnClickListenerC16028i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57298a;

        public DialogInterfaceOnClickListenerC16028i(final ReplyInfoBean val$reply) {
            this.f57298a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC16056a interfaceC16056a = SubReplyItemAdapter.this.f57263c;
            if (interfaceC16056a != null) {
                interfaceC16056a.mo62136h(this.f57298a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$j */
    public class ViewOnClickListenerC16029j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57300a;

        /* renamed from: b */
        public final /* synthetic */ int f57301b;

        public ViewOnClickListenerC16029j(final ReplyInfoBean val$reply, final int val$position) {
            this.f57300a = val$reply;
            this.f57301b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            SubReplyItemAdapter subReplyItemAdapter = SubReplyItemAdapter.this;
            InterfaceC16056a interfaceC16056a = subReplyItemAdapter.f57263c;
            if (interfaceC16056a != null) {
                interfaceC16056a.mo62130b(this.f57300a, this.f57301b, true, subReplyItemAdapter.f57269i);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$k */
    public class ViewOnClickListenerC16030k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57303a;

        /* renamed from: b */
        public final /* synthetic */ int f57304b;

        public ViewOnClickListenerC16030k(final ReplyInfoBean val$reply, final int val$position) {
            this.f57303a = val$reply;
            this.f57304b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SubReplyItemAdapter subReplyItemAdapter = SubReplyItemAdapter.this;
            InterfaceC16056a interfaceC16056a = subReplyItemAdapter.f57263c;
            if (interfaceC16056a != null) {
                interfaceC16056a.mo62130b(this.f57303a, this.f57304b, true, subReplyItemAdapter.f57269i);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$l */
    public class ViewOnLongClickListenerC16031l implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57306a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57307b;

        /* renamed from: c */
        public final /* synthetic */ C16038s f57308c;

        /* renamed from: d */
        public final /* synthetic */ int f57309d;

        public ViewOnLongClickListenerC16031l(final ReplyInfoBean val$reply, final ReplyInfoBean val$parentReply, final C16038s val$baseViewHolder, final int val$position) {
            this.f57306a = val$reply;
            this.f57307b = val$parentReply;
            this.f57308c = val$baseViewHolder;
            this.f57309d = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            SubReplyItemAdapter subReplyItemAdapter = SubReplyItemAdapter.this;
            ReplyInfoBean replyInfoBean = this.f57306a;
            ReplyInfoBean replyInfoBean2 = this.f57307b;
            C16038s c16038s = this.f57308c;
            subReplyItemAdapter.m62044u(replyInfoBean, replyInfoBean2, c16038s.f57328b, null, c16038s.f57329c, this.f57309d);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$m */
    public class C16032m implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57311a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57312b;

        /* renamed from: c */
        public final /* synthetic */ int f57313c;

        public C16032m(final ReplyInfoBean val$reply, final ReplyInfoBean val$parentReply, final int val$position) {
            this.f57311a = val$reply;
            this.f57312b = val$parentReply;
            this.f57313c = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            SubReplyItemAdapter.this.m62044u(this.f57311a, this.f57312b, attachmentView, null, null, this.f57313c);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$n */
    public class C16033n extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57315a;

        public C16033n(final ReplyInfoBean val$reply) {
            this.f57315a = val$reply;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC16056a interfaceC16056a;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC16056a = SubReplyItemAdapter.this.f57263c) != null) {
                interfaceC16056a.mo62140l("", this.f57315a.getCreatorPuid() + "");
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
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$o */
    public class C16034o extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ ReplyInfoBean f57317a;

        public C16034o(final ReplyInfoBean val$reply) {
            this.f57317a = val$reply;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC16056a interfaceC16056a;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC16056a = SubReplyItemAdapter.this.f57263c) != null) {
                interfaceC16056a.mo62140l("", this.f57317a.getCommentCreatorPuid() + "");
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
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$p */
    public class C16035p implements C26101g.d {
        public C16035p() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(SubReplyItemAdapter.this.f57261a, link);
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
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$q */
    public class C16036q extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f57320a;

        public C16036q(final AtToInfo val$info) {
            this.f57320a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC16056a interfaceC16056a;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC16056a = SubReplyItemAdapter.this.f57263c) != null) {
                interfaceC16056a.mo62140l(this.f57320a.getUid(), this.f57320a.getPuid());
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
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$r */
    public class C16037r implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f57322a;

        /* renamed from: b */
        public final /* synthetic */ ReplyInfoBean f57323b;

        /* renamed from: c */
        public final /* synthetic */ ReplyInfoBean f57324c;

        /* renamed from: d */
        public final /* synthetic */ int f57325d;

        public C16037r(final List val$topicImages, final ReplyInfoBean val$reply, final ReplyInfoBean val$parentReply, final int val$position) {
            this.f57322a = val$topicImages;
            this.f57323b = val$reply;
            this.f57324c = val$parentReply;
            this.f57325d = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            SubReplyItemAdapter.this.m62031v(this.f57322a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            SubReplyItemAdapter.this.m62044u(this.f57323b, this.f57324c, view, topicImage, null, this.f57325d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.SubReplyItemAdapter$s */
    public class C16038s extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f57327a;

        /* renamed from: b */
        public TextView f57328b;

        /* renamed from: c */
        public View f57329c;

        /* renamed from: d */
        public AttachmentViewLayout f57330d;

        /* renamed from: e */
        public ReplyItemImageLayout f57331e;

        public C16038s(View view) {
            super(view);
            this.f57327a = view.findViewById(C8207R.id.rl_sub);
            this.f57328b = (TextView) view.findViewById(C8207R.id.tvReply);
            this.f57329c = view.findViewById(C8207R.id.viewCover);
            this.f57331e = (ReplyItemImageLayout) view.findViewById(C8207R.id.ll_ReplyImage);
            this.f57330d = (AttachmentViewLayout) view.findViewById(C8207R.id.attachmentLayout);
        }
    }

    /* renamed from: A */
    public void m62033A(String searchContent) {
        this.f57264d = searchContent;
    }

    /* renamed from: B */
    public final void m62034B(final ReplyInfoBean reply, C16038s baseViewHolder, int position) throws Resources.NotFoundException {
        baseViewHolder.f57327a.setOnClickListener(new ViewOnClickListenerC16029j(reply, position));
        baseViewHolder.f57329c.setVisibility(8);
        ReplyInfoBean replyInfoBean = this.f57270j;
        m62036D(baseViewHolder, reply);
        baseViewHolder.f57328b.setOnClickListener(new ViewOnClickListenerC16030k(reply, position));
        baseViewHolder.f57328b.setOnLongClickListener(new ViewOnLongClickListenerC16031l(reply, replyInfoBean, baseViewHolder, position));
        m62035C(reply, replyInfoBean, baseViewHolder, position);
        m62045x(reply, replyInfoBean, baseViewHolder, position);
    }

    /* renamed from: C */
    public final void m62035C(final ReplyInfoBean reply, final ReplyInfoBean parentReply, C16038s baseViewHolder, int position) {
        baseViewHolder.f57331e.setVisibility(8);
        String contentImgs = reply.getContentImgs();
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(contentImgs)) {
            for (String str : contentImgs.split(";")) {
                TopicImage topicImage = new TopicImage();
                topicImage.setImgUrl(str);
                arrayList.add(topicImage);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        baseViewHolder.f57331e.setVisibility(0);
        baseViewHolder.f57331e.setData(arrayList);
        baseViewHolder.f57331e.setOnClickAndLongClickListener(new C16037r(arrayList, reply, parentReply, position));
        baseViewHolder.f57331e.setOnClickListener(new ViewOnClickListenerC16020a(reply, position));
    }

    /* renamed from: E */
    public void m62037E(InterfaceC16056a replyListener) {
        this.f57263c = replyListener;
    }

    /* renamed from: F */
    public void m62038F(UserAuth userAuth) {
        this.f57265e = userAuth;
    }

    /* renamed from: G */
    public void m62039G(ReplyInfoBean mTopicReply) {
        this.f57270j = mTopicReply;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f57262b.size();
    }

    /* renamed from: q */
    public void m62040q(final ReplyInfoBean reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f57261a);
        customerDialog.m24858C(this.f57261a.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC16027h(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC16028i(reply));
        customerDialog.show();
    }

    /* renamed from: r */
    public ReplyInfoBean m62041r(int position) {
        return this.f57262b.get(position);
    }

    /* renamed from: s */
    public int m62042s() {
        return this.f57269i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0116  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m62044u(final ReplyInfoBean reply, final ReplyInfoBean parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        boolean z12;
        boolean z13;
        ReplyInfoBean replyInfoBean;
        ReplyAuth replyAuth;
        ReplyAuth replyAuth2;
        View viewInflate = this.f57267g.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        boolean z14 = true;
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f57261a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C16021b(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(C8207R.string.topiclist_code_Copy);
        button.setOnClickListener(new ViewOnClickListenerC16022c(popupWindow, viewContent, reply, topicImage));
        UserAuth userAuth = this.f57265e;
        if (userAuth != null) {
            this.f57266f = userAuth.getReplyAuth();
        }
        if (!C26117w.m106852d(reply.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreatorPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth2 = this.f57266f) != null && replyAuth2.getDelete() == 1);
        }
        if (!C26117w.m106852d(reply.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(reply.getCreatorPuid());
            sb3.append("");
            z12 = C26117w.m106852d(sb3.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth = this.f57266f) != null && replyAuth.getUpdate() == 1);
        }
        if (C17116d.m66319d().m66322f() == 1) {
            z13 = true;
        } else {
            z13 = z11;
            z14 = z12;
        }
        if (z14) {
            View viewInflate2 = this.f57267g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
            viewInflate2.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate2);
            button2.setText(C8207R.string.topiclist_code_Edit);
            replyInfoBean = reply;
            button2.setOnClickListener(new ViewOnClickListenerC16023d(popupWindow, replyInfoBean, parentReply, position));
        } else {
            replyInfoBean = reply;
        }
        if (z13) {
            View viewInflate3 = this.f57267g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
            viewInflate3.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate3);
            button3.setText(C25727R.string.common_delete);
            button3.setOnClickListener(new ViewOnClickListenerC16024e(popupWindow, replyInfoBean));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate4 = this.f57267g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate4);
            button4.setText(this.f57261a.getString(C8207R.string.forward_shard));
            button4.setOnClickListener(new ViewOnClickListenerC16025f(popupWindow, viewContent, topicImage));
        }
        View viewInflate5 = this.f57267g.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
        button5.setText(this.f57261a.getString(C8207R.string.topic_Report));
        viewInflate5.findViewById(C8207R.id.show_divler);
        button5.setOnClickListener(new ViewOnClickListenerC16026g(popupWindow, replyInfoBean));
        if (!C26117w.m106852d(replyInfoBean.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (!C26117w.m106852d(replyInfoBean.getCreatorPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                linearLayout.addView(viewInflate5);
            }
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (viewContent != null) {
            viewContent.getGlobalVisibleRect(rect);
            int width = C6515e.m23597b(C6515e.m23600e(this.f57261a)).getWidth();
            int iM23592a = (int) C6514d.m23592a(this.f57261a, 15.0f);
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

    /* renamed from: y */
    public void m62046y(int replyCount) {
        this.f57269i = replyCount;
    }

    /* renamed from: z */
    public void m62047z(int replyMeId) {
        this.f57268h = replyMeId;
    }

    public SubReplyItemAdapter(Context context, List<ReplyInfoBean> list) {
        this.f57261a = context;
        this.f57267g = LayoutInflater.from(context);
        this.f57262b = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m62031v(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f57261a, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: w */
    private void m62032w(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        for (AtToInfo atToInfo : atToList) {
            for (String str : atToInfo.getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    ss2.setSpan(new C16036q(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }

    /* renamed from: D */
    public final void m62036D(C16038s baseViewHolder, final ReplyInfoBean reply) {
        String str;
        String creatorName = reply.getCreatorName();
        if (C26117w.m106867s(creatorName)) {
            creatorName = "  ";
        }
        String commentCreatorName = reply.getCommentCreatorName();
        if (!C26117w.m106867s(reply.getLastLevelUuid())) {
            if (C26117w.m106867s(commentCreatorName)) {
                commentCreatorName = "  ";
            }
            str = " " + this.f57261a.getResources().getString(C8207R.string.topiclist_code_reply) + " ";
        } else {
            commentCreatorName = "";
            str = "";
        }
        String str2 = creatorName + str + commentCreatorName + ": " + reply.getContent() + "  ";
        System.currentTimeMillis();
        reply.getInsertTime();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        spannableStringBuilder.setSpan(new C16033n(reply), 0, creatorName.length(), 17);
        spannableStringBuilder.setSpan(new C16034o(reply), (creatorName + str).length(), (creatorName + str + commentCreatorName).length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, creatorName.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), creatorName.length(), (creatorName + str).length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), (creatorName + str).length(), (creatorName + str + commentCreatorName + ": ").length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), (creatorName + str + commentCreatorName + ": ").length(), str2.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), str2.length(), str2.length(), 17);
        SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f57264d, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilderM106863o, new C16035p(), null);
        if (reply.getAtTo() != null && !reply.getAtTo().isEmpty()) {
            m62032w(spannableStringBuilderM106863o, reply.getAtTo());
        }
        baseViewHolder.f57328b.setText(SmileUtils.getSmiledText(this.f57261a, spannableStringBuilderM106863o));
        baseViewHolder.f57328b.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ReplyInfoBean replyInfoBeanM62041r = m62041r(position);
        if (holder instanceof C16038s) {
            m62034B(replyInfoBeanM62041r, (C16038s) holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C16038s(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_zhi_sub_reply_new, parent, false));
    }

    /* renamed from: t */
    public final void m62043t(ImageView ivImage, int width, int height) {
        ViewGroup.LayoutParams layoutParams = ivImage.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        ivImage.setLayoutParams(layoutParams);
    }

    /* renamed from: x */
    public final void m62045x(final ReplyInfoBean reply, final ReplyInfoBean parentReply, C16038s baseViewHolder, int position) throws Resources.NotFoundException {
        if (reply.getAttachment() != null && !reply.getAttachment().isEmpty()) {
            List<Attachment> attachment = reply.getAttachment();
            baseViewHolder.f57330d.setShowTailView(false);
            baseViewHolder.f57330d.setAttachmentList(attachment);
            baseViewHolder.f57330d.setOnItemLongClickListener(new C16032m(reply, parentReply, position));
            baseViewHolder.f57330d.setVisibility(0);
            return;
        }
        baseViewHolder.f57330d.setVisibility(8);
    }
}
