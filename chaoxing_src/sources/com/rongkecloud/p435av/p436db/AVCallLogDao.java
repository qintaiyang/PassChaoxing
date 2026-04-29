package com.rongkecloud.p435av.p436db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.p435av.RKCloudAVCallLog;
import com.rongkecloud.p435av.p436db.table.AVCallLogColumns;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AVCallLogDao {
    private static final String TAG = "AVCallLogDao";
    private static AVCallLogDao mInstance;
    private Context mContext;
    private SQLiteDatabase mDb;
    private AVDBHelper mDbHelper;

    public boolean deleteCallLog(long j11) {
        if (this.mDb != null && j11 > 0) {
            String str = String.format("%s=?", AVCallLogColumns.CALL_ID);
            String[] strArr = {String.valueOf(j11)};
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(AVCallLogColumns.TABLE_NAME, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, AVCallLogColumns.TABLE_NAME, str, strArr)) > 0) {
                    return true;
                }
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "deleteCallLog -- db execute error, info=" + e11.getMessage());
            }
        }
        return false;
    }

    private void closeDB() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            this.mDb = null;
        }
        AVDBHelper aVDBHelper = this.mDbHelper;
        if (aVDBHelper != null) {
            aVDBHelper.close();
            this.mDbHelper = null;
        }
    }

    public boolean addCallLog(RKCloudAVCallLog rKCloudAVCallLog) {
        if (this.mDb != null && rKCloudAVCallLog != null && !TextUtils.isEmpty(rKCloudAVCallLog.number) && rKCloudAVCallLog.callType > 0 && rKCloudAVCallLog.start > 0 && rKCloudAVCallLog.duration >= 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("account", rKCloudAVCallLog.number);
            if (!TextUtils.isEmpty(rKCloudAVCallLog.realCallId)) {
                contentValues.put(AVCallLogColumns.REAL_CALLID, rKCloudAVCallLog.realCallId);
            }
            contentValues.put(AVCallLogColumns.CALL_TYPE, Integer.valueOf(rKCloudAVCallLog.callType));
            contentValues.put("is_video_call", Integer.valueOf(rKCloudAVCallLog.isVideoCall ? 1 : 0));
            contentValues.put("start", Long.valueOf(rKCloudAVCallLog.start));
            long j11 = rKCloudAVCallLog.realStart;
            if (j11 > 0) {
                contentValues.put(AVCallLogColumns.REAL_START, Long.valueOf(j11));
            }
            int i11 = rKCloudAVCallLog.duration;
            if (i11 > 0) {
                contentValues.put("duration", Integer.valueOf(i11));
            }
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(AVCallLogColumns.TABLE_NAME, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, AVCallLogColumns.TABLE_NAME, null, contentValues)) > 0) {
                    return true;
                }
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "addCallLog -- db execute error, info=" + e11.getMessage());
            }
        }
        return false;
    }

    public boolean deleteAllCallLog() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return false;
        }
        sQLiteDatabase.beginTransaction();
        try {
            try {
                SQLiteDatabase sQLiteDatabase2 = this.mDb;
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase2, AVCallLogColumns.TABLE_NAME, null, null);
                } else {
                    sQLiteDatabase2.delete(AVCallLogColumns.TABLE_NAME, null, null);
                }
                SQLiteDatabase sQLiteDatabase3 = this.mDb;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("UPDATE sqlite_sequence SET seq=0 WHERE name='");
                stringBuffer.append(AVCallLogColumns.TABLE_NAME);
                stringBuffer.append("';");
                String string = stringBuffer.toString();
                if (C0264s.m968a(sQLiteDatabase3)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, string);
                } else {
                    sQLiteDatabase3.execSQL(string);
                }
                this.mDb.setTransactionSuccessful();
                this.mDb.endTransaction();
                return true;
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "deleteAllCallLog -- db execute error, info=" + e11.getMessage());
                this.mDb.endTransaction();
                return false;
            }
        } catch (Throwable th2) {
            this.mDb.endTransaction();
            throw th2;
        }
    }

    public void finalize() throws Throwable {
        String str = TAG;
        RKCloudLog.m121565d(str, "-----------------start finalize---------------------------");
        closeDB();
        super.finalize();
        RKCloudLog.m121565d(str, "-----------------end finalize---------------------------");
    }

    public void openDB(String str) {
        AVDBHelper aVDBHelper = new AVDBHelper(this.mContext, str);
        this.mDbHelper = aVDBHelper;
        this.mDb = aVDBHelper.getWritableDatabase();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudAVCallLog> queryAllCallLog() throws Throwable {
        ArrayList arrayList;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return new ArrayList();
        }
        Cursor cursor = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        Cursor cursor2 = null;
        try {
            try {
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(AVCallLogColumns.TABLE_NAME, null, null, null, null, null, "call_id desc") : NBSSQLiteInstrumentation.query(sQLiteDatabase, AVCallLogColumns.TABLE_NAME, null, null, null, null, null, "call_id desc");
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorQuery.getCount());
                                try {
                                    HashMap map = new HashMap();
                                    cursorQuery.moveToFirst();
                                    boolean z11 = true;
                                    while (!cursorQuery.isAfterLast()) {
                                        if (z11) {
                                            map.put(AVCallLogColumns.CALL_ID, Integer.valueOf(cursorQuery.getColumnIndex(AVCallLogColumns.CALL_ID)));
                                            map.put(AVCallLogColumns.REAL_CALLID, Integer.valueOf(cursorQuery.getColumnIndex(AVCallLogColumns.REAL_CALLID)));
                                            map.put("account", Integer.valueOf(cursorQuery.getColumnIndex("account")));
                                            map.put(AVCallLogColumns.CALL_TYPE, Integer.valueOf(cursorQuery.getColumnIndex(AVCallLogColumns.CALL_TYPE)));
                                            map.put("is_video_call", Integer.valueOf(cursorQuery.getColumnIndex("is_video_call")));
                                            map.put("start", Integer.valueOf(cursorQuery.getColumnIndex("start")));
                                            map.put(AVCallLogColumns.REAL_START, Integer.valueOf(cursorQuery.getColumnIndex(AVCallLogColumns.REAL_START)));
                                            map.put("duration", Integer.valueOf(cursorQuery.getColumnIndex("duration")));
                                            z11 = false;
                                        }
                                        RKCloudAVCallLog rKCloudAVCallLog = new RKCloudAVCallLog();
                                        rKCloudAVCallLog.calllogId = cursorQuery.getLong(((Integer) map.get(AVCallLogColumns.CALL_ID)).intValue());
                                        rKCloudAVCallLog.realCallId = cursorQuery.getString(((Integer) map.get(AVCallLogColumns.REAL_CALLID)).intValue());
                                        rKCloudAVCallLog.number = cursorQuery.getString(((Integer) map.get("account")).intValue());
                                        rKCloudAVCallLog.callType = cursorQuery.getInt(((Integer) map.get(AVCallLogColumns.CALL_TYPE)).intValue());
                                        rKCloudAVCallLog.isVideoCall = 1 == cursorQuery.getInt(((Integer) map.get("is_video_call")).intValue());
                                        rKCloudAVCallLog.start = cursorQuery.getLong(((Integer) map.get("start")).intValue());
                                        rKCloudAVCallLog.realStart = cursorQuery.getLong(((Integer) map.get(AVCallLogColumns.REAL_START)).intValue());
                                        rKCloudAVCallLog.duration = cursorQuery.getInt(((Integer) map.get("duration")).intValue());
                                        arrayList.add(rKCloudAVCallLog);
                                        cursorQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    RKCloudLog.m121570w(TAG, "queryAllCallLog -- db execute error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor2 = cursorQuery;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        arrayList = null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e13) {
            e = e13;
            arrayList = null;
        }
        return arrayList2 != null ? new ArrayList() : arrayList2;
    }

    public AVCallLogDao(Context context) {
        this.mContext = context;
    }

    public boolean deleteCallLog(String str) {
        if (this.mDb != null && !TextUtils.isEmpty(str)) {
            String str2 = String.format("%s=?", "account");
            String[] strArr = {str};
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(AVCallLogColumns.TABLE_NAME, str2, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, AVCallLogColumns.TABLE_NAME, str2, strArr)) > 0) {
                    return true;
                }
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "deleteCallLog -- db execute error, info=" + e11.getMessage());
            }
        }
        return false;
    }
}
