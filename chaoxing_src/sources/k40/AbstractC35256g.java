package k40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC35256g {

    /* renamed from: a */
    public static final AbstractC35252c f133158a = AbstractC35252c.m140268d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.g$a */
    public interface a {
        /* renamed from: a */
        boolean mo140300a(@NonNull C35258i.f fVar);
    }

    @NonNull
    /* renamed from: d */
    public static C35258i.a m140291d(@NonNull C35258i.a aVar, @NonNull String str, @NonNull a aVar2, C35258i.f... fVarArr) {
        Map map;
        int length = fVarArr != null ? fVarArr.length : 0;
        if (length == 0) {
            map = Collections.EMPTY_MAP;
        } else {
            HashMap map2 = new HashMap(length);
            for (C35258i.f fVar : fVarArr) {
                map2.put(fVar.name(), fVar);
            }
            map = map2;
        }
        List<C35258i.f> listMo140282a = aVar.mo140282a();
        ArrayList arrayList = new ArrayList(listMo140282a.size());
        for (C35258i.f fVar2 : listMo140282a) {
            if (aVar2.mo140300a(fVar2)) {
                C35258i.f fVar3 = (C35258i.f) map.get(fVar2.name());
                if (fVar3 != null) {
                    arrayList.add(fVar3);
                } else {
                    arrayList.add(m140290c(fVar2));
                }
            }
        }
        return new C35253d(str, arrayList);
    }

    @NonNull
    /* renamed from: e */
    public static C35258i.a m140292e(@NonNull C35258i.a aVar, @NonNull String str, C35258i.f... fVarArr) {
        int length = fVarArr != null ? fVarArr.length : 0;
        if (length == 0) {
            return new C35253d(str, m140288a(aVar).mo140282a());
        }
        HashMap map = new HashMap(length);
        for (C35258i.f fVar : fVarArr) {
            map.put(fVar.name(), fVar);
        }
        List<C35258i.f> listMo140282a = aVar.mo140282a();
        ArrayList arrayList = new ArrayList(listMo140282a.size());
        for (C35258i.f fVar2 : listMo140282a) {
            C35258i.f fVar3 = (C35258i.f) map.get(fVar2.name());
            if (fVar3 != null) {
                arrayList.add(fVar3);
            } else {
                arrayList.add(m140290c(fVar2));
            }
        }
        return new C35253d(str, arrayList);
    }

    /* renamed from: k */
    public static void m140298k(int i11, @NonNull List<C35258i.f> list, @NonNull C35258i.f[] fVarArr) {
        int length = fVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            list.add(i11 + i12, fVarArr[i12]);
        }
    }

    @NonNull
    /* renamed from: a */
    public static C35258i.a m140288a(@NonNull C35258i.a aVar) {
        return f133158a.mo140269a(aVar);
    }

    @NonNull
    /* renamed from: b */
    public static C35258i.c m140289b(@NonNull C35258i.c cVar) {
        return f133158a.mo140270b(cVar);
    }

    @NonNull
    /* renamed from: c */
    public static C35258i.f m140290c(@NonNull C35258i.f fVar) {
        return f133158a.mo140271c(fVar);
    }

    @Nullable
    /* renamed from: g */
    public static C35258i.f m140294g(@NonNull C35258i.a aVar, @NonNull String str) {
        return m140295h(aVar, str.split("/"), 0);
    }

    @Nullable
    /* renamed from: h */
    public static C35258i.f m140295h(@NonNull C35258i.a aVar, @NonNull String[] strArr, int i11) {
        String str = strArr[i11];
        boolean z11 = i11 == strArr.length - 1;
        for (C35258i.f fVar : aVar.mo140282a()) {
            if (str.equals(fVar.name())) {
                if (z11) {
                    return fVar;
                }
                C35258i.a aVarM140293f = m140293f(fVar);
                if (aVarM140293f != null) {
                    return m140295h(aVarM140293f, strArr, i11 + 1);
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static void m140296i(@NonNull C35258i.a aVar, @NonNull String str, C35258i.f... fVarArr) {
        if (fVarArr == null || fVarArr.length == 0) {
            return;
        }
        m140297j(aVar, str.split("/"), 0, fVarArr);
    }

    /* renamed from: j */
    public static void m140297j(@NonNull C35258i.a aVar, @NonNull String[] strArr, int i11, @NonNull C35258i.f[] fVarArr) {
        String str = strArr[i11];
        boolean z11 = i11 == strArr.length - 1;
        List<C35258i.f> listMo140282a = aVar.mo140282a();
        int size = listMo140282a.size();
        for (int i12 = 0; i12 < size; i12++) {
            C35258i.f fVar = listMo140282a.get(i12);
            if (str.equals(fVar.name())) {
                if (z11) {
                    m140298k(i12, listMo140282a, fVarArr);
                    return;
                }
                C35258i.a aVarM140293f = m140293f(fVar);
                if (aVarM140293f != null) {
                    m140297j(aVarM140293f, strArr, i11 + 1, fVarArr);
                    return;
                }
                return;
            }
        }
    }

    @Nullable
    /* renamed from: f */
    public static C35258i.a m140293f(@NonNull C35258i.f fVar) {
        for (C35258i.c cVar : fVar.mo140328a()) {
            if (cVar.mo140303d() != null) {
                return cVar.mo140303d();
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: l */
    public static C35258i.a m140299l(@NonNull C35258i c35258i, @NonNull String str) {
        C35258i.a aVarM140317a = c35258i.m140317a(str);
        if (aVarM140317a != null) {
            return aVarM140317a;
        }
        throw new IllegalStateException("Unexpected state, requested language is not found: " + str);
    }
}
