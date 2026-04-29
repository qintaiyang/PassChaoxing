package ac;

import android.content.Context;
import android.net.Uri;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.gallery.C7441R;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import ie.C33960f;
import java.io.File;
import java.io.InputStream;
import java.util.Formatter;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ac.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0121a {
    /* renamed from: a */
    public static String m609a(long j11) {
        float f11 = j11;
        if (f11 < 1024.0f) {
            return j11 + NBSSpanMetricUnit.Byte;
        }
        if (j11 < 1048576) {
            return String.format("%.1f", Float.valueOf(f11 / 1024.0f)) + "K";
        }
        if (j11 < 1073741824) {
            return String.format("%.1f", Float.valueOf(f11 / 1048576.0f)) + "M";
        }
        return String.format("%.1f", Double.valueOf(j11 / 1.073741824E9d)) + "G";
    }

    /* renamed from: b */
    public static String m610b(Context context, int i11) {
        return i11 == 0 ? context.getResources().getString(C7441R.string.cx_gallery_tag_album_image) : i11 == 1 ? context.getResources().getString(C7441R.string.cx_gallery_tag_album_video) : context.getResources().getString(C7441R.string.cx_gallery_tag_album_all);
    }

    /* renamed from: f */
    public static String m614f(long j11) {
        if (j11 <= 0 || j11 >= 86400000) {
            return "00:00";
        }
        long j12 = j11 / 1000;
        long j13 = j12 % 60;
        long j14 = (j12 / 60) % 60;
        long j15 = j12 / 3600;
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        return (j15 > 0 ? formatter.format("%d:%02d:%02d", Long.valueOf(j15), Long.valueOf(j14), Long.valueOf(j13)) : formatter.format("%02d:%02d", Long.valueOf(j14), Long.valueOf(j13))).toString();
    }

    /* renamed from: c */
    public static boolean m611c(Uri uri) {
        String path = uri.getPath();
        if (C33960f.m137137m(path)) {
            return new File(path).exists();
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m612d(Context context, Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m613e(Context context, Uri uri) {
        if (UriFile.isFileUri(uri)) {
            return m611c(uri);
        }
        if (UriFile.isMediaUri(uri)) {
            return m612d(context, uri);
        }
        return false;
    }
}
