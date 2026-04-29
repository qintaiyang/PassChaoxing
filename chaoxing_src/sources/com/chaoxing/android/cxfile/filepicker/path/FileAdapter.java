package com.chaoxing.android.cxfile.filepicker.path;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.cxfile.StorageUnit;
import com.chaoxing.android.cxfile.filepicker.C6273R;
import com.chaoxing.android.cxfile.filepicker.C6274a;
import com.chaoxing.android.cxfile.filepicker.path.FileAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.List;
import java.util.Objects;
import p619h9.C33609d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: c */
    public static final int f19318c = 0;

    /* renamed from: d */
    public static final int f19319d = 1;

    /* renamed from: e */
    public static final DiffUtil.ItemCallback<C33609d> f19320e = new C6277c();

    /* renamed from: a */
    public final AsyncListDiffer<C33609d> f19321a = new AsyncListDiffer<>(this, f19320e);

    /* renamed from: b */
    public InterfaceC6278d f19322b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileAdapter$a */
    public class C6275a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ C6279e f19323a;

        /* renamed from: b */
        public final /* synthetic */ RecyclerView.ViewHolder f19324b;

        public C6275a(C6279e c6279e, RecyclerView.ViewHolder viewHolder) {
            this.f19323a = c6279e;
            this.f19324b = viewHolder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            this.f19323a.f19328a.setOnCheckedChangeListener(null);
            this.f19323a.f19328a.setChecked(!z11);
            this.f19323a.f19328a.setOnCheckedChangeListener(this);
            FileAdapter.this.f19322b.mo22730b(this.f19324b, z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileAdapter$b */
    public class C6276b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ C6279e f19326a;

        public C6276b(C6279e c6279e) {
            this.f19326a = c6279e;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            this.f19326a.f19328a.setOnCheckedChangeListener(null);
            this.f19326a.f19328a.setChecked(!z11);
            this.f19326a.f19328a.setOnCheckedChangeListener(this);
            FileAdapter.this.f19322b.mo22730b(this.f19326a, z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileAdapter$c */
    public class C6277c extends DiffUtil.ItemCallback<C33609d> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(@NonNull C33609d c33609d, @NonNull C33609d c33609d2) {
            return c33609d.f128399a.isFile() == c33609d2.f128399a.isFile() && Objects.equals(c33609d.f128399a.getName(), c33609d2.f128399a.getName()) && c33609d.f128399a.length() == c33609d2.f128399a.length();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(@NonNull C33609d c33609d, @NonNull C33609d c33609d2) {
            return Objects.equals(c33609d.f128399a.getAbsolutePath(), c33609d2.f128399a.getAbsolutePath()) && c33609d.f128399a.isFile() == c33609d2.f128399a.isFile() && Objects.equals(c33609d.f128399a.getName(), c33609d2.f128399a.getName()) && c33609d.f128399a.length() == c33609d2.f128399a.length();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileAdapter$d */
    public interface InterfaceC6278d {
        /* renamed from: a */
        void mo22729a(RecyclerView.ViewHolder viewHolder);

        /* renamed from: b */
        void mo22730b(RecyclerView.ViewHolder viewHolder, boolean z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (getItemViewType(i11) == 1) {
            m22726v((C6280f) viewHolder);
        } else {
            m22725u((C6279e) viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new C6280f(LayoutInflater.from(viewGroup.getContext()).inflate(C6273R.layout.cxfile_picker_item_path_file_folder, viewGroup, false)) : new C6279e(LayoutInflater.from(viewGroup.getContext()).inflate(C6273R.layout.cxfile_picker_item_path_file, viewGroup, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileAdapter$e */
    public static class C6279e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f19328a;

        /* renamed from: b */
        public ImageView f19329b;

        /* renamed from: c */
        public View f19330c;

        /* renamed from: d */
        public TextView f19331d;

        /* renamed from: e */
        public TextView f19332e;

        public C6279e(@NonNull View view) {
            super(view);
            this.f19328a = (CheckBox) view.findViewById(C6273R.id.cbPick);
            this.f19329b = (ImageView) view.findViewById(C6273R.id.ivIcon);
            this.f19330c = view.findViewById(C6273R.id.contentView);
            this.f19331d = (TextView) view.findViewById(C6273R.id.tvName);
            this.f19332e = (TextView) view.findViewById(C6273R.id.tvSize);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileAdapter$f */
    public static class C6280f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f19333a;

        /* renamed from: b */
        public TextView f19334b;

        public C6280f(@NonNull View view) {
            super(view);
            this.f19333a = (ImageView) view.findViewById(C6273R.id.ivIcon);
            this.f19334b = (TextView) view.findViewById(C6273R.id.tvName);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f19321a.getCurrentList().size();
    }

    /* renamed from: r */
    public C33609d m22722r(int i11) {
        return this.f19321a.getCurrentList().get(i11);
    }

    /* renamed from: s */
    public List<C33609d> m22723s() {
        return this.f19321a.getCurrentList();
    }

    public void submitList(List<C33609d> list) {
        this.f19321a.submitList(list);
    }

    /* renamed from: t */
    public void m22724t(InterfaceC6278d interfaceC6278d) {
        this.f19322b = interfaceC6278d;
    }

    /* renamed from: n */
    public static /* synthetic */ void m22718n(FileAdapter fileAdapter, C6279e c6279e, View view) {
        fileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fileAdapter.f19322b.mo22729a(c6279e);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m22719o(FileAdapter fileAdapter, C6280f c6280f, View view) {
        fileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fileAdapter.f19322b.mo22729a(c6280f);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public static /* synthetic */ void m22720p(FileAdapter fileAdapter, C6279e c6279e, View view) {
        fileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fileAdapter.f19322b.mo22730b(c6279e, !c6279e.f19328a.isChecked());
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return m22722r(i11).f128399a.isDirectory() ? 1 : 0;
    }

    /* renamed from: u */
    public final void m22725u(final C6279e c6279e) {
        C33609d c33609dM22722r = m22722r(c6279e.getAdapterPosition());
        File file = c33609dM22722r.f128399a;
        C6274a.m22715b(c6279e.f19329b, file);
        c6279e.f19331d.setText(file.getName());
        c6279e.f19332e.setText(StorageUnit.BYTE.size(file.length()));
        c6279e.f19328a.setOnCheckedChangeListener(null);
        c6279e.f19328a.setChecked(c33609dM22722r.f128400b);
        c6279e.f19328a.setOnCheckedChangeListener(new C6276b(c6279e));
        c6279e.f19329b.setOnClickListener(new View.OnClickListener() { // from class: h9.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileAdapter.m22720p(this.f128393a, c6279e, view);
            }
        });
        c6279e.f19330c.setOnClickListener(new View.OnClickListener() { // from class: h9.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileAdapter.m22718n(this.f128395a, c6279e, view);
            }
        });
    }

    /* renamed from: v */
    public final void m22726v(final C6280f c6280f) {
        File file = m22722r(c6280f.getAdapterPosition()).f128399a;
        C6274a.m22715b(c6280f.f19333a, file);
        c6280f.f19334b.setText(file.getName());
        c6280f.itemView.setOnClickListener(new View.OnClickListener() { // from class: h9.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileAdapter.m22719o(this.f128397a, c6280f, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List<Object> list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i11);
            return;
        }
        Bundle bundle = (Bundle) list.get(0);
        if (getItemViewType(i11) == 0 && bundle.containsKey("picked")) {
            boolean z11 = bundle.getBoolean("picked");
            C6279e c6279e = (C6279e) viewHolder;
            c6279e.f19328a.setOnCheckedChangeListener(null);
            c6279e.f19328a.setChecked(z11);
            c6279e.f19328a.setOnCheckedChangeListener(new C6275a(c6279e, viewHolder));
        }
    }
}
