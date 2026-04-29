package com.chaoxing.mobile.opencourse;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.Att_CourseInfo;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentCourseInfo extends ViewAttachment {

    /* renamed from: h */
    public Context f74627h;

    /* renamed from: i */
    public GroupAvatar f74628i;

    /* renamed from: j */
    public TextView f74629j;

    /* renamed from: k */
    public TextView f74630k;

    /* renamed from: l */
    public TextView f74631l;

    /* renamed from: m */
    public View f74632m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ViewAttachmentCourseInfo$a */
    public class ViewOnClickListenerC20253a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f74633a;

        public ViewOnClickListenerC20253a(final String val$surl) {
            this.f74633a = val$surl;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f74633a == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle("加入课程");
            webViewerParams.setUrl(this.f74633a);
            webViewerParams.setUseClientTool(1);
            Intent intent = new Intent(ViewAttachmentCourseInfo.this.f74627h, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            v11.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ViewAttachmentCourseInfo$b */
    public class ViewOnLongClickListenerC20254b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC20254b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentCourseInfo.this.f46800b != null) {
                ViewAttachmentCourseInfo.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentCourseInfo(Context context) {
        super(context);
        this.f74627h = context;
        m80154b();
    }

    /* renamed from: b */
    public void m80154b() {
        this.f46801c = LayoutInflater.from(this.f74627h).inflate(C8207R.layout.view_attachment_courseinfo, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        this.f74628i = (GroupAvatar) this.f46801c.findViewById(C8207R.id.ivImage);
        this.f74630k = (TextView) this.f46801c.findViewById(C8207R.id.tvTitle);
        this.f74629j = (TextView) this.f46801c.findViewById(C8207R.id.tvTag);
        this.f74631l = (TextView) this.f46801c.findViewById(C8207R.id.tvClassName);
        this.f74632m = this.f46801c.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAtt_lesson() == null || attachment.getAttachmentType() != 21) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        Att_CourseInfo att_lesson = attachment.getAtt_lesson();
        if (att_lesson == null) {
            return;
        }
        String name = att_lesson.getName();
        String imageurl = att_lesson.getImageurl();
        String uname = att_lesson.getUname();
        String surl = att_lesson.getSurl();
        if (imageurl == null) {
            this.f74628i.setImageResource(C25727R.drawable.ic_group_head_item);
        } else {
            this.f74628i.setImage(imageurl);
            this.f74628i.setVisibility(0);
        }
        if (name == null) {
            this.f74631l.setVisibility(8);
        } else {
            this.f74631l.setText(name);
            this.f74631l.setVisibility(0);
        }
        if (uname == null) {
            this.f74630k.setVisibility(8);
        } else {
            this.f74630k.setText(uname);
            this.f74630k.setVisibility(0);
        }
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC20253a(surl));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC20254b());
        }
    }

    public View getRlcontainer() {
        return this.f74632m;
    }

    /* renamed from: j */
    public void m80155j() {
        this.f74632m.setBackgroundResource(C16970h.m65785g(this.f74627h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f74631l.setTextColor(C16970h.m65782d(this.f74627h, C8207R.color.textcolor_black));
        this.f74630k.setTextColor(C16970h.m65782d(this.f74627h, C8207R.color.CommentTextColor2));
    }

    public ViewAttachmentCourseInfo(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f74627h = context;
        m80154b();
    }
}
