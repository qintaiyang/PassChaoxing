package ly;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ly.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37574f {

    /* renamed from: a */
    public static final String f138585a = "f";

    /* renamed from: a */
    public static void m154499a(Closeable closeable) throws IOException, PickerException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e11) {
                throw new PickerException(e11);
            }
        }
    }

    /* renamed from: c */
    public static void m154501c(OutputStream outputStream) throws IOException, PickerException {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e11) {
                throw new PickerException(e11);
            }
        }
    }

    /* renamed from: d */
    public static boolean m154502d(Bitmap bitmap) {
        if (bitmap != null) {
            return true;
        }
        Log.w(f138585a, "Bitmap is null. No good.");
        return false;
    }

    /* renamed from: e */
    public static byte[] m154503e(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (-1 == i11) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: f */
    public static void m154504f(String str, Bitmap bitmap) throws PickerException {
        if (bitmap != null) {
            return;
        }
        throw new PickerException("Could not read bitmap from this path = " + str);
    }

    /* renamed from: g */
    public static void m154505g(Uri uri, Cursor cursor) throws PickerException {
        if (cursor != null) {
            return;
        }
        throw new PickerException("Didnt not get cursor in return for = " + uri);
    }

    /* renamed from: h */
    public static void m154506h(String str, ParcelFileDescriptor parcelFileDescriptor) throws PickerException {
        if (parcelFileDescriptor != null) {
            return;
        }
        throw new PickerException("Could not read file descriptor from file at path = " + str);
    }

    /* renamed from: i */
    public static void m154507i(String str, InputStream inputStream) throws PickerException {
        if (inputStream != null) {
            return;
        }
        throw new PickerException("Could not open stream to read path = " + str);
    }

    /* renamed from: b */
    public static void m154500b(Closeable closeable) throws IOException {
        try {
            m154499a(closeable);
        } catch (PickerException e11) {
            Log.e(f138585a, e11.getMessage(), e11);
        }
    }
}
