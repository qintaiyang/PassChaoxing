package com.chaoxing.aivoiceui.p176ui.chat.adapter.ask;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.model.MessageImageInfo;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiAgentImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p219g7.C5921j;
import p279m7.InterfaceC6246f;
import p289n7.InterfaceC6294b;
import p363u5.AbstractC7384m;
import p363u5.C7374c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskImageView extends FrameLayout implements InterfaceC6294b, C5921j.b, View.OnClickListener {

    /* renamed from: a */
    public AiAgentImageView f16335a;

    /* renamed from: b */
    public Uri f16336b;

    public AiAskImageView(@NonNull Context context) {
        this(context, null);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7374c c7374c = (C7374c) abstractC7384m;
        this.f16336b = m17817e(c7374c.m24608C0());
        Size sizeM17815b = m17815b(c7374c);
        this.f16335a.m18320c(sizeM17815b.getWidth(), sizeM17815b.getHeight());
        if (this.f16336b == null) {
            this.f16335a.setImageResource(C5421R.drawable.cxai_ic_resource_default);
        } else if (sizeM17815b.getWidth() != 0 && sizeM17815b.getHeight() != 0) {
            ComponentCallbacks2C4877c.m14084E(getContext()).m14323u().mo14239k(this.f16336b).m15066x0(C5421R.drawable.cxai_ic_resource_default).m15067y(C5421R.drawable.cxai_ic_resource_default).m14277m1(this.f16335a);
        } else {
            this.f16335a.setImageResource(C5421R.drawable.cxai_ic_resource_default);
            C5921j.m19974d().m19977e(this, abstractC7384m.m24700j(), this.f16336b, this);
        }
    }

    public AiAskImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        if (this.f16336b != null) {
            C5921j.m19974d().m19975b(getContext(), this.f16336b.toString());
        }
    }

    public AiAskImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17816d();
    }

    /* renamed from: b */
    public static Size m17815b(C7374c c7374c) {
        AiAgentImage aiAgentImageM24608C0 = c7374c.m24608C0();
        if (aiAgentImageM24608C0.getWidth() > 0 && aiAgentImageM24608C0.getHeight() > 0) {
            return new Size(aiAgentImageM24608C0.getWidth(), aiAgentImageM24608C0.getHeight());
        }
        if (c7374c.m24698i() != null && c7374c.m24698i().getImageInfos() != null) {
            for (MessageImageInfo messageImageInfo : c7374c.m24698i().getImageInfos()) {
                if (TextUtils.equals(aiAgentImageM24608C0.getUrl(), messageImageInfo.getUri())) {
                    return new Size(messageImageInfo.getWidth(), messageImageInfo.getHeight());
                }
            }
        }
        return new Size(0, 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, com.chaoxing.aivoiceui.ui.chat.widget.AiAgentImageView] */
    /* renamed from: d */
    private void m17816d() {
        ?? r02 = (AiAgentImageView) View.inflate(getContext(), C5421R.layout.cxai_view_chat_ask_image, this).findViewById(C5421R.id.iv_ask_image);
        this.f16335a = r02;
        r02.setOnClickListener(this);
    }

    /* renamed from: e */
    public static Uri m17817e(AiAgentImage aiAgentImage) {
        try {
            if (!TextUtils.isEmpty(aiAgentImage.getLocalUri())) {
                return Uri.parse(aiAgentImage.getLocalUri());
            }
            if (!TextUtils.isEmpty(aiAgentImage.getUrl())) {
                return Uri.parse(aiAgentImage.getUrl());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p219g7.C5921j.b
    /* renamed from: a */
    public void mo17263a(Drawable drawable) {
        this.f16335a.m18320c(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f16335a.setImageDrawable(drawable);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C5467c.m17329a().mo1982k(getContext(), this.f16336b);
        NBSActionInstrumentation.onClickEventExit();
    }
}
