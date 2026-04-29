package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17386t extends C10880b {

    /* renamed from: c */
    public static Comparator<Object> f62340c = new a();

    /* renamed from: b */
    public List<Parcelable> f62341b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.t$b */
    public class b implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f62342a;

        public b(final MediatorLiveData val$liveData) {
            this.f62342a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            TData tData = new TData();
            tData.setResult(1);
            this.f62342a.postValue(tData);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.t$c */
    public class c implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f62344a;

        public c(final List val$listAll) {
            this.f62344a = val$listAll;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList(this.f62344a);
            C17334f c17334fM67173u = C17334f.m67173u(C17386t.this.f36805a);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof NoteBook) {
                    c17334fM67173u.m67218n0((NoteBook) next);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: w */
    private static boolean m67725w(double data1, double data2) {
        return Math.abs(data2 - data1) < Math.pow(10.0d, -12.0d);
    }

    /* renamed from: i */
    public boolean m67730i(List<NoteBook> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Collections.sort(list);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (NoteBook noteBook : list) {
            if (noteBook.getTop() == 1) {
                arrayList.add(noteBook);
            } else {
                arrayList2.add(noteBook);
            }
        }
        boolean zM67731j = m67731j(arrayList, 1) | m67731j(arrayList2, 0);
        if (zM67731j) {
            m67728D(this.f62341b);
        }
        return zM67731j;
    }

    /* renamed from: j */
    public final boolean m67731j(List<NoteBook> list, int top2) {
        if (list != null && !list.isEmpty()) {
            double dM67734m = m67734m(top2);
            double size = (dM67734m - 1.0d) / (list.size() + 1);
            if (size < Math.pow(10.0d, -12.0d)) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    list.get(i11).setSort(i11 + 2);
                }
                int size2 = list.size() + 2;
                for (int i12 = 0; i12 < this.f62341b.size(); i12++) {
                    Parcelable parcelable = this.f62341b.get(i12);
                    if (!(parcelable instanceof NoteBook)) {
                        break;
                    }
                    NoteBook noteBook = (NoteBook) parcelable;
                    if (noteBook.getTop() == top2) {
                        noteBook.setSort(size2);
                        size2++;
                    }
                }
                return true;
            }
            int i13 = 0;
            while (i13 < list.size()) {
                NoteBook noteBook2 = list.get(i13);
                i13++;
                noteBook2.setSort((i13 * size) + 1.0d);
            }
        }
        return false;
    }

    /* renamed from: v */
    public boolean m67735v(int from, int to2) {
        if (from >= 0 && from < this.f62341b.size() && to2 >= 0 && to2 < this.f62341b.size()) {
            Parcelable parcelable = this.f62341b.get(from);
            Parcelable parcelable2 = this.f62341b.get(to2);
            if ((parcelable instanceof NoteBook) && (parcelable2 instanceof NoteBook)) {
                NoteBook noteBook = (NoteBook) parcelable;
                NoteBook noteBook2 = (NoteBook) parcelable2;
                if (noteBook.getTop() == noteBook2.getTop()) {
                    NoteBook noteBook3 = null;
                    if (from < to2) {
                        if (to2 < this.f62341b.size() - 1) {
                            Parcelable parcelable3 = this.f62341b.get(to2 + 1);
                            if (parcelable3 instanceof NoteBook) {
                                NoteBook noteBook4 = (NoteBook) parcelable3;
                                if (noteBook.getTop() == noteBook4.getTop()) {
                                    noteBook3 = noteBook4;
                                }
                            }
                        }
                        if (noteBook3 == null) {
                            noteBook.setSort(noteBook2.getSort() + 1.0d);
                        } else {
                            noteBook.setSort((noteBook2.getSort() + noteBook3.getSort()) / 2.0d);
                        }
                    } else {
                        if (to2 > 0) {
                            Parcelable parcelable4 = this.f62341b.get(to2 - 1);
                            if (parcelable4 instanceof NoteBook) {
                                NoteBook noteBook5 = (NoteBook) parcelable4;
                                if (noteBook.getTop() == noteBook5.getTop()) {
                                    noteBook3 = noteBook5;
                                }
                            }
                        }
                        if (noteBook3 == null) {
                            noteBook.setSort((noteBook2.getSort() + 1.0d) / 2.0d);
                        } else {
                            noteBook.setSort((noteBook2.getSort() + noteBook3.getSort()) / 2.0d);
                        }
                    }
                } else if (noteBook.getTop() == 1) {
                    noteBook.setSort(m67733l(1) + 1.0d);
                } else {
                    noteBook.setSort((m67734m(0) + 1.0d) / 2.0d);
                }
                if (m67732k()) {
                    m67736x();
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public final void m67736x() {
        for (int i11 = 0; i11 < this.f62341b.size(); i11++) {
            Parcelable parcelable = this.f62341b.get(i11);
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelable;
                if (noteBook.getCategory() != 5) {
                    noteBook.setSort(i11 + 2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.t$a */
    public class a implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object lhs, Object rhs) {
            int iM67720q = C17386t.m67720q(lhs);
            if (C17386t.m67722s(lhs)) {
                return -1;
            }
            if (C17386t.m67724u(lhs)) {
                if (!C17386t.m67722s(rhs)) {
                    return -1;
                }
                return 1;
            }
            if (C17386t.m67721r(lhs)) {
                if (!C17386t.m67722s(rhs) && !C17386t.m67724u(rhs)) {
                    return -1;
                }
                return 1;
            }
            if (!C17386t.m67723t(lhs)) {
                int iM67720q2 = C17386t.m67720q(rhs);
                if (C17386t.m67722s(rhs) || C17386t.m67724u(rhs) || C17386t.m67721r(rhs) || C17386t.m67723t(rhs)) {
                    return 1;
                }
                if (iM67720q == iM67720q2) {
                    int iM67719p = C17386t.m67719p(lhs);
                    int iM67719p2 = C17386t.m67719p(rhs);
                    if (iM67719p != iM67719p2) {
                        return Integer.compare(iM67719p2, iM67719p);
                    }
                    if (iM67720q == -1) {
                        double dM67717n = C17386t.m67717n(lhs);
                        double dM67717n2 = C17386t.m67717n(rhs);
                        if (dM67717n != dM67717n2) {
                            if (dM67717n == 0.0d) {
                                return 1;
                            }
                            if (dM67717n2 == 0.0d || dM67717n < dM67717n2) {
                                return -1;
                            }
                            return 1;
                        }
                    }
                    long jM67718o = C17386t.m67718o(lhs);
                    long jM67718o2 = C17386t.m67718o(rhs);
                    if (jM67718o != jM67718o2) {
                        if (jM67718o > jM67718o2) {
                            return -1;
                        }
                        return 1;
                    }
                    return 0;
                }
                return Integer.compare(iM67720q, iM67720q2);
            }
            if (!C17386t.m67722s(rhs) && !C17386t.m67724u(rhs) && !C17386t.m67721r(rhs)) {
                return -1;
            }
            return 1;
        }
    }

    /* renamed from: A */
    public static void m67708A(Object obj, double value) {
        if (obj instanceof NoteBook) {
            ((NoteBook) obj).setSort(value);
        } else if (obj instanceof Note) {
            ((Note) obj).setSort(value);
        }
    }

    /* renamed from: n */
    public static double m67717n(Object obj) {
        if (obj instanceof NoteBook) {
            return ((NoteBook) obj).getSort();
        }
        if (obj instanceof Note) {
            return ((Note) obj).getSort();
        }
        return 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static long m67718o(Object obj) {
        if (obj instanceof NoteBook) {
            return ((NoteBook) obj).getUpdateTime();
        }
        if (obj instanceof Note) {
            return ((Note) obj).getUpdateTime();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static int m67719p(Object obj) {
        if (obj instanceof NoteBook) {
            return ((NoteBook) obj).getTop();
        }
        if (obj instanceof Note) {
            return ((Note) obj).getTop();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static int m67720q(Object obj) {
        return obj instanceof NoteBook ? ((NoteBook) obj).getCategory() == 5 ? 0 : -1 : obj instanceof Note ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static boolean m67721r(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), "-4");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public static boolean m67722s(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), "-2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public static boolean m67723t(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), NoteListViewModel.f67886y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public static boolean m67724u(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), "-3");
    }

    /* renamed from: B */
    public void m67726B() {
        Collections.sort(this.f62341b, f62340c);
    }

    /* renamed from: D */
    public LiveData<TData<String>> m67728D(List<? extends Parcelable> listAll) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (listAll != null && !listAll.isEmpty()) {
            C40496a.m164886b().mo31222a(new c(listAll)).mo31205b(new b(mediatorLiveData));
        }
        return mediatorLiveData;
    }

    /* renamed from: E */
    public boolean m67729E(NoteBook noteBook) {
        this.f62341b.remove(noteBook);
        noteBook.setSort((m67734m(noteBook.getTop()) + 1.0d) / 2.0d);
        this.f62341b.add(noteBook);
        boolean zM67727C = m67727C();
        if (!zM67727C) {
            C17334f.m67173u(this.f36805a).m67189R(noteBook);
        }
        return zM67727C;
    }

    /* renamed from: l */
    public double m67733l(int top2) {
        double sort = 3.0d;
        for (Parcelable parcelable : this.f62341b) {
            if (parcelable instanceof Note) {
                break;
            }
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelable;
                if (noteBook.getTop() == top2 && sort < noteBook.getSort()) {
                    sort = noteBook.getSort();
                }
            }
        }
        return sort;
    }

    /* renamed from: m */
    public double m67734m(int top2) {
        for (Parcelable parcelable : this.f62341b) {
            if (parcelable instanceof Note) {
                return 3.0d;
            }
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelable;
                if (top2 == 1) {
                    if (noteBook.getTop() == 0) {
                        return 3.0d;
                    }
                    return noteBook.getSort();
                }
                if (noteBook.getTop() == 0) {
                    return noteBook.getSort();
                }
            }
        }
        return 3.0d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public void m67738z(List<? extends Parcelable> listData) {
        this.f62341b = listData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C17386t(Context mContext, @NonNull List<? extends Parcelable> listData) {
        super(mContext);
        this.f62341b = listData;
    }

    /* renamed from: C */
    public boolean m67727C() {
        if (m67732k()) {
            m67737y();
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m67732k() {
        double d11;
        m67726B();
        double d12 = 1.0d;
        double d13 = 1.0d;
        for (int i11 = 0; i11 < this.f62341b.size(); i11++) {
            Parcelable parcelable = this.f62341b.get(i11);
            if (m67720q(parcelable) != 1 && !m67722s(parcelable) && !m67724u(parcelable) && !m67721r(parcelable) && !m67723t(parcelable)) {
                double dM67717n = m67717n(parcelable);
                if (dM67717n == 0.0d) {
                    return true;
                }
                if (m67719p(parcelable) == 1) {
                    d11 = d13;
                } else {
                    d11 = d12;
                }
                if (m67725w(d11, dM67717n)) {
                    return true;
                }
                if (m67719p(parcelable) == 1) {
                    d13 = dM67717n;
                } else {
                    d12 = dM67717n;
                }
            }
        }
        return false;
    }

    /* renamed from: y */
    public final void m67737y() {
        m67736x();
        m67728D(this.f62341b);
    }
}
