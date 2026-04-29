package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyReplyBar extends LinearLayout {

    /* renamed from: a */
    public View f68459a;

    /* renamed from: b */
    public TextView f68460b;

    public MyReplyBar(Context context) {
        super(context);
        m74198a(context);
    }

    public void setCount(int count) {
        if (count <= 0) {
            this.f68460b.setText("");
            return;
        }
        this.f68460b.setText(count + "");
    }

    public MyReplyBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74198a(context);
    }

    /* renamed from: a */
    public void m74198a(Context context) {
        this.f68459a = LayoutInflater.from(context).inflate(C8207R.layout.widget_myreply_bar, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        this.f68460b = (TextView) this.f68459a.findViewById(C8207R.id.tvCount);
        addView(this.f68459a, layoutParams);
    }

    public MyReplyBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m74198a(context);
    }
}
