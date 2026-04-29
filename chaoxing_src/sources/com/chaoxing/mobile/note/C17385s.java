package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Parcelable;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.fanzhou.util.C26117w;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17385s extends C10880b {

    /* renamed from: b */
    public static Comparator<Object> f62336b = new a();

    /* renamed from: s */
    public static boolean m67699s(double data1, double data2) {
        return Math.abs(data2 - data1) < Math.pow(10.0d, -12.0d);
    }

    /* renamed from: h */
    public boolean m67701h(List<? extends Parcelable> mList) {
        if (mList == null) {
            return false;
        }
        Collections.sort(mList, f62336b);
        double d11 = 1.0d;
        double d12 = 1.0d;
        for (int i11 = 0; i11 < mList.size(); i11++) {
            Parcelable parcelable = mList.get(i11);
            if (m67694n(parcelable) != 1 && !m67696p(parcelable) && !m67698r(parcelable) && !m67695o(parcelable) && !m67697q(parcelable)) {
                double dM67691k = m67691k(parcelable);
                if (dM67691k == 0.0d) {
                    m67704t(mList);
                    return true;
                }
                if (m67699s(m67693m(parcelable) == 1 ? d12 : d11, dM67691k)) {
                    m67704t(mList);
                    return true;
                }
                if (m67693m(parcelable) == 1) {
                    d12 = dM67691k;
                } else {
                    d11 = dM67691k;
                }
            }
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.s$a */
    public class a implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object lhs, Object rhs) {
            int iM67694n = C17385s.m67694n(lhs);
            if (C17385s.m67696p(lhs)) {
                return -1;
            }
            if (C17385s.m67698r(lhs)) {
                if (!C17385s.m67696p(rhs)) {
                    return -1;
                }
                return 1;
            }
            if (C17385s.m67695o(lhs)) {
                if (!C17385s.m67696p(rhs) && !C17385s.m67698r(rhs)) {
                    return -1;
                }
                return 1;
            }
            if (!C17385s.m67697q(lhs)) {
                int iM67694n2 = C17385s.m67694n(rhs);
                if (C17385s.m67696p(rhs) || C17385s.m67698r(rhs) || C17385s.m67695o(rhs) || C17385s.m67697q(rhs)) {
                    return 1;
                }
                if (iM67694n == iM67694n2) {
                    int iM67693m = C17385s.m67693m(lhs);
                    int iM67693m2 = C17385s.m67693m(rhs);
                    if (iM67693m != iM67693m2) {
                        return Integer.compare(iM67693m2, iM67693m);
                    }
                    if (iM67694n == -1) {
                        double dM67691k = C17385s.m67691k(lhs);
                        double dM67691k2 = C17385s.m67691k(rhs);
                        if (dM67691k != dM67691k2) {
                            if (dM67691k == 0.0d) {
                                return 1;
                            }
                            if (dM67691k2 == 0.0d || dM67691k < dM67691k2) {
                                return -1;
                            }
                            return 1;
                        }
                    }
                    long jM67692l = C17385s.m67692l(lhs);
                    long jM67692l2 = C17385s.m67692l(rhs);
                    if (jM67692l != jM67692l2) {
                        if (jM67692l > jM67692l2) {
                            return -1;
                        }
                        return 1;
                    }
                    return 0;
                }
                return Integer.compare(iM67694n, iM67694n2);
            }
            if (!C17385s.m67696p(rhs) && !C17385s.m67698r(rhs) && !C17385s.m67695o(rhs)) {
                return -1;
            }
            return 1;
        }
    }

    /* renamed from: k */
    public static double m67691k(Object obj) {
        if (obj instanceof NoteBook) {
            return ((NoteBook) obj).getSort();
        }
        if (obj instanceof Note) {
            return ((Note) obj).getSort();
        }
        return 1.0d;
    }

    /* renamed from: l */
    public static long m67692l(Object obj) {
        if (obj instanceof NoteBook) {
            return ((NoteBook) obj).getUpdateTime();
        }
        if (obj instanceof Note) {
            return ((Note) obj).getUpdateTime();
        }
        return 0L;
    }

    /* renamed from: m */
    public static int m67693m(Object obj) {
        if (obj instanceof NoteBook) {
            return ((NoteBook) obj).getTop();
        }
        if (obj instanceof Note) {
            return ((Note) obj).getTop();
        }
        return 0;
    }

    /* renamed from: n */
    public static int m67694n(Object obj) {
        return obj instanceof NoteBook ? ((NoteBook) obj).getCategory() == 5 ? 0 : -1 : obj instanceof Note ? 1 : 0;
    }

    /* renamed from: o */
    public static boolean m67695o(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), "-4");
    }

    /* renamed from: p */
    public static boolean m67696p(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), "-2");
    }

    /* renamed from: q */
    public static boolean m67697q(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), NoteListViewModel.f67886y);
    }

    /* renamed from: r */
    public static boolean m67698r(Object object) {
        return (object instanceof NoteBook) && C26117w.m106852d(((NoteBook) object).getCid(), "-3");
    }

    /* renamed from: u */
    public static void m67700u(Object obj, double value) {
        if (obj instanceof NoteBook) {
            ((NoteBook) obj).setSort(value);
        } else if (obj instanceof Note) {
            ((Note) obj).setSort(value);
        }
    }

    /* renamed from: i */
    public double m67702i(String noteBookCid, boolean isTop) {
        List<NoteBook> listM67228v = C17334f.m67173u(this.f36805a).m67228v(noteBookCid);
        double sort = 3.0d;
        if (listM67228v != null && !listM67228v.isEmpty()) {
            for (NoteBook noteBook : listM67228v) {
                if (isTop) {
                    if (noteBook.getTop() == 1 && noteBook.getSort() > sort) {
                        sort = noteBook.getSort();
                    }
                } else if (noteBook.getTop() == 0 && noteBook.getSort() > sort) {
                    sort = noteBook.getSort();
                }
            }
        }
        return sort;
    }

    /* renamed from: j */
    public double m67703j(String noteBookCid, boolean isTop) {
        List<NoteBook> listM67228v = C17334f.m67173u(this.f36805a).m67228v(noteBookCid);
        double sort = 3.0d;
        if (listM67228v != null && !listM67228v.isEmpty()) {
            for (NoteBook noteBook : listM67228v) {
                if (isTop) {
                    if (noteBook.getTop() == 1 && noteBook.getSort() < sort) {
                        sort = noteBook.getSort();
                    }
                } else if (noteBook.getTop() == 0 && noteBook.getSort() < sort) {
                    sort = noteBook.getSort();
                }
            }
        }
        return sort;
    }

    /* renamed from: t */
    public final void m67704t(List<? extends Parcelable> mList) {
        Collections.sort(mList, f62336b);
        for (int i11 = 0; i11 < mList.size(); i11++) {
            Parcelable parcelable = mList.get(i11);
            if (parcelable instanceof NoteBook) {
                ((NoteBook) parcelable).setSort(i11 + 2);
            }
        }
    }

    /* renamed from: w */
    public void m67706w(List<? extends Parcelable> listAll) {
        C17334f c17334fM67173u = C17334f.m67173u(this.f36805a);
        for (Parcelable parcelable : listAll) {
            if (parcelable instanceof NoteBook) {
                c17334fM67173u.m67218n0((NoteBook) parcelable);
            }
        }
    }

    public C17385s(Context mContext) {
        super(mContext);
    }

    /* renamed from: v */
    public void m67705v(List<? extends Parcelable> listAll) {
        for (Parcelable parcelable : listAll) {
            if (parcelable instanceof NoteBook) {
                C17334f.m67173u(this.f36805a).m67218n0((NoteBook) parcelable);
            } else if (parcelable instanceof Note) {
                C17337i.m67293t(this.f36805a).m67311V((Note) parcelable, false);
            }
        }
    }
}
