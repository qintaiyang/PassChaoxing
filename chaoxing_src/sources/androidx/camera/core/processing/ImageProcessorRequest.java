package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageProcessor;
import androidx.camera.core.ImageProxy;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ImageProcessorRequest implements ImageProcessor.Request {

    @NonNull
    private final List<ImageProxy> mImageProxies;
    private final int mOutputFormat;

    @Override // androidx.camera.core.ImageProcessor.Request
    @NonNull
    public List<ImageProxy> getInputImages() {
        return this.mImageProxies;
    }

    @Override // androidx.camera.core.ImageProcessor.Request
    public int getOutputFormat() {
        return this.mOutputFormat;
    }

    public ImageProcessorRequest(@NonNull List<ImageProxy> list, int i11) {
        this.mImageProxies = list;
        this.mOutputFormat = i11;
    }
}
