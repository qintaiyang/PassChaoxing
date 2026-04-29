package com.chaoxing.fanya.aphone.p212ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PPTTaskHeader extends RelativeLayout {

    /* renamed from: a */
    public View f21866a;

    public PPTTaskHeader(Context context) {
        this(context, null);
    }

    public PPTTaskHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m25699a() {
        View view = this.f21866a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m25700b() {
        View view = this.f21866a;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public PPTTaskHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C8207R.layout.item_ppt_label, this);
        this.f21866a = findViewById(C8207R.id.content_view);
    }
}
