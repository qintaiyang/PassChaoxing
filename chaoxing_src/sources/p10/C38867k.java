package p10;

import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p10.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38867k implements InterfaceC38868l {

    /* renamed from: a */
    public final String f141718a;

    /* renamed from: b */
    public final String f141719b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38867k)) {
            return false;
        }
        C38867k c38867k = (C38867k) obj;
        return C35645f0.m144267g(this.f141718a, c38867k.f141718a) && C35645f0.m144267g(this.f141719b, c38867k.f141719b);
    }

    @Override // p10.InterfaceC38868l
    /* renamed from: a */
    public String mo158690a() {
        return "{\"type\":\"" + this.f141718a + "\",\"producerpeerid\":\"" + this.f141719b + "\"}";
    }

    public int hashCode() {
        return (this.f141718a.hashCode() * 31) + this.f141719b.hashCode();
    }

    @Override // p10.InterfaceC38868l
    public String name() {
        return "newConsumer";
    }

    public String toString() {
        return "NewConsumer(type=" + this.f141718a + ", producerpeerid=" + this.f141719b + ")";
    }

    public C38867k(String type, String producerpeerid) {
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(producerpeerid, "producerpeerid");
        this.f141718a = type;
        this.f141719b = producerpeerid;
    }
}
