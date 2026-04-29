package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StiffSearchBar extends RelativeLayout {

    /* renamed from: a */
    public View f86474a;

    /* renamed from: b */
    public TextView f86475b;

    /* renamed from: c */
    public ImageView f86476c;

    public StiffSearchBar(Context context) {
        this(context, null);
    }

    public StiffSearchBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m93833a() {
        this.f86474a.setVisibility(8);
    }

    /* renamed from: c */
    public void m93835c(int topMargin, int bottomMargin) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) C6514d.m23592a(this.f86474a.getContext(), topMargin);
        layoutParams.bottomMargin = (int) C6514d.m23592a(this.f86474a.getContext(), bottomMargin);
        layoutParams.leftMargin = (int) C6514d.m23592a(this.f86474a.getContext(), 16.0f);
        layoutParams.rightMargin = (int) C6514d.m23592a(this.f86474a.getContext(), 16.0f);
        this.f86474a.setLayoutParams(layoutParams);
    }

    /* renamed from: d */
    public void m93836d() {
        this.f86474a.setVisibility(0);
    }

    public void setContentViewBackground(int resInt) {
        this.f86474a.setBackgroundResource(resInt);
    }

    public void setHint(String hint) {
        this.f86475b.setText(hint);
    }

    public StiffSearchBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m93834b();
    }

    /* renamed from: b */
    public final void m93834b() {
        this.f86474a = View.inflate(getContext(), C8207R.layout.view_stiff_search_bar, this).findViewById(C8207R.id.content_view);
        setBackgroundColor(-1);
        m93835c(10, 6);
        this.f86475b = (TextView) findViewById(C8207R.id.tv_hint);
        this.f86476c = (ImageView) findViewById(C8207R.id.ivSearch);
    }

    public void setParentViewBackground(int color) {
        setBackgroundColor(color);
    }
}
