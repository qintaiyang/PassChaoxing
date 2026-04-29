package com.xiaomi.push;

import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ax */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31892ax {

    /* renamed from: a */
    private LinkedList<a> f122008a = new LinkedList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ax$a */
    public static class a {

        /* renamed from: a */
        private static final C31892ax f122009a = new C31892ax();

        /* renamed from: a */
        public int f122010a;

        /* renamed from: a */
        public Object f122011a;

        /* renamed from: a */
        public String f122012a;

        public a(int i11, Object obj) {
            this.f122010a = i11;
            this.f122011a = obj;
        }
    }

    /* renamed from: a */
    public static C31892ax m128714a() {
        return a.f122009a;
    }

    /* renamed from: a */
    public synchronized void m128718a(Object obj) {
        this.f122008a.add(new a(0, obj));
        m128715a();
    }

    /* renamed from: a */
    private void m128715a() {
        if (this.f122008a.size() > 100) {
            this.f122008a.removeFirst();
        }
    }

    /* renamed from: a */
    public synchronized int m128716a() {
        return this.f122008a.size();
    }

    /* renamed from: a */
    public synchronized LinkedList<a> m128717a() {
        LinkedList<a> linkedList;
        linkedList = this.f122008a;
        this.f122008a = new LinkedList<>();
        return linkedList;
    }
}
