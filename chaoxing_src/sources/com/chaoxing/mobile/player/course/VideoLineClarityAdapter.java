package com.chaoxing.mobile.player.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.videoplayer.C24946R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoLineClarityAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75537a;

    /* renamed from: b */
    public List<String> f75538b;

    /* renamed from: c */
    public int f75539c;

    /* renamed from: d */
    public InterfaceC20533c f75540d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.VideoLineClarityAdapter$a */
    public class ViewOnClickListenerC20531a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f75541a;

        /* renamed from: b */
        public final /* synthetic */ String f75542b;

        public ViewOnClickListenerC20531a(final int val$position, final String val$item) {
            this.f75541a = val$position;
            this.f75542b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoLineClarityAdapter.this.f75539c = this.f75541a;
            VideoLineClarityAdapter.this.notifyDataSetChanged();
            if (VideoLineClarityAdapter.this.f75540d != null) {
                VideoLineClarityAdapter.this.f75540d.mo81283a(this.f75541a, this.f75542b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoLineClarityAdapter$b */
    public class C20532b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f75544a;

        public C20532b(View view) {
            super(view);
            this.f75544a = (TextView) this.itemView.findViewById(C8207R.id.text);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoLineClarityAdapter$c */
    public interface InterfaceC20533c {
        /* renamed from: a */
        void mo81283a(int position, String item);
    }

    public VideoLineClarityAdapter(Context context) {
        this.f75538b = new ArrayList();
        this.f75539c = 0;
        this.f75537a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f75538b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C20532b(LayoutInflater.from(this.f75537a).inflate(C25727R.layout.video_quality_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public String m81309p() {
        if (this.f75539c >= this.f75538b.size()) {
            return null;
        }
        return this.f75538b.get(this.f75539c);
    }

    /* renamed from: q */
    public List<String> m81310q() {
        return this.f75538b;
    }

    /* renamed from: r */
    public int m81311r() {
        return this.f75539c;
    }

    /* renamed from: s */
    public void m81312s(List<String> list) {
        this.f75538b.clear();
        if (list != null) {
            this.f75538b.addAll(list);
        }
        if (this.f75539c > this.f75538b.size()) {
            this.f75539c = 0;
        }
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m81313t(List<String> list, int defaultSelectPosition) {
        this.f75538b.clear();
        if (list != null) {
            this.f75538b.addAll(list);
        }
        if (this.f75539c > this.f75538b.size() || defaultSelectPosition > this.f75538b.size()) {
            this.f75539c = 0;
        } else {
            this.f75539c = defaultSelectPosition;
        }
        notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m81314u(InterfaceC20533c itemClickListener) {
        this.f75540d = itemClickListener;
    }

    /* renamed from: v */
    public void m81315v(int position) {
        if (position >= this.f75538b.size()) {
            this.f75539c = 0;
        } else {
            this.f75539c = position;
        }
    }

    /* renamed from: w */
    public final void m81316w(C20532b holder, String item, int position) {
        if (position == this.f75539c) {
            holder.f75544a.setBackgroundResource(C24946R.drawable.bg_line_item_select);
            holder.f75544a.setTextColor(this.f75537a.getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            holder.f75544a.setBackgroundResource(C24946R.drawable.bg_line_item_normal);
            holder.f75544a.setTextColor(-1);
        }
        holder.f75544a.setText(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        String str = this.f75538b.get(position);
        if (holder instanceof C20532b) {
            m81316w((C20532b) holder, str, position);
        }
        holder.itemView.setOnClickListener(new ViewOnClickListenerC20531a(position, str));
    }

    public VideoLineClarityAdapter(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        this.f75538b = arrayList;
        this.f75539c = 0;
        this.f75537a = context;
        if (list != null) {
            arrayList.addAll(list);
        }
    }
}
