package com.chaoxing.mobile.personalinfo.dynamic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.recyclerview.widget.LoadMoreFooterView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.personalinfo.dynamic.module.Subject;
import com.chaoxing.study.mine.ItemViewHolder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p679ja.InterfaceC35112a;
import p915ra.AbstractC39494a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public AbstractC39494a f74957a;

    /* renamed from: b */
    public LoadMoreFooterView f74958b;

    /* renamed from: c */
    public InterfaceC35112a f74959c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.SubjectAdapter$a */
    public class ViewOnClickListenerC20324a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C20325b f74960a;

        public ViewOnClickListenerC20324a(final C20325b val$holder) {
            this.f74960a = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SubjectAdapter.this.f74959c.mo80488a(this.f74960a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        return viewType == -3 ? new ItemViewHolder(this.f74958b) : new C20325b(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_personal_info_dynamic_subject, viewGroup, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.SubjectAdapter$b */
    public static class C20325b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f74962a;

        /* renamed from: b */
        public TextView f74963b;

        /* renamed from: c */
        public TextView f74964c;

        public C20325b(@NonNull View itemView) {
            super(itemView);
            this.f74962a = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f74963b = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f74964c = (TextView) itemView.findViewById(C8207R.id.tv_content);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        AbstractC39494a abstractC39494a = this.f74957a;
        if (abstractC39494a != null) {
            return abstractC39494a.mo80457b();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f74957a.mo80459d(position);
    }

    /* renamed from: o */
    public LoadMoreFooterView m80472o() {
        return this.f74958b;
    }

    /* renamed from: p */
    public void m80473p(LoadMoreFooterView loadMoreFooterView) {
        this.f74958b = loadMoreFooterView;
    }

    /* renamed from: q */
    public void m80474q(InterfaceC35112a mOnItemClickListener) {
        this.f74959c = mOnItemClickListener;
    }

    /* renamed from: r */
    public final void m80475r(C20325b holder, Subject subject) {
        C26119y.m106942q(holder.itemView.getContext(), subject.getCoverUrl(), holder.f74962a, C25727R.drawable.ic_resource_default);
        holder.f74963b.setText(subject.getName());
        holder.f74964c.setText(subject.getAuthor());
        holder.itemView.setOnClickListener(new ViewOnClickListenerC20324a(holder));
    }

    public SubjectAdapter(AbstractC39494a itemHolder) {
        this.f74957a = itemHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (this.f74957a.mo80459d(position) == -1) {
            m80475r((C20325b) viewHolder, (Subject) this.f74957a.mo80456a(position));
        }
    }
}
