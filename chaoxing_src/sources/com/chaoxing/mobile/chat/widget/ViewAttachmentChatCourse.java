package com.chaoxing.mobile.chat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseInfo;
import com.chaoxing.mobile.attachment.bean.GroupDiscussParm;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.chat.p217ui.LargeCourseMessageActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12273g;
import com.chaoxing.mobile.fanya.C12274h;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.widget.BadgeView;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import org.greenrobot.eventbus.EventBus;
import p1063wv.C41243d;
import p1100xv.C41488a;
import p514df.C32578u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentChatCourse extends ViewAttachment {

    /* renamed from: h */
    public Context f34318h;

    /* renamed from: i */
    public LayoutInflater f34319i;

    /* renamed from: j */
    public ViewGroup f34320j;

    /* renamed from: k */
    public ImageView f34321k;

    /* renamed from: l */
    public TextView f34322l;

    /* renamed from: m */
    public TextView f34323m;

    /* renamed from: n */
    public BadgeView f34324n;

    /* renamed from: o */
    public View f34325o;

    /* renamed from: p */
    public TextView f34326p;

    /* renamed from: q */
    public View f34327q;

    /* renamed from: r */
    public boolean f34328r;

    /* renamed from: s */
    public AttChatCourse f34329s;

    /* renamed from: t */
    public View f34330t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentChatCourse$a */
    public class ViewOnClickListenerC10181a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttChatCourse f34331a;

        /* renamed from: b */
        public final /* synthetic */ AttCourseInfo f34332b;

        public ViewOnClickListenerC10181a(final AttChatCourse val$attChatCourse, final AttCourseInfo val$attCourseInfo) {
            this.f34331a = val$attChatCourse;
            this.f34332b = val$attCourseInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zIsTeacher;
            AttCourseInfo attCourseInfo;
            NBSActionInstrumentation.onClickEventEnter(view);
            ChatCourseInfo chatCourseInfo = CourseChatActivity.f31743U2;
            if (chatCourseInfo != null) {
                zIsTeacher = chatCourseInfo.isTeacher();
            } else {
                zIsTeacher = false;
            }
            if (this.f34331a.getType() == 3 && this.f34331a.getGroup() != null) {
                GroupDiscussParm group = this.f34331a.getGroup();
                ViewAttachmentChatCourse.this.m38886o(zIsTeacher);
                C14125v.m54296k(ViewAttachmentChatCourse.this.getContext(), group.getGroupId(), group.getGroupbbsid(), null);
            } else if (this.f34331a.getType() == 5) {
                EventBus.getDefault().post(new C32578u(this.f34331a));
            } else if (!C26117w.m106867s(this.f34331a.getUrl())) {
                ViewAttachmentChatCourse.this.m38889t(this.f34331a, zIsTeacher);
            } else if (this.f34331a.getType() == 1 && (attCourseInfo = this.f34332b) != null && !C26117w.m106867s(attCourseInfo.getCourseid())) {
                if (zIsTeacher) {
                    C12274h.m47382b(ViewAttachmentChatCourse.this.getContext(), C41243d.m166798a().m107913D(this.f34332b));
                } else {
                    C12274h.m47381a(ViewAttachmentChatCourse.this.getContext(), C41243d.m166798a().m107913D(this.f34332b));
                }
            }
            ViewAttachmentChatCourse.this.f34324n.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentChatCourse$b */
    public class ViewOnLongClickListenerC10182b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10182b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentChatCourse.this.f46800b != null) {
                ViewAttachmentChatCourse.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentChatCourse(Context context) {
        super(context);
        this.f34328r = false;
        m38881q(context);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 15 || attachment.getAtt_chat_course() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        if (this.f34324n == null) {
            BadgeView badgeView = new BadgeView(getContext());
            this.f34324n = badgeView;
            badgeView.setTargetView(this);
        }
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        this.f34329s = att_chat_course;
        String strM38885n = TextUtils.isEmpty(att_chat_course.getLogo()) ? null : m38885n(this.f34329s.getLogo());
        if (C26117w.m106865q(strM38885n)) {
            this.f34320j.setVisibility(8);
        } else {
            C26119y.m106942q(this.f34318h, strM38885n, this.f34321k, C8207R.drawable.ic_default_image);
            this.f34320j.setVisibility(0);
        }
        if (C26117w.m106865q(this.f34329s.getSubTitle())) {
            this.f34323m.setVisibility(8);
        } else {
            this.f34323m.setText(this.f34329s.getSubTitle());
            this.f34323m.setVisibility(0);
        }
        if (C26117w.m106865q(this.f34329s.getTitle())) {
            this.f34322l.setVisibility(8);
        } else {
            this.f34322l.setText(this.f34329s.getTitle());
            this.f34322l.setVisibility(0);
            if (this.f34329s.getType() == 1) {
                this.f34322l.setMaxLines(2);
            } else if (C26117w.m106865q(strM38885n) && C26117w.m106865q(this.f34329s.getSubTitle())) {
                this.f34322l.setSingleLine(false);
            } else {
                this.f34322l.setSingleLine();
            }
        }
        if (this.f34329s.getStatus() == 0 && (this.f34318h instanceof LargeCourseMessageActivity)) {
            this.f34324n.setVisibility(0);
        } else {
            this.f34324n.setVisibility(8);
        }
        if (!C26117w.m106867s(this.f34329s.getCardStatusTip())) {
            this.f34326p.setText(this.f34329s.getCardStatusTip());
        }
        AttCourseInfo courseInfo = this.f34329s.getCourseInfo();
        if (C26117w.m106867s(this.f34329s.getUrl()) && (this.f34329s.getType() != 1 || courseInfo == null || C26117w.m106867s(courseInfo.getCourseid()))) {
            this.f34325o.setVisibility(8);
        } else {
            this.f34326p.setText("查看详情");
        }
        if (clickable) {
            m38880m(this.f34329s, courseInfo);
        }
    }

    /* renamed from: m */
    private void m38880m(final AttChatCourse attChatCourse, final AttCourseInfo attCourseInfo) {
        this.f46801c.setOnClickListener(new ViewOnClickListenerC10181a(attChatCourse, attCourseInfo));
        this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC10182b());
    }

    /* renamed from: q */
    private void m38881q(Context context) {
        this.f34318h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f34319i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_chat_course, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m38882r(this.f46801c);
    }

    /* renamed from: r */
    private void m38882r(View view) {
        this.f34321k = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f34322l = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f34323m = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f34320j = (ViewGroup) view.findViewById(C8207R.id.llImage);
        this.f34325o = view.findViewById(C8207R.id.llSeeDetails);
        this.f34326p = (TextView) view.findViewById(C8207R.id.tvTip);
        this.f34327q = view.findViewById(C8207R.id.vMainContent);
        this.f34330t = view.findViewById(C8207R.id.rlcontainer);
    }

    public View getRlcontainer() {
        return this.f34330t;
    }

    /* renamed from: l */
    public void m38884l() {
        this.f34330t.setBackgroundResource(C16970h.m65785g(this.f34318h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f34322l.setTextColor(C16970h.m65782d(this.f34318h, C8207R.color.CommentTextColor));
        this.f34327q.setBackgroundResource(C16970h.m65785g(this.f34318h, C8207R.color.background));
        this.f34323m.setTextColor(C16970h.m65782d(this.f34318h, C8207R.color.CommentTextColor2));
        this.f34325o.setBackgroundResource(C16970h.m65785g(this.f34318h, C8207R.color.titleBackground));
        this.f34326p.setTextColor(C16970h.m65782d(this.f34318h, C8207R.color.CommentTextColor));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m38885n(String imageUrl) throws NumberFormatException {
        int i11;
        int iM23592a = (int) C6514d.m23592a(this.f34318h, 68.0f);
        if (C26117w.m106865q(imageUrl)) {
            return imageUrl;
        }
        int i12 = 0;
        try {
            String strM167905e = C41488a.m167905e(imageUrl, "rw", "");
            i11 = !C26117w.m106865q(strM167905e) ? Integer.parseInt(strM167905e) : 0;
            try {
                String strM167905e2 = C41488a.m167905e(imageUrl, "rh", "");
                if (!C26117w.m106865q(strM167905e2)) {
                    i12 = Integer.parseInt(strM167905e2);
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                return ImageUrlBuilder.m98169l(imageUrl).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
            }
        } catch (Exception e12) {
            e = e12;
            i11 = 0;
        }
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    /* renamed from: o */
    public final void m38886o(boolean isTeacher) {
        if (this.f34329s.getGeneral() != null || isTeacher) {
            return;
        }
        new C12273g(this.f34318h).m47379c(this.f34329s.getAid() + "", AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: p */
    public void m38887p() {
        this.f34325o.setVisibility(8);
    }

    /* renamed from: s */
    public boolean m38888s() {
        return this.f34328r;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        boolean z11;
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f34328r = z11;
        C6335d.m22919d().mo22905d("ViewChatCourse", this.f34322l.getText().toString() + Constants.COLON_SEPARATOR + this.f34328r);
    }

    /* renamed from: t */
    public final void m38889t(AttChatCourse attChatCourse, boolean isTeacher) {
        String strReplace;
        String str;
        if (!CommonUtils.isFastClick()) {
            String url = attChatCourse.getUrl();
            if (TextUtils.isEmpty(url)) {
                return;
            }
            String uid = AccountManager.m97946E().m97969F().getUid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (url.contains("?")) {
                strReplace = url + "&";
            } else {
                strReplace = url + "?";
            }
            if (attChatCourse.getCourseInfo() != null) {
                String str2 = attChatCourse.getCourseInfo().classid;
                if (!C26117w.m106867s(str2) && !"0".equals(str2)) {
                    if (strReplace.contains("classId=&")) {
                        strReplace = strReplace.replace("classId=", "classId=" + str2);
                    } else if (!strReplace.contains("classId=")) {
                        strReplace = strReplace + "classId=" + str2 + "&";
                    }
                }
            }
            m38886o(isTeacher);
            String strReplace2 = strReplace + "tid=" + uid + "&";
            if (!strReplace2.contains("uid=")) {
                strReplace2 = strReplace2 + "uid=" + puid;
            } else if (strReplace2.contains("uid=&")) {
                strReplace2 = strReplace2.replace("uid=&", "uid=" + puid + "&");
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strReplace2);
            sb2.append("&ut=");
            if (isTeacher) {
                str = "t";
            } else {
                str = "s";
            }
            sb2.append(str);
            String string = sb2.toString();
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(string);
            webViewerParams.setToolbarType(attChatCourse.getToolbarType());
            Intent intent = new Intent(this.f34318h, (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            intent.putExtra(C10883e.f36843a, C10883e.f36879s);
            ((Activity) this.f34318h).startActivityForResult(intent, 65328);
        }
    }

    public ViewAttachmentChatCourse(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34328r = false;
        m38881q(context);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    public void setFrom(int from) {
    }
}
