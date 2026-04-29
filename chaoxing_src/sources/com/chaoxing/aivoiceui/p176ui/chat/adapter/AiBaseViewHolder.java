package com.chaoxing.aivoiceui.p176ui.chat.adapter;

import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiBaseViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public InterfaceC6246f f16140a;

    /* renamed from: b */
    public boolean f16141b;

    /* renamed from: j */
    public abstract void mo17616j(AbstractC7384m abstractC7384m);

    /* renamed from: l */
    public boolean mo17618l() {
        return false;
    }

    /* renamed from: m */
    public boolean mo17619m() {
        return false;
    }

    /* renamed from: n */
    public abstract void mo17620n();

    /* renamed from: r */
    public abstract void mo17622r(@DrawableRes int i9, boolean z9);

    /* renamed from: s */
    public abstract void mo17623s(String str, boolean z9);

    /* renamed from: k */
    public int mo17617k() {
        return this.itemView.getTop();
    }

    /* renamed from: p */
    public void m17631p(boolean z9) {
        this.f16141b = z9;
    }

    /* renamed from: q */
    public void m17632q(InterfaceC6246f interfaceC6246f) {
        this.f16140a = interfaceC6246f;
    }

    public AiBaseViewHolder(@NonNull View view) {
        super(view);
    }

    /* renamed from: o */
    public void mo17621o(AbstractC7384m abstractC7384m, @NonNull List<Object> list) {
    }
}
