package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveCover extends RelativeLayout {

    /* renamed from: a */
    public ImageView f58733a;

    /* renamed from: b */
    public LinearLayout f58734b;

    /* renamed from: c */
    public TextView f58735c;

    public LiveCover(Context context) {
        super(context);
        m63757a();
    }

    /* renamed from: c */
    public LiveCover m63759c(CharSequence time) {
        this.f58735c.setText(time);
        return this;
    }

    /* renamed from: d */
    public LiveCover m63760d(int leftMargin, int bottomMargin) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f58734b.getLayoutParams();
        layoutParams.leftMargin = leftMargin;
        layoutParams.bottomMargin = bottomMargin;
        this.f58734b.setLayoutParams(layoutParams);
        return this;
    }

    /* renamed from: e */
    public LiveCover m63761e(int visibility) {
        this.f58734b.setVisibility(visibility);
        return this;
    }

    public LiveCover(Context context, AttributeSet attrs) {
        super(context, attrs);
        m63757a();
    }

    /* renamed from: a */
    public final void m63757a() {
        View.inflate(getContext(), C8207R.layout.view_live_cover, this);
        this.f58733a = (ImageView) findViewById(C8207R.id.cover_img);
        this.f58734b = (LinearLayout) findViewById(C8207R.id.time_layout);
        this.f58735c = (TextView) findViewById(C8207R.id.time);
    }

    /* renamed from: b */
    public LiveCover m63758b(String url) {
        C26119y.m106942q(getContext(), url, this.f58733a, C8207R.drawable.live_cover);
        return this;
    }

    public LiveCover(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m63757a();
    }
}
