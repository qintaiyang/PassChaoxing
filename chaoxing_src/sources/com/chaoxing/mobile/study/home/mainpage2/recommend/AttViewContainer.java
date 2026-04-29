package com.chaoxing.mobile.study.home.mainpage2.recommend;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewGroup;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttViewContainer extends RelativeLayout {

    /* renamed from: d */
    public static final int f82825d = 32;

    /* renamed from: a */
    public AttachmentViewLayout f82826a;

    /* renamed from: b */
    public View f82827b;

    /* renamed from: c */
    public TextView f82828c;

    public AttViewContainer(Context context) {
        this(context, null);
    }

    public AttViewContainer(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setAttAddCommonUseVisible(boolean visible) {
        AttachmentView attachmentViewM31944j = this.f82826a.m31944j(0);
        if (attachmentViewM31944j != null) {
            attachmentViewM31944j.setCommonUseButtonVisible(visible);
        }
    }

    public void setAttachments(List<Attachment> attachmentList) throws Resources.NotFoundException {
        if (attachmentList == null || attachmentList.isEmpty()) {
            return;
        }
        List<Attachment> listSubList = attachmentList.subList(0, 1);
        this.f82826a.m31950p(0.0f, 0);
        this.f82826a.setAttachmentList(listSubList);
        this.f82826a.setVisibility(0);
        AttachmentView attachmentViewM31944j = this.f82826a.m31944j(0);
        if (attachmentViewM31944j instanceof AttachmentViewGroup) {
            attachmentViewM31944j.setStyle(101);
            attachmentViewM31944j.setAttachment(listSubList.get(0));
            attachmentViewM31944j.mo31886h();
        }
        if (attachmentViewM31944j != null) {
            attachmentViewM31944j.setAttBackground(getResources().getDrawable(C8207R.drawable.shape_main_recommend_attachment2));
        }
        int size = attachmentList.size();
        this.f82828c.setText(String.format("共%d个附件", Integer.valueOf(size)));
        this.f82827b.setVisibility(size > 1 ? 0 : 8);
        setVisibility(0);
    }

    public void setOnItemAddCommonUseListener(AttachmentViewLayout.InterfaceC8391f onItemAddCommonUseListener) {
        this.f82826a.setOnItemAddCommonUseListener(onItemAddCommonUseListener);
    }

    public AttViewContainer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m89620a();
    }

    /* renamed from: a */
    public final void m89620a() {
        View.inflate(getContext(), C8207R.layout.view_main_recommend_attachment, this);
        this.f82826a = (AttachmentViewLayout) findViewById(C8207R.id.view_attachments);
        this.f82827b = findViewById(C8207R.id.ll_att_count);
        this.f82828c = (TextView) findViewById(C8207R.id.tv_att_count);
    }
}
