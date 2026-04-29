package com.chaoxing.study.mine;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ItemViewHolder extends RecyclerView.ViewHolder {
    public ItemViewHolder(View itemView) {
        super(itemView);
        if (itemView.getWidth() == 0 && itemView.getHeight() == 0) {
            itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        }
    }
}
