package com.chaoxing.mobile.notify.p239ui;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.p230ui.C15885i3;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.ui.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19623l0 extends C15885i3 {

    /* renamed from: s */
    public NoticeInfo f71949s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.l0$a */
    public class a implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f71950a;

        public a(final View val$viewCover) {
            this.f71950a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f71950a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.l0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f71952a;

        /* renamed from: b */
        public final /* synthetic */ View f71953b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f71954c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f71955d;

        public b(final PopupWindow val$pw, final View val$viewContent, final TopicReply val$reply, final TopicImage val$topicImage) {
            this.f71952a = val$pw;
            this.f71953b = val$viewContent;
            this.f71954c = val$reply;
            this.f71955d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f71952a.dismiss();
            View view2 = this.f71953b;
            if (view2 instanceof TextView) {
                C32778a.m133243c(C19623l0.this.f56135c).m133251i(ClipData.newPlainText(null, this.f71954c.getContent()));
                C6518a.m23605j(C19623l0.this.f56135c, C8207R.string.copy_success_tip).m23623s();
            } else if (view2 instanceof ImageView) {
                if (this.f71955d != null) {
                    C17351f.m67371g(C19623l0.this.f56135c, this.f71955d.getImgUrl());
                }
            } else if (view2 instanceof AttachmentView) {
                C17351f.m67369e(C19623l0.this.f56135c, ((AttachmentView) this.f71953b).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.l0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f71957a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f71958b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f71959c;

        /* renamed from: d */
        public final /* synthetic */ int f71960d;

        public c(final PopupWindow val$pw, final TopicReply val$parentReply, final TopicReply val$reply, final int val$position) {
            this.f71957a = val$pw;
            this.f71958b = val$parentReply;
            this.f71959c = val$reply;
            this.f71960d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            long id2;
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f71957a.dismiss();
            TopicReply topicReply = this.f71958b;
            if (topicReply != null) {
                id2 = topicReply.getId();
            } else {
                id2 = -1;
            }
            C19623l0.this.f56134b.mo54583q(this.f71959c, id2, this.f71960d);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.l0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f71962a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f71963b;

        public d(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f71962a = val$pw;
            this.f71963b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f71962a.dismiss();
            if (C19623l0.this.f56134b != null) {
                C19623l0.this.f56134b.mo54582p(this.f71963b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.l0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f71965a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f71966b;

        public e(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f71965a = val$pw;
            this.f71966b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f71965a.dismiss();
            C19623l0.this.m61331j(this.f71966b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.l0$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f71968a;

        /* renamed from: b */
        public final /* synthetic */ View f71969b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f71970c;

        public f(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f71968a = val$pw;
            this.f71969b = val$viewContent;
            this.f71970c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f71968a.dismiss();
            View view = this.f71969b;
            if (view instanceof ImageView) {
                C17351f.m67382r(C19623l0.this.f56135c, this.f71970c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(C19623l0.this.f56135c, ((AttachmentView) this.f71969b).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.l0$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f71972a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f71973b;

        public g(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f71972a = val$pw;
            this.f71973b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f71972a.dismiss();
            C19623l0.this.f56134b.mo54568b(this.f71973b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15885i3
    /* renamed from: P */
    public void mo61324P(C15885i3.l0 viewHolder, TopicReply topicReply) {
        viewHolder.f56231s.setVisibility(topicReply.getTop() == 1 ? 0 : 8);
    }

    /* renamed from: f0 */
    public void mo77032f0(NoticeInfo noticeInfo) {
        this.f71949s = noticeInfo;
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15885i3
    /* renamed from: p */
    public void mo61337p(final TopicReply reply, final TopicReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        TopicReply topicReply;
        OperationAuth operationAuth;
        OperationAuth operationAuth2;
        View viewInflate = this.f56136d.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f56135c.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new a(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(this.f56135c.getString(C8207R.string.topiclist_code_Copy));
        button.setOnClickListener(new b(popupWindow, viewContent, reply, topicImage));
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (this.f71949s != null) {
            if (!TextUtils.equals(this.f71949s.getCreaterPuid() + "", puid)) {
                TextUtils.equals(reply.getCreaterPuid() + "", puid);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(reply.getCreaterPuid());
        sb2.append("");
        boolean z11 = TextUtils.equals(sb2.toString(), puid) || ((operationAuth2 = this.f56137e) != null && operationAuth2.getDelete() == 1);
        if (TextUtils.equals(reply.getCreaterPuid() + "", puid) || ((operationAuth = this.f56137e) != null && operationAuth.getUpdate() == 1)) {
            View viewInflate2 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
            viewInflate2.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate2);
            button2.setText(this.f56135c.getString(C8207R.string.topiclist_code_Edit));
            topicReply = reply;
            button2.setOnClickListener(new c(popupWindow, parentReply, topicReply, position));
        } else {
            topicReply = reply;
        }
        NoticeInfo noticeInfo = this.f71949s;
        if (noticeInfo != null) {
            if (noticeInfo.getSend_sign() == 1 && !TextUtils.isEmpty(topicReply.getFloor())) {
                View viewInflate3 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                linearLayout.addView(viewInflate3);
                Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
                viewInflate3.findViewById(C8207R.id.show_divler);
                int top2 = topicReply.getTop();
                if (top2 == 0) {
                    button3.setText(this.f56135c.getString(C8207R.string.topic_Top));
                } else if (top2 == 1) {
                    button3.setText(this.f56135c.getString(C8207R.string.topic_Unpin));
                }
                button3.setOnClickListener(new d(popupWindow, topicReply));
            }
        }
        if (z11) {
            View viewInflate4 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            viewInflate4.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate4);
            button4.setText(this.f56135c.getString(C8207R.string.topiclist_code_Delete));
            button4.setOnClickListener(new e(popupWindow, topicReply));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate5 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate5);
            button5.setText(this.f56135c.getString(C8207R.string.forward_shard));
            button5.setOnClickListener(new f(popupWindow, viewContent, topicImage));
        }
        View viewInflate6 = this.f56136d.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button6 = (Button) viewInflate6.findViewById(C8207R.id.btn1);
        button6.setText(this.f56135c.getString(C8207R.string.topic_Report));
        button6.setOnClickListener(new g(popupWindow, topicReply));
        if (!TextUtils.equals(topicReply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (!TextUtils.equals(topicReply.getCreaterPuid() + "", puid)) {
                linearLayout.addView(viewInflate6);
            }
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

    public C19623l0(Context context, List<TopicReply> replyList, OperationAuth operationAuth) {
        super(context, replyList, operationAuth);
    }

    @Override // com.chaoxing.mobile.group.p230ui.C15885i3, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return super.getView(position, convertView, parent);
    }
}
