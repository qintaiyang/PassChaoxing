package io.noties.markwon.image;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.C34189R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.image.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC34300d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.image.d$a */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f129792a;

        public a(TextView textView) {
            this.f129792a = textView;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC34300d.m137738c(this.f129792a);
            view.removeOnAttachStateChangeListener(this);
            view.setTag(C34189R.id.markwon_drawables_scheduler, null);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.image.d$b */
    public static class b implements Drawable.Callback {

        /* renamed from: a */
        public final TextView f129793a;

        /* renamed from: b */
        public final InterfaceC42233b f129794b;

        /* renamed from: c */
        public Rect f129795c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.noties.markwon.image.d$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Drawable val$who;

            public a(Drawable drawable) {
                this.val$who = drawable;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.invalidateDrawable(this.val$who);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.noties.markwon.image.d$b$b, reason: collision with other inner class name */
        public interface InterfaceC42233b {
            void invalidate();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            this.f129793a.removeCallbacks(runnable);
        }

        public b(@NonNull TextView textView, @NonNull InterfaceC42233b interfaceC42233b, Rect rect) {
            this.f129793a = textView;
            this.f129794b = interfaceC42233b;
            this.f129795c = new Rect(rect);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.f129793a.post(new a(drawable));
                return;
            }
            Rect bounds = drawable.getBounds();
            if (!this.f129795c.equals(bounds)) {
                this.f129794b.invalidate();
                this.f129795c = new Rect(bounds);
            } else {
                this.f129793a.postInvalidate();
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
            this.f129793a.postDelayed(runnable, j11 - SystemClock.uptimeMillis());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.noties.markwon.image.d$c */
    public static class c implements b.InterfaceC42233b, Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final TextView textView;

        public c(@NonNull TextView textView) {
            this.textView = textView;
        }

        @Override // io.noties.markwon.image.AbstractC34300d.b.InterfaceC42233b
        public void invalidate() {
            this.textView.removeCallbacks(this);
            this.textView.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TextView textView = this.textView;
            textView.setText(textView.getText());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static void m137737b(@NonNull TextView textView) {
        Integer num = (Integer) textView.getTag(C34189R.id.markwon_drawables_scheduler_last_text_hashcode);
        int iHashCode = textView.getText().hashCode();
        if (num == null || num.intValue() != iHashCode) {
            textView.setTag(C34189R.id.markwon_drawables_scheduler_last_text_hashcode, Integer.valueOf(iHashCode));
            C34301e[] c34301eArrM137736a = m137736a(textView);
            if (c34301eArrM137736a == null || c34301eArrM137736a.length <= 0) {
                return;
            }
            if (textView.getTag(C34189R.id.markwon_drawables_scheduler) == null) {
                a aVar = new a(textView);
                textView.addOnAttachStateChangeListener(aVar);
                textView.setTag(C34189R.id.markwon_drawables_scheduler, aVar);
            }
            c cVar = new c(textView);
            for (C34301e c34301e : c34301eArrM137736a) {
                C34297a c34297aM137740a = c34301e.m137740a();
                c34297aM137740a.m137732o(new b(textView, cVar, c34297aM137740a.getBounds()));
            }
        }
    }

    /* renamed from: c */
    public static void m137738c(@NonNull TextView textView) {
        if (textView.getTag(C34189R.id.markwon_drawables_scheduler_last_text_hashcode) == null) {
            return;
        }
        textView.setTag(C34189R.id.markwon_drawables_scheduler_last_text_hashcode, null);
        C34301e[] c34301eArrM137736a = m137736a(textView);
        if (c34301eArrM137736a == null || c34301eArrM137736a.length <= 0) {
            return;
        }
        for (C34301e c34301e : c34301eArrM137736a) {
            c34301e.m137740a().m137732o(null);
        }
    }

    @Nullable
    /* renamed from: a */
    public static C34301e[] m137736a(@NonNull TextView textView) {
        int length;
        CharSequence text = textView.getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        if (length != 0 && (text instanceof Spanned)) {
            return (C34301e[]) ((Spanned) text).getSpans(0, length, C34301e.class);
        }
        return null;
    }
}
