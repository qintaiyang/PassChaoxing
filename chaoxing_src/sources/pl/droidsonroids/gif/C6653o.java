package pl.droidsonroids.gif;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6653o implements Drawable.Callback {

    /* renamed from: a */
    public final CopyOnWriteArrayList<a> f20082a;

    /* renamed from: b */
    public final boolean f20083b;

    public C6653o() {
        this(false);
    }

    /* renamed from: a */
    public void m21966a(Drawable.Callback callback) {
        for (int i9 = 0; i9 < this.f20082a.size(); i9++) {
            a aVar = this.f20082a.get(i9);
            if (aVar.get() == null) {
                this.f20082a.remove(aVar);
            }
        }
        this.f20082a.addIfAbsent(new a(callback));
    }

    /* renamed from: b */
    public void m21967b(Drawable.Callback callback) {
        for (int i9 = 0; i9 < this.f20082a.size(); i9++) {
            a aVar = this.f20082a.get(i9);
            Drawable.Callback callback2 = aVar.get();
            if (callback2 == null || callback2 == callback) {
                this.f20082a.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        for (int i9 = 0; i9 < this.f20082a.size(); i9++) {
            a aVar = this.f20082a.get(i9);
            Drawable.Callback callback = aVar.get();
            if (callback == null) {
                this.f20082a.remove(aVar);
            } else if (this.f20083b && (callback instanceof View)) {
                ((View) callback).invalidate();
            } else {
                callback.invalidateDrawable(drawable);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j9) {
        for (int i9 = 0; i9 < this.f20082a.size(); i9++) {
            a aVar = this.f20082a.get(i9);
            Drawable.Callback callback = aVar.get();
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j9);
            } else {
                this.f20082a.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        for (int i9 = 0; i9 < this.f20082a.size(); i9++) {
            a aVar = this.f20082a.get(i9);
            Drawable.Callback callback = aVar.get();
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            } else {
                this.f20082a.remove(aVar);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.o$a */
    public static final class a extends WeakReference<Drawable.Callback> {
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && get() == ((a) obj).get();
        }

        public a(Drawable.Callback callback) {
            super(callback);
        }

        public int hashCode() {
            Drawable.Callback callback = get();
            if (callback != null) {
                return callback.hashCode();
            }
            return 0;
        }
    }

    public C6653o(boolean z9) {
        this.f20082a = new CopyOnWriteArrayList<>();
        this.f20083b = z9;
    }
}
