package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveProgressView extends LinearLayout {

    /* renamed from: a */
    public ImageView f58917a;

    /* renamed from: b */
    public TextView f58918b;

    /* renamed from: c */
    public TextView f58919c;

    public LiveProgressView(Context context) {
        super(context);
        m64033a();
    }

    public void setCurrentTime(CharSequence time) {
        this.f58918b.setText(time);
    }

    public void setProgressImage(int resId) {
        this.f58917a.setBackgroundResource(resId);
    }

    public void setTotalTime(CharSequence time) {
        this.f58919c.setText(time);
    }

    public LiveProgressView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m64033a();
    }

    /* renamed from: a */
    public final void m64033a() {
        View.inflate(getContext(), C8207R.layout.view_video_progress, this);
        this.f58917a = (ImageView) findViewById(C8207R.id.duration_image_tip);
        this.f58918b = (TextView) findViewById(C8207R.id.tv_current);
        this.f58919c = (TextView) findViewById(C8207R.id.tv_duration);
    }

    public LiveProgressView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m64033a();
    }
}
