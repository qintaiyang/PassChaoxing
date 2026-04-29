package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveVolumeView extends LinearLayout {

    /* renamed from: a */
    public ImageView f59244a;

    /* renamed from: b */
    public ProgressBar f59245b;

    public LiveVolumeView(Context context) {
        super(context);
        m64501a();
    }

    public void setVolume(int value) {
        this.f59245b.setProgress(value);
    }

    public void setVolumeImage(int resId) {
        this.f59244a.setBackground(getResources().getDrawable(resId));
    }

    public LiveVolumeView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m64501a();
    }

    /* renamed from: a */
    public final void m64501a() {
        View.inflate(getContext(), C8207R.layout.view_video_volume, this);
        this.f59244a = (ImageView) findViewById(C8207R.id.volume_icon);
        this.f59245b = (ProgressBar) findViewById(C8207R.id.volume_progressbar);
    }

    public LiveVolumeView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m64501a();
    }
}
