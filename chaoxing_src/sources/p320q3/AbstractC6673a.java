package p320q3;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p275m3.C6226e;
import p275m3.InterfaceC6223b;
import p310p3.C6592g;
import p310p3.C6598m;
import p310p3.InterfaceC6593h;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC6673a<Model> implements InterfaceC6599n<Model, InputStream> {

    /* renamed from: a */
    public final InterfaceC6599n<C6592g, InputStream> f20134a;

    /* renamed from: b */
    @Nullable
    public final C6598m<Model, C6592g> f20135b;

    public AbstractC6673a(InterfaceC6599n<C6592g, InputStream> interfaceC6599n) {
        this(interfaceC6599n, null);
    }

    /* renamed from: f */
    public abstract String m22046f(Model model, int i9, int i10, C6226e c6226e);

    public AbstractC6673a(InterfaceC6599n<C6592g, InputStream> interfaceC6599n, @Nullable C6598m<Model, C6592g> c6598m) {
        this.f20134a = interfaceC6599n;
        this.f20135b = c6598m;
    }

    /* renamed from: c */
    public static List<InterfaceC6223b> m22043c(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new C6592g(it.next()));
        }
        return arrayList;
    }

    @Override // p310p3.InterfaceC6599n
    @Nullable
    /* renamed from: a */
    public InterfaceC6599n.a<InputStream> mo21645a(@NonNull Model model, int i9, int i10, @NonNull C6226e c6226e) {
        C6598m<Model, C6592g> c6598m = this.f20135b;
        C6592g c6592gM21696b = c6598m != null ? c6598m.m21696b(model, i9, i10) : null;
        if (c6592gM21696b == null) {
            String strM22046f = m22046f(model, i9, i10, c6226e);
            if (TextUtils.isEmpty(strM22046f)) {
                return null;
            }
            C6592g c6592g = new C6592g(strM22046f, m22045e(model, i9, i10, c6226e));
            C6598m<Model, C6592g> c6598m2 = this.f20135b;
            if (c6598m2 != null) {
                c6598m2.m21697c(model, i9, i10, c6592g);
            }
            c6592gM21696b = c6592g;
        }
        List<String> listM22044d = m22044d(model, i9, i10, c6226e);
        InterfaceC6599n.a<InputStream> aVarMo21645a = this.f20134a.mo21645a(c6592gM21696b, i9, i10, c6226e);
        return (aVarMo21645a == null || listM22044d.isEmpty()) ? aVarMo21645a : new InterfaceC6599n.a<>(aVarMo21645a.f19941a, m22043c(listM22044d), aVarMo21645a.f19943c);
    }

    /* renamed from: d */
    public List<String> m22044d(Model model, int i9, int i10, C6226e c6226e) {
        return Collections.EMPTY_LIST;
    }

    @Nullable
    /* renamed from: e */
    public InterfaceC6593h m22045e(Model model, int i9, int i10, C6226e c6226e) {
        return InterfaceC6593h.f19919b;
    }
}
