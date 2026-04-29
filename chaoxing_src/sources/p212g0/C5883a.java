package p212g0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p232i0.C6002f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: g0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5883a implements InterfaceC5885c {

    /* renamed from: a */
    @NonNull
    public final HttpURLConnection f18502a;

    @Override // p212g0.InterfaceC5885c
    public boolean isSuccessful() {
        try {
            return this.f18502a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p212g0.InterfaceC5885c
    @NonNull
    /* renamed from: W */
    public InputStream mo19873W() throws IOException {
        return this.f18502a.getInputStream();
    }

    /* renamed from: a */
    public final String m19874a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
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
        return sb.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18502a.disconnect();
    }

    @Override // p212g0.InterfaceC5885c
    @Nullable
    public String contentType() {
        return this.f18502a.getContentType();
    }

    public C5883a(@NonNull HttpURLConnection httpURLConnection) {
        this.f18502a = httpURLConnection;
    }

    @Override // p212g0.InterfaceC5885c
    @Nullable
    public String error() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f18502a.getURL() + ". Failed with " + this.f18502a.getResponseCode() + "\n" + m19874a(this.f18502a);
        } catch (IOException e10) {
            C6002f.m20200f("get error failed ", e10);
            return e10.getMessage();
        }
    }
}
