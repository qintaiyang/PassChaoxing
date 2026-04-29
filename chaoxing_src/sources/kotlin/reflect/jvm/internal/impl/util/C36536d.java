package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractC35364c;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nArrayMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayMap.kt\norg/jetbrains/kotlin/util/ArrayMapImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n11515#2,11:143\n13644#2,2:154\n13646#2:157\n11526#2:158\n1#3:156\n*S KotlinDebug\n*F\n+ 1 ArrayMap.kt\norg/jetbrains/kotlin/util/ArrayMapImpl\n*L\n137#1:143,11\n137#1:154,2\n137#1:157\n137#1:158\n137#1:156\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36536d<T> extends AbstractC36535c<T> {

    /* renamed from: c */
    @NotNull
    public static final a f136172c = new a(null);

    /* renamed from: a */
    @NotNull
    public Object[] f136173a;

    /* renamed from: b */
    public int f136174b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.d$b */
    public static final class b extends AbstractC35364c<T> {

        /* renamed from: c */
        public int f136175c = -1;

        /* renamed from: d */
        public final /* synthetic */ C36536d<T> f136176d;

        public b(C36536d<T> c36536d) {
            this.f136176d = c36536d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.AbstractC35364c
        /* renamed from: a */
        public void mo142463a() {
            do {
                int i11 = this.f136175c + 1;
                this.f136175c = i11;
                if (i11 >= this.f136176d.f136173a.length) {
                    break;
                }
            } while (this.f136176d.f136173a[this.f136175c] == null);
            if (this.f136175c >= this.f136176d.f136173a.length) {
                m142464c();
                return;
            }
            Object obj = this.f136176d.f136173a[this.f136175c];
            C35645f0.m144274n(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            m142465d(obj);
        }
    }

    public C36536d(Object[] objArr, int i11) {
        super(null);
        this.f136173a = objArr;
        this.f136174b = i11;
    }

    /* renamed from: h */
    private final void m149091h(int i11) {
        Object[] objArr = this.f136173a;
        if (objArr.length <= i11) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length * 2);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, newSize)");
            this.f136173a = objArrCopyOf;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    /* renamed from: a */
    public int mo149088a() {
        return this.f136174b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    /* renamed from: c */
    public void mo149089c(int i11, @NotNull T value) {
        C35645f0.m144276p(value, "value");
        m149091h(i11);
        if (this.f136173a[i11] == null) {
            this.f136174b = mo149088a() + 1;
        }
        this.f136173a[i11] = value;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c
    @Nullable
    public T get(int i11) {
        return (T) C35340a0.m141526Ye(this.f136173a, i11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36535c, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return new b(this);
    }

    public C36536d() {
        this(new Object[20], 0);
    }
}
