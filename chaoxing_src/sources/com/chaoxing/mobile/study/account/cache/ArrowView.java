package com.chaoxing.mobile.study.account.cache;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ArrowView extends LinearLayout {

    /* renamed from: a */
    public ImageView f81511a;

    public ArrowView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final void m88011c() {
        setOrientation(1);
        setGravity(17);
        ImageView imageView = new ImageView(getContext());
        this.f81511a = imageView;
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f81511a.setImageResource(C8207R.drawable.ic_login_cache_arrow);
        this.f81511a.setRotation(180.0f);
        addView(this.f81511a);
    }

    public ArrowView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m88009a() {
        this.f81511a.setRotation(180.0f);
    }

    /* renamed from: b */
    public void m88010b() {
        this.f81511a.setRotation(360.0f);
    }

    public ArrowView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m88011c();
    }
}
