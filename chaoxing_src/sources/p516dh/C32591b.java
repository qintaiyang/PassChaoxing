package p516dh;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import ch.C3192b;
import com.chaoxing.core.dao.AbstractC6762b;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.mobile.downloadspecial.bean.SpecialForChapterItem;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import tg.C40293l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dh.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32591b extends C40293l {

    /* renamed from: b */
    public static C32591b f125954b;

    /* renamed from: c */
    public static final InterfaceC6764d<SpecialForChapterItem> f125955c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dh.b$a */
    public class a extends AbstractC6762b<SpecialForChapterItem> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public SpecialForChapterItem mo4261a(Cursor cursor) throws SQLiteException {
            SpecialForChapterItem specialForChapterItem = new SpecialForChapterItem();
            specialForChapterItem.setPuid(m24593h(cursor, "user_id"));
            specialForChapterItem.setSpecialId(m24593h(cursor, C3192b.f3927f));
            specialForChapterItem.setDownloadUrl(m24593h(cursor, "downloadUrl"));
            specialForChapterItem.setChapterCount(m24590e(cursor, "chapter_count"));
            specialForChapterItem.setStatus(m24590e(cursor, "status"));
            return specialForChapterItem;
        }
    }

    /* renamed from: i */
    public static SpecialForChapterItem m132517i(String specialId, String downloadUrl, int status) {
        SpecialForChapterItem specialForChapterItem = new SpecialForChapterItem();
        specialForChapterItem.setStatus(status);
        specialForChapterItem.setDownloadUrl(downloadUrl);
        specialForChapterItem.setSpecialId(specialId);
        specialForChapterItem.setPuid(AccountManager.m97946E().m97969F().getPuid());
        return specialForChapterItem;
    }

    /* renamed from: l */
    public static C32591b m132518l(Context context) {
        if (f125954b == null) {
            synchronized (C32591b.class) {
                try {
                    if (f125954b == null) {
                        f125954b = new C32591b(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f125954b;
    }

    /* renamed from: m */
    private String m132519m() {
        return "specialId = ? ";
    }

    /* renamed from: g */
    public long m132520g(SpecialForChapterItem log) throws InterruptedException {
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        ContentValues contentValuesM132521h = m132521h(log);
        return !C0264s.m968a(sQLiteDatabaseM163641i) ? sQLiteDatabaseM163641i.insert(C3192b.f3925d, null, contentValuesM132521h) : NBSSQLiteInstrumentation.insert(sQLiteDatabaseM163641i, C3192b.f3925d, null, contentValuesM132521h);
    }

    /* renamed from: h */
    public final ContentValues m132521h(SpecialForChapterItem log) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", log.getPuid());
        contentValues.put(C3192b.f3927f, log.getSpecialId());
        contentValues.put("downloadUrl", log.getDownloadUrl());
        contentValues.put("chapter_count", Integer.valueOf(log.getChapterCount()));
        contentValues.put("status", Integer.valueOf(log.getStatus()));
        return contentValues;
    }

    /* renamed from: k */
    public List<SpecialForChapterItem> m132523k(String specialId) {
        SQLiteDatabase sQLiteDatabaseM163640h = this.f146790a.m163640h();
        String str = "SELECT * FROM tb_special_for_chapter WHERE " + m132519m();
        String[] strArr = {specialId};
        return query(!C0264s.m968a(sQLiteDatabaseM163640h) ? sQLiteDatabaseM163640h.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163640h, str, strArr), f125955c);
    }

    public C32591b(Context context) throws SQLException {
        super(context);
        C6761a.m24577f(this.f146790a.m163641i(), new C3192b(), C3192b.f3925d);
    }

    /* renamed from: j */
    public int m132522j(String specialId) throws InterruptedException {
        if (C26117w.m106867s(specialId)) {
            return -1;
        }
        SQLiteDatabase sQLiteDatabaseM163641i = this.f146790a.m163641i();
        String strM132519m = m132519m();
        String[] strArr = {specialId};
        if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
            return sQLiteDatabaseM163641i.delete(C3192b.f3925d, strM132519m, strArr);
        }
        return NBSSQLiteInstrumentation.delete(sQLiteDatabaseM163641i, C3192b.f3925d, strM132519m, strArr);
    }
}
