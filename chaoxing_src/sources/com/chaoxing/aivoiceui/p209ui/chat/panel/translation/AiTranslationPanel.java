package com.chaoxing.aivoiceui.p209ui.chat.panel.translation;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aicore.data.AiTranslationData;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.translation.ViewOnTouchListenerC6061a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p912r7.C39480c;
import p912r7.InterfaceC39478a;
import p912r7.InterfaceC39479b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTranslationPanel extends RelativeLayout implements InterfaceC39478a, View.OnClickListener {

    /* renamed from: a */
    public View f18245a;

    /* renamed from: b */
    public TextView f18246b;

    /* renamed from: c */
    public View f18247c;

    /* renamed from: d */
    public TextView f18248d;

    /* renamed from: e */
    public ImageView f18249e;

    /* renamed from: f */
    public View f18250f;

    /* renamed from: g */
    public View f18251g;

    /* renamed from: h */
    public ViewOnTouchListenerC6061a f18252h;

    /* renamed from: i */
    public AiTranslationData f18253i;

    /* renamed from: j */
    public InterfaceC39479b f18254j;

    public AiTranslationPanel(Context context) {
        this(context, null);
    }

    public AiTranslationPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public static String m21319c(List<String> list, int i11) {
        return (list == null || i11 < 0 || i11 >= list.size()) ? "" : list.get(i11);
    }

    /* renamed from: e */
    private void m21321e() {
        if (this.f18254j == null || this.f18253i == null || getVisibility() != 0) {
            return;
        }
        this.f18254j.mo20632C6(this.f18253i.getHint());
    }

    /* renamed from: f */
    public final void m21322f(String str, boolean z11) {
        AiTranslationData aiTranslationData = this.f18253i;
        if (aiTranslationData == null) {
            return;
        }
        if (z11) {
            this.f18253i.setFromPos(aiTranslationData.getTrans_from().indexOf(str));
        } else {
            this.f18253i.setToPos(aiTranslationData.getTrans_to().indexOf(str));
        }
        m21325i();
        this.f18252h.m21333c();
    }

    /* renamed from: g */
    public final void m21323g() {
        AiTranslationData aiTranslationData = this.f18253i;
        if (aiTranslationData == null) {
            return;
        }
        List<String> trans_from = aiTranslationData.getTrans_from();
        List<String> trans_to = this.f18253i.getTrans_to();
        TranslationHistory translationHistoryM160268b = C39480c.m160268b();
        if (translationHistoryM160268b != null && !TextUtils.isEmpty(translationHistoryM160268b.getFrom()) && !TextUtils.isEmpty(translationHistoryM160268b.getTo())) {
            int iIndexOf = trans_from != null ? trans_from.indexOf(translationHistoryM160268b.getFrom()) : 0;
            int iIndexOf2 = trans_to != null ? trans_to.indexOf(translationHistoryM160268b.getTo()) : 0;
            this.f18253i.setFromPos(Math.max(0, iIndexOf));
            this.f18253i.setToPos(Math.max(0, iIndexOf2));
            return;
        }
        int def_checked = this.f18253i.getDef_checked();
        if (trans_to == null || def_checked >= trans_to.size()) {
            def_checked = 0;
        }
        this.f18253i.setFromPos(0);
        this.f18253i.setToPos(Math.max(0, def_checked));
    }

    @Override // p912r7.InterfaceC39478a
    public String getChannelId() {
        return "9";
    }

    /* renamed from: h */
    public final void m21324h() {
        AiTranslationData aiTranslationData = this.f18253i;
        if (aiTranslationData == null) {
            return;
        }
        String strM21319c = m21319c(aiTranslationData.getTrans_from(), this.f18253i.getFromPos());
        String strM21319c2 = m21319c(this.f18253i.getTrans_to(), this.f18253i.getToPos());
        if (TextUtils.isEmpty(strM21319c) || TextUtils.isEmpty(strM21319c2)) {
            return;
        }
        TranslationHistory translationHistory = new TranslationHistory();
        translationHistory.setFrom(strM21319c);
        translationHistory.setTo(strM21319c2);
        C39480c.m160270d(translationHistory);
    }

    /* renamed from: i */
    public final void m21325i() {
        AiTranslationData aiTranslationData = this.f18253i;
        if (aiTranslationData != null) {
            String strM21319c = m21319c(aiTranslationData.getTrans_from(), this.f18253i.getFromPos());
            String strM21319c2 = m21319c(this.f18253i.getTrans_to(), this.f18253i.getToPos());
            this.f18246b.setText(strM21319c);
            this.f18248d.setText(strM21319c2);
        }
    }

    /* renamed from: j */
    public final void m21326j(View view) {
        if (this.f18253i == null) {
            return;
        }
        if (this.f18252h.m21336f()) {
            this.f18252h.m21333c();
        } else {
            this.f18252h.m21340j(view, this.f18253i, view == this.f18245a);
        }
    }

    /* renamed from: k */
    public View m21327k() {
        return this.f18251g;
    }

    /* renamed from: l */
    public View m21328l() {
        return this.f18250f;
    }

    @Override // p912r7.InterfaceC39478a
    public void setCallback(InterfaceC39479b interfaceC39479b) {
        this.f18254j = interfaceC39479b;
    }

    @Override // p912r7.InterfaceC39478a
    public void setData(AiChannelData aiChannelData) {
        this.f18253i = aiChannelData != null ? aiChannelData.getTranslationData() : null;
        m21323g();
        m21325i();
        m21321e();
    }

    public AiTranslationPanel(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21320d();
    }

    /* renamed from: d */
    private void m21320d() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_panel_translation, this);
        this.f18245a = viewInflate.findViewById(C5947R.id.ll_translation_from);
        this.f18246b = (TextView) viewInflate.findViewById(C5947R.id.tv_from);
        this.f18247c = viewInflate.findViewById(C5947R.id.ll_translation_to);
        this.f18248d = (TextView) viewInflate.findViewById(C5947R.id.tv_to);
        this.f18249e = (ImageView) viewInflate.findViewById(C5947R.id.iv_translation_close);
        this.f18250f = viewInflate.findViewById(C5947R.id.ll_translate_by_photo);
        this.f18251g = viewInflate.findViewById(C5947R.id.ll_translate_by_image);
        this.f18252h = new ViewOnTouchListenerC6061a(getContext());
        this.f18245a.setOnClickListener(this);
        this.f18247c.setOnClickListener(this);
        this.f18249e.setOnClickListener(this);
        this.f18250f.setOnClickListener(this);
        this.f18251g.setOnClickListener(this);
        this.f18252h.m21339i(new ViewOnTouchListenerC6061a.b() { // from class: x7.a
            @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.translation.ViewOnTouchListenerC6061a.b
            /* renamed from: a */
            public final void mo21341a(String str, boolean z11) {
                this.f150054a.m21322f(str, z11);
            }
        });
    }

    @Override // p912r7.InterfaceC39478a
    /* renamed from: a */
    public String mo21151a(String str, int i11) {
        String str2;
        try {
            m21324h();
            if (this.f18253i.getFromPos() > 0) {
                str2 = this.f18253i.getTrans_from().get(this.f18253i.getFromPos());
            } else {
                str2 = null;
            }
            String str3 = this.f18253i.getTrans_to().get(this.f18253i.getToPos());
            if (TextUtils.isEmpty(str2)) {
                if (i11 == 1) {
                    return String.format(getContext().getString(C5947R.string.cxai_image_to_translate), str3);
                }
                return String.format(getContext().getString(C5947R.string.cxai_text_to_translate), str3, str);
            }
            if (i11 == 1) {
                return String.format(getContext().getString(C5947R.string.cxai_image_from_translate_to), str2, str3);
            }
            return String.format(getContext().getString(C5947R.string.cxai_from_translate_to), str2, str3, str);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC39479b interfaceC39479b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18249e) {
            InterfaceC39479b interfaceC39479b2 = this.f18254j;
            if (interfaceC39479b2 != null) {
                interfaceC39479b2.mo20627A8();
            }
        } else if (view == this.f18245a || view == this.f18247c) {
            m21326j(view);
        } else {
            View view2 = this.f18250f;
            if (view == view2) {
                InterfaceC39479b interfaceC39479b3 = this.f18254j;
                if (interfaceC39479b3 != null) {
                    interfaceC39479b3.mo20658X6(this, view2);
                }
            } else {
                View view3 = this.f18251g;
                if (view == view3 && (interfaceC39479b = this.f18254j) != null) {
                    interfaceC39479b.mo20658X6(this, view3);
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
