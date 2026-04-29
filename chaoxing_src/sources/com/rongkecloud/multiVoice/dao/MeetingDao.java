package com.rongkecloud.multiVoice.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.multiVoice.RKCloudMeetingUserBean;
import com.rongkecloud.multiVoice.impl.RKCloudMeetingUserBeanImpl;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MeetingDao {
    private static final String TAG = "MeetingDao";
    private Context mContext;
    private SQLiteDatabase mDb;
    private MeetingDBHelper mDbHelper;

    private void closeDB() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            this.mDb = null;
        }
        MeetingDBHelper meetingDBHelper = this.mDbHelper;
        if (meetingDBHelper != null) {
            meetingDBHelper.close();
            this.mDbHelper = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map<String, RKCloudMeetingUserBeanImpl> queryAllUsers() throws Throwable {
        HashMap map;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return new HashMap();
        }
        Cursor cursor = null;
        map = null;
        HashMap map2 = null;
        Cursor cursor2 = null;
        try {
            try {
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(MeetingUserColumns.TABLE_NAME, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                map = new HashMap(cursorQuery.getCount());
                                try {
                                    HashMap map3 = new HashMap();
                                    cursorQuery.moveToFirst();
                                    boolean z11 = true;
                                    while (!cursorQuery.isAfterLast()) {
                                        if (z11) {
                                            map3.put("account", Integer.valueOf(cursorQuery.getColumnIndex("account")));
                                            map3.put(MeetingUserColumns.AUDIO_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.AUDIO_STATE)));
                                            map3.put(MeetingUserColumns.VIDEO_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.VIDEO_STATE)));
                                            map3.put("role", Integer.valueOf(cursorQuery.getColumnIndex("role")));
                                            map3.put(MeetingUserColumns.SHARE_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.SHARE_STATE)));
                                            z11 = false;
                                        }
                                        RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl = new RKCloudMeetingUserBeanImpl();
                                        rKCloudMeetingUserBeanImpl.account = cursorQuery.getString(((Integer) map3.get("account")).intValue());
                                        rKCloudMeetingUserBeanImpl.audioState = cursorQuery.getInt(((Integer) map3.get(MeetingUserColumns.AUDIO_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.videoState = cursorQuery.getInt(((Integer) map3.get(MeetingUserColumns.VIDEO_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.role = cursorQuery.getInt(((Integer) map3.get("role")).intValue());
                                        rKCloudMeetingUserBeanImpl.shareState = cursorQuery.getInt(((Integer) map3.get(MeetingUserColumns.SHARE_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.memberState = 1;
                                        map.put(rKCloudMeetingUserBeanImpl.account, rKCloudMeetingUserBeanImpl);
                                        cursorQuery.moveToNext();
                                    }
                                    map2 = map;
                                } catch (Exception e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    RKCloudLog.m121570w(TAG, "queryAllUsers--exception info:" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    map2 = map;
                                    if (map2 != null) {
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            map = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursorQuery;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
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
            map = null;
        }
        return map2 != null ? new HashMap() : map2;
    }

    public long addUser(RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl) {
        if (this.mDb == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("account", rKCloudMeetingUserBeanImpl.account);
        contentValues.put(MeetingUserColumns.AUDIO_STATE, Integer.valueOf(rKCloudMeetingUserBeanImpl.audioState));
        contentValues.put(MeetingUserColumns.VIDEO_STATE, Integer.valueOf(rKCloudMeetingUserBeanImpl.videoState));
        contentValues.put("role", Integer.valueOf(rKCloudMeetingUserBeanImpl.role));
        contentValues.put(MeetingUserColumns.SHARE_STATE, Integer.valueOf(rKCloudMeetingUserBeanImpl.shareState));
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(MeetingUserColumns.TABLE_NAME, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, null, contentValues);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public long clearAllDatas() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return 0L;
        }
        try {
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(MeetingUserColumns.TABLE_NAME, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, null, null);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "clearAllDatas--exception info:" + e11.getMessage());
            return 0L;
        }
    }

    public long delUser(String str) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return 0L;
        }
        try {
            String str2 = String.format("%s=?", "account");
            String[] strArr = {str};
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(MeetingUserColumns.TABLE_NAME, str2, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, str2, strArr);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "clearAllDatas--exception info:" + e11.getMessage());
            return 0L;
        }
    }

    public void finalize() throws Throwable {
        String str = TAG;
        RKCloudLog.m121565d(str, "-----------------start finalize---------------------------");
        closeDB();
        super.finalize();
        RKCloudLog.m121565d(str, "-----------------end finalize---------------------------");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, RKCloudMeetingUserBean> queryAllUserBeans() throws Throwable {
        HashMap map;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return new HashMap();
        }
        Cursor cursor = null;
        map = null;
        HashMap map2 = null;
        Cursor cursor2 = null;
        try {
            try {
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(MeetingUserColumns.TABLE_NAME, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                map = new HashMap(cursorQuery.getCount());
                                try {
                                    HashMap map3 = new HashMap();
                                    cursorQuery.moveToFirst();
                                    boolean z11 = true;
                                    while (!cursorQuery.isAfterLast()) {
                                        if (z11) {
                                            map3.put("account", Integer.valueOf(cursorQuery.getColumnIndex("account")));
                                            map3.put(MeetingUserColumns.AUDIO_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.AUDIO_STATE)));
                                            map3.put(MeetingUserColumns.VIDEO_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.VIDEO_STATE)));
                                            map3.put("role", Integer.valueOf(cursorQuery.getColumnIndex("role")));
                                            map3.put(MeetingUserColumns.SHARE_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.SHARE_STATE)));
                                            z11 = false;
                                        }
                                        RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl = new RKCloudMeetingUserBeanImpl();
                                        rKCloudMeetingUserBeanImpl.account = cursorQuery.getString(((Integer) map3.get("account")).intValue());
                                        rKCloudMeetingUserBeanImpl.audioState = cursorQuery.getInt(((Integer) map3.get(MeetingUserColumns.AUDIO_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.videoState = cursorQuery.getInt(((Integer) map3.get(MeetingUserColumns.VIDEO_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.role = cursorQuery.getInt(((Integer) map3.get("role")).intValue());
                                        rKCloudMeetingUserBeanImpl.shareState = cursorQuery.getInt(((Integer) map3.get(MeetingUserColumns.SHARE_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.memberState = 1;
                                        map.put(rKCloudMeetingUserBeanImpl.account, rKCloudMeetingUserBeanImpl);
                                        cursorQuery.moveToNext();
                                    }
                                    map2 = map;
                                } catch (Exception e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    RKCloudLog.m121570w(TAG, "queryAllUsers--exception info:" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    map2 = map;
                                    if (map2 != null) {
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            map = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursorQuery;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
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
            map = null;
        }
        return map2 != null ? new HashMap() : map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudMeetingUserBean> queryTalkingUsers() throws Throwable {
        ArrayList arrayList;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return new ArrayList();
        }
        Cursor cursor = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        cursor = null;
        try {
            try {
                String str = String.format("%s=?", MeetingUserColumns.AUDIO_STATE);
                String[] strArr = {"3"};
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(MeetingUserColumns.TABLE_NAME, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, null, str, strArr, null, null, null);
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
                                            map.put("account", Integer.valueOf(cursorQuery.getColumnIndex("account")));
                                            map.put(MeetingUserColumns.AUDIO_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.AUDIO_STATE)));
                                            map.put(MeetingUserColumns.VIDEO_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.VIDEO_STATE)));
                                            map.put("role", Integer.valueOf(cursorQuery.getColumnIndex("role")));
                                            map.put(MeetingUserColumns.SHARE_STATE, Integer.valueOf(cursorQuery.getColumnIndex(MeetingUserColumns.SHARE_STATE)));
                                            z11 = false;
                                        }
                                        RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl = new RKCloudMeetingUserBeanImpl();
                                        rKCloudMeetingUserBeanImpl.account = cursorQuery.getString(((Integer) map.get("account")).intValue());
                                        rKCloudMeetingUserBeanImpl.audioState = cursorQuery.getInt(((Integer) map.get(MeetingUserColumns.AUDIO_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.videoState = cursorQuery.getInt(((Integer) map.get(MeetingUserColumns.VIDEO_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.role = cursorQuery.getInt(((Integer) map.get("role")).intValue());
                                        rKCloudMeetingUserBeanImpl.shareState = cursorQuery.getInt(((Integer) map.get(MeetingUserColumns.SHARE_STATE)).intValue());
                                        rKCloudMeetingUserBeanImpl.memberState = 1;
                                        arrayList.add(rKCloudMeetingUserBeanImpl);
                                        cursorQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    RKCloudLog.m121570w(TAG, "queryTalkingUsers--exception info:" + e.getMessage());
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
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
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
            } catch (Exception e13) {
                e = e13;
                arrayList = null;
            }
            return arrayList2 != null ? new ArrayList() : arrayList2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public long syncAllUserInfos(List<RKCloudMeetingUserBeanImpl> list) throws Throwable {
        long j11;
        long j12 = 0;
        if (this.mDb == null) {
            return 0L;
        }
        Map<String, RKCloudMeetingUserBeanImpl> mapQueryAllUsers = queryAllUsers();
        this.mDb.beginTransaction();
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, null, null);
                } else {
                    sQLiteDatabase.delete(MeetingUserColumns.TABLE_NAME, null, null);
                }
                j11 = 0;
                for (RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl : list) {
                    try {
                        RKCloudMeetingUserBeanImpl rKCloudMeetingUserBeanImpl2 = mapQueryAllUsers.get(rKCloudMeetingUserBeanImpl.account);
                        if (rKCloudMeetingUserBeanImpl2 != null) {
                            rKCloudMeetingUserBeanImpl.role = rKCloudMeetingUserBeanImpl2.role;
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("account", rKCloudMeetingUserBeanImpl.account);
                        contentValues.put(MeetingUserColumns.AUDIO_STATE, Integer.valueOf(rKCloudMeetingUserBeanImpl.audioState));
                        contentValues.put(MeetingUserColumns.VIDEO_STATE, Integer.valueOf(rKCloudMeetingUserBeanImpl.videoState));
                        contentValues.put("role", Integer.valueOf(rKCloudMeetingUserBeanImpl.role));
                        contentValues.put(MeetingUserColumns.SHARE_STATE, Integer.valueOf(rKCloudMeetingUserBeanImpl.shareState));
                        SQLiteDatabase sQLiteDatabase2 = this.mDb;
                        if ((!C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.insert(MeetingUserColumns.TABLE_NAME, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase2, MeetingUserColumns.TABLE_NAME, null, contentValues)) > 0) {
                            j11++;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        j12 = j11;
                        RKCloudLog.m121570w(TAG, "sync all user infos--exception info:" + e.getMessage());
                        this.mDb.endTransaction();
                        j11 = j12;
                        RKCloudLog.m121565d(TAG, "sync all user infos--count:" + j11);
                        return j11;
                    }
                }
                this.mDb.setTransactionSuccessful();
                this.mDb.endTransaction();
            } catch (Throwable th2) {
                this.mDb.endTransaction();
                throw th2;
            }
        } catch (Exception e12) {
            e = e12;
        }
        RKCloudLog.m121565d(TAG, "sync all user infos--count:" + j11);
        return j11;
    }

    public long updateUser(String str, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        long jUpdate = 0;
        if (sQLiteDatabase == null) {
            return 0L;
        }
        try {
            String str2 = String.format("%s=?", "account");
            String[] strArr = {str};
            jUpdate = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(MeetingUserColumns.TABLE_NAME, contentValues, str2, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, MeetingUserColumns.TABLE_NAME, contentValues, str2, strArr);
            RKCloudLog.m121565d(TAG, "updateUser--result:" + jUpdate);
            return jUpdate;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateUser--exception info:" + e11.getMessage());
            return jUpdate;
        }
    }

    public MeetingDao(Context context) {
        MeetingDBHelper meetingDBHelper = new MeetingDBHelper(context);
        this.mDbHelper = meetingDBHelper;
        this.mDb = meetingDBHelper.getWritableDatabase();
        this.mContext = context;
    }
}
