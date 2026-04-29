package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35394l1 extends C35391k1 {
    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: L0 */
    public static final /* synthetic */ <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m142679L0(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        Map.Entry<K, V> entry;
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rInvoke = selector.invoke(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rInvoke2 = selector.invoke(entry3);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        entry2 = entry3;
                        rInvoke = rInvoke2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC35063f
    /* renamed from: M0 */
    public static final /* synthetic */ <K, V> Map.Entry<K, V> m142680M0(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (Map.Entry) C35411r0.m143286a4(map.entrySet(), comparator);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: N0 */
    public static final /* synthetic */ <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m142681N0(Map<? extends K, ? extends V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        Map.Entry<K, V> entry;
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(selector, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rInvoke = selector.invoke(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rInvoke2 = selector.invoke(entry3);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        entry2 = entry3;
                        rInvoke = rInvoke2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: O0 */
    public static final /* synthetic */ Map.Entry m142682O0(Map map, Comparator comparator) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return (Map.Entry) C35411r0.m143376s4(map.entrySet(), comparator);
    }
}
