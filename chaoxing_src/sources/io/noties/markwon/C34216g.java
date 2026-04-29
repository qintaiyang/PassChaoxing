package io.noties.markwon;

import androidx.annotation.NonNull;
import f40.AbstractC32962a;
import i40.C33833e;
import i40.InterfaceC33832d;
import io.noties.markwon.image.AbstractC34298b;
import io.noties.markwon.image.AbstractC34305i;
import io.noties.markwon.image.C34306j;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34216g {

    /* renamed from: a */
    public final C41116a f129705a;

    /* renamed from: b */
    public final AbstractC34298b f129706b;

    /* renamed from: c */
    public final InterfaceC33832d f129707c;

    /* renamed from: d */
    public final InterfaceC34194c f129708d;

    /* renamed from: e */
    public final AbstractC32962a f129709e;

    /* renamed from: f */
    public final AbstractC34305i f129710f;

    /* renamed from: g */
    public final InterfaceC34311k f129711g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.g$b */
    public static class b {

        /* renamed from: a */
        public C41116a f129712a;

        /* renamed from: b */
        public AbstractC34298b f129713b;

        /* renamed from: c */
        public InterfaceC33832d f129714c;

        /* renamed from: d */
        public InterfaceC34194c f129715d;

        /* renamed from: e */
        public AbstractC32962a f129716e;

        /* renamed from: f */
        public AbstractC34305i f129717f;

        /* renamed from: g */
        public InterfaceC34311k f129718g;

        @NonNull
        /* renamed from: h */
        public b m137617h(@NonNull AbstractC34298b abstractC34298b) {
            this.f129713b = abstractC34298b;
            return this;
        }

        @NonNull
        /* renamed from: i */
        public C34216g m137618i(@NonNull C41116a c41116a, @NonNull InterfaceC34311k interfaceC34311k) {
            this.f129712a = c41116a;
            this.f129718g = interfaceC34311k;
            if (this.f129713b == null) {
                this.f129713b = AbstractC34298b.m137735c();
            }
            if (this.f129714c == null) {
                this.f129714c = new C33833e();
            }
            if (this.f129715d == null) {
                this.f129715d = new C34196d();
            }
            if (this.f129716e == null) {
                this.f129716e = AbstractC32962a.m134001a();
            }
            if (this.f129717f == null) {
                this.f129717f = new C34306j();
            }
            return new C34216g(this);
        }

        @NonNull
        /* renamed from: j */
        public b m137619j(@NonNull AbstractC32962a abstractC32962a) {
            this.f129716e = abstractC32962a;
            return this;
        }

        @NonNull
        /* renamed from: k */
        public b m137620k(@NonNull AbstractC34305i abstractC34305i) {
            this.f129717f = abstractC34305i;
            return this;
        }

        @NonNull
        /* renamed from: l */
        public b m137621l(@NonNull InterfaceC34194c interfaceC34194c) {
            this.f129715d = interfaceC34194c;
            return this;
        }

        @NonNull
        /* renamed from: m */
        public b m137622m(@NonNull InterfaceC33832d interfaceC33832d) {
            this.f129714c = interfaceC33832d;
            return this;
        }
    }

    public C34216g(@NonNull b bVar) {
        this.f129705a = bVar.f129712a;
        this.f129706b = bVar.f129713b;
        this.f129707c = bVar.f129714c;
        this.f129708d = bVar.f129715d;
        this.f129709e = bVar.f129716e;
        this.f129710f = bVar.f129717f;
        this.f129711g = bVar.f129718g;
    }

    @NonNull
    /* renamed from: b */
    public static b m137602b() {
        return new b();
    }

    @NonNull
    /* renamed from: a */
    public AbstractC34298b m137603a() {
        return this.f129706b;
    }

    @NonNull
    /* renamed from: c */
    public AbstractC32962a m137604c() {
        return this.f129709e;
    }

    @NonNull
    /* renamed from: d */
    public AbstractC34305i m137605d() {
        return this.f129710f;
    }

    @NonNull
    /* renamed from: e */
    public InterfaceC34194c m137606e() {
        return this.f129708d;
    }

    @NonNull
    /* renamed from: f */
    public InterfaceC34311k m137607f() {
        return this.f129711g;
    }

    @NonNull
    /* renamed from: g */
    public InterfaceC33832d m137608g() {
        return this.f129707c;
    }

    @NonNull
    /* renamed from: h */
    public C41116a m137609h() {
        return this.f129705a;
    }
}
