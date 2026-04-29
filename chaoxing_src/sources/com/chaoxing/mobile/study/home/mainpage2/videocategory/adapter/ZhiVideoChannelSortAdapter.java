package com.chaoxing.mobile.study.home.mainpage2.videocategory.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter;
import com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortViewHolder;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabel;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.adapter.ZhiVideoChannelSortAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoChannelSortAdapter extends CommonSortAdapter {

    /* renamed from: b */
    public Context f83104b;

    /* renamed from: c */
    public List<VideoLabel> f83105c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videocategory.adapter.ZhiVideoChannelSortAdapter$a */
    public static class C22524a extends CommonSortViewHolder {

        /* renamed from: a */
        public TextView f83106a;

        /* renamed from: b */
        public ImageView f83107b;

        public C22524a(@NonNull View itemView) {
            super(itemView);
            this.f83106a = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f83107b = (ImageView) itemView.findViewById(C8207R.id.iv_sort);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter
    /* renamed from: g */
    public boolean mo89583g(int fromPosition, int toPosition) {
        if (fromPosition < 0 || toPosition < 0 || toPosition >= this.f83105c.size()) {
            return false;
        }
        Collections.swap(this.f83105c, fromPosition, toPosition);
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
        List<VideoLabel> list = this.f83105c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22524a(LayoutInflater.from(this.f83104b).inflate(C8207R.layout.item_main_video_channel_sort, parent, false));
    }

    /* renamed from: p */
    public List<VideoLabel> m89960p() {
        return this.f83105c;
    }

    /* renamed from: q */
    public String m89961q() {
        List<VideoLabel> list = this.f83105c;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<VideoLabel> it = this.f83105c.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getUuid());
            sb2.append(",");
        }
        String string = sb2.toString();
        return (string.length() <= 0 || !string.endsWith(",")) ? string : string.substring(0, string.length() - 1);
    }

    /* renamed from: r */
    public void m89962r(List<VideoLabel> labelList) {
        this.f83105c.clear();
        if (labelList != null) {
            this.f83105c.addAll(labelList);
        }
        notifyDataSetChanged();
    }

    public ZhiVideoChannelSortAdapter(Context context) {
        this.f83104b = context;
    }

    /* renamed from: o */
    public static /* synthetic */ boolean m89959o(ZhiVideoChannelSortAdapter zhiVideoChannelSortAdapter, C22524a c22524a, View view, MotionEvent motionEvent) {
        CommonSortAdapter.InterfaceC22493a interfaceC22493a;
        zhiVideoChannelSortAdapter.getClass();
        if (motionEvent.getAction() == 0 && (interfaceC22493a = zhiVideoChannelSortAdapter.f82980a) != null) {
            interfaceC22493a.mo89577a(c22524a);
            return false;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (viewHolder instanceof C22524a) {
            final C22524a c22524a = (C22524a) viewHolder;
            c22524a.f83106a.setText(this.f83105c.get(position).getTitle());
            c22524a.f83107b.setImageResource(C8207R.drawable.ic_sort_36dp);
            c22524a.f83107b.setOnTouchListener(new View.OnTouchListener() { // from class: tn.a
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return ZhiVideoChannelSortAdapter.m89959o(this.f146910a, c22524a, view, motionEvent);
                }
            });
        }
    }
}
