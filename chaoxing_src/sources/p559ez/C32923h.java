package p559ez;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.AbstractC28827a;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32923h implements InterfaceC32924i {

    /* renamed from: g */
    public static final int f126863g = 1;

    /* renamed from: a */
    public final SparseArray<C32918c> f126864a;

    /* renamed from: b */
    public final HashMap<String, String> f126865b;

    /* renamed from: c */
    @NonNull
    public final C32925j f126866c;

    /* renamed from: d */
    public final SparseArray<AbstractC28827a> f126867d;

    /* renamed from: e */
    public final List<Integer> f126868e;

    /* renamed from: f */
    public final List<Integer> f126869f;

    public C32923h() {
        this(new SparseArray(), new ArrayList(), new HashMap());
    }

    @Override // p559ez.InterfaceC32924i
    @Nullable
    /* renamed from: f */
    public C32918c mo115052f(int i11) {
        return null;
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: g */
    public boolean mo115053g() {
        return true;
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: h */
    public C32918c mo115054h(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        SparseArray<C32918c> sparseArrayClone;
        synchronized (this) {
            sparseArrayClone = this.f126864a.clone();
        }
        int size = sparseArrayClone.size();
        for (int i11 = 0; i11 < size; i11++) {
            C32918c c32918cValueAt = sparseArrayClone.valueAt(i11);
            if (c32918cValueAt != c32918c && c32918cValueAt.m133887q(c28854g)) {
                return c32918cValueAt;
            }
        }
        return null;
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: k */
    public synchronized int mo115057k(@NonNull C28854g c28854g) {
        Integer numM133919c = this.f126866c.m133919c(c28854g);
        if (numM133919c != null) {
            return numM133919c.intValue();
        }
        int size = this.f126864a.size();
        for (int i11 = 0; i11 < size; i11++) {
            C32918c c32918cValueAt = this.f126864a.valueAt(i11);
            if (c32918cValueAt != null && c32918cValueAt.m133887q(c28854g)) {
                return c32918cValueAt.f126829a;
            }
        }
        int size2 = this.f126867d.size();
        for (int i12 = 0; i12 < size2; i12++) {
            AbstractC28827a abstractC28827aValueAt = this.f126867d.valueAt(i12);
            if (abstractC28827aValueAt != null && abstractC28827aValueAt.m115041a(c28854g)) {
                return abstractC28827aValueAt.mo115043c();
            }
        }
        int iM133916l = m133916l();
        this.f126867d.put(iM133916l, c28854g.m115281V(iM133916l));
        this.f126866c.m133917a(c28854g, iM133916l);
        return iM133916l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        r1 = 0;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int m133916l() {
        int iIntValue;
        int i11 = 0;
        int size = 0;
        int i12 = 0;
        while (true) {
            try {
                iIntValue = 1;
                if (size >= this.f126868e.size()) {
                    break;
                }
                Integer num = this.f126868e.get(size);
                if (num == null) {
                    i11 = i12 + 1;
                    break;
                }
                int iIntValue2 = num.intValue();
                if (i12 != 0) {
                    int i13 = i12 + 1;
                    if (iIntValue2 != i13) {
                        i11 = i13;
                        break;
                    }
                } else if (iIntValue2 != 1) {
                    i11 = 1;
                    break;
                }
                size++;
                i12 = iIntValue2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i11 != 0) {
            iIntValue = i11;
        } else if (!this.f126868e.isEmpty()) {
            List<Integer> list = this.f126868e;
            iIntValue = 1 + list.get(list.size() - 1).intValue();
            size = this.f126868e.size();
        }
        this.f126868e.add(size, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // p559ez.InterfaceC32922g
    public synchronized void remove(int i11) {
        try {
            this.f126864a.remove(i11);
            if (this.f126867d.get(i11) == null) {
                this.f126868e.remove(Integer.valueOf(i11));
            }
            this.f126866c.m133920d(i11);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C32923h(SparseArray<C32918c> sparseArray, List<Integer> list, HashMap<String, String> map, SparseArray<AbstractC28827a> sparseArray2, List<Integer> list2, C32925j c32925j) {
        this.f126867d = sparseArray2;
        this.f126869f = list;
        this.f126864a = sparseArray;
        this.f126865b = map;
        this.f126868e = list2;
        this.f126866c = c32925j;
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: c */
    public void mo115049c(int i11, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause == EndCause.COMPLETED) {
            remove(i11);
        }
    }

    @Override // p559ez.InterfaceC32922g
    @Nullable
    /* renamed from: d */
    public String mo115050d(String str) {
        return this.f126865b.get(str);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: e */
    public boolean mo115051e(int i11) {
        if (this.f126869f.contains(Integer.valueOf(i11))) {
            return false;
        }
        synchronized (this.f126869f) {
            try {
                if (this.f126869f.contains(Integer.valueOf(i11))) {
                    return false;
                }
                this.f126869f.add(Integer.valueOf(i11));
                return true;
            } finally {
            }
        }
    }

    @Override // p559ez.InterfaceC32922g
    public C32918c get(int i11) {
        return this.f126864a.get(i11);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: i */
    public void mo115055i(@NonNull C32918c c32918c, int i11, long j11) throws IOException {
        C32918c c32918c2 = this.f126864a.get(c32918c.f126829a);
        if (c32918c != c32918c2) {
            throw new IOException("Info not on store!");
        }
        c32918c2.m133875e(i11).m133864g(j11);
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: j */
    public boolean mo115056j(int i11) {
        return this.f126869f.contains(Integer.valueOf(i11));
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: p */
    public boolean mo115060p(int i11) {
        boolean zRemove;
        synchronized (this.f126869f) {
            zRemove = this.f126869f.remove(Integer.valueOf(i11));
        }
        return zRemove;
    }

    @Override // p559ez.InterfaceC32922g
    @NonNull
    /* renamed from: b */
    public C32918c mo115048b(@NonNull C28854g c28854g) {
        int iMo115043c = c28854g.mo115043c();
        C32918c c32918c = new C32918c(iMo115043c, c28854g.mo115046h(), c28854g.mo115044d(), c28854g.mo115042b());
        synchronized (this) {
            this.f126864a.put(iMo115043c, c32918c);
            this.f126867d.remove(iMo115043c);
        }
        return c32918c;
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: o */
    public boolean mo115059o(@NonNull C32918c c32918c) {
        String strM133879i = c32918c.m133879i();
        if (c32918c.m133889s() && strM133879i != null) {
            this.f126865b.put(c32918c.m133884n(), strM133879i);
        }
        C32918c c32918c2 = this.f126864a.get(c32918c.f126829a);
        if (c32918c2 != null) {
            if (c32918c2 == c32918c) {
                return true;
            }
            synchronized (this) {
                this.f126864a.put(c32918c.f126829a, c32918c.m133872b());
            }
            return true;
        }
        return false;
    }

    public C32923h(SparseArray<C32918c> sparseArray, List<Integer> list, HashMap<String, String> map) {
        this.f126867d = new SparseArray<>();
        this.f126864a = sparseArray;
        this.f126869f = list;
        this.f126865b = map;
        this.f126866c = new C32925j();
        int size = sparseArray.size();
        this.f126868e = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f126868e.add(Integer.valueOf(sparseArray.valueAt(i11).f126829a));
        }
        Collections.sort(this.f126868e);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: a */
    public void mo115047a(int i11) {
    }
}
