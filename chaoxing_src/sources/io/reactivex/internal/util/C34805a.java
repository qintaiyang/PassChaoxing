package io.reactivex.internal.util;

import io.reactivex.InterfaceC34352g0;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39429d;
import r40.InterfaceC39443r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C34805a<T> {

    /* renamed from: a */
    public final int f132031a;

    /* renamed from: b */
    public final Object[] f132032b;

    /* renamed from: c */
    public Object[] f132033c;

    /* renamed from: d */
    public int f132034d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.util.a$a */
    public interface a<T> extends InterfaceC39443r<T> {
        @Override // r40.InterfaceC39443r
        boolean test(T t11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean m138448a(InterfaceC34352g0<? super U> interfaceC34352g0) {
        Object[] objArr = this.f132032b;
        int i11 = this.f132031a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                Object[] objArr2 = objArr[i12];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.acceptFull(objArr2, interfaceC34352g0)) {
                    return true;
                }
            }
            objArr = objArr[i11];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <U> boolean m138449b(Subscriber<? super U> subscriber) {
        Object[] objArr = this.f132032b;
        int i11 = this.f132031a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                Object[] objArr2 = objArr[i12];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.acceptFull(objArr2, subscriber)) {
                    return true;
                }
            }
            objArr = objArr[i11];
        }
    }

    /* renamed from: c */
    public void m138450c(T t11) {
        int i11 = this.f132031a;
        int i12 = this.f132034d;
        if (i12 == i11) {
            Object[] objArr = new Object[i11 + 1];
            this.f132033c[i11] = objArr;
            this.f132033c = objArr;
            i12 = 0;
        }
        this.f132033c[i12] = t11;
        this.f132034d = i12 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0018, code lost:
    
        continue;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m138451d(a<? super T> aVar) {
        int i11 = this.f132031a;
        for (Object[] objArr = this.f132032b; objArr != null; objArr = (Object[]) objArr[i11]) {
            for (int i12 = 0; i12 < i11; i12++) {
                Object obj = objArr[i12];
                if (obj == null) {
                    break;
                } else {
                    if (aVar.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public <S> void m138452e(S s11, InterfaceC39429d<? super S, ? super T> interfaceC39429d) throws Exception {
        Object[] objArr = this.f132032b;
        int i11 = this.f132031a;
        while (true) {
            for (int i12 = 0; i12 < i11; i12++) {
                Object obj = objArr[i12];
                if (obj == null || interfaceC39429d.test(s11, obj)) {
                    return;
                }
            }
            objArr = (Object[]) objArr[i11];
        }
    }

    /* renamed from: f */
    public void m138453f(T t11) {
        this.f132032b[0] = t11;
    }

    public C34805a(int i11) {
        this.f132031a = i11;
        Object[] objArr = new Object[i11 + 1];
        this.f132032b = objArr;
        this.f132033c = objArr;
    }
}
