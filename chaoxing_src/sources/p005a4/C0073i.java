package p005a4;

import com.bumptech.glide.load.DataSource;
import p005a4.C0074j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a4.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0073i<R> implements InterfaceC0071g<R> {

    /* renamed from: a */
    public final C0074j.a f237a;

    /* renamed from: b */
    public C0074j<R> f238b;

    @Override // p005a4.InterfaceC0071g
    /* renamed from: a */
    public InterfaceC0070f<R> mo255a(DataSource dataSource, boolean z11) {
        if (dataSource == DataSource.MEMORY_CACHE || !z11) {
            return C0069e.m263b();
        }
        if (this.f238b == null) {
            this.f238b = new C0074j<>(this.f237a);
        }
        return this.f238b;
    }

    public C0073i(C0074j.a aVar) {
        this.f237a = aVar;
    }
}
