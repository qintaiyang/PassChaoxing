package androidx.camera.video.internal.compat;

import android.media.AudioFormat;
import android.media.AudioRecord;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(23)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Api23Impl {
    @NonNull
    @DoNotInline
    public static AudioRecord.Builder createAudioRecordBuilder() {
        return new AudioRecord.Builder();
    }

    private Api23Impl() {
    }

    @NonNull
    @RequiresPermission("android.permission.RECORD_AUDIO")
    @DoNotInline
    public static AudioRecord build(@NonNull AudioRecord.Builder builder) {
        return builder.build();
    }

    @DoNotInline
    public static void setAudioFormat(@NonNull AudioRecord.Builder builder, @NonNull AudioFormat audioFormat) throws IllegalArgumentException {
        builder.setAudioFormat(audioFormat);
    }

    @DoNotInline
    public static void setAudioSource(@NonNull AudioRecord.Builder builder, int i11) throws IllegalArgumentException {
        builder.setAudioSource(i11);
    }

    @DoNotInline
    public static void setBufferSizeInBytes(@NonNull AudioRecord.Builder builder, int i11) throws IllegalArgumentException {
        builder.setBufferSizeInBytes(i11);
    }
}
