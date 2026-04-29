package p849p3;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38900x<Data> implements InterfaceC38890n<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f141884b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a */
    public final InterfaceC38890n<C38883g, Data> f141885a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.x$a */
    public static class a implements InterfaceC38891o<Uri, InputStream> {
        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Uri, InputStream> mo105584b(C38894r c38894r) {
            return new C38900x(c38894r.m158826d(C38883g.class, InputStream.class));
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        return this.f141885a.mo105579a(new C38883g(uri.toString()), i11, i12, c37615e);
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Uri uri) {
        return f141884b.contains(uri.getScheme());
    }

    public C38900x(InterfaceC38890n<C38883g, Data> interfaceC38890n) {
        this.f141885a = interfaceC38890n;
    }
}
