package p1038w4;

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
import com.chaoxing.mobile.C13476g;
import com.fanzhou.document.SpeechInfo;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p1073x4.InterfaceC41304d;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p941s4.C39979a;
import p941s4.C39983e;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: w4.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41127j {

    /* renamed from: a */
    public static final String f149353a = Environment.DIRECTORY_PICTURES;

    /* renamed from: b */
    public static final String f149354b = Environment.DIRECTORY_MOVIES;

    /* renamed from: c */
    public static String f149355c = C13476g.f46365g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: w4.j$a */
    public class a implements InterfaceC38904c<ArrayList<FileColumns>> {

        /* renamed from: a */
        public final /* synthetic */ Context f149356a;

        /* renamed from: b */
        public final /* synthetic */ String[] f149357b;

        /* renamed from: c */
        public final /* synthetic */ String f149358c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC41304d f149359d;

        public a(final Context val$appContext, final String[] val$projectionArr, final String val$orderBy, final InterfaceC41304d val$filter) {
            this.f149356a = val$appContext;
            this.f149357b = val$projectionArr;
            this.f149358c = val$orderBy;
            this.f149359d = val$filter;
        }

        /* renamed from: a */
        public ArrayList<FileColumns> m166315a() throws Throwable {
            String[] columnNames;
            boolean zMo167090a;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<FileColumns> arrayList = new ArrayList<>();
            ContentResolver contentResolver = this.f149356a.getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            String[] strArr = this.f149357b;
            String str = this.f149358c;
            if (str == null) {
                str = "date_modified DESC";
            }
            Cursor cursorQuery = contentResolver.query(contentUri, strArr, null, null, str);
            if (cursorQuery != null) {
                String[] strArr2 = this.f149357b;
                if (strArr2 != null) {
                    columnNames = (String[]) Arrays.copyOf(strArr2, strArr2.length);
                } else {
                    columnNames = cursorQuery.getColumnNames();
                }
                if (columnNames != null && columnNames.length != 0) {
                    while (cursorQuery.moveToNext()) {
                        FileColumns fileColumns = (FileColumns) C41127j.m166298j(cursorQuery, FileColumns.class, "external");
                        C41127j.m166300l(cursorQuery, columnNames, fileColumns);
                        InterfaceC41304d interfaceC41304d = this.f149359d;
                        if (interfaceC41304d != null) {
                            zMo167090a = interfaceC41304d.mo167090a(fileColumns);
                        } else {
                            zMo167090a = true;
                        }
                        if (zMo167090a) {
                            arrayList.add(fileColumns);
                        }
                    }
                }
                cursorQuery.close();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ ArrayList<FileColumns> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<FileColumns> arrayListM166315a = m166315a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM166315a;
        }
    }

    /* renamed from: o */
    public static void m166303o(Cursor cursor, String[] columnNames, MediaColumns columns) {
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
    public static void m166288D(@Nullable String mediaAppDirectory) {
        f149355c = mediaAppDirectory;
    }

    /* renamed from: a */
    public static /* synthetic */ ArrayList m166289a(Context context, String[] strArr, String str, InterfaceC41304d interfaceC41304d) {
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
                    ImageColumns imageColumns = (ImageColumns) m166298j(cursorQuery, ImageColumns.class, "external");
                    m166300l(cursorQuery, columnNames, imageColumns);
                    if (interfaceC41304d != null ? interfaceC41304d.mo167090a(imageColumns) : true) {
                        arrayList.add(imageColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: d */
    public static /* synthetic */ ArrayList m166292d(Context context, String[] strArr, String str, InterfaceC41304d interfaceC41304d) {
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
                    AudioColumns audioColumns = (AudioColumns) m166298j(cursorQuery, AudioColumns.class, "external");
                    m166300l(cursorQuery, columnNames, audioColumns);
                    if (interfaceC41304d != null ? interfaceC41304d.mo167090a(audioColumns) : true) {
                        arrayList.add(audioColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: f */
    public static /* synthetic */ ArrayList m166294f(Context context, String[] strArr, String str, InterfaceC41304d interfaceC41304d) {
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
                    VideoColumns videoColumns = (VideoColumns) m166298j(cursorQuery, VideoColumns.class, "external");
                    m166300l(cursorQuery, columnNames, videoColumns);
                    if (interfaceC41304d != null ? interfaceC41304d.mo167090a(videoColumns) : true) {
                        arrayList.add(videoColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: j */
    public static <T extends MediaColumns> T m166298j(Cursor cursor, Class<T> columnsClass, String defaultVolume_name) {
        T fileColumns;
        int columnIndex = cursor.getColumnIndex("_id");
        long j11 = columnIndex != -1 ? cursor.getLong(columnIndex) : 0L;
        int columnIndex2 = cursor.getColumnIndex(Build.VERSION.SDK_INT >= 29 ? "volume_name" : "external");
        String string = columnIndex2 != -1 ? cursor.getString(columnIndex2) : null;
        if (string != null && string.length() != 0) {
            defaultVolume_name = string;
        }
        if (AudioColumns.class.isAssignableFrom(columnsClass)) {
            fileColumns = new AudioColumns(ContentUris.withAppendedId(MediaStore.Audio.Media.getContentUri(defaultVolume_name), j11));
        } else if (ImageColumns.class.isAssignableFrom(columnsClass)) {
            fileColumns = new ImageColumns(ContentUris.withAppendedId(MediaStore.Images.Media.getContentUri(defaultVolume_name), j11));
        } else if (VideoColumns.class.isAssignableFrom(columnsClass)) {
            fileColumns = new VideoColumns(ContentUris.withAppendedId(MediaStore.Video.Media.getContentUri(defaultVolume_name), j11));
        } else {
            if (!FileColumns.class.isAssignableFrom(columnsClass)) {
                throw new RuntimeException("创建 MediaColumns 失败: " + columnsClass.getName());
            }
            fileColumns = new FileColumns(MediaStore.Files.getContentUri(defaultVolume_name, j11));
        }
        fileColumns.set_id(j11);
        fileColumns.setVolume_name(defaultVolume_name);
        return fileColumns;
    }

    /* renamed from: l */
    public static void m166300l(Cursor cursor, String[] columnNames, MediaColumns columns) {
        if (columns instanceof ImageColumns) {
            m166302n(cursor, columnNames, (ImageColumns) columns);
            return;
        }
        if (columns instanceof AudioColumns) {
            m166299k(cursor, columnNames, (AudioColumns) columns);
            return;
        }
        if (columns instanceof VideoColumns) {
            m166304p(cursor, columnNames, (VideoColumns) columns);
        } else if (columns instanceof FileColumns) {
            m166301m(cursor, columnNames, (FileColumns) columns);
        } else {
            m166303o(cursor, columnNames, columns);
        }
    }

    /* renamed from: q */
    public static String m166305q(Bitmap.CompressFormat format) {
        if (format == Bitmap.CompressFormat.JPEG) {
            return "jpg";
        }
        if (format == Bitmap.CompressFormat.PNG) {
            return "png";
        }
        if (format == Bitmap.CompressFormat.WEBP) {
            return "webp";
        }
        if (Build.VERSION.SDK_INT >= 30 && (format == Bitmap.CompressFormat.WEBP_LOSSY || format == Bitmap.CompressFormat.WEBP_LOSSLESS)) {
            return "webp";
        }
        throw new RuntimeException("不支持的格式: " + format.name());
    }

    /* renamed from: r */
    public static String m166306r(Context context) {
        String str = f149355c;
        return str != null ? str : context.getPackageName();
    }

    @Nullable
    @WorkerThread
    /* renamed from: s */
    public static Uri m166307s(@NonNull Context context, @NonNull Bitmap bitmap) {
        return m166308t(context, bitmap, Bitmap.CompressFormat.JPEG);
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
    public static Uri m166308t(@NonNull Context context, @NonNull Bitmap bitmap, Bitmap.CompressFormat format) throws Throwable {
        FileOutputStream fileOutputStream;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream2;
        Uri uriInsert = "mime_type";
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    String strM166305q = m166305q(format);
                    contentValues.put("_display_name", C39979a.m162586j(strM166305q));
                    contentValues.put("mime_type", C39983e.m162612e(strM166305q));
                    contentValues.put("relative_path", f149353a + File.separator + m166306r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, SpeechInfo.WORD);
                        try {
                            fileOutputStream2 = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            try {
                                bitmap.compress(format, 95, fileOutputStream2);
                                try {
                                    fileOutputStream2.close();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                                contentValues.clear();
                                contentValues.put("is_pending", (Integer) 0);
                                contentResolver.update(uriInsert, contentValues, null, null);
                                return uriInsert;
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                if (parcelFileDescriptorOpenFileDescriptor == null) {
                                    throw th;
                                }
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    throw th;
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        parcelFileDescriptorOpenFileDescriptor = null;
                        fileOutputStream2 = null;
                    }
                } catch (Exception e15) {
                    e = e15;
                    uriInsert = 0;
                    e.printStackTrace();
                    if (uriInsert != 0) {
                        try {
                            context.getContentResolver().delete(uriInsert, null, null);
                        } catch (Exception e16) {
                            e16.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Exception e17) {
                e = e17;
                e.printStackTrace();
                if (uriInsert != 0) {
                }
                return null;
            }
        } else {
            try {
                File file = new File(Environment.getExternalStoragePublicDirectory(f149353a), m166306r(context));
                if (!file.exists()) {
                    file.mkdirs();
                }
                String strM166305q2 = m166305q(format);
                String strM162612e = C39983e.m162612e(strM166305q2);
                File file2 = new File(file, C39979a.m162586j(strM166305q2));
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        bitmap.compress(format, 95, fileOutputStream);
                        try {
                            fileOutputStream.close();
                        } catch (Exception e18) {
                            e18.printStackTrace();
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                        contentValues2.put("mime_type", strM162612e);
                        contentValues2.put("_data", file2.getAbsolutePath());
                        return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
                    } catch (Throwable th5) {
                        th = th5;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e19) {
                                e19.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = null;
                }
            } catch (Exception e21) {
                e21.printStackTrace();
            }
        }
        return null;
    }

    @Nullable
    @WorkerThread
    /* renamed from: u */
    public static Uri m166309u(@NonNull Context context, @NonNull Uri uri) {
        Uri uriInsert;
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (AiUriFile.isFileUri(uri)) {
            return m166310v(context, new File(uri.getPath()), null);
        }
        if (!AiUriFile.isMediaImageUri(uri)) {
            return m166307s(context, NBSBitmapFactoryInstrumentation.decodeStream(context.getContentResolver().openInputStream(uri)));
        }
        MediaColumns mediaColumnsM166286B = m166286B(context, uri, MediaColumns.SIMPLE_PROJECTION);
        if (mediaColumnsM166286B != null) {
            String display_name = mediaColumnsM166286B.getDisplay_name();
            String strM162613f = C39983e.m162613f(context, uri);
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", display_name);
                    contentValues.put("mime_type", strM162613f);
                    contentValues.put("relative_path", f149353a + File.separator + m166306r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C39979a.m162577a(context, uri, uriInsert);
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return uriInsert;
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (uriInsert != null) {
                            try {
                                context.getContentResolver().delete(uriInsert, null, null);
                            } catch (Exception e13) {
                                e13.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Exception e14) {
                    e = e14;
                    uriInsert = null;
                }
            } else {
                try {
                    File file = new File(Environment.getExternalStoragePublicDirectory(f149353a), m166306r(context));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, display_name);
                    C39979a.m162578b(context, uri, file2);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", strM162613f);
                    contentValues2.put("_data", file2.getAbsolutePath());
                    return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
                } catch (Exception e15) {
                    e15.printStackTrace();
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
    public static Uri m166310v(@NonNull Context context, @NonNull File file, @Nullable String newFilename) throws Throwable {
        Uri uriInsert;
        File file2;
        Bitmap bitmapDecodeFile;
        if (file.exists() && !file.isDirectory()) {
            if (Build.VERSION.SDK_INT >= 29) {
                if (newFilename != null) {
                    try {
                        file2 = new File(newFilename);
                    } catch (Exception e11) {
                        e = e11;
                        uriInsert = null;
                        e.printStackTrace();
                        if (uriInsert != null) {
                        }
                        return null;
                    }
                } else {
                    file2 = file;
                }
                String strM162613f = C39983e.m162613f(context, Uri.fromFile(file2));
                if (strM162613f != null) {
                    ContentValues contentValues = new ContentValues();
                    if (newFilename == null) {
                        newFilename = file.getName();
                    }
                    contentValues.put("_display_name", newFilename);
                    contentValues.put("mime_type", strM162613f);
                    contentValues.put("relative_path", f149353a + File.separator + m166306r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C39979a.m162579c(context, file, uriInsert);
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return uriInsert;
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (uriInsert != null) {
                            try {
                                context.getContentResolver().delete(uriInsert, null, null);
                            } catch (Exception e13) {
                                e13.printStackTrace();
                            }
                        }
                        return null;
                    }
                }
                try {
                    bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath());
                    try {
                        Uri uriM166307s = m166307s(context, bitmapDecodeFile);
                        if (bitmapDecodeFile != null) {
                            bitmapDecodeFile.recycle();
                        }
                        return uriM166307s;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bitmapDecodeFile != null) {
                            bitmapDecodeFile.recycle();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bitmapDecodeFile = null;
                }
            } else {
                try {
                    File file3 = new File(Environment.getExternalStoragePublicDirectory(f149353a), m166306r(context));
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                    if (newFilename == null) {
                        newFilename = file.getName();
                    }
                    File file4 = new File(file3, newFilename);
                    if (file4.exists()) {
                        file4 = C39979a.m162585i(file4);
                    }
                    C39979a.m162580d(file, file4);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", C39983e.m162613f(context, Uri.fromFile(file)));
                    contentValues2.put("_data", file4.getAbsolutePath());
                    return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
        }
        return null;
    }

    @Nullable
    @WorkerThread
    /* renamed from: w */
    public static Uri m166311w(@NonNull Context context, @NonNull Uri uri) {
        MediaColumns mediaColumnsM166286B;
        Uri uriInsert;
        ContentValues contentValues;
        ContentResolver contentResolver;
        if (AiUriFile.isFileUri(uri)) {
            return m166312x(context, new File(uri.getPath()), null);
        }
        if (AiUriFile.isMediaVideoUri(uri) && (mediaColumnsM166286B = m166286B(context, uri, MediaColumns.SIMPLE_PROJECTION)) != null) {
            String display_name = mediaColumnsM166286B.getDisplay_name();
            String strM162613f = C39983e.m162613f(context, uri);
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    contentValues = new ContentValues();
                    contentValues.put("_display_name", display_name);
                    contentValues.put("mime_type", strM162613f);
                    contentValues.put("relative_path", f149353a + File.separator + m166306r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                } catch (Exception e11) {
                    e = e11;
                    uriInsert = null;
                }
                try {
                    C39979a.m162577a(context, uri, uriInsert);
                    contentValues.clear();
                    contentValues.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues, null, null);
                    return uriInsert;
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (uriInsert != null) {
                        try {
                            context.getContentResolver().delete(uriInsert, null, null);
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            }
            try {
                File file = new File(Environment.getExternalStoragePublicDirectory(f149353a), m166306r(context));
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, display_name);
                C39979a.m162578b(context, uri, file2);
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                contentValues2.put("mime_type", strM162613f);
                contentValues2.put("_data", file2.getAbsolutePath());
                return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues2);
            } catch (Exception e14) {
                e14.printStackTrace();
            }
        }
        return null;
    }

    @Nullable
    @WorkerThread
    /* renamed from: x */
    public static Uri m166312x(@NonNull Context context, @NonNull File file, @Nullable String fileName) {
        Uri uriInsert;
        if (file.exists() && !file.isDirectory()) {
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", fileName != null ? fileName : file.getName());
                    contentValues.put("mime_type", C39983e.m162613f(context, Uri.fromFile(fileName != null ? new File(fileName) : file)));
                    contentValues.put("relative_path", f149354b + File.separator + m166306r(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C39979a.m162579c(context, file, uriInsert);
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
                    File file2 = new File(Environment.getExternalStoragePublicDirectory(f149354b), m166306r(context));
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    if (fileName == null) {
                        fileName = file.getName();
                    }
                    File file3 = new File(file2, fileName);
                    if (file3.exists()) {
                        file3 = C39979a.m162585i(file3);
                    }
                    C39979a.m162580d(file, file3);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", C39983e.m162613f(context, Uri.fromFile(file)));
                    contentValues2.put("_data", file3.getAbsolutePath());
                    return context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues2);
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: A */
    public static LiveData<ArrayList<ImageColumns>> m166285A(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC41304d filter) {
        final String[] strArr;
        final Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: w4.f
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41127j.m166289a(applicationContext, strArr, orderBy, filter);
            }
        }).execute(), new InterfaceC39210l() { // from class: w4.g
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41127j.m166295g((AiCallData) obj);
            }
        });
    }

    @Nullable
    /* renamed from: B */
    public static MediaColumns m166286B(@NonNull Context context, @NonNull Uri uri, @Nullable String[] projection) {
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
                m166300l(cursorQuery, cursorQuery.getColumnNames(), mediaColumns2);
            }
            cursorQuery.close();
            return mediaColumns2;
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }

    @NonNull
    /* renamed from: C */
    public static LiveData<ArrayList<VideoColumns>> m166287C(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC41304d filter) {
        final String[] strArr;
        final Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: w4.h
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41127j.m166294f(applicationContext, strArr, orderBy, filter);
            }
        }).execute(), new InterfaceC39210l() { // from class: w4.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41127j.m166291c((AiCallData) obj);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ ArrayList m166290b(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: c */
    public static /* synthetic */ ArrayList m166291c(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: e */
    public static /* synthetic */ ArrayList m166293e(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: g */
    public static /* synthetic */ ArrayList m166295g(AiCallData aiCallData) {
        if (aiCallData.getData() != null) {
            return (ArrayList) aiCallData.getData();
        }
        return new ArrayList();
    }

    /* renamed from: k */
    public static void m166299k(Cursor cursor, String[] columnNames, AudioColumns columns) {
        m166303o(cursor, columnNames, columns);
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
    public static void m166301m(Cursor cursor, String[] columnNames, FileColumns columns) {
        m166303o(cursor, columnNames, columns);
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
    public static void m166302n(Cursor cursor, String[] columnNames, ImageColumns columns) {
        m166303o(cursor, columnNames, columns);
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
    public static void m166304p(Cursor cursor, String[] columnNames, VideoColumns columns) {
        m166303o(cursor, columnNames, columns);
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
    public static LiveData<ArrayList<AudioColumns>> m166313y(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC41304d filter) {
        final String[] strArr;
        final Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: w4.d
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41127j.m166292d(applicationContext, strArr, orderBy, filter);
            }
        }).execute(), new InterfaceC39210l() { // from class: w4.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41127j.m166293e((AiCallData) obj);
            }
        });
    }

    @NonNull
    /* renamed from: z */
    public static LiveData<ArrayList<FileColumns>> m166314z(@NonNull Context context, @Nullable String[] projection, @Nullable String orderBy, @Nullable InterfaceC41304d filter) {
        String[] strArr;
        Context applicationContext = context.getApplicationContext();
        if (projection != null && projection.length != 0) {
            strArr = (String[]) Arrays.copyOf(projection, projection.length);
        } else {
            strArr = null;
        }
        return Transformations.map(C38902a.m158854c(new a(applicationContext, strArr, orderBy, filter)).execute(), new InterfaceC39210l() { // from class: w4.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41127j.m166290b((AiCallData) obj);
            }
        });
    }
}
