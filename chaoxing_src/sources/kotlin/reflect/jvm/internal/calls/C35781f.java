package kotlin.reflect.jvm.internal.calls;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.C36569v;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.calls.AbstractC35779d;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInlineClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n26#2:220\n1620#3,3:221\n*S KotlinDebug\n*F\n+ 1 InlineClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller\n*L\n53#1:220\n94#1:221,3\n*E\n"})
@NBSInstrumented
/* renamed from: kotlin.reflect.jvm.internal.calls.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35781f<M extends Member> implements InterfaceC35778c<M> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35778c<M> f133930a;

    /* renamed from: b */
    public final boolean f133931b;

    /* renamed from: c */
    @NotNull
    public final a f133932c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.calls.f$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public final C41568l f133933a;

        /* renamed from: b */
        @NotNull
        public final Method[] f133934b;

        /* renamed from: c */
        @Nullable
        public final Method f133935c;

        public a(@NotNull C41568l argumentRange, @NotNull Method[] unbox, @Nullable Method method) {
            C35645f0.m144276p(argumentRange, "argumentRange");
            C35645f0.m144276p(unbox, "unbox");
            this.f133933a = argumentRange;
            this.f133934b = unbox;
            this.f133935c = method;
        }

        @NotNull
        /* renamed from: a */
        public final C41568l m145095a() {
            return this.f133933a;
        }

        @NotNull
        /* renamed from: b */
        public final Method[] m145096b() {
            return this.f133934b;
        }

        @Nullable
        /* renamed from: c */
        public final Method m145097c() {
            return this.f133935c;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35781f(@NotNull CallableMemberDescriptor descriptor, @NotNull InterfaceC35778c<? extends M> caller, boolean z11) {
        a aVar;
        Class<?> clsM145106i;
        C35645f0.m144276p(descriptor, "descriptor");
        C35645f0.m144276p(caller, "caller");
        this.f133930a = caller;
        this.f133931b = z11;
        AbstractC36466d0 returnType = descriptor.getReturnType();
        C35645f0.m144273m(returnType);
        Class<?> clsM145106i2 = C35782g.m145106i(returnType);
        Method methodM145101d = clsM145106i2 != null ? C35782g.m145101d(clsM145106i2, descriptor) : null;
        int i11 = 0;
        if (C36306e.m148134a(descriptor)) {
            aVar = new a(C41568l.f150983e.m168215a(), new Method[0], methodM145101d);
        } else {
            int i12 = -1;
            if (!(caller instanceof AbstractC35779d.h.c)) {
                if (descriptor instanceof InterfaceC35909j) {
                    if (!(caller instanceof InterfaceC35777b)) {
                        i12 = 0;
                    }
                } else if (descriptor.mo145381d0() != null && !(caller instanceof InterfaceC35777b)) {
                    InterfaceC35911k interfaceC35911kMo468b = descriptor.mo468b();
                    C35645f0.m144275o(interfaceC35911kMo468b, "descriptor.containingDeclaration");
                    if (!C36306e.m148135b(interfaceC35911kMo468b)) {
                        i12 = 1;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            InterfaceC35926r0 interfaceC35926r0Mo145383g0 = descriptor.mo145383g0();
            AbstractC36466d0 type = interfaceC35926r0Mo145383g0 != null ? interfaceC35926r0Mo145383g0.getType() : null;
            if (type != null) {
                arrayList.add(type);
            } else if (descriptor instanceof InterfaceC35909j) {
                InterfaceC35854d interfaceC35854dMo145480L = ((InterfaceC35909j) descriptor).mo145480L();
                C35645f0.m144275o(interfaceC35854dMo145480L, "descriptor.constructedClass");
                if (interfaceC35854dMo145480L.mo474k()) {
                    InterfaceC35911k interfaceC35911kMo468b2 = interfaceC35854dMo145480L.mo468b();
                    C35645f0.m144274n(interfaceC35911kMo468b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList.add(((InterfaceC35854d) interfaceC35911kMo468b2).mo145407u());
                }
            } else {
                InterfaceC35911k interfaceC35911kMo468b3 = descriptor.mo468b();
                C35645f0.m144275o(interfaceC35911kMo468b3, "descriptor.containingDeclaration");
                if ((interfaceC35911kMo468b3 instanceof InterfaceC35854d) && C36306e.m148135b(interfaceC35911kMo468b3)) {
                    arrayList.add(((InterfaceC35854d) interfaceC35911kMo468b3).mo145407u());
                }
            }
            List<InterfaceC35850b1> listMo145382g = descriptor.mo145382g();
            C35645f0.m144275o(listMo145382g, "descriptor.valueParameters");
            Iterator<T> it = listMo145382g.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC35850b1) it.next()).getType());
            }
            int size = arrayList.size() + i12 + (this.f133931b ? ((arrayList.size() + 31) / 32) + 1 : 0) + (((descriptor instanceof InterfaceC35962w) && ((InterfaceC35962w) descriptor).isSuspend()) ? 1 : 0);
            if (C35780e.m145094a(this) != size) {
                throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + C35780e.m145094a(this) + " != " + size + "\nCalling: " + descriptor + "\nParameter types: " + mo145074a() + ")\nDefault: " + this.f133931b);
            }
            C41568l c41568lM168316W1 = C41577u.m168316W1(Math.max(i12, 0), arrayList.size() + i12);
            Method[] methodArr = new Method[size];
            while (i11 < size) {
                methodArr[i11] = (i11 > c41568lM168316W1.m168204h() || c41568lM168316W1.m168203d() > i11 || (clsM145106i = C35782g.m145106i((AbstractC36466d0) arrayList.get(i11 - i12))) == null) ? null : C35782g.m145103f(clsM145106i, descriptor);
                i11++;
            }
            aVar = new a(c41568lM168316W1, methodArr, methodM145101d);
        }
        this.f133932c = aVar;
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    /* renamed from: a */
    public List<Type> mo145074a() {
        return this.f133930a.mo145074a();
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    /* renamed from: b */
    public M mo145075b() {
        return (M) this.f133930a.mo145075b();
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @NotNull
    public Type getReturnType() {
        return this.f133930a.getReturnType();
    }

    @Override // kotlin.reflect.jvm.internal.calls.InterfaceC35778c
    @Nullable
    public Object call(@NotNull Object[] args) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        NBSRunnableInstrumentation.preRunMethod(this);
        C35645f0.m144276p(args, "args");
        a aVar = this.f133932c;
        C41568l c41568lM145095a = aVar.m145095a();
        Method[] methodArrM145096b = aVar.m145096b();
        Method methodM145097c = aVar.m145097c();
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        C35645f0.m144275o(objArrCopyOf, "copyOf(this, size)");
        int iM168203d = c41568lM145095a.m168203d();
        int iM168204h = c41568lM145095a.m168204h();
        if (iM168203d <= iM168204h) {
            while (true) {
                Method method = methodArrM145096b[iM168203d];
                Object objM149220g = args[iM168203d];
                if (method != null) {
                    if (objM149220g != null) {
                        objM149220g = method.invoke(objM149220g, null);
                    } else {
                        Class<?> returnType = method.getReturnType();
                        C35645f0.m144275o(returnType, "method.returnType");
                        objM149220g = C36569v.m149220g(returnType);
                    }
                }
                objArrCopyOf[iM168203d] = objM149220g;
                if (iM168203d == iM168204h) {
                    break;
                }
                iM168203d++;
            }
        }
        Object objCall = this.f133930a.call(objArrCopyOf);
        if (methodM145097c != null && (objInvoke = methodM145097c.invoke(null, objCall)) != null) {
            objCall = objInvoke;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return objCall;
    }
}
