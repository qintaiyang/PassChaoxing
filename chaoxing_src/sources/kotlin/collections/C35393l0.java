package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35393l0 extends C35390k0 {
    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: l0 */
    public static final <T> void m142672l0(List<T> list, T t11) {
        C35645f0.m144276p(list, "<this>");
        Collections.fill(list, t11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: m0 */
    public static final <T> void m142673m0(List<T> list) {
        C35645f0.m144276p(list, "<this>");
        Collections.shuffle(list);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: n0 */
    public static final <T> void m142674n0(List<T> list, Random random) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(random, "random");
        Collections.shuffle(list, random);
    }

    /* renamed from: o0 */
    public static <T extends Comparable<? super T>> void m142675o0(@NotNull List<T> list) {
        C35645f0.m144276p(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use sortWith(comparator) instead.", replaceWith = @InterfaceC36765z0(expression = "this.sortWith(comparator)", imports = {}))
    @InterfaceC35063f
    /* renamed from: p0 */
    public static final <T> void m142676p0(List<T> list, Comparator<? super T> comparator) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        throw new NotImplementedError(null, 1, null);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use sortWith(Comparator(comparison)) instead.", replaceWith = @InterfaceC36765z0(expression = "this.sortWith(Comparator(comparison))", imports = {}))
    @InterfaceC35063f
    /* renamed from: q0 */
    public static final <T> void m142677q0(List<T> list, InterfaceC39214p<? super T, ? super T, Integer> comparison) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(comparison, "comparison");
        throw new NotImplementedError(null, 1, null);
    }

    /* renamed from: r0 */
    public static <T> void m142678r0(@NotNull List<T> list, @NotNull Comparator<? super T> comparator) {
        C35645f0.m144276p(list, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
