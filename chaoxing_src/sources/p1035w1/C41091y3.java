package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicLongArray;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41091y3 extends C40939f3.a {

    /* renamed from: b */
    public static final C41091y3 f149229b = new C41091y3();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        jSONWriter.mo10268d1();
        for (int i11 = 0; i11 < atomicLongArray.length(); i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            jSONWriter.mo10246Q1(atomicLongArray.get(i11));
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        jSONWriter.mo10270e1(atomicLongArray.length());
        for (int i11 = 0; i11 < atomicLongArray.length(); i11++) {
            jSONWriter.mo10246Q1(atomicLongArray.get(i11));
        }
    }
}
