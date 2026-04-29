package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewUnsupportedType;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ne.C37915k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentMessageForSearchView extends RelativeLayout {

    /* renamed from: a */
    public AttachmentView f33609a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.AttachmentMessageForSearchView$a */
    public class ViewOnLongClickListenerC10049a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ View.OnLongClickListener f33610a;

        public ViewOnLongClickListenerC10049a(final View.OnLongClickListener val$l) {
            this.f33610a = val$l;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            this.f33610a.onLongClick(AttachmentMessageForSearchView.this.f33609a);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public AttachmentMessageForSearchView(Context context) {
        super(context);
        m38381b();
    }

    public void setAttachment(Attachment attachment) {
        this.f33609a = null;
        removeAllViews();
        if (attachment == null) {
            this.f33609a = new AttachmentViewUnsupportedType(getContext());
            return;
        }
        C10006b0.b bVarM38169e = C10006b0.m38164f().m38169e(attachment);
        if (bVarM38169e != null) {
            View viewM38179h = bVarM38169e.m38179h();
            if (viewM38179h == null || viewM38179h.getParent() != null) {
                m38382c(attachment);
                bVarM38169e.m38181j(this.f33609a);
            } else {
                this.f33609a = (AttachmentView) viewM38179h;
            }
        } else {
            m38382c(attachment);
        }
        addView(this.f33609a, new RelativeLayout.LayoutParams(-1, -1));
    }

    public AttachmentMessageForSearchView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38381b();
    }

    /* renamed from: c */
    public final void m38382c(Attachment attachment) {
        AttachmentView attachmentViewM156012a = C37915k.m156012a(getContext(), attachment);
        this.f33609a = attachmentViewM156012a;
        attachmentViewM156012a.setAttachment(attachment);
        this.f33609a.mo31886h();
    }

    @Override // android.view.View
    public void setOnLongClickListener(final View.OnLongClickListener l11) {
        super.setOnLongClickListener(l11);
        if (l11 == null) {
            this.f33609a.setOnLongClickListener(null);
        } else {
            this.f33609a.setOnLongClickListener(new ViewOnLongClickListenerC10049a(l11));
        }
    }

    /* renamed from: b */
    public final void m38381b() {
    }
}
