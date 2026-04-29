package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import nr.C38004i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentRemind extends ViewAttachment {

    /* renamed from: h */
    public Context f69264h;

    /* renamed from: i */
    public LayoutInflater f69265i;

    /* renamed from: j */
    public ImageView f69266j;

    /* renamed from: k */
    public TextView f69267k;

    /* renamed from: l */
    public TextView f69268l;

    /* renamed from: m */
    public View f69269m;

    /* renamed from: n */
    public View f69270n;

    /* renamed from: o */
    public TextView f69271o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentRemind$a */
    public class ViewOnClickListenerC18935a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttRemind f69272a;

        public ViewOnClickListenerC18935a(final AttRemind val$attRemind) {
            this.f69272a = val$attRemind;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C38004i.m156556g(ViewAttachmentRemind.this.f69264h, Long.valueOf(this.f69272a.getCreatTime()), Long.valueOf(this.f69272a.getHappenTime()), this.f69272a.getRemindContent());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentRemind$b */
    public class ViewOnLongClickListenerC18936b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18936b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentRemind.this.f46800b != null) {
                ViewAttachmentRemind.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentRemind(Context context) {
        super(context);
        m74552l(context);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 27 || attachment.getAtt_remind() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AttRemind att_remind = attachment.getAtt_remind();
        m74555k(att_remind);
        this.f69268l.setText(m74555k(att_remind));
        this.f69267k.setText(att_remind.getRemindContent());
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC18935a(att_remind));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC18936b());
        } else {
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
        }
    }

    /* renamed from: l */
    private void m74552l(Context context) {
        this.f69264h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69265i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.accessory_remind, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m74553m(this.f46801c);
        this.f69270n.setMinimumHeight((int) C6514d.m23592a(this.f69264h, 70.0f));
    }

    /* renamed from: m */
    private void m74553m(View mContainer) {
        this.f69270n = mContainer.findViewById(C8207R.id.vMainContent);
        this.f69266j = (ImageView) mContainer.findViewById(C8207R.id.ivImage);
        this.f69267k = (TextView) mContainer.findViewById(C8207R.id.tvTitle);
        this.f69268l = (TextView) mContainer.findViewById(C8207R.id.tvTime);
        this.f69269m = mContainer.findViewById(C8207R.id.rlcontainer);
        this.f69271o = (TextView) mContainer.findViewById(C8207R.id.tvShowTimeTag);
    }

    public View getRlcontainer() {
        return this.f69269m;
    }

    /* renamed from: j */
    public void m74554j() {
        this.f69269m.setBackgroundResource(C16970h.m65785g(this.f69264h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f69267k.setTextColor(C16970h.m65782d(this.f69264h, C8207R.color.CommentTextColor));
        this.f69268l.setTextColor(C16970h.m65782d(this.f69264h, C8207R.color.CommentTextColor2));
        this.f69271o.setTextColor(C16970h.m65782d(this.f69264h, C8207R.color.CommentTextColor2));
    }

    public ViewAttachmentRemind(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74552l(context);
    }

    /* renamed from: k */
    public final String m74555k(AttRemind attRemind) {
        return new SimpleDateFormat("yyyy年MM月dd HH:mm").format(new Date(attRemind.getHappenTime()));
    }
}
