package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttMapLocation;
import com.chaoxing.mobile.chat.p217ui.ShowLocationMapActivity;
import com.chaoxing.mobile.group.ViewAttachment;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentMapLocation extends ViewAttachment {

    /* renamed from: h */
    public CircleImageView f34382h;

    /* renamed from: i */
    public TextView f34383i;

    /* renamed from: j */
    public TextView f34384j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentMapLocation$a */
    public class ViewOnClickListenerC10190a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttMapLocation f34385a;

        public ViewOnClickListenerC10190a(final AttMapLocation val$attMapLocation) {
            this.f34385a = val$attMapLocation;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(ViewAttachmentMapLocation.this.getContext(), (Class<?>) ShowLocationMapActivity.class);
            intent.putExtra("mapLocation", this.f34385a);
            ViewAttachmentMapLocation.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentMapLocation$b */
    public class ViewOnLongClickListenerC10191b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10191b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentMapLocation.this.f46800b != null) {
                ViewAttachmentMapLocation.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentMapLocation(Context context) {
        super(context);
        m38914b();
    }

    public ViewAttachmentMapLocation(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38914b();
    }

    /* renamed from: b */
    private void m38914b() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_attachment_map_location, this);
        this.f46801c = this;
        this.f34382h = (CircleImageView) C6783l.m24761k(this, C8207R.id.ivImage);
        this.f34383i = (TextView) C6783l.m24761k(this, C8207R.id.tvTitle);
        this.f34384j = (TextView) C6783l.m24761k(this, C8207R.id.tvContent);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(Attachment attachment, boolean clickable) {
        AttMapLocation att_map_location = attachment.getAtt_map_location();
        if (att_map_location != null) {
            C26119y.m106942q(getContext(), att_map_location.getIconUrl(), this.f34382h, C25727R.drawable.ic_resource_default);
            this.f34384j.setText(att_map_location.getAddress());
            if (clickable) {
                setOnClickListener(new ViewOnClickListenerC10190a(att_map_location));
                setOnLongClickListener(new ViewOnLongClickListenerC10191b());
            }
        }
    }

    public View getRlcontainer() {
        return this;
    }
}
