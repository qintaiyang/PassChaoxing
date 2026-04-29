package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceToTextView extends LinearLayout {

    /* renamed from: a */
    public CircleProgressBar f34434a;

    /* renamed from: b */
    public TextView f34435b;

    /* renamed from: c */
    public TextView f34436c;

    public VoiceToTextView(Context context) {
        this(context, null);
    }

    public VoiceToTextView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public final void m38936a() {
        this.f34434a = (CircleProgressBar) findViewById(C8207R.id.pbToText);
        this.f34435b = (TextView) findViewById(C8207R.id.tvToText);
        this.f34436c = (TextView) findViewById(C8207R.id.tvConvertComplete);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m38936a();
    }
}
