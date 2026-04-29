package nl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.resource.flower.PetalStandardValueItem;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: nl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37968a extends C40293l {

    /* renamed from: c */
    public static C37968a f140335c;

    /* renamed from: b */
    public final InterfaceC6764d<PetalStandardValueItem> f140336b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nl.a$a */
    public class a extends AbstractC6762b<PetalStandardValueItem> {
        public a() {
        }

        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public PetalStandardValueItem mo4261a(Cursor cursor) throws SQLiteException {
            PetalStandardValueItem petalStandardValueItem = new PetalStandardValueItem();
            petalStandardValueItem.setFlowerType(m24590e(cursor, C37969b.f140342h));
            petalStandardValueItem.setPetals(m24590e(cursor, C37969b.f140340f));
            petalStandardValueItem.setStage(m24590e(cursor, C37969b.f140341g));
            petalStandardValueItem.setSvalue(m24590e(cursor, C37969b.f140343i));
            petalStandardValueItem.setEvalue(m24590e(cursor, C37969b.f140344j));
            petalStandardValueItem.setPercentage(m24590e(cursor, C37969b.f140346l));
            return petalStandardValueItem;
        }
    }

    /* renamed from: h */
    public synchronized boolean m156431h() {
        SQLiteDatabase sQLiteDatabaseM163641i;
        try {
            sQLiteDatabaseM163641i = this.f146790a.m163641i();
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37969b.f140338d, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37969b.f140338d, null, null)) > 0;
    }

    /* renamed from: i */
    public synchronized boolean m156432i(String ftype) {
        SQLiteDatabase sQLiteDatabaseM163641i;
        String[] strArr;
        try {
            sQLiteDatabaseM163641i = this.f146790a.m163641i();
            strArr = new String[]{ftype};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.delete(C37969b.f140338d, "ftype = ? ", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37969b.f140338d, "ftype = ? ", strArr)) > 0;
    }

    /* renamed from: l */
    public synchronized boolean m156434l(PetalStandardValueItem standardValueItem) {
        SQLiteDatabase sQLiteDatabaseM163641i;
        ContentValues contentValuesM156430g;
        try {
            sQLiteDatabaseM163641i = this.f146790a.m163641i();
            contentValuesM156430g = m156430g(standardValueItem);
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C37969b.f140338d, null, contentValuesM156430g) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37969b.f140338d, null, contentValuesM156430g)) > 0;
    }

    /* renamed from: m */
    public synchronized boolean m156435m(PetalStandardValueItem standardValueItem) {
        if (m156437o(standardValueItem)) {
            return m156439q(standardValueItem);
        }
        return m156434l(standardValueItem);
    }

    /* renamed from: q */
    public synchronized boolean m156439q(PetalStandardValueItem standardValueItem) {
        SQLiteDatabase sQLiteDatabaseM163641i;
        ContentValues contentValuesM156430g;
        String[] strArr;
        try {
            sQLiteDatabaseM163641i = this.f146790a.m163641i();
            contentValuesM156430g = m156430g(standardValueItem);
            strArr = new String[]{standardValueItem.getFlowerType() + "", standardValueItem.getPetals() + "", standardValueItem.getStage() + ""};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.update(C37969b.f140338d, contentValuesM156430g, "ftype = ? and petals = ? and stage = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabaseM163641i, C37969b.f140338d, contentValuesM156430g, "ftype = ? and petals = ? and stage = ?", strArr)) > 0;
    }

    /* renamed from: j */
    public static C37968a m156429j(Context context) {
        if (f140335c == null) {
            synchronized (C37968a.class) {
                try {
                    if (f140335c == null) {
                        f140335c = new C37968a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f140335c;
    }

    /* renamed from: g */
    public final ContentValues m156430g(PetalStandardValueItem value) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C37969b.f140340f, Integer.valueOf(value.getPetals()));
        contentValues.put(C37969b.f140341g, Integer.valueOf(value.getStage()));
        contentValues.put(C37969b.f140342h, Integer.valueOf(value.getFlowerType()));
        contentValues.put(C37969b.f140343i, Integer.valueOf(value.getSvalue()));
        contentValues.put(C37969b.f140344j, Integer.valueOf(value.getEvalue()));
        contentValues.put(C37969b.f140346l, Integer.valueOf(value.getPercentage()));
        return contentValues;
    }

    /* renamed from: k */
    public List<PetalStandardValueItem> m156433k(int ftype) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {ftype + ""};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37969b.f140338d, null, "ftype = ? ", strArr, null, null, "petals, stage") : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37969b.f140338d, null, "ftype = ? ", strArr, null, null, "petals, stage"), this.f140336b);
    }

    /* renamed from: n */
    public boolean m156436n() {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37969b.f140338d, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37969b.f140338d, null, null, null, null, null, null));
    }

    /* renamed from: o */
    public boolean m156437o(PetalStandardValueItem standardValueItem) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String[] strArr = {standardValueItem.getFlowerType() + "", standardValueItem.getPetals() + "", standardValueItem.getStage() + ""};
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37969b.f140338d, null, "ftype = ? and petals = ? and stage = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37969b.f140338d, null, "ftype = ? and petals = ? and stage = ?", strArr, null, null, null));
    }

    /* renamed from: p */
    public boolean m156438p(int type1, int type2) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = "ftype = " + type1 + " or " + C37969b.f140342h + " = " + type2;
        return exist(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.query(C37969b.f140338d, null, str, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163640h, C37969b.f140338d, null, str, null, null, null, null));
    }

    public C37968a(Context context) {
        super(context);
        this.f140336b = new a();
    }
}
