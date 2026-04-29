package com.xiaomi.push;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.do */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31964do {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.do$a */
    public static final class a extends AbstractC31976e {

        /* renamed from: a */
        private boolean f122324a;

        /* renamed from: b */
        private boolean f122326b;

        /* renamed from: d */
        private boolean f122329d;

        /* renamed from: e */
        private boolean f122330e;

        /* renamed from: a */
        private int f122322a = 0;

        /* renamed from: c */
        private boolean f122328c = false;

        /* renamed from: b */
        private int f122325b = 0;

        /* renamed from: f */
        private boolean f122331f = false;

        /* renamed from: a */
        private List<String> f122323a = Collections.EMPTY_LIST;

        /* renamed from: c */
        private int f122327c = -1;

        /* renamed from: b */
        public boolean m129206b() {
            return this.f122328c;
        }

        /* renamed from: c */
        public int m129207c() {
            return this.f122322a;
        }

        /* renamed from: d */
        public int m129209d() {
            return this.f122325b;
        }

        /* renamed from: e */
        public boolean m129212e() {
            return this.f122331f;
        }

        /* renamed from: a */
        public boolean m129202a() {
            return this.f122324a;
        }

        /* renamed from: b */
        public a m129204b(int i11) {
            this.f122329d = true;
            this.f122325b = i11;
            return this;
        }

        /* renamed from: c */
        public boolean m129208c() {
            return this.f122326b;
        }

        /* renamed from: d */
        public boolean m129210d() {
            return this.f122329d;
        }

        /* renamed from: e */
        public int m129211e() {
            return this.f122323a.size();
        }

        /* renamed from: f */
        public boolean m129213f() {
            return this.f122330e;
        }

        /* renamed from: a */
        public a m129196a(int i11) {
            this.f122324a = true;
            this.f122322a = i11;
            return this;
        }

        /* renamed from: b */
        public a m129205b(boolean z11) {
            this.f122330e = true;
            this.f122331f = z11;
            return this;
        }

        /* renamed from: a */
        public a m129199a(boolean z11) {
            this.f122326b = true;
            this.f122328c = z11;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC31976e
        /* renamed from: b */
        public int mo129203b() {
            int iM128869a = 0;
            int iM128875b = m129202a() ? C31922c.m128875b(1, m129207c()) : 0;
            if (m129208c()) {
                iM128875b += C31922c.m128865a(2, m129206b());
            }
            if (m129210d()) {
                iM128875b += C31922c.m128860a(3, m129209d());
            }
            if (m129213f()) {
                iM128875b += C31922c.m128865a(4, m129212e());
            }
            Iterator<String> it = m129200a().iterator();
            while (it.hasNext()) {
                iM128869a += C31922c.m128869a(it.next());
            }
            int size = iM128875b + iM128869a + m129200a().size();
            this.f122327c = size;
            return size;
        }

        /* renamed from: a */
        public List<String> m129200a() {
            return this.f122323a;
        }

        /* renamed from: a */
        public a m129198a(String str) {
            str.getClass();
            if (this.f122323a.isEmpty()) {
                this.f122323a = new ArrayList();
            }
            this.f122323a.add(str);
            return this;
        }

        @Override // com.xiaomi.push.AbstractC31976e
        /* renamed from: a */
        public void mo129201a(C31922c c31922c) throws IOException {
            if (m129202a()) {
                c31922c.m128901b(1, m129207c());
            }
            if (m129208c()) {
                c31922c.m128891a(2, m129206b());
            }
            if (m129210d()) {
                c31922c.m128886a(3, m129209d());
            }
            if (m129213f()) {
                c31922c.m128891a(4, m129212e());
            }
            Iterator<String> it = m129200a().iterator();
            while (it.hasNext()) {
                c31922c.m128890a(5, it.next());
            }
        }

        /* renamed from: b */
        public static a m129194b(C31895b c31895b) {
            return new a().mo129197a(c31895b);
        }

        @Override // com.xiaomi.push.AbstractC31976e
        /* renamed from: a */
        public int mo129195a() {
            if (this.f122327c < 0) {
                mo129203b();
            }
            return this.f122327c;
        }

        @Override // com.xiaomi.push.AbstractC31976e
        /* renamed from: a */
        public a mo129197a(C31895b c31895b) throws C31949d {
            while (true) {
                int iM128734a = c31895b.m128734a();
                if (iM128734a == 0) {
                    break;
                }
                if (iM128734a == 8) {
                    m129196a(c31895b.m128749c());
                } else if (iM128734a == 16) {
                    m129199a(c31895b.m128742a());
                } else if (iM128734a == 24) {
                    m129204b(c31895b.m128745b());
                } else if (iM128734a == 32) {
                    m129205b(c31895b.m128742a());
                } else if (iM128734a != 42) {
                    if (!m129470a(c31895b, iM128734a)) {
                        break;
                    }
                } else {
                    m129198a(c31895b.m128738a());
                }
            }
            return this;
        }

        /* renamed from: a */
        public static a m129193a(byte[] bArr) {
            return (a) new a().m129467a(bArr);
        }
    }
}
