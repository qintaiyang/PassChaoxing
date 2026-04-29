package com.chaoxing.reader.epub.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.reader.C23502R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HeaderMarkLayout extends LinearLayout {

    /* renamed from: a */
    public TextView f88247a;

    /* renamed from: b */
    public ImageView f88248b;

    public HeaderMarkLayout(Context context) {
        super(context);
    }

    public HeaderMarkLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: b */
    public HeaderMarkLayout m95704b(int resId) {
        this.f88248b.setImageResource(resId);
        return this;
    }

    /* renamed from: c */
    public HeaderMarkLayout m95705c(int visible) {
        this.f88248b.setVisibility(visible);
        return this;
    }

    /* renamed from: d */
    public HeaderMarkLayout m95706d(int visible) {
        this.f88247a.setVisibility(visible);
        return this;
    }

    /* renamed from: e */
    public HeaderMarkLayout m95707e(String text) {
        this.f88247a.setText(text);
        return this;
    }

    /* renamed from: f */
    public HeaderMarkLayout m95708f(int color) {
        this.f88247a.setTextColor(color);
        return this;
    }

    public HeaderMarkLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: a */
    public final void m95703a() {
        View.inflate(getContext(), C23502R.layout.lib_reader_epub_view_header_mark, this);
        this.f88248b = (ImageView) findViewById(C23502R.id.markIconIv);
        this.f88247a = (TextView) findViewById(C23502R.id.headTipsTv);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m95703a();
    }
}
