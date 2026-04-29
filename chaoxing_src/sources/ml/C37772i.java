package ml;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.resource.ResControl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.Iterator;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ml.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37772i extends C40293l {

    /* renamed from: c */
    public static C37772i f139359c;

    /* renamed from: b */
    public final InterfaceC6764d<ResControl> f139360b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ml.i$a */
    public class a extends AbstractC6762b<ResControl> {
        public a() {
        }

        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ResControl mo4261a(Cursor cursor) throws SQLiteException {
            ResControl resControl = new ResControl();
            resControl.setAccountKey(m24593h(cursor, C37778o.f139430l));
            resControl.setCataid(m24593h(cursor, "cataId"));
            resControl.setCataName(m24593h(cursor, "cataName"));
            resControl.setAvailable(m24590e(cursor, "available"));
            resControl.setLoginId(m24590e(cursor, "loginId"));
            resControl.setLoginUrl(m24593h(cursor, "loginUrl"));
            resControl.setNeedLogin(m24590e(cursor, "needLogin"));
            resControl.setOtherConfig(m24593h(cursor, "otherConfig"));
            resControl.setUsable(m24593h(cursor, C37778o.f139429k));
            return resControl;
        }
    }

    /* renamed from: i */
    public static C37772i m155397i(Context context) {
        if (f139359c == null) {
            synchronized (C37773j.class) {
                try {
                    if (f139359c == null) {
                        f139359c = new C37772i(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f139359c;
    }

    /* renamed from: g */
    public final ContentValues m155398g(ResControl resControl) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C37778o.f139430l, resControl.getAccountKey());
        contentValues.put("available", Integer.valueOf(resControl.getAvailable()));
        contentValues.put("cataId", resControl.getCataid());
        contentValues.put("cataName", resControl.getCataName());
        contentValues.put("loginId", Integer.valueOf(resControl.getLoginId()));
        contentValues.put("loginUrl", resControl.getLoginUrl());
        contentValues.put("needLogin", Integer.valueOf(resControl.getNeedLogin()));
        contentValues.put("otherConfig", resControl.getOtherConfig());
        contentValues.put(C37778o.f139429k, resControl.getUsable());
        return contentValues;
    }

    /* renamed from: h */
    public ResControl m155399h(String cataId) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String[] strArr = C37778o.f139432n;
        String[] strArr2 = new String[0];
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.query(C37778o.f139422d, strArr, "cataId = ?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseM163641i, C37778o.f139422d, strArr, "cataId = ?", strArr2, null, null, null);
        ResControl resControlMo4261a = (cursorQuery == null || !cursorQuery.moveToNext()) ? null : this.f139360b.mo4261a(cursorQuery);
        cursorQuery.close();
        return resControlMo4261a;
    }

    /* renamed from: j */
    public void m155400j(List<ResControl> controlList) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        sQLiteDatabaseM163641i.beginTransaction();
        NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C37778o.f139422d, null, null);
        Iterator<ResControl> it = controlList.iterator();
        while (it.hasNext()) {
            NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C37778o.f139422d, null, m155398g(it.next()));
        }
        sQLiteDatabaseM163641i.setTransactionSuccessful();
        sQLiteDatabaseM163641i.endTransaction();
    }

    public C37772i(Context context) {
        super(context);
        this.f139360b = new a();
    }
}
