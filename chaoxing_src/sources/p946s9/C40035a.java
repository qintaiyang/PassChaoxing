package p946s9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: s9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40035a {

    /* renamed from: a */
    public static final int f145952a = 12192768;

    /* renamed from: a */
    public static int m162729a(int size, int maxSize) {
        int i11 = 1;
        while (maxSize / i11 > size) {
            i11 *= 2;
        }
        return i11;
    }

    /* renamed from: d */
    public static Bitmap m162732d(Context context, Uri uri, BitmapFactory.Options options) throws IOException {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream, null, options);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return bitmapDecodeStream;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static int m162733e(@NonNull Context context, @NonNull Uri uri) throws IOException {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                Objects.requireNonNull(inputStreamOpenInputStream);
                int attributeInt = new ExifInterface(inputStreamOpenInputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
                if (attributeInt == 3) {
                    inputStreamOpenInputStream.close();
                    return 180;
                }
                if (attributeInt == 6) {
                    inputStreamOpenInputStream.close();
                    return 90;
                }
                if (attributeInt != 8) {
                    inputStreamOpenInputStream.close();
                    return 0;
                }
                inputStreamOpenInputStream.close();
                return 270;
            } finally {
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    public static void m162730b(@NonNull Context context, @NonNull Uri uri, int maxSize, Bitmap.CompressFormat format, int quality, @NonNull OutputStream stream) throws IOException {
        Bitmap bitmapM162732d;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapM162732d2 = m162732d(context, uri, options);
        if (bitmapM162732d2 == null) {
            return;
        }
        int width = bitmapM162732d2.getWidth() * bitmapM162732d2.getHeight();
        if (maxSize == 0 || width > maxSize) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = m162729a(width, maxSize);
            bitmapM162732d = m162732d(context, uri, options2);
        } else {
            bitmapM162732d = m162732d(context, uri, null);
        }
        Objects.requireNonNull(bitmapM162732d);
        bitmapM162732d.compress(format, quality, stream);
        bitmapM162732d.recycle();
    }

    /* renamed from: c */
    public static void m162731c(@NonNull Context context, @NonNull Uri uri, @NonNull OutputStream stream) throws IOException {
        m162730b(context, uri, f145952a, Bitmap.CompressFormat.JPEG, 80, stream);
    }

    /* renamed from: f */
    public static Size m162734f(@NonNull Context context, @NonNull Uri uri) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapM162732d = m162732d(context, uri, options);
        if (bitmapM162732d != null) {
            return new Size(bitmapM162732d.getWidth(), bitmapM162732d.getHeight());
        }
        return null;
    }
}
