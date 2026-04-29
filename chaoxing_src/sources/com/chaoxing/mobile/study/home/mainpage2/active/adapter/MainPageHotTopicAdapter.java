package com.chaoxing.mobile.study.home.mainpage2.active.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.viewholder.MainPageHotTopicViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageHotTopicAdapter extends RecyclerView.Adapter<MainPageHotTopicViewHolder> {

    /* renamed from: a */
    public List<Resource> f82623a;

    /* renamed from: b */
    public InterfaceC22412a f82624b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter$a */
    public interface InterfaceC22412a {
        /* renamed from: a */
        void mo89334a(Resource resource);

        /* renamed from: b */
        void mo89335b(Resource resource);

        /* renamed from: c */
        void mo89336c(Resource resource);

        /* renamed from: d */
        void mo89337d(Resource resource);

        /* renamed from: e */
        void mo89338e(Resource resource);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Resource> list = this.f82623a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: s */
    public void m89354s(@NonNull MainPageHotTopicViewHolder holder, int position) throws Resources.NotFoundException {
        final Resource resource = this.f82623a.get(position);
        holder.m89378j(resource, position);
        holder.f82637a.setOnClickListener(new View.OnClickListener() { // from class: zm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageHotTopicAdapter.m89353r(this.f152439a, resource, view);
            }
        });
        holder.f82643g.setOnClickListener(new View.OnClickListener() { // from class: zm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageHotTopicAdapter.m89350o(this.f152441a, resource, view);
            }
        });
        holder.f82648l.setOnClickListener(new View.OnClickListener() { // from class: zm.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageHotTopicAdapter.m89352q(this.f152443a, resource, view);
            }
        });
        holder.f82652p.setOnClickListener(new View.OnClickListener() { // from class: zm.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageHotTopicAdapter.m89349n(this.f152445a, resource, view);
            }
        });
        holder.f82642f.setOnClickListener(new View.OnClickListener() { // from class: zm.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageHotTopicAdapter.m89351p(this.f152447a, resource, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public MainPageHotTopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MainPageHotTopicViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_main_page_hot_topic, parent, false));
    }

    /* renamed from: u */
    public void m89356u(InterfaceC22412a onHotTopicCallback) {
        this.f82624b = onHotTopicCallback;
    }

    public MainPageHotTopicAdapter(List<Resource> hotList) {
        this.f82623a = hotList;
    }

    /* renamed from: n */
    public static /* synthetic */ void m89349n(MainPageHotTopicAdapter mainPageHotTopicAdapter, Resource resource, View view) {
        mainPageHotTopicAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22412a interfaceC22412a = mainPageHotTopicAdapter.f82624b;
        if (interfaceC22412a != null) {
            interfaceC22412a.mo89337d(resource);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m89350o(MainPageHotTopicAdapter mainPageHotTopicAdapter, Resource resource, View view) {
        mainPageHotTopicAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22412a interfaceC22412a = mainPageHotTopicAdapter.f82624b;
        if (interfaceC22412a != null) {
            interfaceC22412a.mo89338e(resource);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public static /* synthetic */ void m89351p(MainPageHotTopicAdapter mainPageHotTopicAdapter, Resource resource, View view) {
        mainPageHotTopicAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22412a interfaceC22412a = mainPageHotTopicAdapter.f82624b;
        if (interfaceC22412a != null) {
            interfaceC22412a.mo89335b(resource);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    public static /* synthetic */ void m89352q(MainPageHotTopicAdapter mainPageHotTopicAdapter, Resource resource, View view) {
        mainPageHotTopicAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22412a interfaceC22412a = mainPageHotTopicAdapter.f82624b;
        if (interfaceC22412a != null) {
            interfaceC22412a.mo89336c(resource);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: r */
    public static /* synthetic */ void m89353r(MainPageHotTopicAdapter mainPageHotTopicAdapter, Resource resource, View view) {
        mainPageHotTopicAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22412a interfaceC22412a = mainPageHotTopicAdapter.f82624b;
        if (interfaceC22412a != null) {
            interfaceC22412a.mo89334a(resource);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m89354s((MainPageHotTopicViewHolder) holder, position);
    }
}
