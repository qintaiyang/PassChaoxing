package com.chaoxing.aivoiceui.markdown.util;

import java.util.ArrayList;
import java.util.List;
import p617h7.AbstractC33592e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MarkwonDiffUtil {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        insert,
        remove,
        update
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.markdown.util.MarkwonDiffUtil$a */
    public static class C5977a {

        /* renamed from: a */
        public Status f17691a;

        /* renamed from: b */
        public int f17692b;

        /* renamed from: c */
        public int f17693c;

        public String toString() {
            return "Change{status=" + this.f17691a + ", start=" + this.f17692b + ", count=" + this.f17693c + '}';
        }

        public C5977a(Status status) {
            this.f17691a = status;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.markdown.util.MarkwonDiffUtil$b */
    public static class C5978b {

        /* renamed from: a */
        public List<C5977a> f17694a;

        /* renamed from: a */
        public void m20509a(InterfaceC5979c interfaceC5979c) {
            for (C5977a c5977a : this.f17694a) {
                Status status = c5977a.f17691a;
                if (status == Status.insert) {
                    interfaceC5979c.onInserted(c5977a.f17692b, c5977a.f17693c);
                } else if (status == Status.remove) {
                    interfaceC5979c.onRemoved(c5977a.f17692b, c5977a.f17693c);
                } else if (status == Status.update) {
                    interfaceC5979c.mo20510a(c5977a.f17692b, c5977a.f17693c);
                }
            }
        }

        public C5978b(List<C5977a> list) {
            this.f17694a = list;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.markdown.util.MarkwonDiffUtil$c */
    public interface InterfaceC5979c {
        /* renamed from: a */
        void mo20510a(int i11, int i12);

        void onInserted(int i11, int i12);

        void onRemoved(int i11, int i12);
    }

    /* renamed from: a */
    public static C5978b m20508a(List<AbstractC33592e> list, List<AbstractC33592e> list2) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int size2 = list2.size();
        int iMin = Math.min(size, size2);
        if (size2 > iMin) {
            C5977a c5977a = new C5977a(Status.remove);
            c5977a.f17692b = iMin;
            c5977a.f17693c = size2 - iMin;
            arrayList.add(c5977a);
        }
        if (size > iMin) {
            C5977a c5977a2 = new C5977a(Status.insert);
            c5977a2.f17692b = iMin;
            c5977a2.f17693c = size - iMin;
            arrayList.add(c5977a2);
        }
        int i11 = -1;
        int i12 = 0;
        int i13 = -1;
        while (true) {
            if (i12 >= iMin) {
                break;
            }
            if (!list.get(i12).mo135887d(list2.get(i12))) {
                i11 = i12;
                break;
            }
            i13 = i12;
            i12++;
        }
        if (i11 >= 0) {
            C5977a c5977a3 = new C5977a(Status.remove);
            c5977a3.f17692b = i11;
            int i14 = iMin - i11;
            c5977a3.f17693c = i14;
            arrayList.add(c5977a3);
            C5977a c5977a4 = new C5977a(Status.insert);
            c5977a4.f17692b = i11;
            c5977a4.f17693c = i14;
            arrayList.add(c5977a4);
        }
        if (i13 >= 0) {
            C5977a c5977a5 = new C5977a(Status.update);
            c5977a5.f17692b = i13;
            c5977a5.f17693c = 1;
            arrayList.add(c5977a5);
        }
        return new C5978b(arrayList);
    }
}
