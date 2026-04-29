package com.chaoxing.aivoiceui.p209ui.chat.adapter.ask;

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
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.model.MessageImageInfo;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiAgentImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p599g7.C33271j;
import p762m7.InterfaceC37685f;
import p779n7.InterfaceC37884b;
import p978u5.AbstractC40454m;
import p978u5.C40444c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskImageView extends FrameLayout implements InterfaceC37884b, C33271j.b, View.OnClickListener {

    /* renamed from: a */
    public AiAgentImageView f18062a;

    /* renamed from: b */
    public Uri f18063b;

    public AiAskImageView(@NonNull Context context) {
        this(context, null);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40444c c40444c = (C40444c) abstractC40454m;
        this.f18063b = m21068e(c40444c.m164386C0());
        Size sizeM21066b = m21066b(c40444c);
        this.f18062a.m21569c(sizeM21066b.getWidth(), sizeM21066b.getHeight());
        if (this.f18063b == null) {
            this.f18062a.setImageResource(C5947R.drawable.cxai_ic_resource_default);
        } else if (sizeM21066b.getWidth() != 0 && sizeM21066b.getHeight() != 0) {
            ComponentCallbacks2C5403c.m17354E(getContext()).mo17593u().mo17509k(this.f18063b).mo18336x0(C5947R.drawable.cxai_ic_resource_default).mo18337y(C5947R.drawable.cxai_ic_resource_default).m17547m1(this.f18062a);
        } else {
            this.f18062a.setImageResource(C5947R.drawable.cxai_ic_resource_default);
            C33271j.m135051d().m135054e(this, abstractC40454m.m164478j(), this.f18063b, this);
        }
    }

    public AiAskImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        if (this.f18063b != null) {
            C33271j.m135051d().m135052b(getContext(), this.f18063b.toString());
        }
    }

    public AiAskImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21067d();
    }

    /* renamed from: b */
    public static Size m21066b(C40444c c40444c) {
        AiAgentImage aiAgentImageM164386C0 = c40444c.m164386C0();
        if (aiAgentImageM164386C0.getWidth() > 0 && aiAgentImageM164386C0.getHeight() > 0) {
            return new Size(aiAgentImageM164386C0.getWidth(), aiAgentImageM164386C0.getHeight());
        }
        if (c40444c.m164476i() != null && c40444c.m164476i().getImageInfos() != null) {
            for (MessageImageInfo messageImageInfo : c40444c.m164476i().getImageInfos()) {
                if (TextUtils.equals(aiAgentImageM164386C0.getUrl(), messageImageInfo.getUri())) {
                    return new Size(messageImageInfo.getWidth(), messageImageInfo.getHeight());
                }
            }
        }
        return new Size(0, 0);
    }

    /* renamed from: d */
    private void m21067d() {
        AiAgentImageView aiAgentImageView = (AiAgentImageView) View.inflate(getContext(), C5947R.layout.cxai_view_chat_ask_image, this).findViewById(C5947R.id.iv_ask_image);
        this.f18062a = aiAgentImageView;
        aiAgentImageView.setOnClickListener(this);
    }

    /* renamed from: e */
    public static Uri m21068e(AiAgentImage aiAgentImage) {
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

    @Override // p599g7.C33271j.b
    /* renamed from: a */
    public void mo20522a(Drawable drawable) {
        this.f18062a.m21569c(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f18062a.setImageDrawable(drawable);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C5993c.m20588a().mo4019k(getContext(), this.f18063b);
        NBSActionInstrumentation.onClickEventExit();
    }
}
