package com.chaoxing.aivoiceui.p176ui.chat.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiMessageView;
import java.util.List;
import p279m7.C6248h;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskViewHolder extends AiBaseViewHolder {

    /* renamed from: c */
    public final ImageView f16137c;

    /* renamed from: d */
    public final AiMessageView f16138d;

    /* renamed from: e */
    public AbstractC7384m f16139e;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: o */
    public void mo17621o(AbstractC7384m abstractC7384m, @NonNull List<Object> list) {
        Object obj = list.get(0);
        if ((obj instanceof C6248h) && TextUtils.equals(((C6248h) obj).m20742a(), C6248h.f19201b)) {
            m17630w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public boolean m17628u(View view) {
        InterfaceC6246f interfaceC6246f;
        if (!this.f16138d.m17826d()) {
            return false;
        }
        Object visibleChild = this.f16138d.getVisibleChild();
        if (visibleChild == null || (interfaceC6246f = this.f16140a) == null) {
            return true;
        }
        interfaceC6246f.mo17420m((View) visibleChild, getAdapterPosition());
        return true;
    }

    /* renamed from: v */
    private void m17629v() {
        this.f16137c.setVisibility(8);
    }

    /* renamed from: w */
    private void m17630w() {
        if (this.f16139e.mo24610H()) {
            this.f16137c.setImageResource(this.f16139e.m24665G() ? C5421R.drawable.cxai_ic_message_checked : C5421R.drawable.cxai_ic_message_uncheck);
        } else {
            this.f16137c.setImageResource(C5421R.drawable.cxai_ic_message_check_disable);
        }
        this.f16137c.setVisibility(this.f16141b ? 0 : 8);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: j */
    public void mo17616j(AbstractC7384m abstractC7384m) {
        this.f16139e = abstractC7384m;
        m17629v();
        m17630w();
        this.f16138d.m17825b(abstractC7384m, this.f16140a);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: l */
    public boolean mo17618l() {
        AbstractC7384m abstractC7384m = this.f16139e;
        return abstractC7384m != null && abstractC7384m.mo24610H();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: m */
    public boolean mo17619m() {
        AbstractC7384m abstractC7384m = this.f16139e;
        return abstractC7384m != null && abstractC7384m.m24665G();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: n */
    public void mo17620n() {
        if (this.f16138d.getVisibility() == 0) {
            this.f16138d.m17827f();
        }
    }

    public AiAskViewHolder(@NonNull View view) {
        super(view);
        this.f16137c = (ImageView) view.findViewById(C5421R.id.iv_check);
        this.f16138d = (AiMessageView) view.findViewById(C5421R.id.view_message);
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: m7.e
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return this.f19200a.m17628u(view2);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: r */
    public void mo17622r(int i9, boolean z9) {
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: s */
    public void mo17623s(String str, boolean z9) {
    }
}
