package com.chaoxing.android.cxfile.filepicker;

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
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.StorageUnit;
import com.chaoxing.android.cxfile.filepicker.FileAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Objects;
import p601g9.C33299h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileAdapter extends RecyclerView.Adapter<FileViewHolder> {

    /* renamed from: c */
    public static final DiffUtil.ItemCallback<C33299h> f19214c = new C6252c();

    /* renamed from: a */
    public final AsyncListDiffer<C33299h> f19215a = new AsyncListDiffer<>(this, f19214c);

    /* renamed from: b */
    public InterfaceC6253d f19216b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FileAdapter$a */
    public class C6250a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ FileViewHolder f19222a;

        public C6250a(FileViewHolder fileViewHolder) {
            this.f19222a = fileViewHolder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            this.f19222a.f19217a.setOnCheckedChangeListener(null);
            this.f19222a.f19217a.setChecked(!z11);
            this.f19222a.f19217a.setOnCheckedChangeListener(this);
            FileAdapter.this.f19216b.mo22602b(this.f19222a, z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FileAdapter$b */
    public class C6251b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ FileViewHolder f19224a;

        public C6251b(FileViewHolder fileViewHolder) {
            this.f19224a = fileViewHolder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            this.f19224a.f19217a.setOnCheckedChangeListener(null);
            this.f19224a.f19217a.setChecked(!z11);
            this.f19224a.f19217a.setOnCheckedChangeListener(this);
            FileAdapter.this.f19216b.mo22602b(this.f19224a, z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FileAdapter$c */
    public class C6252c extends DiffUtil.ItemCallback<C33299h> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(@NonNull C33299h c33299h, @NonNull C33299h c33299h2) {
            return Objects.equals(c33299h.f127767a.uri(), c33299h2.f127767a.uri());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(@NonNull C33299h c33299h, @NonNull C33299h c33299h2) {
            return Objects.equals(c33299h, c33299h2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FileAdapter$d */
    public interface InterfaceC6253d {
        /* renamed from: a */
        void mo22601a(RecyclerView.ViewHolder viewHolder);

        /* renamed from: b */
        void mo22602b(RecyclerView.ViewHolder viewHolder, boolean z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m22595s((FileViewHolder) viewHolder, i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FileViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f19217a;

        /* renamed from: b */
        public ImageView f19218b;

        /* renamed from: c */
        public View f19219c;

        /* renamed from: d */
        public TextView f19220d;

        /* renamed from: e */
        public TextView f19221e;

        public FileViewHolder(@NonNull View view) {
            super(view);
            this.f19217a = (CheckBox) view.findViewById(C6273R.id.cbPick);
            this.f19218b = (ImageView) view.findViewById(C6273R.id.ivIcon);
            this.f19219c = view.findViewById(C6273R.id.contentView);
            this.f19220d = (TextView) view.findViewById(C6273R.id.tvName);
            this.f19221e = (TextView) view.findViewById(C6273R.id.tvSize);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f19215a.getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m22596t((FileViewHolder) viewHolder, i11, list);
    }

    /* renamed from: q */
    public C33299h m22593q(int i11) {
        return this.f19215a.getCurrentList().get(i11);
    }

    /* renamed from: r */
    public List<C33299h> m22594r() {
        return this.f19215a.getCurrentList();
    }

    public void submitList(List<C33299h> list) {
        this.f19215a.submitList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public FileViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new FileViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C6273R.layout.cxfile_picker_item_file, viewGroup, false));
    }

    /* renamed from: v */
    public void m22598v(InterfaceC6253d interfaceC6253d) {
        this.f19216b = interfaceC6253d;
    }

    /* renamed from: n */
    public static /* synthetic */ void m22590n(FileAdapter fileAdapter, FileViewHolder fileViewHolder, View view) {
        fileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fileAdapter.f19216b.mo22601a(fileViewHolder);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m22591o(FileAdapter fileAdapter, FileViewHolder fileViewHolder, View view) {
        fileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fileAdapter.f19216b.mo22602b(fileViewHolder, !fileViewHolder.f19217a.isChecked());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s */
    public void m22595s(@NonNull final FileViewHolder fileViewHolder, int i11) {
        C33299h c33299hM22593q = m22593q(i11);
        CxFile cxFile = c33299hM22593q.f127767a;
        C6274a.m22714a(fileViewHolder.f19218b, cxFile);
        fileViewHolder.f19220d.setText(cxFile.name());
        fileViewHolder.f19221e.setText(StorageUnit.BYTE.size(cxFile.length()));
        fileViewHolder.f19217a.setOnCheckedChangeListener(null);
        fileViewHolder.f19217a.setChecked(c33299hM22593q.f127768b);
        fileViewHolder.f19217a.setOnCheckedChangeListener(new C6250a(fileViewHolder));
        fileViewHolder.f19218b.setOnClickListener(new View.OnClickListener() { // from class: g9.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileAdapter.m22591o(this.f127760a, fileViewHolder, view);
            }
        });
        fileViewHolder.f19219c.setOnClickListener(new View.OnClickListener() { // from class: g9.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileAdapter.m22590n(this.f127764a, fileViewHolder, view);
            }
        });
    }

    /* renamed from: t */
    public void m22596t(@NonNull FileViewHolder fileViewHolder, int i11, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            m22595s(fileViewHolder, i11);
            return;
        }
        Bundle bundle = (Bundle) list.get(0);
        if (bundle.containsKey("picked")) {
            boolean z11 = bundle.getBoolean("picked");
            fileViewHolder.f19217a.setOnCheckedChangeListener(null);
            fileViewHolder.f19217a.setChecked(z11);
            fileViewHolder.f19217a.setOnCheckedChangeListener(new C6251b(fileViewHolder));
        }
    }
}
