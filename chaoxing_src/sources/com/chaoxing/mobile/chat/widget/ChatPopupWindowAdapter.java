package com.chaoxing.mobile.chat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatPopupWindowAdapter extends RecyclerView.Adapter<C10053a> {

    /* renamed from: a */
    public Context f33638a;

    /* renamed from: b */
    public List<Integer> f33639b;

    /* renamed from: c */
    public InterfaceC10054b f33640c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatPopupWindowAdapter$a */
    public class C10053a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LinearLayout f33641a;

        /* renamed from: b */
        public TextView f33642b;

        public C10053a(View itemView) {
            super(itemView);
            this.f33641a = (LinearLayout) itemView.findViewById(C8207R.id.ll_pop_item);
            this.f33642b = (TextView) itemView.findViewById(C8207R.id.tv_pop_func);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius((int) C6514d.m23592a(itemView.getContext(), 8.0f));
            gradientDrawable.setColor(itemView.getContext().getResources().getColor(C8207R.color.color_4c4c4c));
            this.f33641a.setBackground(gradientDrawable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatPopupWindowAdapter$b */
    public interface InterfaceC10054b {
        /* renamed from: a */
        void mo38406a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Integer> list = this.f33639b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public List<Integer> m38397o() {
        return this.f33639b;
    }

    /* renamed from: p */
    public InterfaceC10054b m38398p() {
        return this.f33640c;
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: q */
    public void m38399q(@NonNull C10053a holder, final int position) throws Resources.NotFoundException {
        holder.f33642b.setText(this.f33638a.getResources().getString(this.f33639b.get(position).intValue()));
        holder.f33641a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPopupWindowAdapter.m38396n(this.f34622a, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C10053a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C10053a(LayoutInflater.from(this.f33638a).inflate(C8207R.layout.item_chat_popup_window, parent, false));
    }

    /* renamed from: s */
    public void m38401s(List<Integer> mList) {
        this.f33639b = mList;
    }

    /* renamed from: t */
    public void m38402t(InterfaceC10054b listener) {
        this.f33640c = listener;
    }

    /* renamed from: u */
    public void m38403u(InterfaceC10054b l11) {
        this.f33640c = l11;
    }

    public ChatPopupWindowAdapter(Context mContext) {
        this.f33638a = mContext;
    }

    /* renamed from: n */
    public static /* synthetic */ void m38396n(ChatPopupWindowAdapter chatPopupWindowAdapter, int i11, View view) {
        chatPopupWindowAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chatPopupWindowAdapter.f33640c.mo38406a(i11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m38399q((C10053a) holder, position);
    }
}
