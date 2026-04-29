package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p092a.C4310a;
import com.alibaba.sdk.android.httpdns.p097f.C4325a;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p101j.C4348b;
import com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a;
import com.alibaba.sdk.android.httpdns.p102k.C4352c;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.p103l.C4363a;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4365c {

    /* renamed from: a */
    private final C4325a f9260a;

    /* renamed from: a */
    private final C4326b f9261a;

    /* renamed from: a */
    private final C4348b f9262a;

    /* renamed from: a */
    private final C4367e f9263a;

    /* renamed from: a */
    private final C4373k f9264a;

    /* renamed from: a */
    private final C4375m f9265a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.c$a */
    public class a implements InterfaceC4358i<C4363a> {

        /* renamed from: a */
        final /* synthetic */ RequestIpType f9266a;

        /* renamed from: a */
        final /* synthetic */ String f9268a;

        /* renamed from: a */
        final /* synthetic */ ArrayList f9269a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.sdk.android.httpdns.l.c$a$a, reason: collision with other inner class name */
        public class C42042a implements InterfaceC4347a {

            /* renamed from: a */
            final /* synthetic */ C4363a.a f9270a;

            public C42042a(C4363a.a aVar) {
                this.f9270a = aVar;
            }

            @Override // com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a
            /* renamed from: a */
            public void mo11534a(String str, String[] strArr) {
                C4365c.this.f9265a.m11636a(this.f9270a.m11577a(), this.f9270a.m11576a(), null, strArr);
            }
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo11501a(C4363a c4363a) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("resolve hosts for " + this.f9269a.toString() + " " + this.f9266a + " return " + c4363a.toString());
            }
            C4365c.this.f9265a.m11635a(this.f9268a, this.f9266a, c4363a);
            RequestIpType requestIpType = this.f9266a;
            if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                for (C4363a.a aVar : c4363a.m11574a()) {
                    if (aVar.m11576a() == RequestIpType.v4) {
                        C4365c.this.f9262a.m11537a(aVar.m11577a(), aVar.m11578a(), new C42042a(aVar));
                    }
                }
            }
            Iterator it = this.f9269a.iterator();
            while (it.hasNext()) {
                C4365c.this.f9260a.m11400a((String) it.next(), this.f9266a, (String) null);
            }
        }

        public a(ArrayList arrayList, RequestIpType requestIpType, String str) {
            this.f9269a = arrayList;
            this.f9266a = requestIpType;
            this.f9268a = str;
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a */
        public void mo11502a(Throwable th2) {
            HttpDnsLog.m11668b("resolve hosts for " + this.f9269a.toString() + " fail", th2);
            if ((th2 instanceof C4352c) && ((C4352c) th2).m11548a()) {
                C4365c.this.f9265a.m11635a(this.f9268a, this.f9266a, C4363a.m11572a(this.f9269a, this.f9266a, 3600));
            }
            Iterator it = this.f9269a.iterator();
            while (it.hasNext()) {
                C4365c.this.f9260a.m11400a((String) it.next(), this.f9266a, (String) null);
            }
        }
    }

    public C4365c(C4326b c4326b, C4375m c4375m, C4373k c4373k, C4348b c4348b, C4367e c4367e, C4325a c4325a) {
        this.f9261a = c4326b;
        this.f9265a = c4375m;
        this.f9264a = c4373k;
        this.f9262a = c4348b;
        this.f9263a = c4367e;
        this.f9260a = c4325a;
    }

    /* renamed from: a */
    private void m11582a(ArrayList<String> arrayList, RequestIpType requestIpType) {
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = (arrayList.size() + 4) / 5;
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList<String> arrayList3 = new ArrayList<>();
            while (arrayList3.size() < 5 && arrayList2.size() > 0) {
                String str = (String) arrayList2.remove(0);
                if (this.f9260a.m11401a(str, requestIpType, (String) null)) {
                    arrayList3.add(str);
                } else if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11663a("resolve ignore host as already interpret " + str);
                }
            }
            if (arrayList3.size() > 0) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11669c("resolve host " + arrayList3.toString() + " " + requestIpType);
                }
                this.f9264a.m11617a(arrayList3, requestIpType, new a(arrayList3, requestIpType, this.f9261a.m11439d()));
            }
        }
    }

    /* renamed from: a */
    public void m11583a(List<String> list, RequestIpType requestIpType) {
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("batch resolve host " + list.toString() + " " + requestIpType);
        }
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        for (String str : list) {
            if (CommonUtil.isAHost(str) && !CommonUtil.isAnIP(str) && !this.f9263a.m11590a(str)) {
                RequestIpType requestIpType2 = RequestIpType.v4;
                if (requestIpType == requestIpType2) {
                    C4310a c4310aM11631a = this.f9265a.m11631a(str, requestIpType, (String) null);
                    if (c4310aM11631a == null || c4310aM11631a.m11325a()) {
                        arrayList.add(str);
                    }
                } else {
                    RequestIpType requestIpType3 = RequestIpType.v6;
                    if (requestIpType == requestIpType3) {
                        C4310a c4310aM11631a2 = this.f9265a.m11631a(str, requestIpType, (String) null);
                        if (c4310aM11631a2 == null || c4310aM11631a2.m11325a()) {
                            arrayList2.add(str);
                        }
                    } else {
                        C4310a c4310aM11631a3 = this.f9265a.m11631a(str, requestIpType2, (String) null);
                        C4310a c4310aM11631a4 = this.f9265a.m11631a(str, requestIpType3, (String) null);
                        if ((c4310aM11631a3 == null || c4310aM11631a3.m11325a()) && (c4310aM11631a4 == null || c4310aM11631a4.m11325a())) {
                            arrayList3.add(str);
                        } else if (c4310aM11631a3 == null || c4310aM11631a3.m11325a()) {
                            arrayList.add(str);
                        } else if (c4310aM11631a4 == null || c4310aM11631a4.m11325a()) {
                            arrayList2.add(str);
                        }
                    }
                }
            } else if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("resolve ignore host as not invalid " + str);
            }
        }
        m11582a(arrayList, RequestIpType.v4);
        m11582a(arrayList2, RequestIpType.v6);
        m11582a(arrayList3, RequestIpType.both);
    }
}
