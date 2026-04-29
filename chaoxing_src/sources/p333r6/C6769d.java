package p333r6;

import a5.b;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiAgentFile;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.g1;
import okio.l;
import okio.m;
import okio.s0;
import p342s4.C7182d;
import p342s4.C7183e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6769d extends RequestBody {

    /* renamed from: f */
    public static final int f20333f = 2048;

    /* renamed from: a */
    public final AiAgentFile f20334a;

    /* renamed from: b */
    public final InterfaceC6771f f20335b;

    /* renamed from: c */
    public final ContentResolver f20336c;

    /* renamed from: d */
    public final Handler f20337d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public final long f20338e;

    /* renamed from: a */
    public static /* synthetic */ void m22202a(C6769d c6769d, long j9, long j10) {
        InterfaceC6771f interfaceC6771f = c6769d.f20335b;
        if (interfaceC6771f != null) {
            try {
                interfaceC6771f.mo2212a(j9, j10, j9 == j10);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public long contentLength() throws IOException {
        return this.f20338e;
    }

    public MediaType contentType() {
        String mimeType = this.f20334a.getMimeType();
        if (TextUtils.isEmpty(mimeType)) {
            mimeType = C7183e.m24100e(C7182d.m24082c(this.f20334a.getName()));
            if (TextUtils.isEmpty(mimeType)) {
                mimeType = "application/octet-stream";
            }
        }
        return MediaType.parse(mimeType);
    }

    public void writeTo(@NonNull m bufferedSink) throws IOException {
        try {
            InputStream inputStreamOpenInputStream = this.f20336c.openInputStream(Uri.parse(this.f20334a.getLocalUri()));
            try {
                g1 g1VarU = s0.u(inputStreamOpenInputStream);
                try {
                    l lVar = new l();
                    final long jContentLength = contentLength();
                    long j9 = 0;
                    while (true) {
                        long j10 = g1VarU.read(lVar, 2048L);
                        if (j10 == -1) {
                            break;
                        }
                        bufferedSink.write(lVar, j10);
                        final long j11 = j10 + j9;
                        this.f20337d.post(new Runnable() { // from class: r6.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                C6769d.m22202a(this.f20330a, j11, jContentLength);
                            }
                        });
                        j9 = j11;
                    }
                    g1VarU.close();
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public C6769d(AiAgentFile file, InterfaceC6771f listener) throws Exception {
        this.f20334a = file;
        this.f20335b = listener;
        ContentResolver contentResolver = b.f().g().getContentResolver();
        this.f20336c = contentResolver;
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(file.getLocalUri()));
        Objects.requireNonNull(inputStreamOpenInputStream);
        this.f20338e = inputStreamOpenInputStream.available();
        inputStreamOpenInputStream.close();
    }
}
