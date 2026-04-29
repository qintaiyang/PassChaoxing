package p872q3;

import androidx.annotation.NonNull;
import java.io.InputStream;
import java.net.URL;
import p758m3.C37615e;
import p849p3.C38883g;
import p849p3.C38894r;
import p849p3.InterfaceC38890n;
import p849p3.InterfaceC38891o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39183i implements InterfaceC38890n<URL, InputStream> {

    /* renamed from: a */
    public final InterfaceC38890n<C38883g, InputStream> f142475a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.i$a */
    public static class a implements InterfaceC38891o<URL, InputStream> {
        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<URL, InputStream> mo105584b(C38894r c38894r) {
            return new C39183i(c38894r.m158826d(C38883g.class, InputStream.class));
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull URL url) {
        return true;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<InputStream> mo105579a(@NonNull URL url, int i11, int i12, @NonNull C37615e c37615e) {
        return this.f142475a.mo105579a(new C38883g(url), i11, i12, c37615e);
    }

    public C39183i(InterfaceC38890n<C38883g, InputStream> interfaceC38890n) {
        this.f142475a = interfaceC38890n;
    }
}
