package androidx.camera.core.imagecapture;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.impl.utils.TransformUtils;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.processing.Operation;
import androidx.camera.core.processing.Packet;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class Image2JpegBytes implements Operation<AbstractC0652In, Packet<byte[]>> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    /* renamed from: androidx.camera.core.imagecapture.Image2JpegBytes$In */
    public static abstract class AbstractC0652In {
        public abstract int getJpegQuality();

        public abstract Packet<ImageProxy> getPacket();

        @NonNull
        /* renamed from: of */
        public static AbstractC0652In m1246of(@NonNull Packet<ImageProxy> packet, int i11) {
            return new AutoValue_Image2JpegBytes_In(packet, i11);
        }
    }

    private static Exif extractExif(@NonNull byte[] bArr) throws ImageCaptureException {
        try {
            return Exif.createFromInputStream(new ByteArrayInputStream(bArr));
        } catch (IOException e11) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e11);
        }
    }

    @Override // androidx.camera.core.processing.Operation
    @NonNull
    public Packet<byte[]> apply(@NonNull AbstractC0652In abstractC0652In) throws ImageCaptureException {
        Packet<byte[]> packetProcessYuvImage;
        try {
            int format = abstractC0652In.getPacket().getFormat();
            if (format == 35) {
                packetProcessYuvImage = processYuvImage(abstractC0652In);
            } else {
                if (format != 256) {
                    throw new IllegalArgumentException("Unexpected format: " + format);
                }
                packetProcessYuvImage = processJpegImage(abstractC0652In);
            }
            return packetProcessYuvImage;
        } finally {
            abstractC0652In.getPacket().getData().close();
        }
    }

    private Packet<byte[]> processJpegImage(@NonNull AbstractC0652In abstractC0652In) {
        Packet<ImageProxy> packet = abstractC0652In.getPacket();
        byte[] bArrJpegImageToJpegByteArray = ImageUtil.jpegImageToJpegByteArray(packet.getData());
        Exif exif = packet.getExif();
        Objects.requireNonNull(exif);
        return Packet.m1393of(bArrJpegImageToJpegByteArray, exif, 256, packet.getSize(), packet.getCropRect(), packet.getRotationDegrees(), packet.getSensorToBufferTransform(), packet.getCameraCaptureResult());
    }

    private Packet<byte[]> processYuvImage(@NonNull AbstractC0652In abstractC0652In) throws ImageCaptureException {
        Packet<ImageProxy> packet = abstractC0652In.getPacket();
        ImageProxy data = packet.getData();
        Rect cropRect = packet.getCropRect();
        try {
            byte[] bArrYuvImageToJpegByteArray = ImageUtil.yuvImageToJpegByteArray(data, cropRect, abstractC0652In.getJpegQuality(), packet.getRotationDegrees());
            return Packet.m1393of(bArrYuvImageToJpegByteArray, extractExif(bArrYuvImageToJpegByteArray), 256, new Size(cropRect.width(), cropRect.height()), new Rect(0, 0, cropRect.width(), cropRect.height()), packet.getRotationDegrees(), TransformUtils.updateSensorToBufferTransform(packet.getSensorToBufferTransform(), cropRect), packet.getCameraCaptureResult());
        } catch (ImageUtil.CodecFailedException e11) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e11);
        }
    }
}
