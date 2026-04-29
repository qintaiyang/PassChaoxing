package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentCloudFile extends ViewAttachment {

    /* renamed from: h */
    public Context f34942h;

    /* renamed from: i */
    public LayoutInflater f34943i;

    /* renamed from: j */
    public ImageView f34944j;

    /* renamed from: k */
    public TextView f34945k;

    /* renamed from: l */
    public TextView f34946l;

    /* renamed from: m */
    public TextView f34947m;

    /* renamed from: n */
    public View f34948n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ViewAttachmentCloudFile$a */
    public class RunnableC10292a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10292a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ViewAttachmentCloudFile.this.f34946l.getLineCount() == 1) {
                ViewAttachmentCloudFile.this.f34946l.setTextSize(16.0f);
            } else {
                ViewAttachmentCloudFile.this.f34946l.setTextSize(14.0f);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ViewAttachmentCloudFile$b */
    public class ViewOnClickListenerC10293b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f34949a;

        public ViewOnClickListenerC10293b(final Attachment val$attachment) {
            this.f34949a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CloudParams cloudParams = new CloudParams();
            cloudParams.setCloudDiskFile(C10355f0.m39518z(this.f34949a));
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(ViewAttachmentCloudFile.this.f34942h, cloudParams);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ViewAttachmentCloudFile$c */
    public class ViewOnLongClickListenerC10294c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10294c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentCloudFile.this.f46800b != null) {
                ViewAttachmentCloudFile.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentCloudFile(Context context) {
        super(context);
        m39289l(context);
    }

    /* renamed from: l */
    private void m39289l(Context context) {
        this.f34942h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f34943i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_cloud_file, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m39290m(this.f46801c);
    }

    /* renamed from: m */
    private void m39290m(View mContainer) {
        this.f34944j = (ImageView) mContainer.findViewById(C8207R.id.ivImage);
        this.f34945k = (TextView) mContainer.findViewById(C8207R.id.tvSize);
        this.f34946l = (TextView) mContainer.findViewById(C8207R.id.tvContent);
        this.f34947m = (TextView) mContainer.findViewById(C8207R.id.tvTime);
        this.f34948n = mContainer.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) throws NumberFormatException {
        double d11;
        if (attachment == null || attachment.getAttachmentType() != 18 || attachment.getAtt_clouddisk() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        this.f34944j.setVisibility(0);
        this.f34944j.setImageResource(C10355f0.m39440D(this.f34942h, att_clouddisk));
        if (C26117w.m106865q(att_clouddisk.getSize())) {
            this.f34945k.setVisibility(8);
        } else {
            try {
                d11 = Double.parseDouble(att_clouddisk.getSize());
            } catch (Exception e11) {
                e11.printStackTrace();
                d11 = 0.0d;
            }
            this.f34945k.setText(C10849w.m41364a(d11));
            this.f34945k.setVisibility(0);
        }
        if (C26117w.m106865q(att_clouddisk.getName())) {
            this.f34946l.setVisibility(8);
        } else {
            this.f34946l.setText(att_clouddisk.getName());
            this.f34946l.setVisibility(0);
            this.f46801c.post(new RunnableC10292a());
        }
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC10293b(attachment));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC10294c());
        }
    }

    public View getRlcontainer() {
        return this.f34948n;
    }

    /* renamed from: k */
    public void m39291k() {
        this.f34948n.setBackgroundResource(C16970h.m65785g(this.f34942h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f34946l.setTextColor(C16970h.m65782d(this.f34942h, C8207R.color.textcolor_black));
        this.f34945k.setTextColor(C16970h.m65782d(this.f34942h, C8207R.color.CommentTextColor2));
    }

    public ViewAttachmentCloudFile(Context context, AttributeSet attrs) {
        super(context, attrs);
        m39289l(context);
    }
}
