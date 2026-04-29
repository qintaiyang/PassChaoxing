package com.chaoxing.aivoiceui.p209ui.chat.panel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.ppt.AiPPTGenerationPanel;
import p912r7.InterfaceC39478a;
import p912r7.InterfaceC39479b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MultimodalCardPanel extends FrameLayout {

    /* renamed from: a */
    public String f18124a;

    public MultimodalCardPanel(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m21146c() {
        this.f18124a = null;
        InterfaceC39478a interfaceC39478aM21144a = m21144a("13");
        if (interfaceC39478aM21144a instanceof AiPPTGenerationPanel) {
            ((AiPPTGenerationPanel) interfaceC39478aM21144a).m21158d();
        }
        setVisibility(8);
    }

    public MultimodalCardPanel(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public String m21145b(String str, int i11) {
        InterfaceC39478a interfaceC39478aM21144a = m21144a(this.f18124a);
        return interfaceC39478aM21144a != null ? interfaceC39478aM21144a.mo21151a(str, i11) : "";
    }

    /* renamed from: g */
    public void m21150g(String str) {
        this.f18124a = str;
        setChildVisible(str);
        setVisibility(0);
    }

    public String getChannelId() {
        return this.f18124a;
    }

    public MultimodalCardPanel(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setClickable(true);
        m21147d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setChildVisible(String str) {
        int i11;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof InterfaceC39478a) {
                if (TextUtils.equals(str, ((InterfaceC39478a) childAt).getChannelId())) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                childAt.setVisibility(i11);
            }
        }
    }

    /* renamed from: a */
    public InterfaceC39478a m21144a(String str) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            KeyEvent.Callback childAt = getChildAt(i11);
            if (childAt instanceof InterfaceC39478a) {
                InterfaceC39478a interfaceC39478a = (InterfaceC39478a) childAt;
                if (TextUtils.equals(str, interfaceC39478a.getChannelId())) {
                    return interfaceC39478a;
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public final void m21147d() {
        View.inflate(getContext(), C5947R.layout.cxai_view_panel_multimodal_card, this);
    }

    /* renamed from: e */
    public boolean m21148e() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public void m21149f(String str, AiChannelData aiChannelData) {
        InterfaceC39478a interfaceC39478aM21144a = m21144a(str);
        if (interfaceC39478aM21144a != null) {
            interfaceC39478aM21144a.setData(aiChannelData);
        }
    }

    public void setCallback(InterfaceC39479b interfaceC39479b) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            KeyEvent.Callback childAt = getChildAt(i11);
            if (childAt instanceof InterfaceC39478a) {
                ((InterfaceC39478a) childAt).setCallback(interfaceC39479b);
            }
        }
    }
}
