package a40;

import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import io.noties.markwon.InterfaceC34313m;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0088m {
    /* renamed from: a */
    public abstract void mo345a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f interfaceC0081f);

    @NonNull
    /* renamed from: b */
    public abstract Collection<String> mo346b();

    /* renamed from: c */
    public static void m344c(@NonNull InterfaceC34313m interfaceC34313m, @NonNull AbstractC0085j abstractC0085j, @NonNull InterfaceC0081f.a aVar) {
        for (InterfaceC0081f.a aVar2 : aVar.mo305b()) {
            if (aVar2.isClosed()) {
                AbstractC0088m abstractC0088mMo335b = abstractC0085j.mo335b(aVar2.name());
                if (abstractC0088mMo335b != null) {
                    abstractC0088mMo335b.mo345a(interfaceC34313m, abstractC0085j, aVar2);
                } else {
                    m344c(interfaceC34313m, abstractC0085j, aVar2);
                }
            }
        }
    }
}
