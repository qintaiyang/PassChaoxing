package com.chaoxing.mobile.webapp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebViewSearchBar extends FrameLayout {

    /* renamed from: a */
    public View f84462a;

    /* renamed from: b */
    public TextView f84463b;

    public WebViewSearchBar(Context context) {
        this(context, null);
    }

    public WebViewSearchBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m91853a() {
        this.f84462a.setVisibility(8);
    }

    /* renamed from: c */
    public void m91855c() {
        this.f84462a.setVisibility(0);
    }

    public void setHint(String hint) {
        this.f84463b.setText(hint);
    }

    public WebViewSearchBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m91854b();
    }

    /* renamed from: b */
    public final void m91854b() {
        View.inflate(getContext(), C8207R.layout.web_view_search_bar, this);
        this.f84462a = findViewById(C8207R.id.content_view);
        this.f84463b = (TextView) findViewById(C8207R.id.tv_hint);
    }
}
