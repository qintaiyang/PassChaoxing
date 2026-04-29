package p921rh;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C39568a extends SQLiteOpenHelper {

    /* renamed from: b */
    public static final String f143583b = "a";

    /* renamed from: a */
    public Context f143584a;

    public C39568a(Context context) {
        super(context, C39569b.f143585a, (SQLiteDatabase.CursorFactory) null, 1);
        this.f143584a = context;
    }

    public C39568a(Context context, String name, int version) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, version);
        this.f143584a = context;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        C6335d.m22919d().mo22905d(f143583b, "inner onCreate called");
        if (!C0264s.m968a(db2)) {
            db2.execSQL("CREATE TABLE tb_feedback (_id INTEGER PRIMARY KEY AUTOINCREMENT, id INTEGER, message_type INTEGER, media_type INTEGER, content TEXT, image_url TEXT, image_name TEXT, owner TEXT, school_id INTEGER, time INTEGER, state INTEGER, sign INTEGER, info TEXT);");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE TABLE tb_feedback (_id INTEGER PRIMARY KEY AUTOINCREMENT, id INTEGER, message_type INTEGER, media_type INTEGER, content TEXT, image_url TEXT, image_name TEXT, owner TEXT, school_id INTEGER, time INTEGER, state INTEGER, sign INTEGER, info TEXT);");
        }
        String string = this.f143584a.getString(C8207R.string.feedback_hint);
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", (Integer) (-1));
        contentValues.put("message_type", (Integer) 2);
        contentValues.put(C39569b.a.f143591d, (Integer) 1);
        contentValues.put("content", string);
        contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("state", (Integer) 0);
        if (!C0264s.m968a(db2)) {
            db2.insert("tb_feedback", "id", contentValues);
        } else {
            NBSSQLiteInstrumentation.insert(db2, "tb_feedback", "id", contentValues);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f143583b;
        abstractC6346oM22919d.mo22905d(str, "inner onUpgrade called");
        C6335d.m22919d().mo22911w(str, "Upgrade database from version " + oldVersion + " to " + newVersion + " , which will destroy all old data");
        if (!C0264s.m968a(db2)) {
            db2.execSQL("DROP TABLE IF EXISTS tb_feedback");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "DROP TABLE IF EXISTS tb_feedback");
        }
        onCreate(db2);
    }

    public C39568a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
        this.f143584a = context;
    }
}
