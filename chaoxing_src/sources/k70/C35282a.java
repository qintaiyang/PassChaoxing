package k70;

import android.net.Uri;
import j70.InterfaceC35084a;
import java.io.InputStream;
import master.flame.danmaku.danmaku.loader.IllegalDataException;
import p70.C38953b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35282a implements InterfaceC35084a {

    /* renamed from: b */
    public static volatile C35282a f133262b;

    /* renamed from: a */
    public C38953b f133263a;

    /* renamed from: c */
    public static InterfaceC35084a m140431c() {
        if (f133262b == null) {
            synchronized (C35282a.class) {
                try {
                    if (f133262b == null) {
                        f133262b = new C35282a();
                    }
                } finally {
                }
            }
        }
        return f133262b;
    }

    @Override // j70.InterfaceC35084a
    /* renamed from: a */
    public void mo139149a(InputStream inputStream) throws IllegalDataException {
        try {
            this.f133263a = new C38953b(inputStream);
        } catch (Exception e11) {
            throw new IllegalDataException(e11);
        }
    }

    @Override // j70.InterfaceC35084a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C38953b getDataSource() {
        return this.f133263a;
    }

    @Override // j70.InterfaceC35084a
    public void load(String str) throws IllegalDataException {
        try {
            this.f133263a = new C38953b(Uri.parse(str));
        } catch (Exception e11) {
            throw new IllegalDataException(e11);
        }
    }
}
