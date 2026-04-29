package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.bean.ReportItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReportImageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<ReportItem> f53507a;

    /* renamed from: b */
    public Context f53508b;

    /* renamed from: c */
    public InterfaceC15303c f53509c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReportImageAdapter$a */
    public class ViewOnClickListenerC15301a implements View.OnClickListener {
        public ViewOnClickListenerC15301a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ReportImageAdapter.this.f53509c.mo58362b();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReportImageAdapter$b */
    public class ViewOnClickListenerC15302b implements View.OnClickListener {

        /* renamed from: a */
        public int f53516a;

        public ViewOnClickListenerC15302b(int position) {
            this.f53516a = position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.ivImage) {
                ReportImageAdapter.this.f53509c.mo58361a(this.f53516a);
            } else if (id2 == C8207R.id.btnDelete) {
                ReportImageAdapter.this.f53509c.onDelete(this.f53516a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReportImageAdapter$c */
    public interface InterfaceC15303c {
        /* renamed from: a */
        void mo58361a(int position);

        /* renamed from: b */
        void mo58362b();

        void onDelete(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 0 ? new AddImageViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_report_add_image, parent, false)) : new ImageViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_report_selected_image, parent, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AddImageViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f53510a;

        /* renamed from: b */
        public final ImageView f53511b;

        public AddImageViewHolder(View itemView) {
            super(itemView);
            this.f53510a = itemView;
            this.f53511b = (ImageView) itemView.findViewById(C8207R.id.ivAdd);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ImageViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f53512a;

        /* renamed from: b */
        public final ImageView f53513b;

        /* renamed from: c */
        public final Button f53514c;

        public ImageViewHolder(View itemView) {
            super(itemView);
            this.f53512a = itemView;
            this.f53513b = (ImageView) itemView.findViewById(C8207R.id.ivImage);
            this.f53514c = (Button) itemView.findViewById(C8207R.id.btnDelete);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53507a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f53507a.get(position).getItemType();
    }

    /* renamed from: o */
    public void m59109o(InterfaceC15303c mClickListener) {
        this.f53509c = mClickListener;
    }

    public ReportImageAdapter(Context context, List<ReportItem> selectedImages) {
        this.f53508b = context;
        this.f53507a = selectedImages;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof AddImageViewHolder) {
            ((AddImageViewHolder) holder).f53510a.setOnClickListener(new ViewOnClickListenerC15301a());
            return;
        }
        ImageViewHolder imageViewHolder = (ImageViewHolder) holder;
        ComponentCallbacks2C5403c.m17354E(this.f53508b).mo17592t().mo17509k(this.f53507a.get(position).getData()).mo17535b(new C5576h().mo18336x0(C8207R.drawable.ic_default_image)).m17547m1(imageViewHolder.f53513b);
        imageViewHolder.f53513b.setOnClickListener(new ViewOnClickListenerC15302b(position));
        imageViewHolder.f53514c.setOnClickListener(new ViewOnClickListenerC15302b(position));
    }
}
