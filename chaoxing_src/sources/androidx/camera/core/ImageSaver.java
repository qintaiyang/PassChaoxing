package androidx.camera.core;

import android.content.ContentValues;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.internal.compat.workaround.ExifRotationAvailability;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ImageSaver implements Runnable {
    private static final int COPY_BUFFER_SIZE = 1024;
    private static final int NOT_PENDING = 0;
    private static final int PENDING = 1;
    private static final String TAG = "ImageSaver";
    private static final String TEMP_FILE_PREFIX = "CameraX";
    private static final String TEMP_FILE_SUFFIX = ".tmp";

    @NonNull
    private final OnImageSavedCallback mCallback;
    private final ImageProxy mImage;
    private final int mJpegQuality;
    private final int mOrientation;

    @NonNull
    private final ImageCapture.OutputFileOptions mOutputFileOptions;

    @NonNull
    private final Executor mSequentialIoExecutor;

    @NonNull
    private final Executor mUserCallbackExecutor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnImageSavedCallback {
        void onError(@NonNull SaveError saveError, @NonNull String str, @Nullable Throwable th2);

        void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SaveError {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    @Nullable
    private File saveImageToTempFile() throws IOException {
        File fileCreateTempFile;
        SaveError saveError;
        String str;
        Throwable th2;
        try {
            if (isSaveToFile()) {
                fileCreateTempFile = new File(this.mOutputFileOptions.getFile().getParent(), TEMP_FILE_PREFIX + UUID.randomUUID().toString() + TEMP_FILE_SUFFIX);
            } else {
                fileCreateTempFile = File.createTempFile(TEMP_FILE_PREFIX, TEMP_FILE_SUFFIX);
            }
            try {
                ImageProxy imageProxy = this.mImage;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        fileOutputStream.write(imageToJpegByteArray(this.mImage, this.mJpegQuality));
                        Exif exifCreateFromFile = Exif.createFromFile(fileCreateTempFile);
                        Exif.createFromImageProxy(this.mImage).copyToCroppedImage(exifCreateFromFile);
                        if (!new ExifRotationAvailability().shouldUseExifOrientation(this.mImage)) {
                            exifCreateFromFile.rotate(this.mOrientation);
                        }
                        ImageCapture.Metadata metadata = this.mOutputFileOptions.getMetadata();
                        if (metadata.isReversedHorizontal()) {
                            exifCreateFromFile.flipHorizontally();
                        }
                        if (metadata.isReversedVertical()) {
                            exifCreateFromFile.flipVertically();
                        }
                        if (metadata.getLocation() != null) {
                            exifCreateFromFile.attachLocation(this.mOutputFileOptions.getMetadata().getLocation());
                        }
                        exifCreateFromFile.save();
                        fileOutputStream.close();
                        if (imageProxy != null) {
                            imageProxy.close();
                        }
                        th2 = null;
                        saveError = null;
                        str = null;
                    } finally {
                    }
                } catch (Throwable th3) {
                    if (imageProxy != null) {
                        try {
                            imageProxy.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (ImageUtil.CodecFailedException e11) {
                int i11 = C06171.f1028x12b8ec9c[e11.getFailureType().ordinal()];
                if (i11 == 1) {
                    saveError = SaveError.ENCODE_FAILED;
                    str = "Failed to encode mImage";
                    th2 = e11;
                } else if (i11 != 2) {
                    saveError = SaveError.UNKNOWN;
                    str = "Failed to transcode mImage";
                    th2 = e11;
                } else {
                    saveError = SaveError.CROP_FAILED;
                    str = "Failed to crop mImage";
                    th2 = e11;
                }
            } catch (IOException e12) {
                e = e12;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th2 = e;
            } catch (IllegalArgumentException e13) {
                e = e13;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th2 = e;
            } catch (OutOfMemoryError e14) {
                saveError = SaveError.UNKNOWN;
                str = "Processing failed due to low memory.";
                th2 = e14;
            }
            if (saveError == null) {
                return fileCreateTempFile;
            }
            postError(saveError, str, th2);
            fileCreateTempFile.delete();
            return null;
        } catch (IOException e15) {
            postError(SaveError.FILE_IO_FAILED, "Failed to create temp file", e15);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.camera.core.ImageSaver$1 */
    public static /* synthetic */ class C06171 {

        /* renamed from: $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType */
        static final /* synthetic */ int[] f1028x12b8ec9c;

        static {
            int[] iArr = new int[ImageUtil.CodecFailedException.FailureType.values().length];
            f1028x12b8ec9c = iArr;
            try {
                iArr[ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1028x12b8ec9c[ImageUtil.CodecFailedException.FailureType.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1028x12b8ec9c[ImageUtil.CodecFailedException.FailureType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void copyTempFileToOutputStream(@NonNull File file, @NonNull OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private boolean copyTempFileToUri(@NonNull File file, @NonNull Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = this.mOutputFileOptions.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream == null) {
            if (outputStreamOpenOutputStream != null) {
                outputStreamOpenOutputStream.close();
            }
            return false;
        }
        try {
            copyTempFileToOutputStream(file, outputStreamOpenOutputStream);
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th2) {
            try {
                outputStreamOpenOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private boolean isSaveToFile() {
        return this.mOutputFileOptions.getFile() != null;
    }

    private boolean isSaveToMediaStore() {
        return (this.mOutputFileOptions.getSaveCollection() == null || this.mOutputFileOptions.getContentResolver() == null || this.mOutputFileOptions.getContentValues() == null) ? false : true;
    }

    private boolean isSaveToOutputStream() {
        return this.mOutputFileOptions.getOutputStream() != null;
    }

    private void postError(final SaveError saveError, final String str, @Nullable final Throwable th2) {
        try {
            this.mUserCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.core.m0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1146a.mCallback.onError(saveError, str, th2);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.m1212e(TAG, "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.");
        }
    }

    private void postSuccess(@Nullable final Uri uri) {
        try {
            this.mUserCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.core.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1156a.mCallback.onImageSaved(new ImageCapture.OutputFileResults(uri));
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.m1212e(TAG, "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.");
        }
    }

    private void setContentValuePending(@NonNull ContentValues contentValues, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i11));
        }
    }

    private void setUriNotPending(@NonNull Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            setContentValuePending(contentValues, 0);
            this.mOutputFileOptions.getContentResolver().update(uri, contentValues, null, null);
        }
    }

    public ImageSaver(@NonNull ImageProxy imageProxy, @NonNull ImageCapture.OutputFileOptions outputFileOptions, int i11, @IntRange(from = 1, m970to = 100) int i12, @NonNull Executor executor, @NonNull Executor executor2, @NonNull OnImageSavedCallback onImageSavedCallback) {
        this.mImage = imageProxy;
        this.mOutputFileOptions = outputFileOptions;
        this.mOrientation = i11;
        this.mJpegQuality = i12;
        this.mCallback = onImageSavedCallback;
        this.mUserCallbackExecutor = executor;
        this.mSequentialIoExecutor = executor2;
    }

    @NonNull
    private byte[] imageToJpegByteArray(@NonNull ImageProxy imageProxy, @IntRange(from = 1, m970to = 100) int i11) throws ImageUtil.CodecFailedException {
        boolean zShouldCropImage = ImageUtil.shouldCropImage(imageProxy);
        int format = imageProxy.getFormat();
        if (format == 256) {
            if (!zShouldCropImage) {
                return ImageUtil.jpegImageToJpegByteArray(imageProxy);
            }
            return ImageUtil.jpegImageToJpegByteArray(imageProxy, imageProxy.getCropRect(), i11);
        }
        Rect cropRect = null;
        if (format == 35) {
            if (zShouldCropImage) {
                cropRect = imageProxy.getCropRect();
            }
            return ImageUtil.yuvImageToJpegByteArray(imageProxy, cropRect, i11, 0);
        }
        Logger.m1216w(TAG, "Unrecognized image format: " + format);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void copyTempFileToDestination(@NonNull File file) {
        Uri uriFromFile;
        SaveError saveError;
        String str;
        ContentValues contentValues;
        Preconditions.checkNotNull(file);
        Throwable e11 = null;
        try {
            try {
                if (isSaveToMediaStore()) {
                    if (this.mOutputFileOptions.getContentValues() != null) {
                        contentValues = new ContentValues(this.mOutputFileOptions.getContentValues());
                    } else {
                        contentValues = new ContentValues();
                    }
                    setContentValuePending(contentValues, 1);
                    uriFromFile = this.mOutputFileOptions.getContentResolver().insert(this.mOutputFileOptions.getSaveCollection(), contentValues);
                    try {
                        if (uriFromFile == null) {
                            saveError = SaveError.FILE_IO_FAILED;
                            str = "Failed to insert URI.";
                        } else {
                            if (!copyTempFileToUri(file, uriFromFile)) {
                                saveError = SaveError.FILE_IO_FAILED;
                                str = "Failed to save to URI.";
                            } else {
                                saveError = null;
                                str = null;
                            }
                            setUriNotPending(uriFromFile);
                        }
                    } catch (IOException e12) {
                        e11 = e12;
                        saveError = SaveError.FILE_IO_FAILED;
                        str = "Failed to write destination file.";
                        file.delete();
                        if (saveError != null) {
                        }
                    } catch (IllegalArgumentException e13) {
                        e11 = e13;
                        saveError = SaveError.FILE_IO_FAILED;
                        str = "Failed to write destination file.";
                        file.delete();
                        if (saveError != null) {
                        }
                    } catch (SecurityException e14) {
                        e11 = e14;
                        saveError = SaveError.FILE_IO_FAILED;
                        str = "Failed to write destination file.";
                        file.delete();
                        if (saveError != null) {
                        }
                    }
                } else {
                    if (isSaveToOutputStream()) {
                        copyTempFileToOutputStream(file, this.mOutputFileOptions.getOutputStream());
                    } else if (isSaveToFile()) {
                        File file2 = this.mOutputFileOptions.getFile();
                        if (file2.exists()) {
                            file2.delete();
                        }
                        if (!file.renameTo(file2)) {
                            saveError = SaveError.FILE_IO_FAILED;
                            str = "Failed to rename file.";
                        } else {
                            saveError = null;
                            str = null;
                        }
                        uriFromFile = Uri.fromFile(file2);
                    }
                    uriFromFile = null;
                    saveError = null;
                    str = null;
                }
            } catch (Throwable th2) {
                file.delete();
                throw th2;
            }
        } catch (IOException e15) {
            e = e15;
            Throwable th3 = e;
            uriFromFile = null;
            e11 = th3;
            saveError = SaveError.FILE_IO_FAILED;
            str = "Failed to write destination file.";
            file.delete();
            if (saveError != null) {
            }
        } catch (IllegalArgumentException e16) {
            e = e16;
            Throwable th32 = e;
            uriFromFile = null;
            e11 = th32;
            saveError = SaveError.FILE_IO_FAILED;
            str = "Failed to write destination file.";
            file.delete();
            if (saveError != null) {
            }
        } catch (SecurityException e17) {
            e = e17;
            Throwable th322 = e;
            uriFromFile = null;
            e11 = th322;
            saveError = SaveError.FILE_IO_FAILED;
            str = "Failed to write destination file.";
            file.delete();
            if (saveError != null) {
            }
        }
        file.delete();
        if (saveError != null) {
            postError(saveError, str, e11);
        } else {
            postSuccess(uriFromFile);
        }
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        final File fileSaveImageToTempFile = saveImageToTempFile();
        if (fileSaveImageToTempFile != null) {
            this.mSequentialIoExecutor.execute(new Runnable() { // from class: androidx.camera.core.n0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1154a.copyTempFileToDestination(fileSaveImageToTempFile);
                }
            });
        }
    }
}
