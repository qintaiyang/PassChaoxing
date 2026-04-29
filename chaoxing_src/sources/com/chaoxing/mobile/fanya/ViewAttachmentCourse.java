package com.chaoxing.mobile.fanya;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.ForwardCourse;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.jsprotocal.course.C23015y;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentCourse extends ViewAttachment {

    /* renamed from: h */
    public Context f42117h;

    /* renamed from: i */
    public LayoutInflater f42118i;

    /* renamed from: j */
    public ImageView f42119j;

    /* renamed from: k */
    public TextView f42120k;

    /* renamed from: l */
    public TextView f42121l;

    /* renamed from: m */
    public TextView f42122m;

    /* renamed from: n */
    public View f42123n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ViewAttachmentCourse$a */
    public class ViewOnClickListenerC12258a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttCourse f42124a;

        public ViewOnClickListenerC12258a(final AttCourse val$attCourse) {
            this.f42124a = val$attCourse;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(ViewAttachmentCourse.this.f42117h, (Class<?>) StudentCourseActivity.class);
            intent.putExtra("clazz", (Parcelable) ViewAttachmentCourse.this.m47288p(this.f42124a.getforwardCourse()));
            intent.putExtra("knowledgeId", this.f42124a.getKnowledgeId());
            intent.putExtra("from", this.f42124a.getComeFrom());
            if (ViewAttachmentCourse.this.f42117h instanceof Activity) {
                ((Activity) ViewAttachmentCourse.this.f42117h).startActivityForResult(intent, C23015y.f84929k);
            } else {
                intent.addFlags(268435456);
                ViewAttachmentCourse.this.f42117h.startActivity(intent);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ViewAttachmentCourse$b */
    public class ViewOnLongClickListenerC12259b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC12259b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentCourse.this.f46800b != null) {
                ViewAttachmentCourse.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ViewAttachmentCourse$c */
    public class ViewOnClickListenerC12260c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttCourse f42127a;

        public ViewOnClickListenerC12260c(final AttCourse val$attCourse) {
            this.f42127a = val$attCourse;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(ViewAttachmentCourse.this.f42117h, (Class<?>) StudentCourseActivity.class);
            intent.putExtra("clazz", (Parcelable) ViewAttachmentCourse.this.m47288p(this.f42127a.getforwardCourse()));
            intent.putExtra("knowledgeId", this.f42127a.getKnowledgeId());
            intent.putExtra("from", this.f42127a.getComeFrom());
            if (ViewAttachmentCourse.this.f42117h instanceof Activity) {
                ((Activity) ViewAttachmentCourse.this.f42117h).startActivityForResult(intent, C23015y.f84929k);
            } else {
                ViewAttachmentCourse.this.f42117h.startActivity(intent);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ViewAttachmentCourse$d */
    public class ViewOnLongClickListenerC12261d implements View.OnLongClickListener {
        public ViewOnLongClickListenerC12261d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentCourse.this.f46800b != null) {
                ViewAttachmentCourse.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentCourse(Context context) {
        super(context);
        m47285n(context);
    }

    /* renamed from: n */
    private void m47285n(Context context) {
        this.f42117h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f42118i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_course, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m47286o(this.f46801c);
    }

    /* renamed from: o */
    private void m47286o(View view) {
        this.f42119j = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f42120k = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f42121l = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f42122m = (TextView) view.findViewById(C8207R.id.tvCourse);
        this.f42123n = view.findViewById(C8207R.id.rlcontainer);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo38883c(Attachment attachment, boolean clickable) {
        int i11;
        String strM167905e;
        String knowledgeLogo = null;
        if (attachment == null || attachment.getAttachmentType() != 17 || attachment.getAtt_course() == null || attachment.getAtt_course().getforwardCourse() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            this.f42122m.setOnClickListener(null);
            this.f42122m.setOnLongClickListener(null);
            return;
        }
        AttCourse att_course = attachment.getAtt_course();
        int iM23592a = (int) C6514d.m23592a(this.f42117h, 68.0f);
        if (att_course.getforwardCourse() != null) {
            knowledgeLogo = att_course.getKnowledgeLogo();
            if (!C26117w.m106865q(knowledgeLogo)) {
                try {
                    String strM167905e2 = C41488a.m167905e(knowledgeLogo, "rw", "");
                    i11 = !C26117w.m106865q(strM167905e2) ? Integer.parseInt(strM167905e2) : 0;
                    try {
                        strM167905e = C41488a.m167905e(knowledgeLogo, "rh", "");
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        if (i11 != 0) {
                            knowledgeLogo = ImageUrlBuilder.m98169l(knowledgeLogo).m98180k(iM23592a).m98174e((i11 != 0 || i == 0) ? iM23592a : Math.round((i * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
                        }
                        if (C26117w.m106865q(knowledgeLogo)) {
                        }
                        this.f42120k.setText(att_course.getKnowledgeLabel());
                        this.f42120k.setVisibility(0);
                        this.f42121l.setVisibility(8);
                        String str = "来自-" + ("《" + att_course.getCourseName() + "》");
                        SpannableString spannableString = new SpannableString(str);
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, str.length(), 33);
                        this.f42122m.setText(spannableString);
                        if (clickable) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i11 = 0;
                }
                int i12 = !C26117w.m106865q(strM167905e) ? Integer.parseInt(strM167905e) : 0;
                knowledgeLogo = ImageUrlBuilder.m98169l(knowledgeLogo).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
            }
        }
        if (C26117w.m106865q(knowledgeLogo)) {
            C26119y.m106942q(this.f42117h, knowledgeLogo, this.f42119j, C8207R.drawable.ic_default_image);
            this.f42119j.setVisibility(0);
        } else {
            this.f42119j.setImageDrawable(this.f42117h.getResources().getDrawable(C8207R.drawable.ic_default_image));
            this.f42119j.setVisibility(0);
        }
        this.f42120k.setText(att_course.getKnowledgeLabel());
        this.f42120k.setVisibility(0);
        this.f42121l.setVisibility(8);
        String str2 = "来自-" + ("《" + att_course.getCourseName() + "》");
        SpannableString spannableString2 = new SpannableString(str2);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, str2.length(), 33);
        this.f42122m.setText(spannableString2);
        if (clickable) {
            return;
        }
        this.f46801c.setOnClickListener(new ViewOnClickListenerC12258a(att_course));
        this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC12259b());
        this.f42122m.setOnClickListener(new ViewOnClickListenerC12260c(att_course));
        this.f42122m.setOnLongClickListener(new ViewOnLongClickListenerC12261d());
    }

    public View getRlcontainer() {
        return this.f42123n;
    }

    /* renamed from: m */
    public void m47287m() {
        this.f42123n.setBackgroundResource(C16970h.m65785g(this.f42117h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f42120k.setTextColor(C16970h.m65782d(this.f42117h, C8207R.color.textcolor_black));
        this.f42121l.setTextColor(C16970h.m65782d(this.f42117h, C8207R.color.CommentTextColor2));
    }

    /* renamed from: p */
    public final Clazz m47288p(ForwardSetting forwardSetting) {
        Clazz clazz = new Clazz();
        Course course = new Course();
        ForwardCourse forwardCourse = forwardSetting.getCourse().getData().get(0);
        course.f23564id = forwardCourse.getId();
        course.imageurl = forwardCourse.getImageurl();
        course.name = forwardCourse.getName();
        course.teacherfactor = forwardCourse.getTeacherfactor();
        clazz.course = course;
        clazz.f23564id = forwardSetting.getId();
        clazz.bbsid = forwardSetting.getBbsid();
        clazz.chatid = forwardSetting.getChatid();
        clazz.isretire = forwardSetting.getIsretire();
        clazz.isstart = forwardSetting.isstart();
        clazz.state = forwardSetting.getState();
        return clazz;
    }

    public ViewAttachmentCourse(Context context, AttributeSet attrs) {
        super(context, attrs);
        m47285n(context);
    }
}
