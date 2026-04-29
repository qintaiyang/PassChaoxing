package p212g0;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.C3185t0;
import com.airbnb.lottie.C3192x;
import com.airbnb.lottie.network.FileExtension;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import p232i0.C6002f;
import p342s4.C7183e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: g0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5889g {

    /* renamed from: a */
    @NonNull
    public final C5888f f18504a;

    /* renamed from: b */
    @NonNull
    public final InterfaceC5887e f18505b;

    @Nullable
    @WorkerThread
    /* renamed from: a */
    public final C3152k m19883a(@NonNull String str, @Nullable String str2) {
        Pair<FileExtension, InputStream> pairM19878b;
        if (str2 == null || (pairM19878b = this.f18504a.m19878b(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairM19878b.first;
        InputStream inputStream = (InputStream) pairM19878b.second;
        C3185t0<C3152k> c3185t0M6310L = fileExtension == FileExtension.ZIP ? C3192x.m6310L(new ZipInputStream(inputStream), str) : C3192x.m6336u(inputStream, str);
        if (c3185t0M6310L.m6287b() != null) {
            return c3185t0M6310L.m6287b();
        }
        return null;
    }

    @NonNull
    @WorkerThread
    /* renamed from: b */
    public final C3185t0<C3152k> m19884b(@NonNull String str, @Nullable String str2) throws IOException {
        C3185t0<C3152k> c3185t0;
        C6002f.m20195a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC5885c interfaceC5885cMo19875a = this.f18505b.mo19875a(str);
                if (interfaceC5885cMo19875a.isSuccessful()) {
                    c3185t0 = m19886d(str, interfaceC5885cMo19875a.mo19873W(), interfaceC5885cMo19875a.contentType(), str2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Completed fetch from network. Success: ");
                    sb.append(c3185t0.m6287b() != null);
                    C6002f.m20195a(sb.toString());
                } else {
                    c3185t0 = new C3185t0<>(new IllegalArgumentException(interfaceC5885cMo19875a.error()));
                }
                try {
                    interfaceC5885cMo19875a.close();
                    return c3185t0;
                } catch (IOException e10) {
                    C6002f.m20200f("LottieFetchResult close failed ", e10);
                    return c3185t0;
                }
            } catch (Exception e11) {
                C3185t0<C3152k> c3185t02 = new C3185t0<>(e11);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e12) {
                        C6002f.m20200f("LottieFetchResult close failed ", e12);
                    }
                }
                return c3185t02;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e13) {
                    C6002f.m20200f("LottieFetchResult close failed ", e13);
                }
            }
            throw th;
        }
    }

    @NonNull
    /* renamed from: d */
    public final C3185t0<C3152k> m19886d(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws IOException {
        FileExtension fileExtension;
        C3185t0<C3152k> c3185t0M19888f;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains(C7183e.f22595w) || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            C6002f.m20195a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            c3185t0M19888f = m19888f(str, inputStream, str3);
        } else {
            C6002f.m20195a("Received json response.");
            fileExtension = FileExtension.JSON;
            c3185t0M19888f = m19887e(str, inputStream, str3);
        }
        if (str3 != null && c3185t0M19888f.m6287b() != null) {
            this.f18504a.m19881f(str, fileExtension);
        }
        return c3185t0M19888f;
    }

    @NonNull
    /* renamed from: e */
    public final C3185t0<C3152k> m19887e(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        return str2 == null ? C3192x.m6336u(inputStream, null) : C3192x.m6336u(new FileInputStream(this.f18504a.m19882g(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    @NonNull
    /* renamed from: f */
    public final C3185t0<C3152k> m19888f(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        return str2 == null ? C3192x.m6310L(new ZipInputStream(inputStream), null) : C3192x.m6310L(new ZipInputStream(new FileInputStream(this.f18504a.m19882g(str, inputStream, FileExtension.ZIP))), str);
    }

    public C5889g(@NonNull C5888f c5888f, @NonNull InterfaceC5887e interfaceC5887e) {
        this.f18504a = c5888f;
        this.f18505b = interfaceC5887e;
    }

    @NonNull
    @WorkerThread
    /* renamed from: c */
    public C3185t0<C3152k> m19885c(@NonNull String str, @Nullable String str2) {
        C3152k c3152kM19883a = m19883a(str, str2);
        if (c3152kM19883a != null) {
            return new C3185t0<>(c3152kM19883a);
        }
        C6002f.m20195a("Animation for " + str + " not found in cache. Fetching from network.");
        return m19884b(str, str2);
    }
}
