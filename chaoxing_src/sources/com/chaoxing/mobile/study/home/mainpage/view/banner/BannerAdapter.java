package com.chaoxing.mobile.study.home.mainpage.view.banner;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BannerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<String> f82282a = new ArrayList();

    /* renamed from: b */
    public boolean f82283b;

    /* renamed from: c */
    public InterfaceC22328b f82284c;

    /* renamed from: d */
    public InterfaceC22319b f82285d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerAdapter$a */
    public class ViewOnClickListenerC22318a extends RecyclerView.ViewHolder implements View.OnClickListener {
        public ViewOnClickListenerC22318a(View itemView) {
            super(itemView);
            itemView.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (BannerAdapter.this.f82285d != null) {
                BannerAdapter.this.f82285d.mo88892a(C22327a.m88930b(getAdapterPosition(), BannerAdapter.this.f82282a.size()));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.BannerAdapter$b */
    public interface InterfaceC22319b {
        /* renamed from: a */
        void mo88892a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int size = this.f82282a.size();
        if (!this.f82283b || size <= 1) {
            return size;
        }
        return 10000;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ShapeableImageView shapeableImageView = new ShapeableImageView(parent.getContext());
        shapeableImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new ViewOnClickListenerC22318a(shapeableImageView);
    }

    /* renamed from: p */
    public int m88886p() {
        return this.f82282a.size();
    }

    /* renamed from: q */
    public final String m88887q(int position) {
        return (position < 0 || position >= this.f82282a.size()) ? "" : this.f82282a.get(position);
    }

    /* renamed from: r */
    public void m88888r(boolean autoPlay) {
        this.f82283b = autoPlay;
    }

    /* renamed from: s */
    public void m88889s(List<String> imageList) {
        this.f82282a.clear();
        if (imageList != null && !imageList.isEmpty()) {
            this.f82282a.addAll(imageList);
        }
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m88890t(InterfaceC22328b imageLoader) {
        this.f82284c = imageLoader;
    }

    /* renamed from: u */
    public void m88891u(InterfaceC22319b onItemClickListener) {
        this.f82285d = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        ViewOnClickListenerC22318a viewOnClickListenerC22318a = (ViewOnClickListenerC22318a) viewHolder;
        if (this.f82284c != null) {
            String strM88887q = m88887q(C22327a.m88930b(position, this.f82282a.size()));
            ImageView imageView = (ImageView) viewOnClickListenerC22318a.itemView;
            this.f82284c.mo88931a(imageView.getContext(), imageView, strM88887q, C8207R.drawable.bg_img_default);
        }
    }
}
