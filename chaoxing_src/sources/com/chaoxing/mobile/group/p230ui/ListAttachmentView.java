package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.widget.ViewAttachmentChatCourse;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.live.LiveParams;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ListAttachmentView extends FrameLayout {

    /* renamed from: a */
    public Context f53147a;

    /* renamed from: b */
    public ViewAttachment f53148b;

    /* renamed from: c */
    public TextView f53149c;

    /* renamed from: d */
    public InterfaceC15224b f53150d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ListAttachmentView$a */
    public class C15223a implements ViewAttachment.InterfaceC13654a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f53151a;

        public C15223a(final Attachment val$attachment) {
            this.f53151a = val$attachment;
        }

        @Override // com.chaoxing.mobile.group.ViewAttachment.InterfaceC13654a
        /* renamed from: a */
        public void mo52512a() {
            if (ListAttachmentView.this.f53150d != null) {
                ListAttachmentView.this.f53150d.m58784a(this.f53151a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ListAttachmentView$b */
    public interface InterfaceC15224b {
        /* renamed from: a */
        void m58784a(Attachment attachment);
    }

    public ListAttachmentView(@NonNull Context context) {
        this(context, null);
    }

    public ListAttachmentView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final void m58782b() {
        View viewInflate = LayoutInflater.from(this.f53147a).inflate(C8207R.layout.layout_list_attachmentview, (ViewGroup) null);
        this.f53148b = (ViewAttachment) viewInflate.findViewById(C8207R.id.attachment);
        this.f53149c = (TextView) viewInflate.findViewById(C8207R.id.tvContent);
        addView(viewInflate);
    }

    /* renamed from: c */
    public void m58783c(List<Attachment> attachments, C16694s1 mLiveHelper) {
        LiveParams liveParams;
        if (attachments == null || attachments.isEmpty()) {
            setVisibility(8);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f53148b.getLayoutParams();
        if (attachments.size() > 1) {
            marginLayoutParams.bottomMargin = 0;
            this.f53149c.setText("共有" + attachments.size() + "个附件");
            this.f53149c.setVisibility(0);
        } else {
            this.f53149c.setVisibility(8);
            marginLayoutParams.bottomMargin = (int) C6514d.m23592a(this.f53147a, 10.0f);
        }
        this.f53148b.setLayoutParams(marginLayoutParams);
        Attachment attachment = attachments.get(0);
        if (mLiveHelper != null && attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getType() == 4 && (liveParams = (LiveParams) att_chat_course.getLiveParams(LiveParams.class)) != null) {
                att_chat_course.setLiveStatus(mLiveHelper.m64786l(liveParams.getStreamName(), liveParams.getVdoid()));
            }
        }
        this.f53148b.mo38883c(attachment, true);
        ViewAttachment viewAttachment = this.f53148b.f46799a;
        if (viewAttachment instanceof ViewAttachmentChatCourse) {
            ViewAttachmentChatCourse viewAttachmentChatCourse = (ViewAttachmentChatCourse) viewAttachment;
            if (attachment.getAtt_chat_course().getType() != 4) {
                viewAttachmentChatCourse.m38887p();
            }
        }
        this.f53148b.setOnContentLongClickListener(new C15223a(attachment));
        setVisibility(0);
    }

    public void setOnAttachmentLongClickListener(InterfaceC15224b onAttachmentLongClickListener) {
        this.f53150d = onAttachmentLongClickListener;
    }

    public ListAttachmentView(@NonNull Context context, @Nullable AttributeSet attrs, @AttrRes int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f53147a = context;
        m58782b();
    }
}
