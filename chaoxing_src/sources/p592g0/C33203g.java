package p592g0;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.C3710t0;
import com.airbnb.lottie.C3717x;
import com.airbnb.lottie.network.FileExtension;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: g0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33203g {

    /* renamed from: a */
    @NonNull
    public final C33202f f127569a;

    /* renamed from: b */
    @NonNull
    public final InterfaceC33201e f127570b;

    @Nullable
    @WorkerThread
    /* renamed from: a */
    public final C3677k m134837a(@NonNull String str, @Nullable String str2) {
        Pair<FileExtension, InputStream> pairM134832b;
        if (str2 == null || (pairM134832b = this.f127569a.m134832b(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairM134832b.first;
        InputStream inputStream = (InputStream) pairM134832b.second;
        C3710t0<C3677k> c3710t0M9598L = fileExtension == FileExtension.ZIP ? C3717x.m9598L(new ZipInputStream(inputStream), str) : C3717x.m9624u(inputStream, str);
        if (c3710t0M9598L.m9575b() != null) {
            return c3710t0M9598L.m9575b();
        }
        return null;
    }

    @NonNull
    @WorkerThread
    /* renamed from: b */
    public final C3710t0<C3677k> m134838b(@NonNull String str, @Nullable String str2) throws IOException {
        C3710t0<C3677k> c3710t0;
        C33735f.m136624a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC33199c interfaceC33199cMo134829a = this.f127570b.mo134829a(str);
                if (interfaceC33199cMo134829a.isSuccessful()) {
                    c3710t0 = m134840d(str, interfaceC33199cMo134829a.mo134827W(), interfaceC33199cMo134829a.contentType(), str2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Completed fetch from network. Success: ");
                    sb2.append(c3710t0.m9575b() != null);
                    C33735f.m136624a(sb2.toString());
                } else {
                    c3710t0 = new C3710t0<>(new IllegalArgumentException(interfaceC33199cMo134829a.error()));
                }
                try {
                    interfaceC33199cMo134829a.close();
                    return c3710t0;
                } catch (IOException e11) {
                    C33735f.m136629f("LottieFetchResult close failed ", e11);
                    return c3710t0;
                }
            } catch (Exception e12) {
                C3710t0<C3677k> c3710t02 = new C3710t0<>(e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        C33735f.m136629f("LottieFetchResult close failed ", e13);
                    }
                }
                return c3710t02;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e14) {
                    C33735f.m136629f("LottieFetchResult close failed ", e14);
                }
            }
            throw th2;
        }
    }

    @NonNull
    /* renamed from: d */
    public final C3710t0<C3677k> m134840d(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws IOException {
        FileExtension fileExtension;
        C3710t0<C3677k> c3710t0M134842f;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            C33735f.m136624a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            c3710t0M134842f = m134842f(str, inputStream, str3);
        } else {
            C33735f.m136624a("Received json response.");
            fileExtension = FileExtension.JSON;
            c3710t0M134842f = m134841e(str, inputStream, str3);
        }
        if (str3 != null && c3710t0M134842f.m9575b() != null) {
            this.f127569a.m134835f(str, fileExtension);
        }
        return c3710t0M134842f;
    }

    @NonNull
    /* renamed from: e */
    public final C3710t0<C3677k> m134841e(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        return str2 == null ? C3717x.m9624u(inputStream, null) : C3717x.m9624u(new FileInputStream(this.f127569a.m134836g(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    @NonNull
    /* renamed from: f */
    public final C3710t0<C3677k> m134842f(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        return str2 == null ? C3717x.m9598L(new ZipInputStream(inputStream), null) : C3717x.m9598L(new ZipInputStream(new FileInputStream(this.f127569a.m134836g(str, inputStream, FileExtension.ZIP))), str);
    }

    public C33203g(@NonNull C33202f c33202f, @NonNull InterfaceC33201e interfaceC33201e) {
        this.f127569a = c33202f;
        this.f127570b = interfaceC33201e;
    }

    @NonNull
    @WorkerThread
    /* renamed from: c */
    public C3710t0<C3677k> m134839c(@NonNull String str, @Nullable String str2) {
        C3677k c3677kM134837a = m134837a(str, str2);
        if (c3677kM134837a != null) {
            return new C3710t0<>(c3677kM134837a);
        }
        C33735f.m136624a("Animation for " + str + " not found in cache. Fetching from network.");
        return m134838b(str, str2);
    }
}
