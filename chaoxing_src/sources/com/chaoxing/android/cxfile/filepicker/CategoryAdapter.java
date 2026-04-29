package com.chaoxing.android.cxfile.filepicker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.cxfile.filepicker.CategoryAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p601g9.C33287b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<C33287b> f19191a;

    /* renamed from: b */
    public InterfaceC6243a f19192b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.CategoryAdapter$a */
    public interface InterfaceC6243a {
        /* renamed from: a */
        void mo22568a(RecyclerView.ViewHolder viewHolder, C33287b c33287b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C6244b c6244b = (C6244b) viewHolder;
        final C33287b c33287b = this.f19191a.get(i11);
        c6244b.f19193a.setImageResource(c33287b.f127748b);
        c6244b.f19194b.setText(c33287b.f127749c);
        c6244b.f19195c.setText(c33287b.f127747a == Category.DEVICE ? "" : String.valueOf(c33287b.m135070a()));
        c6244b.itemView.setOnClickListener(new View.OnClickListener() { // from class: g9.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CategoryAdapter.m22566n(this.f127741a, viewHolder, c33287b, view);
            }
        });
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.CategoryAdapter$b */
    public static class C6244b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f19193a;

        /* renamed from: b */
        public TextView f19194b;

        /* renamed from: c */
        public TextView f19195c;

        public C6244b(@NonNull View view) {
            super(view);
            this.f19193a = (ImageView) view.findViewById(C6273R.id.ivIcon);
            this.f19194b = (TextView) view.findViewById(C6273R.id.tvName);
            this.f19195c = (TextView) view.findViewById(C6273R.id.tvCount);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<C33287b> list = this.f19191a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: o */
    public void m22567o(InterfaceC6243a interfaceC6243a) {
        this.f19192b = interfaceC6243a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6244b(LayoutInflater.from(viewGroup.getContext()).inflate(C6273R.layout.cxfile_picker_item_category, viewGroup, false));
    }

    public CategoryAdapter(List<C33287b> list) {
        this.f19191a = list;
    }

    /* renamed from: n */
    public static /* synthetic */ void m22566n(CategoryAdapter categoryAdapter, RecyclerView.ViewHolder viewHolder, C33287b c33287b, View view) {
        categoryAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        categoryAdapter.f19192b.mo22568a(viewHolder, c33287b);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List<Object> list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i11);
            return;
        }
        Bundle bundle = (Bundle) list.get(0);
        C6244b c6244b = (C6244b) viewHolder;
        if (bundle.containsKey("fileCount")) {
            c6244b.f19195c.setText(String.valueOf(bundle.getInt("fileCount")));
        }
    }
}
