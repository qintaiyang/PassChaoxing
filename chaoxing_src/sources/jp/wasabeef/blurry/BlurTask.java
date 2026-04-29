package jp.wasabeef.blurry;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class BlurTask {
    private static final ExecutorService THREAD_POOL = Executors.newCachedThreadPool();
    private final Bitmap bitmap;
    private MediatorLiveData<Bitmap> blurBitmap = new MediatorLiveData<>();
    private final WeakReference<Context> contextWeakRef;
    private final BlurFactor factor;

    public BlurTask(View view, BlurFactor blurFactor) {
        this.factor = blurFactor;
        this.contextWeakRef = new WeakReference<>(view.getContext());
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        view.setDrawingCacheQuality(524288);
        Bitmap drawingCache = view.getDrawingCache();
        this.bitmap = Bitmap.createBitmap(drawingCache);
        drawingCache.recycle();
    }

    public LiveData<Bitmap> execute() {
        THREAD_POOL.execute(new Runnable() { // from class: jp.wasabeef.blurry.BlurTask.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                BlurTask.this.blurBitmap.postValue(Blur.m139779of((Context) BlurTask.this.contextWeakRef.get(), BlurTask.this.bitmap, BlurTask.this.factor));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this.blurBitmap;
    }

    public BlurTask(Context context, Bitmap bitmap, BlurFactor blurFactor) {
        this.factor = blurFactor;
        this.contextWeakRef = new WeakReference<>(context);
        this.bitmap = bitmap;
    }
}
