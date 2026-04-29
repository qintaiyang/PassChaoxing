package p002a1;

import com.alibaba.fastjson2.JSONWriter;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a1.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0051z implements InterfaceC0050y {

    /* renamed from: a */
    public final Class<?> f112a;

    /* renamed from: b */
    public final Set<String> f113b;

    /* renamed from: c */
    public final Set<String> f114c;

    /* renamed from: d */
    public int f115d;

    public C0051z(String... strArr) {
        this(null, strArr);
    }

    @Override // p002a1.InterfaceC0050y
    /* renamed from: j */
    public boolean mo139j(JSONWriter jSONWriter, Object obj, String str) {
        if (obj == null) {
            return true;
        }
        Class<?> cls = this.f112a;
        if ((cls != null && !cls.isInstance(obj)) || this.f114c.contains(str)) {
            return false;
        }
        if (this.f115d <= 0 || jSONWriter.m10238J0() <= this.f115d) {
            return this.f113b.size() == 0 || this.f113b.contains(str);
        }
        return false;
    }

    public C0051z(Class<?> cls, String... strArr) {
        this.f113b = new HashSet();
        this.f114c = new HashSet();
        this.f112a = cls;
        for (String str : strArr) {
            if (str != null) {
                this.f113b.add(str);
            }
        }
    }

    /* renamed from: k */
    public Class<?> m140k() {
        return this.f112a;
    }

    /* renamed from: l */
    public Set<String> mo141l() {
        return this.f114c;
    }

    /* renamed from: m */
    public Set<String> mo142m() {
        return this.f113b;
    }

    /* renamed from: n */
    public int m143n() {
        return this.f115d;
    }

    /* renamed from: o */
    public void m144o(int i11) {
        this.f115d = i11;
    }
}
