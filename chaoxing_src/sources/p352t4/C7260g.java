package p352t4;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.g1;
import okio.m;
import okio.s0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7260g extends RequestBody {

    /* renamed from: f */
    public static final int f22762f = 1048576;

    /* renamed from: a */
    public final Context f22763a;

    /* renamed from: b */
    public final Uri f22764b;

    /* renamed from: c */
    public final File f22765c;

    /* renamed from: d */
    public final byte[] f22766d;

    /* renamed from: e */
    public final MediaType f22767e;

    public C7260g(@NonNull Context context, @NonNull Uri uri, @Nullable String mimeType) {
        this.f22763a = context.getApplicationContext();
        this.f22764b = uri;
        this.f22767e = mimeType != null ? MediaType.parse(mimeType) : null;
        this.f22765c = null;
        this.f22766d = null;
    }

    public long contentLength() throws IOException {
        try {
            if (this.f22764b == null) {
                File file = this.f22765c;
                return file != null ? file.length() : this.f22766d.length;
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f22763a.getContentResolver().openFileDescriptor(this.f22764b, "r");
            try {
                long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                parcelFileDescriptorOpenFileDescriptor.close();
                return statSize;
            } finally {
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return super.contentLength();
        }
    }

    public MediaType contentType() {
        return this.f22767e;
    }

    public void writeTo(@NonNull m sink) throws IOException {
        g1 g1VarU = s0.u(this.f22764b != null ? this.f22763a.getContentResolver().openInputStream(this.f22764b) : this.f22765c != null ? new FileInputStream(this.f22765c) : new ByteArrayInputStream(this.f22766d));
        while (g1VarU.read(sink.getBuffer(), PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) != -1) {
            try {
                sink.flush();
            } catch (Throwable th) {
                if (g1VarU != null) {
                    try {
                        g1VarU.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        g1VarU.close();
    }

    public C7260g(@NonNull File file, @Nullable String mimeType) {
        this.f22765c = file;
        this.f22767e = mimeType != null ? MediaType.parse(mimeType) : null;
        this.f22763a = null;
        this.f22764b = null;
        this.f22766d = null;
    }

    public C7260g(@NonNull byte[] bytes, @Nullable String mimeType) {
        this.f22766d = bytes;
        this.f22767e = mimeType != null ? MediaType.parse(mimeType) : null;
        this.f22763a = null;
        this.f22764b = null;
        this.f22765c = null;
    }
}
