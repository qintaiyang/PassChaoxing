package com.chaoxing.record.manager;

import be.C2947a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.record.manager.C23913a;
import org.json.JSONException;
import org.json.JSONObject;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.record.manager.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23916d {

    /* renamed from: e */
    public static C23916d f89993e = null;

    /* renamed from: f */
    public static final String f89994f = "SUKE_AUDIO_STATUS";

    /* renamed from: b */
    public String f89996b;

    /* renamed from: c */
    public String f89997c;

    /* renamed from: a */
    public CloudDiskFile1 f89995a = null;

    /* renamed from: d */
    public C23913a.s f89998d = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.d$a */
    public class a implements C23913a.s {
        public a() {
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: B */
        public void mo29747B() {
            C40307a.m163708b().mo63188B();
            C40307a.m163708b().mo63195b(C23916d.this.f89996b, C23916d.this.f89997c);
            C2947a.m4223g(C23916d.f89994f).postValue(C23916d.this.m97583e(1));
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: C */
        public void mo29749C() {
            C40307a.m163708b().mo63189C();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: I0 */
        public void mo29759I0() {
            C40307a.m163708b().mo63190I0();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: J1 */
        public void mo29761J1() {
            C40307a.m163708b().mo63193Z0();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: Z */
        public void mo29779Z() {
            C40307a.m163708b().mo63192Z();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: Z0 */
        public void mo29780Z0() {
            C40307a.m163708b().mo63193Z0();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: g1 */
        public void mo29782g1() {
            C40307a.m163708b().mo63199g1();
            C2947a.m4223g(C23916d.f89994f).postValue(C23916d.this.m97583e(2));
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: i1 */
        public void mo29783i1() {
            C40307a.m163708b().mo63202i1();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: n0 */
        public void mo29788n0() {
            C40307a.m163708b().mo63206n0();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: s0 */
        public void mo29794s0(long j11) {
            C40307a.m163708b().mo63207s0(j11);
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: v */
        public void mo29800v() {
            C40307a.m163708b().mo63208v();
        }

        @Override // com.chaoxing.record.manager.C23913a.s
        /* renamed from: x */
        public void mo29805x(Attachment attachment) {
            C40307a.m163708b().mo63209x(attachment);
        }
    }

    /* renamed from: d */
    public void m97582d() {
        this.f89998d = null;
        this.f89995a = null;
        this.f89996b = null;
    }

    /* renamed from: f */
    public static C23916d m97581f() {
        if (f89993e == null) {
            f89993e = new C23916d();
        }
        return f89993e;
    }

    /* renamed from: e */
    public final String m97583e(int i11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("audioStatus", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: g */
    public C23913a.s m97584g() {
        return this.f89998d;
    }

    /* renamed from: h */
    public String m97585h() {
        return this.f89996b;
    }

    /* renamed from: i */
    public CloudDiskFile1 m97586i() {
        return this.f89995a;
    }

    /* renamed from: j */
    public void m97587j(String str) {
        this.f89997c = str;
    }

    /* renamed from: k */
    public void m97588k(String str) {
        this.f89996b = str;
    }

    /* renamed from: l */
    public void m97589l(CloudDiskFile1 cloudDiskFile1) {
        this.f89995a = cloudDiskFile1;
    }

    /* renamed from: m */
    public void m97590m() {
        C40307a.m163708b().mo63206n0();
    }
}
