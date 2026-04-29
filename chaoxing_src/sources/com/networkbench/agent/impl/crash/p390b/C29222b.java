package com.networkbench.agent.impl.crash.p390b;

import android.annotation.TargetApi;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* renamed from: com.networkbench.agent.impl.crash.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29222b extends HarvestableArray {

    /* renamed from: a */
    private static final InterfaceC29242e f110213a = C29243f.m117462a();

    /* renamed from: b */
    private LinkedBlockingDeque<C29221a> f110214b;

    /* renamed from: c */
    private int f110215c;

    /* renamed from: d */
    private int f110216d;

    /* renamed from: e */
    private int f110217e;

    /* renamed from: f */
    private int f110218f;

    /* renamed from: a */
    public synchronized void m117321a(C29221a c29221a) {
        if (c29221a != null) {
            try {
                if (this.f110214b != null) {
                    String strM117314b = c29221a.m117314b();
                    if (m117319c(strM117314b)) {
                        if (this.f110215c < this.f110218f) {
                            this.f110214b.offer(c29221a);
                            this.f110215c++;
                        } else {
                            f110213a.mo117454a("The length of BreadCrumbs is greater than " + this.f110215c + ",remove the earliest one!");
                            m117322a(strM117314b);
                            this.f110214b.offer(c29221a);
                        }
                    } else if (this.f110216d < this.f110217e) {
                        this.f110214b.offer(c29221a);
                        this.f110216d++;
                    } else {
                        f110213a.mo117454a("The length of Trails is greater than " + this.f110216d + ",remove the earliest one!");
                        m117322a(strM117314b);
                        this.f110214b.offer(c29221a);
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public synchronized JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        LinkedBlockingDeque<C29221a> linkedBlockingDeque = this.f110214b;
        if (linkedBlockingDeque == null) {
            return jsonArray;
        }
        Iterator<C29221a> it = linkedBlockingDeque.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public synchronized boolean m117324b(String str) {
        try {
            boolean z11 = false;
            if (this.f110214b == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            int size = this.f110214b.size();
            if (m117319c(str)) {
                for (int i11 = 0; i11 < size; i11++) {
                    C29221a c29221aPollLast = this.f110214b.pollLast();
                    if (m117319c(c29221aPollLast.m117314b())) {
                        z11 = true;
                        break;
                    }
                    arrayList.add(c29221aPollLast);
                }
            } else {
                for (int i12 = 0; i12 < size; i12++) {
                    C29221a c29221aPollLast2 = this.f110214b.pollLast();
                    if (!m117319c(c29221aPollLast2.m117314b())) {
                        z11 = true;
                        break;
                    }
                    arrayList.add(c29221aPollLast2);
                }
            }
            if (arrayList.size() > 0) {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    this.f110214b.offerLast(arrayList.get(size2));
                }
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    private boolean m117319c(String str) {
        return str != null && str.contains(C29705p.f112237z);
    }

    public C29222b() {
        int iM119878ac = C29705p.m119822v().m119878ac();
        this.f110217e = iM119878ac;
        if (iM119878ac < 0) {
            return;
        }
        this.f110218f = C29705p.m119822v().f112242G;
        if (this.f110217e == 0) {
            this.f110217e = 999;
        }
        this.f110214b = new LinkedBlockingDeque<>(this.f110217e + this.f110218f);
    }

    /* renamed from: b */
    public void m117323b() {
        LinkedBlockingDeque<C29221a> linkedBlockingDeque = this.f110214b;
        if (linkedBlockingDeque != null) {
            linkedBlockingDeque.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public synchronized boolean m117322a(String str) {
        try {
            boolean z11 = false;
            if (this.f110214b == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            int size = this.f110214b.size();
            if (m117319c(str)) {
                for (int i11 = 0; i11 < size; i11++) {
                    C29221a c29221aPollFirst = this.f110214b.pollFirst();
                    String strM117314b = c29221aPollFirst.m117314b();
                    if (m117319c(strM117314b)) {
                        f110213a.mo117454a("Remove Earliest BreadCrumb Element :" + strM117314b);
                        z11 = true;
                        break;
                    }
                    arrayList.add(c29221aPollFirst);
                }
            } else {
                for (int i12 = 0; i12 < size; i12++) {
                    C29221a c29221aPollFirst2 = this.f110214b.pollFirst();
                    String strM117314b2 = c29221aPollFirst2.m117314b();
                    if (!m117319c(c29221aPollFirst2.m117314b())) {
                        f110213a.mo117454a("Remove Earliest Trails Element :" + strM117314b2);
                        z11 = true;
                        break;
                    }
                    arrayList.add(c29221aPollFirst2);
                }
            }
            if (arrayList.size() > 0) {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    this.f110214b.offerFirst(arrayList.get(size2));
                }
            }
            return z11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized C29221a m117320a() {
        LinkedBlockingDeque<C29221a> linkedBlockingDeque = this.f110214b;
        if (linkedBlockingDeque == null) {
            return null;
        }
        return linkedBlockingDeque.peekLast();
    }
}
