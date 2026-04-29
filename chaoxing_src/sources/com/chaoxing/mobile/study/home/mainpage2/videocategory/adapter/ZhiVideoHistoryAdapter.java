package com.chaoxing.mobile.study.home.mainpage2.videocategory.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33962h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoHistoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f83108a;

    /* renamed from: b */
    public List<VideoItem> f83109b = new ArrayList();

    /* renamed from: c */
    @SuppressLint({"SimpleDateFormat"})
    public final SimpleDateFormat f83110c = new SimpleDateFormat("MM-dd HH:mm");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videocategory.adapter.ZhiVideoHistoryAdapter$a */
    public static class C22525a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f83111a;

        /* renamed from: b */
        public TextView f83112b;

        /* renamed from: c */
        public TextView f83113c;

        /* renamed from: d */
        public TextView f83114d;

        /* renamed from: e */
        public TextView f83115e;

        /* renamed from: j */
        public final GradientDrawable m89966j() {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#80000000"));
            gradientDrawable.setCornerRadius(C6514d.m23592a(this.itemView.getContext(), 2.0f));
            gradientDrawable.setShape(0);
            return gradientDrawable;
        }

        public C22525a(@NonNull View itemView) {
            super(itemView);
            this.f83111a = (ImageView) itemView.findViewById(C8207R.id.iv_video);
            this.f83112b = (TextView) itemView.findViewById(C8207R.id.tv_video_time);
            this.f83113c = (TextView) itemView.findViewById(C8207R.id.tv_video_title);
            this.f83114d = (TextView) itemView.findViewById(C8207R.id.tv_see_tag);
            this.f83115e = (TextView) itemView.findViewById(C8207R.id.tv_see_time);
            this.f83112b.setBackground(m89966j());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<VideoItem> list = this.f83109b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public List<VideoItem> m89963n(int position) {
        ArrayList arrayList = new ArrayList();
        if (position >= 0 && position < this.f83109b.size() - 1) {
            while (true) {
                position++;
                if (position >= this.f83109b.size()) {
                    break;
                }
                VideoItem videoItem = this.f83109b.get(position);
                if (videoItem.getIsBanner() == 0) {
                    arrayList.add(videoItem);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public VideoItem m89964o(int position) {
        if (position < 0 || position >= this.f83109b.size()) {
            return null;
        }
        return this.f83109b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22525a(LayoutInflater.from(this.f83108a).inflate(C8207R.layout.item_main_video_history, parent, false));
    }

    /* renamed from: p */
    public void m89965p(List<VideoItem> videoItemList, boolean isLoadMore) {
        if (!isLoadMore) {
            this.f83109b.clear();
        }
        if (videoItemList != null) {
            this.f83109b.addAll(videoItemList);
        }
        notifyDataSetChanged();
    }

    public ZhiVideoHistoryAdapter(Context context) {
        this.f83108a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (viewHolder instanceof C22525a) {
            C22525a c22525a = (C22525a) viewHolder;
            VideoItem videoItem = this.f83109b.get(position);
            C33962h.m137153b(this.f83108a, videoItem.getCoverUrl(), c22525a.f83111a, C8207R.drawable.ic_default_image_bg);
            AttVideo attVideoInfo = videoItem.getAttVideoInfo();
            if (attVideoInfo != null) {
                c22525a.f83112b.setText(TimeFormatter.m31327f(attVideoInfo.getVideoLength() * 1000, TimeFormatter.Format.TT, 2));
                c22525a.f83112b.setVisibility(0);
            } else {
                c22525a.f83112b.setVisibility(8);
            }
            c22525a.f83113c.setText(videoItem.getTitle());
            c22525a.f83114d.setText("浏览时间");
            c22525a.f83115e.setText(this.f83110c.format(new Date(videoItem.getLastPlayTime())));
        }
    }
}
