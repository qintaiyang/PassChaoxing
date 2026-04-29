package p620ha;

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
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.provider.columns.AudioColumns;
import com.chaoxing.android.provider.columns.FileColumns;
import com.chaoxing.android.provider.columns.ImageColumns;
import com.chaoxing.android.provider.columns.MediaColumns;
import com.chaoxing.android.provider.columns.VideoColumns;
import com.fanzhou.document.SpeechInfo;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p010a9.C0112b;
import p651ia.InterfaceC33940d;
import p878q9.C39261d;
import p878q9.C39262e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ha.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33617e {

    /* renamed from: a */
    public static final String f128424a = Environment.DIRECTORY_PICTURES;

    /* renamed from: b */
    public static final String f128425b = Environment.DIRECTORY_MOVIES;

    /* renamed from: c */
    public static String f128426c = C0112b.m564e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ha.e$a */
    public class a implements InterfaceC40499d<ArrayList<AudioColumns>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f128427a;

        public a(final MutableLiveData val$result) {
            this.f128427a = val$result;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<AudioColumns> columnsList) {
            this.f128427a.postValue(columnsList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f128427a.postValue(new ArrayList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ha.e$b */
    public class b implements InterfaceC40499d<ArrayList<ImageColumns>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f128428a;

        public b(final MutableLiveData val$result) {
            this.f128428a = val$result;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ImageColumns> columnsList) {
            this.f128428a.postValue(columnsList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f128428a.postValue(new ArrayList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ha.e$c */
    public class c implements InterfaceC40499d<ArrayList<VideoColumns>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f128429a;

        public c(final MutableLiveData val$result) {
            this.f128429a = val$result;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<VideoColumns> videoList) {
            this.f128429a.postValue(videoList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f128429a.postValue(new ArrayList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ha.e$d */
    public class d implements InterfaceC40499d<ArrayList<FileColumns>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f128430a;

        public d(final MutableLiveData val$result) {
            this.f128430a = val$result;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<FileColumns> fileList) {
            this.f128430a.postValue(fileList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f128430a.postValue(new ArrayList());
        }
    }

    /* renamed from: j */
    public static void m135915j(Cursor cursor, String[] columnNames, MediaColumns columns) {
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

    /* renamed from: a */
    public static /* synthetic */ ArrayList m135906a(Context context, String[] strArr, String str, InterfaceC33940d interfaceC33940d) {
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
                    ImageColumns imageColumns = (ImageColumns) m135910e(cursorQuery, ImageColumns.class, "external");
                    m135912g(cursorQuery, columnNames, imageColumns);
                    if (interfaceC33940d != null ? interfaceC33940d.mo41023a(imageColumns) : true) {
                        arrayList.add(imageColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: b */
    public static /* synthetic */ ArrayList m135907b(Context context, String[] strArr, String str, InterfaceC33940d interfaceC33940d) {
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
                    VideoColumns videoColumns = (VideoColumns) m135910e(cursorQuery, VideoColumns.class, "external");
                    m135912g(cursorQuery, columnNames, videoColumns);
                    if (interfaceC33940d != null ? interfaceC33940d.mo41023a(videoColumns) : true) {
                        arrayList.add(videoColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: c */
    public static /* synthetic */ ArrayList m135908c(Context context, String[] strArr, String str, InterfaceC33940d interfaceC33940d) {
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
                    AudioColumns audioColumns = (AudioColumns) m135910e(cursorQuery, AudioColumns.class, "external");
                    m135912g(cursorQuery, columnNames, audioColumns);
                    if (interfaceC33940d != null ? interfaceC33940d.mo41023a(audioColumns) : true) {
                        arrayList.add(audioColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: d */
    public static /* synthetic */ ArrayList m135909d(Context context, String[] strArr, String str, InterfaceC33940d interfaceC33940d) {
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = context.getContentResolver();
        Uri contentUri = MediaStore.Files.getContentUri("external");
        if (str == null) {
            str = "date_modified DESC";
        }
        Cursor cursorQuery = contentResolver.query(contentUri, strArr, null, null, str);
        if (cursorQuery != null) {
            String[] columnNames = strArr != null ? (String[]) Arrays.copyOf(strArr, strArr.length) : cursorQuery.getColumnNames();
            if (columnNames != null && columnNames.length != 0) {
                while (cursorQuery.moveToNext()) {
                    FileColumns fileColumns = (FileColumns) m135910e(cursorQuery, FileColumns.class, "external");
                    m135912g(cursorQuery, columnNames, fileColumns);
                    if (interfaceC33940d != null ? interfaceC33940d.mo41023a(fileColumns) : true) {
                        arrayList.add(fileColumns);
                    }
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: e */
    public static <T extends MediaColumns> T m135910e(Cursor cursor, Class<T> columnsClass, String defaultVolume_name) {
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

    /* renamed from: g */
    public static void m135912g(Cursor cursor, String[] columnNames, MediaColumns columns) {
        if (columns instanceof ImageColumns) {
            m135914i(cursor, columnNames, (ImageColumns) columns);
            return;
        }
        if (columns instanceof AudioColumns) {
            m135911f(cursor, columnNames, (AudioColumns) columns);
            return;
        }
        if (columns instanceof VideoColumns) {
            m135916k(cursor, columnNames, (VideoColumns) columns);
        } else if (columns instanceof FileColumns) {
            m135913h(cursor, columnNames, (FileColumns) columns);
        } else {
            m135915j(cursor, columnNames, columns);
        }
    }

    /* renamed from: l */
    public static String m135917l(Bitmap.CompressFormat format) {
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

    /* renamed from: m */
    public static String m135918m(Context context) {
        String str = f128426c;
        return str != null ? str : context.getPackageName();
    }

    @Nullable
    @WorkerThread
    /* renamed from: n */
    public static Uri m135919n(@NonNull Context context, @NonNull Bitmap bitmap) {
        return m135920o(context, bitmap, Bitmap.CompressFormat.JPEG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.net.Uri] */
    @Nullable
    @WorkerThread
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m135920o(@NonNull Context context, @NonNull Bitmap bitmap, Bitmap.CompressFormat format) throws Throwable {
        FileOutputStream fileOutputStream;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream2;
        Uri uriInsert = "mime_type";
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    String strM135917l = m135917l(format);
                    contentValues.put("_display_name", C39261d.m159734k(strM135917l));
                    contentValues.put("mime_type", C39262e.m159743e(strM135917l));
                    contentValues.put("relative_path", f128424a + File.separator + m135918m(context));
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
                File file = new File(Environment.getExternalStoragePublicDirectory(f128424a), m135918m(context));
                if (!file.exists()) {
                    file.mkdirs();
                }
                String strM135917l2 = m135917l(format);
                String strM159743e = C39262e.m159743e(strM135917l2);
                File file2 = new File(file, C39261d.m159734k(strM135917l2));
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
                        contentValues2.put("mime_type", strM159743e);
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
    /* renamed from: p */
    public static Uri m135921p(@NonNull Context context, @NonNull Uri uri) {
        Uri uriInsert;
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (UriFile.isFileUri(uri)) {
            return m135922q(context, new File(uri.getPath()), null);
        }
        if (!UriFile.isMediaImageUri(uri)) {
            return m135919n(context, NBSBitmapFactoryInstrumentation.decodeStream(context.getContentResolver().openInputStream(uri)));
        }
        MediaColumns mediaColumnsM135928w = m135928w(context, uri, MediaColumns.SIMPLE_PROJECTION);
        if (mediaColumnsM135928w != null) {
            String display_name = mediaColumnsM135928w.getDisplay_name();
            String strM159744f = C39262e.m159744f(context, uri);
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", display_name);
                    contentValues.put("mime_type", strM159744f);
                    contentValues.put("relative_path", f128424a + File.separator + m135918m(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C39261d.m159724a(context, uri, uriInsert);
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
                    File file = new File(Environment.getExternalStoragePublicDirectory(f128424a), m135918m(context));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, display_name);
                    C39261d.m159725b(context, uri, file2);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", strM159744f);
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
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m135922q(@NonNull Context context, @NonNull File file, @Nullable String newFilename) throws Throwable {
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
                String strM159744f = C39262e.m159744f(context, Uri.fromFile(file2));
                if (strM159744f != null) {
                    ContentValues contentValues = new ContentValues();
                    if (newFilename == null) {
                        newFilename = file.getName();
                    }
                    contentValues.put("_display_name", newFilename);
                    contentValues.put("mime_type", strM159744f);
                    contentValues.put("relative_path", f128424a + File.separator + m135918m(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C39261d.m159726c(context, file, uriInsert);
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
                        Uri uriM135919n = m135919n(context, bitmapDecodeFile);
                        if (bitmapDecodeFile != null) {
                            bitmapDecodeFile.recycle();
                        }
                        return uriM135919n;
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
                    File file3 = new File(Environment.getExternalStoragePublicDirectory(f128424a), m135918m(context));
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                    if (newFilename == null) {
                        newFilename = file.getName();
                    }
                    File file4 = new File(file3, newFilename);
                    if (file4.exists()) {
                        file4 = C39261d.m159733j(file4);
                    }
                    C39261d.m159727d(file, file4);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", C39262e.m159744f(context, Uri.fromFile(file)));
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
    /* renamed from: r */
    public static Uri m135923r(@NonNull Context context, @NonNull Uri uri) {
        MediaColumns mediaColumnsM135928w;
        Uri uriInsert;
        ContentValues contentValues;
        ContentResolver contentResolver;
        if (UriFile.isFileUri(uri)) {
            return m135924s(context, new File(uri.getPath()), null);
        }
        if (UriFile.isMediaVideoUri(uri) && (mediaColumnsM135928w = m135928w(context, uri, MediaColumns.SIMPLE_PROJECTION)) != null) {
            String display_name = mediaColumnsM135928w.getDisplay_name();
            String strM159744f = C39262e.m159744f(context, uri);
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    contentValues = new ContentValues();
                    contentValues.put("_display_name", display_name);
                    contentValues.put("mime_type", strM159744f);
                    contentValues.put("relative_path", f128424a + File.separator + m135918m(context));
                    contentValues.put("is_pending", (Integer) 1);
                    contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                } catch (Exception e11) {
                    e = e11;
                    uriInsert = null;
                }
                try {
                    C39261d.m159724a(context, uri, uriInsert);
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
                File file = new File(Environment.getExternalStoragePublicDirectory(f128424a), m135918m(context));
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, display_name);
                C39261d.m159725b(context, uri, file2);
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                contentValues2.put("mime_type", strM159744f);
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
    /* renamed from: s */
    public static Uri m135924s(@NonNull Context context, @NonNull File file, @Nullable String fileName) {
        Uri uriInsert;
        if (file.exists() && !file.isDirectory()) {
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", fileName != null ? fileName : file.getName());
                    contentValues.put("mime_type", C39262e.m159744f(context, Uri.fromFile(fileName != null ? new File(fileName) : file)));
                    contentValues.put("relative_path", f128425b + File.separator + m135918m(context));
                    contentValues.put("is_pending", (Integer) 1);
                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                    uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        C39261d.m159726c(context, file, uriInsert);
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
                    File file2 = new File(Environment.getExternalStoragePublicDirectory(f128425b), m135918m(context));
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    if (fileName == null) {
                        fileName = file.getName();
                    }
                    File file3 = new File(file2, fileName);
                    if (file3.exists()) {
                        file3 = C39261d.m159733j(file3);
                    }
                    C39261d.m159727d(file, file3);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("mime_type", C39262e.m159744f(context, Uri.fromFile(file)));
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
    /* renamed from: t */
    public static LiveData<ArrayList<AudioColumns>> m135925t(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC33940d filter) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final Context applicationContext = context.getApplicationContext();
        final String[] strArr = (projection == null || projection.length == 0) ? null : (String[]) Arrays.copyOf(projection, projection.length);
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: ha.d
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C33617e.m135908c(applicationContext, strArr, orderBy, filter);
            }
        }).mo31205b(new a(mutableLiveData));
        return mutableLiveData;
    }

    @NonNull
    /* renamed from: u */
    public static LiveData<ArrayList<FileColumns>> m135926u(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC33940d filter) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final Context applicationContext = context.getApplicationContext();
        final String[] strArr = (projection == null || projection.length == 0) ? null : (String[]) Arrays.copyOf(projection, projection.length);
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: ha.b
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C33617e.m135909d(applicationContext, strArr, orderBy, filter);
            }
        }).mo31205b(new d(mutableLiveData));
        return mutableLiveData;
    }

    @NonNull
    /* renamed from: v */
    public static LiveData<ArrayList<ImageColumns>> m135927v(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC33940d filter) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final Context applicationContext = context.getApplicationContext();
        final String[] strArr = (projection == null || projection.length == 0) ? null : (String[]) Arrays.copyOf(projection, projection.length);
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: ha.c
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C33617e.m135906a(applicationContext, strArr, orderBy, filter);
            }
        }).mo31205b(new b(mutableLiveData));
        return mutableLiveData;
    }

    @NonNull
    /* renamed from: x */
    public static LiveData<ArrayList<VideoColumns>> m135929x(@NonNull Context context, @Nullable String[] projection, @Nullable final String orderBy, @Nullable final InterfaceC33940d filter) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final Context applicationContext = context.getApplicationContext();
        final String[] strArr = (projection == null || projection.length == 0) ? null : (String[]) Arrays.copyOf(projection, projection.length);
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: ha.a
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C33617e.m135907b(applicationContext, strArr, orderBy, filter);
            }
        }).mo31205b(new c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: y */
    public static void m135930y(@Nullable String mediaAppDirectory) {
        f128426c = mediaAppDirectory;
    }

    /* renamed from: f */
    public static void m135911f(Cursor cursor, String[] columnNames, AudioColumns columns) {
        m135915j(cursor, columnNames, columns);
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

    /* renamed from: h */
    public static void m135913h(Cursor cursor, String[] columnNames, FileColumns columns) {
        m135915j(cursor, columnNames, columns);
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

    /* renamed from: i */
    public static void m135914i(Cursor cursor, String[] columnNames, ImageColumns columns) {
        m135915j(cursor, columnNames, columns);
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

    /* renamed from: k */
    public static void m135916k(Cursor cursor, String[] columnNames, VideoColumns columns) {
        m135915j(cursor, columnNames, columns);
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

    @Nullable
    /* renamed from: w */
    public static MediaColumns m135928w(@NonNull Context context, @NonNull Uri uri, @Nullable String[] projection) {
        Cursor cursorQuery;
        MediaColumns mediaColumns;
        MediaColumns mediaColumns2 = null;
        if (!UriFile.isMediaUri(uri) || (cursorQuery = context.getApplicationContext().getContentResolver().query(uri, projection, null, null, null)) == null) {
            return null;
        }
        try {
            if (cursorQuery.moveToNext()) {
                if (UriFile.isMediaAudioUri(uri)) {
                    mediaColumns = new AudioColumns(uri);
                } else if (UriFile.isMediaFileUri(uri)) {
                    mediaColumns = new FileColumns(uri);
                } else if (UriFile.isMediaImageUri(uri)) {
                    mediaColumns = new ImageColumns(uri);
                } else if (UriFile.isMediaVideoUri(uri)) {
                    mediaColumns = new VideoColumns(uri);
                } else {
                    mediaColumns = new MediaColumns(uri);
                }
                mediaColumns2 = mediaColumns;
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null && pathSegments.size() > 1) {
                    mediaColumns2.setVolume_name(pathSegments.get(1));
                }
                m135912g(cursorQuery, cursorQuery.getColumnNames(), mediaColumns2);
            }
            cursorQuery.close();
            return mediaColumns2;
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }
}
