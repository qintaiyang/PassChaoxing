package p956t4;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40164g extends RequestBody {

    /* renamed from: f */
    public static final int f146421f = 1048576;

    /* renamed from: a */
    public final Context f146422a;

    /* renamed from: b */
    public final Uri f146423b;

    /* renamed from: c */
    public final File f146424c;

    /* renamed from: d */
    public final byte[] f146425d;

    /* renamed from: e */
    public final MediaType f146426e;

    public C40164g(@NonNull Context context, @NonNull Uri uri, @Nullable String mimeType) {
        this.f146422a = context.getApplicationContext();
        this.f146423b = uri;
        this.f146426e = mimeType != null ? MediaType.parse(mimeType) : null;
        this.f146424c = null;
        this.f146425d = null;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        try {
            if (this.f146423b == null) {
                File file = this.f146424c;
                return file != null ? file.length() : this.f146425d.length;
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f146422a.getContentResolver().openFileDescriptor(this.f146423b, "r");
            try {
                long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                parcelFileDescriptorOpenFileDescriptor.close();
                return statSize;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return super.contentLength();
        }
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.f146426e;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NonNull InterfaceC38226m sink) throws IOException {
        InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(this.f146423b != null ? this.f146422a.getContentResolver().openInputStream(this.f146423b) : this.f146424c != null ? new FileInputStream(this.f146424c) : new ByteArrayInputStream(this.f146425d));
        while (interfaceC38198g1M157786u.read(sink.getBuffer(), 1048576L) != -1) {
            try {
                sink.flush();
            } catch (Throwable th2) {
                if (interfaceC38198g1M157786u != null) {
                    try {
                        interfaceC38198g1M157786u.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
        interfaceC38198g1M157786u.close();
    }

    public C40164g(@NonNull File file, @Nullable String mimeType) {
        this.f146424c = file;
        this.f146426e = mimeType != null ? MediaType.parse(mimeType) : null;
        this.f146422a = null;
        this.f146423b = null;
        this.f146425d = null;
    }

    public C40164g(@NonNull byte[] bytes, @Nullable String mimeType) {
        this.f146425d = bytes;
        this.f146426e = mimeType != null ? MediaType.parse(mimeType) : null;
        this.f146422a = null;
        this.f146423b = null;
        this.f146424c = null;
    }
}
