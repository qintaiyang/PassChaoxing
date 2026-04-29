package com.chaoxing.aivoiceui.p209ui.chat.panel.image;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aicore.data.AiTextToImageConfig;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p912r7.InterfaceC39478a;
import p912r7.InterfaceC39479b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTextToImagePanel extends RelativeLayout implements InterfaceC39478a, View.OnClickListener {

    /* renamed from: a */
    public ImageView f18125a;

    /* renamed from: b */
    public AiTextToImageConfig f18126b;

    /* renamed from: c */
    public InterfaceC39479b f18127c;

    public AiTextToImagePanel(Context context) {
        this(context, null);
    }

    public AiTextToImagePanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p912r7.InterfaceC39478a
    /* renamed from: a */
    public String mo21151a(String str, int i11) {
        return getContext().getString(C5947R.string.cxai_help_me_create_picture) + str;
    }

    /* renamed from: c */
    public final void m21153c() {
        if (this.f18127c == null || this.f18126b == null || getVisibility() != 0) {
            return;
        }
        this.f18127c.mo20632C6(this.f18126b.getHint());
    }

    @Override // p912r7.InterfaceC39478a
    public String getChannelId() {
        return "12";
    }

    @Override // p912r7.InterfaceC39478a
    public void setCallback(InterfaceC39479b interfaceC39479b) {
        this.f18127c = interfaceC39479b;
    }

    public AiTextToImagePanel(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21152b();
    }

    /* renamed from: b */
    public final void m21152b() {
        ImageView imageView = (ImageView) View.inflate(getContext(), C5947R.layout.cxai_view_panel_text_to_image, this).findViewById(C5947R.id.iv_close);
        this.f18125a = imageView;
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC39479b interfaceC39479b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18125a && (interfaceC39479b = this.f18127c) != null) {
            interfaceC39479b.mo20627A8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // p912r7.InterfaceC39478a
    public void setData(AiChannelData aiChannelData) {
        this.f18126b = aiChannelData.getTextToImageConfig();
        m21153c();
    }
}
