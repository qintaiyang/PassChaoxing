package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class LiveBrightnessView extends RelativeLayout {

    /* renamed from: a */
    public ProgressBar f58590a;

    public LiveBrightnessView(Context context) {
        super(context);
        m63432a();
    }

    public void setBrightness(int value) {
        this.f58590a.setProgress(value);
    }

    public LiveBrightnessView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m63432a();
    }

    /* renamed from: a */
    public final void m63432a() {
        View.inflate(getContext(), C8207R.layout.view_video_brightness, this);
        this.f58590a = (ProgressBar) findViewById(C8207R.id.video_brightness_progressbar);
    }

    public LiveBrightnessView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m63432a();
    }
}
