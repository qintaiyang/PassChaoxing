package com.chaoxing.aivoiceui.p176ui.chat.panel.image;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aicore.data.AiTextToImageConfig;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p334r7.InterfaceC6773a;
import p334r7.InterfaceC6774b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTextToImagePanel extends RelativeLayout implements InterfaceC6773a, View.OnClickListener {

    /* renamed from: a */
    public ImageView f16398a;

    /* renamed from: b */
    public AiTextToImageConfig f16399b;

    /* renamed from: c */
    public InterfaceC6774b f16400c;

    public AiTextToImagePanel(Context context) {
        this(context, null);
    }

    public AiTextToImagePanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p334r7.InterfaceC6773a
    /* renamed from: a */
    public String mo17900a(String str, int i9) {
        return getContext().getString(C5421R.string.cxai_help_me_create_picture) + str;
    }

    /* renamed from: c */
    public final void m17902c() {
        if (this.f16400c == null || this.f16399b == null || getVisibility() != 0) {
            return;
        }
        this.f16400c.mo17373C6(this.f16399b.getHint());
    }

    @Override // p334r7.InterfaceC6773a
    public String getChannelId() {
        return AiChannelData.channel_text_to_image;
    }

    @Override // p334r7.InterfaceC6773a
    public void setCallback(InterfaceC6774b interfaceC6774b) {
        this.f16400c = interfaceC6774b;
    }

    public AiTextToImagePanel(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17901b();
    }

    /* renamed from: b */
    public final void m17901b() {
        ImageView imageView = (ImageView) View.inflate(getContext(), C5421R.layout.cxai_view_panel_text_to_image, this).findViewById(C5421R.id.iv_close);
        this.f16398a = imageView;
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6774b interfaceC6774b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16398a && (interfaceC6774b = this.f16400c) != null) {
            interfaceC6774b.mo17368A8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // p334r7.InterfaceC6773a
    public void setData(AiChannelData aiChannelData) {
        this.f16399b = aiChannelData.getTextToImageConfig();
        m17902c();
    }
}
