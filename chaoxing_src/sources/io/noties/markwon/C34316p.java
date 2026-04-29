package io.noties.markwon;

import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.text.PrecomputedTextCompat;
import io.noties.markwon.AbstractC34197e;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34316p implements AbstractC34197e.b {

    /* renamed from: a */
    @Nullable
    public final Executor f129832a;

    @NonNull
    /* renamed from: b */
    public static C34316p m137786b() {
        return new C34316p(null);
    }

    @NonNull
    /* renamed from: c */
    public static C34316p m137787c(@Nullable Executor executor) {
        return new C34316p(executor);
    }

    @Override // io.noties.markwon.AbstractC34197e.b
    /* renamed from: a */
    public void mo137488a(@NonNull TextView textView, @NonNull Spanned spanned, @NonNull TextView.BufferType bufferType, @NonNull Runnable runnable) {
        if (textView instanceof AppCompatTextView) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) textView;
            appCompatTextView.setTextFuture(PrecomputedTextCompat.getTextFuture(spanned, appCompatTextView.getTextMetricsParamsCompat(), this.f129832a));
            runnable.run();
        } else {
            throw new IllegalStateException("TextView provided is not an instance of AppCompatTextView, cannot call setTextFuture(), textView: " + textView);
        }
    }

    public C34316p(@Nullable Executor executor) {
        this.f129832a = executor;
    }
}
