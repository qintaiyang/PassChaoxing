package p70;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import o70.InterfaceC38111b;
import org.json.JSONArray;
import org.json.JSONException;
import s70.C40024b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38953b implements InterfaceC38111b<JSONArray> {

    /* renamed from: d */
    public JSONArray f141924d;

    /* renamed from: e */
    public InputStream f141925e;

    public C38953b(String str) throws JSONException {
        m158918c(str);
    }

    @Override // o70.InterfaceC38111b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONArray data() {
        return this.f141924d;
    }

    /* renamed from: b */
    public final void m158917b(InputStream inputStream) throws JSONException {
        if (inputStream == null) {
            throw new NullPointerException("input stream cannot be null!");
        }
        this.f141925e = inputStream;
        m158918c(C40024b.m162715d(inputStream));
    }

    @Override // o70.InterfaceC38111b
    public void release() throws IOException {
        C40024b.m162712a(this.f141925e);
        this.f141925e = null;
        this.f141924d = null;
    }

    public C38953b(InputStream inputStream) throws JSONException {
        m158917b(inputStream);
    }

    /* renamed from: c */
    public final void m158918c(String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            this.f141924d = new JSONArray(str);
        }
    }

    public C38953b(URL url) throws JSONException, IOException {
        this(url.openStream());
    }

    public C38953b(File file) throws JSONException, FileNotFoundException {
        m158917b(new FileInputStream(file));
    }

    public C38953b(Uri uri) throws JSONException, IOException {
        String scheme = uri.getScheme();
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            if ("file".equalsIgnoreCase(scheme)) {
                m158917b(new FileInputStream(uri.getPath()));
                return;
            }
            return;
        }
        m158917b(new URL(uri.getPath()).openStream());
    }
}
