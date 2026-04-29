package p667iz;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import p559ez.C32918c;
import p667iz.C34996e.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iz.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34996e<T extends a> implements InterfaceC34995d {

    /* renamed from: a */
    public volatile T f132427a;

    /* renamed from: b */
    public final SparseArray<T> f132428b = new SparseArray<>();

    /* renamed from: c */
    public Boolean f132429c;

    /* renamed from: d */
    public final b<T> f132430d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.e$a */
    public interface a {
        /* renamed from: a */
        void mo138964a(@NonNull C32918c c32918c);

        int getId();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iz.e$b */
    public interface b<T extends a> {
        /* renamed from: c */
        T mo136598c(int i11);
    }

    @NonNull
    /* renamed from: a */
    public T m138986a(@NonNull C28854g c28854g, @Nullable C32918c c32918c) {
        T t11 = (T) this.f132430d.mo136598c(c28854g.mo115043c());
        synchronized (this) {
            try {
                if (this.f132427a == null) {
                    this.f132427a = t11;
                } else {
                    this.f132428b.put(c28854g.mo115043c(), t11);
                }
                if (c32918c != null) {
                    t11.mo138964a(c32918c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t11;
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: k */
    public boolean mo136589k() {
        Boolean bool = this.f132429c;
        return bool != null && bool.booleanValue();
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: m */
    public void mo136590m(boolean z11) {
        if (this.f132429c == null) {
            this.f132429c = Boolean.valueOf(z11);
        }
    }

    public C34996e(b<T> bVar) {
        this.f132430d = bVar;
    }

    @Nullable
    /* renamed from: b */
    public T m138987b(@NonNull C28854g c28854g, @Nullable C32918c c32918c) {
        T t11;
        int iMo115043c = c28854g.mo115043c();
        synchronized (this) {
            try {
                if (this.f132427a != null && this.f132427a.getId() == iMo115043c) {
                    t11 = this.f132427a;
                } else {
                    t11 = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (t11 == null) {
            t11 = this.f132428b.get(iMo115043c);
        }
        if (t11 == null && mo136589k()) {
            return (T) m138986a(c28854g, c32918c);
        }
        return t11;
    }

    @NonNull
    /* renamed from: c */
    public T m138988c(@NonNull C28854g c28854g, @Nullable C32918c c32918c) {
        T t11;
        int iMo115043c = c28854g.mo115043c();
        synchronized (this) {
            try {
                if (this.f132427a != null && this.f132427a.getId() == iMo115043c) {
                    t11 = this.f132427a;
                    this.f132427a = null;
                } else {
                    t11 = this.f132428b.get(iMo115043c);
                    this.f132428b.remove(iMo115043c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (t11 == null) {
            T t12 = (T) this.f132430d.mo136598c(iMo115043c);
            if (c32918c != null) {
                t12.mo138964a(c32918c);
            }
            return t12;
        }
        return t11;
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: d */
    public void mo136588d(boolean z11) {
        this.f132429c = Boolean.valueOf(z11);
    }
}
