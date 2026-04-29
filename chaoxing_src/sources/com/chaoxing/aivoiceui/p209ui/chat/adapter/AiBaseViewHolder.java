package com.chaoxing.aivoiceui.p209ui.chat.adapter;

import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiBaseViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public InterfaceC37685f f17867a;

    /* renamed from: b */
    public boolean f17868b;

    /* renamed from: j */
    public abstract void mo20875j(AbstractC40454m abstractC40454m);

    /* renamed from: l */
    public boolean mo20877l() {
        return false;
    }

    /* renamed from: m */
    public boolean mo20878m() {
        return false;
    }

    /* renamed from: n */
    public abstract void mo20879n();

    /* renamed from: r */
    public abstract void mo20881r(@DrawableRes int i11, boolean z11);

    /* renamed from: s */
    public abstract void mo20882s(String str, boolean z11);

    /* renamed from: k */
    public int mo20876k() {
        return this.itemView.getTop();
    }

    /* renamed from: p */
    public void m20890p(boolean z11) {
        this.f17868b = z11;
    }

    /* renamed from: q */
    public void m20891q(InterfaceC37685f interfaceC37685f) {
        this.f17867a = interfaceC37685f;
    }

    public AiBaseViewHolder(@NonNull View view) {
        super(view);
    }

    /* renamed from: o */
    public void mo20880o(AbstractC40454m abstractC40454m, @NonNull List<Object> list) {
    }
}
