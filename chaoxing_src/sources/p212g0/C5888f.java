package p212g0;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.network.FileExtension;
import com.alibaba.android.arouter.utils.C3208a;
import com.alibaba.android.arouter.utils.C3209b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p232i0.C6002f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: g0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5888f {

    /* renamed from: a */
    @NonNull
    public final InterfaceC5886d f18503a;

    @Nullable
    @WorkerThread
    /* renamed from: b */
    public Pair<FileExtension, InputStream> m19878b(String str) {
        try {
            File fileM19879d = m19879d(str);
            if (fileM19879d == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM19879d);
            FileExtension fileExtension = fileM19879d.getAbsolutePath().endsWith(C3208a.f5660b) ? FileExtension.ZIP : FileExtension.JSON;
            C6002f.m20195a("Cache hit for " + str + " at " + fileM19879d.getAbsolutePath());
            return new Pair<>(fileExtension, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public void m19881f(String str, FileExtension fileExtension) {
        File file = new File(m19880e(), m19876c(str, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        C6002f.m20195a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        C6002f.m20199e("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + C3209b.f5673h);
    }

    /* renamed from: g */
    public File m19882g(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(m19880e(), m19876c(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i9 = inputStream.read(bArr);
                    if (i9 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i9);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    /* renamed from: c */
    public static String m19876c(String str, FileExtension fileExtension, boolean z9) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z9 ? fileExtension.tempExtension() : fileExtension.extension);
        return sb.toString();
    }

    @Nullable
    /* renamed from: d */
    public final File m19879d(String str) throws FileNotFoundException {
        File file = new File(m19880e(), m19876c(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m19880e(), m19876c(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* renamed from: e */
    public final File m19880e() {
        File cacheDir = this.f18503a.getCacheDir();
        if (cacheDir.isFile()) {
            cacheDir.delete();
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        return cacheDir;
    }

    public C5888f(@NonNull InterfaceC5886d interfaceC5886d) {
        this.f18503a = interfaceC5886d;
    }

    /* renamed from: a */
    public void m19877a() {
        File fileM19880e = m19880e();
        if (fileM19880e.exists()) {
            File[] fileArrListFiles = fileM19880e.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileM19880e.listFiles()) {
                    file.delete();
                }
            }
            fileM19880e.delete();
        }
    }
}
