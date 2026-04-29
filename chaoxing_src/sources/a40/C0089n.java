package a40;

import androidx.annotation.NonNull;
import io.noties.markwon.InterfaceC34313m;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0089n extends AbstractC0088m {

    /* renamed from: a */
    public final Collection<String> f287a;

    @NonNull
    /* renamed from: d */
    public static C0089n m347d(@NonNull String str) {
        return new C0089n(Collections.singleton(str));
    }

    @NonNull
    /* renamed from: e */
    public static C0089n m348e(@NonNull String... strArr) {
        return new C0089n(Arrays.asList(strArr));
    }

    @Override // a40.AbstractC0088m
    @NonNull
    /* renamed from: b */
    public Collection<String> mo346b() {
        return this.f287a;
    }

    public C0089n(Collection<String> collection) {
        this.f287a = collection;
    }

    @Override // a40.AbstractC0088m
    /* renamed from: a */
    public void mo345a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f interfaceC0081f) {
    }
}
