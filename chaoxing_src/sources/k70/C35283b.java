package k70;

import j70.InterfaceC35084a;
import java.io.InputStream;
import master.flame.danmaku.danmaku.loader.IllegalDataException;
import p70.C38952a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35283b implements InterfaceC35084a {

    /* renamed from: b */
    public static C35283b f133264b;

    /* renamed from: a */
    public C38952a f133265a;

    /* renamed from: c */
    public static C35283b m140433c() {
        if (f133264b == null) {
            f133264b = new C35283b();
        }
        return f133264b;
    }

    @Override // j70.InterfaceC35084a
    /* renamed from: a */
    public void mo139149a(InputStream inputStream) {
        this.f133265a = new C38952a(inputStream);
    }

    @Override // j70.InterfaceC35084a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C38952a getDataSource() {
        return this.f133265a;
    }

    @Override // j70.InterfaceC35084a
    public void load(String str) throws IllegalDataException {
        try {
            this.f133265a = new C38952a(str);
        } catch (Exception e11) {
            throw new IllegalDataException(e11);
        }
    }
}
