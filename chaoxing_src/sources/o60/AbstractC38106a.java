package o60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC38106a implements Comparable<AbstractC38106a> {
    @NotNull
    /* renamed from: b */
    public abstract DeprecationLevelValue mo146011b();

    /* renamed from: c */
    public abstract boolean mo156858c();

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull AbstractC38106a other) {
        C35645f0.m144276p(other, "other");
        int iCompareTo = mo146011b().compareTo(other.mo146011b());
        if (iCompareTo == 0 && !mo156858c() && other.mo156858c()) {
            return 1;
        }
        return iCompareTo;
    }
}
