package p682jd;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35135a {

    /* renamed from: a */
    public static final int f132688a = 4096;

    /* JADX WARN: Removed duplicated region for block: B:71:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m139308a(Context context, String str, String str2, String str3) throws Throwable {
        InputStream inputStream;
        String str4;
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(str3, str2 + ".temp");
            if (file.exists()) {
                file.delete();
            }
            AssetManager assets = context.getAssets();
            if (str != null) {
                str4 = str + "/" + str2;
            } else {
                str4 = str2;
            }
            InputStream inputStreamOpen = assets.open(str4);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i11 = inputStreamOpen.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i11);
                    }
                    fileOutputStream2.flush();
                    File file2 = new File(str3, str2);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file.renameTo(file2);
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    try {
                        inputStreamOpen.close();
                        return true;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return true;
                    }
                } catch (Exception e13) {
                    fileOutputStream = fileOutputStream2;
                    inputStream = inputStreamOpen;
                    e = e13;
                    try {
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            throw th;
                        }
                        try {
                            inputStream.close();
                            throw th;
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    fileOutputStream = fileOutputStream2;
                    inputStream = inputStreamOpen;
                    th = th3;
                    if (fileOutputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                }
            } catch (Exception e18) {
                inputStream = inputStreamOpen;
                e = e18;
            } catch (Throwable th4) {
                inputStream = inputStreamOpen;
                th = th4;
            }
        } catch (Exception e19) {
            e = e19;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    public static boolean m139312e(Context context, String str, String str2) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(inputStreamOpen);
                try {
                    File file = new File(str2);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    while (nextEntry != null) {
                        String name = nextEntry.getName();
                        if (name != null && !name.contains("../")) {
                            if (nextEntry.isDirectory()) {
                                File file2 = new File(file, name.substring(0, name.length() - 1));
                                if (!file2.exists()) {
                                    file2.mkdir();
                                }
                            } else {
                                m139313f(zipInputStream, file, name);
                            }
                            nextEntry = zipInputStream.getNextEntry();
                        }
                    }
                    zipInputStream.close();
                    if (inputStreamOpen == null) {
                        return true;
                    }
                    inputStreamOpen.close();
                    return true;
                } catch (Throwable th2) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    public static void m139313f(ZipInputStream zipInputStream, File file, String str) throws Exception {
        File file2 = new File(file, str + ".temp");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i11 = zipInputStream.read(bArr);
                if (i11 == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i11);
                }
            }
            fileOutputStream.flush();
            File file3 = new File(file, str);
            if (file3.exists()) {
                file3.delete();
            }
            file2.renameTo(file3);
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: b */
    public static boolean m139309b(Context context, String str, List<String> list, String str2) {
        boolean z11 = false;
        try {
            String[] list2 = context.getAssets().list(str);
            if (list2 != null) {
                if (list2.length > 0) {
                    boolean zM139308a = true;
                    try {
                        for (String str3 : list2) {
                            try {
                                if (str3 != null && list.contains(str3)) {
                                    zM139308a &= m139308a(context, str, str3, str2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z11 = zM139308a;
                                th.printStackTrace();
                                return z11;
                            }
                        }
                        return zM139308a;
                    } catch (Throwable th3) {
                        th = th3;
                        z11 = true;
                    }
                }
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: c */
    public static boolean m139310c(Context context, String str, String str2) {
        boolean z11 = false;
        try {
            String[] list = context.getAssets().list(str);
            if (list != null) {
                if (list.length > 0) {
                    boolean zM139308a = true;
                    try {
                        for (String str3 : list) {
                            try {
                                if (str3 != null) {
                                    zM139308a &= m139308a(context, str, str3, str2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z11 = zM139308a;
                                th.printStackTrace();
                                return z11;
                            }
                        }
                        return zM139308a;
                    } catch (Throwable th3) {
                        th = th3;
                        z11 = true;
                    }
                }
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: d */
    public static boolean m139311d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }
}
