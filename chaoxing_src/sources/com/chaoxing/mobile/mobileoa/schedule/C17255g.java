package com.chaoxing.mobile.mobileoa.schedule;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17255g {

    /* renamed from: c */
    public static C17255g f61642c;

    /* renamed from: a */
    public Context f61643a;

    /* renamed from: b */
    public C17254f f61644b;

    /* renamed from: M */
    public int m66803M(String currentAccount) {
        try {
            SQLiteDatabase readableDatabase = C17254f.m66789a(this.f61643a).getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("doType", (Integer) 0);
            String[] strArr = {"3"};
            if (C0264s.m968a(readableDatabase)) {
                NBSSQLiteInstrumentation.delete(readableDatabase, "LabelTable", "doType = ?", strArr);
            } else {
                readableDatabase.delete("LabelTable", "doType = ?", strArr);
            }
            String[] strArr2 = {currentAccount};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("LabelTable", contentValues, "account=?", strArr2) : NBSSQLiteInstrumentation.update(readableDatabase, "LabelTable", contentValues, "account=?", strArr2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: N */
    public int m66804N(String currentAccount) {
        try {
            SQLiteDatabase readableDatabase = C17254f.m66789a(this.f61643a).getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("doType", (Integer) 0);
            String[] strArr = {"3"};
            if (C0264s.m968a(readableDatabase)) {
                NBSSQLiteInstrumentation.delete(readableDatabase, "ScheduleTable", "doType = ?", strArr);
            } else {
                readableDatabase.delete("ScheduleTable", "doType = ?", strArr);
            }
            String[] strArr2 = {currentAccount};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "account=?", strArr2) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "account=?", strArr2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: j */
    public ScheduleLabelInfo m66828j(int i11) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor = null;
        scheduleLabelInfo = null;
        scheduleLabelInfo = null;
        ScheduleLabelInfo scheduleLabelInfo = null;
        ScheduleLabelInfo scheduleLabelInfo2 = null;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"id", "labelname", "account", "creattime", "sid", "doType"};
            String[] strArr2 = {i11 + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "sid=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "sid=?", strArr2, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToNext()) {
                            ScheduleLabelInfo scheduleLabelInfo3 = new ScheduleLabelInfo();
                            try {
                                int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("labelname"));
                                long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("doType"));
                                scheduleLabelInfo3.setCid(i12);
                                scheduleLabelInfo3.setLabelname(string);
                                scheduleLabelInfo3.setCreattime(j11);
                                scheduleLabelInfo3.setAccount(string2);
                                scheduleLabelInfo3.setDoType(i13);
                                scheduleLabelInfo3.setSid(i11);
                                scheduleLabelInfo = scheduleLabelInfo3;
                            } catch (Exception unused) {
                                scheduleLabelInfo2 = scheduleLabelInfo3;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return scheduleLabelInfo2;
                            }
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return scheduleLabelInfo;
        } catch (Exception unused3) {
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: k */
    public boolean m66829k(String account, String labelName) {
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"labelname", "account"};
            String[] strArr2 = {labelName, account};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "labelname=? and account=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "labelname=? and account=?", strArr2, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.getCount() >= 1) {
                    cursorQuery.close();
                    return true;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* renamed from: m */
    public boolean m66831m(int sid) {
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"sid"};
            String[] strArr2 = {sid + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "sid=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "sid=?", strArr2, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.getCount() >= 1) {
                    cursorQuery.close();
                    return true;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* renamed from: u */
    public boolean m66839u(int sid) {
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"sid"};
            String[] strArr2 = {sid + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "sid=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "sid=?", strArr2, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.getCount() >= 1) {
                    cursorQuery.close();
                    return true;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* renamed from: i */
    public static C17255g m66790i(Context context) {
        if (f61642c == null) {
            f61642c = new C17255g(context);
        }
        return f61642c;
    }

    /* renamed from: A */
    public List<ScheduleInfo> m66791A(String labelName, String currentaccount) throws Throwable {
        ScheduleInfo scheduleInfo;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "readstate", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {labelName, currentaccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "lable=? and account=? and doType<3 ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "lable=? and account=? and doType<3 ", strArr2, null, null, null);
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i14);
                                        scheduleInfo.setReadstate(i15);
                                        scheduleInfo.setRemindState(i13);
                                        scheduleInfo.setOrderposition(i16);
                                        scheduleInfo.setLableId(i17);
                                        scheduleInfo.setTypefrom(i18);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i19);
                                        scheduleInfo.setPrioritynew(i21);
                                        arrayList = arrayList2;
                                    } catch (Exception e11) {
                                        e = e11;
                                        arrayList = arrayList2;
                                    }
                                    try {
                                        arrayList.add(scheduleInfo);
                                        cursorQuery = cursor;
                                    } catch (Exception e12) {
                                        e = e12;
                                        cursorQuery = cursor;
                                        e.printStackTrace();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        return arrayList;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: B */
    public List<ScheduleInfo> m66792B(int labelId, String currentAccount) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "account", "title", "content", "priority", "prioritynew", "priorityname", "remindtime", "creattime", "happentime", "readstate", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent"};
                String[] strArr2 = {labelId + "", "0", currentAccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "lableId=? and donestate=? and account=?", strArr2, null, null, "happentime desc") : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "lableId=? and donestate=? and account=?", strArr2, null, null, "happentime desc");
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        ScheduleInfo scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPrioritynew(i13);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        arrayList = arrayList2;
                                        try {
                                            arrayList.add(scheduleInfo);
                                            cursorQuery = cursor;
                                        } catch (Exception e11) {
                                            e = e11;
                                            cursorQuery = cursor;
                                            e.printStackTrace();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        arrayList = arrayList2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: C */
    public List<ScheduleInfo> m66793C(int flag, String currentaccount) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "readstate", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {flag + "", currentaccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "orderposition asc,creattime desc") : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "orderposition asc,creattime desc");
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        ScheduleInfo scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        scheduleInfo.setPrioritynew(i13);
                                        arrayList = arrayList2;
                                        try {
                                            arrayList.add(scheduleInfo);
                                            cursorQuery = cursor;
                                        } catch (Exception e11) {
                                            e = e11;
                                            cursorQuery = cursor;
                                            e.printStackTrace();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        arrayList = arrayList2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: D */
    public List<ScheduleInfo> m66794D(int flag, String currentaccount) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "readstate", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {flag + "", currentaccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "prioritynew desc") : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "prioritynew desc");
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        ScheduleInfo scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        scheduleInfo.setPrioritynew(i13);
                                        arrayList = arrayList2;
                                        try {
                                            arrayList.add(scheduleInfo);
                                            cursorQuery = cursor;
                                        } catch (Exception e11) {
                                            e = e11;
                                            cursorQuery = cursor;
                                            e.printStackTrace();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        arrayList = arrayList2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: E */
    public List<ScheduleInfo> m66795E(int doneFlag, String currentaccount) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "readstate", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {doneFlag + "", currentaccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "creattime desc") : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "creattime desc");
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        ScheduleInfo scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        scheduleInfo.setPrioritynew(i13);
                                        arrayList = arrayList2;
                                        try {
                                            arrayList.add(scheduleInfo);
                                            cursorQuery = cursor;
                                        } catch (Exception e11) {
                                            e = e11;
                                            cursorQuery = cursor;
                                            e.printStackTrace();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        arrayList = arrayList2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: F */
    public int m66796F(String currentAccount) {
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"readstate", "happentime", "donestate", "account", "doType"};
                String[] strArr2 = {"0", "0", System.currentTimeMillis() + "", "0", currentAccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "readstate=? and  happentime>? and happentime<? and donestate=? and account=? and doType<3", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "readstate=? and  happentime>? and happentime<? and donestate=? and account=? and doType<3", strArr2, null, null, null);
                int count = cursorQuery.getCount();
                cursorQuery.close();
                return count;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery == null) {
                    return 0;
                }
                cursorQuery.close();
                return 0;
            }
        } finally {
        }
    }

    /* renamed from: G */
    public List<ScheduleLabelInfo> m66797G(String currentAccount) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "account", "labelname", "creattime", "doType"};
                String[] strArr2 = {currentAccount, "0"};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "account=? and doType>?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "account=? and doType>?", strArr2, null, null, null);
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("labelname"));
                    long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                    int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                    int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("doType"));
                    ScheduleLabelInfo scheduleLabelInfo = new ScheduleLabelInfo();
                    scheduleLabelInfo.setCid(i11);
                    scheduleLabelInfo.setLabelname(string);
                    scheduleLabelInfo.setCreattime(j11);
                    scheduleLabelInfo.setAccount(string2);
                    scheduleLabelInfo.setSid(i12);
                    scheduleLabelInfo.setDoType(i13);
                    arrayList.add(scheduleLabelInfo);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return arrayList;
        } finally {
        }
    }

    /* renamed from: H */
    public List<ScheduleInfo> m66798H(String currentaccount) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "doType", "prioritynew", "account", "title", "readstate", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent"};
                String[] strArr2 = {currentaccount, "0"};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "account=? and doType>?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "account=? and doType>?", strArr2, null, null, null);
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                int i22 = cursorQuery.getInt(cursorQuery.getColumnIndex("doType"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        ScheduleInfo scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        scheduleInfo.setPrioritynew(i13);
                                        scheduleInfo.setDoType(i22);
                                        arrayList = arrayList2;
                                        try {
                                            arrayList.add(scheduleInfo);
                                            cursorQuery = cursor;
                                        } catch (Exception e11) {
                                            e = e11;
                                            cursorQuery = cursor;
                                            e.printStackTrace();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursorQuery = cursor;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    arrayList = arrayList2;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: I */
    public int m66799I(String currentAccount) {
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = C17254f.m66789a(this.f61643a).getReadableDatabase();
                String[] strArr = {"readstate", "donestate", "remindState", "remindtime", "account"};
                String[] strArr2 = {currentAccount, "0", "1", "0", System.currentTimeMillis() + ""};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "account=? and readstate=? and remindState=? and donestate=? and remindtime<?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "account=? and readstate=? and remindState=? and donestate=? and remindtime<?", strArr2, null, null, null);
                int count = cursorQuery.getCount();
                cursorQuery.close();
                return count;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery == null) {
                    return 0;
                }
                cursorQuery.close();
                return 0;
            }
        } finally {
        }
    }

    /* renamed from: J */
    public List<ScheduleInfo> m66800J(String labelName, String currentaccount) throws Throwable {
        ScheduleInfo scheduleInfo;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "readstate", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {labelName, currentaccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "lable=? and account=? and donestate=0 and doType<3 ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "lable=? and account=? and donestate=0 and doType<3 ", strArr2, null, null, null);
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i14);
                                        scheduleInfo.setReadstate(i15);
                                        scheduleInfo.setRemindState(i13);
                                        scheduleInfo.setOrderposition(i16);
                                        scheduleInfo.setLableId(i17);
                                        scheduleInfo.setTypefrom(i18);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i19);
                                        scheduleInfo.setPrioritynew(i21);
                                        arrayList = arrayList2;
                                    } catch (Exception e11) {
                                        e = e11;
                                        arrayList = arrayList2;
                                    }
                                    try {
                                        arrayList.add(scheduleInfo);
                                        cursorQuery = cursor;
                                    } catch (Exception e12) {
                                        e = e12;
                                        cursorQuery = cursor;
                                        e.printStackTrace();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        return arrayList;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: K */
    public int m66801K(ScheduleInfo bean) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("sid", Integer.valueOf(bean.getSid()));
            contentValues.put("title", bean.getTitle());
            contentValues.put("content", bean.getContent());
            contentValues.put("priority", Integer.valueOf(bean.getPriority()));
            contentValues.put("priorityname", bean.getPriorityname());
            contentValues.put("prioritynew", Integer.valueOf(bean.getPrioritynew()));
            contentValues.put("remindtime", Long.valueOf(bean.getRemindtime()));
            contentValues.put("happentime", Long.valueOf(bean.getHappentime()));
            contentValues.put("creattime", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("remindState", Integer.valueOf(bean.getRemindState()));
            contentValues.put("donestate", Integer.valueOf(bean.getDonestate()));
            contentValues.put("readstate", Integer.valueOf(bean.getReadstate()));
            contentValues.put("lable", bean.getLable());
            contentValues.put("lableId", Integer.valueOf(bean.getLableId()));
            contentValues.put("orderposition", Integer.valueOf(bean.getOrderposition()));
            contentValues.put("typefrom", Integer.valueOf(bean.getTypefrom()));
            contentValues.put("attContent", bean.getAttContent());
            contentValues.put("account", bean.getAccount());
            return new Long(!C0264s.m968a(readableDatabase) ? readableDatabase.insert("ScheduleTable", null, contentValues) : NBSSQLiteInstrumentation.insert(readableDatabase, "ScheduleTable", null, contentValues)).intValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: L */
    public int m66802L(ScheduleLabelInfo label) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("labelname", label.getLabelname());
            contentValues.put("creattime", Long.valueOf(label.getCreattime()));
            contentValues.put("sid", Integer.valueOf(label.getSid()));
            contentValues.put("account", label.getAccount());
            return new Long(!C0264s.m968a(readableDatabase) ? readableDatabase.insert("LabelTable", null, contentValues) : NBSSQLiteInstrumentation.insert(readableDatabase, "LabelTable", null, contentValues)).intValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: P */
    public int m66806P(String account) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("account", account);
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, null, null) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: Q */
    public int m66807Q(int cid, int sid) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("sid", Integer.valueOf(sid));
            String[] strArr = {cid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("LabelTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "LabelTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: R */
    public int m66808R(String labelName, String account, int sid) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("sid", Integer.valueOf(sid));
            String[] strArr = {labelName, account};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("LabelTable", contentValues, "labelname =? and account=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "LabelTable", contentValues, "labelname =? and account=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: S */
    public int m66809S(int cid, int dotype) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("doType", Integer.valueOf(dotype));
            String[] strArr = {cid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("LabelTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "LabelTable", contentValues, "id=?", strArr);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: T */
    public int m66810T(String labelName, String account, int dotype) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("doType", Integer.valueOf(dotype));
            String[] strArr = {labelName, account};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("LabelTable", contentValues, "labelname =? and account=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "LabelTable", contentValues, "labelname =? and account=?", strArr);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: U */
    public int m66811U(int readState, int scheduleId) {
        try {
            SQLiteDatabase readableDatabase = C17254f.m66789a(this.f61643a).getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("readstate", Integer.valueOf(readState));
            String[] strArr = {scheduleId + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: V */
    public int m66812V(ScheduleInfo bean, int doneFlag) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("donestate", Integer.valueOf(doneFlag));
            String[] strArr = {bean.getCid() + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: W */
    public int m66813W(int cid, int labelSid, String labelName) {
        try {
            SQLiteDatabase readableDatabase = C17254f.m66789a(this.f61643a).getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("lableId", Integer.valueOf(labelSid));
            contentValues.put("lable", labelName);
            String[] strArr = {cid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: X */
    public int m66814X(ScheduleInfo bean, int priority) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("priority", Integer.valueOf(priority));
            String[] strArr = {bean.getCid() + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: Y */
    public int m66815Y(ScheduleInfo bean, int remindFlag) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remindState", Integer.valueOf(remindFlag));
            String[] strArr = {bean.getCid() + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: Z */
    public int m66816Z(int cid, int sid) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("sid", Integer.valueOf(sid));
            String[] strArr = {cid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public void m66817a(String currentAccount) {
        try {
            ContentValues contentValues = new ContentValues();
            ContentValues contentValues2 = new ContentValues();
            contentValues.put("readstate", (Integer) 1);
            contentValues.put("doType", (Integer) 2);
            contentValues2.put("readstate", (Integer) 1);
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"0", "0", System.currentTimeMillis() + "", "0", currentAccount};
            if (C0264s.m968a(readableDatabase)) {
                NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "readstate=? and  happentime>? and happentime<? and donestate=? and account=? and doType!=1", strArr);
            } else {
                readableDatabase.update("ScheduleTable", contentValues, "readstate=? and  happentime>? and happentime<? and donestate=? and account=? and doType!=1", strArr);
            }
            String[] strArr2 = {"0", "0", System.currentTimeMillis() + "", "0", currentAccount};
            if (C0264s.m968a(readableDatabase)) {
                NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues2, "readstate=? and  happentime>? and happentime<? and donestate=? and account=? and doType=1", strArr2);
            } else {
                readableDatabase.update("ScheduleTable", contentValues2, "readstate=? and  happentime>? and happentime<? and donestate=? and account=? and doType=1", strArr2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a0 */
    public int m66818a0(int cid, int dotype) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("doType", Integer.valueOf(dotype));
            String[] strArr = {cid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: b */
    public int m66819b(int cid, int sid) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("lableId", (Integer) 0);
            String[] strArr = {sid + ""};
            if (C0264s.m968a(readableDatabase)) {
                NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "lableId=?", strArr);
            } else {
                readableDatabase.update("ScheduleTable", contentValues, "lableId=?", strArr);
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("doType", (Integer) 3);
            String[] strArr2 = {sid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("LabelTable", contentValues2, "sid=?", strArr2) : NBSSQLiteInstrumentation.update(readableDatabase, "LabelTable", contentValues2, "sid=?", strArr2);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: b0 */
    public int m66820b0(ScheduleInfo bean) {
        try {
            SQLiteDatabase readableDatabase = C17254f.m66789a(this.f61643a).getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", bean.getTitle());
            contentValues.put("content", bean.getContent());
            contentValues.put("priority", Integer.valueOf(bean.getPriority()));
            contentValues.put("priorityname", bean.getPriorityname());
            contentValues.put("prioritynew", Integer.valueOf(bean.getPrioritynew()));
            contentValues.put("happentime", Long.valueOf(bean.getHappentime()));
            contentValues.put("remindtime", Long.valueOf(bean.getRemindtime()));
            contentValues.put("creattime", Long.valueOf(bean.getCreattime()));
            contentValues.put("remindState", Integer.valueOf(bean.getRemindState()));
            contentValues.put("donestate", Integer.valueOf(bean.getDonestate()));
            contentValues.put("readstate", Integer.valueOf(bean.getReadstate()));
            contentValues.put("orderposition", Integer.valueOf(bean.getOrderposition()));
            contentValues.put("lable", bean.getLable());
            contentValues.put("lableId", Integer.valueOf(bean.getLableId()));
            contentValues.put("attContent", bean.getAttContent());
            contentValues.put("sid", Integer.valueOf(bean.getSid()));
            contentValues.put("account", bean.getAccount());
            String[] strArr = {bean.getCid() + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "id=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "id=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: c */
    public int m66821c(int cid) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {cid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.delete("LabelTable", "id = ?", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "LabelTable", "id = ?", strArr);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: c0 */
    public int m66822c0(String name, int labelSid, String account) {
        try {
            SQLiteDatabase readableDatabase = C17254f.m66789a(this.f61643a).getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("lableId", Integer.valueOf(labelSid));
            String[] strArr = {name, account};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.update("ScheduleTable", contentValues, "lable=? and account=?", strArr) : NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "lable=? and account=?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: d */
    public int m66823d(int sid) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {sid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.delete("LabelTable", "sid = ?", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "LabelTable", "sid = ?", strArr);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: e */
    public int m66824e(int id2) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {id2 + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.delete("ScheduleTable", "id = ?", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "ScheduleTable", "id = ?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: f */
    public int m66825f(int sid) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {sid + ""};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.delete("ScheduleTable", "sid = ?", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "ScheduleTable", "sid = ?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: g */
    public int m66826g(ScheduleLabelInfo label, String currentAccount) {
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("lableId", (Integer) 0);
            contentValues.put("lable", "");
            String[] strArr = {label.getSid() + "", currentAccount};
            if (C0264s.m968a(readableDatabase)) {
                NBSSQLiteInstrumentation.update(readableDatabase, "ScheduleTable", contentValues, "lableId=? and account=?", strArr);
            } else {
                readableDatabase.update("ScheduleTable", contentValues, "lableId=? and account=?", strArr);
            }
            String[] strArr2 = {label.getCid() + "", currentAccount};
            return !C0264s.m968a(readableDatabase) ? readableDatabase.delete("LabelTable", "id = ? and account=? ", strArr2) : NBSSQLiteInstrumentation.delete(readableDatabase, "LabelTable", "id = ? and account=? ", strArr2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: h */
    public List<ScheduleInfo> m66827h(String currentAccount) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "account", "title", "content", "priority", "prioritynew", "priorityname", "remindtime", "creattime", "happentime", "readstate", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {"0", currentAccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "( lable = ''or lable is null ) and donestate=? and account=? and doType<3", strArr2, null, null, "happentime desc") : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "( lable = ''or lable is null ) and donestate=? and account=? and doType<3", strArr2, null, null, "happentime desc");
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        ScheduleInfo scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPrioritynew(i13);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        arrayList = arrayList2;
                                        try {
                                            arrayList.add(scheduleInfo);
                                            cursorQuery = cursor;
                                        } catch (Exception e11) {
                                            e = e11;
                                            cursorQuery = cursor;
                                            e.printStackTrace();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursorQuery = cursor;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    arrayList = arrayList2;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e15) {
            e = e15;
        }
        return arrayList;
    }

    /* renamed from: l */
    public int m66830l(int cid) {
        Cursor cursorQuery = null;
        int i11 = 0;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"id", "sid"};
            String[] strArr2 = {cid + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "id=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "id=?", strArr2, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToNext()) {
                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return i11;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* renamed from: n */
    public int m66832n(int cid) {
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"id", "doType"};
            String[] strArr2 = {cid + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "id=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "id=?", strArr2, null, null, null);
            int i11 = 0;
            while (cursorQuery != null) {
                if (!cursorQuery.moveToNext()) {
                    break;
                }
                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("doType"));
            }
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused) {
                }
            }
            return i11;
        } catch (Exception unused2) {
            if (cursorQuery == null) {
                return 0;
            }
            try {
                cursorQuery.close();
                return 0;
            } catch (Exception unused3) {
                return 0;
            }
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            try {
                cursorQuery.close();
                throw th2;
            } catch (Exception unused4) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d7  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ScheduleInfo m66834p(int id2) throws Throwable {
        Cursor cursor;
        ScheduleInfo scheduleInfo;
        Cursor cursor2;
        ScheduleInfo scheduleInfo2;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"id", "sid", "prioritynew", "account", "title", "readstate", "content", "donestate", "remindtime", "happentime", "creattime", "remindState", "lable", "lableId", "priority", "priorityname", "orderposition", "typefrom", "attContent"};
            String[] strArr2 = {id2 + ""};
            Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "id=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "id=?", strArr2, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                        int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                        int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                        long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                        long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                        long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                        int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                        int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                        int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                        int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                        int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                        int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                        String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                        int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                        cursor2 = cursorQuery;
                        try {
                            try {
                                ScheduleInfo scheduleInfo3 = new ScheduleInfo();
                                try {
                                    scheduleInfo3.setCid(id2);
                                    scheduleInfo3.setTitle(string);
                                    scheduleInfo3.setContent(string2);
                                    scheduleInfo3.setLable(string3);
                                    scheduleInfo3.setPriority(i11);
                                    scheduleInfo3.setPriorityname(string4);
                                    scheduleInfo3.setCreattime(j12);
                                    scheduleInfo3.setRemindtime(j11);
                                    scheduleInfo3.setHappentime(j13);
                                    scheduleInfo3.setDonestate(i14);
                                    scheduleInfo3.setReadstate(i15);
                                    scheduleInfo3.setRemindState(i13);
                                    scheduleInfo3.setOrderposition(i16);
                                    scheduleInfo3.setLableId(i17);
                                    scheduleInfo3.setTypefrom(i18);
                                    scheduleInfo3.setAttContent(string5);
                                    scheduleInfo3.setAccount(string6);
                                    scheduleInfo3.setSid(i19);
                                    scheduleInfo3.setPrioritynew(i12);
                                    scheduleInfo2 = scheduleInfo3;
                                } catch (Exception e11) {
                                    e = e11;
                                    scheduleInfo = scheduleInfo3;
                                    cursor = cursor2;
                                    try {
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        return scheduleInfo;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e12) {
                                e = e12;
                                cursor = cursor2;
                                scheduleInfo = null;
                                e.printStackTrace();
                                if (cursor != null) {
                                }
                                return scheduleInfo;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursor2;
                            if (cursor != null) {
                            }
                            throw th;
                        }
                    } else {
                        cursor2 = cursorQuery;
                        scheduleInfo2 = null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    cursor2 = cursorQuery;
                } catch (Throwable th4) {
                    th = th4;
                    cursor2 = cursorQuery;
                }
            }
            if (cursor2 != null) {
                cursor2.close();
            }
            return scheduleInfo2;
        } catch (Exception e14) {
            e = e14;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
            cursor = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d5  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ScheduleInfo m66835q(int sid) throws Throwable {
        Cursor cursor;
        ScheduleInfo scheduleInfo;
        Cursor cursor2;
        ScheduleInfo scheduleInfo2;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"id", "sid", "prioritynew", "account", "title", "readstate", "content", "donestate", "remindtime", "happentime", "creattime", "remindState", "lable", "lableId", "priority", "priorityname", "orderposition", "typefrom", "attContent"};
            String[] strArr2 = {sid + ""};
            Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "sid=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "sid=?", strArr2, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                        int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                        int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                        long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                        long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                        long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                        int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                        int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                        int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                        int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                        int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                        int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                        String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                        cursor2 = cursorQuery;
                        try {
                            try {
                                ScheduleInfo scheduleInfo3 = new ScheduleInfo();
                                try {
                                    scheduleInfo3.setCid(i11);
                                    scheduleInfo3.setTitle(string);
                                    scheduleInfo3.setContent(string2);
                                    scheduleInfo3.setLable(string3);
                                    scheduleInfo3.setPriority(i12);
                                    scheduleInfo3.setPriorityname(string4);
                                    scheduleInfo3.setCreattime(j12);
                                    scheduleInfo3.setRemindtime(j11);
                                    scheduleInfo3.setHappentime(j13);
                                    scheduleInfo3.setDonestate(i15);
                                    scheduleInfo3.setReadstate(i16);
                                    scheduleInfo3.setRemindState(i14);
                                    scheduleInfo3.setOrderposition(i17);
                                    scheduleInfo3.setLableId(i18);
                                    scheduleInfo3.setTypefrom(i19);
                                    scheduleInfo3.setAttContent(string5);
                                    scheduleInfo3.setAccount(string6);
                                    scheduleInfo3.setSid(sid);
                                    scheduleInfo3.setPrioritynew(i13);
                                    scheduleInfo2 = scheduleInfo3;
                                } catch (Exception e11) {
                                    e = e11;
                                    scheduleInfo = scheduleInfo3;
                                    cursor = cursor2;
                                    try {
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        return scheduleInfo;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                cursor = cursor2;
                                if (cursor != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            cursor = cursor2;
                            scheduleInfo = null;
                            e.printStackTrace();
                            if (cursor != null) {
                            }
                            return scheduleInfo;
                        }
                    } else {
                        cursor2 = cursorQuery;
                        scheduleInfo2 = null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    cursor2 = cursorQuery;
                } catch (Throwable th4) {
                    th = th4;
                    cursor2 = cursorQuery;
                }
            }
            if (cursor2 != null) {
                cursor2.close();
            }
            return scheduleInfo2;
        } catch (Exception e14) {
            e = e14;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
            cursor = null;
        }
    }

    /* renamed from: r */
    public ScheduleLabelInfo m66836r(int i11) throws Throwable {
        Exception exc;
        ScheduleLabelInfo scheduleLabelInfo;
        Throwable th2;
        Cursor cursor = null;
        ScheduleLabelInfo scheduleLabelInfo2 = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "account", "labelname", "creattime"};
                String[] strArr2 = {i11 + ""};
                Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "id=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "id=?", strArr2, null, null, null);
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("labelname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                            scheduleLabelInfo = new ScheduleLabelInfo();
                            try {
                                scheduleLabelInfo.setCid(i11);
                                scheduleLabelInfo.setLabelname(string);
                                scheduleLabelInfo.setCreattime(j11);
                                scheduleLabelInfo.setAccount(string2);
                                scheduleLabelInfo.setSid(i12);
                                scheduleLabelInfo2 = scheduleLabelInfo;
                            } catch (Exception e11) {
                                exc = e11;
                                cursor = cursorQuery;
                                exc.printStackTrace();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return scheduleLabelInfo;
                            }
                        } catch (Exception e12) {
                            exc = e12;
                            scheduleLabelInfo = scheduleLabelInfo2;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursorQuery;
                        if (cursor2 == null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return scheduleLabelInfo2;
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Exception e13) {
            exc = e13;
            scheduleLabelInfo = null;
        }
    }

    /* renamed from: s */
    public ScheduleLabelInfo m66837s(String str, String str2) throws Throwable {
        Exception exc;
        ScheduleLabelInfo scheduleLabelInfo;
        Cursor cursor = null;
        scheduleLabelInfo = null;
        ScheduleLabelInfo scheduleLabelInfo2 = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "labelname", "creattime", "account"};
                String[] strArr2 = {str, str2};
                Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "labelname=? and account=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "labelname=? and account=?", strArr2, null, null, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.moveToNext()) {
                                int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("labelname"));
                                long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                                int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                scheduleLabelInfo = new ScheduleLabelInfo();
                                try {
                                    scheduleLabelInfo.setCid(i11);
                                    scheduleLabelInfo.setLabelname(string);
                                    scheduleLabelInfo.setCreattime(j11);
                                    scheduleLabelInfo.setAccount(str2);
                                    scheduleLabelInfo.setSid(i12);
                                    scheduleLabelInfo2 = scheduleLabelInfo;
                                } catch (Exception e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    exc = e;
                                    exc.printStackTrace();
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return scheduleLabelInfo;
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            scheduleLabelInfo = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursorQuery;
                        Throwable th3 = th;
                        if (cursor2 == null) {
                            throw th3;
                        }
                        cursor2.close();
                        throw th3;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return scheduleLabelInfo2;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e13) {
            exc = e13;
            scheduleLabelInfo = null;
        }
    }

    /* renamed from: t */
    public List<ScheduleLabelInfo> m66838t(String currentAccount) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "account", "labelname", "creattime", "doType"};
                String[] strArr2 = {currentAccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("LabelTable", strArr, "account=? and doType<3", strArr2, null, null, "creattime desc") : NBSSQLiteInstrumentation.query(readableDatabase, "LabelTable", strArr, "account=? and doType<3", strArr2, null, null, "creattime desc");
                while (cursorQuery != null) {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("labelname"));
                    long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                    int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                    ScheduleLabelInfo scheduleLabelInfo = new ScheduleLabelInfo();
                    scheduleLabelInfo.setCid(i11);
                    scheduleLabelInfo.setLabelname(string);
                    scheduleLabelInfo.setCreattime(j11);
                    scheduleLabelInfo.setAccount(string2);
                    scheduleLabelInfo.setSid(i12);
                    arrayList.add(scheduleLabelInfo);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return arrayList;
        } finally {
        }
    }

    /* renamed from: v */
    public int m66840v(int cid) {
        Cursor cursorQuery = null;
        int i11 = -1;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"id", "doType"};
            String[] strArr2 = {cid + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "id=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "id=?", strArr2, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToNext()) {
                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("doType"));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return i11;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return -1;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* renamed from: w */
    public int m66841w(int sid) {
        Cursor cursorQuery = null;
        int i11 = 0;
        try {
            SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
            String[] strArr = {"id", "doType"};
            String[] strArr2 = {sid + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "sid=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "sid=?", strArr2, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToNext()) {
                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("doType"));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return i11;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* renamed from: x */
    public List<ScheduleInfo> m66842x(int flag, String sortValue) throws Throwable {
        ScheduleInfo scheduleInfo;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "readstate", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent"};
                String[] strArr2 = {flag + ""};
                String str = sortValue + " desc,happentime desc";
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "donestate=? and account=?", strArr2, null, null, str) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "donestate=? and account=?", strArr2, null, null, str);
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        scheduleInfo.setPrioritynew(i13);
                                        arrayList = arrayList2;
                                    } catch (Exception e11) {
                                        e = e11;
                                        arrayList = arrayList2;
                                    }
                                    try {
                                        arrayList.add(scheduleInfo);
                                        cursorQuery = cursor;
                                    } catch (Exception e12) {
                                        e = e12;
                                        cursorQuery = cursor;
                                        e.printStackTrace();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        return arrayList;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Exception e14) {
                            e = e14;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: y */
    public List<ScheduleInfo> m66843y(int flag, String sortValue, String currentaccount) throws Throwable {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String string;
        String string2;
        int i16;
        Cursor cursor;
        ScheduleInfo scheduleInfo;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "readstate", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {flag + "", currentaccount};
                String str = sortValue + " desc,happentime desc";
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, str) : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, str);
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                string = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                string2 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                cursor = cursorQuery;
                            } catch (Exception e11) {
                                e = e11;
                                arrayList = arrayList2;
                            }
                            try {
                                try {
                                    scheduleInfo = new ScheduleInfo();
                                    scheduleInfo.setCid(i17);
                                    scheduleInfo.setTitle(string3);
                                    scheduleInfo.setContent(string4);
                                    scheduleInfo.setLable(string5);
                                    scheduleInfo.setPriority(i18);
                                    scheduleInfo.setPriorityname(string6);
                                    scheduleInfo.setCreattime(j12);
                                    scheduleInfo.setRemindtime(j11);
                                    scheduleInfo.setHappentime(j13);
                                    scheduleInfo.setDonestate(i11);
                                    scheduleInfo.setReadstate(i12);
                                    scheduleInfo.setRemindState(i21);
                                    scheduleInfo.setOrderposition(i13);
                                    scheduleInfo.setLableId(i14);
                                    scheduleInfo.setTypefrom(i15);
                                    scheduleInfo.setAttContent(string);
                                    scheduleInfo.setAccount(string2);
                                    scheduleInfo.setSid(i16);
                                    scheduleInfo.setPrioritynew(i19);
                                    arrayList = arrayList2;
                                } catch (Exception e12) {
                                    e = e12;
                                    arrayList = arrayList2;
                                }
                                try {
                                    arrayList.add(scheduleInfo);
                                    cursorQuery = cursor;
                                } catch (Exception e13) {
                                    e = e13;
                                    cursorQuery = cursor;
                                    e.printStackTrace();
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return arrayList;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursorQuery = cursor;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e15) {
            e = e15;
        }
        return arrayList;
    }

    /* renamed from: z */
    public List<ScheduleInfo> m66844z(int flag, String currentaccount) throws Throwable {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61644b.getReadableDatabase();
                String[] strArr = {"id", "sid", "prioritynew", "account", "title", "content", "priority", "priorityname", "remindtime", "creattime", "happentime", "readstate", "remindState", "donestate", "orderposition", "lable", "lableId", "typefrom", "attContent", "doType"};
                String[] strArr2 = {flag + "", currentaccount};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "happentime asc") : NBSSQLiteInstrumentation.query(readableDatabase, "ScheduleTable", strArr, "donestate=? and account=? and doType<3", strArr2, null, null, "happentime asc");
                while (cursorQuery != null) {
                    try {
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("lable"));
                            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("priority"));
                            int i13 = cursorQuery.getInt(cursorQuery.getColumnIndex("prioritynew"));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("priorityname"));
                            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("remindtime"));
                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex("creattime"));
                            long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("happentime"));
                            int i14 = cursorQuery.getInt(cursorQuery.getColumnIndex("remindState"));
                            ArrayList arrayList2 = arrayList;
                            try {
                                int i15 = cursorQuery.getInt(cursorQuery.getColumnIndex("donestate"));
                                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("readstate"));
                                int i17 = cursorQuery.getInt(cursorQuery.getColumnIndex("orderposition"));
                                int i18 = cursorQuery.getInt(cursorQuery.getColumnIndex("lableId"));
                                int i19 = cursorQuery.getInt(cursorQuery.getColumnIndex("typefrom"));
                                String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("attContent"));
                                String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("account"));
                                int i21 = cursorQuery.getInt(cursorQuery.getColumnIndex("sid"));
                                Cursor cursor = cursorQuery;
                                try {
                                    try {
                                        ScheduleInfo scheduleInfo = new ScheduleInfo();
                                        scheduleInfo.setCid(i11);
                                        scheduleInfo.setTitle(string);
                                        scheduleInfo.setContent(string2);
                                        scheduleInfo.setLable(string3);
                                        scheduleInfo.setPriority(i12);
                                        scheduleInfo.setPriorityname(string4);
                                        scheduleInfo.setCreattime(j12);
                                        scheduleInfo.setRemindtime(j11);
                                        scheduleInfo.setHappentime(j13);
                                        scheduleInfo.setDonestate(i15);
                                        scheduleInfo.setReadstate(i16);
                                        scheduleInfo.setRemindState(i14);
                                        scheduleInfo.setOrderposition(i17);
                                        scheduleInfo.setLableId(i18);
                                        scheduleInfo.setTypefrom(i19);
                                        scheduleInfo.setAttContent(string5);
                                        scheduleInfo.setAccount(string6);
                                        scheduleInfo.setSid(i21);
                                        scheduleInfo.setPrioritynew(i13);
                                        arrayList = arrayList2;
                                        try {
                                            arrayList.add(scheduleInfo);
                                            cursorQuery = cursor;
                                        } catch (Exception e11) {
                                            e = e11;
                                            cursorQuery = cursor;
                                            e.printStackTrace();
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            return arrayList;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        arrayList = arrayList2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                }
                Cursor cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                    return arrayList;
                }
            } catch (Exception e15) {
                e = e15;
            }
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public C17255g(Context context) {
        this.f61643a = context.getApplicationContext();
        this.f61644b = new C17254f(this.f61643a);
    }

    /* renamed from: O */
    public List<ScheduleInfo> m66805O(String currentAccount) throws Throwable {
        List<ScheduleLabelInfo> listM66838t = m66838t(currentAccount);
        ArrayList arrayList = new ArrayList();
        for (ScheduleLabelInfo scheduleLabelInfo : listM66838t) {
            ScheduleInfo scheduleInfo = new ScheduleInfo();
            scheduleInfo.setTitle(scheduleLabelInfo.getLabelname());
            scheduleInfo.setFlag(1);
            List<ScheduleInfo> listM66800J = m66800J(scheduleLabelInfo.getLabelname(), currentAccount);
            if (!C22766f.m91330a(listM66800J)) {
                arrayList.add(scheduleInfo);
                arrayList.addAll(listM66800J);
            }
        }
        ScheduleInfo scheduleInfo2 = new ScheduleInfo();
        scheduleInfo2.setTitle(this.f61643a.getResources().getString(C8207R.string.schedule_default_label));
        scheduleInfo2.setFlag(1);
        List<ScheduleInfo> listM66827h = m66827h(currentAccount);
        if (!C22766f.m91330a(listM66827h)) {
            arrayList.add(scheduleInfo2);
            arrayList.addAll(listM66827h);
        }
        ScheduleInfo scheduleInfo3 = new ScheduleInfo();
        scheduleInfo3.setTitle(this.f61643a.getResources().getString(C8207R.string.schedule_has_done));
        scheduleInfo3.setFlag(1);
        List<ScheduleInfo> listM66795E = m66790i(this.f61643a).m66795E(1, AccountManager.m97946E().m97969F().getUid());
        if (!C22766f.m91330a(listM66795E)) {
            arrayList.add(scheduleInfo3);
            arrayList.addAll(listM66795E);
        }
        return arrayList;
    }

    /* renamed from: o */
    public List<ScheduleInfo> m66833o(String currentAccount) throws Throwable {
        List<ScheduleLabelInfo> listM66838t = m66838t(currentAccount);
        ArrayList arrayList = new ArrayList();
        for (ScheduleLabelInfo scheduleLabelInfo : listM66838t) {
            ScheduleInfo scheduleInfo = new ScheduleInfo();
            scheduleInfo.setTitle(scheduleLabelInfo.getLabelname());
            scheduleInfo.setFlag(1);
            List<ScheduleInfo> listM66792B = m66792B(scheduleLabelInfo.getSid(), currentAccount);
            if (!C22766f.m91330a(listM66792B)) {
                arrayList.add(scheduleInfo);
                arrayList.addAll(listM66792B);
            }
        }
        ScheduleInfo scheduleInfo2 = new ScheduleInfo();
        scheduleInfo2.setTitle(this.f61643a.getResources().getString(C8207R.string.schedule_default_label));
        scheduleInfo2.setFlag(1);
        List<ScheduleInfo> listM66792B2 = m66792B(0, currentAccount);
        if (!C22766f.m91330a(listM66792B2)) {
            arrayList.add(scheduleInfo2);
            arrayList.addAll(listM66792B2);
        }
        ScheduleInfo scheduleInfo3 = new ScheduleInfo();
        scheduleInfo3.setTitle(this.f61643a.getResources().getString(C8207R.string.schedule_has_done));
        scheduleInfo3.setFlag(1);
        List<ScheduleInfo> listM66843y = m66843y(1, "happentime", currentAccount);
        if (!C22766f.m91330a(listM66843y)) {
            arrayList.add(scheduleInfo3);
            arrayList.addAll(listM66843y);
        }
        return arrayList;
    }
}
