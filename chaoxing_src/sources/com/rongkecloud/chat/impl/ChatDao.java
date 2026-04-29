package com.rongkecloud.chat.impl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.rongkecloud.chat.AudioMessage;
import com.rongkecloud.chat.CustomMessage;
import com.rongkecloud.chat.FileMessage;
import com.rongkecloud.chat.GroupChat;
import com.rongkecloud.chat.ImageMessage;
import com.rongkecloud.chat.LocalMessage;
import com.rongkecloud.chat.RKCloudChatBaseChat;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.SingleChat;
import com.rongkecloud.chat.TextMessage;
import com.rongkecloud.chat.TipMessage;
import com.rongkecloud.chat.VideoMessage;
import com.rongkecloud.chat.p437db.DBHelper;
import com.rongkecloud.chat.p437db.table.ChatTableChatUsers;
import com.rongkecloud.chat.p437db.table.ChatTableChats;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.rongkecloud.chat.p437db.table.ChatTableDrafts;
import com.rongkecloud.chat.p437db.table.ChatTableMsgs;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ChatDao {
    private static final String TAG = "ChatDao";
    private static ChatDao mInstance;
    private Context mContext;
    private SQLiteDatabase mDb;
    private DBHelper mDbHelper;

    private ContentValues convertToCV(RKCloudChatBaseChat rKCloudChatBaseChat) {
        ContentValues contentValues = new ContentValues();
        if (!TextUtils.isEmpty(rKCloudChatBaseChat.mChatId)) {
            contentValues.put("chat_id", rKCloudChatBaseChat.mChatId);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseChat.getChatType())) {
            contentValues.put("type", rKCloudChatBaseChat.getChatType());
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseChat.mChatName)) {
            contentValues.put("name", rKCloudChatBaseChat.mChatName);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseChat.mGroupDescription)) {
            contentValues.put("remark", rKCloudChatBaseChat.mGroupDescription);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseChat.mCreater)) {
            contentValues.put(ChatTableChats.CREATER, rKCloudChatBaseChat.mCreater);
        }
        long j11 = rKCloudChatBaseChat.mCreatedTime;
        if (-1 != j11) {
            contentValues.put("created_time", Long.valueOf(j11));
        }
        long j12 = rKCloudChatBaseChat.mLastMsgId;
        if (-1 != j12) {
            contentValues.put(ChatTableChats.LAST_MSG_ID, Long.valueOf(j12));
        }
        long j13 = rKCloudChatBaseChat.mLastMsgCreatedTime;
        if (-1 != j13) {
            contentValues.put(ChatTableChats.LAST_MSG_CREATEDTIME, Long.valueOf(j13));
        }
        int i11 = rKCloudChatBaseChat.mRemindStatus;
        if (-1 != i11) {
            contentValues.put(ChatTableChats.REMIND_STATUS, Integer.valueOf(i11));
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseChat.mBgImgPath)) {
            contentValues.put(ChatTableChats.BGIMG_PATH, rKCloudChatBaseChat.mBgImgPath);
        }
        int i12 = rKCloudChatBaseChat.mInviteAuth;
        if (-1 != i12) {
            contentValues.put(ChatTableChats.INVITE_AUTHORITY, Integer.valueOf(i12));
        }
        long j14 = rKCloudChatBaseChat.mInfoLastSyncTime;
        if (-1 != j14) {
            contentValues.put(ChatTableChats.INFO_LAST_SYNCTIME, Long.valueOf(j14));
        }
        long j15 = rKCloudChatBaseChat.mUserLastSyncTime;
        if (-1 != j15) {
            contentValues.put(ChatTableChats.USERS_LAST_SYNCTIME, Long.valueOf(j15));
        }
        int i13 = rKCloudChatBaseChat.mTotalUsersCount;
        if (-1 != i13) {
            contentValues.put(ChatTableChats.TOTAL_USERS_COUNT, Integer.valueOf(i13));
        }
        int i14 = rKCloudChatBaseChat.mUnReadMsgCnt;
        if (-1 != i14) {
            contentValues.put(ChatTableChats.UNREAD_COUNT, Integer.valueOf(i14));
        }
        int i15 = rKCloudChatBaseChat.mIsTop;
        if (-1 != i15) {
            contentValues.put(ChatTableChats.IS_TOP, Integer.valueOf(i15));
        }
        return contentValues;
    }

    public long deleteAllMsgsInChat(String str) {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            ContentValues deleteCV = getDeleteCV();
            String str2 = String.format("%s=?", "chat_id");
            String[] strArr = {str};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.update(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, deleteCV, str2, strArr);
            } else {
                sQLiteDatabase.update(ChatTableMsgs.TABLE_NAME, deleteCV, str2, strArr);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(ChatTableChats.LAST_MSG_ID, (Integer) 0);
            contentValues.put(ChatTableChats.UNREAD_COUNT, (Integer) 0);
            updateChatInfo(str, contentValues);
            updateChatSl(str, 0L);
            return 1L;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "deleteAllMsgsInChat -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long deleteChat(String str) {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = queryChatBaseInfo(str);
        this.mDb.beginTransaction();
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String str2 = String.format("%s=?", "chat_id");
                String[] strArr = {str};
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase, ChatTableDrafts.TABLE_NAME, str2, strArr);
                } else {
                    sQLiteDatabase.delete(ChatTableDrafts.TABLE_NAME, str2, strArr);
                }
                SQLiteDatabase sQLiteDatabase2 = this.mDb;
                ContentValues deleteCV = getDeleteCV();
                String str3 = String.format("%s=?", "chat_id");
                String[] strArr2 = {str};
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.update(sQLiteDatabase2, ChatTableMsgs.TABLE_NAME, deleteCV, str3, strArr2);
                } else {
                    sQLiteDatabase2.update(ChatTableMsgs.TABLE_NAME, deleteCV, str3, strArr2);
                }
                if (rKCloudChatBaseChatQueryChatBaseInfo == null || (rKCloudChatBaseChatQueryChatBaseInfo instanceof SingleChat)) {
                    SQLiteDatabase sQLiteDatabase3 = this.mDb;
                    String str4 = String.format("%s=?", "chat_id");
                    String[] strArr3 = {str};
                    if (C0264s.m968a(sQLiteDatabase3)) {
                        NBSSQLiteInstrumentation.delete(sQLiteDatabase3, ChatTableChatUsers.TABLE_NAME, str4, strArr3);
                    } else {
                        sQLiteDatabase3.delete(ChatTableChatUsers.TABLE_NAME, str4, strArr3);
                    }
                    SQLiteDatabase sQLiteDatabase4 = this.mDb;
                    String str5 = String.format("%s=?", "chat_id");
                    String[] strArr4 = {str};
                    if (C0264s.m968a(sQLiteDatabase4)) {
                        NBSSQLiteInstrumentation.delete(sQLiteDatabase4, ChatTableChats.TABLE_NAME, str5, strArr4);
                    } else {
                        sQLiteDatabase4.delete(ChatTableChats.TABLE_NAME, str5, strArr4);
                    }
                } else if (rKCloudChatBaseChatQueryChatBaseInfo instanceof GroupChat) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(ChatTableChats.LAST_MSG_ID, (Integer) 0);
                    contentValues.put(ChatTableChats.LAST_MSG_CREATEDTIME, (Integer) 0);
                    contentValues.put(ChatTableChats.UNREAD_COUNT, (Integer) 0);
                    SQLiteDatabase sQLiteDatabase5 = this.mDb;
                    String str6 = String.format("%s=? AND %s=?", "chat_id", "type");
                    String[] strArr5 = {str, GroupChat.CHAT_TYPE};
                    if (C0264s.m968a(sQLiteDatabase5)) {
                        NBSSQLiteInstrumentation.update(sQLiteDatabase5, ChatTableChats.TABLE_NAME, contentValues, str6, strArr5);
                    } else {
                        sQLiteDatabase5.update(ChatTableChats.TABLE_NAME, contentValues, str6, strArr5);
                    }
                }
                this.mDb.setTransactionSuccessful();
                this.mDb.endTransaction();
                return 1L;
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "deleteChat -- execute db error, info=" + e11.getMessage());
                this.mDb.endTransaction();
                return -1L;
            }
        } catch (Throwable th2) {
            this.mDb.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RKCloudChatBaseMessage queryChatMsg(long j11) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursor2 = null;
        rKCloudChatBaseMessageBuildMsgObj = null;
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = null;
        if (this.mDb == null) {
            return null;
        }
        String str = String.format("%s=?", "_id");
        String[] strArr = {String.valueOf(j11)};
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableMsgs.TABLE_NAME, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, null, str, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(getMsgColumnIndexs(cursorQuery), cursorQuery);
                    }
                } catch (Exception e11) {
                    cursor = cursorQuery;
                    exc = e11;
                    try {
                        RKCloudLog.m121570w(TAG, "queryChatMsg -- execute db error, info=" + exc.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    cursor2 = cursorQuery;
                    th2 = th4;
                    if (cursor2 != null) {
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return rKCloudChatBaseMessageBuildMsgObj;
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseMessage> queryMsgsInChat(String str, int i11) {
        ArrayList arrayList;
        if (this.mDb == null || TextUtils.isEmpty(str) || i11 <= 0) {
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=? AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append("=0 ");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_ORDER_BY);
        stringBuffer.append(" LIMIT ?;");
        String[] strArr = {str, String.valueOf(i11)};
        Cursor cursor = null;
        Map<String, Integer> msgColumnIndexs = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorRawQuery.getCount());
                                try {
                                    cursorRawQuery.moveToFirst();
                                    boolean z11 = false;
                                    while (!cursorRawQuery.isAfterLast()) {
                                        if (!z11) {
                                            msgColumnIndexs = getMsgColumnIndexs(cursorRawQuery);
                                            z11 = true;
                                        }
                                        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs, cursorRawQuery);
                                        if (rKCloudChatBaseMessageBuildMsgObj != null) {
                                            arrayList.add(rKCloudChatBaseMessageBuildMsgObj);
                                        }
                                        cursorRawQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    cursor = cursorRawQuery;
                                    e = e11;
                                    RKCloudLog.m121570w(TAG, "queryMsgsInChat -- execute db error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            cursor = cursorRawQuery;
                            e = e12;
                            arrayList = null;
                        }
                    } catch (Throwable th2) {
                        cursor = cursorRawQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e13) {
                e = e13;
                arrayList = null;
            }
            if (arrayList2 != null) {
                return new ArrayList();
            }
            if (arrayList2.size() <= 0) {
                return arrayList2;
            }
            sortMsgDatas(arrayList2);
            return arrayList2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<String> queryResFiles(String str) {
        String str2;
        String[] strArr;
        ArrayList arrayList;
        if (this.mDb == null || str == null) {
            return new ArrayList();
        }
        String[] strArr2 = {ChatTableMsgs.THUMB_PATH, "file_path"};
        Cursor cursor = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        Cursor cursor2 = null;
        if (str.equals("-1")) {
            str2 = null;
            strArr = null;
        } else {
            str2 = String.format("%s=? AND (%s!='' OR %s!='')", "chat_id", ChatTableMsgs.THUMB_PATH, "file_path");
            strArr = new String[]{str};
        }
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableMsgs.TABLE_NAME, strArr2, str2, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, strArr2, str2, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            arrayList = new ArrayList(cursorQuery.getCount());
                            try {
                                cursorQuery.moveToFirst();
                                while (!cursorQuery.isAfterLast()) {
                                    String string = cursorQuery.getString(0);
                                    String string2 = cursorQuery.getString(1);
                                    if (!TextUtils.isEmpty(string)) {
                                        arrayList.add(string);
                                    }
                                    if (!TextUtils.isEmpty(string2)) {
                                        arrayList.add(string2);
                                    }
                                    cursorQuery.moveToNext();
                                }
                                arrayList2 = arrayList;
                            } catch (Exception unused) {
                                cursor2 = cursorQuery;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                arrayList2 = arrayList;
                                if (arrayList2 != null) {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        Throwable th3 = th;
                        if (cursor == null) {
                            throw th3;
                        }
                        cursor.close();
                        throw th3;
                    }
                } catch (Exception unused2) {
                    arrayList = null;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused3) {
            arrayList = null;
        } catch (Throwable th4) {
            th = th4;
        }
        return arrayList2 != null ? new ArrayList() : arrayList2;
    }

    public synchronized long syncGroupUsers(String str, List<String> list) {
        try {
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "syncGroupUsers -- insert user error, info=" + e11.getMessage());
        } catch (Exception e12) {
            RKCloudLog.m121570w(TAG, "syncGroupUsers -- deleter all users error, info=" + e12.getMessage());
        } finally {
        }
        if (this.mDb != null && !TextUtils.isEmpty(str) && list != null && list.size() != 0) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(list);
            if (arrayList.size() == 0) {
                return 0L;
            }
            this.mDb.beginTransaction();
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String str2 = String.format("%s=?", "chat_id");
            String[] strArr = {str};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.delete(sQLiteDatabase, ChatTableChatUsers.TABLE_NAME, str2, strArr);
            } else {
                sQLiteDatabase.delete(ChatTableChatUsers.TABLE_NAME, str2, strArr);
            }
            long j11 = 0;
            for (String str3 : arrayList) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("chat_id", str);
                contentValues.put(ChatTableChatUsers.USER_ACCOUNT, str3);
                SQLiteDatabase sQLiteDatabase2 = this.mDb;
                if ((!C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.insert(ChatTableChatUsers.TABLE_NAME, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase2, ChatTableChatUsers.TABLE_NAME, null, contentValues)) > 0) {
                    j11++;
                }
            }
            this.mDb.setTransactionSuccessful();
            this.mDb.endTransaction();
            return j11;
        }
        return 0L;
    }

    public long updateChatInfo(RKCloudChatBaseChat rKCloudChatBaseChat) {
        if (this.mDb == null || rKCloudChatBaseChat == null) {
            return 0L;
        }
        try {
            ContentValues contentValuesConvertToCV = convertToCV(rKCloudChatBaseChat);
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String str = String.format("%s=?", "chat_id");
            String[] strArr = {rKCloudChatBaseChat.mChatId};
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(ChatTableChats.TABLE_NAME, contentValuesConvertToCV, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, ChatTableChats.TABLE_NAME, contentValuesConvertToCV, str, strArr);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateChatInfo -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long updateChatMsg(RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        if (this.mDb == null || rKCloudChatBaseMessage == null) {
            return 0L;
        }
        String str = String.format("%s=?", ChatTableMsgs.MSG_SERIALNUM);
        String[] strArr = {rKCloudChatBaseMessage.getMsgSerialNum()};
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            ContentValues contentValuesConvertToCV = convertToCV(rKCloudChatBaseMessage);
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(ChatTableMsgs.TABLE_NAME, contentValuesConvertToCV, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, contentValuesConvertToCV, str, strArr);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateChatMsg -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    private void closeDB() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            this.mDb = null;
        }
        DBHelper dBHelper = this.mDbHelper;
        if (dBHelper != null) {
            dBHelper.close();
            this.mDbHelper = null;
        }
    }

    private Map<String, Integer> getChatColumnIndexs(Cursor cursor) {
        HashMap map = new HashMap(cursor.getColumnCount());
        map.put("chat_id", Integer.valueOf(cursor.getColumnIndex("chat_id")));
        map.put("type", Integer.valueOf(cursor.getColumnIndex("type")));
        map.put("name", Integer.valueOf(cursor.getColumnIndex("name")));
        map.put("remark", Integer.valueOf(cursor.getColumnIndex("remark")));
        map.put(ChatTableChats.CREATER, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.CREATER)));
        map.put("created_time", Integer.valueOf(cursor.getColumnIndex("created_time")));
        map.put(ChatTableChats.LAST_MSG_ID, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.LAST_MSG_ID)));
        map.put(ChatTableChats.LAST_MSG_CREATEDTIME, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.LAST_MSG_CREATEDTIME)));
        map.put(ChatTableChats.REMIND_STATUS, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.REMIND_STATUS)));
        map.put(ChatTableChats.BGIMG_PATH, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.BGIMG_PATH)));
        map.put(ChatTableChats.INVITE_AUTHORITY, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.INVITE_AUTHORITY)));
        map.put(ChatTableChats.INFO_LAST_SYNCTIME, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.INFO_LAST_SYNCTIME)));
        map.put(ChatTableChats.USERS_LAST_SYNCTIME, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.USERS_LAST_SYNCTIME)));
        map.put(ChatTableChats.TOTAL_USERS_COUNT, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.TOTAL_USERS_COUNT)));
        map.put(ChatTableChats.UNREAD_COUNT, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.UNREAD_COUNT)));
        map.put(ChatTableChats.IS_TOP, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.IS_TOP)));
        map.put(ChatTableChats.SET_TOP_TIME, Integer.valueOf(cursor.getColumnIndex(ChatTableChats.SET_TOP_TIME)));
        return map;
    }

    private ContentValues getDeleteCV() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ChatTableMsgs.DELETE, (Integer) 1);
        return contentValues;
    }

    private Map<String, Integer> getMsgColumnIndexs(Cursor cursor) {
        HashMap map = new HashMap(cursor.getColumnCount());
        map.put("_id", Integer.valueOf(cursor.getColumnIndex("_id")));
        map.put(ChatTableMsgs.MSG_SERIALNUM, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.MSG_SERIALNUM)));
        map.put("chat_id", Integer.valueOf(cursor.getColumnIndex("chat_id")));
        map.put("direction", Integer.valueOf(cursor.getColumnIndex("direction")));
        map.put("sender", Integer.valueOf(cursor.getColumnIndex("sender")));
        map.put("type", Integer.valueOf(cursor.getColumnIndex("type")));
        map.put("status", Integer.valueOf(cursor.getColumnIndex("status")));
        map.put(ChatTableMsgs.MSG_TIME, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.MSG_TIME)));
        map.put("created_time", Integer.valueOf(cursor.getColumnIndex("created_time")));
        map.put("extension", Integer.valueOf(cursor.getColumnIndex("extension")));
        map.put("content", Integer.valueOf(cursor.getColumnIndex("content")));
        map.put("file_id", Integer.valueOf(cursor.getColumnIndex("file_id")));
        map.put("file_path", Integer.valueOf(cursor.getColumnIndex("file_path")));
        map.put(ChatTableMsgs.FILE_NAME, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.FILE_NAME)));
        map.put("file_size", Integer.valueOf(cursor.getColumnIndex("file_size")));
        map.put(ChatTableMsgs.THUMB_PATH, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.THUMB_PATH)));
        map.put("duration", Integer.valueOf(cursor.getColumnIndex("duration")));
        map.put("excol_1", Integer.valueOf(cursor.getColumnIndex("excol_1")));
        map.put(ChatTableMsgs.CUSTOM_RECEIPT, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.CUSTOM_RECEIPT)));
        map.put(ChatTableMsgs.AT_USER, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.AT_USER)));
        map.put(ChatTableMsgs.SYN_SL, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.SYN_SL)));
        map.put(ChatTableMsgs.IS_HISTORY, Integer.valueOf(cursor.getColumnIndex(ChatTableMsgs.IS_HISTORY)));
        map.put("excol_2", Integer.valueOf(cursor.getColumnIndex("excol_2")));
        map.put("excol_3", Integer.valueOf(cursor.getColumnIndex("excol_3")));
        return map;
    }

    private void sortMsgDatas(List<RKCloudChatBaseMessage> list) {
        Collections.sort(list, new Comparator<RKCloudChatBaseMessage>() { // from class: com.rongkecloud.chat.impl.ChatDao.1
            @Override // java.util.Comparator
            public int compare(RKCloudChatBaseMessage rKCloudChatBaseMessage, RKCloudChatBaseMessage rKCloudChatBaseMessage2) {
                long j11 = rKCloudChatBaseMessage.mId;
                long j12 = rKCloudChatBaseMessage2.mId;
                if (j11 > j12) {
                    return 1;
                }
                return j11 < j12 ? -1 : 0;
            }
        });
    }

    public long addChatMsg(String str, RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        long jInsert;
        if (this.mDb == null || TextUtils.isEmpty(str) || rKCloudChatBaseMessage == null || TextUtils.isEmpty(rKCloudChatBaseMessage.mChatId)) {
            return 0L;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("INSERT OR IGNORE INTO ");
        stringBuffer.append(ChatTableChats.TABLE_NAME);
        stringBuffer.append("(");
        stringBuffer.append("chat_id");
        stringBuffer.append(",");
        stringBuffer.append(ChatTableChats.CREATER);
        stringBuffer.append(",");
        stringBuffer.append("type");
        stringBuffer.append(",");
        stringBuffer.append("created_time");
        stringBuffer.append(",");
        stringBuffer.append(ChatTableChats.TOTAL_USERS_COUNT);
        stringBuffer.append(") VALUES(?,?,'");
        stringBuffer.append(str);
        stringBuffer.append("',");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append(",?);");
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String string = stringBuffer.toString();
            String[] strArr = {rKCloudChatBaseMessage.mChatId, SingleChat.CHAT_TYPE.equals(str) ? RKCloud.getUserName() : "", SingleChat.CHAT_TYPE.equals(str) ? "2" : "0"};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, string, strArr);
            } else {
                sQLiteDatabase.execSQL(string, strArr);
            }
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "addChatMsg -- insert conv info to db error, info=" + e11.getMessage());
        }
        ContentValues contentValuesConvertToCV = convertToCV(rKCloudChatBaseMessage);
        long j11 = -1;
        try {
            SQLiteDatabase sQLiteDatabase2 = this.mDb;
            jInsert = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.insert(ChatTableMsgs.TABLE_NAME, null, contentValuesConvertToCV) : NBSSQLiteInstrumentation.insert(sQLiteDatabase2, ChatTableMsgs.TABLE_NAME, null, contentValuesConvertToCV);
        } catch (Exception e12) {
            RKCloudLog.m121570w(TAG, "addChatMsg -- execute db error, info=" + e12.getMessage());
            jInsert = -1L;
        }
        if (jInsert <= 0) {
            return jInsert;
        }
        int i11 = (RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE == rKCloudChatBaseMessage.mDirection && RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED == rKCloudChatBaseMessage.mStatus && !"TIP".equals(rKCloudChatBaseMessage.getType())) ? 1 : 0;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("UPDATE ");
        stringBuffer2.append(ChatTableChats.TABLE_NAME);
        stringBuffer2.append(" SET ");
        stringBuffer2.append(ChatTableChats.UNREAD_COUNT);
        stringBuffer2.append("=");
        stringBuffer2.append(ChatTableChats.UNREAD_COUNT);
        stringBuffer2.append("+");
        stringBuffer2.append(i11);
        stringBuffer2.append(" WHERE ");
        stringBuffer2.append("chat_id");
        stringBuffer2.append("=?;");
        try {
            SQLiteDatabase sQLiteDatabase3 = this.mDb;
            String string2 = stringBuffer2.toString();
            String[] strArr2 = {rKCloudChatBaseMessage.mChatId};
            if (C0264s.m968a(sQLiteDatabase3)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase3, string2, strArr2);
            } else {
                sQLiteDatabase3.execSQL(string2, strArr2);
            }
            j11 = jInsert;
        } catch (Exception e13) {
            RKCloudLog.m121570w(TAG, "addChatMsg -- update last msg info error, info=" + e13.getMessage());
        }
        updateChatLastMsgInfo(rKCloudChatBaseMessage.mChatId);
        return j11;
    }

    public long addGroupInfo(GroupChat groupChat) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null || groupChat == null) {
            return 0L;
        }
        try {
            ContentValues contentValuesConvertToCV = convertToCV(groupChat);
            return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(ChatTableChats.TABLE_NAME, null, contentValuesConvertToCV) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, ChatTableChats.TABLE_NAME, null, contentValuesConvertToCV);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "addGroupInfo -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long addGroupUsers(String str, List<String> list) {
        if (this.mDb == null || TextUtils.isEmpty(str) || list == null || list.size() == 0) {
            return 0L;
        }
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(list);
        if (arrayList.size() == 0) {
            return 0L;
        }
        this.mDb.beginTransaction();
        long j11 = 0;
        for (String str2 : arrayList) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("chat_id", str);
                contentValues.put(ChatTableChatUsers.USER_ACCOUNT, str2);
                SQLiteDatabase sQLiteDatabase = this.mDb;
                if ((!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(ChatTableChatUsers.TABLE_NAME, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, ChatTableChatUsers.TABLE_NAME, null, contentValues)) > 0) {
                    j11++;
                }
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "addGroupUsers -- insert user error, info=" + e11.getMessage());
            }
        }
        this.mDb.setTransactionSuccessful();
        this.mDb.endTransaction();
        return j11;
    }

    public long addSingleChat(String str) {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("INSERT OR IGNORE INTO ");
        stringBuffer.append(ChatTableChats.TABLE_NAME);
        stringBuffer.append("(");
        stringBuffer.append("chat_id");
        stringBuffer.append(",");
        stringBuffer.append(ChatTableChats.CREATER);
        stringBuffer.append(",");
        stringBuffer.append("type");
        stringBuffer.append(",");
        stringBuffer.append("created_time");
        stringBuffer.append(",");
        stringBuffer.append(ChatTableChats.TOTAL_USERS_COUNT);
        stringBuffer.append(") VALUES(?,?,?,");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append(",2);");
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String string = stringBuffer.toString();
            String[] strArr = {str, RKCloud.getUserName(), SingleChat.CHAT_TYPE};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, string, strArr);
                return 1L;
            }
            sQLiteDatabase.execSQL(string, strArr);
            return 1L;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "addSingleChat -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long batchAddChatMsgs(Map<String, List<RKCloudChatBaseMessage>> map, List<String> list, List<String> list2) throws SQLException {
        long jBatchAddChatMsgsByChatId = 0;
        if (this.mDb != null && map != null && map.size() != 0) {
            this.mDb.beginTransaction();
            for (String str : map.keySet()) {
                String str2 = (list == null || !list.contains(str)) ? (list2 == null || !list2.contains(str)) ? null : GroupChat.CHAT_TYPE : SingleChat.CHAT_TYPE;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("INSERT OR IGNORE INTO ");
                stringBuffer.append(ChatTableChats.TABLE_NAME);
                stringBuffer.append("(");
                stringBuffer.append("chat_id");
                stringBuffer.append(",");
                stringBuffer.append(ChatTableChats.CREATER);
                stringBuffer.append(",");
                stringBuffer.append("type");
                stringBuffer.append(",");
                stringBuffer.append("created_time");
                stringBuffer.append(",");
                stringBuffer.append(ChatTableChats.TOTAL_USERS_COUNT);
                stringBuffer.append(") VALUES(?,?,'");
                stringBuffer.append(str2);
                stringBuffer.append("',");
                stringBuffer.append(System.currentTimeMillis());
                stringBuffer.append(",?);");
                try {
                    SQLiteDatabase sQLiteDatabase = this.mDb;
                    String string = stringBuffer.toString();
                    String[] strArr = {str, SingleChat.CHAT_TYPE.equals(str2) ? RKCloud.getUserName() : "", SingleChat.CHAT_TYPE.equals(str2) ? "2" : "0"};
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, string, strArr);
                    } else {
                        sQLiteDatabase.execSQL(string, strArr);
                    }
                } catch (Exception e11) {
                    RKCloudLog.m121570w(TAG, "batchAddChatMsgs -- insert conv info to db error, info=" + e11.getMessage());
                }
                jBatchAddChatMsgsByChatId += batchAddChatMsgsByChatId(str, map.get(str));
            }
            this.mDb.setTransactionSuccessful();
            this.mDb.endTransaction();
        }
        return jBatchAddChatMsgsByChatId;
    }

    public long batchAddChatMsgsByChatId(String str, List<RKCloudChatBaseMessage> list) throws SQLException {
        if (this.mDb == null || list == null || list.size() == 0) {
            return 0L;
        }
        long j11 = 0;
        long j12 = 0;
        for (RKCloudChatBaseMessage rKCloudChatBaseMessage : list) {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            ContentValues contentValuesConvertToCV = convertToCV(rKCloudChatBaseMessage);
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.insert(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, null, contentValuesConvertToCV);
            } else {
                sQLiteDatabase.insert(ChatTableMsgs.TABLE_NAME, null, contentValuesConvertToCV);
            }
            j11++;
            if (RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE == rKCloudChatBaseMessage.mDirection && RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED == rKCloudChatBaseMessage.mStatus) {
                j12++;
            }
        }
        if (j11 > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("UPDATE ");
            stringBuffer.append(ChatTableChats.TABLE_NAME);
            stringBuffer.append(" SET ");
            stringBuffer.append(ChatTableChats.UNREAD_COUNT);
            stringBuffer.append("=");
            stringBuffer.append(ChatTableChats.UNREAD_COUNT);
            stringBuffer.append("+");
            stringBuffer.append(j12);
            stringBuffer.append(" WHERE ");
            stringBuffer.append("chat_id");
            stringBuffer.append("=?;");
            try {
                SQLiteDatabase sQLiteDatabase2 = this.mDb;
                String string = stringBuffer.toString();
                String[] strArr = {str};
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, string, strArr);
                } else {
                    sQLiteDatabase2.execSQL(string, strArr);
                }
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "batchAddChatMsgsByChatId--update chat info error, info=" + e11.getMessage());
            }
            updateChatLastMsgInfo(str);
        }
        return j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b5 A[Catch: all -> 0x001e, PHI: r8 r9
  0x00b5: PHI (r8v3 android.database.Cursor) = (r8v2 android.database.Cursor), (r8v9 android.database.Cursor) binds: [B:47:0x00b3, B:44:0x0095] A[DONT_GENERATE, DONT_INLINE]
  0x00b5: PHI (r9v2 java.util.ArrayList) = (r9v1 java.util.ArrayList), (r9v9 java.util.ArrayList) binds: [B:47:0x00b3, B:44:0x0095] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #6 {, blocks: (B:4:0x0005, B:9:0x000d, B:11:0x0014, B:13:0x001a, B:50:0x00ba, B:51:0x00bf, B:52:0x00c9, B:54:0x00cf, B:56:0x00e4, B:57:0x013c, B:59:0x015b, B:66:0x0186, B:62:0x0162, B:65:0x016b, B:69:0x0195, B:71:0x01a4, B:74:0x01ab, B:78:0x01b6, B:80:0x01d4, B:82:0x01e4, B:83:0x01e8, B:85:0x01ee, B:48:0x00b5, B:90:0x01fc, B:91:0x01ff), top: B:102:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba A[Catch: all -> 0x001e, TryCatch #6 {, blocks: (B:4:0x0005, B:9:0x000d, B:11:0x0014, B:13:0x001a, B:50:0x00ba, B:51:0x00bf, B:52:0x00c9, B:54:0x00cf, B:56:0x00e4, B:57:0x013c, B:59:0x015b, B:66:0x0186, B:62:0x0162, B:65:0x016b, B:69:0x0195, B:71:0x01a4, B:74:0x01ab, B:78:0x01b6, B:80:0x01d4, B:82:0x01e4, B:83:0x01e8, B:85:0x01ee, B:48:0x00b5, B:90:0x01fc, B:91:0x01ff), top: B:102:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf A[Catch: all -> 0x001e, TryCatch #6 {, blocks: (B:4:0x0005, B:9:0x000d, B:11:0x0014, B:13:0x001a, B:50:0x00ba, B:51:0x00bf, B:52:0x00c9, B:54:0x00cf, B:56:0x00e4, B:57:0x013c, B:59:0x015b, B:66:0x0186, B:62:0x0162, B:65:0x016b, B:69:0x0195, B:71:0x01a4, B:74:0x01ab, B:78:0x01b6, B:80:0x01d4, B:82:0x01e4, B:83:0x01e8, B:85:0x01ee, B:48:0x00b5, B:90:0x01fc, B:91:0x01ff), top: B:102:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e4 A[Catch: all -> 0x001e, TryCatch #6 {, blocks: (B:4:0x0005, B:9:0x000d, B:11:0x0014, B:13:0x001a, B:50:0x00ba, B:51:0x00bf, B:52:0x00c9, B:54:0x00cf, B:56:0x00e4, B:57:0x013c, B:59:0x015b, B:66:0x0186, B:62:0x0162, B:65:0x016b, B:69:0x0195, B:71:0x01a4, B:74:0x01ab, B:78:0x01b6, B:80:0x01d4, B:82:0x01e4, B:83:0x01e8, B:85:0x01ee, B:48:0x00b5, B:90:0x01fc, B:91:0x01ff), top: B:102:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01fc A[Catch: all -> 0x001e, TRY_ENTER, TryCatch #6 {, blocks: (B:4:0x0005, B:9:0x000d, B:11:0x0014, B:13:0x001a, B:50:0x00ba, B:51:0x00bf, B:52:0x00c9, B:54:0x00cf, B:56:0x00e4, B:57:0x013c, B:59:0x015b, B:66:0x0186, B:62:0x0162, B:65:0x016b, B:69:0x0195, B:71:0x01a4, B:74:0x01ab, B:78:0x01b6, B:80:0x01d4, B:82:0x01e4, B:83:0x01e8, B:85:0x01ee, B:48:0x00b5, B:90:0x01fc, B:91:0x01ff), top: B:102:0x0005, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized long batchAddGroups(List<GroupChat> list) {
        Cursor cursorQuery;
        ArrayList arrayList;
        long j11;
        long j12 = 0;
        if (this.mDb == null) {
            return 0L;
        }
        ArrayList<GroupChat> arrayList2 = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList2.addAll(list);
        }
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String[] strArr = {"chat_id"};
            String str = String.format("%s=?", "type");
            String[] strArr2 = {GroupChat.CHAT_TYPE};
            cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableChats.TABLE_NAME, strArr, str, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableChats.TABLE_NAME, strArr, str, strArr2, null, null, null);
        } catch (Exception e11) {
            e = e11;
            cursorQuery = null;
            arrayList = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
            }
            throw th;
        }
        if (cursorQuery != null) {
            try {
                try {
                    if (cursorQuery.getCount() > 0) {
                        arrayList = new ArrayList(cursorQuery.getCount());
                        try {
                            cursorQuery.moveToFirst();
                            while (!cursorQuery.isAfterLast()) {
                                arrayList.add(cursorQuery.getString(0).toLowerCase(Locale.US));
                                cursorQuery.moveToNext();
                            }
                        } catch (Exception e12) {
                            e = e12;
                            RKCloudLog.m121570w(TAG, "batchAddGroups -- get exist groups info error, info=" + e.getMessage());
                            if (cursorQuery != null) {
                            }
                            if (arrayList == null) {
                            }
                            this.mDb.beginTransaction();
                            long j13 = 0;
                            while (r2.hasNext()) {
                            }
                            this.mDb.setTransactionSuccessful();
                            this.mDb.endTransaction();
                            if (arrayList.size() > 0) {
                            }
                            return j13;
                        }
                    } else {
                        arrayList = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                arrayList = null;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            this.mDb.beginTransaction();
            long j132 = 0;
            for (GroupChat groupChat : arrayList2) {
                if (arrayList.contains(groupChat.mChatId.toLowerCase(Locale.US))) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("name", groupChat.mChatName);
                    contentValues.put(ChatTableChats.CREATER, groupChat.getGroupCreater());
                    j11 = j12;
                    contentValues.put("created_time", Long.valueOf(groupChat.mCreatedTime));
                    contentValues.put(ChatTableChats.TOTAL_USERS_COUNT, Integer.valueOf(groupChat.mTotalUsersCount));
                    contentValues.put(ChatTableChats.INVITE_AUTHORITY, Integer.valueOf(groupChat.mInviteAuth));
                    contentValues.put(ChatTableChats.INFO_LAST_SYNCTIME, Long.valueOf(groupChat.mInfoLastSyncTime));
                    contentValues.put(ChatTableChats.REMIND_STATUS, Boolean.valueOf(groupChat.getRemindStatus()));
                    try {
                        SQLiteDatabase sQLiteDatabase2 = this.mDb;
                        String str2 = String.format("%s=?", "chat_id");
                        String[] strArr3 = {groupChat.mChatId};
                        if ((!C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.update(ChatTableChats.TABLE_NAME, contentValues, str2, strArr3) : NBSSQLiteInstrumentation.update(sQLiteDatabase2, ChatTableChats.TABLE_NAME, contentValues, str2, strArr3)) > 0) {
                            j132++;
                        }
                    } catch (Exception e14) {
                        RKCloudLog.m121570w(TAG, "batchAddGroups--update conv error, info=" + e14.getMessage());
                    }
                    arrayList.remove(groupChat.mChatId.toLowerCase(Locale.US));
                    j12 = j11;
                } else {
                    j11 = j12;
                    try {
                        SQLiteDatabase sQLiteDatabase3 = this.mDb;
                        ContentValues contentValuesConvertToCV = convertToCV(groupChat);
                        if ((!C0264s.m968a(sQLiteDatabase3) ? sQLiteDatabase3.insert(ChatTableChats.TABLE_NAME, null, contentValuesConvertToCV) : NBSSQLiteInstrumentation.insert(sQLiteDatabase3, ChatTableChats.TABLE_NAME, null, contentValuesConvertToCV)) > j11) {
                            j132++;
                        }
                    } catch (Exception e15) {
                        RKCloudLog.m121570w(TAG, "batchAddGroups--add conv error, info=" + e15.getMessage());
                    }
                    j12 = j11;
                }
            }
            this.mDb.setTransactionSuccessful();
            this.mDb.endTransaction();
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    deleteChat((String) it.next());
                }
            }
            return j132;
        }
    }

    public long clearChatAllInfos(String str) {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        this.mDb.beginTransaction();
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String str2 = String.format("%s=?", "chat_id");
                String[] strArr = {str};
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase, ChatTableDrafts.TABLE_NAME, str2, strArr);
                } else {
                    sQLiteDatabase.delete(ChatTableDrafts.TABLE_NAME, str2, strArr);
                }
                SQLiteDatabase sQLiteDatabase2 = this.mDb;
                ContentValues deleteCV = getDeleteCV();
                String str3 = String.format("%s=?", "chat_id");
                String[] strArr2 = {str};
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.update(sQLiteDatabase2, ChatTableMsgs.TABLE_NAME, deleteCV, str3, strArr2);
                } else {
                    sQLiteDatabase2.update(ChatTableMsgs.TABLE_NAME, deleteCV, str3, strArr2);
                }
                SQLiteDatabase sQLiteDatabase3 = this.mDb;
                String str4 = String.format("%s=?", "chat_id");
                String[] strArr3 = {str};
                if (C0264s.m968a(sQLiteDatabase3)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase3, ChatTableChatUsers.TABLE_NAME, str4, strArr3);
                } else {
                    sQLiteDatabase3.delete(ChatTableChatUsers.TABLE_NAME, str4, strArr3);
                }
                SQLiteDatabase sQLiteDatabase4 = this.mDb;
                String str5 = String.format("%s=?", "chat_id");
                String[] strArr4 = {str};
                if (C0264s.m968a(sQLiteDatabase4)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase4, ChatTableChats.TABLE_NAME, str5, strArr4);
                } else {
                    sQLiteDatabase4.delete(ChatTableChats.TABLE_NAME, str5, strArr4);
                }
                this.mDb.setTransactionSuccessful();
                this.mDb.endTransaction();
                return 1L;
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "deleteChat -- execute db error, info=" + e11.getMessage());
                this.mDb.endTransaction();
                return -1L;
            }
        } catch (Throwable th2) {
            this.mDb.endTransaction();
            throw th2;
        }
    }

    public long clearChatsDataOfUser() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null) {
            return 0L;
        }
        sQLiteDatabase.beginTransaction();
        try {
            try {
                SQLiteDatabase sQLiteDatabase2 = this.mDb;
                if (C0264s.m968a(sQLiteDatabase2)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase2, ChatTableDrafts.TABLE_NAME, null, null);
                } else {
                    sQLiteDatabase2.delete(ChatTableDrafts.TABLE_NAME, null, null);
                }
                SQLiteDatabase sQLiteDatabase3 = this.mDb;
                ContentValues deleteCV = getDeleteCV();
                if (C0264s.m968a(sQLiteDatabase3)) {
                    NBSSQLiteInstrumentation.update(sQLiteDatabase3, ChatTableMsgs.TABLE_NAME, deleteCV, null, null);
                } else {
                    sQLiteDatabase3.update(ChatTableMsgs.TABLE_NAME, deleteCV, null, null);
                }
                SQLiteDatabase sQLiteDatabase4 = this.mDb;
                String str = String.format("%s=?", "type");
                String[] strArr = {SingleChat.CHAT_TYPE};
                if (C0264s.m968a(sQLiteDatabase4)) {
                    NBSSQLiteInstrumentation.delete(sQLiteDatabase4, ChatTableChats.TABLE_NAME, str, strArr);
                } else {
                    sQLiteDatabase4.delete(ChatTableChats.TABLE_NAME, str, strArr);
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put(ChatTableChats.LAST_MSG_ID, (Integer) 0);
                contentValues.put(ChatTableChats.LAST_MSG_CREATEDTIME, (Integer) 0);
                contentValues.put(ChatTableChats.UNREAD_COUNT, (Integer) 0);
                SQLiteDatabase sQLiteDatabase5 = this.mDb;
                String str2 = String.format("%s!=?", "type");
                String[] strArr2 = {SingleChat.CHAT_TYPE};
                if (C0264s.m968a(sQLiteDatabase5)) {
                    NBSSQLiteInstrumentation.update(sQLiteDatabase5, ChatTableChats.TABLE_NAME, contentValues, str2, strArr2);
                } else {
                    sQLiteDatabase5.update(ChatTableChats.TABLE_NAME, contentValues, str2, strArr2);
                }
                this.mDb.setTransactionSuccessful();
                this.mDb.endTransaction();
                return 1L;
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "clearAllChatDatas -- execute error, info=" + e11.getMessage());
                this.mDb.endTransaction();
                return -1L;
            }
        } catch (Throwable th2) {
            this.mDb.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fe A[Catch: Exception -> 0x0102, TryCatch #2 {Exception -> 0x0102, blocks: (B:40:0x00f2, B:42:0x00fe, B:46:0x0107, B:48:0x010d, B:45:0x0104), top: B:56:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104 A[Catch: Exception -> 0x0102, TryCatch #2 {Exception -> 0x0102, blocks: (B:40:0x00f2, B:42:0x00fe, B:46:0x0107, B:48:0x010d, B:45:0x0104), top: B:56:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d A[Catch: Exception -> 0x0102, TRY_LEAVE, TryCatch #2 {Exception -> 0x0102, blocks: (B:40:0x00f2, B:42:0x00fe, B:46:0x0107, B:48:0x010d, B:45:0x0104), top: B:56:0x00f2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long deleteChatMsg(String str, String str2) {
        String str3;
        SQLiteDatabase sQLiteDatabase;
        long j11 = 0;
        if (this.mDb == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0L;
        }
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase2 = this.mDb;
                String str4 = "SELECT _id," + ChatTableMsgs.MSG_SERIALNUM + " FROM " + ChatTableMsgs.TABLE_NAME + " WHERE chat_id=? ORDER BY " + ChatTableMsgs.DEFAULT_ORDER_BY + " DESC LIMIT 0,2;";
                String[] strArr = {str};
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.rawQuery(str4, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, str4, strArr);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            cursorRawQuery.moveToFirst();
                            int i11 = 0;
                            while (!cursorRawQuery.isAfterLast()) {
                                if (i11 == 0) {
                                    string = cursorRawQuery.getString(1);
                                    cursorRawQuery.getLong(0);
                                } else {
                                    cursorRawQuery.getString(1);
                                    j11 = cursorRawQuery.getLong(0);
                                }
                                i11++;
                                cursorRawQuery.moveToNext();
                            }
                        }
                    } catch (Exception e11) {
                        String str5 = string;
                        cursor2 = cursorRawQuery;
                        e = e11;
                        str3 = str5;
                        RKCloudLog.m121570w(TAG, "deleteChatMsg -- query last msgids error, info=" + e.getMessage());
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        string = str3;
                        String str6 = String.format("%s=?", ChatTableMsgs.MSG_SERIALNUM);
                        String[] strArr2 = {str2};
                        sQLiteDatabase = this.mDb;
                        ContentValues deleteCV = getDeleteCV();
                        if (C0264s.m968a(sQLiteDatabase)) {
                        }
                        if (str2.equals(string)) {
                        }
                        return 1L;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e12) {
                e = e12;
                str3 = null;
            }
            String str62 = String.format("%s=?", ChatTableMsgs.MSG_SERIALNUM);
            String[] strArr22 = {str2};
            try {
                sQLiteDatabase = this.mDb;
                ContentValues deleteCV2 = getDeleteCV();
                if (C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.update(ChatTableMsgs.TABLE_NAME, deleteCV2, str62, strArr22);
                } else {
                    NBSSQLiteInstrumentation.update(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, deleteCV2, str62, strArr22);
                }
                if (str2.equals(string)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(ChatTableChats.LAST_MSG_ID, Long.valueOf(j11));
                    contentValues.put(ChatTableChats.UNREAD_COUNT, (Integer) 0);
                    updateChatInfo(str, contentValues);
                }
                return 1L;
            } catch (Exception e13) {
                RKCloudLog.m121570w(TAG, "deleteChatMsg -- execute db error, info=" + e13.getMessage());
                return -1L;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[LOOP:0: B:37:0x0112->B:39:0x0118, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0145 A[Catch: Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, blocks: (B:41:0x0139, B:43:0x0145, B:47:0x014e, B:49:0x0154, B:46:0x014b), top: B:60:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014b A[Catch: Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, blocks: (B:41:0x0139, B:43:0x0145, B:47:0x014e, B:49:0x0154, B:46:0x014b), top: B:60:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0154 A[Catch: Exception -> 0x0149, TRY_LEAVE, TryCatch #2 {Exception -> 0x0149, blocks: (B:41:0x0139, B:43:0x0145, B:47:0x014e, B:49:0x0154, B:46:0x014b), top: B:60:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long deleteChatMsgs(String str, List<String> list) {
        Cursor cursor;
        StringBuffer stringBuffer;
        SQLiteDatabase sQLiteDatabase;
        if (this.mDb == null || TextUtils.isEmpty(str) || list == null || list.size() == 0) {
            return 0L;
        }
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(list);
        if (arrayList.size() == 0) {
            return 0L;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("SELECT ");
        stringBuffer2.append(ChatTableMsgs.MSG_SERIALNUM);
        stringBuffer2.append(" FROM ");
        stringBuffer2.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer2.append(" WHERE ");
        stringBuffer2.append("chat_id");
        stringBuffer2.append("=?");
        stringBuffer2.append(" ORDER BY ");
        stringBuffer2.append("_id");
        stringBuffer2.append(" DESC");
        stringBuffer2.append(" LIMIT 0,1;");
        Cursor cursor2 = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            SQLiteDatabase sQLiteDatabase2 = this.mDb;
            String string2 = stringBuffer2.toString();
            String[] strArr = {str};
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.rawQuery(string2, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, string2, strArr);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        cursorRawQuery.moveToFirst();
                        string = cursorRawQuery.getString(0);
                    }
                } catch (Exception e11) {
                    cursor = cursorRawQuery;
                    e = e11;
                    try {
                        RKCloudLog.m121570w(TAG, "deleteChatMsgs -- query last msgid error, info=" + e.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        stringBuffer = new StringBuffer();
                        stringBuffer.append("UPDATE ");
                        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
                        stringBuffer.append(" SET ");
                        stringBuffer.append(ChatTableMsgs.DELETE);
                        stringBuffer.append(" = 1");
                        stringBuffer.append(" WHERE ");
                        stringBuffer.append("chat_id");
                        stringBuffer.append("=?");
                        stringBuffer.append(" AND ");
                        stringBuffer.append(ChatTableMsgs.MSG_SERIALNUM);
                        stringBuffer.append(" IN(");
                        String[] strArr2 = new String[arrayList.size() + 1];
                        strArr2[0] = str;
                        int i11 = 1;
                        while (r3.hasNext()) {
                        }
                        stringBuffer.deleteCharAt(stringBuffer.length() - 1).append(");");
                        sQLiteDatabase = this.mDb;
                        String string3 = stringBuffer.toString();
                        if (C0264s.m968a(sQLiteDatabase)) {
                        }
                        if (arrayList.contains(string)) {
                        }
                        return 1L;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor2 = cursorRawQuery;
                    if (cursor2 != null) {
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e12) {
            e = e12;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        stringBuffer = new StringBuffer();
        stringBuffer.append("UPDATE ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" SET ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append(" = 1");
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?");
        stringBuffer.append(" AND ");
        stringBuffer.append(ChatTableMsgs.MSG_SERIALNUM);
        stringBuffer.append(" IN(");
        String[] strArr22 = new String[arrayList.size() + 1];
        strArr22[0] = str;
        int i112 = 1;
        for (String str2 : arrayList) {
            stringBuffer.append("?,");
            strArr22[i112] = str2;
            i112++;
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1).append(");");
        try {
            sQLiteDatabase = this.mDb;
            String string32 = stringBuffer.toString();
            if (C0264s.m968a(sQLiteDatabase)) {
                sQLiteDatabase.execSQL(string32, strArr22);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, string32, strArr22);
            }
            if (arrayList.contains(string)) {
                updateChatLastMsgInfo(str);
            }
            return 1L;
        } catch (Exception e13) {
            RKCloudLog.m121570w(TAG, "deleteChatMsgs -- execute db error, info=" + e13.getMessage());
            return -1L;
        }
    }

    public long deleteGroupUsers(String str, String... strArr) {
        if (this.mDb == null || TextUtils.isEmpty(str) || strArr == null || strArr.length == 0) {
            return 0L;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DELETE FROM ");
        stringBuffer.append(ChatTableChatUsers.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?");
        stringBuffer.append(" AND ");
        stringBuffer.append(ChatTableChatUsers.USER_ACCOUNT);
        stringBuffer.append(" IN(");
        String[] strArr2 = new String[strArr.length + 1];
        int i11 = 0;
        strArr2[0] = str;
        int length = strArr.length;
        int i12 = 1;
        while (i11 < length) {
            String str2 = strArr[i11];
            stringBuffer.append("?,");
            strArr2[i12] = str2;
            i11++;
            i12++;
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1).append(");");
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String string = stringBuffer.toString();
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, string, strArr2);
                return 1L;
            }
            sQLiteDatabase.execSQL(string, strArr2);
            return 1L;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "deleteGroupUsers -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public void finalize() throws Throwable {
        String str = TAG;
        RKCloudLog.m121565d(str, "-----------------start finalize---------------------------");
        closeDB();
        super.finalize();
        RKCloudLog.m121565d(str, "-----------------end finalize---------------------------");
    }

    public long getChatSl(String str) {
        String[] strArr = {str, ChatTableChatsProperty.KEY_CHAT_SL};
        SQLiteDatabase sQLiteDatabase = this.mDb;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableChatsProperty.TABLE_NAME, null, "chatid=? AND key = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableChatsProperty.TABLE_NAME, null, "chatid=? AND key = ?", strArr, null, null, null);
        long j11 = cursorQuery.moveToFirst() ? Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("value"))) : 0L;
        cursorQuery.close();
        return j11;
    }

    public String getDraftContent(String str) throws Throwable {
        Throwable th2;
        Exception exc;
        String str2;
        Cursor cursor = null;
        string = null;
        string = null;
        String string = null;
        Cursor cursor2 = null;
        if (this.mDb != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.mDb;
                        String[] strArr = {"content"};
                        String str3 = String.format("%s=?", "chat_id");
                        String[] strArr2 = {str};
                        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableDrafts.TABLE_NAME, strArr, str3, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableDrafts.TABLE_NAME, strArr, str3, strArr2, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.getCount() > 0) {
                                    cursorQuery.moveToFirst();
                                    string = cursorQuery.getString(0);
                                    SQLiteDatabase sQLiteDatabase2 = this.mDb;
                                    String str4 = String.format("%s=?", "chat_id");
                                    String[] strArr3 = {str};
                                    if (C0264s.m968a(sQLiteDatabase2)) {
                                        NBSSQLiteInstrumentation.delete(sQLiteDatabase2, ChatTableDrafts.TABLE_NAME, str4, strArr3);
                                    } else {
                                        sQLiteDatabase2.delete(ChatTableDrafts.TABLE_NAME, str4, strArr3);
                                    }
                                }
                            } catch (Exception e11) {
                                exc = e11;
                                str2 = string;
                                cursor2 = cursorQuery;
                                RKCloudLog.m121570w(TAG, "getDraftContent -- execute db error, info=" + exc.getMessage());
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                return str2;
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
                        return string;
                    } catch (Exception e12) {
                        exc = e12;
                        str2 = null;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
        return null;
    }

    public long getLeastMsgIdOfUnreadMsgs(String str, int i11) {
        long j11 = 0;
        if (this.mDb == null || TextUtils.isEmpty(str) || i11 <= 0) {
            return 0L;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT ");
        stringBuffer.append("_id");
        stringBuffer.append(" FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?");
        stringBuffer.append(" AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append("=0 ");
        stringBuffer.append(" AND ");
        stringBuffer.append("direction");
        stringBuffer.append("=?");
        stringBuffer.append(" ORDER BY  ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_ORDER_BY);
        stringBuffer.append(" ");
        stringBuffer.append(" LIMIT 0,?;");
        String[] strArr = {str, RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE.name(), String.valueOf(i11)};
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    cursorRawQuery.moveToFirst();
                    while (!cursorRawQuery.isAfterLast()) {
                        j11 = cursorRawQuery.getLong(0);
                        cursorRawQuery.moveToNext();
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j11;
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "getLeastMsgIdOfUnreadMsgs -- execute db error, info=" + e11.getMessage());
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j11;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    public SQLiteDatabase getSQLiteDatabase() {
        return this.mDb;
    }

    public boolean isExistGroupChat(String str) {
        boolean z11 = false;
        if (this.mDb != null && !TextUtils.isEmpty(str)) {
            String str2 = String.format("%s=? AND %s=?", "chat_id", "type");
            String[] strArr = {str, GroupChat.CHAT_TYPE};
            Cursor cursorQuery = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.mDb;
                    cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableChats.TABLE_NAME, null, str2, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableChats.TABLE_NAME, null, str2, strArr, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.getCount() > 0) {
                            z11 = true;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return z11;
                } catch (Exception e11) {
                    RKCloudLog.m121570w(TAG, "isExistGroupChat -- execute db error, info=" + e11.getMessage());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th2;
            }
        }
        return false;
    }

    public void openDB(String str) {
        DBHelper dBHelper = new DBHelper(this.mContext, str);
        this.mDbHelper = dBHelper;
        this.mDb = dBHelper.getWritableDatabase();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseChat> queryAllChats() {
        ArrayList arrayList;
        if (this.mDb == null) {
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT a.");
        stringBuffer.append("chat_id");
        stringBuffer.append(",a.");
        stringBuffer.append("type");
        stringBuffer.append(",a.");
        stringBuffer.append("name");
        stringBuffer.append(",a.");
        stringBuffer.append("remark");
        stringBuffer.append(",a.");
        stringBuffer.append(ChatTableChats.TOTAL_USERS_COUNT);
        stringBuffer.append(",a.");
        stringBuffer.append(ChatTableChats.UNREAD_COUNT);
        stringBuffer.append(",a.");
        stringBuffer.append(ChatTableChats.IS_TOP);
        stringBuffer.append(",a.");
        stringBuffer.append(ChatTableChats.LAST_MSG_CREATEDTIME);
        stringBuffer.append(",a.");
        stringBuffer.append(ChatTableChats.LAST_MSG_ID);
        stringBuffer.append(",b.");
        stringBuffer.append(ChatTableMsgs.MSG_SERIALNUM);
        stringBuffer.append(",b.");
        stringBuffer.append("type");
        stringBuffer.append(",b.");
        stringBuffer.append("content");
        stringBuffer.append(",b.");
        stringBuffer.append("status");
        stringBuffer.append(",b.");
        stringBuffer.append("direction");
        stringBuffer.append(",b.");
        stringBuffer.append("sender");
        stringBuffer.append(",b.");
        stringBuffer.append("extension");
        stringBuffer.append(",b.");
        stringBuffer.append(ChatTableMsgs.FILE_NAME);
        stringBuffer.append(",b.");
        stringBuffer.append(ChatTableMsgs.MSG_TIME);
        stringBuffer.append(",b.");
        stringBuffer.append("file_size");
        stringBuffer.append(",b.");
        stringBuffer.append("file_path");
        stringBuffer.append(",b.");
        stringBuffer.append("duration");
        stringBuffer.append(",b.");
        stringBuffer.append(ChatTableMsgs.THUMB_PATH);
        stringBuffer.append(",b.");
        stringBuffer.append(ChatTableMsgs.AT_USER);
        stringBuffer.append(",IFNULL(c.");
        stringBuffer.append("content");
        stringBuffer.append(",'') draftcontent");
        stringBuffer.append(",IFNULL(c.");
        stringBuffer.append("extension");
        stringBuffer.append(",'') draftext");
        stringBuffer.append(" FROM ");
        stringBuffer.append(ChatTableChats.TABLE_NAME);
        stringBuffer.append(" a");
        stringBuffer.append(" LEFT OUTER JOIN ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" b");
        stringBuffer.append(" ON a.");
        stringBuffer.append("chat_id");
        stringBuffer.append("=b.");
        stringBuffer.append("chat_id");
        stringBuffer.append(" AND a.");
        stringBuffer.append(ChatTableChats.LAST_MSG_ID);
        stringBuffer.append("=b.");
        stringBuffer.append("_id");
        stringBuffer.append(" LEFT OUTER JOIN ");
        stringBuffer.append(ChatTableDrafts.TABLE_NAME);
        stringBuffer.append(" c");
        stringBuffer.append(" ON a.");
        stringBuffer.append("chat_id");
        stringBuffer.append("=c.");
        stringBuffer.append("chat_id");
        stringBuffer.append(" WHERE a.");
        stringBuffer.append(ChatTableChats.LAST_MSG_CREATEDTIME);
        stringBuffer.append(">0");
        stringBuffer.append(" AND a.");
        stringBuffer.append(ChatTableChats.CREATER);
        stringBuffer.append("!=''");
        stringBuffer.append(" ORDER BY a.");
        stringBuffer.append(ChatTableChats.SET_TOP_TIME);
        stringBuffer.append(" DESC");
        stringBuffer.append(",b.");
        stringBuffer.append(ChatTableMsgs.MSG_TIME);
        stringBuffer.append(" DESC");
        stringBuffer.append(",a.");
        stringBuffer.append(ChatTableChats.LAST_MSG_ID);
        stringBuffer.append(" DESC");
        stringBuffer.append(",a.");
        stringBuffer.append("created_time");
        stringBuffer.append(" DESC;");
        Cursor cursor = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorRawQuery.getCount());
                                try {
                                    cursorRawQuery.moveToFirst();
                                    while (!cursorRawQuery.isAfterLast()) {
                                        String string2 = cursorRawQuery.getString(1);
                                        RKCloudChatBaseChat singleChat = SingleChat.CHAT_TYPE.equals(string2) ? new SingleChat() : GroupChat.CHAT_TYPE.equals(string2) ? new GroupChat() : null;
                                        if (singleChat != null) {
                                            singleChat.mChatId = cursorRawQuery.getString(0);
                                            singleChat.mChatName = cursorRawQuery.getString(2);
                                            singleChat.mGroupDescription = cursorRawQuery.getString(3);
                                            singleChat.mTotalUsersCount = cursorRawQuery.getInt(4);
                                            singleChat.mUnReadMsgCnt = cursorRawQuery.getInt(5);
                                            singleChat.mLastMsgCreatedTime = cursorRawQuery.getLong(7);
                                            singleChat.mIsTop = cursorRawQuery.getInt(6);
                                            String string3 = cursorRawQuery.getString(23);
                                            String string4 = cursorRawQuery.getString(24);
                                            if (TextUtils.isEmpty(string3)) {
                                                long j11 = cursorRawQuery.getLong(8);
                                                singleChat.mLastMsgId = j11;
                                                if (j11 > 0) {
                                                    String string5 = cursorRawQuery.getString(10);
                                                    RKCloudChatBaseMessage textMessage = "TEXT".equals(string5) ? new TextMessage() : "IMAGE".equals(string5) ? new ImageMessage() : "AUDIO".equals(string5) ? new AudioMessage() : "VIDEO".equals(string5) ? new VideoMessage() : "FILE".equals(string5) ? new FileMessage() : "CUSTOM".equals(string5) ? new CustomMessage() : "LOCAL_TEXT".equals(string5) ? new LocalMessage() : "TIP".equals(string5) ? new TipMessage() : null;
                                                    if (textMessage != null) {
                                                        textMessage.mId = j11;
                                                        textMessage.mChatId = cursorRawQuery.getString(0);
                                                        textMessage.mMsgSerialNum = cursorRawQuery.getString(9);
                                                        textMessage.mContent = cursorRawQuery.getString(11);
                                                        String string6 = cursorRawQuery.getString(12);
                                                        if (!TextUtils.isEmpty(string6)) {
                                                            textMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.valueOf(string6);
                                                        }
                                                        String string7 = cursorRawQuery.getString(13);
                                                        if (!TextUtils.isEmpty(string7)) {
                                                            textMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.valueOf(string7);
                                                        }
                                                        textMessage.mSender = cursorRawQuery.getString(14);
                                                        textMessage.mExtension = cursorRawQuery.getString(15);
                                                        textMessage.mFileName = cursorRawQuery.getString(16);
                                                        textMessage.mFileSize = cursorRawQuery.getLong(18);
                                                        textMessage.mFilePath = cursorRawQuery.getString(19);
                                                        textMessage.mDuration = cursorRawQuery.getInt(20);
                                                        textMessage.mThumbPath = cursorRawQuery.getString(21);
                                                        textMessage.mMsgTime = cursorRawQuery.getLong(17);
                                                        if (textMessage instanceof TextMessage) {
                                                            ((TextMessage) textMessage).setAtUser(cursorRawQuery.getString(22));
                                                        }
                                                        singleChat.mLastMsgObj = textMessage;
                                                    }
                                                }
                                            } else {
                                                TextMessage textMessage2 = new TextMessage();
                                                textMessage2.mContent = string3;
                                                textMessage2.mExtension = string4;
                                                textMessage2.mSender = RKCloud.getUserName();
                                                textMessage2.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                                                textMessage2.mStatus = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
                                                textMessage2.mIsDraft = true;
                                                singleChat.mLastMsgObj = textMessage2;
                                            }
                                            arrayList.add(singleChat);
                                        }
                                        cursorRawQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    cursor = cursorRawQuery;
                                    e = e11;
                                    RKCloudLog.m121570w(TAG, "queryAllChats -- execute db error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            cursor = cursorRawQuery;
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        cursor = cursorRawQuery;
                        e = e12;
                        arrayList = null;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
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

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseChat> queryAllGroupsInfo(String str, int i11) {
        String str2;
        String[] strArr;
        String str3;
        String[] strArr2;
        Exception exc;
        ArrayList arrayList;
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        boolean z11 = false;
        String str4 = String.format("%s DESC", "created_time");
        Cursor cursor = null;
        Map<String, Integer> chatColumnIndexs = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        cursor = null;
        if (i11 == 0) {
            str2 = String.format("%s>0 AND %s=?", ChatTableChats.INFO_LAST_SYNCTIME, "type");
            strArr = new String[]{GroupChat.CHAT_TYPE};
        } else {
            if (1 == i11) {
                str3 = String.format("%s>0 AND %s=? AND %s=?", ChatTableChats.INFO_LAST_SYNCTIME, "type", ChatTableChats.CREATER);
                strArr2 = new String[]{GroupChat.CHAT_TYPE, str};
            } else if (2 == i11) {
                str3 = String.format("%s>0 AND %s=? AND %s!=?", ChatTableChats.INFO_LAST_SYNCTIME, "type", ChatTableChats.CREATER);
                strArr2 = new String[]{GroupChat.CHAT_TYPE, str};
            } else {
                str2 = null;
                strArr = null;
            }
            str2 = str3;
            strArr = strArr2;
        }
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableChats.TABLE_NAME, null, str2, strArr, null, null, str4) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableChats.TABLE_NAME, null, str2, strArr, null, null, str4);
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorQuery.getCount());
                                try {
                                    cursorQuery.moveToFirst();
                                    while (!cursorQuery.isAfterLast()) {
                                        if (!z11) {
                                            chatColumnIndexs = getChatColumnIndexs(cursorQuery);
                                            z11 = true;
                                        }
                                        arrayList.add(buildChatObj(chatColumnIndexs, cursorQuery));
                                        cursorQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    e = e11;
                                    cursor = cursorQuery;
                                    exc = e;
                                    RKCloudLog.m121570w(TAG, "queryAllGroupsInfo -- execute db error, info=" + exc.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            arrayList = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        Throwable th3 = th;
                        if (cursor == null) {
                            throw th3;
                        }
                        cursor.close();
                        throw th3;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e13) {
                exc = e13;
                arrayList = null;
            }
            return arrayList2 != null ? new ArrayList() : arrayList2;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseMessage> queryAllMsgsByType(String str, String str2) throws Throwable {
        ArrayList arrayList;
        if (this.mDb == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?");
        stringBuffer.append(" AND ");
        stringBuffer.append("type");
        stringBuffer.append("=? AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append("=?");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_REVERSE_ORDER_BY);
        stringBuffer.append(";");
        String[] strArr = {str, str2.toUpperCase(), "0"};
        Cursor cursor = null;
        Map<String, Integer> msgColumnIndexs = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorRawQuery.getCount());
                                try {
                                    cursorRawQuery.moveToFirst();
                                    boolean z11 = false;
                                    while (!cursorRawQuery.isAfterLast()) {
                                        if (!z11) {
                                            msgColumnIndexs = getMsgColumnIndexs(cursorRawQuery);
                                            z11 = true;
                                        }
                                        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs, cursorRawQuery);
                                        if (rKCloudChatBaseMessageBuildMsgObj != null) {
                                            arrayList.add(rKCloudChatBaseMessageBuildMsgObj);
                                        }
                                        cursorRawQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    cursor = cursorRawQuery;
                                    e = e11;
                                    RKCloudLog.m121570w(TAG, "queryAllMsgsByType -- execute db error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            cursor = cursorRawQuery;
                            e = e12;
                            arrayList = null;
                        }
                    } catch (Throwable th2) {
                        cursor = cursorRawQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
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

    public int queryAllUnReadCount() {
        int iIntValue = 0;
        if (this.mDb == null) {
            return 0;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT total(");
        stringBuffer.append(ChatTableChats.UNREAD_COUNT);
        stringBuffer.append(")");
        stringBuffer.append(" FROM ");
        stringBuffer.append(ChatTableChats.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append(ChatTableChats.LAST_MSG_CREATEDTIME);
        stringBuffer.append(">0");
        stringBuffer.append(" AND ");
        stringBuffer.append(ChatTableChats.CREATER);
        stringBuffer.append("!=''");
        stringBuffer.append(";");
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, null);
                if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
                    cursorRawQuery.moveToFirst();
                    iIntValue = Integer.valueOf(cursorRawQuery.getString(0)).intValue();
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return iIntValue;
            } catch (Exception e11) {
                RKCloudLog.m121570w(TAG, "queryAllUnReadCount --  execute db error, info=" + e11.getMessage());
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return 0;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RKCloudChatBaseChat queryChatBaseInfo(String str) {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursor2 = null;
        rKCloudChatBaseChatBuildChatObj = null;
        RKCloudChatBaseChat rKCloudChatBaseChatBuildChatObj = null;
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = String.format("%s=?", "chat_id");
        String[] strArr = {str};
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableChats.TABLE_NAME, null, str2, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableChats.TABLE_NAME, null, str2, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        rKCloudChatBaseChatBuildChatObj = buildChatObj(getChatColumnIndexs(cursorQuery), cursorQuery);
                    }
                } catch (Exception e11) {
                    cursor = cursorQuery;
                    exc = e11;
                    try {
                        RKCloudLog.m121570w(TAG, "queryChatBaseInfo -- execute db error, info=" + exc.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursor2 = cursorQuery;
                    th2 = th;
                    if (cursor2 != null) {
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return rKCloudChatBaseChatBuildChatObj;
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, RKCloudChatBaseChat> queryChatInfosByChatIds(Set<String> set) throws Throwable {
        HashMap map;
        if (this.mDb == null || set == null || set.size() == 0) {
            return new HashMap();
        }
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(set);
        if (arrayList.size() == 0) {
            return new HashMap();
        }
        String[] strArr = new String[arrayList.size()];
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableChats.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append(" IN(");
        boolean z11 = false;
        int i11 = 0;
        for (String str : arrayList) {
            stringBuffer.append("?,");
            strArr[i11] = str;
            i11++;
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1).append(");");
        Cursor cursor = null;
        Map<String, Integer> chatColumnIndexs = null;
        map = null;
        HashMap map2 = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                map = new HashMap(cursorRawQuery.getCount());
                                try {
                                    cursorRawQuery.moveToFirst();
                                    while (!cursorRawQuery.isAfterLast()) {
                                        if (!z11) {
                                            chatColumnIndexs = getChatColumnIndexs(cursorRawQuery);
                                            z11 = true;
                                        }
                                        RKCloudChatBaseChat rKCloudChatBaseChatBuildChatObj = buildChatObj(chatColumnIndexs, cursorRawQuery);
                                        map.put(rKCloudChatBaseChatBuildChatObj.mChatId.toLowerCase(Locale.US), rKCloudChatBaseChatBuildChatObj);
                                        cursorRawQuery.moveToNext();
                                    }
                                    map2 = map;
                                } catch (Exception e11) {
                                    cursor = cursorRawQuery;
                                    e = e11;
                                    RKCloudLog.m121570w(TAG, "queryChatInfosByChatIds -- execute db error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    map2 = map;
                                    if (map2 != null) {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            cursor = cursorRawQuery;
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        cursor = cursorRawQuery;
                        e = e12;
                        map = null;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e13) {
                e = e13;
                map = null;
            }
            return map2 != null ? new HashMap() : map2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RKCloudChatBaseMessage queryChatMsgBySl(long j11) {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursor2 = null;
        rKCloudChatBaseMessageBuildMsgObj = null;
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = null;
        if (this.mDb == null || j11 <= 0) {
            return null;
        }
        String str = String.format("%s=?", ChatTableMsgs.SYN_SL);
        String[] strArr = {String.valueOf(j11)};
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableMsgs.TABLE_NAME, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, null, str, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(getMsgColumnIndexs(cursorQuery), cursorQuery);
                    }
                } catch (Exception e11) {
                    cursor = cursorQuery;
                    exc = e11;
                    try {
                        RKCloudLog.m121570w(TAG, "queryChatMsg -- execute db error, info=" + exc.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    cursor2 = cursorQuery;
                    th2 = th4;
                    if (cursor2 != null) {
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return rKCloudChatBaseMessageBuildMsgObj;
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    public List<RKCloudChatBaseMessage> queryChatMsgs(String str, long j11, int i11) {
        String str2;
        String[] strArr;
        String strValueOf;
        RKCloudChatBaseMessage rKCloudChatBaseMessage;
        boolean z11 = false;
        if (j11 <= 0) {
            rKCloudChatBaseMessage = null;
            str2 = "chat_id=? AND _delete=?";
            strArr = new String[]{str, "0"};
            strValueOf = String.valueOf(i11);
        } else {
            RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = queryChatMsg(j11);
            if (rKCloudChatBaseMessageQueryChatMsg == null) {
                return new ArrayList();
            }
            str2 = "chat_id=? AND msg_time<=? AND _delete=?";
            strArr = new String[]{str, String.valueOf(rKCloudChatBaseMessageQueryChatMsg.getMsgTime()), "0"};
            strValueOf = String.valueOf(i11 + 1);
            rKCloudChatBaseMessage = rKCloudChatBaseMessageQueryChatMsg;
        }
        String str3 = TAG;
        RKCloudLog.m121568i(str3, "queryChatMsgs where = " + str2 + ",  args = " + Arrays.toString(strArr));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("queryChatMsgs order by = ");
        sb2.append(ChatTableMsgs.DEFAULT_ORDER_BY);
        RKCloudLog.m121568i(str3, sb2.toString());
        SQLiteDatabase sQLiteDatabase = this.mDb;
        String str4 = str2;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableMsgs.TABLE_NAME, null, str4, strArr, null, null, ChatTableMsgs.DEFAULT_ORDER_BY, strValueOf) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, null, str4, strArr, null, null, ChatTableMsgs.DEFAULT_ORDER_BY, strValueOf);
        ArrayList arrayList = new ArrayList();
        if (cursorQuery.moveToFirst()) {
            Map<String, Integer> msgColumnIndexs = getMsgColumnIndexs(cursorQuery);
            do {
                arrayList.add(buildMsgObj(msgColumnIndexs, cursorQuery));
            } while (cursorQuery.moveToNext());
        }
        cursorQuery.close();
        if (arrayList.size() > 0 && j11 > 0) {
            if (((RKCloudChatBaseMessage) arrayList.get(0)).mId == j11) {
                arrayList.remove(0);
                return arrayList;
            }
            arrayList.clear();
            String[] strArr2 = {str, String.valueOf(rKCloudChatBaseMessage.getMsgTime()), "0"};
            SQLiteDatabase sQLiteDatabase2 = this.mDb;
            Cursor cursorQuery2 = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.query(ChatTableMsgs.TABLE_NAME, null, "chat_id=? AND msg_time=? AND _delete=?", strArr2, null, null, ChatTableMsgs.DEFAULT_ORDER_BY) : NBSSQLiteInstrumentation.query(sQLiteDatabase2, ChatTableMsgs.TABLE_NAME, null, "chat_id=? AND msg_time=? AND _delete=?", strArr2, null, null, ChatTableMsgs.DEFAULT_ORDER_BY);
            ArrayList arrayList2 = new ArrayList();
            if (cursorQuery2.moveToFirst()) {
                Map<String, Integer> msgColumnIndexs2 = getMsgColumnIndexs(cursorQuery2);
                do {
                    arrayList2.add(buildMsgObj(msgColumnIndexs2, cursorQuery2));
                } while (cursorQuery2.moveToNext());
            }
            cursorQuery2.close();
            if (arrayList2.size() <= 0) {
                return queryChatMsgs(str, j11, i11);
            }
            int i12 = 0;
            while (true) {
                if (i12 >= arrayList2.size()) {
                    i12 = -1;
                    break;
                }
                if (((RKCloudChatBaseMessage) arrayList2.get(i12)).mId == j11) {
                    break;
                }
                i12++;
            }
            if (i12 < 0) {
                return queryChatMsgs(str, j11, i11);
            }
            int i13 = i12 + 1;
            if (arrayList2.size() - i13 < i11) {
                int iAbs = Math.abs(((arrayList2.size() - i12) - 1) - i11);
                String[] strArr3 = {str, String.valueOf(rKCloudChatBaseMessage.getMsgTime()), "0"};
                String strValueOf2 = String.valueOf(arrayList2.size() + iAbs);
                SQLiteDatabase sQLiteDatabase3 = this.mDb;
                Cursor cursorQuery3 = !C0264s.m968a(sQLiteDatabase3) ? sQLiteDatabase3.query(ChatTableMsgs.TABLE_NAME, null, "chat_id=? AND msg_time<=? AND _delete=?", strArr3, null, null, ChatTableMsgs.DEFAULT_ORDER_BY, strValueOf2) : NBSSQLiteInstrumentation.query(sQLiteDatabase3, ChatTableMsgs.TABLE_NAME, null, "chat_id=? AND msg_time<=? AND _delete=?", strArr3, null, null, ChatTableMsgs.DEFAULT_ORDER_BY, strValueOf2);
                arrayList.clear();
                if (cursorQuery3.moveToFirst()) {
                    Map<String, Integer> msgColumnIndexs3 = getMsgColumnIndexs(cursorQuery3);
                    do {
                        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs3, cursorQuery3);
                        if (rKCloudChatBaseMessageBuildMsgObj.mId == j11) {
                            z11 = true;
                        } else if (z11) {
                            arrayList.add(rKCloudChatBaseMessageBuildMsgObj);
                        }
                    } while (cursorQuery3.moveToNext());
                }
                cursorQuery3.close();
                return arrayList;
            }
            arrayList.clear();
            for (int i14 = i13; i14 < i13 + i11; i14++) {
                arrayList.add((RKCloudChatBaseMessage) arrayList2.get(i14));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<String> queryChatUsers(String str) {
        ArrayList arrayList;
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT DISTINCT ");
        stringBuffer.append(ChatTableChatUsers.USER_ACCOUNT);
        stringBuffer.append(" FROM ");
        stringBuffer.append(ChatTableChatUsers.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableChatUsers.USER_ACCOUNT);
        stringBuffer.append(";");
        String string = stringBuffer.toString();
        String[] strArr = {str};
        Cursor cursor = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorRawQuery.getCount());
                                try {
                                    cursorRawQuery.moveToFirst();
                                    while (!cursorRawQuery.isAfterLast()) {
                                        arrayList.add(cursorRawQuery.getString(0));
                                        cursorRawQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    cursor = cursorRawQuery;
                                    e = e11;
                                    RKCloudLog.m121570w(TAG, "queryChatUsers -- execute db error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            cursor2 = cursorRawQuery;
                            th = th2;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        cursor = cursorRawQuery;
                        e = e12;
                        arrayList = null;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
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

    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseMessage> queryHistoryMsgsInChat(String str, long j11, int i11) {
        ArrayList arrayList;
        if (this.mDb == null || TextUtils.isEmpty(str) || j11 <= 0 || i11 <= 0) {
            return new ArrayList();
        }
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = queryChatMsg(j11);
        if (rKCloudChatBaseMessageQueryChatMsg == null) {
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=? AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append("=0 ");
        stringBuffer.append(" AND ");
        stringBuffer.append(ChatTableMsgs.MSG_TIME);
        stringBuffer.append("<?");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_ORDER_BY);
        stringBuffer.append(" LIMIT ?;");
        String[] strArr = {str, String.valueOf(rKCloudChatBaseMessageQueryChatMsg.getMsgTime()), String.valueOf(i11)};
        Cursor cursor = null;
        Map<String, Integer> msgColumnIndexs = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorRawQuery.getCount());
                                try {
                                    cursorRawQuery.moveToFirst();
                                    boolean z11 = false;
                                    while (!cursorRawQuery.isAfterLast()) {
                                        if (!z11) {
                                            msgColumnIndexs = getMsgColumnIndexs(cursorRawQuery);
                                            z11 = true;
                                        }
                                        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs, cursorRawQuery);
                                        if (rKCloudChatBaseMessageBuildMsgObj != null) {
                                            arrayList.add(rKCloudChatBaseMessageBuildMsgObj);
                                        }
                                        cursorRawQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    cursor = cursorRawQuery;
                                    e = e11;
                                    RKCloudLog.m121570w(TAG, "queryHistoryMsgsInChat -- execute db error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                        sortMsgDatas(arrayList2);
                                    }
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            cursor = cursorRawQuery;
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        cursor = cursorRawQuery;
                        e = e12;
                        arrayList = null;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e13) {
            e = e13;
            arrayList = null;
        }
        if (arrayList2 != null && arrayList2.size() > 0) {
            sortMsgDatas(arrayList2);
        }
        return arrayList2 != null ? new ArrayList() : arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RKCloudChatBaseMessage queryLastMsgInfoInGroup(String str) {
        Cursor cursor;
        Cursor cursor2 = null;
        rKCloudChatBaseMessageBuildMsgObj = null;
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = null;
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?");
        stringBuffer.append(" AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append("=0 ");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_ORDER_BY);
        stringBuffer.append(" LIMIT 1;");
        String[] strArr = {str};
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String string = stringBuffer.toString();
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        cursorRawQuery.moveToFirst();
                        rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(getMsgColumnIndexs(cursorRawQuery), cursorRawQuery);
                    }
                } catch (Exception e11) {
                    cursor = cursorRawQuery;
                    e = e11;
                    try {
                        RKCloudLog.m121570w(TAG, "queryLastMsgInfoInChat -- execute db error, info=" + e.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    cursor2 = cursorRawQuery;
                    th = th3;
                    if (cursor2 != null) {
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return rKCloudChatBaseMessageBuildMsgObj;
        } catch (Exception e12) {
            e = e12;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseMessage> queryLocalChatMsgs(String str, String str2, long j11) throws Throwable {
        Cursor cursorRawQuery;
        if (this.mDb == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || 0 == j11) {
            return new ArrayList();
        }
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = queryChatMsg(str2);
        if (rKCloudChatBaseMessageQueryChatMsg == null) {
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append(ChatTableMsgs.MSG_TIME);
        stringBuffer.append(" <= ");
        stringBuffer.append(rKCloudChatBaseMessageQueryChatMsg.getMsgTime());
        stringBuffer.append(" AND ");
        stringBuffer.append("chat_id");
        stringBuffer.append(" = '");
        stringBuffer.append(str);
        stringBuffer.append("' AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append(" = 0");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_ORDER_BY);
        stringBuffer.append(" ");
        stringBuffer.append(" LIMIT ");
        long j12 = j11 / 2;
        stringBuffer.append(j12 + 1);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("SELECT * FROM ");
        stringBuffer2.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer2.append(" WHERE ");
        stringBuffer2.append(ChatTableMsgs.MSG_TIME);
        stringBuffer2.append(" > ");
        stringBuffer2.append(rKCloudChatBaseMessageQueryChatMsg.getMsgTime());
        stringBuffer2.append(" AND ");
        stringBuffer2.append("chat_id");
        stringBuffer2.append(" = '");
        stringBuffer2.append(str);
        stringBuffer2.append("' AND ");
        stringBuffer2.append(ChatTableMsgs.DELETE);
        stringBuffer2.append(" = 0");
        stringBuffer2.append(" ORDER BY ");
        stringBuffer2.append(ChatTableMsgs.DEFAULT_REVERSE_ORDER_BY);
        stringBuffer2.append(" ");
        stringBuffer2.append("LIMIT ");
        stringBuffer2.append(j11 - j12);
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        Map<String, Integer> msgColumnIndexs = null;
        cursor = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String string = stringBuffer.toString();
            Cursor cursorRawQuery2 = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, null);
            boolean z11 = false;
            if (cursorRawQuery2 != null) {
                try {
                    if (cursorRawQuery2.getCount() > 0) {
                        cursorRawQuery2.moveToFirst();
                        Map<String, Integer> msgColumnIndexs2 = null;
                        boolean z12 = false;
                        while (!cursorRawQuery2.isAfterLast()) {
                            if (!z12) {
                                msgColumnIndexs2 = getMsgColumnIndexs(cursorRawQuery2);
                                z12 = true;
                            }
                            RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs2, cursorRawQuery2);
                            if (rKCloudChatBaseMessageBuildMsgObj != null) {
                                arrayList.add(0, rKCloudChatBaseMessageBuildMsgObj);
                            }
                            cursorRawQuery2.moveToNext();
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    cursorRawQuery = null;
                    cursor = cursorRawQuery2;
                    try {
                        RKCloudLog.m121570w(TAG, "queryLocalChatMsgs -- execute db error, info=" + e.getMessage());
                        if (cursor != null) {
                        }
                        if (cursorRawQuery != null) {
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursorRawQuery = null;
                    cursor = cursorRawQuery2;
                    if (cursor != null) {
                    }
                    if (cursorRawQuery != null) {
                    }
                    throw th;
                }
            }
            SQLiteDatabase sQLiteDatabase2 = this.mDb;
            String string2 = stringBuffer2.toString();
            cursorRawQuery = !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.rawQuery(string2, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, string2, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        cursorRawQuery.moveToFirst();
                        while (!cursorRawQuery.isAfterLast()) {
                            if (!z11) {
                                msgColumnIndexs = getMsgColumnIndexs(cursorRawQuery);
                                z11 = true;
                            }
                            RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj2 = buildMsgObj(msgColumnIndexs, cursorRawQuery);
                            if (rKCloudChatBaseMessageBuildMsgObj2 != null) {
                                arrayList.add(rKCloudChatBaseMessageBuildMsgObj2);
                            }
                            cursorRawQuery.moveToNext();
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    cursor = cursorRawQuery2;
                    RKCloudLog.m121570w(TAG, "queryLocalChatMsgs -- execute db error, info=" + e.getMessage());
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return arrayList;
                } catch (Throwable th4) {
                    th = th4;
                    cursor = cursorRawQuery2;
                    if (cursor != null) {
                    }
                    if (cursorRawQuery != null) {
                    }
                    throw th;
                }
            }
            if (cursorRawQuery2 != null) {
                cursorRawQuery2.close();
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
                return arrayList;
            }
        } catch (Exception e13) {
            e = e13;
            cursorRawQuery = null;
        } catch (Throwable th5) {
            th = th5;
            cursorRawQuery = null;
        }
        return arrayList;
    }

    public List<HashMap<RKCloudChatBaseChat, List<RKCloudChatBaseMessage>>> queryMessageKeyWord(String str) throws Throwable {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("content");
        stringBuffer.append(" like ");
        stringBuffer.append("'%");
        stringBuffer.append(str);
        stringBuffer.append("%' AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append("=0");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_ORDER_BY);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Cursor cursor = null;
        Map<String, Integer> msgColumnIndexs = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0) {
                            cursorRawQuery.moveToFirst();
                            boolean z11 = false;
                            HashMap map2 = map;
                            while (!cursorRawQuery.isAfterLast()) {
                                if (!z11) {
                                    msgColumnIndexs = getMsgColumnIndexs(cursorRawQuery);
                                    z11 = true;
                                }
                                RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs, cursorRawQuery);
                                if (rKCloudChatBaseMessageBuildMsgObj != null) {
                                    RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = queryChatBaseInfo(rKCloudChatBaseMessageBuildMsgObj.getChatId());
                                    if (map2.size() != 0) {
                                        boolean z12 = false;
                                        for (RKCloudChatBaseChat rKCloudChatBaseChat : map2.keySet()) {
                                            if (rKCloudChatBaseChat.getChatId().equals(rKCloudChatBaseChatQueryChatBaseInfo.getChatId())) {
                                                ((List) map2.get(rKCloudChatBaseChat)).add(rKCloudChatBaseMessageBuildMsgObj);
                                                z12 = true;
                                            }
                                        }
                                        if (!z12) {
                                            if (map2.size() != 0) {
                                                arrayList.add(map2);
                                            }
                                            map2 = new HashMap();
                                            map2.put(rKCloudChatBaseChatQueryChatBaseInfo, new ArrayList());
                                            ((List) map2.get(rKCloudChatBaseChatQueryChatBaseInfo)).add(rKCloudChatBaseMessageBuildMsgObj);
                                        }
                                    } else {
                                        if (map2.size() != 0) {
                                            arrayList.add(map2);
                                        }
                                        map2 = new HashMap();
                                        map2.put(rKCloudChatBaseChatQueryChatBaseInfo, new ArrayList());
                                        ((List) map2.get(rKCloudChatBaseChatQueryChatBaseInfo)).add(rKCloudChatBaseMessageBuildMsgObj);
                                    }
                                }
                                cursorRawQuery.moveToNext();
                                map2 = map2;
                            }
                            if (map2.size() != 0) {
                                arrayList.add(map2);
                            }
                        }
                    } catch (Exception e11) {
                        cursor = cursorRawQuery;
                        e = e11;
                        RKCloudLog.m121570w(TAG, "queryMessageKeyWord -- execute db error, info=" + e.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursorRawQuery;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    return arrayList;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e = e12;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseMessage> queryNewChatMsgs(String str, long j11, int i11) throws Throwable {
        ArrayList arrayList;
        if (this.mDb == null || TextUtils.isEmpty(str) || j11 <= 0 || i11 <= 0) {
            return new ArrayList();
        }
        RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = queryChatMsg(j11);
        if (rKCloudChatBaseMessageQueryChatMsg == null) {
            RKCloudLog.m121570w(TAG, "queryNewChatMsgs  id = " + j11 + " not find message.");
            return new ArrayList();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(ChatTableMsgs.TABLE_NAME);
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?");
        stringBuffer.append(" AND ");
        stringBuffer.append(ChatTableMsgs.DELETE);
        stringBuffer.append("=0 ");
        stringBuffer.append(" AND ");
        stringBuffer.append("msg_time> ? ");
        stringBuffer.append(" ORDER BY ");
        stringBuffer.append(ChatTableMsgs.DEFAULT_REVERSE_ORDER_BY);
        stringBuffer.append(" LIMIT ?;");
        String[] strArr = {str, String.valueOf(rKCloudChatBaseMessageQueryChatMsg.getMsgTime()), String.valueOf(i11)};
        Cursor cursor = null;
        Map<String, Integer> msgColumnIndexs = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                String string = stringBuffer.toString();
                Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                arrayList = new ArrayList(cursorRawQuery.getCount());
                                try {
                                    cursorRawQuery.moveToFirst();
                                    boolean z11 = false;
                                    while (!cursorRawQuery.isAfterLast()) {
                                        if (!z11) {
                                            msgColumnIndexs = getMsgColumnIndexs(cursorRawQuery);
                                            z11 = true;
                                        }
                                        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs, cursorRawQuery);
                                        if (rKCloudChatBaseMessageBuildMsgObj != null) {
                                            arrayList.add(rKCloudChatBaseMessageBuildMsgObj);
                                        }
                                        cursorRawQuery.moveToNext();
                                    }
                                    arrayList2 = arrayList;
                                } catch (Exception e11) {
                                    cursor = cursorRawQuery;
                                    e = e11;
                                    RKCloudLog.m121570w(TAG, "queryHistoryMsgsInChat -- execute db error, info=" + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                        sortMsgDatas(arrayList2);
                                    }
                                    if (arrayList2 != null) {
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            cursor = cursorRawQuery;
                            e = e12;
                            arrayList = null;
                        }
                    } catch (Throwable th2) {
                        cursor = cursorRawQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception e13) {
                e = e13;
                arrayList = null;
            }
            if (arrayList2 != null && arrayList2.size() > 0) {
                sortMsgDatas(arrayList2);
            }
            return arrayList2 != null ? new ArrayList() : arrayList2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public int resetChatSl() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", (Integer) 0);
        SQLiteDatabase sQLiteDatabase = this.mDb;
        String[] strArr = {ChatTableChatsProperty.KEY_CHAT_SL};
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(ChatTableChatsProperty.TABLE_NAME, contentValues, "key=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, ChatTableChatsProperty.TABLE_NAME, contentValues, "key=?", strArr);
    }

    public long saveDraftContent(String str, String str2) {
        long jDelete;
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String str3 = String.format("%s=?", "chat_id");
            String[] strArr = {str};
            jDelete = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(ChatTableDrafts.TABLE_NAME, str3, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, ChatTableDrafts.TABLE_NAME, str3, strArr);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "saveDraftContent -- execute db error, info=" + e11.getMessage());
            jDelete = 0;
        }
        if (TextUtils.isEmpty(str2)) {
            return jDelete;
        }
        RKCloudChatBaseChat rKCloudChatBaseChatQueryChatBaseInfo = queryChatBaseInfo(str);
        if (rKCloudChatBaseChatQueryChatBaseInfo == null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("chat_id", str);
            contentValues.put(ChatTableChats.CREATER, RKCloud.getUserName());
            contentValues.put("type", SingleChat.CHAT_TYPE);
            contentValues.put("created_time", Long.valueOf(System.currentTimeMillis()));
            contentValues.put(ChatTableChats.TOTAL_USERS_COUNT, (Integer) 2);
            contentValues.put(ChatTableChats.LAST_MSG_CREATEDTIME, Long.valueOf(System.currentTimeMillis()));
            SQLiteDatabase sQLiteDatabase2 = this.mDb;
            if (C0264s.m968a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.insert(sQLiteDatabase2, ChatTableChats.TABLE_NAME, null, contentValues);
            } else {
                sQLiteDatabase2.insert(ChatTableChats.TABLE_NAME, null, contentValues);
            }
        } else if (rKCloudChatBaseChatQueryChatBaseInfo.mLastMsgCreatedTime <= 0) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(ChatTableChats.LAST_MSG_CREATEDTIME, Long.valueOf(System.currentTimeMillis()));
            SQLiteDatabase sQLiteDatabase3 = this.mDb;
            String str4 = String.format("%s=?", "chat_id");
            String[] strArr2 = {str};
            if (C0264s.m968a(sQLiteDatabase3)) {
                NBSSQLiteInstrumentation.update(sQLiteDatabase3, ChatTableChats.TABLE_NAME, contentValues2, str4, strArr2);
            } else {
                sQLiteDatabase3.update(ChatTableChats.TABLE_NAME, contentValues2, str4, strArr2);
            }
        }
        ContentValues contentValues3 = new ContentValues();
        contentValues3.put("chat_id", str);
        contentValues3.put("content", str2);
        contentValues3.put("created_time", Long.valueOf(System.currentTimeMillis()));
        try {
            SQLiteDatabase sQLiteDatabase4 = this.mDb;
            return !C0264s.m968a(sQLiteDatabase4) ? sQLiteDatabase4.insert(ChatTableDrafts.TABLE_NAME, null, contentValues3) : NBSSQLiteInstrumentation.insert(sQLiteDatabase4, ChatTableDrafts.TABLE_NAME, null, contentValues3);
        } catch (Exception e12) {
            RKCloudLog.m121570w(TAG, "saveDraftContent -- execute db error, info=" + e12.getMessage());
            return -1L;
        }
    }

    public long updateChatLastMsgInfo(String str) {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        String[] strArr = {str, str, str};
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String str2 = "UPDATE " + ChatTableChats.TABLE_NAME + " SET " + ChatTableChats.LAST_MSG_ID + "=IFNULL((SELECT _id FROM " + ChatTableMsgs.TABLE_NAME + " WHERE chat_id=? ORDER BY " + ChatTableMsgs.DEFAULT_ORDER_BY + " LIMIT 0,1), 0), " + ChatTableChats.LAST_MSG_CREATEDTIME + "=IFNULL((SELECT created_time FROM " + ChatTableMsgs.TABLE_NAME + " WHERE chat_id=? ORDER BY " + ChatTableMsgs.DEFAULT_ORDER_BY + " LIMIT 0,1), 0) WHERE chat_id=?;";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2, strArr);
                return 1L;
            }
            sQLiteDatabase.execSQL(str2, strArr);
            return 1L;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateChatLastMsgInfo -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long updateChatSl(String str, long j11) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ChatTableChatsProperty.CHAT_ID, str);
        contentValues.put("key", ChatTableChatsProperty.KEY_CHAT_SL);
        contentValues.put("value", String.valueOf(j11));
        String[] strArr = {str, ChatTableChatsProperty.KEY_CHAT_SL};
        SQLiteDatabase sQLiteDatabase = this.mDb;
        long jUpdate = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(ChatTableChatsProperty.TABLE_NAME, contentValues, "chatid=? AND key = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, ChatTableChatsProperty.TABLE_NAME, contentValues, "chatid=? AND key = ?", strArr);
        if (jUpdate >= 1) {
            return jUpdate;
        }
        SQLiteDatabase sQLiteDatabase2 = this.mDb;
        return !C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.insert(ChatTableChatsProperty.TABLE_NAME, null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase2, ChatTableChatsProperty.TABLE_NAME, null, contentValues);
    }

    public long updateDownMsgContent(String str, boolean z11, RKCloudChatBaseMessage.MSG_STATUS msg_status, String str2) {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        if (msg_status == null && str2 == null) {
            return 0L;
        }
        String str3 = String.format("%s=?", ChatTableMsgs.MSG_SERIALNUM);
        String[] strArr = {str};
        ContentValues contentValues = new ContentValues();
        if (msg_status != null) {
            contentValues.put("status", msg_status.name());
        }
        if (!TextUtils.isEmpty(str2)) {
            if (z11) {
                contentValues.put(ChatTableMsgs.THUMB_PATH, str2);
            } else {
                contentValues.put("file_path", str2);
            }
        }
        try {
            return !C0264s.m968a(this.mDb) ? r5.update(ChatTableMsgs.TABLE_NAME, contentValues, str3, strArr) : NBSSQLiteInstrumentation.update(r5, ChatTableMsgs.TABLE_NAME, contentValues, str3, strArr);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateDownMsgContent -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long updateGroupCreater(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ChatTableChats.CREATER, str2);
        return updateChatInfo(str, contentValues);
    }

    public long updateGroupUserCount(String str, int i11) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ChatTableChats.TOTAL_USERS_COUNT, Integer.valueOf(i11));
        return updateChatInfo(str, contentValues);
    }

    public long updateMsgsReadedInChat(String str) {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("UPDATE ");
        stringBuffer.append(ChatTableChats.TABLE_NAME);
        stringBuffer.append(" SET ");
        stringBuffer.append(ChatTableChats.UNREAD_COUNT);
        stringBuffer.append("=0");
        stringBuffer.append(" WHERE ");
        stringBuffer.append("chat_id");
        stringBuffer.append("=?;");
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String string = stringBuffer.toString();
            String[] strArr = {str};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, string, strArr);
                return 1L;
            }
            sQLiteDatabase.execSQL(string, strArr);
            return 1L;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateMsgsReadedInChat -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long updateUnReadCountInChat(String str, int i11) throws SQLException {
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            String str2 = "UPDATE " + ChatTableChats.TABLE_NAME + " SET " + ChatTableChats.UNREAD_COUNT + "=" + i11 + " WHERE chat_id=?;";
            String[] strArr = {str};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2, strArr);
                return 1L;
            }
            sQLiteDatabase.execSQL(str2, strArr);
            return 1L;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateUnReadCountInChat -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public ChatDao(Context context) {
        this.mContext = context;
    }

    private RKCloudChatBaseChat buildChatObj(Map<String, Integer> map, Cursor cursor) {
        RKCloudChatBaseChat groupChat;
        String string = cursor.getString(map.get("type").intValue());
        if (SingleChat.CHAT_TYPE.equals(string)) {
            groupChat = new SingleChat();
        } else if (GroupChat.CHAT_TYPE.equals(string)) {
            groupChat = new GroupChat();
        } else {
            groupChat = null;
        }
        if (groupChat == null) {
            return groupChat;
        }
        groupChat.mChatId = cursor.getString(map.get("chat_id").intValue());
        groupChat.mCreater = cursor.getString(map.get(ChatTableChats.CREATER).intValue());
        groupChat.mChatName = cursor.getString(map.get("name").intValue());
        groupChat.mGroupDescription = cursor.getString(map.get("remark").intValue());
        groupChat.mCreatedTime = cursor.getLong(map.get("created_time").intValue());
        groupChat.mLastMsgId = cursor.getLong(map.get(ChatTableChats.LAST_MSG_ID).intValue());
        groupChat.mLastMsgCreatedTime = cursor.getLong(map.get(ChatTableChats.LAST_MSG_CREATEDTIME).intValue());
        groupChat.mRemindStatus = cursor.getInt(map.get(ChatTableChats.REMIND_STATUS).intValue());
        groupChat.mBgImgPath = cursor.getString(map.get(ChatTableChats.BGIMG_PATH).intValue());
        groupChat.mInviteAuth = cursor.getInt(map.get(ChatTableChats.INVITE_AUTHORITY).intValue());
        groupChat.mInfoLastSyncTime = cursor.getLong(map.get(ChatTableChats.INFO_LAST_SYNCTIME).intValue());
        groupChat.mUserLastSyncTime = cursor.getLong(map.get(ChatTableChats.USERS_LAST_SYNCTIME).intValue());
        groupChat.mTotalUsersCount = cursor.getInt(map.get(ChatTableChats.TOTAL_USERS_COUNT).intValue());
        groupChat.mUnReadMsgCnt = Integer.valueOf(cursor.getString(map.get(ChatTableChats.UNREAD_COUNT).intValue())).intValue();
        groupChat.mIsTop = cursor.getInt(map.get(ChatTableChats.IS_TOP).intValue());
        return groupChat;
    }

    private RKCloudChatBaseMessage buildMsgObj(Map<String, Integer> map, Cursor cursor) {
        RKCloudChatBaseMessage tipMessage;
        int iIntValue;
        String string = cursor.getString(map.get("type").intValue());
        if ("TEXT".equals(string)) {
            tipMessage = new TextMessage();
        } else if ("IMAGE".equals(string)) {
            tipMessage = new ImageMessage();
        } else if ("AUDIO".equals(string)) {
            tipMessage = new AudioMessage();
        } else if ("VIDEO".equals(string)) {
            tipMessage = new VideoMessage();
        } else if ("FILE".equals(string)) {
            tipMessage = new FileMessage();
        } else if ("CUSTOM".equals(string)) {
            tipMessage = new CustomMessage();
        } else if ("LOCAL_TEXT".equals(string)) {
            tipMessage = new LocalMessage();
        } else if ("TIP".equals(string)) {
            tipMessage = new TipMessage();
        } else {
            tipMessage = null;
        }
        if (tipMessage == null) {
            return null;
        }
        if (tipMessage != null) {
            tipMessage.mChatId = cursor.getString(map.get("chat_id").intValue());
            tipMessage.mMsgSerialNum = cursor.getString(map.get(ChatTableMsgs.MSG_SERIALNUM).intValue());
            String string2 = cursor.getString(map.get("direction").intValue());
            if (!TextUtils.isEmpty(string2)) {
                tipMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.valueOf(string2);
            }
            String string3 = cursor.getString(map.get("status").intValue());
            if (!TextUtils.isEmpty(string3)) {
                tipMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.valueOf(string3);
            }
            tipMessage.mSender = cursor.getString(map.get("sender").intValue());
            tipMessage.mId = cursor.getLong(map.get("_id").intValue());
            tipMessage.mMsgTime = cursor.getLong(map.get(ChatTableMsgs.MSG_TIME).intValue());
            tipMessage.mCreatedTime = cursor.getLong(map.get("created_time").intValue());
            tipMessage.mExtension = cursor.getString(map.get("extension").intValue());
            tipMessage.mContent = cursor.getString(map.get("content").intValue());
            tipMessage.mFileId = cursor.getLong(map.get("file_id").intValue());
            tipMessage.mFileName = cursor.getString(map.get(ChatTableMsgs.FILE_NAME).intValue());
            tipMessage.mFilePath = cursor.getString(map.get("file_path").intValue());
            tipMessage.mThumbPath = cursor.getString(map.get(ChatTableMsgs.THUMB_PATH).intValue());
            tipMessage.mFileSize = cursor.getLong(map.get("file_size").intValue());
            tipMessage.mDuration = cursor.getInt(map.get("duration").intValue());
            tipMessage.mMsgSummary = cursor.getString(map.get("excol_1").intValue());
            tipMessage.f113878sl = cursor.getLong(map.get(ChatTableMsgs.SYN_SL).intValue());
            tipMessage.mIsHistory = cursor.getInt(map.get(ChatTableMsgs.IS_HISTORY).intValue());
            if (tipMessage instanceof TextMessage) {
                ((TextMessage) tipMessage).setAtUser(cursor.getString(map.get(ChatTableMsgs.AT_USER).intValue()));
            }
            if ("IMAGE".equals(string)) {
                int iIntValue2 = 0;
                if (TextUtils.isEmpty(cursor.getString(map.get("excol_2").intValue()))) {
                    iIntValue = 0;
                } else {
                    iIntValue = Integer.valueOf(cursor.getString(map.get("excol_2").intValue())).intValue();
                }
                tipMessage.mImageWidth = iIntValue;
                if (!TextUtils.isEmpty(cursor.getString(map.get("excol_3").intValue()))) {
                    iIntValue2 = Integer.valueOf(cursor.getString(map.get("excol_3").intValue())).intValue();
                }
                tipMessage.mImageHeight = iIntValue2;
            }
        }
        return tipMessage;
    }

    public long updateChatInfo(String str, ContentValues contentValues) {
        if (this.mDb == null || TextUtils.isEmpty(str) || contentValues == null) {
            return 0L;
        }
        String str2 = String.format("%s=?", "chat_id");
        String[] strArr = {str};
        try {
            return !C0264s.m968a(this.mDb) ? r1.update(ChatTableChats.TABLE_NAME, contentValues, str2, strArr) : NBSSQLiteInstrumentation.update(r1, ChatTableChats.TABLE_NAME, contentValues, str2, strArr);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateChatInfo -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    public long updateChatMsg(String str, ContentValues contentValues) {
        if (this.mDb == null || TextUtils.isEmpty(str) || contentValues == null) {
            return 0L;
        }
        String str2 = String.format("%s=?", ChatTableMsgs.MSG_SERIALNUM);
        String[] strArr = {str};
        try {
            return !C0264s.m968a(this.mDb) ? r1.update(ChatTableMsgs.TABLE_NAME, contentValues, str2, strArr) : NBSSQLiteInstrumentation.update(r1, ChatTableMsgs.TABLE_NAME, contentValues, str2, strArr);
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "updateChatMsg -- execute db error, info=" + e11.getMessage());
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RKCloudChatBaseMessage queryChatMsg(String str) {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursor2 = null;
        rKCloudChatBaseMessageBuildMsgObj = null;
        RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = null;
        if (this.mDb == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = String.format("%s=?", ChatTableMsgs.MSG_SERIALNUM);
        String[] strArr = {str};
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(ChatTableMsgs.TABLE_NAME, null, str2, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, ChatTableMsgs.TABLE_NAME, null, str2, strArr, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(getMsgColumnIndexs(cursorQuery), cursorQuery);
                    }
                } catch (Exception e11) {
                    cursor = cursorQuery;
                    exc = e11;
                    try {
                        RKCloudLog.m121570w(TAG, "queryChatMsg -- execute db error, info=" + exc.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 == null) {
                            cursor2.close();
                            throw th2;
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursor2 = cursorQuery;
                    th2 = th;
                    if (cursor2 == null) {
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return rKCloudChatBaseMessageBuildMsgObj;
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<RKCloudChatBaseMessage> queryMsgsInChat(String str, long j11) {
        ArrayList arrayList;
        if (this.mDb != null && !TextUtils.isEmpty(str) && j11 > 0) {
            RKCloudChatBaseMessage rKCloudChatBaseMessageQueryChatMsg = queryChatMsg(j11);
            if (rKCloudChatBaseMessageQueryChatMsg == null) {
                return new ArrayList();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("SELECT * FROM ");
            stringBuffer.append(ChatTableMsgs.TABLE_NAME);
            stringBuffer.append(" WHERE ");
            stringBuffer.append("chat_id");
            stringBuffer.append("=? AND ");
            stringBuffer.append(ChatTableMsgs.DELETE);
            stringBuffer.append("=0 ");
            stringBuffer.append(" AND ");
            stringBuffer.append(ChatTableMsgs.MSG_TIME);
            stringBuffer.append(">=? ");
            stringBuffer.append(" ORDER BY ");
            stringBuffer.append(ChatTableMsgs.DEFAULT_REVERSE_ORDER_BY);
            stringBuffer.append(";");
            String[] strArr = {str, String.valueOf(rKCloudChatBaseMessageQueryChatMsg.getMsgTime())};
            Cursor cursor = null;
            Map<String, Integer> msgColumnIndexs = null;
            arrayList = null;
            ArrayList arrayList2 = null;
            cursor = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.mDb;
                    String string = stringBuffer.toString();
                    Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                    if (cursorRawQuery != null) {
                        try {
                            try {
                                if (cursorRawQuery.getCount() > 0) {
                                    arrayList = new ArrayList(cursorRawQuery.getCount());
                                    try {
                                        cursorRawQuery.moveToFirst();
                                        boolean z11 = false;
                                        while (!cursorRawQuery.isAfterLast()) {
                                            if (!z11) {
                                                msgColumnIndexs = getMsgColumnIndexs(cursorRawQuery);
                                                z11 = true;
                                            }
                                            RKCloudChatBaseMessage rKCloudChatBaseMessageBuildMsgObj = buildMsgObj(msgColumnIndexs, cursorRawQuery);
                                            if (rKCloudChatBaseMessageBuildMsgObj != null) {
                                                arrayList.add(rKCloudChatBaseMessageBuildMsgObj);
                                            }
                                            cursorRawQuery.moveToNext();
                                        }
                                        arrayList2 = arrayList;
                                    } catch (Exception e11) {
                                        cursor = cursorRawQuery;
                                        e = e11;
                                        RKCloudLog.m121570w(TAG, "queryMsgsInChat -- execute db error, info=" + e.getMessage());
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        arrayList2 = arrayList;
                                        if (arrayList2 != null) {
                                        }
                                    }
                                }
                            } catch (Exception e12) {
                                cursor = cursorRawQuery;
                                e = e12;
                                arrayList = null;
                            }
                        } catch (Throwable th2) {
                            cursor = cursorRawQuery;
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (Exception e13) {
                    e = e13;
                    arrayList = null;
                }
                return arrayList2 != null ? new ArrayList() : arrayList2;
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            return new ArrayList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<String> queryResFiles(String str, List<String> list) {
        ArrayList arrayList;
        if (this.mDb != null && list != null && list.size() != 0) {
            ArrayList<String> arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            if (arrayList2.size() == 0) {
                return new ArrayList();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("SELECT ");
            stringBuffer.append(ChatTableMsgs.THUMB_PATH);
            stringBuffer.append(",");
            stringBuffer.append("file_path");
            stringBuffer.append(" FROM ");
            stringBuffer.append(ChatTableMsgs.TABLE_NAME);
            stringBuffer.append(" WHERE ");
            stringBuffer.append("chat_id");
            stringBuffer.append("=?");
            stringBuffer.append("AND ");
            stringBuffer.append(ChatTableMsgs.DELETE);
            stringBuffer.append("=0 ");
            stringBuffer.append(" AND (");
            stringBuffer.append(ChatTableMsgs.THUMB_PATH);
            stringBuffer.append("!=''");
            stringBuffer.append(" OR ");
            stringBuffer.append("file_path");
            stringBuffer.append("!='')");
            stringBuffer.append(" AND ");
            stringBuffer.append(ChatTableMsgs.MSG_SERIALNUM);
            stringBuffer.append(" IN(");
            String[] strArr = new String[arrayList2.size() + 1];
            strArr[0] = str;
            int i11 = 1;
            for (String str2 : arrayList2) {
                stringBuffer.append("?,");
                strArr[i11] = str2;
                i11++;
            }
            stringBuffer.deleteCharAt(stringBuffer.length() - 1).append(");");
            Cursor cursor = null;
            arrayList = null;
            ArrayList arrayList3 = null;
            cursor = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.mDb;
                    String string = stringBuffer.toString();
                    Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(string, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, string, strArr);
                    if (cursorRawQuery != null) {
                        try {
                            try {
                                if (cursorRawQuery.getCount() > 0) {
                                    arrayList = new ArrayList(cursorRawQuery.getCount() * 2);
                                    try {
                                        cursorRawQuery.moveToFirst();
                                        while (!cursorRawQuery.isAfterLast()) {
                                            String string2 = cursorRawQuery.getString(0);
                                            String string3 = cursorRawQuery.getString(1);
                                            if (!TextUtils.isEmpty(string2)) {
                                                arrayList.add(string2);
                                            }
                                            if (!TextUtils.isEmpty(string3)) {
                                                arrayList.add(string3);
                                            }
                                            cursorRawQuery.moveToNext();
                                        }
                                        arrayList3 = arrayList;
                                    } catch (Exception e11) {
                                        Cursor cursor2 = cursorRawQuery;
                                        e = e11;
                                        cursor = cursor2;
                                        RKCloudLog.m121570w(TAG, "queryResFiles -- execute db error, info=" + e.getMessage());
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        arrayList3 = arrayList;
                                        if (arrayList3 != null) {
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                Cursor cursor3 = cursorRawQuery;
                                th = th2;
                                cursor = cursor3;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (Exception e12) {
                            arrayList = null;
                            cursor = cursorRawQuery;
                            e = e12;
                        }
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (Exception e13) {
                    e = e13;
                    arrayList = null;
                }
                return arrayList3 != null ? new ArrayList() : arrayList3;
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            return new ArrayList();
        }
    }

    private ContentValues convertToCV(RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        ContentValues contentValues = new ContentValues();
        long j11 = rKCloudChatBaseMessage.mId;
        if (-1 != j11) {
            contentValues.put("_id", Long.valueOf(j11));
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mMsgSerialNum)) {
            contentValues.put(ChatTableMsgs.MSG_SERIALNUM, rKCloudChatBaseMessage.mMsgSerialNum);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mChatId)) {
            contentValues.put("chat_id", rKCloudChatBaseMessage.mChatId);
        }
        RKCloudChatBaseMessage.MSG_DIRECTION msg_direction = rKCloudChatBaseMessage.mDirection;
        if (msg_direction != null) {
            contentValues.put("direction", msg_direction.name());
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mSender)) {
            contentValues.put("sender", rKCloudChatBaseMessage.mSender);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.getType())) {
            contentValues.put("type", rKCloudChatBaseMessage.getType());
        }
        RKCloudChatBaseMessage.MSG_STATUS msg_status = rKCloudChatBaseMessage.mStatus;
        if (msg_status != null) {
            contentValues.put("status", msg_status.name());
        }
        long j12 = rKCloudChatBaseMessage.mMsgTime;
        if (-1 != j12) {
            contentValues.put(ChatTableMsgs.MSG_TIME, Long.valueOf(j12));
        }
        long j13 = rKCloudChatBaseMessage.mCreatedTime;
        if (-1 != j13) {
            contentValues.put("created_time", Long.valueOf(j13));
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mExtension)) {
            contentValues.put("extension", rKCloudChatBaseMessage.mExtension);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mContent)) {
            contentValues.put("content", rKCloudChatBaseMessage.mContent);
        }
        long j14 = rKCloudChatBaseMessage.mFileId;
        if (j14 > 0) {
            contentValues.put("file_id", Long.valueOf(j14));
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mFileName)) {
            contentValues.put(ChatTableMsgs.FILE_NAME, rKCloudChatBaseMessage.mFileName);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mFilePath)) {
            contentValues.put("file_path", rKCloudChatBaseMessage.mFilePath);
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.mThumbPath)) {
            contentValues.put(ChatTableMsgs.THUMB_PATH, rKCloudChatBaseMessage.mThumbPath);
        }
        long j15 = rKCloudChatBaseMessage.mFileSize;
        if (j15 > 0) {
            contentValues.put("file_size", Long.valueOf(j15));
        }
        int i11 = rKCloudChatBaseMessage.mDuration;
        if (i11 > 0) {
            contentValues.put("duration", Integer.valueOf(i11));
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.getmMsgSummary())) {
            contentValues.put("excol_1", rKCloudChatBaseMessage.getmMsgSummary());
        }
        if (!TextUtils.isEmpty(rKCloudChatBaseMessage.getCustomReceipt())) {
            contentValues.put(ChatTableMsgs.CUSTOM_RECEIPT, rKCloudChatBaseMessage.getCustomReceipt());
        }
        long j16 = rKCloudChatBaseMessage.f113878sl;
        if (j16 > 0) {
            contentValues.put(ChatTableMsgs.SYN_SL, Long.valueOf(j16));
        }
        if (rKCloudChatBaseMessage instanceof TextMessage) {
            TextMessage textMessage = (TextMessage) rKCloudChatBaseMessage;
            if (!TextUtils.isEmpty(textMessage.getAtUser())) {
                contentValues.put(ChatTableMsgs.AT_USER, textMessage.getAtUser());
            }
        }
        if (1 == rKCloudChatBaseMessage.mIsHistory) {
            contentValues.put(ChatTableMsgs.IS_HISTORY, (Integer) 1);
        }
        if (rKCloudChatBaseMessage.mImageWidth > 0) {
            contentValues.put("excol_2", rKCloudChatBaseMessage.mImageWidth + "");
        }
        if (rKCloudChatBaseMessage.mImageHeight > 0) {
            contentValues.put("excol_3", rKCloudChatBaseMessage.mImageHeight + "");
        }
        return contentValues;
    }
}
