package ie;

import android.graphics.Bitmap;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33959e {
    /* renamed from: a */
    public static boolean m137120a(File src, File dst) throws Throwable {
        FileInputStream fileInputStream;
        if (src == null || dst == null || !src.exists() || !src.isFile()) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (dst.exists()) {
                    dst.delete();
                }
                File parentFile = dst.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                fileInputStream = new FileInputStream(src);
                try {
                    byte[] bArr = new byte[524288];
                    FileOutputStream fileOutputStream2 = new FileOutputStream(dst);
                    while (true) {
                        try {
                            int i11 = fileInputStream.read(bArr);
                            if (i11 != -1) {
                                fileOutputStream2.write(bArr, 0, i11);
                            } else {
                                try {
                                    break;
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            fileOutputStream = fileOutputStream2;
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e15) {
                                    e15.printStackTrace();
                                }
                            }
                            if (fileInputStream == null) {
                                throw th;
                            }
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e16) {
                                e16.printStackTrace();
                                throw th;
                            }
                        }
                    }
                    fileOutputStream2.close();
                    try {
                        fileInputStream.close();
                        return true;
                    } catch (IOException e17) {
                        e17.printStackTrace();
                        return true;
                    }
                } catch (Exception e18) {
                    e = e18;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e19) {
            e = e19;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* renamed from: b */
    public static String m137121b(File file) {
        if (file != null && file.exists() && file.isFile()) {
            try {
                return m137122c(new FileInputStream(file));
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(2:(3:46|7|(1:9)(0))|42) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0026, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m137122c(InputStream is2) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        IOException e11;
        if (is2 == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(is2));
        } catch (IOException e12) {
            bufferedReader = null;
            e11 = e12;
        } catch (Throwable th3) {
            bufferedReader = null;
            th2 = th3;
            if (bufferedReader != null) {
            }
            try {
                is2.close();
                throw th2;
            } catch (IOException e13) {
                e13.printStackTrace();
                throw th2;
            }
        }
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                    }
                } catch (IOException e14) {
                    e11 = e14;
                    e11.printStackTrace();
                    if (bufferedReader != null) {
                        break;
                        bufferedReader.close();
                    }
                    is2.close();
                    return sb2.toString();
                }
                break;
            } catch (Throwable th4) {
                th2 = th4;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                is2.close();
                throw th2;
            }
        }
        bufferedReader.close();
        try {
            is2.close();
        } catch (IOException e16) {
            e16.printStackTrace();
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0064 A[EXC_TOP_SPLITTER, PHI: r1
  0x0064: PHI (r1v9 java.io.FileOutputStream) = (r1v8 java.io.FileOutputStream), (r1v10 java.io.FileOutputStream) binds: [B:48:0x0062, B:58:0x0078] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m137123d(InputStream inputStream, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        if (inputStream == null || file == null) {
            return false;
        }
        if (!(file.exists() ? file.delete() : true)) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (!(!parentFile.exists() ? parentFile.mkdirs() : true)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e11) {
            e = e11;
        } catch (IOException e12) {
            e = e12;
        }
        try {
            byte[] bArr = new byte[524288];
            while (true) {
                int i11 = inputStream.read(bArr);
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
            fileOutputStream.close();
            try {
                inputStream.close();
            } catch (IOException e14) {
                e14.printStackTrace();
            }
            return true;
        } catch (FileNotFoundException e15) {
            e = e15;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            try {
                inputStream.close();
            } catch (IOException e17) {
                e17.printStackTrace();
            }
            return false;
        } catch (IOException e18) {
            e = e18;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
            }
            inputStream.close();
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e19) {
                    e19.printStackTrace();
                }
            }
            try {
                inputStream.close();
                throw th;
            } catch (IOException e21) {
                e21.printStackTrace();
                throw th;
            }
        }
    }

    /* renamed from: e */
    public static boolean m137124e(Bitmap bitmap, File file, Bitmap.CompressFormat format, int quality) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null || bitmap.isRecycled() || file == null || format == null) {
            return false;
        }
        if (quality <= 0 || quality > 100) {
            quality = 100;
        }
        if (!(file.exists() ? file.delete() : true)) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (!(!parentFile.exists() ? parentFile.mkdirs() : true)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e11) {
            e = e11;
        }
        try {
            bitmap.compress(format, quality, fileOutputStream);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e12) {
                e12.printStackTrace();
                return true;
            }
        } catch (FileNotFoundException e13) {
            e = e13;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            throw th;
        }
    }
}
