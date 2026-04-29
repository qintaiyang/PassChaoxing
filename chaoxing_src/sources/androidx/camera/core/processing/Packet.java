package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.impl.utils.TransformUtils;
import androidx.core.util.Preconditions;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC40103c
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Packet<T> {
    @NonNull
    /* renamed from: of */
    public static Packet<Bitmap> m1390of(@NonNull Bitmap bitmap, @NonNull Exif exif, @NonNull Rect rect, int i11, @NonNull Matrix matrix, @NonNull CameraCaptureResult cameraCaptureResult) {
        return new AutoValue_Packet(bitmap, exif, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i11, matrix, cameraCaptureResult);
    }

    @NonNull
    public abstract CameraCaptureResult getCameraCaptureResult();

    @NonNull
    public abstract Rect getCropRect();

    @NonNull
    public abstract T getData();

    @Nullable
    public abstract Exif getExif();

    public abstract int getFormat();

    public abstract int getRotationDegrees();

    @NonNull
    public abstract Matrix getSensorToBufferTransform();

    @NonNull
    public abstract Size getSize();

    @NonNull
    /* renamed from: of */
    public static Packet<ImageProxy> m1391of(@NonNull ImageProxy imageProxy, @Nullable Exif exif, @NonNull Rect rect, int i11, @NonNull Matrix matrix, @NonNull CameraCaptureResult cameraCaptureResult) {
        return m1392of(imageProxy, exif, new Size(imageProxy.getWidth(), imageProxy.getHeight()), rect, i11, matrix, cameraCaptureResult);
    }

    public boolean hasCropping() {
        return TransformUtils.hasCropping(getCropRect(), getSize());
    }

    @NonNull
    /* renamed from: of */
    public static Packet<ImageProxy> m1392of(@NonNull ImageProxy imageProxy, @Nullable Exif exif, @NonNull Size size, @NonNull Rect rect, int i11, @NonNull Matrix matrix, @NonNull CameraCaptureResult cameraCaptureResult) {
        if (imageProxy.getFormat() == 256) {
            Preconditions.checkNotNull(exif, "JPEG image must have Exif.");
        }
        return new AutoValue_Packet(imageProxy, exif, imageProxy.getFormat(), size, rect, i11, matrix, cameraCaptureResult);
    }

    @NonNull
    /* renamed from: of */
    public static Packet<byte[]> m1393of(@NonNull byte[] bArr, @NonNull Exif exif, int i11, @NonNull Size size, @NonNull Rect rect, int i12, @NonNull Matrix matrix, @NonNull CameraCaptureResult cameraCaptureResult) {
        return new AutoValue_Packet(bArr, exif, i11, size, rect, i12, matrix, cameraCaptureResult);
    }
}
