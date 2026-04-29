package p295o3;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import p028c4.C2666i;
import p275m3.InterfaceC6223b;
import p295o3.InterfaceC6324j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6323i extends C2666i<InterfaceC6223b, InterfaceC4956s<?>> implements InterfaceC6324j {

    /* renamed from: e */
    public InterfaceC6324j.a f19507e;

    @Override // p295o3.InterfaceC6324j
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo21084a(int i9) {
        if (i9 >= 40) {
            m2132b();
        } else if (i9 >= 20 || i9 == 15) {
            m2143p(m2134e() / 2);
        }
    }

    @Override // p295o3.InterfaceC6324j
    /* renamed from: g */
    public void mo21087g(@NonNull InterfaceC6324j.a aVar) {
        this.f19507e = aVar;
    }

    @Override // p028c4.C2666i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public int mo2139l(@Nullable InterfaceC4956s<?> interfaceC4956s) {
        return interfaceC4956s == null ? super.mo2139l(null) : interfaceC4956s.getSize();
    }

    @Override // p028c4.C2666i
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo2140m(@NonNull InterfaceC6223b interfaceC6223b, @Nullable InterfaceC4956s<?> interfaceC4956s) {
        InterfaceC6324j.a aVar = this.f19507e;
        if (aVar == null || interfaceC4956s == null) {
            return;
        }
        aVar.mo14569c(interfaceC4956s);
    }

    public C6323i(long j9) {
        super(j9);
    }

    @Override // p295o3.InterfaceC6324j
    @Nullable
    /* renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC4956s mo21085d(@NonNull InterfaceC6223b interfaceC6223b) {
        return (InterfaceC4956s) super.m2142o(interfaceC6223b);
    }

    @Override // p295o3.InterfaceC6324j
    @Nullable
    /* renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC4956s mo21086f(@NonNull InterfaceC6223b interfaceC6223b, @Nullable InterfaceC4956s interfaceC4956s) {
        return (InterfaceC4956s) super.m2141n(interfaceC6223b, interfaceC4956s);
    }
}
