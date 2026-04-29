package p730l1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.InterfaceC4233u2;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p002a1.InterfaceC0040o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37292a {

    /* renamed from: h */
    public boolean f137634h;

    /* renamed from: i */
    public InterfaceC4233u2 f137635i;

    /* renamed from: b */
    public String f137628b = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: a */
    public Charset f137627a = StandardCharsets.UTF_8;

    /* renamed from: c */
    public JSONReader.Feature[] f137629c = new JSONReader.Feature[0];

    /* renamed from: d */
    public JSONWriter.Feature[] f137630d = new JSONWriter.Feature[0];

    /* renamed from: e */
    public InterfaceC0040o[] f137631e = new InterfaceC0040o[0];

    /* renamed from: f */
    public InterfaceC0040o[] f137632f = new InterfaceC0040o[0];

    /* renamed from: g */
    public boolean f137633g = true;

    /* renamed from: a */
    public Charset m153270a() {
        return this.f137627a;
    }

    /* renamed from: b */
    public String m153271b() {
        return this.f137628b;
    }

    /* renamed from: c */
    public JSONReader.Feature[] m153272c() {
        return this.f137629c;
    }

    /* renamed from: d */
    public InterfaceC0040o[] m153273d() {
        return this.f137631e;
    }

    /* renamed from: e */
    public InterfaceC4233u2 m153274e() {
        return this.f137635i;
    }

    /* renamed from: f */
    public JSONWriter.Feature[] m153275f() {
        return this.f137630d;
    }

    /* renamed from: g */
    public InterfaceC0040o[] m153276g() {
        return this.f137632f;
    }

    /* renamed from: h */
    public boolean m153277h() {
        return this.f137634h;
    }

    /* renamed from: i */
    public boolean m153278i() {
        return this.f137633g;
    }

    /* renamed from: j */
    public void m153279j(Charset charset) {
        this.f137627a = charset;
    }

    /* renamed from: k */
    public void m153280k(String str) {
        this.f137628b = str;
    }

    /* renamed from: l */
    public void m153281l(boolean z11) {
        this.f137634h = z11;
    }

    /* renamed from: m */
    public void m153282m(JSONReader.Feature... featureArr) {
        this.f137629c = featureArr;
    }

    /* renamed from: n */
    public void m153283n(InterfaceC0040o... interfaceC0040oArr) {
        this.f137631e = interfaceC0040oArr;
    }

    /* renamed from: p */
    public void m153285p(boolean z11) {
        this.f137633g = z11;
    }

    /* renamed from: q */
    public void m153286q(JSONWriter.Feature... featureArr) {
        this.f137630d = featureArr;
    }

    /* renamed from: r */
    public void m153287r(InterfaceC0040o... interfaceC0040oArr) {
        this.f137632f = interfaceC0040oArr;
    }

    /* renamed from: o */
    public void m153284o(String... strArr) {
        this.f137635i = C3873i.m10582y(strArr);
    }
}
