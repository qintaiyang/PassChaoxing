package p590fz;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.dispatcher.C28833a;
import com.liulishuo.okdownload.core.download.RunnableC28840f;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.file.C28849f;
import java.io.IOException;
import java.io.InputStream;
import p590fz.InterfaceC33193c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33192b implements InterfaceC33193c.b {

    /* renamed from: a */
    public final InputStream f127557a;

    /* renamed from: b */
    public final byte[] f127558b;

    /* renamed from: c */
    public final C28849f f127559c;

    /* renamed from: d */
    public final int f127560d;

    /* renamed from: e */
    public final C28854g f127561e;

    /* renamed from: f */
    public final C28833a f127562f = C28856i.m115325l().m115327b();

    public C33192b(int i11, @NonNull InputStream inputStream, @NonNull C28849f c28849f, C28854g c28854g) {
        this.f127560d = i11;
        this.f127557a = inputStream;
        this.f127558b = new byte[c28854g.m115268C()];
        this.f127559c = c28849f;
        this.f127561e = c28854g;
    }

    @Override // p590fz.InterfaceC33193c.b
    /* renamed from: a */
    public long mo134824a(RunnableC28840f runnableC28840f) throws IOException {
        if (!runnableC28840f.getCache().m115193g()) {
            C28856i.m115325l().m115331f().m115212g(runnableC28840f.getTask());
            int i11 = this.f127557a.read(this.f127558b);
            if (i11 == -1) {
                return i11;
            }
            this.f127559c.m115255y(this.f127560d, this.f127558b, i11);
            long j11 = i11;
            runnableC28840f.increaseCallbackBytes(j11);
            if (this.f127562f.m115120e(this.f127561e)) {
                runnableC28840f.flushNoCallbackIncreaseBytes();
            }
            return j11;
        }
        throw InterruptException.SIGNAL;
    }
}
