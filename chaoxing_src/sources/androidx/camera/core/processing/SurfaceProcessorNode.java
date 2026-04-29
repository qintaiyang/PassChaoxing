package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.Logger;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.TransformUtils;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SurfaceProcessorNode implements Node<AbstractC0763In, Out> {
    private static final String TAG = "SurfaceProcessorNode";

    @NonNull
    final CameraInternal mCameraInternal;

    @Nullable
    private AbstractC0763In mInput;

    @Nullable
    private Out mOutput;

    @NonNull
    final SurfaceProcessorInternal mSurfaceProcessor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    /* renamed from: androidx.camera.core.processing.SurfaceProcessorNode$In */
    public static abstract class AbstractC0763In {
        @NonNull
        public abstract List<OutConfig> getOutConfigs();

        @NonNull
        public abstract SurfaceEdge getSurfaceEdge();

        @NonNull
        /* renamed from: of */
        public static AbstractC0763In m1402of(@NonNull SurfaceEdge surfaceEdge, @NonNull List<OutConfig> list) {
            return new AutoValue_SurfaceProcessorNode_In(surfaceEdge, list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Out extends HashMap<OutConfig, SurfaceEdge> {
    }

    /* renamed from: a */
    public static /* synthetic */ void m1400a(SurfaceProcessorNode surfaceProcessorNode) {
        Out out = surfaceProcessorNode.mOutput;
        if (out != null) {
            Iterator<SurfaceEdge> it = out.values().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
    }

    private void sendSurfacesToProcessorWhenReady(@NonNull SurfaceEdge surfaceEdge, @NonNull Map<OutConfig, SurfaceEdge> map) {
        final SurfaceRequest surfaceRequestCreateSurfaceRequest = surfaceEdge.createSurfaceRequest(this.mCameraInternal);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<OutConfig, SurfaceEdge> entry : map.entrySet()) {
            arrayList.add(entry.getValue().createSurfaceOutputFuture(surfaceEdge.getSize(), entry.getKey().getCropRect(), surfaceEdge.getRotationDegrees(), surfaceEdge.getMirroring()));
        }
        setupRotationUpdates(surfaceRequestCreateSurfaceRequest, map.values(), surfaceEdge.getMirroring(), surfaceEdge.getRotationDegrees());
        Futures.addCallback(Futures.allAsList(arrayList), new FutureCallback<List<SurfaceOutput>>() { // from class: androidx.camera.core.processing.SurfaceProcessorNode.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(@NonNull Throwable th2) {
                surfaceRequestCreateSurfaceRequest.willNotProvideSurface();
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(@Nullable List<SurfaceOutput> list) {
                Preconditions.checkNotNull(list);
                try {
                    Iterator<SurfaceOutput> it = list.iterator();
                    while (it.hasNext()) {
                        SurfaceProcessorNode.this.mSurfaceProcessor.onOutputSurface(it.next());
                    }
                    SurfaceProcessorNode.this.mSurfaceProcessor.onInputSurface(surfaceRequestCreateSurfaceRequest);
                } catch (ProcessingException e11) {
                    Logger.m1213e(SurfaceProcessorNode.TAG, "Failed to setup SurfaceProcessor input.", e11);
                }
            }
        }, CameraXExecutors.mainThreadExecutor());
    }

    @Override // androidx.camera.core.processing.Node
    public void release() {
        this.mSurfaceProcessor.release();
        CameraXExecutors.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.processing.s
            @Override // java.lang.Runnable
            public final void run() {
                SurfaceProcessorNode.m1400a(this.f1199a);
            }
        });
    }

    @Override // androidx.camera.core.processing.Node
    @NonNull
    @MainThread
    public Out transform(@NonNull AbstractC0763In abstractC0763In) {
        Threads.checkMainThread();
        this.mInput = abstractC0763In;
        this.mOutput = new Out();
        SurfaceEdge surfaceEdge = abstractC0763In.getSurfaceEdge();
        for (OutConfig outConfig : abstractC0763In.getOutConfigs()) {
            this.mOutput.put(outConfig, transformSingleOutput(surfaceEdge, outConfig));
        }
        sendSurfacesToProcessorWhenReady(surfaceEdge, this.mOutput);
        return this.mOutput;
    }

    public SurfaceProcessorNode(@NonNull CameraInternal cameraInternal, @NonNull SurfaceProcessorInternal surfaceProcessorInternal) {
        this.mCameraInternal = cameraInternal;
        this.mSurfaceProcessor = surfaceProcessorInternal;
    }

    /* renamed from: b */
    public static /* synthetic */ void m1401b(int i11, boolean z11, Collection collection, SurfaceRequest.TransformationInfo transformationInfo) {
        int rotationDegrees = transformationInfo.getRotationDegrees() - i11;
        if (z11) {
            rotationDegrees = -rotationDegrees;
        }
        int iWithin360 = TransformUtils.within360(rotationDegrees);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((SurfaceEdge) it.next()).setRotationDegrees(iWithin360);
        }
    }

    @NonNull
    private SurfaceEdge transformSingleOutput(@NonNull SurfaceEdge surfaceEdge, @NonNull OutConfig outConfig) {
        Objects.requireNonNull(surfaceEdge);
        RunnableC0775l runnableC0775l = new RunnableC0775l(surfaceEdge);
        Size size = surfaceEdge.getSize();
        outConfig.getCropRect();
        int rotationDegrees = surfaceEdge.getRotationDegrees();
        boolean mirroring = surfaceEdge.getMirroring();
        Matrix matrix = new Matrix(surfaceEdge.getSensorToBufferTransform());
        matrix.postConcat(TransformUtils.getRectToRect(TransformUtils.sizeToRectF(size), TransformUtils.sizeToRectF(outConfig.getSize()), rotationDegrees, mirroring));
        Preconditions.checkArgument(TransformUtils.isAspectRatioMatchingWithRoundingError(TransformUtils.getRotatedSize(outConfig.getCropRect(), rotationDegrees), outConfig.getSize()));
        return new SurfaceEdge(outConfig.getTargets(), outConfig.getSize(), surfaceEdge.getFormat(), matrix, false, TransformUtils.sizeToRect(outConfig.getSize()), 0, false, runnableC0775l);
    }

    public void setupRotationUpdates(@NonNull SurfaceRequest surfaceRequest, @NonNull final Collection<SurfaceEdge> collection, final boolean z11, final int i11) {
        surfaceRequest.setTransformationInfoListener(CameraXExecutors.mainThreadExecutor(), new SurfaceRequest.TransformationInfoListener() { // from class: androidx.camera.core.processing.t
            @Override // androidx.camera.core.SurfaceRequest.TransformationInfoListener
            public final void onTransformationInfoUpdate(SurfaceRequest.TransformationInfo transformationInfo) {
                SurfaceProcessorNode.m1401b(i11, z11, collection, transformationInfo);
            }
        });
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    public static abstract class OutConfig {
        @NonNull
        /* renamed from: of */
        public static OutConfig m1404of(@NonNull SurfaceEdge surfaceEdge) {
            return m1403of(surfaceEdge.getTargets(), surfaceEdge.getCropRect(), TransformUtils.getRotatedSize(surfaceEdge.getCropRect(), surfaceEdge.getRotationDegrees()));
        }

        @NonNull
        public abstract Rect getCropRect();

        @NonNull
        public abstract Size getSize();

        public abstract int getTargets();

        @NonNull
        /* renamed from: of */
        public static OutConfig m1403of(int i11, @NonNull Rect rect, @NonNull Size size) {
            return new AutoValue_SurfaceProcessorNode_OutConfig(i11, rect, size);
        }
    }
}
