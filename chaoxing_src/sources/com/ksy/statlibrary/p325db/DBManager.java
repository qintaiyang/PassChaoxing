package com.ksy.statlibrary.p325db;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import androidx.activity.C0264s;
import com.ksy.statlibrary.log.LogBean;
import com.ksy.statlibrary.util.Constants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DBManager {
    private static final String SQL_DELETE_LOG = "DELETE FROM log WHERE id = ?";
    private static final String SQL_INSERT_LOG = "INSERT INTO log(content,uniqname) VALUES (?,?)";
    private static final String SQL_WHERE_UNIQNAME = "uniqname=?";
    private static DBManager mInstance;
    private static Object mLockObject = new Object();
    private SQLiteDatabase mDatabase;
    private SQLiteStatement mDeleteStatement;
    private SQLiteStatement mInsertStatement;

    public static void unInstance() {
        mInstance = null;
    }

    private boolean checkEnvironment() {
        return this.mDatabase != null;
    }

    public static DBManager getInstance(Context context) {
        DBManager dBManager = mInstance;
        if (dBManager == null && dBManager == null) {
            mInstance = new DBManager(context);
        }
        return mInstance;
    }

    @SuppressLint({"NewApi"})
    public LogBean fetchLogAndRemove() throws Throwable {
        LogBean logBean;
        Cursor cursor = null;
        logBean = null;
        LogBean logBean2 = null;
        cursor = null;
        if (!checkEnvironment()) {
            return null;
        }
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDatabase;
                String[] strArr = {"id", "content"};
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("log", strArr, null, null, null, null, null, "1") : NBSSQLiteInstrumentation.query(sQLiteDatabase, "log", strArr, null, null, null, null, null, "1");
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                                logBean = new LogBean(i11, cursorQuery.getString(cursorQuery.getColumnIndex("content")));
                                try {
                                    this.mDeleteStatement.clearBindings();
                                    this.mDeleteStatement.bindLong(1, i11);
                                    this.mDeleteStatement.executeUpdateDelete();
                                    logBean2 = logBean;
                                } catch (Exception e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    Log.d(Constants.LOG_TAG, "exception :" + e.toString());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return logBean;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        logBean = null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return logBean2;
            } catch (Exception e13) {
                e = e13;
                logBean = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void getRecords(int i11, RecordResult recordResult, String str) {
        if (!checkEnvironment()) {
            return;
        }
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDatabase;
                String[] strArr = {"id", "content", DBConstant.TABLE_LOG_COLUMN_UNIQNAME};
                String[] strArr2 = {str};
                String strValueOf = String.valueOf(i11);
                cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("log", strArr, SQL_WHERE_UNIQNAME, strArr2, null, null, null, strValueOf) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "log", strArr, SQL_WHERE_UNIQNAME, strArr2, null, null, null, strValueOf);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
                        recordResult.idBuffer.append(i12);
                        recordResult.idBuffer.append("\r\n");
                        recordResult.putJson(string);
                    }
                    recordResult.setUniqname(str);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e11) {
                Log.d(Constants.LOG_TAG, "exception :" + e11.toString());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } finally {
        }
    }

    @SuppressLint({"NewApi"})
    public DBManager(Context context) {
        if (context != null) {
            try {
                SQLiteDatabase writableDatabase = new DBHelper(context).getWritableDatabase();
                this.mDatabase = writableDatabase;
                this.mInsertStatement = writableDatabase.compileStatement(SQL_INSERT_LOG);
                this.mDeleteStatement = this.mDatabase.compileStatement(SQL_DELETE_LOG);
            } catch (SQLException e11) {
                e11.printStackTrace();
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void deleteLog(long j11) {
        if (!checkEnvironment()) {
            return;
        }
        try {
            try {
                this.mDatabase.beginTransaction();
                this.mDeleteStatement.clearBindings();
                this.mDeleteStatement.bindLong(1, j11);
                this.mDeleteStatement.executeUpdateDelete();
                this.mDatabase.setTransactionSuccessful();
            } catch (Exception e11) {
                Log.d(Constants.LOG_TAG, "exception :" + e11.toString());
            }
        } finally {
            this.mDatabase.endTransaction();
        }
    }

    @SuppressLint({"NewApi"})
    public void deleteLogs(String str) {
        if (checkEnvironment() && !TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\r\n");
            try {
                try {
                    this.mDatabase.beginTransaction();
                    this.mDeleteStatement.clearBindings();
                    for (String str2 : strArrSplit) {
                        this.mDeleteStatement.bindLong(1, Long.valueOf(str2).longValue());
                        this.mDeleteStatement.executeUpdateDelete();
                    }
                    this.mDatabase.setTransactionSuccessful();
                } catch (Exception e11) {
                    Log.d(Constants.LOG_TAG, "exception :" + e11.toString());
                }
                this.mDatabase.endTransaction();
            } catch (Throwable th2) {
                this.mDatabase.endTransaction();
                throw th2;
            }
        }
    }

    public void finalize() throws Throwable {
        if (!checkEnvironment()) {
            super.finalize();
            return;
        }
        try {
            this.mDatabase.close();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        super.finalize();
    }

    public void insertLog(String str, String str2) {
        if (!checkEnvironment()) {
            return;
        }
        try {
            try {
                if (queryCount(str2) < 5000) {
                    this.mDatabase.beginTransaction();
                    this.mInsertStatement.bindString(1, str);
                    this.mInsertStatement.bindString(2, str2);
                    this.mInsertStatement.executeInsert();
                    this.mDatabase.setTransactionSuccessful();
                } else {
                    fetchLogAndRemove();
                    insertLog(str, str2);
                }
            } catch (Exception e11) {
                Log.d(Constants.LOG_TAG, "exception :" + e11.toString());
            }
            this.mDatabase.endTransaction();
        } catch (Throwable th2) {
            this.mDatabase.endTransaction();
            throw th2;
        }
    }

    public int queryCount(String str) {
        Cursor cursorQuery;
        int count = 0;
        if (checkEnvironment()) {
            Cursor cursor = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.mDatabase;
                    String[] strArr = {"id", "content"};
                    String[] strArr2 = {str};
                    if (!C0264s.m968a(sQLiteDatabase)) {
                        cursorQuery = sQLiteDatabase.query("log", strArr, SQL_WHERE_UNIQNAME, strArr2, null, null, null, null);
                    } else {
                        cursorQuery = NBSSQLiteInstrumentation.query(sQLiteDatabase, "log", strArr, SQL_WHERE_UNIQNAME, strArr2, null, null, null, null);
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        count = cursor.getCount();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return count;
                } catch (Exception e11) {
                    Log.d(Constants.LOG_TAG, "exception :" + e11.toString());
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            } finally {
            }
        }
        return 0;
    }
}
