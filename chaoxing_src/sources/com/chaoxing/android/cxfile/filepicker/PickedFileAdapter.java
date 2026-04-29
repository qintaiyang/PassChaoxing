package com.chaoxing.android.cxfile.filepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.StorageUnit;
import com.chaoxing.android.cxfile.filepicker.PickedFileAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p601g9.C33300h0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PickedFileAdapter extends RecyclerView.Adapter<FileViewHolder> {

    /* renamed from: a */
    public List<C33300h0> f19293a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6269a f19294b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DiffUtilCallback extends DiffUtil.Callback {

        /* renamed from: a */
        public final List<C33300h0> f19295a;

        /* renamed from: b */
        public final List<C33300h0> f19296b;

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areContentsTheSame(int i11, int i12) {
            C33300h0 c33300h0 = this.f19295a.get(i11);
            C33300h0 c33300h02 = this.f19296b.get(i12);
            return Objects.equals(c33300h0.f127769a, c33300h02.f127769a) && c33300h0.f127770b == c33300h02.f127770b && Objects.equals(c33300h0.f127771c, c33300h02.f127771c);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int i11, int i12) {
            return Objects.equals(this.f19295a.get(i11).f127769a.uri(), this.f19296b.get(i12).f127769a.uri());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getNewListSize() {
            return this.f19296b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getOldListSize() {
            return this.f19295a.size();
        }

        public DiffUtilCallback(List<C33300h0> list, List<C33300h0> list2) {
            this.f19295a = list;
            this.f19296b = list2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.PickedFileAdapter$a */
    public interface InterfaceC6269a {
        /* renamed from: a */
        void mo22704a(RecyclerView.ViewHolder viewHolder);

        /* renamed from: b */
        void mo22705b(RecyclerView.ViewHolder viewHolder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FileViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f19297a;

        /* renamed from: b */
        public View f19298b;

        /* renamed from: c */
        public TextView f19299c;

        /* renamed from: d */
        public TextView f19300d;

        /* renamed from: e */
        public TextView f19301e;

        /* renamed from: f */
        public Button f19302f;

        /* renamed from: g */
        public View f19303g;

        public FileViewHolder(@NonNull View view) {
            super(view);
            this.f19297a = (ImageView) view.findViewById(C6273R.id.ivIcon);
            this.f19298b = view.findViewById(C6273R.id.contentView);
            this.f19299c = (TextView) view.findViewById(C6273R.id.tvName);
            this.f19300d = (TextView) view.findViewById(C6273R.id.tvSize);
            this.f19301e = (TextView) view.findViewById(C6273R.id.tvStatus);
            this.f19302f = (Button) view.findViewById(C6273R.id.btnRemove);
            this.f19303g = view.findViewById(C6273R.id.unalignedCover);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<C33300h0> list = this.f19293a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: q */
    public C33300h0 m22698q(int i11) {
        return this.f19293a.get(i11);
    }

    /* renamed from: r */
    public List<C33300h0> m22699r() {
        return this.f19293a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public FileViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new FileViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C6273R.layout.cxfile_picker_item_picked_file, viewGroup, false));
    }

    /* renamed from: u */
    public void m22702u(InterfaceC6269a interfaceC6269a) {
        this.f19294b = interfaceC6269a;
    }

    /* renamed from: v */
    public void m22703v(@NonNull List<C33300h0> list) {
        this.f19293a = list;
    }

    /* renamed from: n */
    public static /* synthetic */ void m22695n(PickedFileAdapter pickedFileAdapter, FileViewHolder fileViewHolder, View view) {
        pickedFileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        pickedFileAdapter.f19294b.mo22704a(fileViewHolder);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m22696o(PickedFileAdapter pickedFileAdapter, FileViewHolder fileViewHolder, View view) {
        pickedFileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        pickedFileAdapter.f19294b.mo22704a(fileViewHolder);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public static /* synthetic */ void m22697p(PickedFileAdapter pickedFileAdapter, FileViewHolder fileViewHolder, View view) {
        pickedFileAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        pickedFileAdapter.f19294b.mo22705b(fileViewHolder);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m22700s((FileViewHolder) viewHolder, i11);
    }

    /* renamed from: s */
    public void m22700s(@NonNull final FileViewHolder fileViewHolder, int i11) {
        C33300h0 c33300h0M22698q = m22698q(i11);
        CxFile cxFile = c33300h0M22698q.f127769a;
        C6274a.m22714a(fileViewHolder.f19297a, cxFile);
        fileViewHolder.f19299c.setText(cxFile.name());
        fileViewHolder.f19300d.setText(StorageUnit.BYTE.size(cxFile.length()));
        if (c33300h0M22698q.f127770b) {
            fileViewHolder.f19303g.setVisibility(0);
            fileViewHolder.f19301e.setText(c33300h0M22698q.f127771c);
            fileViewHolder.f19301e.setVisibility(0);
        } else {
            fileViewHolder.f19303g.setVisibility(8);
            fileViewHolder.f19301e.setText((CharSequence) null);
            fileViewHolder.f19301e.setVisibility(8);
        }
        fileViewHolder.f19302f.setOnClickListener(new View.OnClickListener() { // from class: g9.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PickedFileAdapter.m22697p(this.f127755a, fileViewHolder, view);
            }
        });
        fileViewHolder.f19297a.setOnClickListener(new View.OnClickListener() { // from class: g9.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PickedFileAdapter.m22696o(this.f127758a, fileViewHolder, view);
            }
        });
        fileViewHolder.f19298b.setOnClickListener(new View.OnClickListener() { // from class: g9.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PickedFileAdapter.m22695n(this.f127762a, fileViewHolder, view);
            }
        });
    }
}
