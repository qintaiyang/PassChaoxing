package p382w4;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicommon.provider.columns.AudioColumns;
import com.chaoxing.aicommon.provider.columns.FileColumns;
import com.chaoxing.aicommon.provider.columns.ImageColumns;
import com.chaoxing.aicommon.provider.columns.MediaColumns;
import com.chaoxing.aicommon.provider.columns.VideoColumns;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p342s4.C7179a;
import p342s4.C7181c;
import p342s4.C7183e;
import p392x4.InterfaceC7754d;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: w4.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7687j {

    /* renamed from: a */
    public static final String f23613a = Environment.DIRECTORY_PICTURES;

    /* renamed from: b */
    public static final String f23614b = Environment.DIRECTORY_MOVIES;

    /* renamed from: c */
    public static String f23615c = "xuexitong";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: w4.j$a */
    public class a implements InterfaceC6612c<ArrayList<FileColumns>> {

        /* renamed from: a */
        public final /* synthetic */ Context f23616a;

        /* renamed from: b */
        public final /* synthetic */ String[] f23617b;

        /* renamed from: c */
        public final /* synthetic */ String f23618c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC7754d f23619d;

        public a(final Context val$appContext, final String[] val$projectionArr, final String val$orderBy, final InterfaceC7754d val$filter) {
            this.f23616a = val$appContext;
            this.f23617b = val$projectionArr;
            this.f23618c = val$orderBy;
            this.f23619d = val$filter;
        }

        /* renamed from: a */
        public ArrayList<FileColumns> m25172a() throws Throwable {
            String[] columnNames;
            boolean zMo25378a;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<FileColumns> arrayList = new ArrayList<>();
            ContentResolver contentResolver = this.f23616a.getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            String[] strArr = this.f23617b;
            String str = this.f23618c;
            if (str == null) {
                str = "date_modified DESC";
            }
            Cursor cursorQuery = contentResolver.query(contentUri, strArr, null, null, str);
            if (cursorQuery != null) {
                String[] strArr2 = this.f23617b;
                if (strArr2 != null) {
                    columnNames = (String[]) Arrays.copyOf(strArr2, strArr2.length);
                } else {
                    columnNames = cursorQuery.getColumnNames();
                }
                if (columnNames != null && columnNames.length != 0) {
                    while (cursorQuery.moveToNext()) {
                        FileColumns fileColumns = (FileColumns) C7687j.m25155j(cursorQuery, FileColumns.class, "external");
                        C7687j.m25157l(cursorQuery, columnNames, fileColumns);
                        InterfaceC7754d interfaceC7754d = this.f23619d;
                        if (interfaceC7754d != null) {
                            zMo25378a = interfaceC7754d.mo25378a(fileColumns);
                        } else {
                            zMo25378a = true;
                        }
                        if (zMo25378a) {
                            arrayList.add(fileColumns);
                        }
                    }
                }
                cursorQuery.close();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ ArrayList<FileColumns> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<FileColumns> arrayListM25172a = m25172a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM25172a;
        }
    }

    /* renamed from: o */
    public static void m25160o(Cursor cursor, String[] columnNames, MediaColumns columns) {
        for (String str : columnNames) {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex != -1) {
                str.getClass();
                switch (str) {
                    case "instance_id":
                        columns.setInstance_id(cursor.getString(columnIndex));
                        break;
                    case "duration":
                        columns.setDuration(cursor.getLong(columnIndex));
                        break;
                    case "orientation":
                        columns.setOrientation(cursor.getInt(columnIndex));
                        break;
                    case "bucket_display_name":
                        columns.setBucket_display_name(cursor.getString(columnIndex));
                        break;
                    case "owner_package_name":
                        columns.setOwner_package_name(cursor.getString(columnIndex));
                        break;
                    case "volume_name":
                        if (columns.getVolume_name() == null) {
                            columns.setVolume_name(cursor.getString(columnIndex));
                            break;
                        } else {
                            break;
                        }
                    case "date_modified":
                        columns.setDate_modified(cursor.getLong(columnIndex));
                        break;
                    case "date_expires":
                        columns.setDate_expires(cursor.getLong(columnIndex));
                        break;
                    case "_display_name":
                        columns.setDisplay_name(cursor.getString(columnIndex));
                        break;
                    case "datetaken":
                        columns.setDatetaken(cursor.getLong(columnIndex));
                        break;
                    case "mime_type":
                        columns.setMime_type(cursor.getString(columnIndex));
                        break;
                    case "_id":
                        columns.set_id(cursor.getLong(columnIndex));
                        break;
                    case "_data":
                        columns.setData(cursor.getString(columnIndex));
                        break;
                    case "_size":
                        columns.setSize(cursor.getLong(columnIndex));
                        break;
                    case "title":
                        columns.setTitle(cursor.getString(columnIndex));
                        break;
                    case "document_id":
                        columns.setDocument_id(cursor.getString(columnIndex));
                        break;
                    case "is_pending":
                        columns.setIs_pending(cursor.getInt(columnIndex));
                        break;
                    case "date_added":
                        columns.setDate_added(cursor.getLong(columnIndex));
                        break;
                    case "original_document_id":
                        columns.setOriginal_document_id(cursor.getString(columnIndex));
                        break;
                    case "bucket_id":
                        columns.setBucket_id(cursor.getInt(columnIndex));
                        break;
                    case "relative_path":
                        columns.setRelative_path(cursor.getString(columnIndex));
                        break;
                }
            }
        }
    }

    /* renamed from: D */
    public static void m25145D(@Nullable String mediaAppDirectory) {
        f23615c = mediaAppDirectory;
    }

    /* renamed from: a */
    public static /* synthetic */ ArrayList m25146a(Context context, String[] strArr, String str, InterfaceC7754d interfaceC7754d) {
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        if (str == null) {
            str = "date_modified DESC";
        }
        Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, str);
        if (cursorQuery != null) {
            String[] columnNames = strArr != null ? (String[]) Arrays.copyOf(strArr, strArr.length) : cursorQuery.getColumnNames();
            if (columnNames != null && columnNames.length != 0) {
                while (cursorQuery.moveToNext()) {
                    ImageColumns imageColumns = (ImageColumns) m25155j(cursorQuery, ImageColumns.class, "external");
                    m25157l(cursorQuery, columnNames, imageColumns);
                    if (interfaceC7754d != null ? interfaceC7754d.mo25378a(imageColumns) : true) {
                        arrayList.add(imageColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: d */
    public static /* synthetic */ ArrayList m25149d(Context context, String[] strArr, String str, InterfaceC7754d interfaceC7754d) {
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        if (str == null) {
            str = "date_modified DESC";
        }
        Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, str);
        if (cursorQuery != null) {
            String[] columnNames = strArr != null ? (String[]) Arrays.copyOf(strArr, strArr.length) : cursorQuery.getColumnNames();
            if (columnNames != null && columnNames.length != 0) {
                while (cursorQuery.moveToNext()) {
                    AudioColumns audioColumns = (AudioColumns) m25155j(cursorQuery, AudioColumns.class, "external");
                    m25157l(cursorQuery, columnNames, audioColumns);
                    if (interfaceC7754d != null ? interfaceC7754d.mo25378a(audioColumns) : true) {
                        arrayList.add(audioColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: f */
    public static /* synthetic */ ArrayList m25151f(Context context, String[] strArr, String str, InterfaceC7754d interfaceC7754d) {
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        if (str == null) {
            str = "date_modified DESC";
        }
        Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, str);
        if (cursorQuery != null) {
            String[] columnNames = strArr != null ? (String[]) Arrays.copyOf(strArr, strArr.length) : cursorQuery.getColumnNames();
            if (columnNames != null && columnNames.length != 0) {
                while (cursorQuery.moveToNext()) {
                    VideoColumns videoColumns = (VideoColumns) m25155j(cursorQuery, VideoColumns.class, "external");
                    m25157l(cursorQuery, columnNames, videoColumns);
                    if (interfaceC7754d != null ? interfaceC7754d.mo25378a(videoColumns) : true) {
                        arrayList.add(videoColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: j */
    public static <T extends MediaColumns> T m25155j(Cursor cursor, Class<T> columnsClass, String defaultVolume_name) {
        T fileColumns;
        int columnIndex = cursor.getColumnIndex("_id");
        long j9 = columnIndex != -1 ? cursor.getLong(columnIndex) : 0L;
        int columnIndex2 = cursor.getColumnIndex(Build.VERSION.SDK_INT >= 29 ? "volume_name" : "external");
        String string = columnIndex2 != -1 ? cursor.getString(columnIndex2) : null;
        if (string != null && string.length() != 0) {
            defaultVolume_name = string;
        }
        if (AudioColumns.class.isAssignableFrom(columnsClass)) {
            fileColumns = new AudioColumns(ContentUris.withAppendedId(MediaStore.Audio.Media.getContentUri(defaultVolume_name), j9));
        } else if (ImageColumns.class.isAssignableFrom(columnsClass)) {
            fileColumns = new ImageColumns(ContentUris.withAppendedId(MediaStore.Images.Media.getContentUri(defaultVolume_name), j9));
        } else if (VideoColumns.class.isAssignableFrom(columnsClass)) {
            fileColumns = new VideoColumns(ContentUris.withAppendedId(MediaStore.Video.Media.getContentUri(defaultVolume_name), j9));
        } else {
            if (!FileColumns.class.isAssignableFrom(columnsClass)) {
                throw new RuntimeException("创建 MediaColumns 失败: " + columnsClass.getName());
            }
            fileColumns = new FileColumns(MediaStore.Files.getContentUri(defaultVolume_name, j9));
        }
        fileColumns.set_id(j9);
        fileColumns.setVolume_name(defaultVolume_name);
        return fileColumns;
    }

    /* renamed from: l */
    public static void m25157l(Cursor cursor, String[] columnNames, MediaColumns columns) {
        if (columns instanceof ImageColumns) {
            m25159n(cursor, columnNames, (ImageColumns) columns);
            return;
        }
        if (columns instanceof AudioColumns) {
            m25156k(cursor, columnNames, (AudioColumns) columns);
            return;
        }
        if (columns instanceof VideoColumns) {
            m25161p(cursor, columnNames, (VideoColumns) columns);
        } else if (columns instanceof FileColumns) {
            m25158m(cursor, columnNames, (FileColumns) columns);
        } else {
            m25160o(cursor, columnNames, columns);
        }
    }

    /* renamed from: q */
    public static String m25162q(Bitmap.CompressFormat format) {
        if (format == Bitmap.CompressFormat.JPEG) {
            return C7181c.f22543j;
        }
        if (format == Bitmap.CompressFormat.PNG) {
            return C7181c.f22545l;
        }
        if (format == Bitmap.CompressFormat.WEBP) {
            return C7181c.f22549p;
        }
        if (Build.VERSION.SDK_INT >= 30 && (format == Bitmap.CompressFormat.WEBP_LOSSY || format == Bitmap.CompressFormat.WEBP_LOSSLESS)) {
            return C7181c.f22549p;
        }
        throw new RuntimeException("不支持的格式: " + format.name());
    }

    /* renamed from: r */
    public static String m25163r(Context context) {
        String str = f23615c;
        return str != null ? str : context.getPackageName();
    }

    @Nullable
    @WorkerThread
    /* renamed from: s */
    public static Uri m25164s(@NonNull Context context, @NonNull Bitmap bitmap) {
        return m25165t(context, bitmap, Bitmap.CompressFormat.JPEG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.net.Uri] */
    @Nullable
    @WorkerThread
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m25165t(@NonNull Context context, @NonNull Bitmap bitmap, Bitmap.CompressFormat format) throws Throwable {
        FileOutputStream fileOutputStream;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream2;
        Uri uriInsert = "mime_type";
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    String strM25162q = m25162q(format);
                    contentValues.put("_display_name", C7179a.m24074j(strM25162q));
                    contentValues.put("mime_type", C7183e.m24100e(strM25162q));
                    contentValues.put("relative_path", f23613a + File.separator + m25163r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, "w");
                        try {
                            fileOutputStream2 = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            try {
                                bitmap.compress(format, 95, fileOutputStream2);
                                try {
                                    fileOutputStream2.close();
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                                contentValues.clear();
                                contentValues.put("is_pending", (Integer) 0);
                                contentResolver.update(uriInsert, contentValues, null, null);
                                return uriInsert;
                            } catch (Throwable th) {
                                th = th;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                if (parcelFileDescriptorOpenFileDescriptor == null) {
                                    throw th;
                                }
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    throw th;
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        parcelFileDescriptorOpenFileDescriptor = null;
                        fileOutputStream2 = null;
                    }
                } catch (Exception e14) {
                    e = e14;
                    uriInsert = 0;
                    e.printStackTrace();
                    if (uriInsert != 0) {
                        try {
                            context.getContentResolver().delete(uriInsert, null, null);
                        } catch (Exception e15) {
                            e15.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Exception e16) {
                e = e16;
                e.printStackTrace();
                if (uriInsert != 0) {
                }
                return null;
            }
        } else {
            try {
                File file = new File(Environment.getExternalStoragePublicDirectory(f23613a), m25163r(context));
                if (!file.exists()) {
                    file.mkdirs();
                }
                String strM25162q2 = m25162q(format);
                String strM24100e = C7183e.m24100e(strM25162q2);
                File file2 = new File(file, C7179a.m24074j(strM25162q2));
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        bitmap.compress(format, 95, fileOutputStream);
                        try {
                            fileOutputStream.close();
                        } catch (Exception e17) {
                            e17.printStackTrace();
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                        contentValues2.put("mime_type", strM24100e);
                        contentValues2.put("_data", file2.getAbsolutePath());
                        return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
                    } catch (Throwable th4) {
                        th = th4;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e18) {
                                e18.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                }
            } catch (Exception e19) {
                e19.printStackTrace();
            }
        }
        return null;
    }

    @Nullable
    @WorkerThread
    /* renamed from: u */
    public static Uri m25166u(@NonNull Context context, @NonNull Uri uri) {
        Uri uriInsert;
        try {
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (AiUriFile.isFileUri(uri)) {
            return m25167v(context, new File(uri.getPath()), null);
        }
        if (!AiUriFile.isMediaImageUri(uri)) {
            return m25164s(context, NBSBitmapFactoryInstrumentation.decodeStream(context.getContentResolver().openInputStream(uri)));
        }
        MediaColumns mediaColumnsM25143B = m25143B(context, uri, MediaColumns.SIMPLE_PROJECTION);
        if (mediaColumnsM25143B != null) {
            String display_name = mediaColumnsM25143B.getDisplay_name();
            String strM24101f = C7183e.m24101f(context, uri);
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", display_name);
                    contentValues.put("mime_type", strM24101f);
                    contentValues.put("relative_path", f23613a + File.separator + m25163r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C7179a.m24065a(context, uri, uriInsert);
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return uriInsert;
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        if (uriInsert != null) {
                            try {
                                context.getContentResolver().delete(uriInsert, null, null);
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    uriInsert = null;
                }
            } else {
                try {
                    File file = new File(Environment.getExternalStoragePublicDirectory(f23613a), m25163r(context));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, display_name);
                    C7179a.m24066b(context, uri, file2);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", strM24101f);
                    contentValues2.put("_data", file2.getAbsolutePath());
                    return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    @WorkerThread
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m25167v(@NonNull Context context, @NonNull File file, @Nullable String newFilename) throws Throwable {
        Uri uriInsert;
        File file2;
        Bitmap bitmapDecodeFile;
        if (file.exists() && !file.isDirectory()) {
            if (Build.VERSION.SDK_INT >= 29) {
                if (newFilename != null) {
                    try {
                        file2 = new File(newFilename);
                    } catch (Exception e10) {
                        e = e10;
                        uriInsert = null;
                        e.printStackTrace();
                        if (uriInsert != null) {
                        }
                        return null;
                    }
                } else {
                    file2 = file;
                }
                String strM24101f = C7183e.m24101f(context, Uri.fromFile(file2));
                if (strM24101f != null) {
                    ContentValues contentValues = new ContentValues();
                    if (newFilename == null) {
                        newFilename = file.getName();
                    }
                    contentValues.put("_display_name", newFilename);
                    contentValues.put("mime_type", strM24101f);
                    contentValues.put("relative_path", f23613a + File.separator + m25163r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C7179a.m24067c(context, file, uriInsert);
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return uriInsert;
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        if (uriInsert != null) {
                            try {
                                context.getContentResolver().delete(uriInsert, null, null);
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                        return null;
                    }
                }
                try {
                    bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath());
                    try {
                        Uri uriM25164s = m25164s(context, bitmapDecodeFile);
                        if (bitmapDecodeFile != null) {
                            bitmapDecodeFile.recycle();
                        }
                        return uriM25164s;
                    } catch (Throwable th) {
                        th = th;
                        if (bitmapDecodeFile != null) {
                            bitmapDecodeFile.recycle();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bitmapDecodeFile = null;
                }
            } else {
                try {
                    File file3 = new File(Environment.getExternalStoragePublicDirectory(f23613a), m25163r(context));
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                    if (newFilename == null) {
                        newFilename = file.getName();
                    }
                    File file4 = new File(file3, newFilename);
                    if (file4.exists()) {
                        file4 = C7179a.m24073i(file4);
                    }
                    C7179a.m24068d(file, file4);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", C7183e.m24101f(context, Uri.fromFile(file)));
                    contentValues2.put("_data", file4.getAbsolutePath());
                    return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
        return null;
    }

    @Nullable
    @WorkerThread
    /* renamed from: w */
    public static Uri m25168w(@NonNull Context context, @NonNull Uri uri) {
        MediaColumns mediaColumnsM25143B;
        Uri uriInsert;
        ContentValues contentValues;
        ContentResolver contentResolver;
        if (AiUriFile.isFileUri(uri)) {
            return m25169x(context, new File(uri.getPath()), null);
        }
        if (AiUriFile.isMediaVideoUri(uri) && (mediaColumnsM25143B = m25143B(context, uri, MediaColumns.SIMPLE_PROJECTION)) != null) {
            String display_name = mediaColumnsM25143B.getDisplay_name();
            String strM24101f = C7183e.m24101f(context, uri);
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    contentValues = new ContentValues();
                    contentValues.put("_display_name", display_name);
                    contentValues.put("mime_type", strM24101f);
                    contentValues.put("relative_path", f23613a + File.separator + m25163r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                } catch (Exception e10) {
                    e = e10;
                    uriInsert = null;
                }
                try {
                    C7179a.m24065a(context, uri, uriInsert);
                    contentValues.clear();
                    contentValues.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues, null, null);
                    return uriInsert;
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                    if (uriInsert != null) {
                        try {
                            context.getContentResolver().delete(uriInsert, null, null);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                    return null;
                }
            }
            try {
                File file = new File(Environment.getExternalStoragePublicDirectory(f23613a), m25163r(context));
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, display_name);
                C7179a.m24066b(context, uri, file2);
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                contentValues2.put("mime_type", strM24101f);
                contentValues2.put("_data", file2.getAbsolutePath());
                return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
        return null;
    }

    @Nullable
    @WorkerThread
    /* renamed from: x */
    public static Uri m25169x(@NonNull Context context, @NonNull File file, @Nullable String fileName) {
        Uri uriInsert;
        if (file.exists() && !file.isDirectory()) {
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", fileName != null ? fileName : file.getName());
                    contentValues.put("mime_type", C7183e.m24101f(context, Uri.fromFile(fileName != null ? new File(fileName) : file)));
                    contentValues.put("relative_path", f23614b + File.separator + m25163r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C7179a.m24067c(context, file, uriInsert);
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return uriInsert;
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                        if (uriInsert != null) {
                            try {
                                context.getContentResolver().delete(uriInsert, null, null);
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Exception e12) {
                    e = e12;
                    uriInsert = null;
                }
            } else {
                try {
                    File file2 = new File(Environment.getExternalStoragePublicDirectory(f23614b), m25163r(context));
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    if (fileName == null) {
                        fileName = file.getName();
                    }
                    File file3 = new File(file2, fileName);
                    if (file3.exists()) {
                        file3 = C7179a.m24073i(file3);
                    }
                    C7179a.m24068d(file, file3);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", C7183e.m24101f(context, Uri.fromFile(file)));
                    contentValues2.put("_data", file3.getAbsolutePath());
                    return context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues2);
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: A */
    public static LiveData<ArrayList<ImageColumns>> m25142A(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC7754d filter) {
        final String[] strArr;
        final Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: w4.f
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7687j.m25146a(applicationContext, strArr, orderBy, filter);
            }
        }).execute(), new l() { // from class: w4.g
            public final Object invoke(Object obj) {
                return C7687j.m25152g((AiCallData) obj);
            }
        });
    }

    @Nullable
    /* renamed from: B */
    public static MediaColumns m25143B(@NonNull Context context, @NonNull Uri uri, @Nullable String[] projection) {
        Cursor cursorQuery;
        MediaColumns mediaColumns;
        MediaColumns mediaColumns2 = null;
        if (!AiUriFile.isMediaUri(uri) || (cursorQuery = context.getApplicationContext().getContentResolver().query(uri, projection, null, null, null)) == null) {
            return null;
        }
        try {
            if (cursorQuery.moveToNext()) {
                if (AiUriFile.isMediaAudioUri(uri)) {
                    mediaColumns = new AudioColumns(uri);
                } else if (AiUriFile.isMediaFileUri(uri)) {
                    mediaColumns = new FileColumns(uri);
                } else if (AiUriFile.isMediaImageUri(uri)) {
                    mediaColumns = new ImageColumns(uri);
                } else if (AiUriFile.isMediaVideoUri(uri)) {
                    mediaColumns = new VideoColumns(uri);
                } else {
                    mediaColumns = new MediaColumns(uri);
                }
                mediaColumns2 = mediaColumns;
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null && pathSegments.size() > 1) {
                    mediaColumns2.setVolume_name(pathSegments.get(1));
                }
                m25157l(cursorQuery, cursorQuery.getColumnNames(), mediaColumns2);
            }
            cursorQuery.close();
            return mediaColumns2;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @NonNull
    /* renamed from: C */
    public static LiveData<ArrayList<VideoColumns>> m25144C(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC7754d filter) {
        final String[] strArr;
        final Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: w4.h
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7687j.m25151f(applicationContext, strArr, orderBy, filter);
            }
        }).execute(), new l() { // from class: w4.i
            public final Object invoke(Object obj) {
                return C7687j.m25148c((AiCallData) obj);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ ArrayList m25147b(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: c */
    public static /* synthetic */ ArrayList m25148c(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: e */
    public static /* synthetic */ ArrayList m25150e(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: g */
    public static /* synthetic */ ArrayList m25152g(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: k */
    public static void m25156k(Cursor cursor, String[] columnNames, AudioColumns columns) {
        m25160o(cursor, columnNames, columns);
        for (String str : columnNames) {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex != -1) {
                str.getClass();
                switch (str) {
                    case "title_key":
                        columns.setTitle_key(cursor.getString(columnIndex));
                        break;
                    case "is_ringtone":
                        columns.setIs_ringtone(cursor.getInt(columnIndex));
                        break;
                    case "artist":
                        columns.setArtist(cursor.getString(columnIndex));
                        break;
                    case "is_audiobook":
                        columns.setIs_audiobook(cursor.getInt(columnIndex));
                        break;
                    case "composer":
                        columns.setComposer(cursor.getString(columnIndex));
                        break;
                    case "is_notification":
                        columns.setIs_notification(cursor.getInt(columnIndex));
                        break;
                    case "year":
                        columns.setYear(cursor.getInt(columnIndex));
                        break;
                    case "album":
                        columns.setAlbum(cursor.getString(columnIndex));
                        break;
                    case "is_alarm":
                        columns.setIs_alarm(cursor.getInt(columnIndex));
                        break;
                    case "track":
                        columns.setTrack(cursor.getInt(columnIndex));
                        break;
                    case "is_music":
                        columns.setIs_music(cursor.getInt(columnIndex));
                        break;
                    case "album_key":
                        columns.setAlbum_key(cursor.getString(columnIndex));
                        break;
                    case "artist_id":
                        columns.setArtist_id(cursor.getInt(columnIndex));
                        break;
                    case "artist_key":
                        columns.setArtist_key(cursor.getString(columnIndex));
                        break;
                    case "is_podcast":
                        columns.setIs_podcast(cursor.getInt(columnIndex));
                        break;
                    case "album_id":
                        columns.setAlbum_id(cursor.getString(columnIndex));
                        break;
                    case "bookmark":
                        columns.setBookmark(cursor.getInt(columnIndex));
                        break;
                }
            }
        }
    }

    /* renamed from: m */
    public static void m25158m(Cursor cursor, String[] columnNames, FileColumns columns) {
        m25160o(cursor, columnNames, columns);
        for (String str : columnNames) {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex != -1) {
                str.getClass();
                switch (str) {
                    case "parent":
                        columns.setParent(cursor.getInt(columnIndex));
                        break;
                    case "mime_type":
                        columns.setMime_type(cursor.getString(columnIndex));
                        break;
                    case "title":
                        columns.setTitle(cursor.getString(columnIndex));
                        break;
                    case "media_type":
                        columns.setMedia_type(cursor.getInt(columnIndex));
                        break;
                }
            }
        }
    }

    /* renamed from: n */
    public static void m25159n(Cursor cursor, String[] columnNames, ImageColumns columns) {
        m25160o(cursor, columnNames, columns);
        for (String str : columnNames) {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex != -1) {
                str.getClass();
                switch (str) {
                    case "description":
                        columns.setDescription(cursor.getString(columnIndex));
                        break;
                    case "height":
                        columns.setHeight(cursor.getInt(columnIndex));
                        break;
                    case "width":
                        columns.setWidth(cursor.getInt(columnIndex));
                        break;
                    case "isprivate":
                        columns.setIsprivate(cursor.getInt(columnIndex));
                        break;
                }
            }
        }
    }

    /* renamed from: p */
    public static void m25161p(Cursor cursor, String[] columnNames, VideoColumns columns) {
        m25160o(cursor, columnNames, columns);
        for (String str : columnNames) {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex != -1) {
                str.getClass();
                switch (str) {
                    case "description":
                        columns.setDescription(cursor.getString(columnIndex));
                        break;
                    case "language":
                        columns.setLanguage(cursor.getString(columnIndex));
                        break;
                    case "resolution":
                        columns.setResolution(cursor.getString(columnIndex));
                        break;
                    case "artist":
                        columns.setArtist(cursor.getString(columnIndex));
                        break;
                    case "height":
                        columns.setHeight(cursor.getInt(columnIndex));
                        break;
                    case "tags":
                        columns.setTags(cursor.getString(columnIndex));
                        break;
                    case "category":
                        columns.setCategory(cursor.getString(columnIndex));
                        break;
                    case "album":
                        columns.setAlbum(cursor.getString(columnIndex));
                        break;
                    case "width":
                        columns.setWidth(cursor.getInt(columnIndex));
                        break;
                    case "isprivate":
                        columns.setIs_private(cursor.getInt(columnIndex));
                        break;
                    case "bookmark":
                        columns.setBookmark(cursor.getLong(columnIndex));
                        break;
                }
            }
        }
    }

    @NonNull
    /* renamed from: y */
    public static LiveData<ArrayList<AudioColumns>> m25170y(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC7754d filter) {
        final String[] strArr;
        final Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: w4.d
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7687j.m25149d(applicationContext, strArr, orderBy, filter);
            }
        }).execute(), new l() { // from class: w4.e
            public final Object invoke(Object obj) {
                return C7687j.m25150e((AiCallData) obj);
            }
        });
    }

    @NonNull
    /* renamed from: z */
    public static LiveData<ArrayList<FileColumns>> m25171z(@NonNull Context context, @Nullable String[] projection, @Nullable String orderBy, @Nullable InterfaceC7754d filter) {
        String[] strArr;
        Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C6610a.m21747c(new a(applicationContext, strArr, orderBy, filter)).execute(), new l() { // from class: w4.c
            public final Object invoke(Object obj) {
                return C7687j.m25147b((AiCallData) obj);
            }
        });
    }
}
