package com.chaoxing.mobile.robot.p247ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotHeaderView extends RelativeLayout {

    /* renamed from: a */
    public TextView f80372a;

    /* renamed from: b */
    public LottieAnimationView f80373b;

    public RobotHeaderView(Context context) {
        this(context, null);
    }

    public RobotHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public RobotHeaderView m86218b(int visibility) {
        this.f80373b.setVisibility(visibility);
        return this;
    }

    /* renamed from: c */
    public RobotHeaderView m86219c(int resId) {
        this.f80372a.setText(resId);
        return this;
    }

    /* renamed from: d */
    public RobotHeaderView m86220d(String query) {
        this.f80372a.setText(query);
        return this;
    }

    /* renamed from: e */
    public RobotHeaderView m86221e(int visibility) {
        this.f80372a.setVisibility(visibility);
        return this;
    }

    public RobotHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m86217a();
    }

    /* renamed from: a */
    public final void m86217a() {
        View.inflate(getContext(), C8207R.layout.view_robot_header, this);
        this.f80372a = (TextView) findViewById(C8207R.id.query);
        this.f80373b = (LottieAnimationView) findViewById(C8207R.id.loading_view);
    }
}
