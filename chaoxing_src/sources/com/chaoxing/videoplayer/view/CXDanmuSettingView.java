package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.videoplayer.C24946R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CXDanmuSettingView extends RelativeLayout {
    public CXDanmuSettingView(Context context) {
        super(context);
        m102604a(context);
    }

    /* renamed from: a */
    public void m102604a(Context context) {
        View.inflate(context, C24946R.layout.view_video_danmu_setting, this);
    }

    public CXDanmuSettingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m102604a(context);
    }

    public CXDanmuSettingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m102604a(context);
    }
}
