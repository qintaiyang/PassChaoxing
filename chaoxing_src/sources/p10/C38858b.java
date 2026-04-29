package p10;

import androidx.collection.C0990a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36680l0;
import kotlin.text.C36707z;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38858b implements InterfaceC38857a {

    /* renamed from: a */
    public final String f141687a;

    /* renamed from: b */
    public final String f141688b;

    /* renamed from: c */
    public final int f141689c;

    /* renamed from: d */
    public final InterfaceC38868l f141690d;

    /* renamed from: e */
    public final String f141691e;

    /* renamed from: f */
    public final long f141692f;

    /* renamed from: g */
    public final long f141693g;

    public C38858b(String peerid, String roomid, int i11, InterfaceC38868l method, String role, long j11, long j12) {
        C35645f0.m144276p(peerid, "peerid");
        C35645f0.m144276p(roomid, "roomid");
        C35645f0.m144276p(method, "method");
        C35645f0.m144276p(role, "role");
        this.f141687a = peerid;
        this.f141688b = roomid;
        this.f141689c = i11;
        this.f141690d = method;
        this.f141691e = role;
        this.f141692f = j11;
        this.f141693g = j12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38858b)) {
            return false;
        }
        C38858b c38858b = (C38858b) obj;
        return C35645f0.m144267g(this.f141687a, c38858b.f141687a) && C35645f0.m144267g(this.f141688b, c38858b.f141688b) && this.f141689c == c38858b.f141689c && C35645f0.m144267g(this.f141690d, c38858b.f141690d) && C35645f0.m144267g(this.f141691e, c38858b.f141691e) && this.f141692f == c38858b.f141692f && this.f141693g == c38858b.f141693g;
    }

    /* renamed from: c */
    public static /* synthetic */ C38858b m158664c(C38858b c38858b, String str, String str2, int i11, InterfaceC38868l interfaceC38868l, String str3, long j11, long j12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = c38858b.f141687a;
        }
        if ((i12 & 2) != 0) {
            str2 = c38858b.f141688b;
        }
        if ((i12 & 4) != 0) {
            i11 = c38858b.f141689c;
        }
        if ((i12 & 8) != 0) {
            interfaceC38868l = c38858b.f141690d;
        }
        if ((i12 & 16) != 0) {
            str3 = c38858b.f141691e;
        }
        if ((i12 & 32) != 0) {
            j11 = c38858b.f141692f;
        }
        if ((i12 & 64) != 0) {
            j12 = c38858b.f141693g;
        }
        long j13 = j12;
        long j14 = j11;
        String str4 = str3;
        int i13 = i11;
        return c38858b.m158665b(str, str2, i13, interfaceC38868l, str4, j14, j13);
    }

    @Override // p10.InterfaceC38857a
    /* renamed from: a */
    public String mo158663a() {
        return C36707z.m150560v("\n        {\"peerid\":\"" + this.f141687a + "\",\"roomid\":\"" + this.f141688b + "\",\"requestid\":" + this.f141689c + ",\"role\":\"" + this.f141691e + "\",\"requesttime\":" + this.f141692f + ",\"responsetime\":" + this.f141693g + ",\"method\":\"" + this.f141690d.name() + "\"," + C36680l0.m150090D4(C36680l0.m150246x4(this.f141690d.mo158690a(), "{"), C37850f.f139769d) + "}\n    ");
    }

    /* renamed from: b */
    public final C38858b m158665b(String peerid, String roomid, int i11, InterfaceC38868l method, String role, long j11, long j12) {
        C35645f0.m144276p(peerid, "peerid");
        C35645f0.m144276p(roomid, "roomid");
        C35645f0.m144276p(method, "method");
        C35645f0.m144276p(role, "role");
        return new C38858b(peerid, roomid, i11, method, role, j11, j12);
    }

    /* renamed from: d */
    public final String m158666d() {
        return this.f141687a;
    }

    /* renamed from: e */
    public final int m158667e() {
        return this.f141689c;
    }

    /* renamed from: f */
    public final String m158668f() {
        return this.f141688b;
    }

    public int hashCode() {
        return (((((((((((this.f141687a.hashCode() * 31) + this.f141688b.hashCode()) * 31) + this.f141689c) * 31) + this.f141690d.hashCode()) * 31) + this.f141691e.hashCode()) * 31) + C0990a.m1535a(this.f141692f)) * 31) + C0990a.m1535a(this.f141693g);
    }

    public String toString() {
        return "LogEntity(peerid=" + this.f141687a + ", roomid=" + this.f141688b + ", requestid=" + this.f141689c + ", method=" + this.f141690d + ", role=" + this.f141691e + ", requesttime=" + this.f141692f + ", responsetime=" + this.f141693g + ")";
    }

    public /* synthetic */ C38858b(String str, String str2, int i11, InterfaceC38868l interfaceC38868l, String str3, long j11, long j12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i11, interfaceC38868l, str3, (i12 & 32) != 0 ? System.currentTimeMillis() : j11, (i12 & 64) != 0 ? 0L : j12);
    }
}
