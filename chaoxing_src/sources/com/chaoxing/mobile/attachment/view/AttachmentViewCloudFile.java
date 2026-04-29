package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.text.DecimalFormat;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewCloudFile extends AttachmentView {

    /* renamed from: m */
    public ViewGroup f27189m;

    /* renamed from: n */
    public View f27190n;

    /* renamed from: o */
    public RoundedImageView f27191o;

    /* renamed from: p */
    public TextView f27192p;

    /* renamed from: q */
    public TextView f27193q;

    /* renamed from: r */
    public ImageView f27194r;

    /* renamed from: s */
    public ImageView f27195s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCloudFile$a */
    public class ViewOnClickListenerC8361a implements View.OnClickListener {
        public ViewOnClickListenerC8361a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCloudFile.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCloudFile$b */
    public class ViewOnClickListenerC8362b implements View.OnClickListener {
        public ViewOnClickListenerC8362b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCloudFile attachmentViewCloudFile = AttachmentViewCloudFile.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCloudFile.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewCloudFile.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewCloudFile(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewCloudFile(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    public static String m31917j(double d11) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat("#.0");
            if (d11 < 1024.0d) {
                if (d11 == 0.0d) {
                    return "";
                }
                return decimalFormat.format(d11) + NBSSpanMetricUnit.Byte;
            }
            if (d11 < 1048576.0d) {
                double d12 = d11 / 1024.0d;
                if (d12 == 0.0d) {
                    return "";
                }
                return decimalFormat.format(d12) + NBSSpanMetricUnit.Kilobytes;
            }
            if (d11 < 1.073741824E9d) {
                double d13 = d11 / 1048576.0d;
                if (d13 == 0.0d) {
                    return "";
                }
                return decimalFormat.format(d13) + NBSSpanMetricUnit.Megabytes;
            }
            double d14 = d11 / 1.073741824E9d;
            if (d14 == 0.0d) {
                return "";
            }
            return decimalFormat.format(d14) + "GB";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: k */
    private void m31918k() {
        setOnClickListener(new ViewOnClickListenerC8362b());
        this.f27195s.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.attachment.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentViewCloudFile.m31916i(this.f27634a, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27192p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() throws NumberFormatException {
        double d11;
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_clouddisk() == null) {
            mo31894f();
            return;
        }
        AttCloudDiskFile att_clouddisk = this.f27118g.getAtt_clouddisk();
        this.f27191o.setImageResource(C37916l.m156016d().mo156035a(getContext(), att_clouddisk));
        if (C33960f.m137127c(att_clouddisk.getSize())) {
            this.f27193q.setVisibility(8);
        } else {
            try {
                d11 = Double.parseDouble(att_clouddisk.getSize());
            } catch (Exception unused) {
                d11 = 0.0d;
            }
            String strM31917j = m31917j(d11);
            if (C33960f.m137127c(strM31917j)) {
                this.f27193q.setVisibility(8);
            } else {
                this.f27193q.setText(strM31917j);
                this.f27193q.setVisibility(0);
            }
        }
        if (C33960f.m137127c(att_clouddisk.getName())) {
            this.f27192p.setVisibility(8);
        } else {
            this.f27192p.setVisibility(0);
            if (!C33960f.m137129e(att_clouddisk.getName())) {
                this.f27192p.setText(att_clouddisk.getName());
            }
        }
        if (this.f27116e == 1) {
            this.f27194r.setVisibility(0);
            this.f27194r.setOnClickListener(new ViewOnClickListenerC8361a());
        } else {
            this.f27194r.setVisibility(8);
            this.f27194r.setOnClickListener(null);
        }
        m31895g(this.f27194r, this.f27189m);
        m31918k();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setCommonUseButtonVisible(boolean z11) {
        ImageView imageView = this.f27195s;
        if (imageView != null) {
            imageView.setVisibility(z11 ? 0 : 8);
        }
    }

    public AttachmentViewCloudFile(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_cloud_file, (ViewGroup) this, true);
        this.f27190n = findViewById(C8279R.id.cloud_file);
        this.f27191o = (RoundedImageView) findViewById(C8279R.id.iv_cloud_icon);
        this.f27192p = (TextView) findViewById(C8279R.id.tv_cloud_title);
        this.f27193q = (TextView) findViewById(C8279R.id.tv_cloud_size);
        this.f27194r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27189m = (ViewGroup) findViewById(C8279R.id.llContainer);
        this.f27195s = (ImageView) findViewById(C8279R.id.iv_add_common_use);
    }

    /* renamed from: i */
    public static /* synthetic */ void m31916i(AttachmentViewCloudFile attachmentViewCloudFile, View view) {
        attachmentViewCloudFile.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AttachmentView.InterfaceC8344b interfaceC8344b = attachmentViewCloudFile.f27115d;
        if (interfaceC8344b != null) {
            interfaceC8344b.mo31897a(attachmentViewCloudFile.f27118g);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
