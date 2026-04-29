package hk;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33666o extends AbstractC6770j {

    /* renamed from: A */
    public static final String f128667A = "tocc";

    /* renamed from: B */
    public static final String f128668B = "editor_data_id";

    /* renamed from: C */
    public static final String f128669C = "is_rtf";

    /* renamed from: D */
    public static final String f128670D = "rtf_content";

    /* renamed from: E */
    public static final String f128671E = "extend_param";

    /* renamed from: F */
    public static final String f128672F = "imgs";

    /* renamed from: G */
    public static final String f128673G = "attachment";

    /* renamed from: H */
    public static final String f128674H = "reply";

    /* renamed from: I */
    public static final String f128675I = "issuing_dept_id";

    /* renamed from: J */
    public static final String f128676J = "sourceUrl";

    /* renamed from: L */
    public static final String f128678L = "status";

    /* renamed from: N */
    public static final String f128680N = "sendTag";

    /* renamed from: P */
    public static final String f128682P = "updateTime";

    /* renamed from: R */
    public static final String f128684R = "redDot";

    /* renamed from: S */
    public static final String f128685S = "foldId";

    /* renamed from: T */
    public static final String f128686T = "foldTag";

    /* renamed from: Y */
    public static final String f128691Y = "uuid";

    /* renamed from: d */
    public static final String f128696d = "list_noticeinfo";

    /* renamed from: e */
    public static final String f128697e = "puid";

    /* renamed from: f */
    public static final String f128698f = "id";

    /* renamed from: g */
    public static final String f128699g = "logo";

    /* renamed from: h */
    public static final String f128700h = "title";

    /* renamed from: i */
    public static final String f128701i = "content";

    /* renamed from: j */
    public static final String f128702j = "createrPuid";

    /* renamed from: k */
    public static final String f128703k = "insertTime";

    /* renamed from: l */
    public static final String f128704l = "createrName";

    /* renamed from: m */
    public static final String f128705m = "toNames";

    /* renamed from: n */
    public static final String f128706n = "sourceType";

    /* renamed from: o */
    public static final String f128707o = "tag";

    /* renamed from: p */
    public static final String f128708p = "idCode";

    /* renamed from: q */
    public static final String f128709q = "send_sign";

    /* renamed from: r */
    public static final String f128710r = "top";

    /* renamed from: s */
    public static final String f128711s = "count_all";

    /* renamed from: t */
    public static final String f128712t = "count_read";

    /* renamed from: u */
    public static final String f128713u = "isread";

    /* renamed from: w */
    public static final String f128715w = "folderId";

    /* renamed from: x */
    public static final String f128716x = "letterMode";

    /* renamed from: y */
    public static final String f128717y = "allowComments";

    /* renamed from: z */
    public static final String f128718z = "receiverArray";

    /* renamed from: v */
    public static final String f128714v = "readStatus";

    /* renamed from: K */
    public static final String f128677K = "isProcess";

    /* renamed from: M */
    public static final String f128679M = "issuingArray";

    /* renamed from: O */
    public static final String f128681O = "topTime";

    /* renamed from: Q */
    public static final String f128683Q = "reqSendParams";

    /* renamed from: U */
    public static final String f128687U = "collect";

    /* renamed from: V */
    public static final String f128688V = "collectTime";

    /* renamed from: W */
    public static final String f128689W = "recycle";

    /* renamed from: X */
    public static final String f128690X = "recycleTime";

    /* renamed from: Z */
    public static final String f128692Z = "grayReadTag";

    /* renamed from: a0 */
    public static final String f128693a0 = "rawType";

    /* renamed from: b0 */
    public static final String[] f128694b0 = {"puid", "id", "logo", "title", "content", "createrPuid", "insertTime", "createrName", "toNames", "sourceType", "tag", "idCode", "send_sign", "top", "count_all", "count_read", "isread", f128714v, "folderId", "letterMode", "allowComments", "receiverArray", "tocc", "editor_data_id", "is_rtf", "rtf_content", "extend_param", "imgs", "attachment", "reply", "issuing_dept_id", "sourceUrl", f128677K, "status", f128679M, "sendTag", f128681O, "updateTime", f128683Q, "redDot", "foldId", f128687U, f128688V, f128689W, f128690X, "foldTag", "uuid", f128692Z, f128693a0};

    /* renamed from: c0 */
    public static final String[] f128695c0 = {" integer", " integer", " text", " text", " text", " integer", " integer", " text", " text", " integer", " text", " text", " integer", " integer", " integer", " integer", " integer", " integer", " integer", " text", " integer", " text", " text", " text", " integer", " text", " text", " text", " text", " text", " text", " text", " integer", " integer", " text", " integer", " integer", " integer", " integer", " integer", " integer", " text", " integer", " text", " text", " integer", " text", " integer", " integer"};

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: b */
    public String[] mo4380b() {
        return null;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: a */
    public String[] mo4379a() {
        return f128694b0;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: c */
    public String mo4381c() {
        return f128696d;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: d */
    public String[] mo4382d() {
        return f128695c0;
    }

    @Override // com.chaoxing.core.dao.AbstractC6770j
    /* renamed from: e */
    public boolean mo4383e(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        C6761a.m24574c(db2, this, mo4381c());
        if (oldVersion < 213) {
            if (!C0264s.m968a(db2)) {
                db2.execSQL("UPDATE list_noticeinfo SET redDot = isread where (redDot is null)");
            } else {
                NBSSQLiteInstrumentation.execSQL(db2, "UPDATE list_noticeinfo SET redDot = isread where (redDot is null)");
            }
        }
        if (oldVersion < 221) {
            if (!C0264s.m968a(db2)) {
                db2.execSQL("UPDATE list_noticeinfo SET foldTag = 0 where (foldTag is null)");
            } else {
                NBSSQLiteInstrumentation.execSQL(db2, "UPDATE list_noticeinfo SET foldTag = 0 where (foldTag is null)");
            }
        }
        if (oldVersion < 239) {
            if (!C0264s.m968a(db2)) {
                db2.execSQL("UPDATE list_noticeinfo SET recycle = 0 where (recycle is null)");
                return true;
            }
            NBSSQLiteInstrumentation.execSQL(db2, "UPDATE list_noticeinfo SET recycle = 0 where (recycle is null)");
            return true;
        }
        return true;
    }
}
