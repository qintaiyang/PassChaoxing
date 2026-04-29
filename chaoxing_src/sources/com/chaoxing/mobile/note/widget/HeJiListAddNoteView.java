package com.chaoxing.mobile.note.widget;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeJiListAddNoteView extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a */
    public View f68416a;

    /* renamed from: b */
    public LinearLayout f68417b;

    /* renamed from: c */
    public InterfaceC18783a f68418c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.HeJiListAddNoteView$a */
    public interface InterfaceC18783a {
        /* renamed from: q1 */
        void mo70321q1();
    }

    /* renamed from: j */
    public void m74168j() {
        if (this.f68416a.getVisibility() != 8) {
            this.f68416a.setVisibility(8);
        }
    }

    /* renamed from: k */
    public void m74169k(@ColorInt int color) {
        this.f68416a.setBackgroundColor(color);
    }

    /* renamed from: l */
    public void m74170l(InterfaceC18783a onAddHeJiNoteListener) {
        this.f68418c = onAddHeJiNoteListener;
    }

    /* renamed from: m */
    public void m74171m() {
        if (this.f68416a.getVisibility() != 0) {
            this.f68416a.setVisibility(0);
        }
    }

    public HeJiListAddNoteView(@NonNull View itemView) {
        super(itemView);
        this.f68416a = itemView.findViewById(C8207R.id.content_view);
        LinearLayout linearLayout = (LinearLayout) itemView.findViewById(C8207R.id.ll_add);
        this.f68417b = linearLayout;
        linearLayout.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC18783a interfaceC18783a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (C33960f.m137133i()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (view == this.f68417b && (interfaceC18783a = this.f68418c) != null) {
            interfaceC18783a.mo70321q1();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
