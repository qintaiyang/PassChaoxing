package p917rc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.RemoteException;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import tc.C40270a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39498a {
    /* renamed from: h */
    public static InputStream m160303h(Context context, Uri uri) {
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (scheme == null || "file".equals(scheme)) {
            return m160302g(uri.getPath());
        }
        if ("content".equals(scheme)) {
            return m160301f(context, uri);
        }
        if ("http".equals(scheme) || "https".equals(scheme)) {
            return m160304i(uri);
        }
        return null;
    }

    /* renamed from: i */
    public static InputStream m160304i(Uri uri) throws IOException {
        try {
            URL url = new URL(uri.toString());
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpURLConnection.setInstanceFollowRedirects(false);
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 301 || responseCode == 302 || responseCode == 303) {
                        return m160304i(Uri.parse(httpURLConnection.getHeaderField("Location")));
                    }
                    try {
                        return (InputStream) url.getContent();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return null;
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                    return null;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
                return null;
            }
        } catch (MalformedURLException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static int m160296a(int i11, int i12, int i13, int i14, int i15) {
        double d11;
        double d12;
        if (i15 == 0 || i15 == 180) {
            d11 = i11;
            d12 = i12;
        } else {
            d11 = i12;
            d12 = i11;
        }
        return (int) Math.ceil(Math.max(d11 / i13, d12 / i14));
    }

    /* renamed from: c */
    public static Bitmap m160298c(Context context, Uri uri, BitmapFactory.Options options, int i11, int i12, int i13, int i14) {
        InputStream inputStreamM160303h;
        Bitmap bitmapDecodeStream = null;
        if (i14 > 20 || (inputStreamM160303h = m160303h(context, uri)) == null) {
            return null;
        }
        try {
            bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStreamM160303h, null, options);
            C39501d.m160313c(inputStreamM160303h);
            if (bitmapDecodeStream == null || i11 <= 0 || i12 <= 0) {
                return bitmapDecodeStream;
            }
            Bitmap bitmapM163504t = C40270a.m163504t(bitmapDecodeStream, i11, i12, i13);
            if (bitmapDecodeStream == bitmapM163504t) {
                return bitmapM163504t;
            }
            bitmapDecodeStream.recycle();
            return bitmapM163504t;
        } catch (OutOfMemoryError unused) {
            C39501d.m160313c(inputStreamM160303h);
            if (bitmapDecodeStream != null) {
                bitmapDecodeStream.recycle();
            }
            options.inSampleSize++;
            return m160298c(context, uri, options, i11, i12, i13, i14 + 1);
        }
    }

    /* renamed from: d */
    public static boolean m160299d(InputStream inputStream, int[] iArr) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeStream(inputStream, null, options);
        int i12 = options.outHeight;
        if (i12 <= 0 || (i11 = options.outWidth) <= 0) {
            return false;
        }
        iArr[0] = i11;
        iArr[1] = i12;
        return true;
    }

    /* renamed from: e */
    public static BitmapFactory.Options m160300e() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inDither = false;
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inTempStorage = new byte[16384];
        return options;
    }

    /* renamed from: g */
    public static InputStream m160302g(String str) {
        try {
            return new FileInputStream(str);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static Bitmap m160297b(Context context, Uri uri, int i11, int i12) throws RemoteException {
        InputStream inputStreamM160303h = m160303h(context, uri);
        if (inputStreamM160303h == null) {
            return null;
        }
        int iM160305a = C39499b.m160305a(context, uri);
        int[] iArr = new int[2];
        boolean zM160299d = m160299d(inputStreamM160303h, iArr);
        C39501d.m160313c(inputStreamM160303h);
        if (!zM160299d) {
            return null;
        }
        int iM160296a = 1;
        if (i11 >= 0 && i12 >= 0) {
            iM160296a = m160296a(iArr[0], iArr[1], (int) (i11 * 1.2d), (int) (i12 * 1.2d), iM160305a);
        }
        BitmapFactory.Options optionsM160300e = m160300e();
        optionsM160300e.inSampleSize = iM160296a;
        return m160298c(context, uri, optionsM160300e, i11, i12, iM160305a, 0);
    }

    /* renamed from: f */
    public static InputStream m160301f(Context context, Uri uri) {
        try {
            return context.getContentResolver().openInputStream(uri);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
