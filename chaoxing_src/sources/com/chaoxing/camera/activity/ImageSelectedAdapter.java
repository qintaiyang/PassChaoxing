package com.chaoxing.camera.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.camera.C6738R;
import com.chaoxing.library.C8096R;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImageSelectedAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<Uri> imageList;
    private Context mContext;
    private ItemListener mItemListener;
    private SparseBooleanArray mSelectArray = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ImageHolder extends RecyclerView.ViewHolder {
        private RoundedImageView ivItem;

        public ImageHolder(View view) {
            super(view);
            this.ivItem = (RoundedImageView) view.findViewById(C6738R.id.iv_item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ItemListener {
        void onItemClick(int i11, Uri uri);
    }

    public int getCurrentItem() {
        return this.mSelectArray.indexOfValue(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.imageList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ImageHolder(LayoutInflater.from(this.mContext).inflate(C6738R.layout.study_jcamera_item_preview, (ViewGroup) null));
    }

    public void setItemListener(ItemListener itemListener) {
        this.mItemListener = itemListener;
    }

    public void setItemSelect(int i11) {
        this.mSelectArray.clear();
        this.mSelectArray.put(i11, true);
        notifyDataSetChanged();
    }

    public ImageSelectedAdapter(Context context, List<Uri> list) {
        this.mContext = context;
        this.imageList = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) final int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        ImageHolder imageHolder = (ImageHolder) viewHolder;
        final Uri uri = this.imageList.get(i11);
        ComponentCallbacks2C5403c.m17354E(this.mContext).mo17509k(uri).m17547m1(imageHolder.ivItem);
        if (this.mSelectArray.get(i11)) {
            imageHolder.ivItem.setBorderColor(ContextCompat.getColor(this.mContext, C8096R.color.cl_chaoxing_blue));
            imageHolder.ivItem.setBorderWidth(C6514d.m23592a(this.mContext, 2.0f) * 1.0f);
        } else {
            imageHolder.ivItem.setBorderWidth(C6514d.m23592a(this.mContext, 0.0f) * 1.0f);
            imageHolder.ivItem.setBorderColor(ContextCompat.getColor(this.mContext, C6738R.color.study_jcamera_tranf));
        }
        imageHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.activity.ImageSelectedAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                if (ImageSelectedAdapter.this.mItemListener != null && ImageSelectedAdapter.this.mItemListener != null) {
                    ImageSelectedAdapter.this.mItemListener.onItemClick(i11, uri);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }
}
