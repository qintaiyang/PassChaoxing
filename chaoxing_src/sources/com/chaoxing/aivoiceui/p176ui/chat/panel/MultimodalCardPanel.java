package com.chaoxing.aivoiceui.p176ui.chat.panel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.ppt.AiPPTGenerationPanel;
import p334r7.InterfaceC6773a;
import p334r7.InterfaceC6774b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MultimodalCardPanel extends FrameLayout {

    /* renamed from: a */
    public String f16397a;

    public MultimodalCardPanel(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m17895c() {
        this.f16397a = null;
        InterfaceC6773a interfaceC6773aM17893a = m17893a(AiChannelData.channel_ppt);
        if (interfaceC6773aM17893a instanceof AiPPTGenerationPanel) {
            ((AiPPTGenerationPanel) interfaceC6773aM17893a).m17907d();
        }
        setVisibility(8);
    }

    public MultimodalCardPanel(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public String m17894b(String str, int i9) {
        InterfaceC6773a interfaceC6773aM17893a = m17893a(this.f16397a);
        return interfaceC6773aM17893a != null ? interfaceC6773aM17893a.mo17900a(str, i9) : "";
    }

    /* renamed from: g */
    public void m17899g(String str) {
        this.f16397a = str;
        setChildVisible(str);
        setVisibility(0);
    }

    public String getChannelId() {
        return this.f16397a;
    }

    public MultimodalCardPanel(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        setClickable(true);
        m17896d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setChildVisible(String str) {
        int i9;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof InterfaceC6773a) {
                if (TextUtils.equals(str, ((InterfaceC6773a) childAt).getChannelId())) {
                    i9 = 0;
                } else {
                    i9 = 8;
                }
                childAt.setVisibility(i9);
            }
        }
    }

    /* renamed from: a */
    public InterfaceC6773a m17893a(String str) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            KeyEvent.Callback childAt = getChildAt(i9);
            if (childAt instanceof InterfaceC6773a) {
                InterfaceC6773a interfaceC6773a = (InterfaceC6773a) childAt;
                if (TextUtils.equals(str, interfaceC6773a.getChannelId())) {
                    return interfaceC6773a;
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public final void m17896d() {
        View.inflate(getContext(), C5421R.layout.cxai_view_panel_multimodal_card, this);
    }

    /* renamed from: e */
    public boolean m17897e() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public void m17898f(String str, AiChannelData aiChannelData) {
        InterfaceC6773a interfaceC6773aM17893a = m17893a(str);
        if (interfaceC6773aM17893a != null) {
            interfaceC6773aM17893a.setData(aiChannelData);
        }
    }

    public void setCallback(InterfaceC6774b interfaceC6774b) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            KeyEvent.Callback childAt = getChildAt(i9);
            if (childAt instanceof InterfaceC6773a) {
                ((InterfaceC6773a) childAt).setCallback(interfaceC6774b);
            }
        }
    }
}
