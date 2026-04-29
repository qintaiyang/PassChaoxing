package p902qy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bz.C3035a;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.C28859l;
import com.liulishuo.okdownload.InterfaceC28855h;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39348a implements InterfaceC28831a, InterfaceC28831a.a {

    /* renamed from: f */
    public static final String f143084f = "DownloadConnectionAdapter";

    /* renamed from: b */
    @NonNull
    public final InterfaceC39349b f143085b;

    /* renamed from: c */
    @NonNull
    public final InterfaceC28855h f143086c;

    /* renamed from: d */
    @Nullable
    public C39348a f143087d;

    /* renamed from: e */
    @NonNull
    public String f143088e = "GET";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qy.a$a */
    public static class a implements InterfaceC28831a.b {

        /* renamed from: a */
        @NonNull
        public final C3035a.b f143089a;

        @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.b
        public InterfaceC28831a create(String str) throws IOException {
            return new C39348a(this.f143089a.create(str), new b());
        }

        public a(@NonNull C3035a.b bVar) {
            this.f143089a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qy.a$b */
    public static final class b implements InterfaceC28855h {

        /* renamed from: a */
        public String f143090a;

        @Override // com.liulishuo.okdownload.InterfaceC28855h
        @Nullable
        /* renamed from: a */
        public String mo115114a() {
            return this.f143090a;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28855h
        /* renamed from: b */
        public void mo115115b(InterfaceC28831a interfaceC28831a, InterfaceC28831a.a aVar, Map<String, List<String>> map) throws IOException {
            if (interfaceC28831a instanceof C39348a) {
                C39348a c39348a = (C39348a) interfaceC28831a;
                String str = c39348a.f143088e;
                int responseCode = aVar.getResponseCode();
                int i11 = 0;
                C39348a c39348a2 = null;
                while (C28859l.m115347b(responseCode)) {
                    interfaceC28831a.release();
                    i11++;
                    if (i11 > 10) {
                        throw new ProtocolException("Too many redirect requests: " + i11);
                    }
                    this.f143090a = C28859l.m115346a(aVar, responseCode);
                    interfaceC28831a = C28856i.m115325l().m115328c().create(this.f143090a);
                    if (!(interfaceC28831a instanceof C39348a)) {
                        this.f143090a = null;
                        throw new InvalidClassException("The connection factory is customized, but now the factory creates a inconsistent connection: " + interfaceC28831a.getClass().getCanonicalName());
                    }
                    C28829c.m115068b(map, interfaceC28831a);
                    interfaceC28831a.mo115100d(str);
                    c39348a2 = (C39348a) interfaceC28831a;
                    C28829c.m115075i(C39348a.f143084f, "connect redirect location with method: " + str);
                    c39348a2.f143085b.execute();
                    responseCode = c39348a2.getResponseCode();
                }
                if (c39348a2 == null || this.f143090a == null) {
                    return;
                }
                c39348a.f143087d = c39348a2;
            }
        }
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    /* renamed from: a */
    public String mo115097a() {
        return this.f143086c.mo115114a();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public void addHeader(String str, String str2) {
        this.f143085b.addHeader(str, str2);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    @Nullable
    /* renamed from: b */
    public Map<String, List<String>> mo115098b() {
        C39348a c39348a = this.f143087d;
        return c39348a != null ? c39348a.mo115098b() : this.f143085b.mo160091b();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    @Nullable
    /* renamed from: c */
    public String mo115099c(String str) {
        C39348a c39348a = this.f143087d;
        return c39348a != null ? c39348a.mo115099c(str) : this.f143085b.mo160092c(str);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: d */
    public boolean mo115100d(@NonNull String str) throws ProtocolException {
        this.f143088e = str;
        return this.f143085b.mo160093d(str);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: e */
    public Map<String, List<String>> mo115101e() {
        return this.f143085b.mo160094e();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: f */
    public String mo115102f(String str) {
        return "unknown";
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    public InputStream getInputStream() throws IOException {
        C39348a c39348a = this.f143087d;
        return c39348a != null ? c39348a.getInputStream() : this.f143085b.getInputStream();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    public int getResponseCode() throws IOException {
        C39348a c39348a = this.f143087d;
        return c39348a != null ? c39348a.getResponseCode() : this.f143085b.getResponseCode();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public void release() {
        C39348a c39348a = this.f143087d;
        if (c39348a != null) {
            c39348a.release();
        } else {
            this.f143085b.mo160090a();
        }
    }

    public C39348a(@NonNull InterfaceC39349b interfaceC39349b, @NonNull InterfaceC28855h interfaceC28855h) {
        this.f143085b = interfaceC39349b;
        this.f143086c = interfaceC28855h;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public InterfaceC28831a.a execute() throws IOException {
        Map<String, List<String>> mapMo115101e = mo115101e();
        this.f143085b.execute();
        this.f143086c.mo115115b(this, this, mapMo115101e);
        return this;
    }
}
