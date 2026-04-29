package p592g0;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.network.FileExtension;
import com.alibaba.android.arouter.utils.C3734b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: g0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33202f {

    /* renamed from: a */
    @NonNull
    public final InterfaceC33200d f127568a;

    @Nullable
    @WorkerThread
    /* renamed from: b */
    public Pair<FileExtension, InputStream> m134832b(String str) {
        try {
            File fileM134833d = m134833d(str);
            if (fileM134833d == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM134833d);
            FileExtension fileExtension = fileM134833d.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : FileExtension.JSON;
            C33735f.m136624a("Cache hit for " + str + " at " + fileM134833d.getAbsolutePath());
            return new Pair<>(fileExtension, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public void m134835f(String str, FileExtension fileExtension) {
        File file = new File(m134834e(), m134830c(str, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        C33735f.m136624a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        C33735f.m136628e("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + C3734b.f7400h);
    }

    /* renamed from: g */
    public File m134836g(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(m134834e(), m134830c(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i11 = inputStream.read(bArr);
                    if (i11 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i11);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } finally {
            inputStream.close();
        }
    }

    /* renamed from: c */
    public static String m134830c(String str, FileExtension fileExtension, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lottie_cache_");
        sb2.append(str.replaceAll("\\W+", ""));
        sb2.append(z11 ? fileExtension.tempExtension() : fileExtension.extension);
        return sb2.toString();
    }

    @Nullable
    /* renamed from: d */
    public final File m134833d(String str) throws FileNotFoundException {
        File file = new File(m134834e(), m134830c(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m134834e(), m134830c(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* renamed from: e */
    public final File m134834e() {
        File cacheDir = this.f127568a.getCacheDir();
        if (cacheDir.isFile()) {
            cacheDir.delete();
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        return cacheDir;
    }

    public C33202f(@NonNull InterfaceC33200d interfaceC33200d) {
        this.f127568a = interfaceC33200d;
    }

    /* renamed from: a */
    public void m134831a() {
        File fileM134834e = m134834e();
        if (fileM134834e.exists()) {
            File[] fileArrListFiles = fileM134834e.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileM134834e.listFiles()) {
                    file.delete();
                }
            }
            fileM134834e.delete();
        }
    }
}
