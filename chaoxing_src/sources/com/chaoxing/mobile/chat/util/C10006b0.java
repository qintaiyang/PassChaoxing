package com.chaoxing.mobile.chat.util;

import android.text.TextUtils;
import android.view.View;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10006b0 {

    /* renamed from: b */
    public static C10006b0 f33474b;

    /* renamed from: a */
    public Map<String, b> f33475a = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.b0$a */
    public class a implements Comparator<b> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b lhs, b rhs) {
            if (lhs.f33480d == rhs.f33480d) {
                return 0;
            }
            return (int) (lhs.f33480d - rhs.f33480d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.b0$b */
    public class b {

        /* renamed from: a */
        public String f33477a;

        /* renamed from: b */
        public Attachment f33478b;

        /* renamed from: c */
        public View f33479c;

        /* renamed from: d */
        public long f33480d;

        /* renamed from: e */
        public int[] f33481e;

        public b() {
        }

        /* renamed from: g */
        public int[] m38178g() {
            return this.f33481e;
        }

        /* renamed from: h */
        public View m38179h() {
            return this.f33479c;
        }

        /* renamed from: i */
        public void m38180i(int[] padding) {
            this.f33481e = padding;
        }

        /* renamed from: j */
        public void m38181j(View viewAttachment) {
            this.f33479c = viewAttachment;
        }
    }

    /* renamed from: e */
    public b m38169e(Attachment attachment) {
        if (attachment == null) {
            return null;
        }
        synchronized (this.f33475a) {
            try {
                for (b bVar : this.f33475a.values()) {
                    if (bVar.f33478b == attachment) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public static C10006b0 m38164f() {
        if (f33474b == null) {
            f33474b = new C10006b0();
        }
        return f33474b;
    }

    /* renamed from: a */
    public final void m38165a() {
        if (this.f33475a.size() > 100) {
            synchronized (this.f33475a) {
                try {
                    ArrayList arrayList = new ArrayList(this.f33475a.values());
                    System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
                    Collections.sort(arrayList, new a());
                    for (int i11 = 0; i11 < 60; i11++) {
                        this.f33475a.remove(((b) arrayList.get(i11)).f33477a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public void m38166b() {
        synchronized (this.f33475a) {
            this.f33475a.clear();
        }
    }

    /* renamed from: c */
    public void m38167c() {
        synchronized (this.f33475a) {
            try {
                ArrayList arrayList = new ArrayList(this.f33475a.values());
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((b) arrayList.get(i11)).m38181j(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m38170g(String msgId, Attachment attachment) {
        if (attachment == null || TextUtils.isEmpty(msgId)) {
            return;
        }
        synchronized (this.f33475a) {
            b bVar = new b();
            bVar.f33477a = msgId;
            bVar.f33478b = attachment;
            bVar.f33480d = System.currentTimeMillis();
            this.f33475a.put(msgId, bVar);
            m38165a();
        }
    }

    /* renamed from: d */
    public Attachment m38168d(String msgId) {
        b bVar;
        if (!TextUtils.isEmpty(msgId) && (bVar = this.f33475a.get(msgId)) != null) {
            return bVar.f33478b;
        }
        return null;
    }
}
