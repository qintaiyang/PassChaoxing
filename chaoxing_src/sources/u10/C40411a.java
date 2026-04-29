package u10;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import l10.C37293a;
import l10.C37299g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40411a {

    /* renamed from: a */
    public static final C40411a f147350a = new C40411a();

    /* renamed from: a */
    public static final List m164276a(Map map) {
        C35645f0.m144276p(map, "map");
        Collection collectionValues = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (C35645f0.m144267g(((C37299g) obj).m153369c(), "audio")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final List m164277b(Map map) {
        C35645f0.m144276p(map, "map");
        Collection<C37299g> collectionValues = map.values();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(collectionValues, 10));
        for (C37299g c37299g : collectionValues) {
            arrayList.add(new C37293a(c37299g.m153368b(), c37299g.m153369c(), c37299g.m153367a().getStats()));
        }
        return arrayList;
    }
}
