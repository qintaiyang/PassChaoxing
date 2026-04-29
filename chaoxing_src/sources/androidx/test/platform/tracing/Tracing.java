package androidx.test.platform.tracing;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.util.Checks;
import androidx.test.platform.tracing.Tracer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1029vw.InterfaceC40828o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Tracing {
    private static final String TAG = "Tracing";
    private static final Tracing singleton = new Tracing();
    private final List<Tracer> tracers = Collections.synchronizedList(new ArrayList());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TracerSpan implements Tracer.Span {
        private final Map<Tracer, Tracer.Span> spans;

        private TracerSpan(@NonNull Map<Tracer, Tracer.Span> spans) {
            this.spans = spans;
        }

        @Override // androidx.test.platform.tracing.Tracer.Span, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<Tracer.Span> it = this.spans.values().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }

        @Override // androidx.test.platform.tracing.Tracer.Span
        @NonNull
        public Tracer.Span beginChildSpan(@NonNull String name) {
            HashMap map;
            Checks.checkNotNull(name);
            synchronized (Tracing.this.tracers) {
                try {
                    map = new HashMap(Tracing.this.tracers.size());
                    for (Tracer tracer : Tracing.this.tracers) {
                        Tracer.Span span = this.spans.get(tracer);
                        if (span != null) {
                            map.put(tracer, Tracing.createUnmanagedChildSpan(span, name));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return Tracing.this.new TracerSpan(map);
        }
    }

    @NonNull
    public static Tracing getInstance() {
        return singleton;
    }

    public void registerTracer(@NonNull Tracer tracer) {
        Checks.checkNotNull(tracer, "Tracer cannot be null.");
        if (this.tracers.contains(tracer)) {
            Log.w(TAG, "Tracer already present: " + String.valueOf(tracer.getClass()));
            return;
        }
        Log.i(TAG, "Tracer added: " + String.valueOf(tracer.getClass()));
        this.tracers.add(tracer);
    }

    public void unregisterTracer(Tracer tracer) {
        this.tracers.remove(tracer);
        String str = TAG;
        Log.i(str, "Tracer removed: " + String.valueOf(tracer == null ? null : tracer.getClass()));
    }

    private Tracing() {
        registerTracer(new AndroidXTracer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Tracer.Span createUnmanagedChildSpan(Tracer.Span parentSpan, String name) {
        return parentSpan.beginChildSpan(name);
    }

    private static Tracer.Span createUnmanagedSpan(Tracer tracer, String name) {
        return tracer.beginSpan(name);
    }

    @NonNull
    @InterfaceC40828o
    public Tracer.Span beginSpan(@NonNull String name) {
        HashMap map;
        Checks.checkNotNull(name);
        synchronized (this.tracers) {
            try {
                map = new HashMap(this.tracers.size());
                for (Tracer tracer : this.tracers) {
                    map.put(tracer, createUnmanagedSpan(tracer, name));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new TracerSpan(map);
    }
}
