package p941s4;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import com.fanzhou.document.SpeechInfo;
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
public class C39979a {
    /* renamed from: g */
    public static long m162583g(@NonNull Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            return new StatFs(externalFilesDir.getPath()).getAvailableBytes();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: h */
    public static long m162584h(@NonNull Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            return new StatFs(externalFilesDir.getPath()).getTotalBytes();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    @NonNull
    /* renamed from: j */
    public static String m162586j(@NonNull String fileExtension) {
        return m162587k(null, fileExtension);
    }

    /* renamed from: e */
    public static void m162581e(@NonNull InputStream inputStream, @NonNull OutputStream outputStream) throws Exception {
        try {
            byte[] bArr = new byte[524288];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                } else {
                    outputStream.write(bArr, 0, i11);
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            try {
                inputStream.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        } catch (Throwable th2) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            if (inputStream == null) {
                throw th2;
            }
            try {
                inputStream.close();
                throw th2;
            } catch (Exception e14) {
                e14.printStackTrace();
                throw th2;
            }
        }
    }

    @NonNull
    /* renamed from: k */
    public static String m162587k(@Nullable String pattern, @NonNull String fileExtension) {
        if (pattern == null) {
            pattern = "yyyyMMddHHmmssSSS";
        }
        String str = C3734b.f7400h;
        if (fileExtension.startsWith(C3734b.f7400h)) {
            str = "";
        }
        return new SimpleDateFormat(pattern).format(new Date()) + str + fileExtension;
    }

    /* renamed from: l */
    public static String m162588l(String title, String fileExtension, int index) {
        return title + " (" + index + ")." + fileExtension;
    }

    /* renamed from: a */
    public static void m162577a(@NonNull Context context, @NonNull Uri src, @NonNull Uri dst) throws Exception {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(src, "r");
            try {
                parcelFileDescriptorOpenFileDescriptor2 = contentResolver.openFileDescriptor(dst, SpeechInfo.WORD);
                m162581e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), new FileOutputStream(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor()));
                try {
                    parcelFileDescriptorOpenFileDescriptor2.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
                if (parcelFileDescriptorOpenFileDescriptor2 != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor2.close();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th;
                    } catch (Exception e14) {
                        e14.printStackTrace();
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    /* renamed from: b */
    public static void m162578b(@NonNull Context context, @NonNull Uri src, @NonNull File dst) throws Exception {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getApplicationContext().getContentResolver().openFileDescriptor(src, "r");
        if (dst.getParentFile() != null && !dst.getParentFile().exists()) {
            dst.getParentFile().mkdirs();
        }
        m162581e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), new FileOutputStream(dst));
        try {
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m162579c(@NonNull Context context, @NonNull File src, @NonNull Uri dst) throws Exception {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getApplicationContext().getContentResolver().openFileDescriptor(dst, SpeechInfo.WORD);
            m162581e(new FileInputStream(src), new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
            try {
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            throw th2;
        }
    }

    /* renamed from: d */
    public static void m162580d(@NonNull File src, @NonNull File dst) throws Exception {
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
                            m162582f(file, file2);
                        }
                    }
                }
            }
            return;
        }
        m162582f(src, dst);
    }

    /* renamed from: f */
    public static void m162582f(File src, File dst) throws Exception {
        if (dst.exists()) {
            return;
        }
        if (dst.getParentFile() != null && !dst.getParentFile().exists()) {
            dst.getParentFile().mkdirs();
        }
        m162581e(new FileInputStream(src), new FileOutputStream(dst));
    }

    @NonNull
    /* renamed from: i */
    public static File m162585i(@NonNull File srcFile) {
        String name;
        File[] fileArrListFiles;
        if (!srcFile.exists()) {
            return new File(srcFile.getAbsolutePath());
        }
        int iIndexOf = srcFile.getName().indexOf(46);
        String strSubstring = "";
        int i11 = 1;
        if (iIndexOf == -1) {
            name = srcFile.getName();
        } else {
            String strSubstring2 = srcFile.getName().substring(0, iIndexOf);
            int i12 = iIndexOf + 1;
            if (i12 != srcFile.getName().length()) {
                strSubstring = srcFile.getName().substring(i12);
            }
            name = strSubstring2;
        }
        String strM162588l = m162588l(name, strSubstring, 1);
        if (srcFile.getParentFile() != null) {
            fileArrListFiles = srcFile.getParentFile().listFiles();
        } else {
            fileArrListFiles = null;
        }
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (Objects.equals(file.getName(), strM162588l)) {
                    i11++;
                    strM162588l = m162588l(name, strSubstring, i11);
                }
            }
        }
        return new File(srcFile.getParentFile(), strM162588l);
    }

    @NonNull
    /* renamed from: m */
    public static byte[] m162589m(@NonNull Context context, @NonNull Uri uri) throws Exception {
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
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th;
                        } catch (Exception e14) {
                            e14.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    @NonNull
    /* renamed from: n */
    public static byte[] m162590n(@NonNull File file) throws Exception {
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileInputStream2.read(bArr);
                try {
                    fileInputStream2.close();
                    return bArr;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return bArr;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
