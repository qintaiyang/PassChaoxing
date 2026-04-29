package p650i9;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.fanzhou.document.SpeechInfo;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33929w0 {
    /* renamed from: a */
    public static void m137048a(@NonNull Context context, @NonNull Bitmap bitmap, @NonNull Uri uri) throws IOException {
        m137049b(context, bitmap, uri, Bitmap.CompressFormat.JPEG, 100);
    }

    /* renamed from: b */
    public static void m137049b(@NonNull Context context, @NonNull Bitmap bitmap, @NonNull Uri uri, Bitmap.CompressFormat compressFormat, int i11) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, SpeechInfo.WORD);
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    bitmap.compress(compressFormat, i11, fileOutputStream);
                    fileOutputStream.close();
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            parcelFileDescriptorOpenFileDescriptor.close();
        }
    }

    /* renamed from: c */
    public static void m137050c(@NonNull Context context, @NonNull Uri uri, @NonNull Uri uri2) throws IOException {
        ContentResolver contentResolver = context.getContentResolver();
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = contentResolver.openFileDescriptor(uri2, SpeechInfo.WORD);
            if (parcelFileDescriptorOpenFileDescriptor != null && parcelFileDescriptorOpenFileDescriptor2 != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor());
                        try {
                            byte[] bArr = new byte[524288];
                            while (true) {
                                int i11 = fileInputStream.read(bArr);
                                if (i11 == -1) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i11);
                                }
                            }
                            fileOutputStream.close();
                            fileInputStream.close();
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            if (parcelFileDescriptorOpenFileDescriptor2 != null) {
                parcelFileDescriptorOpenFileDescriptor2.close();
            }
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
            }
        } catch (Throwable th2) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: d */
    public static void m137051d(@NonNull Context context, @NonNull FileDescriptor fileDescriptor, @NonNull Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, SpeechInfo.WORD);
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            try {
                FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        byte[] bArr = new byte[524288];
                        while (true) {
                            int i11 = fileInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i11);
                            }
                        }
                        fileOutputStream.close();
                        fileInputStream.close();
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            parcelFileDescriptorOpenFileDescriptor.close();
        }
    }

    /* renamed from: e */
    public static void m137052e(@NonNull Context context, @NonNull InputStream inputStream, @NonNull Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, SpeechInfo.WORD);
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    byte[] bArr = new byte[524288];
                    while (true) {
                        int i11 = inputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i11);
                        }
                    }
                    fileOutputStream.close();
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            parcelFileDescriptorOpenFileDescriptor.close();
        }
    }
}
