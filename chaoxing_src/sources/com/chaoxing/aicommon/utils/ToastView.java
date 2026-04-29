package com.chaoxing.aicommon.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class ToastView extends FrameLayout {
    public ToastView(Context context) {
        this(context, null);
    }

    @Nullable
    public abstract CharSequence getText();

    public abstract void setText(@StringRes int resId);

    public abstract void setText(@NonNull CharSequence text);

    public ToastView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ToastView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public ToastView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }
}
