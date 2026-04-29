package com.chaoxing.reader.epub;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.C23893r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CatalogAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<Catalog> f87619a;

    /* renamed from: b */
    public InterfaceC23550b f87620b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.CatalogAdapter$a */
    public class ViewOnClickListenerC23549a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Catalog f87621a;

        public ViewOnClickListenerC23549a(final Catalog val$catalog) {
            this.f87621a = val$catalog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CatalogAdapter.this.f87620b.mo94964c(this.f87621a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.CatalogAdapter$b */
    public interface InterfaceC23550b {
        /* renamed from: a */
        C23669p mo94962a();

        /* renamed from: b */
        Catalog mo94963b();

        /* renamed from: c */
        void mo94964c(Catalog catalog);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.CatalogAdapter$c */
    public static class C23551c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f87623a;

        /* renamed from: b */
        public TextView f87624b;

        /* renamed from: c */
        public TextView f87625c;

        public C23551c(View itemView) {
            super(itemView);
            this.f87623a = itemView;
            this.f87624b = (TextView) itemView.findViewById(C23502R.id.tv_catalog);
            this.f87625c = (TextView) itemView.findViewById(C23502R.id.tv_page_number);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Catalog> list = this.f87619a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public Catalog m94958o(int position) {
        return this.f87619a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C23551c(LayoutInflater.from(parent.getContext()).inflate(C23502R.layout.lib_reader_item_catalog, parent, false));
    }

    /* renamed from: p */
    public final boolean m94959p(Catalog catalog) {
        Catalog catalogMo94963b = this.f87620b.mo94963b();
        return catalogMo94963b != null && catalogMo94963b.index == catalog.index && catalogMo94963b.level == catalog.level;
    }

    /* renamed from: q */
    public void m94960q(InterfaceC23550b callback) {
        this.f87620b = callback;
    }

    /* renamed from: r */
    public void m94961r(List<Catalog> catalogList) {
        this.f87619a = catalogList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C23551c c23551c = (C23551c) holder;
        Catalog catalogM94958o = m94958o(position);
        Context context = c23551c.f87623a.getContext();
        if (this.f87620b.mo94962a().m95578o().m95359m() == 3) {
            if (m94959p(catalogM94958o)) {
                c23551c.f87624b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title_selected_night));
                c23551c.f87625c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_selected_night));
            } else {
                c23551c.f87624b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title_night));
                c23551c.f87625c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_night));
            }
        } else if (m94959p(catalogM94958o)) {
            c23551c.f87624b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title_selected));
            c23551c.f87625c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number_selected));
        } else {
            c23551c.f87624b.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_title));
            c23551c.f87625c.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
        }
        int iM97044c = 0;
        for (int i11 = 0; i11 < catalogM94958o.level; i11++) {
            iM97044c += C23881f.m97044c(holder.itemView.getContext(), 10);
        }
        c23551c.f87624b.setPadding(iM97044c, 0, 0, 0);
        c23551c.f87624b.setText(C23893r.m97230h(catalogM94958o.title));
        int iM95576m = this.f87620b.mo94962a().m95576m(catalogM94958o.bookmark);
        TextView textView = c23551c.f87625c;
        String str = "";
        if (iM95576m > 0) {
            str = "" + iM95576m;
        }
        textView.setText(str);
        c23551c.f87623a.setOnClickListener(new ViewOnClickListenerC23549a(catalogM94958o));
    }
}
