package p559ez;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.breakpoint.BreakpointStoreOnSQLite;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p559ez.C32927l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32926k implements C32927l.a, InterfaceC32924i {

    /* renamed from: e */
    public static final String f126872e = "RemitStoreOnSQLite";

    /* renamed from: a */
    @NonNull
    public final C32928m f126873a;

    /* renamed from: b */
    @NonNull
    public final BreakpointStoreOnSQLite f126874b;

    /* renamed from: c */
    @NonNull
    public final C32920e f126875c;

    /* renamed from: d */
    @NonNull
    public final InterfaceC32924i f126876d;

    public C32926k(@NonNull BreakpointStoreOnSQLite breakpointStoreOnSQLite) {
        this.f126873a = new C32928m(this);
        this.f126874b = breakpointStoreOnSQLite;
        this.f126876d = breakpointStoreOnSQLite.f108464b;
        this.f126875c = breakpointStoreOnSQLite.f108463a;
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
        return false;
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: a */
    public void mo115047a(int i11) {
        this.f126874b.mo115047a(i11);
        this.f126873a.m133938d(i11);
    }

    @Override // p559ez.InterfaceC32922g
    @NonNull
    /* renamed from: b */
    public C32918c mo115048b(@NonNull C28854g c28854g) throws IOException {
        return this.f126873a.m133937c(c28854g.mo115043c()) ? this.f126876d.mo115048b(c28854g) : this.f126874b.mo115048b(c28854g);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: c */
    public void mo115049c(int i11, @NonNull EndCause endCause, @Nullable Exception exc) {
        this.f126876d.mo115049c(i11, endCause, exc);
        if (endCause == EndCause.COMPLETED) {
            this.f126873a.m133935a(i11);
        } else {
            this.f126873a.m133936b(i11);
        }
    }

    @Override // p559ez.InterfaceC32922g
    @Nullable
    /* renamed from: d */
    public String mo115050d(String str) {
        return this.f126874b.mo115050d(str);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: e */
    public boolean mo115051e(int i11) {
        return this.f126874b.mo115051e(i11);
    }

    @Override // p559ez.InterfaceC32922g
    @Nullable
    public C32918c get(int i11) {
        return this.f126874b.get(i11);
    }

    @Override // p559ez.InterfaceC32922g
    @Nullable
    /* renamed from: h */
    public C32918c mo115054h(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        return this.f126874b.mo115054h(c28854g, c32918c);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: i */
    public void mo115055i(@NonNull C32918c c32918c, int i11, long j11) throws IOException {
        if (this.f126873a.m133937c(c32918c.m133881k())) {
            this.f126876d.mo115055i(c32918c, i11, j11);
        } else {
            this.f126874b.mo115055i(c32918c, i11, j11);
        }
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: j */
    public boolean mo115056j(int i11) {
        return this.f126874b.mo115056j(i11);
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: k */
    public int mo115057k(@NonNull C28854g c28854g) {
        return this.f126874b.mo115057k(c28854g);
    }

    @Override // p559ez.C32927l.a
    /* renamed from: l */
    public void mo133922l(int i11) {
        this.f126875c.m133915v(i11);
    }

    @Override // p559ez.C32927l.a
    /* renamed from: m */
    public void mo133923m(List<Integer> list) throws IOException {
        SQLiteDatabase writableDatabase = this.f126875c.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                mo133924n(it.next().intValue());
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        } catch (Throwable th2) {
            writableDatabase.endTransaction();
            throw th2;
        }
    }

    @Override // p559ez.C32927l.a
    /* renamed from: n */
    public void mo133924n(int i11) throws IOException {
        this.f126875c.m133915v(i11);
        C32918c c32918c = this.f126876d.get(i11);
        if (c32918c == null || c32918c.m133879i() == null || c32918c.m133883m() <= 0) {
            return;
        }
        this.f126875c.m133905a(c32918c);
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: o */
    public boolean mo115059o(@NonNull C32918c c32918c) throws IOException {
        return this.f126873a.m133937c(c32918c.m133881k()) ? this.f126876d.mo115059o(c32918c) : this.f126874b.mo115059o(c32918c);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: p */
    public boolean mo115060p(int i11) {
        return this.f126874b.mo115060p(i11);
    }

    @Override // p559ez.InterfaceC32922g
    public void remove(int i11) {
        this.f126876d.remove(i11);
        this.f126873a.m133935a(i11);
    }

    /* renamed from: q */
    public static void m133921q(int i11) {
        InterfaceC32922g interfaceC32922gM115326a = C28856i.m115325l().m115326a();
        if (interfaceC32922gM115326a instanceof C32926k) {
            ((C32926k) interfaceC32922gM115326a).f126873a.f126886b = Math.max(0, i11);
        } else {
            throw new IllegalStateException("The current store is " + interfaceC32922gM115326a + " not RemitStoreOnSQLite!");
        }
    }

    public C32926k(@NonNull C32928m c32928m, @NonNull BreakpointStoreOnSQLite breakpointStoreOnSQLite, @NonNull InterfaceC32924i interfaceC32924i, @NonNull C32920e c32920e) {
        this.f126873a = c32928m;
        this.f126874b = breakpointStoreOnSQLite;
        this.f126876d = interfaceC32924i;
        this.f126875c = c32920e;
    }
}
