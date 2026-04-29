package com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MicroReadChannelSortAdapter;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadChannelSortAdapter extends CommonSortAdapter {

    /* renamed from: b */
    public final List<ChannelItem> f82793b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.channel.adapter.MicroReadChannelSortAdapter$a */
    public static class C22456a extends CommonSortViewHolder {

        /* renamed from: a */
        public TextView f82794a;

        /* renamed from: b */
        public ImageView f82795b;

        public C22456a(@NonNull View itemView) {
            super(itemView);
            this.f82794a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f82795b = (ImageView) itemView.findViewById(C8207R.id.iv_sort);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter
    /* renamed from: g */
    public boolean mo89583g(int fromPosition, int toPosition) {
        if (fromPosition < 0 || toPosition < 0 || toPosition >= this.f82793b.size()) {
            return false;
        }
        Collections.swap(this.f82793b, fromPosition, toPosition);
        notifyItemMoved(fromPosition, toPosition);
        CommonSortAdapter.InterfaceC22493a interfaceC22493a = this.f82980a;
        if (interfaceC22493a == null) {
            return true;
        }
        interfaceC22493a.mo89578i();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f82793b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22456a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_micro_read_sort, parent, false));
    }

    /* renamed from: p */
    public String m89584p() {
        List<ChannelItem> list = this.f82793b;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<ChannelItem> it = this.f82793b.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getId());
            sb2.append(",");
        }
        String string = sb2.toString();
        return (string.length() <= 0 || !string.endsWith(",")) ? string : string.substring(0, string.length() - 1);
    }

    /* renamed from: q */
    public List<ChannelItem> m89585q() {
        return this.f82793b;
    }

    /* renamed from: r */
    public void m89586r(List<ChannelItem> channelList) {
        this.f82793b.clear();
        if (channelList != null) {
            this.f82793b.addAll(channelList);
        }
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public static /* synthetic */ boolean m89582o(MicroReadChannelSortAdapter microReadChannelSortAdapter, C22456a c22456a, View view, MotionEvent motionEvent) {
        CommonSortAdapter.InterfaceC22493a interfaceC22493a;
        microReadChannelSortAdapter.getClass();
        if (motionEvent.getAction() == 0 && (interfaceC22493a = microReadChannelSortAdapter.f82980a) != null) {
            interfaceC22493a.mo89577a(c22456a);
            return false;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (viewHolder instanceof C22456a) {
            final C22456a c22456a = (C22456a) viewHolder;
            c22456a.f82794a.setText(this.f82793b.get(position).getChannel());
            c22456a.f82795b.setImageResource(C8207R.drawable.ic_sort_36dp);
            c22456a.f82795b.setOnTouchListener(new View.OnTouchListener() { // from class: in.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MicroReadChannelSortAdapter.m89582o(this.f129497a, c22456a, view, motionEvent);
                }
            });
        }
    }
}
