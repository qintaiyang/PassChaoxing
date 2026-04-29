package com.chaoxing.mobile.player.course;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoLineAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75529a;

    /* renamed from: d */
    public InterfaceC20530c f75532d;

    /* renamed from: c */
    public int f75531c = 0;

    /* renamed from: b */
    public List<String> f75530b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.VideoLineAdapter$a */
    public class ViewOnClickListenerC20528a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f75533a;

        /* renamed from: b */
        public final /* synthetic */ String f75534b;

        public ViewOnClickListenerC20528a(final int val$position, final String val$item) {
            this.f75533a = val$position;
            this.f75534b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int i11 = VideoLineAdapter.this.f75531c;
            int i12 = this.f75533a;
            if (i11 != i12) {
                VideoLineAdapter.this.f75531c = i12;
                VideoLineAdapter.this.notifyDataSetChanged();
                if (VideoLineAdapter.this.f75532d != null) {
                    VideoLineAdapter.this.f75532d.mo81306a(this.f75534b);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoLineAdapter$b */
    public static class C20529b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f75536a;

        public C20529b(View itemView) {
            super(itemView);
            this.f75536a = (TextView) itemView.findViewById(C8207R.id.tv_item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoLineAdapter$c */
    public interface InterfaceC20530c {
        /* renamed from: a */
        void mo81306a(String videoItem);
    }

    /* renamed from: t */
    public void m81303t(VideoLineBean lineBean) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f75530b.size()) {
                break;
            }
            if (Objects.equals(lineBean.getLine(), this.f75530b.get(i11))) {
                this.f75531c = i11;
                break;
            }
            i11++;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f75530b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C20529b(LayoutInflater.from(this.f75529a).inflate(C8207R.layout.item_rv_video_collection_view, (ViewGroup) null));
    }

    /* renamed from: q */
    public int m81300q() {
        return this.f75531c;
    }

    /* renamed from: r */
    public void m81301r(InterfaceC20530c clickListener) {
        this.f75532d = clickListener;
    }

    /* renamed from: s */
    public void m81302s(int selectedPosition) {
        this.f75531c = selectedPosition;
        notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m81304u(List<String> items) {
        if (this.f75530b == null) {
            this.f75530b = new ArrayList();
        }
        this.f75530b.clear();
        if (items != null) {
            this.f75530b.addAll(items);
            notifyDataSetChanged();
        }
    }

    public VideoLineAdapter(Context context) {
        this.f75529a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C20529b c20529b = (C20529b) holder;
        String str = this.f75530b.get(position);
        c20529b.f75536a.setText(str);
        if (this.f75531c == position) {
            c20529b.f75536a.setTextColor(ContextCompat.getColor(this.f75529a, C8207R.color.chaoxing_blue));
        } else {
            c20529b.f75536a.setTextColor(ContextCompat.getColor(this.f75529a, C25727R.color.color_666666));
        }
        c20529b.f75536a.setOnClickListener(new ViewOnClickListenerC20528a(position, str));
    }
}
