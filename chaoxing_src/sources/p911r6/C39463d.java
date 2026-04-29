package p911r6;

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
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import p006a5.C0092b;
import p941s4.C39982d;
import p941s4.C39983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39463d extends RequestBody {

    /* renamed from: f */
    public static final int f143200f = 2048;

    /* renamed from: a */
    public final AiAgentFile f143201a;

    /* renamed from: b */
    public final InterfaceC39465f f143202b;

    /* renamed from: c */
    public final ContentResolver f143203c;

    /* renamed from: d */
    public final Handler f143204d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public final long f143205e;

    /* renamed from: a */
    public static /* synthetic */ void m160257a(C39463d c39463d, long j11, long j12) {
        InterfaceC39465f interfaceC39465f = c39463d.f143202b;
        if (interfaceC39465f != null) {
            try {
                interfaceC39465f.mo5282a(j11, j12, j11 == j12);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.f143205e;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        String mimeType = this.f143201a.getMimeType();
        if (TextUtils.isEmpty(mimeType)) {
            mimeType = C39983e.m162612e(C39982d.m162594c(this.f143201a.getName()));
            if (TextUtils.isEmpty(mimeType)) {
                mimeType = "application/octet-stream";
            }
        }
        return MediaType.parse(mimeType);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NonNull InterfaceC38226m bufferedSink) throws IOException {
        try {
            InputStream inputStreamOpenInputStream = this.f143203c.openInputStream(Uri.parse(this.f143201a.getLocalUri()));
            try {
                InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(inputStreamOpenInputStream);
                try {
                    C38223l c38223l = new C38223l();
                    final long jContentLength = contentLength();
                    long j11 = 0;
                    while (true) {
                        long j12 = interfaceC38198g1M157786u.read(c38223l, 2048L);
                        if (j12 == -1) {
                            break;
                        }
                        bufferedSink.write(c38223l, j12);
                        final long j13 = j12 + j11;
                        this.f143204d.post(new Runnable() { // from class: r6.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                C39463d.m160257a(this.f143197a, j13, jContentLength);
                            }
                        });
                        j11 = j13;
                    }
                    interfaceC38198g1M157786u.close();
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C39463d(AiAgentFile file, InterfaceC39465f listener) throws Exception {
        this.f143201a = file;
        this.f143202b = listener;
        ContentResolver contentResolver = C0092b.m378f().m385g().getContentResolver();
        this.f143203c = contentResolver;
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(file.getLocalUri()));
        Objects.requireNonNull(inputStreamOpenInputStream);
        this.f143205e = inputStreamOpenInputStream.available();
        inputStreamOpenInputStream.close();
    }
}
