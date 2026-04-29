package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.LanguageItem;
import com.chaoxing.videoplayer.view.HoriLanguageAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HoriLanguageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f95451a;

    /* renamed from: b */
    public List<LanguageItem> f95452b = new ArrayList();

    /* renamed from: c */
    public LanguageItem f95453c;

    /* renamed from: d */
    public InterfaceC25030b f95454d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.HoriLanguageAdapter$b */
    public interface InterfaceC25030b {
        /* renamed from: a */
        void mo102641a(int position, LanguageItem languageItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.HoriLanguageAdapter$a */
    public static class C25029a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f95455a;

        public C25029a(@NonNull View itemView) {
            super(itemView);
            this.f95455a = (TextView) itemView.findViewById(C24946R.id.tvItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<LanguageItem> list = this.f95452b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public final LanguageItem m102636o() {
        LanguageItem languageItem = new LanguageItem();
        languageItem.setLangName("关闭");
        languageItem.getItemType_().f152558a = 1;
        return languageItem;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C25029a(LayoutInflater.from(this.f95451a).inflate(C24946R.layout.item_language_horizon, parent, false));
    }

    /* renamed from: p */
    public void m102637p() {
        this.f95452b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m102638q(InterfaceC25030b itemClickListener) {
        this.f95454d = itemClickListener;
    }

    /* renamed from: r */
    public void m102639r(List<LanguageItem> languageList) {
        this.f95452b.clear();
        if (languageList != null) {
            this.f95452b.addAll(languageList);
        }
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m102640s(LanguageItem languageItem) {
        this.f95453c = languageItem;
    }

    public HoriLanguageAdapter(Context context) {
        this.f95451a = context;
    }

    /* renamed from: n */
    public static /* synthetic */ void m102635n(HoriLanguageAdapter horiLanguageAdapter, LanguageItem languageItem, int i11, View view) {
        horiLanguageAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (horiLanguageAdapter.f95453c == languageItem) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        horiLanguageAdapter.f95453c = languageItem;
        InterfaceC25030b interfaceC25030b = horiLanguageAdapter.f95454d;
        if (interfaceC25030b != null) {
            interfaceC25030b.mo102641a(i11, languageItem);
        }
        horiLanguageAdapter.notifyDataSetChanged();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C25029a c25029a = (C25029a) viewHolder;
        final LanguageItem languageItem = this.f95452b.get(position);
        c25029a.f95455a.setText(languageItem.getLangName());
        LanguageItem languageItem2 = this.f95453c;
        if (languageItem2 != languageItem && (languageItem2 != null || position != 0)) {
            c25029a.f95455a.setTextColor(-1);
        } else {
            c25029a.f95455a.setTextColor(Color.parseColor("#0099ff"));
        }
        c25029a.itemView.setOnClickListener(new View.OnClickListener() { // from class: zt.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HoriLanguageAdapter.m102635n(this.f152552a, languageItem, position, view);
            }
        });
    }
}
