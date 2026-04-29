package com.chaoxing.aivoiceui.p209ui.chat.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import java.util.List;
import p762m7.C37687h;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskViewHolder extends AiBaseViewHolder {

    /* renamed from: c */
    public final ImageView f17864c;

    /* renamed from: d */
    public final AiMessageView f17865d;

    /* renamed from: e */
    public AbstractC40454m f17866e;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: o */
    public void mo20880o(AbstractC40454m abstractC40454m, @NonNull List<Object> list) {
        Object obj = list.get(0);
        if ((obj instanceof C37687h) && TextUtils.equals(((C37687h) obj).m154788a(), C37687h.f138776b)) {
            m20889w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public boolean m20887u(View view) {
        InterfaceC37685f interfaceC37685f;
        if (!this.f17865d.m21077d()) {
            return false;
        }
        Object visibleChild = this.f17865d.getVisibleChild();
        if (visibleChild == null || (interfaceC37685f = this.f17867a) == null) {
            return true;
        }
        interfaceC37685f.mo20679m((View) visibleChild, getAdapterPosition());
        return true;
    }

    /* renamed from: v */
    private void m20888v() {
        this.f17864c.setVisibility(8);
    }

    /* renamed from: w */
    private void m20889w() {
        if (this.f17866e.mo164388H()) {
            this.f17864c.setImageResource(this.f17866e.m164443G() ? C5947R.drawable.cxai_ic_message_checked : C5947R.drawable.cxai_ic_message_uncheck);
        } else {
            this.f17864c.setImageResource(C5947R.drawable.cxai_ic_message_check_disable);
        }
        this.f17864c.setVisibility(this.f17868b ? 0 : 8);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: j */
    public void mo20875j(AbstractC40454m abstractC40454m) {
        this.f17866e = abstractC40454m;
        m20888v();
        m20889w();
        this.f17865d.m21076b(abstractC40454m, this.f17867a);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: l */
    public boolean mo20877l() {
        AbstractC40454m abstractC40454m = this.f17866e;
        return abstractC40454m != null && abstractC40454m.mo164388H();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: m */
    public boolean mo20878m() {
        AbstractC40454m abstractC40454m = this.f17866e;
        return abstractC40454m != null && abstractC40454m.m164443G();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: n */
    public void mo20879n() {
        if (this.f17865d.getVisibility() == 0) {
            this.f17865d.m21078f();
        }
    }

    public AiAskViewHolder(@NonNull View view) {
        super(view);
        this.f17864c = (ImageView) view.findViewById(C5947R.id.iv_check);
        this.f17865d = (AiMessageView) view.findViewById(C5947R.id.view_message);
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: m7.e
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return this.f138775a.m20887u(view2);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: r */
    public void mo20881r(int i11, boolean z11) {
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: s */
    public void mo20882s(String str, boolean z11) {
    }
}
