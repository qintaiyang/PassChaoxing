package com.hyphenate.util;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.record.C23912c;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UriUtils {
    private static final String TAG = "UriUtils";

    private static DocumentFile getDocumentFile(Context context, Uri uri) {
        if (uri == null) {
            EMLog.m113211e(TAG, "uri is null");
            return null;
        }
        DocumentFile documentFileFromSingleUri = DocumentFile.fromSingleUri(context, uri);
        if (documentFileFromSingleUri != null) {
            return documentFileFromSingleUri;
        }
        EMLog.m113211e(TAG, "DocumentFile is null");
        return null;
    }

    @Deprecated
    public static String getFileMimeType(Context context, Uri uri) throws Throwable {
        if (uri == null) {
            return null;
        }
        if (!VersionUtils.isTargetQ(context)) {
            String filePath = getFilePath(context, uri);
            if (TextUtils.isEmpty(filePath)) {
                return null;
            }
            return FileUtils.getMIMEType(new File(filePath));
        }
        if (uriStartWithFile(uri)) {
            return FileUtils.getMIMEType(new File(uri.getPath()));
        }
        if (uriStartWithContent(uri)) {
            DocumentFile documentFile = getDocumentFile(context, uri);
            if (documentFile == null) {
                return null;
            }
            return documentFile.getType();
        }
        if (uri.toString().startsWith("/") && new File(uri.toString()).exists()) {
            return FileUtils.getMIMEType(new File(uri.toString()));
        }
        return null;
    }

    public static String getFilePath(Context context, String str) {
        return TextUtils.isEmpty(str) ? str : getFilePath(context, Uri.parse(str));
    }

    public static String getMimeType(Context context, Uri uri) throws Throwable {
        String type = context.getContentResolver().getType(uri);
        if (TextUtils.isEmpty(type)) {
            String filePath = getFilePath(context, uri);
            if (!TextUtils.isEmpty(filePath)) {
                type = getMimeType(new File(filePath));
            }
        }
        EMLog.m113210d(TAG, "getMimeType mimeType: " + type);
        return type;
    }

    public static boolean isFileExistByUri(Context context, Uri uri) throws Throwable {
        if (uri == null) {
            return false;
        }
        if (DocumentFile.isDocumentUri(context, uri)) {
            return DocumentFile.fromSingleUri(context, uri).exists();
        }
        String filePath = getFilePath(context, uri);
        if (!TextUtils.isEmpty(filePath)) {
            return new File(filePath).exists();
        }
        if (!uriStartWithFile(uri)) {
            if (!uriStartWithContent(uri)) {
                return uri.toString().startsWith("/") && new File(uri.toString()).exists();
            }
            DocumentFile documentFileFromSingleUri = DocumentFile.fromSingleUri(context, uri);
            return documentFileFromSingleUri != null && documentFileFromSingleUri.exists();
        }
        String path = uri.getPath();
        boolean zExists = new File(path).exists();
        long length = new File(path).length();
        EMLog.m113210d(TAG, "file uri exist = " + zExists + " file length = " + length);
        return zExists;
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Throwable th2;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r8.name.equalsIgnoreCase(r3) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        r4 = androidx.core.content.FileProvider.class.getDeclaredMethod("getPathStrategy", android.content.Context.class, java.lang.String.class);
        r4.setAccessible(true);
        r4 = r4.invoke(null, r11, r12.getAuthority());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        if (r4 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        r5 = java.lang.Class.forName(androidx.core.content.FileProvider.class.getName() + "$PathStrategy").getDeclaredMethod("getFileForUri", android.net.Uri.class);
        r5.setAccessible(true);
        r4 = r5.invoke(r4, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009c, code lost:
    
        if ((r4 instanceof java.io.File) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a4, code lost:
    
        return ((java.io.File) r4).getAbsolutePath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a7, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a9, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ad, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b9, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0017, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0017, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0017, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0017, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getFPUriToPath(Context context, Uri uri) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(8);
            if (installedPackages != null) {
                String name = FileProvider.class.getName();
                Iterator<PackageInfo> it = installedPackages.iterator();
                while (it.hasNext()) {
                    ProviderInfo[] providerInfoArr = it.next().providers;
                    if (providerInfoArr != null) {
                        int length = providerInfoArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 < length) {
                                ProviderInfo providerInfo = providerInfoArr[i11];
                                if (uri.getAuthority().equals(providerInfo.authority)) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    public static String getFileNameByUri(Context context, Uri uri) throws Throwable {
        String name;
        if (context == null || uri == null) {
            return "";
        }
        if (context.getContentResolver().getType(uri) == null) {
            String filePath = getFilePath(context, uri);
            name = TextUtils.isEmpty(filePath) ? getName(uri.toString()) : new File(filePath).getName();
        } else {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(columnIndex);
                cursorQuery.close();
                name = string;
            } else {
                name = null;
            }
        }
        EMLog.m113210d(TAG, "getFileNameByUri filename: " + name);
        return name;
    }

    private static String getName(String str) {
        if (str == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public static String getUriString(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getVideoOrAudioDuration(Context context, Uri uri) throws Throwable {
        long jIntValue;
        Throwable th2;
        MediaMetadataRetriever mediaMetadataRetriever;
        SecurityException securityException;
        IllegalArgumentException illegalArgumentException;
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"duration"}, null, null, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            jIntValue = 0;
        } else {
            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("duration"));
            cursorQuery.close();
            jIntValue = j11;
        }
        if (jIntValue <= 0) {
            MediaMetadataRetriever mediaMetadataRetriever2 = null;
            try {
                try {
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } catch (IllegalArgumentException e12) {
                    illegalArgumentException = e12;
                } catch (SecurityException e13) {
                    securityException = e13;
                }
            } catch (Throwable th3) {
                th2 = th3;
                mediaMetadataRetriever = mediaMetadataRetriever2;
            }
            try {
                mediaMetadataRetriever.setDataSource(context, uri);
                jIntValue = Integer.valueOf(mediaMetadataRetriever.extractMetadata(9)).intValue();
                mediaMetadataRetriever.release();
            } catch (IllegalArgumentException e14) {
                illegalArgumentException = e14;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                illegalArgumentException.printStackTrace();
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                if (jIntValue > 0) {
                }
                EMLog.m113210d(TAG, "duration:" + j);
                return (int) j;
            } catch (SecurityException e15) {
                securityException = e15;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                securityException.printStackTrace();
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                if (jIntValue > 0) {
                }
                EMLog.m113210d(TAG, "duration:" + j);
                return (int) j;
            } catch (Throwable th4) {
                th2 = th4;
                if (mediaMetadataRetriever == null) {
                    throw th2;
                }
                try {
                    mediaMetadataRetriever.release();
                    throw th2;
                } catch (Exception e16) {
                    e16.printStackTrace();
                    throw th2;
                }
            }
        }
        long j12 = jIntValue > 0 ? jIntValue : 0L;
        EMLog.m113210d(TAG, "duration:" + j12);
        return (int) j12;
    }

    public static boolean isFileProvider(Context context, Uri uri) {
        return (context.getApplicationInfo().packageName + ".fileProvider").equalsIgnoreCase(uri.getAuthority());
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4 A[Catch: IOException -> 0x00a0, TRY_LEAVE, TryCatch #8 {IOException -> 0x00a0, blocks: (B:51:0x009c, B:55:0x00a4), top: B:65:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String copyFileProviderUri(Context context, Uri uri) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        IOException e11;
        InputStream inputStreamOpenInputStream;
        String fileNameByUri = getFileNameByUri(context, uri);
        if (TextUtils.isEmpty(fileNameByUri)) {
            return "";
        }
        String str = PathUtil.getInstance().getFilePath() + File.separator + fileNameByUri;
        if (new File(str).exists()) {
            return str;
        }
        InputStream inputStream = null;
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (IOException e12) {
                e11 = e12;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th2 = th3;
                fileOutputStream = null;
                inputStream = inputStreamOpenInputStream;
                inputStreamOpenInputStream = inputStream;
                if (inputStreamOpenInputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th2;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i11 = inputStreamOpenInputStream.read(bArr);
                    if (i11 != -1) {
                        fileOutputStream.write(bArr, 0, i11);
                    } else {
                        try {
                            break;
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                }
                inputStreamOpenInputStream.close();
                fileOutputStream.close();
            } catch (IOException e14) {
                e11 = e14;
                try {
                    e11.printStackTrace();
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (new File(str).exists()) {
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    inputStream = inputStreamOpenInputStream;
                    inputStreamOpenInputStream = inputStream;
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e16) {
                            e16.printStackTrace();
                            throw th2;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th2;
                }
            } catch (Throwable th5) {
                th2 = th5;
                if (inputStreamOpenInputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th2;
            }
        } catch (IOException e17) {
            fileOutputStream = null;
            e11 = e17;
            inputStreamOpenInputStream = null;
        } catch (Throwable th6) {
            th2 = th6;
            fileOutputStream = null;
            inputStreamOpenInputStream = inputStream;
            if (inputStreamOpenInputStream != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th2;
        }
        if (new File(str).exists()) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long getFileLength(Context context, Uri uri) throws Throwable {
        long length;
        if (DocumentFile.isDocumentUri(context, uri)) {
            return DocumentFile.fromSingleUri(context, uri).length();
        }
        if (context.getContentResolver().getType(uri) == null) {
            String filePath = getFilePath(context, uri);
            if (!TextUtils.isEmpty(filePath)) {
                length = new File(filePath).length();
            } else {
                length = 0;
            }
        } else {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                int columnIndex = cursorQuery.getColumnIndex("_size");
                cursorQuery.moveToFirst();
                long j11 = cursorQuery.getLong(columnIndex);
                cursorQuery.close();
                length = j11;
            }
        }
        EMLog.m113210d(TAG, "getFileLength fileSize: " + length);
        return length;
    }

    public static String getFilePath(Context context, Uri uri) throws Throwable {
        String dataColumn;
        String dataColumn2;
        String dataColumn3;
        String dataColumn4;
        if (uri == null) {
            return "";
        }
        if (!VersionUtils.isTargetQ(context)) {
            int i11 = Build.VERSION.SDK_INT;
            Uri uri2 = null;
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if (isExternalStorageDocument(uri)) {
                    String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                    if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                        return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                    }
                } else {
                    if (isDownloadsDocument(uri)) {
                        String documentId = DocumentsContract.getDocumentId(uri);
                        if (documentId.startsWith("raw:")) {
                            return documentId.replaceFirst("raw:", "");
                        }
                        String[] strArr = {"content://downloads/public_downloads", "content://downloads/my_downloads", "content://downloads/all_downloads"};
                        if (i11 >= 26) {
                            try {
                                dataColumn3 = getDataColumn(context, uri, null, null);
                            } catch (Exception unused) {
                            }
                            return !TextUtils.isEmpty(dataColumn3) ? dataColumn3 : "";
                        }
                        for (int i12 = 0; i12 < 3; i12++) {
                            try {
                                dataColumn4 = getDataColumn(context, ContentUris.withAppendedId(Uri.parse(strArr[i12]), Long.valueOf(documentId).longValue()), null, null);
                            } catch (Exception unused2) {
                            }
                            if (!TextUtils.isEmpty(dataColumn4)) {
                                return dataColumn4;
                            }
                        }
                        return "";
                    }
                    if (isMediaDocument(uri)) {
                        String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                        String str = strArrSplit2[0];
                        if ("image".equals(str)) {
                            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        } else if ("video".equals(str)) {
                            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else if ("audio".equals(str)) {
                            uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        }
                        try {
                            dataColumn2 = getDataColumn(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                        } catch (Exception unused3) {
                        }
                        return !TextUtils.isEmpty(dataColumn2) ? dataColumn2 : "";
                    }
                }
            } else {
                if (isFileProvider(context, uri)) {
                    return getFPUriToPath(context, uri);
                }
                if (isOtherFileProvider(context, uri)) {
                    return copyFileProviderUri(context, uri);
                }
                if (uriStartWithContent(uri)) {
                    try {
                        dataColumn = getDataColumn(context, uri, null, null);
                    } catch (Exception unused4) {
                    }
                    return !TextUtils.isEmpty(dataColumn) ? dataColumn : "";
                }
            }
        }
        if (isFileProvider(context, uri)) {
            return getFPUriToPath(context, uri);
        }
        if (isOtherFileProvider(context, uri)) {
            return copyFileProviderUri(context, uri);
        }
        if (uriStartWithFile(uri)) {
            return uri.getPath();
        }
        return uri.toString().startsWith("/") ? uri.toString() : "";
    }

    @Deprecated
    public static String getFilenameByDocument(Context context, Uri uri) {
        DocumentFile documentFile = getDocumentFile(context, uri);
        if (documentFile == null) {
            return "";
        }
        return documentFile.getName();
    }

    @Deprecated
    public static Uri getLocalUriFromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("content")) {
            return Uri.parse(str);
        }
        if (str.startsWith("file") && str.length() > 7) {
            return Uri.fromFile(new File(Uri.parse(str).getPath()));
        }
        if (!str.startsWith("/")) {
            return null;
        }
        return Uri.fromFile(new File(str));
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isOtherFileProvider(Context context, Uri uri) {
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(scheme) && !TextUtils.isEmpty(authority)) {
            if (!(context.getApplicationInfo().packageName + ".fileProvider").equalsIgnoreCase(uri.getAuthority()) && "content".equalsIgnoreCase(uri.getScheme()) && authority.contains(".fileProvider".toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public static boolean uriStartWithContent(Uri uri) {
        return "content".equalsIgnoreCase(uri.getScheme());
    }

    public static boolean uriStartWithFile(Uri uri) {
        if ("file".equalsIgnoreCase(uri.getScheme()) && uri.toString().length() > 7) {
            return true;
        }
        return false;
    }

    public static String getMimeType(File file) {
        return FileUtils.getMIMEType(file);
    }

    public static String getMimeType(String str) {
        if (!str.endsWith(".3gp") && !str.endsWith(C23912c.f89897h)) {
            if (!str.endsWith(".jpe") && !str.endsWith(".jpeg") && !str.endsWith(C19747o.f72588d)) {
                if (str.endsWith(C23912c.f89897h)) {
                    return "audio/amr";
                }
                if (str.endsWith(".mp4")) {
                    return "video/mp4";
                }
                if (str.endsWith(".mp3")) {
                    return "audio/mpeg";
                }
                return "application/octet-stream";
            }
            return "image/jpeg";
        }
        return "audio/3gp";
    }
}
