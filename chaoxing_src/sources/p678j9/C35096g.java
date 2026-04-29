package p678j9;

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
/* renamed from: j9.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35096g extends RequestBody {

    /* renamed from: f */
    public static final int f132642f = 1048576;

    /* renamed from: a */
    public final Context f132643a;

    /* renamed from: b */
    public final Uri f132644b;

    /* renamed from: c */
    public final File f132645c;

    /* renamed from: d */
    public final byte[] f132646d;

    /* renamed from: e */
    public final MediaType f132647e;

    public C35096g(@NonNull Context context, @NonNull Uri uri, @Nullable String str) {
        this.f132643a = context.getApplicationContext();
        this.f132644b = uri;
        this.f132647e = str != null ? MediaType.parse(str) : null;
        this.f132645c = null;
        this.f132646d = null;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        try {
            if (this.f132644b == null) {
                File file = this.f132645c;
                return file != null ? file.length() : this.f132646d.length;
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f132643a.getContentResolver().openFileDescriptor(this.f132644b, "r");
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
        return this.f132647e;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NonNull InterfaceC38226m interfaceC38226m) throws IOException {
        InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(this.f132644b != null ? this.f132643a.getContentResolver().openInputStream(this.f132644b) : this.f132645c != null ? new FileInputStream(this.f132645c) : new ByteArrayInputStream(this.f132646d));
        while (interfaceC38198g1M157786u.read(interfaceC38226m.getBuffer(), 1048576L) != -1) {
            try {
                interfaceC38226m.flush();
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

    public C35096g(@NonNull File file, @Nullable String str) {
        this.f132645c = file;
        this.f132647e = str != null ? MediaType.parse(str) : null;
        this.f132643a = null;
        this.f132644b = null;
        this.f132646d = null;
    }

    public C35096g(@NonNull byte[] bArr, @Nullable String str) {
        this.f132646d = bArr;
        this.f132647e = str != null ? MediaType.parse(str) : null;
        this.f132643a = null;
        this.f132644b = null;
        this.f132645c = null;
    }
}
