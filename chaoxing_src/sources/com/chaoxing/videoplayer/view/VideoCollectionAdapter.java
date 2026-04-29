package com.chaoxing.videoplayer.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.VideoItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoCollectionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f95482a;

    /* renamed from: d */
    public InterfaceC25041c f95485d;

    /* renamed from: c */
    public int f95484c = 0;

    /* renamed from: b */
    public List<VideoItem> f95483b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.view.VideoCollectionAdapter$a */
    public class ViewOnClickListenerC25039a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f95486a;

        /* renamed from: b */
        public final /* synthetic */ VideoItem f95487b;

        public ViewOnClickListenerC25039a(final int val$position, final VideoItem val$item) {
            this.f95486a = val$position;
            this.f95487b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int i11 = VideoCollectionAdapter.this.f95484c;
            int i12 = this.f95486a;
            if (i11 != i12) {
                VideoCollectionAdapter.this.f95484c = i12;
                VideoCollectionAdapter.this.notifyDataSetChanged();
                if (VideoCollectionAdapter.this.f95485d != null) {
                    VideoCollectionAdapter.this.f95485d.mo102619a(this.f95487b);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.VideoCollectionAdapter$b */
    public static class C25040b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f95489a;

        public C25040b(View itemView) {
            super(itemView);
            this.f95489a = (TextView) itemView.findViewById(C24946R.id.tv_item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.VideoCollectionAdapter$c */
    public interface InterfaceC25041c {
        /* renamed from: a */
        void mo102619a(VideoItem videoItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<VideoItem> list = this.f95483b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C25040b(LayoutInflater.from(this.f95482a).inflate(C24946R.layout.item_rv_video_collection_view, (ViewGroup) null));
    }

    /* renamed from: q */
    public int m102666q() {
        return this.f95484c;
    }

    /* renamed from: r */
    public void m102667r(InterfaceC25041c clickListener) {
        this.f95485d = clickListener;
    }

    /* renamed from: s */
    public void m102668s(int selectedPosition) {
        this.f95484c = selectedPosition;
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m102669t(List<VideoItem> items) {
        if (this.f95483b == null) {
            this.f95483b = new ArrayList();
        }
        this.f95483b.clear();
        if (items != null) {
            this.f95483b.addAll(items);
            notifyDataSetChanged();
        }
    }

    public VideoCollectionAdapter(Context context) {
        this.f95482a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C25040b c25040b = (C25040b) holder;
        VideoItem videoItem = this.f95483b.get(position);
        c25040b.f95489a.setText(videoItem.getName());
        if (this.f95484c == position) {
            c25040b.f95489a.setTextColor(Color.parseColor(WheelView.f45509w));
        } else {
            c25040b.f95489a.setTextColor(-1);
        }
        c25040b.f95489a.setOnClickListener(new ViewOnClickListenerC25039a(position, videoItem));
    }
}
