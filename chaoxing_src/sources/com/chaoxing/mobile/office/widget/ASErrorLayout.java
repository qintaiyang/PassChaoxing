package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ASErrorLayout extends LinearLayout {

    /* renamed from: a */
    public ImageView f74014a;

    /* renamed from: b */
    public TextView f74015b;

    public ASErrorLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m79612a() {
        setOrientation(1);
        setGravity(17);
        setBackgroundColor(getResources().getColor(C8207R.color.white));
        View.inflate(getContext(), C8207R.layout.view_attendance_statistics_error, this);
        this.f74015b = (TextView) findViewById(C8207R.id.messageTv);
        this.f74014a = (ImageView) findViewById(C8207R.id.errorIv);
    }

    public ASErrorLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public ASErrorLayout m79613b(int resId) {
        this.f74014a.setImageResource(resId);
        return this;
    }

    /* renamed from: c */
    public ASErrorLayout m79614c(int resId) {
        this.f74015b.setText(resId);
        return this;
    }

    /* renamed from: d */
    public ASErrorLayout m79615d(String text) {
        this.f74015b.setText(text);
        return this;
    }

    public ASErrorLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79612a();
    }
}
