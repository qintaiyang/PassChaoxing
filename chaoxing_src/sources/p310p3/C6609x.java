package p310p3;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6609x<Data> implements InterfaceC6599n<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f19984b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a */
    public final InterfaceC6599n<C6592g, Data> f19985a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.x$a */
    public static class a implements InterfaceC6600o<Uri, InputStream> {
        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Uri, InputStream> mo21650b(C6603r c6603r) {
            return new C6609x(c6603r.m21720d(C6592g.class, InputStream.class));
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        return this.f19985a.mo21645a(new C6592g(uri.toString()), i9, i10, c6226e);
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull Uri uri) {
        return f19984b.contains(uri.getScheme());
    }

    public C6609x(InterfaceC6599n<C6592g, Data> interfaceC6599n) {
        this.f19985a = interfaceC6599n;
    }
}
