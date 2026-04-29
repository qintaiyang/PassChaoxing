package p996uq;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Environment;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ar.C2795a;
import com.chaoxing.library.app.C8104e;
import gr.C33382b;
import ie.C33960f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uq.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40556d {

    /* renamed from: a */
    public Context f147948a = C8104e.m30969l().m30979m();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.FileOutputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m164989a() throws Throwable {
        String[] list;
        ?? r22;
        FileOutputStream fileOutputStream;
        IOException e11;
        File file = new File(C33382b.m135259d(), "resources/fonts");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file.getAbsolutePath() + File.separator + C2795a.f2741a);
        if (file2.exists()) {
            return file2.getAbsolutePath();
        }
        AssetManager assets = this.f147948a.getResources().getAssets();
        InputStream inputStream = null;
        try {
            list = assets.list("font");
        } catch (IOException e12) {
            e12.printStackTrace();
            list = null;
        }
        if (list == null) {
            return null;
        }
        for (String str : list) {
            if (!C33960f.m137127c(str) && C2795a.f2741a.equals(str)) {
                ?? Open = file.getAbsolutePath() + File.separator + str + "_temp";
                File file3 = new File((String) Open);
                try {
                    try {
                        Open = assets.open("font/" + str);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e13) {
                    fileOutputStream = null;
                    e11 = e13;
                    Open = 0;
                } catch (Throwable th3) {
                    th = th3;
                    r22 = 0;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    if (r22 != 0) {
                        throw th;
                    }
                    try {
                        r22.close();
                        throw th;
                    } catch (IOException e15) {
                        e15.printStackTrace();
                        throw th;
                    }
                }
                try {
                    fileOutputStream = new FileOutputStream(file3.getAbsolutePath());
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i11 = Open.read(bArr);
                            if (i11 != -1) {
                                fileOutputStream.write(bArr, 0, i11);
                            } else {
                                try {
                                    break;
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                        }
                        Open.close();
                        try {
                            fileOutputStream.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                        file3.renameTo(file2);
                    } catch (IOException e18) {
                        e11 = e18;
                        e11.printStackTrace();
                        if (Open != 0) {
                            try {
                                Open.close();
                            } catch (IOException e19) {
                                e19.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e21) {
                                e21.printStackTrace();
                            }
                        }
                        return file2.getAbsolutePath();
                    }
                } catch (IOException e22) {
                    e11 = e22;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    assets = null;
                    inputStream = Open;
                    r22 = assets;
                    if (inputStream != null) {
                    }
                    if (r22 != 0) {
                    }
                }
                return file2.getAbsolutePath();
            }
        }
        return null;
    }

    /* renamed from: b */
    public final int m164990b(String resourceDir) throws IOException {
        String str = resourceDir + "/version";
        File file = new File(resourceDir, "version");
        if (!file.exists() || !file.isFile()) {
            try {
                file.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        if (!file.exists() || !file.isFile()) {
            return 0;
        }
        String strM164992d = m164992d(str);
        if (strM164992d.equals("")) {
            return 0;
        }
        return Integer.valueOf(strM164992d).intValue();
    }

    /* renamed from: d */
    public final String m164992d(String fileName) throws IOException {
        String str = "";
        try {
            if (!new File("").exists()) {
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(fileName);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String str2 = new String(bArr, "UTF-8");
            try {
                fileInputStream.close();
                return str2;
            } catch (Exception e11) {
                e = e11;
                str = str2;
                e.printStackTrace();
                return str;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: e */
    public final int m164993e(String resDir, int newVersion) throws IOException {
        String str = resDir + "/version";
        File file = new File(resDir, "version");
        if (!file.exists() || !file.isFile()) {
            try {
                file.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        if (file.exists() && file.isFile()) {
            return m164996h(str, String.valueOf(newVersion));
        }
        return 0;
    }

    /* renamed from: f */
    public void m164994f() throws Resources.NotFoundException {
        try {
            if (Environment.getExternalStorageState().equals("mounted")) {
                File file = new File(C33382b.m135259d(), "resources");
                File file2 = new File(C33382b.m135259d(), "skin_res");
                int iIntValue = Integer.valueOf(this.f147948a.getResources().getString(m164991c(this.f147948a, TypedValues.Custom.S_STRING, "resources_version"))).intValue();
                int iM164990b = (file.exists() && file.isDirectory()) ? m164990b(file.getAbsolutePath()) : 0;
                if (file.exists() && file.isDirectory() && file2.exists() && file2.isDirectory() && iM164990b >= iIntValue) {
                    return;
                }
                InputStream inputStreamOpenRawResource = this.f147948a.getResources().openRawResource(m164991c(this.f147948a, "raw", "resources"));
                if (inputStreamOpenRawResource != null) {
                    m164995g(inputStreamOpenRawResource, C33382b.m135259d().getAbsolutePath());
                    m164993e(file.getAbsolutePath(), iIntValue);
                }
                InputStream inputStreamOpenRawResource2 = this.f147948a.getResources().openRawResource(m164991c(this.f147948a, "raw", "skin_res"));
                if (inputStreamOpenRawResource2 != null) {
                    m164995g(inputStreamOpenRawResource2, C33382b.m135259d().getAbsolutePath());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public final void m164995g(InputStream zipStream, String outputDirectory) throws IOException {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(zipStream);
            File file = new File(outputDirectory);
            if (!file.exists()) {
                file.mkdir();
            }
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name != null && name.indexOf("../") <= 0) {
                    if (nextEntry.isDirectory()) {
                        new File(outputDirectory + File.separator + name.substring(0, name.length() - 1)).mkdir();
                    } else {
                        File file2 = new File(outputDirectory + File.separator + nextEntry.getName());
                        file2.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = zipInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i11);
                            }
                        }
                        fileOutputStream.close();
                    }
                    nextEntry = zipInputStream.getNextEntry();
                }
            }
            zipInputStream.close();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public final int m164996h(String fileName, String msg) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileName);
            fileOutputStream.write(msg.getBytes());
            fileOutputStream.close();
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: c */
    public final int m164991c(Context context, String type, String name) {
        return context.getResources().getIdentifier(name, type, context.getPackageName());
    }
}
