package p559ez;

import android.database.Cursor;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ez.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32919d {

    /* renamed from: a */
    public final int f126838a;

    /* renamed from: b */
    public final String f126839b;

    /* renamed from: c */
    public final String f126840c;

    /* renamed from: d */
    public final String f126841d;

    /* renamed from: e */
    public final String f126842e;

    /* renamed from: f */
    public final boolean f126843f;

    /* renamed from: g */
    public final boolean f126844g;

    /* renamed from: a */
    public String m133895a() {
        return this.f126840c;
    }

    /* renamed from: b */
    public String m133896b() {
        return this.f126842e;
    }

    /* renamed from: c */
    public int m133897c() {
        return this.f126838a;
    }

    /* renamed from: d */
    public String m133898d() {
        return this.f126841d;
    }

    /* renamed from: e */
    public String m133899e() {
        return this.f126839b;
    }

    /* renamed from: f */
    public boolean m133900f() {
        return this.f126844g;
    }

    /* renamed from: g */
    public boolean m133901g() {
        return this.f126843f;
    }

    /* renamed from: h */
    public C32918c m133902h() {
        C32918c c32918c = new C32918c(this.f126838a, this.f126839b, new File(this.f126841d), this.f126842e, this.f126843f);
        c32918c.m133894x(this.f126840c);
        c32918c.m133893w(this.f126844g);
        return c32918c;
    }

    public C32919d(Cursor cursor) {
        boolean z11;
        this.f126838a = cursor.getInt(cursor.getColumnIndex("id"));
        this.f126839b = cursor.getString(cursor.getColumnIndex("url"));
        this.f126840c = cursor.getString(cursor.getColumnIndex(InterfaceC32921f.f126853c));
        this.f126841d = cursor.getString(cursor.getColumnIndex(InterfaceC32921f.f126854d));
        this.f126842e = cursor.getString(cursor.getColumnIndex("filename"));
        if (cursor.getInt(cursor.getColumnIndex(InterfaceC32921f.f126856f)) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f126843f = z11;
        this.f126844g = cursor.getInt(cursor.getColumnIndex("chunked")) == 1;
    }
}
