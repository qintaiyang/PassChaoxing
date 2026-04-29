package io.noties.markwon.image;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.ext.latex.C34203a;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.image.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34308l {

    /* renamed from: c */
    public static final LruCache<String, C34203a> f129812c = new a(128);

    /* renamed from: a */
    public final TreeSet<String> f129813a = new TreeSet<>();

    /* renamed from: b */
    public String f129814b = UUID.randomUUID().toString();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.image.l$a */
    public class a extends LruCache<String, C34203a> {
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z11, String str, C34203a c34203a, C34203a c34203a2) {
            if (c34203a == null) {
                return;
            }
            C34297a c34297aM137740a = c34203a.m137740a();
            c34297aM137740a.m137732o(null);
            c34297aM137740a.m137719a();
        }

        public a(int i11) {
            super(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.image.l$b */
    public static class b implements Drawable.Callback {

        /* renamed from: a */
        public final TextView f129815a;

        /* renamed from: b */
        public final c f129816b;

        /* renamed from: c */
        public Rect f129817c;

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            this.f129815a.removeCallbacks(runnable);
        }

        public b(@NonNull TextView textView, Rect rect) {
            this.f129815a = textView;
            this.f129816b = new d(textView);
            this.f129817c = new Rect(rect);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull final Drawable drawable) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.f129815a.post(new Runnable() { // from class: io.noties.markwon.image.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f129818a.invalidateDrawable(drawable);
                    }
                });
                return;
            }
            Rect bounds = drawable.getBounds();
            if (!this.f129817c.equals(bounds)) {
                this.f129816b.invalidate();
                this.f129817c = new Rect(bounds);
            } else {
                this.f129815a.postInvalidate();
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j11) {
            this.f129815a.postDelayed(runnable, j11 - SystemClock.uptimeMillis());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.image.l$c */
    public interface c {
        void invalidate();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.noties.markwon.image.l$d */
    public static class d implements c, Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final TextView textView;

        public d(@NonNull TextView textView) {
            this.textView = textView;
        }

        @Override // io.noties.markwon.image.C34308l.c
        public void invalidate() {
            this.textView.removeCallbacks(this);
            this.textView.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TextView textView = this.textView;
            textView.setText(textView.getText(), TextView.BufferType.SPANNABLE);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static String m137746b(String str) {
        return "image_" + str;
    }

    /* renamed from: c */
    public static String m137747c(String str, C34203a c34203a) {
        return "latex_" + str + "_" + c34203a.m137740a().m137720b();
    }

    /* renamed from: a */
    public void m137748a() {
        this.f129813a.clear();
    }

    /* renamed from: d */
    public void m137749d(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder == null) {
            return;
        }
        C34203a[] c34203aArr = (C34203a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C34203a.class);
        if (c34203aArr == null) {
            return;
        }
        for (C34203a c34203a : c34203aArr) {
            m137750e(spannableStringBuilder, c34203a);
        }
    }

    /* renamed from: g */
    public final void m137752g(@NonNull TextView textView) {
        if (this.f129813a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f129813a.iterator();
        while (it.hasNext()) {
            C34203a c34203a = f129812c.get(it.next());
            if (c34203a != null) {
                C34297a c34297aM137740a = c34203a.m137740a();
                if (c34297aM137740a.m137725g() != null) {
                    c34297aM137740a.m137732o(null);
                    it.remove();
                } else if (c34297aM137740a.getCallback() == null) {
                    c34297aM137740a.m137732o(new b(textView, c34297aM137740a.getBounds()));
                }
            }
        }
    }

    /* renamed from: h */
    public void m137753h(String str) {
        if (TextUtils.equals(str, this.f129814b)) {
            m137748a();
        }
        this.f129814b = str;
    }

    /* renamed from: j */
    public final void m137755j() {
        if (this.f129813a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f129813a.iterator();
        while (it.hasNext()) {
            C34203a c34203a = f129812c.get(it.next());
            if (c34203a != null) {
                c34203a.m137740a().m137732o(null);
            }
        }
    }

    /* renamed from: e */
    public final void m137750e(SpannableStringBuilder spannableStringBuilder, C34203a c34203a) {
        int spanStart = spannableStringBuilder.getSpanStart(c34203a);
        int spanEnd = spannableStringBuilder.getSpanEnd(c34203a);
        String strM137747c = m137747c(this.f129814b, c34203a);
        LruCache<String, C34203a> lruCache = f129812c;
        C34203a c34203a2 = lruCache.get(strM137747c);
        if (c34203a2 != null) {
            spannableStringBuilder.setSpan(c34203a2, spanStart, spanEnd, 33);
        } else {
            this.f129813a.add(strM137747c);
            lruCache.put(strM137747c, c34203a);
        }
    }

    /* renamed from: f */
    public void m137751f(@NonNull TextView textView) {
        m137752g(textView);
    }

    /* renamed from: i */
    public void m137754i() {
        m137755j();
    }
}
