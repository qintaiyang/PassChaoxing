package com.chaoxing.reader.util;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23901z {
    /* renamed from: c */
    public static String m97280c(Context context, Uri uri) {
        if (context != null && uri != null) {
            if (m97285h(uri)) {
                return uri.getPath();
            }
            if (m97282e(context, uri)) {
                String documentId = DocumentsContract.getDocumentId(uri);
                String authority = uri.getAuthority();
                if (m97287j(authority)) {
                    String[] strArrSplit = documentId.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit.length == 2) {
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        if (!"image".equals(str)) {
                            if ("video".equals(str)) {
                                uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                            } else if ("audio".equals(str)) {
                                uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                            }
                        }
                        return m97278a(context.getContentResolver(), uri2, "_id = " + str2);
                    }
                } else {
                    if (m97283f(authority)) {
                        return m97278a(context.getContentResolver(), ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null);
                    }
                    if (m97284g(authority)) {
                        String[] strArrSplit2 = documentId.split(Constants.COLON_SEPARATOR);
                        if (strArrSplit2.length == 2) {
                            String str3 = strArrSplit2[0];
                            String str4 = strArrSplit2[1];
                            if ("primary".equalsIgnoreCase(str3)) {
                                return Environment.getExternalStorageDirectory() + "/" + str4;
                            }
                        }
                    }
                }
            } else if (m97281d(uri)) {
                return m97286i(uri.getAuthority()) ? uri.getLastPathSegment() : m97278a(context.getContentResolver(), uri, null);
            }
        }
        return null;
    }

    /* renamed from: d */
    public static boolean m97281d(Uri uri) {
        if (uri == null) {
            return false;
        }
        return "content".equalsIgnoreCase(uri.getScheme());
    }

    /* renamed from: e */
    public static boolean m97282e(Context context, Uri uri) {
        if (context == null || uri == null) {
            return false;
        }
        return DocumentsContract.isDocumentUri(context, uri);
    }

    /* renamed from: f */
    public static boolean m97283f(String uriAuthority) {
        if (uriAuthority == null || uriAuthority.trim().length() == 0) {
            return false;
        }
        return "com.android.providers.downloads.documents".equals(uriAuthority);
    }

    /* renamed from: g */
    public static boolean m97284g(String uriAuthority) {
        if (uriAuthority == null || uriAuthority.trim().length() == 0) {
            return false;
        }
        return "com.android.externalstorage.documents".equals(uriAuthority);
    }

    /* renamed from: h */
    public static boolean m97285h(Uri uri) {
        if (uri == null) {
            return false;
        }
        return "file".equalsIgnoreCase(uri.getScheme());
    }

    /* renamed from: i */
    public static boolean m97286i(String uriAuthority) {
        return "com.google.android.apps.photos.content".equals(uriAuthority);
    }

    /* renamed from: j */
    public static boolean m97287j(String uriAuthority) {
        if (uriAuthority == null || uriAuthority.trim().length() == 0) {
            return false;
        }
        return "com.android.providers.media.documents".equals(uriAuthority);
    }

    /* renamed from: a */
    public static String m97278a(ContentResolver contentResolver, Uri uri, String whereClause) {
        String string;
        int columnIndex;
        if (m97285h(uri)) {
            string = uri.getPath();
        } else {
            if (uri != MediaStore.Images.Media.EXTERNAL_CONTENT_URI && uri != MediaStore.Audio.Media.EXTERNAL_CONTENT_URI) {
                Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            }
            string = null;
        }
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_data"}, whereClause, null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_data")) >= 0) {
                string = cursorQuery.getString(columnIndex);
            }
            cursorQuery.close();
        }
        return string;
    }

    /* renamed from: b */
    public static String m97279b(Context context, Uri uri) {
        return m97280c(context, uri);
    }
}
