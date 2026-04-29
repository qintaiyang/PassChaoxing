package com.chaoxing.camera.view;

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.camera.C6738R;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GalleryRecyclerView extends RecyclerView {
    private static final String TAG = "GalleryRecyclerView";
    private final float MAX_ROTATION_Y;
    private ArrayList<Uri> allImages;
    private List<Uri> images;
    private PictureAdapter mAdapter;
    private int mIntervalDistance;
    private OnRvClickListener mOnRvClickListener;
    private float mSelectedScale;
    private int maxPic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnRvClickListener {
        void onClick();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class PictureAdapter extends RecyclerView.Adapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class ImageHolder extends RecyclerView.ViewHolder {
            RoundedImageView ivItem;

            public ImageHolder(View view) {
                super(view);
                this.ivItem = (RoundedImageView) view.findViewById(C6738R.id.ivItem);
            }
        }

        public PictureAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return GalleryRecyclerView.this.images.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ImageHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
            return new ImageHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C6738R.layout.study_jcamera_multi_image_item, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            if (viewHolder instanceof ImageHolder) {
                ImageHolder imageHolder = (ImageHolder) viewHolder;
                ComponentCallbacks2C5403c.m17354E(GalleryRecyclerView.this.getContext()).mo17509k((Uri) GalleryRecyclerView.this.images.get(i11)).m17547m1(imageHolder.ivItem);
                imageHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.view.GalleryRecyclerView.PictureAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        if (GalleryRecyclerView.this.mOnRvClickListener != null) {
                            GalleryRecyclerView.this.mOnRvClickListener.onClick();
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                });
            }
        }
    }

    public GalleryRecyclerView(@NonNull Context context) {
        super(context);
        this.mIntervalDistance = 0;
        this.mSelectedScale = 0.2f;
        this.MAX_ROTATION_Y = 10.0f;
        this.allImages = new ArrayList<>();
        this.images = new ArrayList();
        this.maxPic = 3;
        init();
    }

    private float calculateRotationY(int i11) {
        float f11 = (i11 * (-10.0f)) / this.mIntervalDistance;
        if (f11 < -10.0f) {
            return -10.0f;
        }
        if (f11 > 10.0f) {
            return 10.0f;
        }
        return f11;
    }

    private void init() {
        setChildrenDrawingOrderEnabled(true);
        setImageAdapter();
    }

    private void setImageAdapter() {
        setLayoutManager(new GalleryLayoutManager(getContext(), 0, false));
        PictureAdapter pictureAdapter = new PictureAdapter();
        this.mAdapter = pictureAdapter;
        setAdapter(pictureAdapter);
    }

    public void addImage(Uri uri) {
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            return;
        }
        this.allImages.add(0, uri);
        if (this.allImages.size() > this.maxPic) {
            this.images.clear();
            this.images.addAll(this.allImages.subList(0, this.maxPic));
        } else {
            this.images.add(0, uri);
        }
        this.mAdapter.notifyDataSetChanged();
    }

    public void clearImageList() {
        this.allImages.clear();
        this.images.clear();
    }

    public ArrayList getAllImage() {
        return this.allImages;
    }

    public int getIntervalDistance() {
        return this.mIntervalDistance;
    }

    public int getMaxPic() {
        return this.maxPic;
    }

    public void setMaxPic(int i11) {
        this.maxPic = i11;
    }

    public void setOnRvClickListener(OnRvClickListener onRvClickListener) {
        this.mOnRvClickListener = onRvClickListener;
    }

    public void updateImages(List<Uri> list) {
        this.allImages.clear();
        this.images.clear();
        this.allImages.addAll(list);
        if (this.allImages.size() > this.maxPic) {
            this.images.clear();
            this.images.addAll(this.allImages.subList(0, this.maxPic));
        } else {
            this.images.addAll(list);
        }
        this.mAdapter.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        float f11;
        float f12;
        int i11;
        int width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        view.getHeight();
        view.getPaddingTop();
        view.getPaddingBottom();
        int width2 = getWidth();
        if (width2 <= view.getWidth()) {
            return super.drawChild(canvas, view, j11);
        }
        int i12 = (width2 - width) / 2;
        int left = view.getLeft();
        Math.abs(left - i12);
        if (left <= i12) {
            f11 = this.mSelectedScale;
            f12 = (1.0f - f11) * 2.0f;
            i11 = left + width;
        } else {
            f11 = this.mSelectedScale;
            f12 = (1.0f - f11) * 2.0f;
            i11 = width2 - left;
        }
        float f13 = ((f12 * i11) / (width2 + width)) + f11;
        view.setPivotX(width / 2);
        view.setScaleX(f13);
        view.setScaleY(f13);
        return super.drawChild(canvas, view, j11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public int getChildDrawingOrder(int i11, int i12) {
        int i13;
        GalleryLayoutManager galleryLayoutManager = (GalleryLayoutManager) getLayoutManager();
        int centerVisiblePosition = galleryLayoutManager.getCenterVisiblePosition() - galleryLayoutManager.getFirstVisiblePosition();
        if (i12 == centerVisiblePosition) {
            i13 = i11 - 1;
        } else if (i12 < centerVisiblePosition) {
            i13 = i12;
        } else {
            i13 = ((centerVisiblePosition + i11) - 1) - i12;
        }
        Log.d(TAG, "childCount = " + i11 + ",center = " + centerVisiblePosition + ",order = " + i13 + ",i = " + i12);
        return i13;
    }

    public GalleryRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIntervalDistance = 0;
        this.mSelectedScale = 0.2f;
        this.MAX_ROTATION_Y = 10.0f;
        this.allImages = new ArrayList<>();
        this.images = new ArrayList();
        this.maxPic = 3;
        init();
    }

    public GalleryRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mIntervalDistance = 0;
        this.mSelectedScale = 0.2f;
        this.MAX_ROTATION_Y = 10.0f;
        this.allImages = new ArrayList<>();
        this.images = new ArrayList();
        this.maxPic = 3;
        init();
    }
}
