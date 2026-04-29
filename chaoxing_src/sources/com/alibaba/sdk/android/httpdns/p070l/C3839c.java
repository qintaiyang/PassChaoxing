package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p059a.C3784a;
import com.alibaba.sdk.android.httpdns.p064f.C3799a;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p068j.C3822b;
import com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a;
import com.alibaba.sdk.android.httpdns.p069k.C3826c;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.p070l.C3837a;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3839c {

    /* renamed from: a */
    private final C3799a f7533a;

    /* renamed from: a */
    private final C3800b f7534a;

    /* renamed from: a */
    private final C3822b f7535a;

    /* renamed from: a */
    private final C3841e f7536a;

    /* renamed from: a */
    private final C3847k f7537a;

    /* renamed from: a */
    private final C3849m f7538a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.c$a */
    public class a implements InterfaceC3832i<C3837a> {

        /* renamed from: a */
        final /* synthetic */ RequestIpType f7539a;

        /* renamed from: a */
        final /* synthetic */ String f7541a;

        /* renamed from: a */
        final /* synthetic */ ArrayList f7542a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.sdk.android.httpdns.l.c$a$a, reason: collision with other inner class name */
        public class C7975a implements InterfaceC3821a {

            /* renamed from: a */
            final /* synthetic */ C3837a.a f7543a;

            public C7975a(C3837a.a aVar) {
                this.f7543a = aVar;
            }

            @Override // com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a
            /* renamed from: a */
            public void mo8252a(String str, String[] strArr) {
                C3839c.this.f7538a.m8354a(this.f7543a.m8295a(), this.f7543a.m8294a(), null, strArr);
            }
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo8219a(C3837a c3837a) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("resolve hosts for " + this.f7542a.toString() + " " + this.f7539a + " return " + c3837a.toString());
            }
            C3839c.this.f7538a.m8353a(this.f7541a, this.f7539a, c3837a);
            RequestIpType requestIpType = this.f7539a;
            if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                for (C3837a.a aVar : c3837a.m8292a()) {
                    if (aVar.m8294a() == RequestIpType.v4) {
                        C3839c.this.f7535a.m8255a(aVar.m8295a(), aVar.m8296a(), new C7975a(aVar));
                    }
                }
            }
            Iterator it = this.f7542a.iterator();
            while (it.hasNext()) {
                C3839c.this.f7533a.m8118a((String) it.next(), this.f7539a, (String) null);
            }
        }

        public a(ArrayList arrayList, RequestIpType requestIpType, String str) {
            this.f7542a = arrayList;
            this.f7539a = requestIpType;
            this.f7541a = str;
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a */
        public void mo8220a(Throwable th) {
            HttpDnsLog.m8386b("resolve hosts for " + this.f7542a.toString() + " fail", th);
            if ((th instanceof C3826c) && ((C3826c) th).m8266a()) {
                C3839c.this.f7538a.m8353a(this.f7541a, this.f7539a, C3837a.m8290a(this.f7542a, this.f7539a, 3600));
            }
            Iterator it = this.f7542a.iterator();
            while (it.hasNext()) {
                C3839c.this.f7533a.m8118a((String) it.next(), this.f7539a, (String) null);
            }
        }
    }

    public C3839c(C3800b c3800b, C3849m c3849m, C3847k c3847k, C3822b c3822b, C3841e c3841e, C3799a c3799a) {
        this.f7534a = c3800b;
        this.f7538a = c3849m;
        this.f7537a = c3847k;
        this.f7535a = c3822b;
        this.f7536a = c3841e;
        this.f7533a = c3799a;
    }

    /* renamed from: a */
    private void m8300a(ArrayList<String> arrayList, RequestIpType requestIpType) {
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = (arrayList.size() + 4) / 5;
        for (int i9 = 0; i9 < size; i9++) {
            ArrayList<String> arrayList3 = new ArrayList<>();
            while (arrayList3.size() < 5 && arrayList2.size() > 0) {
                String str = (String) arrayList2.remove(0);
                if (this.f7533a.m8119a(str, requestIpType, (String) null)) {
                    arrayList3.add(str);
                } else if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8381a("resolve ignore host as already interpret " + str);
                }
            }
            if (arrayList3.size() > 0) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8387c("resolve host " + arrayList3.toString() + " " + requestIpType);
                }
                this.f7537a.m8335a(arrayList3, requestIpType, new a(arrayList3, requestIpType, this.f7534a.m8157d()));
            }
        }
    }

    /* renamed from: a */
    public void m8301a(List<String> list, RequestIpType requestIpType) {
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("batch resolve host " + list.toString() + " " + requestIpType);
        }
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        for (String str : list) {
            if (CommonUtil.isAHost(str) && !CommonUtil.isAnIP(str) && !this.f7536a.m8308a(str)) {
                RequestIpType requestIpType2 = RequestIpType.v4;
                if (requestIpType == requestIpType2) {
                    C3784a c3784aM8349a = this.f7538a.m8349a(str, requestIpType, (String) null);
                    if (c3784aM8349a == null || c3784aM8349a.m8043a()) {
                        arrayList.add(str);
                    }
                } else {
                    RequestIpType requestIpType3 = RequestIpType.v6;
                    if (requestIpType == requestIpType3) {
                        C3784a c3784aM8349a2 = this.f7538a.m8349a(str, requestIpType, (String) null);
                        if (c3784aM8349a2 == null || c3784aM8349a2.m8043a()) {
                            arrayList2.add(str);
                        }
                    } else {
                        C3784a c3784aM8349a3 = this.f7538a.m8349a(str, requestIpType2, (String) null);
                        C3784a c3784aM8349a4 = this.f7538a.m8349a(str, requestIpType3, (String) null);
                        if ((c3784aM8349a3 == null || c3784aM8349a3.m8043a()) && (c3784aM8349a4 == null || c3784aM8349a4.m8043a())) {
                            arrayList3.add(str);
                        } else if (c3784aM8349a3 == null || c3784aM8349a3.m8043a()) {
                            arrayList.add(str);
                        } else if (c3784aM8349a4 == null || c3784aM8349a4.m8043a()) {
                            arrayList2.add(str);
                        }
                    }
                }
            } else if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("resolve ignore host as not invalid " + str);
            }
        }
        m8300a(arrayList, RequestIpType.v4);
        m8300a(arrayList2, RequestIpType.v6);
        m8300a(arrayList3, RequestIpType.both);
    }
}
