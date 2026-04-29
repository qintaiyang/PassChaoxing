package ca;

import android.content.Context;
import android.net.Uri;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.util.StorageUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ca.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C3168a {
    /* renamed from: a */
    public static long m5382a(int bitrate, long duration) {
        return StorageUnit.BITS.toBytez((long) ((bitrate * duration) / 1000.0d));
    }

    /* renamed from: b */
    public static int m5383b(int srcWidth, int srcHeight, int srcBitrate, int outputWidth, int outputHeight) {
        int i11 = (int) (outputWidth * 3.0f * outputHeight);
        return (srcWidth * srcHeight < outputWidth * outputHeight || srcBitrate == 0 || srcBitrate >= i11) ? i11 : srcBitrate;
    }

    @NonNull
    /* renamed from: d */
    public static Size m5385d(int srcWidth, int srcHeight, int acceptSize) {
        return (acceptSize <= 0 || srcWidth <= acceptSize || srcHeight <= acceptSize) ? new Size(srcWidth, srcHeight) : srcWidth < srcHeight ? new Size(acceptSize, (srcHeight * acceptSize) / srcWidth) : new Size((srcWidth * acceptSize) / srcHeight, acceptSize);
    }

    @WorkerThread
    /* renamed from: c */
    public static long m5384c(@NonNull Context context, @NonNull Uri uri, int acceptSize) {
        MediaMetadata mediaMetadataExtract = MediaMetadata.extract(context, uri);
        Size sizeM5385d = m5385d(mediaMetadataExtract.videoWidth, mediaMetadataExtract.videoHeight, acceptSize);
        return m5382a(m5383b(mediaMetadataExtract.videoWidth, mediaMetadataExtract.videoHeight, mediaMetadataExtract.bitrate, sizeM5385d.getWidth(), sizeM5385d.getHeight()), mediaMetadataExtract.duration);
    }
}
