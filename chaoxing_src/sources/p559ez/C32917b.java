package p559ez;

import android.database.Cursor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32917b {

    /* renamed from: a */
    public final int f126825a;

    /* renamed from: b */
    public final long f126826b;

    /* renamed from: c */
    public final long f126827c;

    /* renamed from: d */
    public final long f126828d;

    /* renamed from: a */
    public int m133866a() {
        return this.f126825a;
    }

    /* renamed from: b */
    public long m133867b() {
        return this.f126827c;
    }

    /* renamed from: c */
    public long m133868c() {
        return this.f126828d;
    }

    /* renamed from: d */
    public long m133869d() {
        return this.f126826b;
    }

    /* renamed from: e */
    public C32916a m133870e() {
        return new C32916a(this.f126826b, this.f126827c, this.f126828d);
    }

    public C32917b(Cursor cursor) {
        this.f126825a = cursor.getInt(cursor.getColumnIndex(InterfaceC32921f.f126858h));
        this.f126826b = cursor.getInt(cursor.getColumnIndex(InterfaceC32921f.f126860j));
        this.f126827c = cursor.getInt(cursor.getColumnIndex(InterfaceC32921f.f126861k));
        this.f126828d = cursor.getInt(cursor.getColumnIndex(InterfaceC32921f.f126862l));
    }
}
