package kotlinx.coroutines.internal;

import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC36799c3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37032a1 {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC35450i f137177a;

    /* renamed from: b */
    @NotNull
    public final Object[] f137178b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC36799c3<Object>[] f137179c;

    /* renamed from: d */
    public int f137180d;

    /* renamed from: a */
    public final void m152435a(@NotNull InterfaceC36799c3<?> interfaceC36799c3, @Nullable Object obj) {
        Object[] objArr = this.f137178b;
        int i11 = this.f137180d;
        objArr[i11] = obj;
        InterfaceC36799c3<Object>[] interfaceC36799c3Arr = this.f137179c;
        this.f137180d = i11 + 1;
        C35645f0.m144274n(interfaceC36799c3, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        interfaceC36799c3Arr[i11] = interfaceC36799c3;
    }

    /* renamed from: b */
    public final void m152436b(@NotNull InterfaceC35450i interfaceC35450i) {
        int length = this.f137179c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i11 = length - 1;
            InterfaceC36799c3<Object> interfaceC36799c3 = this.f137179c[length];
            C35645f0.m144273m(interfaceC36799c3);
            interfaceC36799c3.mo151172p(interfaceC35450i, this.f137178b[length]);
            if (i11 < 0) {
                return;
            } else {
                length = i11;
            }
        }
    }

    public C37032a1(@NotNull InterfaceC35450i interfaceC35450i, int i11) {
        this.f137177a = interfaceC35450i;
        this.f137178b = new Object[i11];
        this.f137179c = new InterfaceC36799c3[i11];
    }
}
