package p917rc;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39499b {

    /* renamed from: a */
    public static final String[] f143298a = {ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_DATETIME, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_FLASH, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_GPS_ALTITUDE, ExifInterface.TAG_GPS_ALTITUDE_REF, ExifInterface.TAG_GPS_DATESTAMP, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_PROCESSING_METHOD, ExifInterface.TAG_GPS_TIMESTAMP, ExifInterface.TAG_IMAGE_LENGTH, ExifInterface.TAG_IMAGE_WIDTH, ExifInterface.TAG_ISO_SPEED_RATINGS, ExifInterface.TAG_MAKE, "Model", ExifInterface.TAG_WHITE_BALANCE};

    /* renamed from: c */
    public static int m160307c(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return m160306b(new android.media.ExifInterface(str));
        } catch (IOException unused) {
            return 0;
        }
    }

    /* renamed from: e */
    public static boolean m160309e(String str, Bundle bundle) {
        try {
            android.media.ExifInterface exifInterface = new android.media.ExifInterface(str);
            for (String str2 : f143298a) {
                bundle.putString(str2, exifInterface.getAttribute(str2));
            }
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m160310f(String str, Bundle bundle) throws IOException {
        try {
            android.media.ExifInterface exifInterface = new android.media.ExifInterface(str);
            for (String str2 : f143298a) {
                if (bundle.containsKey(str2)) {
                    exifInterface.setAttribute(str2, bundle.getString(str2));
                }
            }
            try {
                exifInterface.saveAttributes();
                return true;
            } catch (IOException e11) {
                e11.printStackTrace();
                return false;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static int m160305a(Context context, Uri uri) throws RemoteException {
        String scheme = uri.getScheme();
        if (scheme == null || "file".equals(scheme)) {
            return m160307c(uri.getPath());
        }
        if (scheme.equals("content")) {
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(uri);
                if (contentProviderClientAcquireContentProviderClient != null) {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireContentProviderClient.query(uri, new String[]{"orientation", "_data"}, null, null, null);
                        if (cursorQuery == null) {
                            return 0;
                        }
                        int columnIndex = cursorQuery.getColumnIndex("orientation");
                        int columnIndex2 = cursorQuery.getColumnIndex("_data");
                        try {
                            if (cursorQuery.getCount() > 0) {
                                cursorQuery.moveToFirst();
                                int iM160307c = columnIndex > -1 ? cursorQuery.getInt(columnIndex) : 0;
                                if (columnIndex2 > -1) {
                                    iM160307c |= m160307c(cursorQuery.getString(columnIndex2));
                                }
                                cursorQuery.close();
                                return iM160307c;
                            }
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            cursorQuery.close();
                            throw th2;
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            } catch (SecurityException unused) {
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static int m160306b(android.media.ExifInterface exifInterface) {
        int attributeInt;
        if (exifInterface == null || (attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, -1)) == -1) {
            return 0;
        }
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt != 6) {
            return attributeInt != 8 ? 0 : 270;
        }
        return 90;
    }

    /* renamed from: d */
    public static String m160308d(int i11) {
        if (i11 == 0) {
            return String.valueOf(1);
        }
        if (i11 == 90) {
            return String.valueOf(6);
        }
        if (i11 == 180) {
            return String.valueOf(3);
        }
        if (i11 == 270) {
            return String.valueOf(8);
        }
        throw new AssertionError("invalid: " + i11);
    }
}
