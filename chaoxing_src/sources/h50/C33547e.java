package h50;

import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.InterfaceC35332b1;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDebugMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,134:1\n37#2:135\n36#2,3:136\n*S KotlinDebug\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/DebugMetadataKt\n*L\n131#1:135\n131#1:136,3\n*E\n"})
/* renamed from: h50.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C33547e {

    /* renamed from: a */
    public static final int f128368a = 1;

    /* renamed from: a */
    public static final void m135793a(int i11, int i12) {
        if (i12 <= i11) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i11 + ", got " + i12 + ". Please update the Kotlin standard library.").toString());
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC38925j(name = "getSpilledVariableFieldMapping")
    @Nullable
    /* renamed from: d */
    public static final String[] m135796d(@NotNull BaseContinuationImpl baseContinuationImpl) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C35645f0.m144276p(baseContinuationImpl, "<this>");
        InterfaceC33546d interfaceC33546dM135794b = m135794b(baseContinuationImpl);
        if (interfaceC33546dM135794b == null) {
            return null;
        }
        m135793a(1, interfaceC33546dM135794b.m135792v());
        ArrayList arrayList = new ArrayList();
        int iM135795c = m135795c(baseContinuationImpl);
        int[] iArrM135787i = interfaceC33546dM135794b.m135787i();
        int length = iArrM135787i.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (iArrM135787i[i11] == iM135795c) {
                arrayList.add(interfaceC33546dM135794b.m135791s()[i11]);
                arrayList.add(interfaceC33546dM135794b.m135790n()[i11]);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC38925j(name = "getStackTraceElement")
    @Nullable
    /* renamed from: e */
    public static final StackTraceElement m135797e(@NotNull BaseContinuationImpl baseContinuationImpl) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String strM135785c;
        C35645f0.m144276p(baseContinuationImpl, "<this>");
        InterfaceC33546d interfaceC33546dM135794b = m135794b(baseContinuationImpl);
        if (interfaceC33546dM135794b == null) {
            return null;
        }
        m135793a(1, interfaceC33546dM135794b.m135792v());
        int iM135795c = m135795c(baseContinuationImpl);
        int i11 = iM135795c < 0 ? -1 : interfaceC33546dM135794b.m135788l()[iM135795c];
        String strM135808b = C33550h.f128369a.m135808b(baseContinuationImpl);
        if (strM135808b == null) {
            strM135785c = interfaceC33546dM135794b.m135785c();
        } else {
            strM135785c = strM135808b + '/' + interfaceC33546dM135794b.m135785c();
        }
        return new StackTraceElement(strM135785c, interfaceC33546dM135794b.m135789m(), interfaceC33546dM135794b.m135786f(), i11);
    }

    /* renamed from: b */
    public static final InterfaceC33546d m135794b(BaseContinuationImpl baseContinuationImpl) {
        return (InterfaceC33546d) baseContinuationImpl.getClass().getAnnotation(InterfaceC33546d.class);
    }

    /* renamed from: c */
    public static final int m135795c(BaseContinuationImpl baseContinuationImpl) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Integer num;
        int iIntValue;
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return iIntValue - 1;
        } catch (Exception unused) {
            return -1;
        }
    }
}
