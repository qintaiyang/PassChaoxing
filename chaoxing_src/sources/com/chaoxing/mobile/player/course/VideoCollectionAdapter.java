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
import com.chaoxing.videoplayer.model.VideoItem;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoCollectionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75521a;

    /* renamed from: d */
    public InterfaceC20527c f75524d;

    /* renamed from: c */
    public int f75523c = 0;

    /* renamed from: b */
    public List<VideoItem> f75522b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.VideoCollectionAdapter$a */
    public class ViewOnClickListenerC20525a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f75525a;

        /* renamed from: b */
        public final /* synthetic */ VideoItem f75526b;

        public ViewOnClickListenerC20525a(final int val$position, final VideoItem val$item) {
            this.f75525a = val$position;
            this.f75526b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int i11 = VideoCollectionAdapter.this.f75523c;
            int i12 = this.f75525a;
            if (i11 != i12) {
                VideoCollectionAdapter.this.f75523c = i12;
                VideoCollectionAdapter.this.notifyDataSetChanged();
                if (VideoCollectionAdapter.this.f75524d != null) {
                    VideoCollectionAdapter.this.f75524d.mo81296a(this.f75526b);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoCollectionAdapter$b */
    public static class C20526b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f75528a;

        public C20526b(View itemView) {
            super(itemView);
            this.f75528a = (TextView) itemView.findViewById(C8207R.id.tv_item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.VideoCollectionAdapter$c */
    public interface InterfaceC20527c {
        /* renamed from: a */
        void mo81296a(VideoItem videoItem);
    }

    /* renamed from: u */
    public void m81293u(VideoLineBean item) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f75522b.size()) {
                break;
            }
            if (Objects.equals(item.getLine(), this.f75522b.get(i11).getName())) {
                this.f75523c = i11;
                break;
            }
            i11++;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<VideoItem> list = this.f75522b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C20526b(LayoutInflater.from(this.f75521a).inflate(C8207R.layout.item_rv_video_collection_view, (ViewGroup) null));
    }

    /* renamed from: q */
    public VideoItem m81289q() {
        return this.f75522b.get(this.f75523c);
    }

    /* renamed from: r */
    public int m81290r() {
        return this.f75523c;
    }

    /* renamed from: s */
    public void m81291s(InterfaceC20527c clickListener) {
        this.f75524d = clickListener;
    }

    /* renamed from: t */
    public void m81292t(int selectedPosition) {
        this.f75523c = selectedPosition;
        notifyDataSetChanged();
    }

    /* renamed from: v */
    public void m81294v(List<VideoItem> items) {
        if (this.f75522b == null) {
            this.f75522b = new ArrayList();
        }
        this.f75522b.clear();
        if (items != null) {
            this.f75522b.addAll(items);
            notifyDataSetChanged();
        }
    }

    public VideoCollectionAdapter(Context context) {
        this.f75521a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C20526b c20526b = (C20526b) holder;
        VideoItem videoItem = this.f75522b.get(position);
        c20526b.f75528a.setText(videoItem.getName());
        if (this.f75523c == position) {
            c20526b.f75528a.setTextColor(ContextCompat.getColor(this.f75521a, C8207R.color.chaoxing_blue));
        } else {
            c20526b.f75528a.setTextColor(ContextCompat.getColor(this.f75521a, C25727R.color.color_666666));
        }
        c20526b.f75528a.setOnClickListener(new ViewOnClickListenerC20525a(position, videoItem));
    }
}
