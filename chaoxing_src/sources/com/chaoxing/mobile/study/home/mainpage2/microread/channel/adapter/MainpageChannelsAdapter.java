package com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MainpageChannelsAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainpageChannelsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<ChannelItem> f82789a = new ArrayList();

    /* renamed from: b */
    public InterfaceC22455b f82790b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MainpageChannelsAdapter$b */
    public interface InterfaceC22455b {
        /* renamed from: x3 */
        void mo89562x3(ChannelItem item, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MainpageChannelsAdapter$a */
    public static class C22454a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f82791a;

        /* renamed from: b */
        public TextView f82792b;

        public C22454a(View itemView) {
            super(itemView);
            this.f82791a = (ImageView) itemView.findViewById(C8207R.id.iv_channel);
            this.f82792b = (TextView) itemView.findViewById(C8207R.id.tv_name);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ChannelItem> list = this.f82789a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m89580o(List<ChannelItem> channelList) {
        this.f82789a.clear();
        if (channelList != null) {
            this.f82789a.addAll(channelList);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22454a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_main_page_grid_channel, parent, false));
    }

    /* renamed from: p */
    public void m89581p(InterfaceC22455b onItemClickListener) {
        this.f82790b = onItemClickListener;
    }

    /* renamed from: n */
    public static /* synthetic */ void m89579n(MainpageChannelsAdapter mainpageChannelsAdapter, ChannelItem channelItem, int i11, View view) {
        mainpageChannelsAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22455b interfaceC22455b = mainpageChannelsAdapter.f82790b;
        if (interfaceC22455b != null) {
            interfaceC22455b.mo89562x3(channelItem, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, final int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C22454a) {
            C22454a c22454a = (C22454a) holder;
            final ChannelItem channelItem = this.f82789a.get(position);
            if (channelItem.getId() == Integer.MAX_VALUE) {
                c22454a.f82791a.setImageResource(C8207R.drawable.ic_main_channel_sort);
                c22454a.f82791a.setVisibility(0);
            } else {
                c22454a.f82791a.setVisibility(8);
            }
            c22454a.f82792b.setText(channelItem.getChannel());
            c22454a.itemView.setOnClickListener(new View.OnClickListener() { // from class: in.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainpageChannelsAdapter.m89579n(this.f129494a, channelItem, position, view);
                }
            });
        }
    }
}
