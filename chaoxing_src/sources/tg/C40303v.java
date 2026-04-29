package tg;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6770j;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tg.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40303v extends AbstractC6770j {

    /* renamed from: d */
    public static final String f146801d = "note_imgs";

    /* renamed from: e */
    public static final String f146802e = "id";

    /* renamed from: h */
    public static final String f146805h = "width";

    /* renamed from: i */
    public static final String f146806i = "height";

    /* renamed from: l */
    public static final String f146809l = "local_path";

    /* renamed from: f */
    public static final String f146803f = "img_url";

    /* renamed from: g */
    public static final String f146804g = "litimg";

    /* renamed from: j */
    public static final String f146807j = "lit_height";

    /* renamed from: k */
    public static final String f146808k = "lit_width";

    /* renamed from: m */
    public static final String f146810m = "file_Uri";

    /* renamed from: n */
    public static final String f146811n = "is_uploadoriginal";

    /* renamed from: o */
    public static final String f146812o = "local_file_time";

    /* renamed from: p */
    public static final String[] f146813p = {"id", f146803f, f146804g, "width", "height", f146807j, f146808k, "local_path", f146810m, f146811n, f146812o};

    /* renamed from: q */
    public static final String[] f146814q = {" text", " text", " text", " integer", " integer", " integer", " integer", " text", " text", " integer", " integer"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f146813p;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f146801d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f146814q;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion >= 218) {
            return super.mo4383e(db2, oldVersion, newVersion);
        }
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, "delete from note_imgs where rowid not in(select max(rowid) from note_imgs group by id)");
        } else {
            db2.execSQL("delete from note_imgs where rowid not in(select max(rowid) from note_imgs group by id)");
        }
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_image on note_imgs(id)");
            return true;
        }
        db2.execSQL("create unique index if not exists idx_select_image on note_imgs(id)");
        return true;
    }
}
