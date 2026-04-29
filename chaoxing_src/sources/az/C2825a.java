package az;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import bz.C3035a;
import com.liulishuo.okdownload.core.file.InterfaceC28846c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: az.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2825a implements InterfaceC28846c {

    /* renamed from: a */
    @NonNull
    public final InterfaceC2826b f2785a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: az.a$a */
    public static class a implements InterfaceC28846c.a {

        /* renamed from: a */
        @NonNull
        public final C3035a.f f2786a;

        @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c.a
        /* renamed from: c */
        public boolean mo3043c() {
            return true;
        }

        @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c.a
        /* renamed from: a */
        public InterfaceC28846c mo3041a(Context context, Uri uri, int i11) throws FileNotFoundException {
            if (uri == null) {
                throw new FileNotFoundException("file is null");
            }
            if (!"file".equals(uri.getScheme())) {
                throw new FileNotFoundException("filedownloader supports file schema only");
            }
            String path = uri.getPath();
            if (path != null) {
                return mo3042b(context, new File(path), i11);
            }
            throw new FileNotFoundException("file path is null");
        }

        @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c.a
        /* renamed from: b */
        public InterfaceC28846c mo3042b(Context context, File file, int i11) throws FileNotFoundException {
            if (file == null) {
                throw new FileNotFoundException("file is null");
            }
            try {
                return new C2825a(this.f2786a.m4783b(file));
            } catch (IOException e11) {
                throw new FileNotFoundException("create filedownloader output stream error: " + e11.getMessage());
            }
        }

        public a(@NonNull C3035a.f fVar) {
            this.f2786a = fVar;
        }
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    /* renamed from: a */
    public void mo3039a(long j11) throws IOException {
        try {
            this.f2785a.m3044a(j11);
        } catch (IllegalAccessException e11) {
            throw new IOException("illegal access", e11);
        }
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    /* renamed from: b */
    public void mo3040b() throws IOException {
        this.f2785a.m3045b();
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    public void close() throws IOException {
        this.f2785a.close();
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    public void seek(long j11) throws IOException {
        try {
            this.f2785a.seek(j11);
        } catch (IllegalAccessException e11) {
            throw new IOException("illegal access", e11);
        }
    }

    @Override // com.liulishuo.okdownload.core.file.InterfaceC28846c
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f2785a.write(bArr, i11, i12);
    }

    public C2825a(@NonNull InterfaceC2826b interfaceC2826b) {
        this.f2785a = interfaceC2826b;
    }
}
