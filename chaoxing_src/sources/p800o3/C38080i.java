package p800o3;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import p058c4.C3111i;
import p758m3.InterfaceC37612b;
import p800o3.InterfaceC38081j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38080i extends C3111i<InterfaceC37612b, InterfaceC5482s<?>> implements InterfaceC38081j {

    /* renamed from: e */
    public InterfaceC38081j.a f140628e;

    @Override // p800o3.InterfaceC38081j
    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public void mo156787a(int i11) {
        if (i11 >= 40) {
            m5063b();
        } else if (i11 >= 20 || i11 == 15) {
            m5074p(m5065e() / 2);
        }
    }

    @Override // p800o3.InterfaceC38081j
    /* renamed from: g */
    public void mo156790g(@NonNull InterfaceC38081j.a aVar) {
        this.f140628e = aVar;
    }

    @Override // p058c4.C3111i
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public int mo5070l(@Nullable InterfaceC5482s<?> interfaceC5482s) {
        return interfaceC5482s == null ? super.mo5070l(null) : interfaceC5482s.getSize();
    }

    @Override // p058c4.C3111i
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo5071m(@NonNull InterfaceC37612b interfaceC37612b, @Nullable InterfaceC5482s<?> interfaceC5482s) {
        InterfaceC38081j.a aVar = this.f140628e;
        if (aVar == null || interfaceC5482s == null) {
            return;
        }
        aVar.mo17839c(interfaceC5482s);
    }

    public C38080i(long j11) {
        super(j11);
    }

    @Override // p800o3.InterfaceC38081j
    @Nullable
    /* renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC5482s mo156788d(@NonNull InterfaceC37612b interfaceC37612b) {
        return (InterfaceC5482s) super.m5073o(interfaceC37612b);
    }

    @Override // p800o3.InterfaceC38081j
    @Nullable
    /* renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC5482s mo156789f(@NonNull InterfaceC37612b interfaceC37612b, @Nullable InterfaceC5482s interfaceC5482s) {
        return (InterfaceC5482s) super.m5072n(interfaceC37612b, interfaceC5482s);
    }
}
