package com.chaoxing.mobile.study.home.mainpage2.video.adapter.viewholder;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoBannerViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public ImageView f83018a;

    public ZhiVideoBannerViewHolder(@NonNull View itemView) {
        super(itemView);
        this.f83018a = (ImageView) itemView.findViewById(C8207R.id.iv_video_banner);
    }

    /* renamed from: j */
    public void m89846j(VideoItem videoItem, int position) {
        if (videoItem.getWidth() > 0 && videoItem.getHeight() > 0) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f83018a.getLayoutParams();
            layoutParams.dimensionRatio = "h," + videoItem.getWidth() + Constants.COLON_SEPARATOR + videoItem.getHeight();
            this.f83018a.setLayoutParams(layoutParams);
            C33962h.m137153b(this.itemView.getContext(), videoItem.getCoverUrl(), this.f83018a, C8207R.drawable.ic_default_image_bg);
            this.f83018a.setVisibility(0);
            return;
        }
        this.f83018a.setVisibility(8);
    }
}
