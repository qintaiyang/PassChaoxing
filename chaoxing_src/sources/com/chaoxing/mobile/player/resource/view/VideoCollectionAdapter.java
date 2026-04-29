package com.chaoxing.mobile.player.resource.view;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import com.chaoxing.videoplayer.C24946R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoCollectionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75989a;

    /* renamed from: d */
    public InterfaceC20683c f75992d;

    /* renamed from: c */
    public int f75991c = 0;

    /* renamed from: b */
    public List<VideoSeriesItem> f75990b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.resource.view.VideoCollectionAdapter$a */
    public class ViewOnClickListenerC20681a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f75993a;

        /* renamed from: b */
        public final /* synthetic */ VideoSeriesItem f75994b;

        public ViewOnClickListenerC20681a(final int val$position, final VideoSeriesItem val$item) {
            this.f75993a = val$position;
            this.f75994b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int i11 = VideoCollectionAdapter.this.f75991c;
            int i12 = this.f75993a;
            if (i11 != i12) {
                VideoCollectionAdapter.this.f75991c = i12;
                VideoCollectionAdapter.this.notifyDataSetChanged();
                if (VideoCollectionAdapter.this.f75992d != null) {
                    VideoCollectionAdapter.this.f75992d.mo81800a(this.f75994b);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.view.VideoCollectionAdapter$b */
    public static class C20682b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f75996a;

        public C20682b(View itemView) {
            super(itemView);
            this.f75996a = (TextView) itemView.findViewById(C24946R.id.tv_item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.view.VideoCollectionAdapter$c */
    public interface InterfaceC20683c {
        /* renamed from: a */
        void mo81800a(VideoSeriesItem videoItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<VideoSeriesItem> list = this.f75990b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C20682b(LayoutInflater.from(this.f75989a).inflate(C24946R.layout.item_rv_video_collection_view, (ViewGroup) null));
    }

    /* renamed from: q */
    public int m81804q() {
        return this.f75991c;
    }

    /* renamed from: r */
    public void m81805r(InterfaceC20683c clickListener) {
        this.f75992d = clickListener;
    }

    /* renamed from: s */
    public void m81806s(int selectedPosition) {
        this.f75991c = selectedPosition;
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m81807t(List<VideoSeriesItem> items) {
        if (this.f75990b == null) {
            this.f75990b = new ArrayList();
        }
        this.f75990b.clear();
        if (items != null) {
            this.f75990b.addAll(items);
            notifyDataSetChanged();
        }
    }

    public VideoCollectionAdapter(Context context) {
        this.f75989a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C20682b c20682b = (C20682b) holder;
        VideoSeriesItem videoSeriesItem = this.f75990b.get(position);
        c20682b.f75996a.setText(videoSeriesItem.getVideoName());
        if (this.f75991c == position) {
            c20682b.f75996a.setTextColor(Color.parseColor(WheelView.f45509w));
        } else {
            c20682b.f75996a.setTextColor(-1);
        }
        c20682b.f75996a.setOnClickListener(new ViewOnClickListenerC20681a(position, videoSeriesItem));
    }
}
