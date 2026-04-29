package androidx.camera.core.internal.utils;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.Logger;
import androidx.core.util.Preconditions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class VideoUtil {
    private static final String TAG = "VideoUtil";

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[SYNTHETIC] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getAbsolutePathFromUri(@NonNull ContentResolver contentResolver, @NonNull Uri uri) throws Throwable {
        Throwable th2;
        Uri uri2;
        RuntimeException runtimeException;
        Cursor cursor;
        Cursor cursorQuery = null;
        try {
            try {
                uri2 = uri;
                try {
                    cursorQuery = contentResolver.query(uri2, new String[]{"_data"}, null, null, null);
                    cursor = (Cursor) Preconditions.checkNotNull(cursorQuery);
                } catch (RuntimeException e11) {
                    e = e11;
                    runtimeException = e;
                    try {
                        Logger.m1212e(TAG, String.format("Failed in getting absolute path for Uri %s with Exception %s", uri2.toString(), runtimeException.toString()));
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return "";
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (cursorQuery != null) {
                            throw th2;
                        }
                        cursorQuery.close();
                        throw th2;
                    }
                }
            } catch (RuntimeException e12) {
                e = e12;
                uri2 = uri;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
        try {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_data");
            cursor.moveToFirst();
            String string = cursor.getString(columnIndexOrThrow);
            cursor.close();
            return string;
        } catch (RuntimeException e13) {
            runtimeException = e13;
            cursorQuery = cursor;
            Logger.m1212e(TAG, String.format("Failed in getting absolute path for Uri %s with Exception %s", uri2.toString(), runtimeException.toString()));
            if (cursorQuery != null) {
            }
            return "";
        } catch (Throwable th5) {
            th2 = th5;
            cursorQuery = cursor;
            if (cursorQuery != null) {
            }
        }
    }

    private VideoUtil() {
    }
}
