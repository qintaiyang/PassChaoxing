package com.chaoxing.study.settings.cache;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import at.InterfaceC2806g;
import at.InterfaceC2807h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.webkit.layer.StorageUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheFileAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<CacheFile> f94424a = new ArrayList();

    /* renamed from: b */
    public InterfaceC2806g f94425b;

    /* renamed from: c */
    public InterfaceC2807h f94426c;

    /* renamed from: d */
    public InterfaceC24827c f94427d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileAdapter$a */
    public class C24825a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.ViewHolder f94428a;

        public C24825a(final RecyclerView.ViewHolder val$viewHolder) {
            this.f94428a = val$viewHolder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CacheFileAdapter.this.f94426c != null) {
                CacheFileAdapter.this.f94426c.mo2942a(this.f94428a, isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileAdapter$b */
    public class ViewOnClickListenerC24826b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.ViewHolder f94430a;

        public ViewOnClickListenerC24826b(final RecyclerView.ViewHolder val$viewHolder) {
            this.f94430a = val$viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CacheFileAdapter.this.f94425b != null) {
                CacheFileAdapter.this.f94425b.mo2941a(this.f94430a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileAdapter$c */
    public interface InterfaceC24827c {
        /* renamed from: a */
        boolean mo101534a(CacheFile cacheFile);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileAdapter$d */
    public static class C24828d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f94432a;

        /* renamed from: b */
        public TextView f94433b;

        /* renamed from: c */
        public TextView f94434c;

        public C24828d(@NonNull View itemView) {
            super(itemView);
            this.f94432a = (CheckBox) itemView.findViewById(C8207R.id.cb_select);
            this.f94433b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f94434c = (TextView) itemView.findViewById(C8207R.id.tv_size);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f94424a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        return new C24828d(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_cache_file, viewGroup, false));
    }

    /* renamed from: p */
    public CacheFile m101528p(int position) {
        return this.f94424a.get(position);
    }

    /* renamed from: q */
    public final String m101529q(CacheFile cacheFile) {
        StorageUnit storageUnit = StorageUnit.BYTES;
        double megabytesF = storageUnit.toMegabytesF(cacheFile.getSize());
        if (megabytesF >= 0.10000000149011612d) {
            return String.format("%.2fMB", Double.valueOf(megabytesF));
        }
        double kilobytesF = storageUnit.toKilobytesF(cacheFile.getSize());
        return kilobytesF >= 0.009999999776482582d ? String.format("%.2fKB", Double.valueOf(kilobytesF)) : "0KB";
    }

    /* renamed from: r */
    public void m101530r(InterfaceC24827c adapterCallback) {
        this.f94427d = adapterCallback;
    }

    /* renamed from: s */
    public void m101531s(List<CacheFile> cacheFileList) {
        this.f94424a.clear();
        if (cacheFileList != null) {
            this.f94424a.addAll(cacheFileList);
        }
    }

    /* renamed from: t */
    public void m101532t(InterfaceC2806g onItemClickListener) {
        this.f94425b = onItemClickListener;
    }

    /* renamed from: u */
    public void m101533u(InterfaceC2807h onItemSelectedChangedListener) {
        this.f94426c = onItemSelectedChangedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        boolean zMo101534a;
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C24828d c24828d = (C24828d) viewHolder;
        CacheFile cacheFileM101528p = m101528p(position);
        c24828d.f94433b.setText(cacheFileM101528p.getName());
        c24828d.f94434c.setText(m101529q(cacheFileM101528p));
        c24828d.f94432a.setOnCheckedChangeListener(null);
        CheckBox checkBox = c24828d.f94432a;
        InterfaceC24827c interfaceC24827c = this.f94427d;
        if (interfaceC24827c != null) {
            zMo101534a = interfaceC24827c.mo101534a(cacheFileM101528p);
        } else {
            zMo101534a = false;
        }
        checkBox.setChecked(zMo101534a);
        c24828d.f94432a.setOnCheckedChangeListener(new C24825a(viewHolder));
        c24828d.itemView.setOnClickListener(new ViewOnClickListenerC24826b(viewHolder));
    }
}
