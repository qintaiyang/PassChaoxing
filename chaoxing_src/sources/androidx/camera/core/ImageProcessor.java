package androidx.camera.core;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface ImageProcessor {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Request {
        @NonNull
        @AnyThread
        List<ImageProxy> getInputImages();

        @AnyThread
        int getOutputFormat();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Response {
        @Nullable
        @AnyThread
        ImageProxy getOutputImage();
    }

    @NonNull
    Response process(@NonNull Request request);
}
