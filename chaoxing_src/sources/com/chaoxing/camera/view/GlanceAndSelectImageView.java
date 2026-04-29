package com.chaoxing.camera.view;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.C6738R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GlanceAndSelectImageView extends FrameLayout {
    private MyAdapter adapter;
    private List<Uri> images;
    private Context mContext;
    private int mMaxCount;
    private RecyclerView rvList;
    private ArrayList<Uri> selectItems;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class MyAdapter extends RecyclerView.Adapter<MyHolder> {
        private MyAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            onBindViewHolder((MyHolder) viewHolder, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return GlanceAndSelectImageView.this.images.size();
        }

        public void onBindViewHolder(MyHolder myHolder, int i11) {
            final Uri uri = (Uri) GlanceAndSelectImageView.this.images.get(i11);
            ComponentCallbacks2C5403c.m17354E(GlanceAndSelectImageView.this.mContext).mo17509k(uri).m17547m1(myHolder.ivItem);
            if (GlanceAndSelectImageView.this.selectItems.contains(uri)) {
                myHolder.tvTag.setBackgroundResource(C6738R.drawable.study_jcamera_icon_image_select);
                int iIndexOf = GlanceAndSelectImageView.this.selectItems.indexOf(uri);
                if (iIndexOf >= 0 && iIndexOf < GlanceAndSelectImageView.this.images.size()) {
                    myHolder.tvTag.setText((iIndexOf + 1) + "");
                }
            } else {
                myHolder.tvTag.setText("");
                myHolder.tvTag.setBackgroundResource(C6738R.drawable.study_jcamera_icon_image_unselect);
            }
            myHolder.rlTvContainer.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.view.GlanceAndSelectImageView.MyAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    if (GlanceAndSelectImageView.this.selectItems.contains(uri)) {
                        GlanceAndSelectImageView.this.selectItems.remove(uri);
                    } else {
                        if (GlanceAndSelectImageView.this.selectItems.size() >= GlanceAndSelectImageView.this.mMaxCount) {
                            C6518a.m23606k(GlanceAndSelectImageView.this.mContext, "最多选择" + GlanceAndSelectImageView.this.mMaxCount + "张图片!").m23623s();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        GlanceAndSelectImageView.this.selectItems.add(uri);
                    }
                    MyAdapter.this.notifyDataSetChanged();
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public MyHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
            return GlanceAndSelectImageView.this.new MyHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C6738R.layout.study_jcamera_lauyout_image_item, (ViewGroup) null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class MyHolder extends RecyclerView.ViewHolder {
        ImageView ivItem;
        RelativeLayout rlTvContainer;
        TextView tvTag;

        public MyHolder(View view) {
            super(view);
            this.ivItem = (ImageView) view.findViewById(C6738R.id.ivItem);
            this.tvTag = (TextView) view.findViewById(C6738R.id.tvTag);
            this.rlTvContainer = (RelativeLayout) view.findViewById(C6738R.id.rlTvContainer);
        }
    }

    public GlanceAndSelectImageView(@NonNull Context context) {
        this(context, null);
    }

    public GlanceAndSelectImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void init() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(C6738R.layout.study_jcamera_layout_glance_select, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C6738R.id.rvList);
        this.rvList = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 0, false));
        MyAdapter myAdapter = new MyAdapter();
        this.adapter = myAdapter;
        this.rvList.setAdapter(myAdapter);
        addView(viewInflate);
    }

    public void addImage(Uri uri) {
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            return;
        }
        this.images.add(0, uri);
        this.adapter.notifyDataSetChanged();
        this.rvList.scrollToPosition(0);
    }

    public ArrayList<Uri> getAllImage() {
        return this.selectItems;
    }

    public void setMaxCount(int i11) {
        this.mMaxCount = i11;
        if (i11 == 0) {
            this.mMaxCount = 9;
        }
    }

    public GlanceAndSelectImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.images = new ArrayList();
        this.selectItems = new ArrayList<>();
        this.mContext = context;
        init();
    }
}
