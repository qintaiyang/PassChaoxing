package com.chaoxing.mobile.study.home.mainpage2.school.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolRecentAppAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<Resource> f82952a = new ArrayList();

    /* renamed from: b */
    public final List<Resource> f82953b;

    /* renamed from: c */
    public boolean f82954c;

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: q */
    public void m89761q(List<Resource> dataList) {
        this.f82954c = false;
        this.f82952a.clear();
        if (dataList != null) {
            this.f82952a.addAll(dataList);
        }
        notifyDataSetChanged();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.adapter.SchoolRecentAppAdapter$a */
    public static class C22482a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeableImageView f82955a;

        /* renamed from: b */
        public ImageView f82956b;

        /* renamed from: c */
        public TextView f82957c;

        public C22482a(@NonNull View itemView) {
            super(itemView);
            this.f82955a = (ShapeableImageView) itemView.findViewById(C8207R.id.iv_app);
            this.f82956b = (ImageView) itemView.findViewById(C8207R.id.iv_app_select_state);
            this.f82957c = (TextView) itemView.findViewById(C8207R.id.tv_app_title);
            this.f82955a.setShapeAppearanceModel(this.f82955a.getShapeAppearanceModel().toBuilder().setAllCornerSizes(C6514d.m23592a(itemView.getContext(), 8.0f)).build());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f82952a.size();
    }

    /* renamed from: n */
    public Resource m89758n(int position) {
        if (position < 0 || position >= this.f82952a.size()) {
            return null;
        }
        return this.f82952a.get(position);
    }

    /* renamed from: o */
    public final boolean m89759o(Resource resource) {
        return this.f82953b.contains(resource);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22482a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_school_supply_station_recent, parent, false));
    }

    /* renamed from: p */
    public boolean m89760p() {
        return this.f82954c;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: r */
    public void m89762r(boolean deleteMode) {
        this.f82954c = deleteMode;
        notifyDataSetChanged();
    }

    public SchoolRecentAppAdapter(List<Resource> selectedList) {
        this.f82953b = selectedList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        String strM98171b;
        int i11;
        int i12;
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C22482a c22482a = (C22482a) viewHolder;
        Resource resource = this.f82952a.get(position);
        c22482a.f82955a.setImageResource(C25727R.drawable.ic_resource_default);
        if (!TextUtils.isEmpty(resource.getImg())) {
            strM98171b = ImageUrlBuilder.m98169l(resource.getImg()).m98180k(120).m98171b();
        } else {
            strM98171b = "";
        }
        ComponentCallbacks2C5403c.m17355F(c22482a.f82955a).load(strM98171b).mo18337y(C25727R.drawable.ic_resource_default).mo18336x0(C25727R.drawable.ic_resource_default).m17547m1(c22482a.f82955a);
        c22482a.f82957c.setText(resource.getTitle());
        ImageView imageView = c22482a.f82956b;
        if (m89759o(resource)) {
            i11 = C8207R.drawable.ic_school_recent_app_selected;
        } else {
            i11 = C8207R.drawable.ic_school_recent_app_unselected;
        }
        imageView.setImageResource(i11);
        ImageView imageView2 = c22482a.f82956b;
        if (this.f82954c) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        imageView2.setVisibility(i12);
    }
}
