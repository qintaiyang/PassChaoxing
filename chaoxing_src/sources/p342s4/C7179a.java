package p342s4;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3209b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7179a {
    /* renamed from: g */
    public static long m24071g(@NonNull Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            return new StatFs(externalFilesDir.getPath()).getAvailableBytes();
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: h */
    public static long m24072h(@NonNull Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            return new StatFs(externalFilesDir.getPath()).getTotalBytes();
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    @NonNull
    /* renamed from: j */
    public static String m24074j(@NonNull String fileExtension) {
        return m24075k(null, fileExtension);
    }

    /* renamed from: e */
    public static void m24069e(@NonNull InputStream inputStream, @NonNull OutputStream outputStream) throws Exception {
        try {
            byte[] bArr = new byte[524288];
            while (true) {
                int i9 = inputStream.read(bArr);
                if (i9 == -1) {
                    break;
                } else {
                    outputStream.write(bArr, 0, i9);
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            try {
                inputStream.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            if (inputStream == null) {
                throw th;
            }
            try {
                inputStream.close();
                throw th;
            } catch (Exception e13) {
                e13.printStackTrace();
                throw th;
            }
        }
    }

    @NonNull
    /* renamed from: k */
    public static String m24075k(@Nullable String pattern, @NonNull String fileExtension) {
        if (pattern == null) {
            pattern = "yyyyMMddHHmmssSSS";
        }
        String str = C3209b.f5673h;
        if (fileExtension.startsWith(C3209b.f5673h)) {
            str = "";
        }
        return new SimpleDateFormat(pattern).format(new Date()) + str + fileExtension;
    }

    /* renamed from: l */
    public static String m24076l(String title, String fileExtension, int index) {
        return title + " (" + index + ")." + fileExtension;
    }

    /* renamed from: a */
    public static void m24065a(@NonNull Context context, @NonNull Uri src, @NonNull Uri dst) throws Exception {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(src, "r");
            try {
                parcelFileDescriptorOpenFileDescriptor2 = contentResolver.openFileDescriptor(dst, "w");
                m24069e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), new FileOutputStream(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor()));
                try {
                    parcelFileDescriptorOpenFileDescriptor2.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } catch (Throwable th) {
                th = th;
                if (parcelFileDescriptorOpenFileDescriptor2 != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor2.close();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th;
                    } catch (Exception e13) {
                        e13.printStackTrace();
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    /* renamed from: b */
    public static void m24066b(@NonNull Context context, @NonNull Uri src, @NonNull File dst) throws Exception {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getApplicationContext().getContentResolver().openFileDescriptor(src, "r");
        if (dst.getParentFile() != null && !dst.getParentFile().exists()) {
            dst.getParentFile().mkdirs();
        }
        m24069e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), new FileOutputStream(dst));
        try {
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m24067c(@NonNull Context context, @NonNull File src, @NonNull Uri dst) throws Exception {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getApplicationContext().getContentResolver().openFileDescriptor(dst, "w");
            m24069e(new FileInputStream(src), new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
            try {
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } catch (Throwable th) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: d */
    public static void m24068d(@NonNull File src, @NonNull File dst) throws Exception {
        if (src.isDirectory()) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(src);
            while (arrayDeque.size() != 0) {
                File[] fileArrListFiles = ((File) arrayDeque.poll()).listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    for (File file : fileArrListFiles) {
                        if (file.isDirectory()) {
                            arrayDeque.add(file);
                        } else {
                            File file2 = new File(dst.getAbsolutePath() + file.getAbsolutePath().substring(src.getAbsolutePath().length()));
                            File parentFile = file2.getParentFile();
                            if (parentFile != null && !parentFile.exists()) {
                                parentFile.mkdirs();
                            }
                            m24070f(file, file2);
                        }
                    }
                }
            }
            return;
        }
        m24070f(src, dst);
    }

    /* renamed from: f */
    public static void m24070f(File src, File dst) throws Exception {
        if (dst.exists()) {
            return;
        }
        if (dst.getParentFile() != null && !dst.getParentFile().exists()) {
            dst.getParentFile().mkdirs();
        }
        m24069e(new FileInputStream(src), new FileOutputStream(dst));
    }

    @NonNull
    /* renamed from: i */
    public static File m24073i(@NonNull File srcFile) {
        String name;
        File[] fileArrListFiles;
        if (!srcFile.exists()) {
            return new File(srcFile.getAbsolutePath());
        }
        int iIndexOf = srcFile.getName().indexOf(46);
        String strSubstring = "";
        int i9 = 1;
        if (iIndexOf == -1) {
            name = srcFile.getName();
        } else {
            String strSubstring2 = srcFile.getName().substring(0, iIndexOf);
            int i10 = iIndexOf + 1;
            if (i10 != srcFile.getName().length()) {
                strSubstring = srcFile.getName().substring(i10);
            }
            name = strSubstring2;
        }
        String strM24076l = m24076l(name, strSubstring, 1);
        if (srcFile.getParentFile() != null) {
            fileArrListFiles = srcFile.getParentFile().listFiles();
        } else {
            fileArrListFiles = null;
        }
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (Objects.equals(file.getName(), strM24076l)) {
                    i9++;
                    strM24076l = m24076l(name, strSubstring, i9);
                }
            }
        }
        return new File(srcFile.getParentFile(), strM24076l);
    }

    @NonNull
    /* renamed from: m */
    public static byte[] m24077m(@NonNull Context context, @NonNull Uri uri) throws Exception {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileInputStream fileInputStream = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                byte[] bArr = new byte[(int) parcelFileDescriptorOpenFileDescriptor.getStatSize()];
                FileInputStream fileInputStream2 = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    fileInputStream2.read(bArr);
                    try {
                        fileInputStream2.close();
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th;
                        } catch (Exception e13) {
                            e13.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    @NonNull
    /* renamed from: n */
    public static byte[] m24078n(@NonNull File file) throws Exception {
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileInputStream2.read(bArr);
                try {
                    fileInputStream2.close();
                    return bArr;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return bArr;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
