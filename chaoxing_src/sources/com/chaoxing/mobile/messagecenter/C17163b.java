package com.chaoxing.mobile.messagecenter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.messagecenter.C17164c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.messagecenter.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17163b {

    /* renamed from: a */
    public C17165d f61322a;

    /* renamed from: g */
    public MessageCategory m66559g(int i11, String str) throws Throwable {
        Exception exc;
        MessageCategory messageCategory;
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor = null;
        MessageCategory messageCategory2 = null;
        cursor = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61322a.getReadableDatabase();
                String[] strArr = C17164c.b.f61339f;
                String[] strArr2 = {i11 + "", str};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_message_category", strArr, "id = ? AND unit_id = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_message_category", strArr, "id = ? AND unit_id = ? ", strArr2, null, null, null);
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                try {
                    if (cursorQuery.moveToNext()) {
                        messageCategory = new MessageCategory();
                        try {
                            messageCategory.setId(cursorQuery.getInt(cursorQuery.getColumnIndex("id")));
                            messageCategory.setName(cursorQuery.getString(cursorQuery.getColumnIndex("name")));
                            messageCategory.setNeedLogin(cursorQuery.getInt(cursorQuery.getColumnIndex(C17164c.b.f61337d)));
                            messageCategory.setUnitId(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.b.f61338e)));
                            messageCategory2 = messageCategory;
                        } catch (Exception e11) {
                            cursor = cursorQuery;
                            exc = e11;
                            exc.printStackTrace();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return messageCategory;
                        }
                    }
                    cursorQuery.close();
                    return messageCategory2;
                } catch (Exception e12) {
                    cursor = cursorQuery;
                    exc = e12;
                    messageCategory = null;
                }
            } catch (Throwable th4) {
                cursor = cursorQuery;
                th2 = th4;
                if (cursor == null) {
                    throw th2;
                }
                cursor.close();
                throw th2;
            }
        } catch (Exception e13) {
            exc = e13;
            messageCategory = null;
        }
    }

    /* renamed from: h */
    public MessageBody m66560h(String str) throws Throwable {
        Exception exc;
        MessageBody messageBody;
        Cursor cursor = null;
        MessageBody messageBody2 = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61322a.getReadableDatabase();
                String[] strArr = C17164c.a.f61333f;
                String[] strArr2 = {str + ""};
                Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_message_body", strArr, "msg_id = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_message_body", strArr, "msg_id = ? ", strArr2, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToNext()) {
                            messageBody = new MessageBody();
                            try {
                                messageBody.setCateId(cursorQuery.getInt(cursorQuery.getColumnIndex(C17164c.a.f61329b)));
                                messageBody.setMsgId(cursorQuery.getString(cursorQuery.getColumnIndex("msg_id")));
                                messageBody.setTypeId(cursorQuery.getInt(cursorQuery.getColumnIndex("type_id")));
                                messageBody.setBody(cursorQuery.getString(cursorQuery.getColumnIndex("body")));
                                messageBody2 = messageBody;
                            } catch (Exception e11) {
                                e = e11;
                                cursor = cursorQuery;
                                exc = e;
                                exc.printStackTrace();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return messageBody;
                            }
                        }
                        cursorQuery.close();
                        return messageBody2;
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
                } catch (Exception e12) {
                    e = e12;
                    messageBody = null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e13) {
            exc = e13;
            messageBody = null;
        }
    }

    /* renamed from: i */
    public MessageProfile m66561i(String str, String str2) throws Throwable {
        Exception exc;
        MessageProfile messageProfile;
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor = null;
        MessageProfile messageProfile2 = null;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61322a.getReadableDatabase();
                String[] strArr = C17164c.c.f61357r;
                String[] strArr2 = {str + "", str2};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_message_profile", strArr, "id = ? AND uid = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_message_profile", strArr, "id = ? AND uid = ? ", strArr2, null, null, null);
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                try {
                    if (cursorQuery.moveToNext()) {
                        messageProfile = new MessageProfile();
                        try {
                            messageProfile.setId(cursorQuery.getString(cursorQuery.getColumnIndex("id")));
                            messageProfile.setUid(cursorQuery.getString(cursorQuery.getColumnIndex("uid")));
                            messageProfile.setCataid(cursorQuery.getInt(cursorQuery.getColumnIndex("cata_id")));
                            messageProfile.setTypeid(cursorQuery.getInt(cursorQuery.getColumnIndex("type_id")));
                            messageProfile.setTypename(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.c.f61345f)));
                            messageProfile.setTitle(cursorQuery.getString(cursorQuery.getColumnIndex("title")));
                            messageProfile.setSender(cursorQuery.getString(cursorQuery.getColumnIndex("sender")));
                            messageProfile.setSendername(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.c.f61348i)));
                            messageProfile.setSendtime(cursorQuery.getLong(cursorQuery.getColumnIndex("send_time")));
                            messageProfile.setEndtime(cursorQuery.getLong(cursorQuery.getColumnIndex("end_time")));
                            messageProfile.setUpdatetime(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")));
                            messageProfile.setDescription(cursorQuery.getString(cursorQuery.getColumnIndex("description")));
                            messageProfile.setBody(cursorQuery.getString(cursorQuery.getColumnIndex("body")));
                            messageProfile.setLogoimg(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.c.f61354o)));
                            messageProfile.setInvaild(cursorQuery.getInt(cursorQuery.getColumnIndex(C17164c.c.f61355p)));
                            messageProfile.setUnread(cursorQuery.getInt(cursorQuery.getColumnIndex(C17164c.c.f61356q)));
                            messageProfile2 = messageProfile;
                        } catch (Exception e11) {
                            cursor = cursorQuery;
                            exc = e11;
                            exc.printStackTrace();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return messageProfile;
                        }
                    }
                    cursorQuery.close();
                    return messageProfile2;
                } catch (Exception e12) {
                    cursor = cursorQuery;
                    exc = e12;
                    messageProfile = null;
                }
            } catch (Throwable th4) {
                cursor2 = cursorQuery;
                th2 = th4;
                if (cursor2 == null) {
                    throw th2;
                }
                cursor2.close();
                throw th2;
            }
        } catch (Exception e13) {
            exc = e13;
            messageProfile = null;
        }
    }

    /* renamed from: a */
    public int m66553a(String unitId) {
        try {
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            String[] strArr = {unitId};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.delete("tb_message_category", "unit_id = ? ", strArr) : NBSSQLiteInstrumentation.delete(writableDatabase, "tb_message_category", "unit_id = ? ", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public int m66554b() {
        try {
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            return !C0264s.m968a(writableDatabase) ? writableDatabase.delete("tb_message_profile", null, null) : NBSSQLiteInstrumentation.delete(writableDatabase, "tb_message_profile", null, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public int m66555c(int categoryId) {
        try {
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            String[] strArr = {categoryId + ""};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.delete("tb_message_body", "cate_id = ? ", strArr) : NBSSQLiteInstrumentation.delete(writableDatabase, "tb_message_body", "cate_id = ? ", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public int m66556d(int categoryId) {
        try {
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            String[] strArr = {categoryId + ""};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.delete("tb_message_profile", "cata_id = ? ", strArr) : NBSSQLiteInstrumentation.delete(writableDatabase, "tb_message_profile", "cata_id = ? ", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public List<MessageCategory> m66557e(String unitId) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61322a.getReadableDatabase();
                String[] strArr = C17164c.b.f61339f;
                String[] strArr2 = {unitId};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_message_category", strArr, "unit_id = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_message_category", strArr, "unit_id = ? ", strArr2, null, null, null);
                while (cursorQuery.moveToNext()) {
                    MessageCategory messageCategory = new MessageCategory();
                    messageCategory.setId(cursorQuery.getInt(cursorQuery.getColumnIndex("id")));
                    messageCategory.setName(cursorQuery.getString(cursorQuery.getColumnIndex("name")));
                    messageCategory.setNeedLogin(cursorQuery.getInt(cursorQuery.getColumnIndex(C17164c.b.f61337d)));
                    messageCategory.setUnitId(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.b.f61338e)));
                    arrayList.add(messageCategory);
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
        } finally {
        }
    }

    /* renamed from: f */
    public List<MessageProfile> m66558f(int categoryId, String uid) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61322a.getReadableDatabase();
                String[] strArr = C17164c.c.f61357r;
                String[] strArr2 = {categoryId + "", uid};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_message_profile", strArr, "cata_id = ? AND uid = ? ", strArr2, null, null, "send_time DESC") : NBSSQLiteInstrumentation.query(readableDatabase, "tb_message_profile", strArr, "cata_id = ? AND uid = ? ", strArr2, null, null, "send_time DESC");
                while (cursorQuery.moveToNext()) {
                    MessageProfile messageProfile = new MessageProfile();
                    messageProfile.setId(cursorQuery.getString(cursorQuery.getColumnIndex("id")));
                    messageProfile.setUid(cursorQuery.getString(cursorQuery.getColumnIndex("uid")));
                    messageProfile.setCataid(cursorQuery.getInt(cursorQuery.getColumnIndex("cata_id")));
                    messageProfile.setTypeid(cursorQuery.getInt(cursorQuery.getColumnIndex("type_id")));
                    messageProfile.setTypename(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.c.f61345f)));
                    messageProfile.setTitle(cursorQuery.getString(cursorQuery.getColumnIndex("title")));
                    messageProfile.setSender(cursorQuery.getString(cursorQuery.getColumnIndex("sender")));
                    messageProfile.setSendername(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.c.f61348i)));
                    messageProfile.setSendtime(cursorQuery.getLong(cursorQuery.getColumnIndex("send_time")));
                    messageProfile.setEndtime(cursorQuery.getLong(cursorQuery.getColumnIndex("end_time")));
                    messageProfile.setUpdatetime(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")));
                    messageProfile.setDescription(cursorQuery.getString(cursorQuery.getColumnIndex("description")));
                    messageProfile.setBody(cursorQuery.getString(cursorQuery.getColumnIndex("body")));
                    messageProfile.setLogoimg(cursorQuery.getString(cursorQuery.getColumnIndex(C17164c.c.f61354o)));
                    messageProfile.setInvaild(cursorQuery.getInt(cursorQuery.getColumnIndex(C17164c.c.f61355p)));
                    messageProfile.setUnread(cursorQuery.getInt(cursorQuery.getColumnIndex(C17164c.c.f61356q)));
                    arrayList.add(messageProfile);
                }
                cursorQuery.close();
                return arrayList;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
        } finally {
        }
    }

    /* renamed from: j */
    public long m66562j() {
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f61322a.getReadableDatabase();
                cursorRawQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery("SELECT COUNT(id) c FROM tb_message_profile", null) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, "SELECT COUNT(id) c FROM tb_message_profile", null);
                long j11 = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("c")) : 0L;
                cursorRawQuery.close();
                return j11;
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return 0L;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: k */
    public long m66563k(MessageCategory category) {
        if (category == null) {
            return 0L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(category.getId()));
            contentValues.put("name", category.getName());
            contentValues.put(C17164c.b.f61337d, Integer.valueOf(category.getNeedLogin()));
            contentValues.put(C17164c.b.f61338e, category.getUnitId());
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            return !C0264s.m968a(writableDatabase) ? writableDatabase.insert("tb_message_category", "id", contentValues) : NBSSQLiteInstrumentation.insert(writableDatabase, "tb_message_category", "id", contentValues);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    public long m66564l(MessageBody messageBody) {
        if (messageBody == null) {
            return 0L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(C17164c.a.f61329b, Integer.valueOf(messageBody.getCateId()));
            contentValues.put("msg_id", messageBody.getMsgId());
            contentValues.put("type_id", Integer.valueOf(messageBody.getTypeId()));
            contentValues.put("body", messageBody.getBody());
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            return !C0264s.m968a(writableDatabase) ? writableDatabase.insert("tb_message_body", "msg_id", contentValues) : NBSSQLiteInstrumentation.insert(writableDatabase, "tb_message_body", "msg_id", contentValues);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    public long m66565m(MessageProfile messageProfile) {
        if (messageProfile == null) {
            return 0L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", messageProfile.getId());
            contentValues.put("uid", messageProfile.getUid());
            contentValues.put("cata_id", Integer.valueOf(messageProfile.getCataid()));
            contentValues.put("type_id", Integer.valueOf(messageProfile.getTypeid()));
            contentValues.put(C17164c.c.f61345f, messageProfile.getTypename());
            contentValues.put("title", messageProfile.getTitle());
            contentValues.put("sender", messageProfile.getSender());
            contentValues.put(C17164c.c.f61348i, messageProfile.getSendername());
            contentValues.put("send_time", Long.valueOf(messageProfile.getSendtime()));
            contentValues.put("end_time", Long.valueOf(messageProfile.getEndtime()));
            contentValues.put("update_time", Long.valueOf(messageProfile.getUpdatetime()));
            contentValues.put("description", messageProfile.getDescription());
            contentValues.put("body", messageProfile.getBody());
            contentValues.put(C17164c.c.f61354o, messageProfile.getLogoimg());
            contentValues.put(C17164c.c.f61355p, Integer.valueOf(messageProfile.getInvaild()));
            contentValues.put(C17164c.c.f61356q, Integer.valueOf(messageProfile.getUnread()));
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            return !C0264s.m968a(writableDatabase) ? writableDatabase.insert("tb_message_profile", "id", contentValues) : NBSSQLiteInstrumentation.insert(writableDatabase, "tb_message_profile", "id", contentValues);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: n */
    public int m66566n(MessageCategory category) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(category.getId()));
            contentValues.put("name", category.getName());
            contentValues.put(C17164c.b.f61337d, Integer.valueOf(category.getNeedLogin()));
            contentValues.put(C17164c.b.f61338e, category.getUnitId());
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            String[] strArr = {category.getId() + "", category.getUnitId()};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.update("tb_message_category", contentValues, "id = ? AND unit_id = ? ", strArr) : NBSSQLiteInstrumentation.update(writableDatabase, "tb_message_category", contentValues, "id = ? AND unit_id = ? ", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: o */
    public int m66567o(MessageProfile messageProfile) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", messageProfile.getId());
            contentValues.put("uid", messageProfile.getUid());
            contentValues.put("cata_id", Integer.valueOf(messageProfile.getCataid()));
            contentValues.put("type_id", Integer.valueOf(messageProfile.getTypeid()));
            contentValues.put(C17164c.c.f61345f, messageProfile.getTypename());
            contentValues.put("title", messageProfile.getTitle());
            contentValues.put("sender", messageProfile.getSender());
            contentValues.put(C17164c.c.f61348i, messageProfile.getSendername());
            contentValues.put("send_time", Long.valueOf(messageProfile.getSendtime()));
            contentValues.put("end_time", Long.valueOf(messageProfile.getEndtime()));
            contentValues.put("update_time", Long.valueOf(messageProfile.getUpdatetime()));
            contentValues.put("description", messageProfile.getDescription());
            contentValues.put("body", messageProfile.getBody());
            contentValues.put(C17164c.c.f61354o, messageProfile.getLogoimg());
            contentValues.put(C17164c.c.f61355p, Integer.valueOf(messageProfile.getInvaild()));
            contentValues.put(C17164c.c.f61356q, Integer.valueOf(messageProfile.getUnread()));
            SQLiteDatabase writableDatabase = this.f61322a.getWritableDatabase();
            String[] strArr = {messageProfile.getId() + ""};
            return !C0264s.m968a(writableDatabase) ? writableDatabase.update("tb_message_profile", contentValues, "id = ?", strArr) : NBSSQLiteInstrumentation.update(writableDatabase, "tb_message_profile", contentValues, "id = ?", strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C17163b(Context context) {
        this.f61322a = new C17165d(context);
    }
}
