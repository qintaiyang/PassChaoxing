package com.chaoxing.android.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6517R;
import p712ka.C35295c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SimpleLoadMoreView extends LoadMoreView {

    /* renamed from: a */
    public TextView f19887a;

    public SimpleLoadMoreView(@NonNull Context context) {
        this(context, null);
    }

    public SimpleLoadMoreView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public void m23438a(Context context) {
        View.inflate(context, C6517R.layout.cx_widget_view_simple_load_more, this);
        if (getBackground() == null) {
            setBackgroundColor(-657672);
        }
        this.f19887a = (TextView) findViewById(C6517R.id.load_more_view_tv_text);
    }

    @Override // com.chaoxing.android.recyclerview.widget.LoadMoreView
    public void setLoadMoreState(@NonNull C35295c c35295c) {
        if (c35295c.f133292c) {
            this.f19887a.setText(C6517R.string.cx_widget_load_more_view_loading);
        } else if (c35295c.f133291b) {
            this.f19887a.setText(C6517R.string.cx_widget_load_more_view_load_more);
        } else {
            this.f19887a.setText(C6517R.string.cx_widget_load_more_view_no_more);
        }
        setVisibility((c35295c.f133290a && c35295c.f133293d) ? 0 : 8);
    }

    public SimpleLoadMoreView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SimpleLoadMoreView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        m23438a(context);
    }
}
