package com.chaoxing.mobile.study.home.mainpage2.recommend;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageEmptyView extends RelativeLayout {

    /* renamed from: a */
    public LinearLayout f82829a;

    public MainPageEmptyView(Context context) {
        this(context, null);
    }

    public MainPageEmptyView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MainPageEmptyView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m89621a();
    }

    /* renamed from: a */
    public final void m89621a() {
        View.inflate(getContext(), C8207R.layout.view_main_page_empty, this);
        this.f82829a = (LinearLayout) findViewById(C8207R.id.ll_empty);
    }
}
