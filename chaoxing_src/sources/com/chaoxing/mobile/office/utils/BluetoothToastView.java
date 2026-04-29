package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6517R;
import com.chaoxing.android.widget.ToastView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BluetoothToastView extends ToastView {

    /* renamed from: a */
    public final TextView f73662a;

    public BluetoothToastView(Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.android.widget.ToastView
    public void setText(int resId) {
        this.f73662a.setText(resId);
    }

    public BluetoothToastView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // com.chaoxing.android.widget.ToastView
    @Nullable
    public CharSequence getText() {
        return this.f73662a.getText();
    }

    @Override // com.chaoxing.android.widget.ToastView
    public void setText(@NonNull CharSequence text) {
        this.f73662a.setText(text);
    }

    public BluetoothToastView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public BluetoothToastView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        View.inflate(context, C8207R.layout.as_blue_tooth_toast_view, this);
        this.f73662a = (TextView) findViewById(C6517R.id.cx_widget_toast_text_view);
    }
}
