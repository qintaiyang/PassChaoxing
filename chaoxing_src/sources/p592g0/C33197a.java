package p592g0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p641i0.C33735f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: g0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33197a implements InterfaceC33199c {

    /* renamed from: a */
    @NonNull
    public final HttpURLConnection f127567a;

    @Override // p592g0.InterfaceC33199c
    public boolean isSuccessful() {
        try {
            return this.f127567a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p592g0.InterfaceC33199c
    @NonNull
    /* renamed from: W */
    public InputStream mo134827W() throws IOException {
        return this.f127567a.getInputStream();
    }

    /* renamed from: a */
    public final String m134828a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f127567a.disconnect();
    }

    @Override // p592g0.InterfaceC33199c
    @Nullable
    public String contentType() {
        return this.f127567a.getContentType();
    }

    public C33197a(@NonNull HttpURLConnection httpURLConnection) {
        this.f127567a = httpURLConnection;
    }

    @Override // p592g0.InterfaceC33199c
    @Nullable
    public String error() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f127567a.getURL() + ". Failed with " + this.f127567a.getResponseCode() + "\n" + m134828a(this.f127567a);
        } catch (IOException e11) {
            C33735f.m136629f("get error failed ", e11);
            return e11.getMessage();
        }
    }
}
