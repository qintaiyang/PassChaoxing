package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC35477f0;

/* renamed from: kotlin.reflect.jvm.internal.calls.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35776a implements InvocationHandler {

    /* renamed from: a */
    public final Class f133912a;

    /* renamed from: b */
    public final Map f133913b;

    /* renamed from: c */
    public final InterfaceC35477f0 f133914c;

    /* renamed from: d */
    public final InterfaceC35477f0 f133915d;

    /* renamed from: e */
    public final List f133916e;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return AnnotationConstructorCallerKt.m145086i(this.f133912a, this.f133913b, this.f133914c, this.f133915d, this.f133916e, obj, method, objArr);
    }

    public C35776a(Class cls, Map map, InterfaceC35477f0 interfaceC35477f0, InterfaceC35477f0 interfaceC35477f02, List list) {
        this.f133912a = cls;
        this.f133913b = map;
        this.f133914c = interfaceC35477f0;
        this.f133915d = interfaceC35477f02;
        this.f133916e = list;
    }
}
