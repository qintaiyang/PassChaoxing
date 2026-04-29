package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.videoplayer.C24946R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BSBottomView extends LinearLayout {
    public BSBottomView(Context context) {
        super(context);
        m102599a(context);
    }

    public int getLayoutId() {
        return C24946R.layout.view_video_port_bottom;
    }

    public BSBottomView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m102599a(context);
    }

    /* renamed from: a */
    public void m102599a(Context context) {
        View.inflate(context, getLayoutId(), this);
    }

    public BSBottomView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m102599a(context);
    }
}
