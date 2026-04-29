package com.chaoxing.aivoiceui.p176ui.chat.panel.translation;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aicore.data.AiTranslationData;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.translation.ViewOnTouchListenerC5535a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p334r7.C6775c;
import p334r7.InterfaceC6773a;
import p334r7.InterfaceC6774b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTranslationPanel extends RelativeLayout implements InterfaceC6773a, View.OnClickListener {

    /* renamed from: a */
    public View f16518a;

    /* renamed from: b */
    public TextView f16519b;

    /* renamed from: c */
    public View f16520c;

    /* renamed from: d */
    public TextView f16521d;

    /* renamed from: e */
    public ImageView f16522e;

    /* renamed from: f */
    public View f16523f;

    /* renamed from: g */
    public View f16524g;

    /* renamed from: h */
    public ViewOnTouchListenerC5535a f16525h;

    /* renamed from: i */
    public AiTranslationData f16526i;

    /* renamed from: j */
    public InterfaceC6774b f16527j;

    public AiTranslationPanel(Context context) {
        this(context, null);
    }

    public AiTranslationPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public static String m18069c(List<String> list, int i9) {
        return (list == null || i9 < 0 || i9 >= list.size()) ? "" : list.get(i9);
    }

    /* renamed from: e */
    private void m18071e() {
        if (this.f16527j == null || this.f16526i == null || getVisibility() != 0) {
            return;
        }
        this.f16527j.mo17373C6(this.f16526i.getHint());
    }

    /* renamed from: f */
    public final void m18072f(String str, boolean z9) {
        AiTranslationData aiTranslationData = this.f16526i;
        if (aiTranslationData == null) {
            return;
        }
        if (z9) {
            this.f16526i.setFromPos(aiTranslationData.getTrans_from().indexOf(str));
        } else {
            this.f16526i.setToPos(aiTranslationData.getTrans_to().indexOf(str));
        }
        m18075i();
        this.f16525h.m18083c();
    }

    /* renamed from: g */
    public final void m18073g() {
        AiTranslationData aiTranslationData = this.f16526i;
        if (aiTranslationData == null) {
            return;
        }
        List<String> trans_from = aiTranslationData.getTrans_from();
        List<String> trans_to = this.f16526i.getTrans_to();
        TranslationHistory translationHistoryM22205b = C6775c.m22205b();
        if (translationHistoryM22205b != null && !TextUtils.isEmpty(translationHistoryM22205b.getFrom()) && !TextUtils.isEmpty(translationHistoryM22205b.getTo())) {
            int iIndexOf = trans_from != null ? trans_from.indexOf(translationHistoryM22205b.getFrom()) : 0;
            int iIndexOf2 = trans_to != null ? trans_to.indexOf(translationHistoryM22205b.getTo()) : 0;
            this.f16526i.setFromPos(Math.max(0, iIndexOf));
            this.f16526i.setToPos(Math.max(0, iIndexOf2));
            return;
        }
        int def_checked = this.f16526i.getDef_checked();
        if (trans_to == null || def_checked >= trans_to.size()) {
            def_checked = 0;
        }
        this.f16526i.setFromPos(0);
        this.f16526i.setToPos(Math.max(0, def_checked));
    }

    @Override // p334r7.InterfaceC6773a
    public String getChannelId() {
        return AiChannelData.channel_translation;
    }

    /* renamed from: h */
    public final void m18074h() {
        AiTranslationData aiTranslationData = this.f16526i;
        if (aiTranslationData == null) {
            return;
        }
        String strM18069c = m18069c(aiTranslationData.getTrans_from(), this.f16526i.getFromPos());
        String strM18069c2 = m18069c(this.f16526i.getTrans_to(), this.f16526i.getToPos());
        if (TextUtils.isEmpty(strM18069c) || TextUtils.isEmpty(strM18069c2)) {
            return;
        }
        TranslationHistory translationHistory = new TranslationHistory();
        translationHistory.setFrom(strM18069c);
        translationHistory.setTo(strM18069c2);
        C6775c.m22207d(translationHistory);
    }

    /* renamed from: i */
    public final void m18075i() {
        AiTranslationData aiTranslationData = this.f16526i;
        if (aiTranslationData != null) {
            String strM18069c = m18069c(aiTranslationData.getTrans_from(), this.f16526i.getFromPos());
            String strM18069c2 = m18069c(this.f16526i.getTrans_to(), this.f16526i.getToPos());
            this.f16519b.setText(strM18069c);
            this.f16521d.setText(strM18069c2);
        }
    }

    /* renamed from: j */
    public final void m18076j(View view) {
        if (this.f16526i == null) {
            return;
        }
        if (this.f16525h.m18086f()) {
            this.f16525h.m18083c();
        } else {
            this.f16525h.m18090j(view, this.f16526i, view == this.f16518a);
        }
    }

    /* renamed from: k */
    public View m18077k() {
        return this.f16524g;
    }

    /* renamed from: l */
    public View m18078l() {
        return this.f16523f;
    }

    @Override // p334r7.InterfaceC6773a
    public void setCallback(InterfaceC6774b interfaceC6774b) {
        this.f16527j = interfaceC6774b;
    }

    @Override // p334r7.InterfaceC6773a
    public void setData(AiChannelData aiChannelData) {
        this.f16526i = aiChannelData != null ? aiChannelData.getTranslationData() : null;
        m18073g();
        m18075i();
        m18071e();
    }

    public AiTranslationPanel(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18070d();
    }

    /* renamed from: d */
    private void m18070d() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_panel_translation, this);
        this.f16518a = viewInflate.findViewById(C5421R.id.ll_translation_from);
        this.f16519b = (TextView) viewInflate.findViewById(C5421R.id.tv_from);
        this.f16520c = viewInflate.findViewById(C5421R.id.ll_translation_to);
        this.f16521d = (TextView) viewInflate.findViewById(C5421R.id.tv_to);
        this.f16522e = (ImageView) viewInflate.findViewById(C5421R.id.iv_translation_close);
        this.f16523f = viewInflate.findViewById(C5421R.id.ll_translate_by_photo);
        this.f16524g = viewInflate.findViewById(C5421R.id.ll_translate_by_image);
        this.f16525h = new ViewOnTouchListenerC5535a(getContext());
        this.f16518a.setOnClickListener(this);
        this.f16520c.setOnClickListener(this);
        this.f16522e.setOnClickListener(this);
        this.f16523f.setOnClickListener(this);
        this.f16524g.setOnClickListener(this);
        this.f16525h.m18089i(new ViewOnTouchListenerC5535a.b() { // from class: x7.a
            @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.translation.ViewOnTouchListenerC5535a.b
            /* renamed from: a */
            public final void mo18091a(String str, boolean z9) {
                this.f23825a.m18072f(str, z9);
            }
        });
    }

    @Override // p334r7.InterfaceC6773a
    /* renamed from: a */
    public String mo17900a(String str, int i9) {
        String str2;
        try {
            m18074h();
            if (this.f16526i.getFromPos() > 0) {
                str2 = this.f16526i.getTrans_from().get(this.f16526i.getFromPos());
            } else {
                str2 = null;
            }
            String str3 = this.f16526i.getTrans_to().get(this.f16526i.getToPos());
            if (TextUtils.isEmpty(str2)) {
                if (i9 == 1) {
                    return String.format(getContext().getString(C5421R.string.cxai_image_to_translate), str3);
                }
                return String.format(getContext().getString(C5421R.string.cxai_text_to_translate), str3, str);
            }
            if (i9 == 1) {
                return String.format(getContext().getString(C5421R.string.cxai_image_from_translate_to), str2, str3);
            }
            return String.format(getContext().getString(C5421R.string.cxai_from_translate_to), str2, str3, str);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6774b interfaceC6774b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16522e) {
            InterfaceC6774b interfaceC6774b2 = this.f16527j;
            if (interfaceC6774b2 != null) {
                interfaceC6774b2.mo17368A8();
            }
        } else if (view == this.f16518a || view == this.f16520c) {
            m18076j(view);
        } else {
            View view2 = this.f16523f;
            if (view == view2) {
                InterfaceC6774b interfaceC6774b3 = this.f16527j;
                if (interfaceC6774b3 != null) {
                    interfaceC6774b3.mo17399X6(this, view2);
                }
            } else {
                View view3 = this.f16524g;
                if (view == view3 && (interfaceC6774b = this.f16527j) != null) {
                    interfaceC6774b.mo17399X6(this, view3);
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
