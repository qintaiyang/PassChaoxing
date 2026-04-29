package com.chaoxing.mobile.study.home.mainpage2.school.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public class SchoolAppAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<Resource> f82944a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.adapter.SchoolAppAdapter$a */
    public static class C22480a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeableImageView f82945a;

        /* renamed from: b */
        public TextView f82946b;

        /* renamed from: c */
        public TextView f82947c;

        public C22480a(@NonNull View itemView) {
            super(itemView);
            this.f82945a = (ShapeableImageView) itemView.findViewById(C8207R.id.iv_app);
            this.f82946b = (TextView) itemView.findViewById(C8207R.id.tv_app_title);
            this.f82947c = (TextView) itemView.findViewById(C8207R.id.tv_app_desc);
            this.f82945a.setShapeAppearanceModel(this.f82945a.getShapeAppearanceModel().toBuilder().setAllCornerSizes(C6514d.m23592a(itemView.getContext(), 8.0f)).build());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f82944a.size();
    }

    /* renamed from: n */
    public Resource m89753n(int position) {
        if (position < 0 || position >= this.f82944a.size()) {
            return null;
        }
        return this.f82944a.get(position);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: o */
    public void m89754o(List<Resource> dataList) {
        this.f82944a.clear();
        if (dataList != null) {
            this.f82944a.addAll(dataList);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22480a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_school_supply_station_app, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        String strM98171b;
        int i11;
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C22480a c22480a = (C22480a) viewHolder;
        Resource resource = this.f82944a.get(position);
        c22480a.f82945a.setImageResource(C25727R.drawable.ic_resource_default);
        if (!TextUtils.isEmpty(resource.getImg())) {
            strM98171b = ImageUrlBuilder.m98169l(resource.getImg()).m98180k(120).m98171b();
        } else {
            strM98171b = "";
        }
        ComponentCallbacks2C5403c.m17355F(c22480a.f82945a).load(strM98171b).mo18337y(C25727R.drawable.ic_resource_default).mo18336x0(C25727R.drawable.ic_resource_default).m17547m1(c22480a.f82945a);
        c22480a.f82946b.setText(resource.getTitle());
        c22480a.f82947c.setText(resource.getSubtitle());
        TextView textView = c22480a.f82947c;
        if (TextUtils.isEmpty(resource.getSubtitle())) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        textView.setVisibility(i11);
    }
}
