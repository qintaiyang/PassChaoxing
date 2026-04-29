package com.hyphenate.util;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.provider.C1286c;
import com.taobao.accs.common.Constants;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
abstract class DocumentFile {
    static final String TAG = "DocumentFile";
    private final DocumentFile mParent;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DocumentsContractApi19 {
        private static final int FLAG_VIRTUAL_DOCUMENT = 512;
        private static final String TAG = "DocumentFile";

        public static boolean canRead(Context context, Uri uri) {
            return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(getRawType(context, uri));
        }

        public static boolean canWrite(Context context, Uri uri) {
            if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
                return false;
            }
            String rawType = getRawType(context, uri);
            int iQueryForInt = queryForInt(context, uri, Constants.KEY_FLAGS, 0);
            if (TextUtils.isEmpty(rawType)) {
                return false;
            }
            if ((iQueryForInt & 4) != 0) {
                return true;
            }
            if (!"vnd.android.document/directory".equals(rawType) || (iQueryForInt & 8) == 0) {
                return (TextUtils.isEmpty(rawType) || (iQueryForInt & 2) == 0) ? false : true;
            }
            return true;
        }

        private static int queryForInt(Context context, Uri uri, String str, int i11) {
            return (int) queryForLong(context, uri, str, i11);
        }

        private static void closeQuietly(AutoCloseable autoCloseable) {
            if (autoCloseable != null) {
                try {
                    C1286c.m1759a(autoCloseable);
                } catch (RuntimeException e11) {
                    throw e11;
                } catch (Exception unused) {
                }
            }
        }

        public static long getFlags(Context context, Uri uri) {
            return queryForLong(context, uri, Constants.KEY_FLAGS, 0L);
        }

        public static String getName(Context context, Uri uri) {
            return queryForString(context, uri, "_display_name", null);
        }

        private static String getRawType(Context context, Uri uri) {
            return queryForString(context, uri, "mime_type", null);
        }

        public static long lastModified(Context context, Uri uri) {
            return queryForLong(context, uri, "last_modified", 0L);
        }

        public static long length(Context context, Uri uri) {
            return queryForLong(context, uri, "_size", 0L);
        }

        private DocumentsContractApi19() {
        }

        public static boolean exists(Context context, Uri uri) {
            ContentResolver contentResolver = context.getContentResolver();
            boolean z11 = false;
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = contentResolver.query(uri, new String[]{"document_id"}, null, null, null);
                    if (cursorQuery.getCount() > 0) {
                        z11 = true;
                    }
                    closeQuietly(cursorQuery);
                    return z11;
                } catch (Exception e11) {
                    Log.w(TAG, "Failed query: " + e11);
                    closeQuietly(cursorQuery);
                    return false;
                }
            } catch (Throwable th2) {
                closeQuietly(cursorQuery);
                throw th2;
            }
        }

        public static String getType(Context context, Uri uri) {
            String rawType = getRawType(context, uri);
            if ("vnd.android.document/directory".equals(rawType)) {
                return null;
            }
            return rawType;
        }

        public static boolean isDirectory(Context context, Uri uri) {
            return "vnd.android.document/directory".equals(getRawType(context, uri));
        }

        public static boolean isFile(Context context, Uri uri) {
            String rawType = getRawType(context, uri);
            if (!"vnd.android.document/directory".equals(rawType) && !TextUtils.isEmpty(rawType)) {
                return true;
            }
            return false;
        }

        public static boolean isVirtual(Context context, Uri uri) {
            if (!DocumentsContract.isDocumentUri(context, uri) || (getFlags(context, uri) & 512) == 0) {
                return false;
            }
            return true;
        }

        private static long queryForLong(Context context, Uri uri, String str, long j11) {
            ContentResolver contentResolver = context.getContentResolver();
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        long j12 = cursorQuery.getLong(0);
                        closeQuietly(cursorQuery);
                        return j12;
                    }
                    closeQuietly(cursorQuery);
                    return j11;
                } catch (Exception e11) {
                    Log.w(TAG, "Failed query: " + e11);
                    closeQuietly(cursorQuery);
                    return j11;
                }
            } catch (Throwable th2) {
                closeQuietly(cursorQuery);
                throw th2;
            }
        }

        private static String queryForString(Context context, Uri uri, String str, String str2) {
            ContentResolver contentResolver = context.getContentResolver();
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        String string = cursorQuery.getString(0);
                        closeQuietly(cursorQuery);
                        return string;
                    }
                    closeQuietly(cursorQuery);
                    return str2;
                } catch (Exception e11) {
                    Log.w(TAG, "Failed query: " + e11);
                    closeQuietly(cursorQuery);
                    return str2;
                }
            } catch (Throwable th2) {
                closeQuietly(cursorQuery);
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RawDocumentFile extends DocumentFile {
        private File mFile;

        @Override // com.hyphenate.util.DocumentFile
        public boolean isVirtual() {
            return false;
        }

        private static String getTypeForName(String str) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf < 0) {
                return "application/octet-stream";
            }
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(iLastIndexOf + 1).toLowerCase());
            return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean canRead() {
            return this.mFile.canRead();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean canWrite() {
            return this.mFile.canWrite();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean delete() {
            deleteContents(this.mFile);
            return this.mFile.delete();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean exists() {
            return this.mFile.exists();
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getName() {
            return this.mFile.getName();
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getType() {
            if (this.mFile.isDirectory()) {
                return null;
            }
            return getTypeForName(this.mFile.getName());
        }

        @Override // com.hyphenate.util.DocumentFile
        public Uri getUri() {
            return Uri.fromFile(this.mFile);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isDirectory() {
            return this.mFile.isDirectory();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isFile() {
            return this.mFile.isFile();
        }

        @Override // com.hyphenate.util.DocumentFile
        public long lastModified() {
            return this.mFile.lastModified();
        }

        @Override // com.hyphenate.util.DocumentFile
        public long length() {
            return this.mFile.length();
        }

        public RawDocumentFile(DocumentFile documentFile, File file) {
            super(documentFile);
            this.mFile = file;
        }

        private static boolean deleteContents(File file) {
            File[] fileArrListFiles = file.listFiles();
            boolean zDeleteContents = true;
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        zDeleteContents &= deleteContents(file2);
                    }
                    if (!file2.delete()) {
                        Log.w(DocumentFile.TAG, "Failed to delete " + file2);
                        zDeleteContents = false;
                    }
                }
            }
            return zDeleteContents;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SingleDocumentFile extends DocumentFile {
        private Context mContext;
        private Uri mUri;

        @Override // com.hyphenate.util.DocumentFile
        public boolean canRead() {
            return DocumentsContractApi19.canRead(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean canWrite() {
            return DocumentsContractApi19.canWrite(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean delete() {
            try {
                return DocumentsContract.deleteDocument(this.mContext.getContentResolver(), this.mUri);
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean exists() {
            return DocumentsContractApi19.exists(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getName() {
            return DocumentsContractApi19.getName(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getType() {
            return DocumentsContractApi19.getType(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public Uri getUri() {
            return this.mUri;
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isDirectory() {
            return DocumentsContractApi19.isDirectory(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isFile() {
            return DocumentsContractApi19.isFile(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isVirtual() {
            return DocumentsContractApi19.isVirtual(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public long lastModified() {
            return DocumentsContractApi19.lastModified(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public long length() {
            return DocumentsContractApi19.length(this.mContext, this.mUri);
        }

        public SingleDocumentFile(DocumentFile documentFile, Context context, Uri uri) {
            super(documentFile);
            this.mContext = context;
            this.mUri = uri;
        }
    }

    public static DocumentFile fromFile(File file) {
        if (file == null) {
            return null;
        }
        return new RawDocumentFile(null, file);
    }

    public abstract boolean canRead();

    public abstract boolean canWrite();

    public abstract boolean delete();

    public abstract boolean exists();

    public abstract String getName();

    public abstract String getType();

    public abstract Uri getUri();

    public abstract boolean isDirectory();

    public abstract boolean isFile();

    public abstract boolean isVirtual();

    public abstract long lastModified();

    public abstract long length();

    public static DocumentFile fromSingleUri(Context context, Uri uri) {
        return new SingleDocumentFile(null, context, uri);
    }

    public DocumentFile getParentFile() {
        return this.mParent;
    }

    public DocumentFile(DocumentFile documentFile) {
        this.mParent = documentFile;
    }

    public static boolean isDocumentUri(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }
}
