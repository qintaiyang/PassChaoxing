package p70;

import android.net.Uri;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import o70.InterfaceC38111b;
import s70.C40024b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: p70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38952a implements InterfaceC38111b<InputStream> {

    /* renamed from: d */
    public InputStream f141923d;

    public C38952a(String str) {
        m158913b(new File(str));
    }

    @Override // o70.InterfaceC38111b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InputStream data() {
        return this.f141923d;
    }

    /* renamed from: b */
    public void m158913b(File file) {
        try {
            this.f141923d = new BufferedInputStream(new FileInputStream(file));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public void m158914c(Uri uri) {
        try {
            URL url = new URL(uri.getPath());
            NBSInstrumentation.openConnection(url.openConnection());
            this.f141923d = new BufferedInputStream(url.openStream());
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    @Override // o70.InterfaceC38111b
    public void release() throws IOException {
        C40024b.m162712a(this.f141923d);
        this.f141923d = null;
    }

    public C38952a(Uri uri) {
        m158915d(uri);
    }

    /* renamed from: d */
    public void m158915d(Uri uri) {
        String scheme = uri.getScheme();
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            if ("file".equalsIgnoreCase(scheme)) {
                m158913b(new File(uri.getPath()));
                return;
            }
            return;
        }
        m158914c(uri);
    }

    public C38952a(File file) {
        m158913b(file);
    }

    public C38952a(InputStream inputStream) {
        this.f141923d = inputStream;
    }
}
