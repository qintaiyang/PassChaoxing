package p872q3;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p849p3.C38883g;
import p849p3.C38889m;
import p849p3.InterfaceC38884h;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC39175a<Model> implements InterfaceC38890n<Model, InputStream> {

    /* renamed from: a */
    public final InterfaceC38890n<C38883g, InputStream> f142449a;

    /* renamed from: b */
    @Nullable
    public final C38889m<Model, C38883g> f142450b;

    public AbstractC39175a(InterfaceC38890n<C38883g, InputStream> interfaceC38890n) {
        this(interfaceC38890n, null);
    }

    /* renamed from: f */
    public abstract String m159584f(Model model, int i11, int i12, C37615e c37615e);

    public AbstractC39175a(InterfaceC38890n<C38883g, InputStream> interfaceC38890n, @Nullable C38889m<Model, C38883g> c38889m) {
        this.f142449a = interfaceC38890n;
        this.f142450b = c38889m;
    }

    /* renamed from: c */
    public static List<InterfaceC37612b> m159581c(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new C38883g(it.next()));
        }
        return arrayList;
    }

    @Override // p849p3.InterfaceC38890n
    @Nullable
    /* renamed from: a */
    public InterfaceC38890n.a<InputStream> mo105579a(@NonNull Model model, int i11, int i12, @NonNull C37615e c37615e) {
        C38889m<Model, C38883g> c38889m = this.f142450b;
        C38883g c38883gM158802b = c38889m != null ? c38889m.m158802b(model, i11, i12) : null;
        if (c38883gM158802b == null) {
            String strM159584f = m159584f(model, i11, i12, c37615e);
            if (TextUtils.isEmpty(strM159584f)) {
                return null;
            }
            C38883g c38883g = new C38883g(strM159584f, m159583e(model, i11, i12, c37615e));
            C38889m<Model, C38883g> c38889m2 = this.f142450b;
            if (c38889m2 != null) {
                c38889m2.m158803c(model, i11, i12, c38883g);
            }
            c38883gM158802b = c38883g;
        }
        List<String> listM159582d = m159582d(model, i11, i12, c37615e);
        InterfaceC38890n.a<InputStream> aVarMo105579a = this.f142449a.mo105579a(c38883gM158802b, i11, i12, c37615e);
        return (aVarMo105579a == null || listM159582d.isEmpty()) ? aVarMo105579a : new InterfaceC38890n.a<>(aVarMo105579a.f141841a, m159581c(listM159582d), aVarMo105579a.f141843c);
    }

    /* renamed from: d */
    public List<String> m159582d(Model model, int i11, int i12, C37615e c37615e) {
        return Collections.EMPTY_LIST;
    }

    @Nullable
    /* renamed from: e */
    public InterfaceC38884h m159583e(Model model, int i11, int i12, C37615e c37615e) {
        return InterfaceC38884h.f141819b;
    }
}
