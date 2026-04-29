package com.liulishuo.okdownload.core.breakpoint;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;
import p559ez.C32918c;
import p559ez.C32920e;
import p559ez.C32923h;
import p559ez.C32926k;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BreakpointStoreOnSQLite implements InterfaceC32924i {

    /* renamed from: c */
    public static final String f108462c = "BreakpointStoreOnSQLite";

    /* renamed from: a */
    public final C32920e f108463a;

    /* renamed from: b */
    public final C32923h f108464b;

    public BreakpointStoreOnSQLite(C32920e c32920e, C32923h c32923h) {
        this.f108463a = c32920e;
        this.f108464b = c32923h;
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
        this.f108464b.mo115047a(i11);
    }

    @Override // p559ez.InterfaceC32922g
    @NonNull
    /* renamed from: b */
    public C32918c mo115048b(@NonNull C28854g c28854g) throws IOException {
        C32918c c32918cMo115048b = this.f108464b.mo115048b(c28854g);
        this.f108463a.m133905a(c32918cMo115048b);
        return c32918cMo115048b;
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: c */
    public void mo115049c(int i11, @NonNull EndCause endCause, @Nullable Exception exc) {
        this.f108464b.mo115049c(i11, endCause, exc);
        if (endCause == EndCause.COMPLETED) {
            this.f108463a.m133915v(i11);
        }
    }

    @NonNull
    public InterfaceC32924i createRemitSelf() {
        return new C32926k(this);
    }

    @Override // p559ez.InterfaceC32922g
    @Nullable
    /* renamed from: d */
    public String mo115050d(String str) {
        return this.f108464b.mo115050d(str);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: e */
    public boolean mo115051e(int i11) {
        if (!this.f108464b.mo115051e(i11)) {
            return false;
        }
        this.f108463a.m133913p(i11);
        return true;
    }

    @Override // p559ez.InterfaceC32922g
    @Nullable
    public C32918c get(int i11) {
        return this.f108464b.get(i11);
    }

    @Override // p559ez.InterfaceC32922g
    @Nullable
    /* renamed from: h */
    public C32918c mo115054h(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        return this.f108464b.mo115054h(c28854g, c32918c);
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: i */
    public void mo115055i(@NonNull C32918c c32918c, int i11, long j11) throws IOException {
        this.f108464b.mo115055i(c32918c, i11, j11);
        this.f108463a.m133906f0(c32918c, i11, c32918c.m133875e(i11).m133860c());
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: j */
    public boolean mo115056j(int i11) {
        return this.f108464b.mo115056j(i11);
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: k */
    public int mo115057k(@NonNull C28854g c28854g) {
        return this.f108464b.mo115057k(c28854g);
    }

    /* renamed from: l */
    public void m115058l() {
        this.f108463a.close();
    }

    @Override // p559ez.InterfaceC32922g
    /* renamed from: o */
    public boolean mo115059o(@NonNull C32918c c32918c) throws IOException {
        boolean zMo115059o = this.f108464b.mo115059o(c32918c);
        this.f108463a.m133912l0(c32918c);
        String strM133879i = c32918c.m133879i();
        C28829c.m115075i(f108462c, "update " + c32918c);
        if (c32918c.m133889s() && strM133879i != null) {
            this.f108463a.m133910i0(c32918c.m133884n(), strM133879i);
        }
        return zMo115059o;
    }

    @Override // p559ez.InterfaceC32924i
    /* renamed from: p */
    public boolean mo115060p(int i11) {
        if (!this.f108464b.mo115060p(i11)) {
            return false;
        }
        this.f108463a.m133911j(i11);
        return true;
    }

    @Override // p559ez.InterfaceC32922g
    public void remove(int i11) {
        this.f108464b.remove(i11);
        this.f108463a.m133915v(i11);
    }

    public BreakpointStoreOnSQLite(Context context) {
        C32920e c32920e = new C32920e(context.getApplicationContext());
        this.f108463a = c32920e;
        this.f108464b = new C32923h(c32920e.m133909i(), c32920e.m133907g(), c32920e.m133908h());
    }
}
