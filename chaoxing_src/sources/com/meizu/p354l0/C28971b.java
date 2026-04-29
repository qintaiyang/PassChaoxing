package com.meizu.p354l0;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.meizu.p348i0.C28955c;
import com.meizu.p354l0.C28970a;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.l0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28971b extends C28970a {

    /* renamed from: d */
    private final String f108997d;

    /* renamed from: e */
    private final String f108998e;

    /* renamed from: f */
    private final String f108999f;

    /* renamed from: g */
    private final String f109000g;

    /* renamed from: h */
    private final String f109001h;

    /* renamed from: i */
    private final String f109002i;

    /* renamed from: j */
    private final String f109003j;

    /* renamed from: k */
    private final String f109004k;

    /* renamed from: l */
    private final String f109005l;

    /* renamed from: m */
    private final int f109006m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.l0.b$c */
    public static abstract class c<T extends c<T>> extends C28970a.a<T> {

        /* renamed from: d */
        private String f109007d;

        /* renamed from: e */
        private String f109008e;

        /* renamed from: f */
        private String f109009f;

        /* renamed from: g */
        private String f109010g;

        /* renamed from: h */
        private String f109011h;

        /* renamed from: i */
        private String f109012i;

        /* renamed from: j */
        private String f109013j;

        /* renamed from: k */
        private String f109014k;

        /* renamed from: l */
        private String f109015l;

        /* renamed from: m */
        private int f109016m = 0;

        /* renamed from: a */
        public T m115911a(int i11) {
            this.f109016m = i11;
            return mo115896a();
        }

        /* renamed from: c */
        public T m115915c(String str) {
            this.f109007d = str;
            return mo115896a();
        }

        /* renamed from: d */
        public T m115916d(String str) {
            this.f109010g = str;
            return mo115896a();
        }

        /* renamed from: e */
        public T m115917e(String str) {
            this.f109014k = str;
            return mo115896a();
        }

        /* renamed from: f */
        public T m115918f(String str) {
            this.f109012i = str;
            return mo115896a();
        }

        /* renamed from: g */
        public T m115919g(String str) {
            this.f109011h = str;
            return mo115896a();
        }

        /* renamed from: h */
        public T m115920h(String str) {
            this.f109013j = str;
            return mo115896a();
        }

        /* renamed from: i */
        public T m115921i(String str) {
            this.f109008e = str;
            return mo115896a();
        }

        /* renamed from: a */
        public T m115912a(String str) {
            this.f109009f = str;
            return mo115896a();
        }

        /* renamed from: b */
        public T m115913b(String str) {
            this.f109015l = str;
            return mo115896a();
        }

        /* renamed from: b */
        public C28971b m115914b() {
            return new C28971b(this);
        }
    }

    /* renamed from: d */
    public static c<?> m115898d() {
        return new b();
    }

    /* renamed from: e */
    public C28955c m115899e() {
        String str;
        String str2;
        C28955c c28955c = new C28955c();
        c28955c.mo115806a(SocializeProtocolConstants.PROTOCOL_KEY_EN, this.f108997d);
        c28955c.mo115806a("ti", this.f108998e);
        if (TextUtils.isEmpty(this.f109000g)) {
            str = this.f108999f;
            str2 = AppIconSetting.DEFAULT_LARGE_ICON;
        } else {
            str = this.f109000g;
            str2 = "fdId";
        }
        c28955c.mo115806a(str2, str);
        c28955c.mo115806a("pv", this.f109001h);
        c28955c.mo115806a("pn", this.f109002i);
        c28955c.mo115806a("si", this.f109003j);
        c28955c.mo115806a(NBSSpanMetricUnit.Millisecond, this.f109004k);
        c28955c.mo115806a("ect", this.f109005l);
        c28955c.m115810a(BrightRemindSetting.BRIGHT_REMIND, Integer.valueOf(this.f109006m));
        return m115889a(c28955c);
    }

    public C28971b(c<?> cVar) {
        super(cVar);
        this.f108998e = ((c) cVar).f109008e;
        this.f108999f = ((c) cVar).f109009f;
        this.f109000g = ((c) cVar).f109010g;
        this.f108997d = ((c) cVar).f109007d;
        this.f109001h = ((c) cVar).f109011h;
        this.f109002i = ((c) cVar).f109012i;
        this.f109003j = ((c) cVar).f109013j;
        this.f109004k = ((c) cVar).f109014k;
        this.f109005l = ((c) cVar).f109015l;
        this.f109006m = ((c) cVar).f109016m;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.l0.b$b */
    public static class b extends c<b> {
        private b() {
        }

        @Override // com.meizu.p354l0.C28970a.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public b mo115896a() {
            return this;
        }
    }
}
