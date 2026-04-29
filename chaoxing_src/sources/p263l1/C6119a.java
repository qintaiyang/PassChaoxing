package p263l1;

import a1.o;
import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.InterfaceC3707u2;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6119a {

    /* renamed from: h */
    public boolean f18899h;

    /* renamed from: i */
    public InterfaceC3707u2 f18900i;

    /* renamed from: b */
    public String f18893b = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: a */
    public Charset f18892a = StandardCharsets.UTF_8;

    /* renamed from: c */
    public JSONReader.Feature[] f18894c = new JSONReader.Feature[0];

    /* renamed from: d */
    public JSONWriter.Feature[] f18895d = new JSONWriter.Feature[0];

    /* renamed from: e */
    public o[] f18896e = new o[0];

    /* renamed from: f */
    public o[] f18897f = new o[0];

    /* renamed from: g */
    public boolean f18898g = true;

    /* renamed from: a */
    public Charset m20499a() {
        return this.f18892a;
    }

    /* renamed from: b */
    public String m20500b() {
        return this.f18893b;
    }

    /* renamed from: c */
    public JSONReader.Feature[] m20501c() {
        return this.f18894c;
    }

    /* renamed from: d */
    public o[] m20502d() {
        return this.f18896e;
    }

    /* renamed from: e */
    public InterfaceC3707u2 m20503e() {
        return this.f18900i;
    }

    /* renamed from: f */
    public JSONWriter.Feature[] m20504f() {
        return this.f18895d;
    }

    /* renamed from: g */
    public o[] m20505g() {
        return this.f18897f;
    }

    /* renamed from: h */
    public boolean m20506h() {
        return this.f18899h;
    }

    /* renamed from: i */
    public boolean m20507i() {
        return this.f18898g;
    }

    /* renamed from: j */
    public void m20508j(Charset charset) {
        this.f18892a = charset;
    }

    /* renamed from: k */
    public void m20509k(String str) {
        this.f18893b = str;
    }

    /* renamed from: l */
    public void m20510l(boolean z9) {
        this.f18899h = z9;
    }

    /* renamed from: m */
    public void m20511m(JSONReader.Feature... featureArr) {
        this.f18894c = featureArr;
    }

    /* renamed from: n */
    public void m20512n(o... oVarArr) {
        this.f18896e = oVarArr;
    }

    /* renamed from: p */
    public void m20514p(boolean z9) {
        this.f18898g = z9;
    }

    /* renamed from: q */
    public void m20515q(JSONWriter.Feature... featureArr) {
        this.f18895d = featureArr;
    }

    /* renamed from: r */
    public void m20516r(o... oVarArr) {
        this.f18897f = oVarArr;
    }

    /* renamed from: o */
    public void m20513o(String... strArr) {
        this.f18900i = C3347i.m7300y(strArr);
    }
}
