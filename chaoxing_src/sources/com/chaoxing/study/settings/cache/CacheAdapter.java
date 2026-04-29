package com.chaoxing.study.settings.cache;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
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
public class CacheAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<CacheItem> f94412a = new ArrayList();

    /* renamed from: b */
    public InterfaceC2806g f94413b;

    /* renamed from: c */
    public InterfaceC2807h f94414c;

    /* renamed from: d */
    public InterfaceC24822c f94415d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheAdapter$a */
    public class C24820a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ C24823d f94416a;

        public C24820a(final C24823d val$holder) {
            this.f94416a = val$holder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CacheAdapter.this.f94414c != null) {
                CacheAdapter.this.f94414c.mo2942a(this.f94416a, isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.cache.CacheAdapter$b */
    public class ViewOnClickListenerC24821b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.ViewHolder f94418a;

        public ViewOnClickListenerC24821b(final RecyclerView.ViewHolder val$viewHolder) {
            this.f94418a = val$viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CacheAdapter.this.f94413b != null) {
                CacheAdapter.this.f94413b.mo2941a(this.f94418a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheAdapter$c */
    public interface InterfaceC24822c {
        /* renamed from: a */
        boolean mo101523a(CacheItem cacheItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheAdapter$d */
    public static class C24823d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f94420a;

        /* renamed from: b */
        public TextView f94421b;

        /* renamed from: c */
        public TextView f94422c;

        /* renamed from: d */
        public ImageView f94423d;

        public C24823d(@NonNull View itemView) {
            super(itemView);
            this.f94420a = (CheckBox) itemView.findViewById(C8207R.id.cb_select);
            this.f94421b = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f94422c = (TextView) itemView.findViewById(C8207R.id.tv_size);
            this.f94423d = (ImageView) itemView.findViewById(C8207R.id.iv_arrow);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f94412a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        return new C24823d(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_cache, viewGroup, false));
    }

    /* renamed from: p */
    public CacheItem m101517p(int position) {
        return this.f94412a.get(position);
    }

    /* renamed from: q */
    public final String m101518q(CacheItem cacheItem) {
        StorageUnit storageUnit = StorageUnit.BYTES;
        double megabytesF = storageUnit.toMegabytesF(cacheItem.getSize());
        if (megabytesF >= 0.10000000149011612d) {
            return String.format("%.2fMB", Double.valueOf(megabytesF));
        }
        double kilobytesF = storageUnit.toKilobytesF(cacheItem.getSize());
        return kilobytesF >= 0.009999999776482582d ? String.format("%.2fKB", Double.valueOf(kilobytesF)) : "0KB";
    }

    /* renamed from: r */
    public void m101519r(InterfaceC24822c callback) {
        this.f94415d = callback;
    }

    /* renamed from: s */
    public void m101520s(List<CacheItem> cacheItemList) {
        this.f94412a.clear();
        if (cacheItemList != null) {
            this.f94412a.addAll(cacheItemList);
        }
    }

    /* renamed from: t */
    public void m101521t(InterfaceC2806g listener) {
        this.f94413b = listener;
    }

    /* renamed from: u */
    public void m101522u(InterfaceC2807h listener) {
        this.f94414c = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        int i11;
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C24823d c24823d = (C24823d) viewHolder;
        CacheItem cacheItemM101517p = m101517p(position);
        c24823d.f94421b.setText(cacheItemM101517p.getTitle());
        c24823d.f94422c.setText(m101518q(cacheItemM101517p));
        ImageView imageView = c24823d.f94423d;
        boolean zMo101523a = false;
        if (cacheItemM101517p.isDetails()) {
            i11 = 0;
        } else {
            i11 = 4;
        }
        imageView.setVisibility(i11);
        c24823d.f94420a.setOnCheckedChangeListener(null);
        CheckBox checkBox = c24823d.f94420a;
        InterfaceC24822c interfaceC24822c = this.f94415d;
        if (interfaceC24822c != null) {
            zMo101523a = interfaceC24822c.mo101523a(cacheItemM101517p);
        }
        checkBox.setChecked(zMo101523a);
        c24823d.f94420a.setOnCheckedChangeListener(new C24820a(c24823d));
        c24823d.itemView.setOnClickListener(new ViewOnClickListenerC24821b(viewHolder));
    }
}
