package com.chaoxing.mobile.study.home.mainpage2.video.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.video.adapter.viewholder.ZhiVideoBannerViewHolder;
import com.chaoxing.mobile.study.home.mainpage2.video.adapter.viewholder.ZhiVideoViewHolder;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f83015a;

    /* renamed from: b */
    public List<VideoItem> f83016b = new ArrayList();

    /* renamed from: c */
    public InterfaceC22500a f83017c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter$a */
    public interface InterfaceC22500a {
        /* renamed from: Z5 */
        void mo89833Z5(VideoItem videoItem);

        /* renamed from: c9 */
        void mo89834c9(VideoItem videoItem);

        /* renamed from: j4 */
        void mo89835j4(VideoItem videoItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 1 ? new ZhiVideoBannerViewHolder(LayoutInflater.from(this.f83015a).inflate(C8207R.layout.item_main_page_video_banner, parent, false)) : new ZhiVideoViewHolder(LayoutInflater.from(this.f83015a).inflate(C8207R.layout.item_main_page_video_list, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<VideoItem> list = this.f83016b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f83016b.get(position).getIsBanner() == 1 ? 1 : 0;
    }

    /* renamed from: n */
    public List<VideoItem> m89840n(int position) {
        ArrayList arrayList = new ArrayList();
        if (position >= 0 && position < this.f83016b.size() - 1) {
            while (true) {
                position++;
                if (position >= this.f83016b.size()) {
                    break;
                }
                VideoItem videoItem = this.f83016b.get(position);
                if (videoItem.getIsBanner() == 0) {
                    arrayList.add(videoItem);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public VideoItem m89841o(int position) {
        if (position < 0 || position >= this.f83016b.size()) {
            return null;
        }
        return this.f83016b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder holder) {
        if (holder instanceof ZhiVideoViewHolder) {
            ((ZhiVideoViewHolder) holder).m89854o();
        }
    }

    /* renamed from: q */
    public int m89843q(VideoItem item) {
        if (item != null) {
            return this.f83016b.indexOf(item);
        }
        return -1;
    }

    /* renamed from: r */
    public void m89844r(List<VideoItem> resourceList, boolean isLoadMore) {
        if (!isLoadMore) {
            this.f83016b.clear();
        }
        if (resourceList != null) {
            int size = this.f83016b.size();
            this.f83016b.addAll(resourceList);
            if (isLoadMore) {
                notifyItemRangeInserted(size, resourceList.size());
            } else {
                notifyDataSetChanged();
            }
        }
    }

    /* renamed from: s */
    public void m89845s(InterfaceC22500a onVideoItemCallback) {
        this.f83017c = onVideoItemCallback;
    }

    public ZhiVideoListAdapter(Context context) {
        this.f83015a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        VideoItem videoItem = this.f83016b.get(position);
        if (viewHolder instanceof ZhiVideoBannerViewHolder) {
            ((ZhiVideoBannerViewHolder) viewHolder).m89846j(videoItem, position);
        } else if (viewHolder instanceof ZhiVideoViewHolder) {
            ZhiVideoViewHolder zhiVideoViewHolder = (ZhiVideoViewHolder) viewHolder;
            zhiVideoViewHolder.m89858s(this.f83017c);
            zhiVideoViewHolder.m89856q(videoItem, position);
        }
    }

    /* renamed from: p */
    public VideoItem m89842p(String uuid) {
        if (C33960f.m137137m(uuid)) {
            for (VideoItem videoItem : this.f83016b) {
                if (uuid.equals(videoItem.getUuid())) {
                    return videoItem;
                }
            }
            return null;
        }
        return null;
    }
}
