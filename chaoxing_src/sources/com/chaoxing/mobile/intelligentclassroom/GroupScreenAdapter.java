package com.chaoxing.mobile.intelligentclassroom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.bean.ScreenInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupScreenAdapter extends RecyclerView.Adapter<C16087a> {

    /* renamed from: a */
    public final List<ScreenInfo> f57583a;

    /* renamed from: b */
    public InterfaceC16088b f57584b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.GroupScreenAdapter$a */
    public static class C16087a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f57585a;

        /* renamed from: b */
        public final CheckBox f57586b;

        /* renamed from: c */
        public final TextView f57587c;

        /* renamed from: d */
        public final TextView f57588d;

        public C16087a(View itemView) {
            super(itemView);
            this.f57585a = itemView;
            this.f57586b = (CheckBox) itemView.findViewById(C8207R.id.select_ip);
            this.f57587c = (TextView) itemView.findViewById(C8207R.id.screen_name);
            this.f57588d = (TextView) itemView.findViewById(C8207R.id.f26736ip);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.GroupScreenAdapter$b */
    public interface InterfaceC16088b {
        /* renamed from: a */
        void mo62336a(ScreenInfo screenInfo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f57583a.size();
    }

    /* renamed from: o */
    public void m62329o(@NonNull C16087a holder, int position) {
        final ScreenInfo screenInfo = this.f57583a.get(position);
        holder.f57585a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupScreenAdapter.m62328n(this.f57634a, screenInfo, view);
            }
        });
        holder.f57586b.setChecked(screenInfo.isChecked());
        holder.f57587c.setText(screenInfo.getPcname());
        holder.f57588d.setText(screenInfo.getIp());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C16087a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C16087a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_group_screen, parent, false));
    }

    /* renamed from: q */
    public void m62331q(InterfaceC16088b onGroupScreenAdapterListener) {
        this.f57584b = onGroupScreenAdapterListener;
    }

    public GroupScreenAdapter(List<ScreenInfo> datas) {
        this.f57583a = datas;
    }

    /* renamed from: n */
    public static /* synthetic */ void m62328n(GroupScreenAdapter groupScreenAdapter, ScreenInfo screenInfo, View view) {
        groupScreenAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        for (ScreenInfo screenInfo2 : groupScreenAdapter.f57583a) {
            if (screenInfo2.equals(screenInfo)) {
                screenInfo2.setChecked(!screenInfo2.isChecked());
            } else {
                screenInfo2.setChecked(false);
            }
        }
        groupScreenAdapter.notifyDataSetChanged();
        InterfaceC16088b interfaceC16088b = groupScreenAdapter.f57584b;
        if (interfaceC16088b != null) {
            if (!screenInfo.isChecked()) {
                screenInfo = null;
            }
            interfaceC16088b.mo62336a(screenInfo);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m62329o((C16087a) holder, position);
    }
}
