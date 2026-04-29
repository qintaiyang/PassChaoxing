package io.noties.markwon;

import android.os.Build;
import android.text.Spanned;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.text.PrecomputedTextCompat;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.AbstractC34197e;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34323u implements AbstractC34197e.b {

    /* renamed from: a */
    public final Executor f129838a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.noties.markwon.u$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ TextView.BufferType val$bufferType;
        final /* synthetic */ Spanned val$markdown;
        final /* synthetic */ Runnable val$onComplete;
        final /* synthetic */ WeakReference val$reference;

        public a(WeakReference weakReference, Spanned spanned, TextView.BufferType bufferType, Runnable runnable) {
            this.val$reference = weakReference;
            this.val$markdown = spanned;
            this.val$bufferType = bufferType;
            this.val$onComplete = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                PrecomputedTextCompat precomputedTextCompatM137805f = C34323u.m137805f((TextView) this.val$reference.get(), this.val$markdown);
                if (precomputedTextCompatM137805f != null) {
                    C34323u.m137803d((TextView) this.val$reference.get(), precomputedTextCompatM137805f, this.val$bufferType, this.val$onComplete);
                }
            } catch (Throwable th2) {
                Log.e("PrecomputdTxtSetterCmpt", "Exception during pre-computing text", th2);
                C34323u.m137803d((TextView) this.val$reference.get(), this.val$markdown, this.val$bufferType, this.val$onComplete);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.noties.markwon.u$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ TextView.BufferType val$bufferType;
        final /* synthetic */ Runnable val$onComplete;
        final /* synthetic */ Spanned val$text;
        final /* synthetic */ TextView val$textView;

        public b(TextView textView, Spanned spanned, TextView.BufferType bufferType, Runnable runnable) {
            this.val$textView = textView;
            this.val$text = spanned;
            this.val$bufferType = bufferType;
            this.val$onComplete = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$textView.setText(this.val$text, this.val$bufferType);
            this.val$onComplete.run();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public static void m137803d(@Nullable TextView textView, @NonNull Spanned spanned, @NonNull TextView.BufferType bufferType, @NonNull Runnable runnable) {
        if (textView != null) {
            textView.post(new b(textView, spanned, bufferType, runnable));
        }
    }

    @NonNull
    /* renamed from: e */
    public static C34323u m137804e(@NonNull Executor executor) {
        return new C34323u(executor);
    }

    @Nullable
    /* renamed from: f */
    public static PrecomputedTextCompat m137805f(@Nullable TextView textView, @NonNull Spanned spanned) {
        PrecomputedTextCompat.Params paramsBuild;
        if (textView == null) {
            return null;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            paramsBuild = new PrecomputedTextCompat.Params(textView.getTextMetricsParams());
        } else {
            PrecomputedTextCompat.Params.Builder builder = new PrecomputedTextCompat.Params.Builder(textView.getPaint());
            if (i11 >= 23) {
                builder.setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            }
            paramsBuild = builder.build();
        }
        return PrecomputedTextCompat.create(spanned, paramsBuild);
    }

    @Override // io.noties.markwon.AbstractC34197e.b
    /* renamed from: a */
    public void mo137488a(@NonNull TextView textView, @NonNull Spanned spanned, @NonNull TextView.BufferType bufferType, @NonNull Runnable runnable) {
        this.f129838a.execute(new a(new WeakReference(textView), spanned, bufferType, runnable));
    }

    public C34323u(@NonNull Executor executor) {
        this.f129838a = executor;
    }
}
