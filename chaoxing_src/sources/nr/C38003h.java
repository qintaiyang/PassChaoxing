package nr;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import io.noties.markwon.image.C34306j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1083xe.C41381a;
import p855p9.C38962a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: nr.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38003h {

    /* renamed from: a */
    public Context f140414a;

    /* renamed from: b */
    public C37998c f140415b;

    /* renamed from: a */
    public int m156532a(int i11) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {i11 + ""};
        int iDelete = !C0264s.m968a(readableDatabase) ? readableDatabase.delete("RemindTable", "remindId = ?", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "RemindTable", "remindId = ?", strArr);
        String[] strArr2 = {i11 + ""};
        if (C0264s.m968a(readableDatabase)) {
            NBSSQLiteInstrumentation.delete(readableDatabase, "imageAttTable", "reminderId = ?", strArr2);
        } else {
            readableDatabase.delete("imageAttTable", "reminderId = ?", strArr2);
        }
        readableDatabase.close();
        return iDelete;
    }

    /* renamed from: b */
    public int m156533b(Long l11) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {l11 + ""};
        int iDelete = !C0264s.m968a(readableDatabase) ? readableDatabase.delete("RemindTable", "createTime = ?", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "RemindTable", "createTime = ?", strArr);
        readableDatabase.close();
        return iDelete;
    }

    /* renamed from: c */
    public ArrayList<RemindBean> m156534c(String str, int i11) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ArrayList<RemindBean> arrayList = new ArrayList<>();
        String[] strArr = {"remindId", C41381a.f150575i, "happenTime", "remindTime", "remindContent", "isRead", "noteJsonString", "needNoti"};
        String[] strArr2 = {str, i11 + ""};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "account=? and isRead=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "account=? and isRead=?", strArr2, null, null, null);
        while (cursorQuery.moveToNext()) {
            RemindBean remindBean = new RemindBean(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "remindId")), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, C41381a.f150575i))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "happenTime"))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "remindTime"))), cursorQuery.getString(C38962a.m158925a(cursorQuery, "remindContent")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "isRead")));
            String string = cursorQuery.getString(C38962a.m158925a(cursorQuery, "noteJsonString"));
            int i12 = cursorQuery.getInt(C38962a.m158925a(cursorQuery, "needNoti"));
            remindBean.setNoteJsonString(string);
            remindBean.setNeedNoti(i12);
            arrayList.add(remindBean);
        }
        cursorQuery.close();
        readableDatabase.close();
        return arrayList;
    }

    /* renamed from: d */
    public RemindBean m156535d() {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {"remindId", C41381a.f150575i, "happenTime", "remindTime", "remindContent", "isRead"};
        String[] strArr2 = {"0", C37996a.f140409d};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "isRead=? and account=?", strArr2, null, null, "happenTime desc") : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "isRead=? and account=?", strArr2, null, null, "happenTime desc");
        RemindBean remindBean = cursorQuery.moveToFirst() ? new RemindBean(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "remindId")), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, C41381a.f150575i))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "happenTime"))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "remindTime"))), cursorQuery.getString(C38962a.m158925a(cursorQuery, "remindContent")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "isRead"))) : null;
        cursorQuery.close();
        readableDatabase.close();
        return remindBean;
    }

    /* renamed from: e */
    public RemindBean m156536e(String str) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {"remindId", C41381a.f150575i, "happenTime", "remindTime", "remindContent", "isRead", "noteJsonString", "needNoti"};
        String[] strArr2 = {C34306j.f129810a + str + C34306j.f129810a, C37996a.f140409d};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "noteJsonString like ? and account=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "noteJsonString like ? and account=?", strArr2, null, null, null);
        RemindBean remindBean = null;
        while (cursorQuery.moveToNext()) {
            RemindBean remindBean2 = new RemindBean(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "remindId")), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, C41381a.f150575i))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "happenTime"))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "remindTime"))), cursorQuery.getString(C38962a.m158925a(cursorQuery, "remindContent")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "isRead")));
            String string = cursorQuery.getString(C38962a.m158925a(cursorQuery, "noteJsonString"));
            int i11 = cursorQuery.getInt(C38962a.m158925a(cursorQuery, "needNoti"));
            remindBean2.setNoteJsonString(string);
            remindBean2.setNeedNoti(i11);
            remindBean = remindBean2;
        }
        cursorQuery.close();
        readableDatabase.close();
        return remindBean;
    }

    /* renamed from: f */
    public int m156537f(int i11) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {"redFlag"};
        String[] strArr2 = {i11 + ""};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "remindId = ?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "remindId = ?", strArr2, null, null, null);
        int i12 = cursorQuery.moveToFirst() ? cursorQuery.getInt(C38962a.m158925a(cursorQuery, "redFlag")) : 1;
        cursorQuery.close();
        readableDatabase.close();
        return i12;
    }

    /* renamed from: g */
    public RemindBean m156538g(Long l11) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {"remindId", C41381a.f150575i, "happenTime", "remindTime", "remindContent", "isRead", "noteJsonString", "needNoti"};
        String[] strArr2 = {l11 + ""};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "createTime=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "createTime=?", strArr2, null, null, null);
        RemindBean remindBean = null;
        while (cursorQuery.moveToNext()) {
            Long l12 = l11;
            RemindBean remindBean2 = new RemindBean(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "remindId")), l12, Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "happenTime"))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "remindTime"))), cursorQuery.getString(C38962a.m158925a(cursorQuery, "remindContent")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "isRead")));
            String string = cursorQuery.getString(C38962a.m158925a(cursorQuery, "noteJsonString"));
            int i11 = cursorQuery.getInt(C38962a.m158925a(cursorQuery, "needNoti"));
            remindBean2.setNoteJsonString(string);
            remindBean2.setNeedNoti(i11);
            remindBean = remindBean2;
            l11 = l12;
        }
        cursorQuery.close();
        readableDatabase.close();
        return remindBean;
    }

    /* renamed from: h */
    public RemindBean m156539h(int i11) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {"remindId", C41381a.f150575i, "happenTime", "remindTime", "remindContent", "isRead", "noteJsonString", "needNoti"};
        String[] strArr2 = {i11 + ""};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "remindId=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "remindId=?", strArr2, null, null, null);
        RemindBean remindBean = null;
        while (cursorQuery.moveToNext()) {
            int i12 = i11;
            RemindBean remindBean2 = new RemindBean(i12, Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, C41381a.f150575i))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "happenTime"))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "remindTime"))), cursorQuery.getString(C38962a.m158925a(cursorQuery, "remindContent")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "isRead")));
            String string = cursorQuery.getString(C38962a.m158925a(cursorQuery, "noteJsonString"));
            int i13 = cursorQuery.getInt(C38962a.m158925a(cursorQuery, "needNoti"));
            remindBean2.setNoteJsonString(string);
            remindBean2.setNeedNoti(i13);
            remindBean = remindBean2;
            i11 = i12;
        }
        cursorQuery.close();
        readableDatabase.close();
        return remindBean;
    }

    /* renamed from: i */
    public int m156540i() {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        String[] strArr = {"redFlag"};
        String[] strArr2 = {"1", C37996a.f140409d};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "redFlag=? and account=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "redFlag=? and account=?", strArr2, null, null, null);
        int count = cursorQuery.getCount();
        cursorQuery.close();
        readableDatabase.close();
        return count;
    }

    /* renamed from: j */
    public ArrayList<RemindBean> m156541j() {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ArrayList<RemindBean> arrayList = new ArrayList<>();
        String[] strArr = {"remindId", C41381a.f150575i, "happenTime", "remindTime", "remindContent", "isRead", "noteJsonString", "needNoti"};
        String[] strArr2 = {"0"};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "isRead=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "isRead=?", strArr2, null, null, null);
        while (cursorQuery.moveToNext()) {
            RemindBean remindBean = new RemindBean(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "remindId")), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, C41381a.f150575i))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "happenTime"))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "remindTime"))), cursorQuery.getString(C38962a.m158925a(cursorQuery, "remindContent")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "isRead")));
            String string = cursorQuery.getString(C38962a.m158925a(cursorQuery, "noteJsonString"));
            int i11 = cursorQuery.getInt(C38962a.m158925a(cursorQuery, "needNoti"));
            remindBean.setNoteJsonString(string);
            remindBean.setNeedNoti(i11);
            arrayList.add(remindBean);
        }
        cursorQuery.close();
        readableDatabase.close();
        return arrayList;
    }

    /* renamed from: k */
    public int m156542k(RemindBean remindBean) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C41381a.f150575i, remindBean.getCreatTime());
        contentValues.put("happenTime", remindBean.getHappenTime());
        contentValues.put("remindTime", remindBean.getRemindTime());
        contentValues.put("remindContent", remindBean.getRemindContent());
        contentValues.put("isRead", Integer.valueOf(remindBean.getIsRead()));
        contentValues.put("redFlag", (Integer) 0);
        contentValues.put("noteJsonString", remindBean.getNoteJsonString());
        contentValues.put("account", C37996a.f140409d);
        contentValues.put("needNoti", Integer.valueOf(remindBean.getNeedNoti()));
        long jInsert = !C0264s.m968a(readableDatabase) ? readableDatabase.insert("RemindTable", null, contentValues) : NBSSQLiteInstrumentation.insert(readableDatabase, "RemindTable", null, contentValues);
        readableDatabase.close();
        return new Long(jInsert).intValue();
    }

    /* renamed from: l */
    public void m156543l(List<RemindBean> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<RemindBean> it = list.iterator();
        while (it.hasNext()) {
            m156542k(it.next());
        }
    }

    /* renamed from: m */
    public ArrayList<RemindBean> m156544m(String str) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ArrayList<RemindBean> arrayList = new ArrayList<>();
        String[] strArr = {"remindId", C41381a.f150575i, "happenTime", "remindTime", "remindContent", "isRead", "noteJsonString", "needNoti"};
        String[] strArr2 = {C34306j.f129810a + str + C34306j.f129810a, C37996a.f140409d};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("RemindTable", strArr, "remindContent like ? and account=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "RemindTable", strArr, "remindContent like ? and account=?", strArr2, null, null, null);
        while (cursorQuery.moveToNext()) {
            RemindBean remindBean = new RemindBean(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "remindId")), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, C41381a.f150575i))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "happenTime"))), Long.valueOf(cursorQuery.getLong(C38962a.m158925a(cursorQuery, "remindTime"))), cursorQuery.getString(C38962a.m158925a(cursorQuery, "remindContent")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "isRead")));
            String string = cursorQuery.getString(C38962a.m158925a(cursorQuery, "noteJsonString"));
            int i11 = cursorQuery.getInt(C38962a.m158925a(cursorQuery, "needNoti"));
            remindBean.setNoteJsonString(string);
            remindBean.setNeedNoti(i11);
            arrayList.add(remindBean);
        }
        cursorQuery.close();
        readableDatabase.close();
        return arrayList;
    }

    /* renamed from: n */
    public int m156545n() {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("redFlag", (Integer) 0);
        int iUpdate = !C0264s.m968a(readableDatabase) ? readableDatabase.update("RemindTable", contentValues, null, null) : NBSSQLiteInstrumentation.update(readableDatabase, "RemindTable", contentValues, null, null);
        readableDatabase.close();
        return new Long(iUpdate).intValue();
    }

    /* renamed from: o */
    public int m156546o(int i11, int i12) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("needNoti", Integer.valueOf(i12));
        String[] strArr = {i11 + ""};
        int iUpdate = !C0264s.m968a(readableDatabase) ? readableDatabase.update("RemindTable", contentValues, "remindId=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "RemindTable", contentValues, "remindId=?", strArr);
        readableDatabase.close();
        return new Long(iUpdate).intValue();
    }

    /* renamed from: p */
    public int m156547p(int i11, int i12) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("isRead", Integer.valueOf(i12));
        String[] strArr = {i11 + ""};
        int iUpdate = !C0264s.m968a(readableDatabase) ? readableDatabase.update("RemindTable", contentValues, "remindId=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "RemindTable", contentValues, "remindId=?", strArr);
        readableDatabase.close();
        return new Long(iUpdate).intValue();
    }

    /* renamed from: q */
    public int m156548q(int i11, int i12) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("redFlag", Integer.valueOf(i12));
        String[] strArr = {i11 + ""};
        int iUpdate = !C0264s.m968a(readableDatabase) ? readableDatabase.update("RemindTable", contentValues, "remindId=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "RemindTable", contentValues, "remindId=?", strArr);
        readableDatabase.close();
        return new Long(iUpdate).intValue();
    }

    /* renamed from: r */
    public int m156549r(RemindBean remindBean) {
        SQLiteDatabase readableDatabase = this.f140415b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C41381a.f150575i, remindBean.getCreatTime());
        contentValues.put("happenTime", remindBean.getHappenTime());
        contentValues.put("remindTime", remindBean.getRemindTime());
        contentValues.put("remindContent", remindBean.getRemindContent());
        contentValues.put("isRead", Integer.valueOf(remindBean.getIsRead()));
        contentValues.put("noteJsonString", remindBean.getNoteJsonString());
        contentValues.put("needNoti", Integer.valueOf(remindBean.getNeedNoti()));
        String[] strArr = {remindBean.getId() + ""};
        int iUpdate = !C0264s.m968a(readableDatabase) ? readableDatabase.update("RemindTable", contentValues, "remindId=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "RemindTable", contentValues, "remindId=?", strArr);
        readableDatabase.close();
        return iUpdate;
    }

    public C38003h(Context context) {
        this.f140415b = new C37998c(context);
        this.f140414a = context;
    }
}
