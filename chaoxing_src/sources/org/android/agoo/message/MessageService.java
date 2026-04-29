package org.android.agoo.message;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteClosable;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.UTMini;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.MsgDO;
import org.json.JSONArray;
import org.json.JSONObject;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MessageService {
    public static final String MSG_ACCS_NOTIFY_CLICK = "8";
    public static final String MSG_ACCS_NOTIFY_DISMISS = "9";
    public static final String MSG_ACCS_READY_REPORT = "4";
    public static final String MSG_DB_COMPLETE = "100";
    public static final String MSG_DB_NOTIFY_CLICK = "2";
    public static final String MSG_DB_NOTIFY_DISMISS = "3";
    public static final String MSG_DB_NOTIFY_REACHED = "1";
    public static final String MSG_DB_READY_REPORT = "0";

    /* renamed from: a */
    private static Context f141260a;

    /* renamed from: c */
    private static LruCache<String, Integer> f141261c;

    /* renamed from: b */
    private volatile SQLiteOpenHelper f141262b = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: org.android.agoo.message.MessageService$a */
    public static class C38305a extends SQLiteOpenHelper {
        public C38305a(Context context) {
            super(context, "message_accs_db", (SQLiteDatabase.CursorFactory) null, 3);
        }

        /* renamed from: a */
        private String m158056a() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("create table accs_message");
            stringBuffer.append("(");
            stringBuffer.append("id text UNIQUE not null,");
            stringBuffer.append("state text,");
            stringBuffer.append("message text,");
            stringBuffer.append("create_time date");
            stringBuffer.append(");");
            return stringBuffer.toString();
        }

        /* renamed from: b */
        private String m158057b() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("create table message");
            stringBuffer.append("(");
            stringBuffer.append("id text UNIQUE not null,");
            stringBuffer.append("state integer,");
            stringBuffer.append("body_code integer,");
            stringBuffer.append("report long,");
            stringBuffer.append("target_time long,");
            stringBuffer.append("interval integer,");
            stringBuffer.append("type text,");
            stringBuffer.append("message text,");
            stringBuffer.append("notify integer,");
            stringBuffer.append("create_time date");
            stringBuffer.append(");");
            return stringBuffer.toString();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                try {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, m158057b());
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE INDEX id_index ON message(id)");
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE INDEX body_code_index ON message(body_code)");
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, m158056a());
                } catch (Throwable th2) {
                    ALog.m122466e("MessageService", "messagedbhelper create", th2, new Object[0]);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
            if (sQLiteDatabase != null) {
                try {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "delete from message where create_time< date('now','-7 day') and state=1");
                } catch (Throwable th2) {
                    try {
                        ALog.m122466e("MessageService", "messagedbhelper create", th2, new Object[0]);
                        try {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS accs_message");
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, m158056a());
                            return;
                        } catch (Throwable th3) {
                            ALog.m122466e("MessageService", "MessageService onUpgrade is error", th3, new Object[0]);
                            return;
                        }
                    } catch (Throwable th4) {
                        try {
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS accs_message");
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, m158056a());
                        } catch (Throwable th5) {
                            ALog.m122466e("MessageService", "MessageService onUpgrade is error", th5, new Object[0]);
                        }
                        throw th4;
                    }
                }
            }
            try {
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS accs_message");
                } else {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                }
                String strM158056a = m158056a();
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, strM158056a);
                } else {
                    sQLiteDatabase.execSQL(strM158056a);
                }
            } catch (Throwable th6) {
                ALog.m122466e("MessageService", "MessageService onUpgrade is error", th6, new Object[0]);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (!C30255j.m122533a(super.getWritableDatabase().getPath(), 102400)) {
                return null;
            }
            return super.getWritableDatabase();
        }
    }

    /* renamed from: a */
    public void m158049a(Context context) {
        f141261c = new LruCache<>(100);
        f141260a = context;
        this.f141262b = new C38305a(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0171 A[Catch: all -> 0x018a, TRY_LEAVE, TryCatch #6 {all -> 0x018a, blocks: (B:67:0x0169, B:69:0x0171), top: B:107:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0197 A[Catch: all -> 0x0193, TRY_LEAVE, TryCatch #1 {all -> 0x0193, blocks: (B:74:0x018f, B:78:0x0197), top: B:97:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList<MsgDO> m158055b() {
        Cursor cursor;
        ArrayList<MsgDO> arrayList;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase readableDatabase;
        Cursor cursor2;
        try {
            readableDatabase = this.f141262b.getReadableDatabase();
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
            arrayList = null;
            sQLiteDatabase = null;
        }
        if (readableDatabase == null) {
            if (readableDatabase != null) {
                try {
                    readableDatabase.close();
                    return null;
                } catch (Throwable th3) {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.m122467e("MessageService", "getUnReportMsg close cursor or db, e: " + th3, new Object[0]);
                    }
                }
            }
            return null;
        }
        try {
            arrayList = new ArrayList<>();
            try {
                Cursor cursorQuery = NBSSQLiteInstrumentation.query(readableDatabase, "accs_message", null, "state = ? or state = ? or state = ?", new String[]{"0", "2", "3"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        int columnIndex = cursorQuery.getColumnIndex("id");
                        int columnIndex2 = cursorQuery.getColumnIndex("state");
                        int columnIndex3 = cursorQuery.getColumnIndex("message");
                        int columnIndex4 = cursorQuery.getColumnIndex("create_time");
                        while (cursorQuery.moveToNext() && !TextUtils.isEmpty(cursorQuery.getString(columnIndex3))) {
                            String string = cursorQuery.getString(columnIndex2);
                            String string2 = cursorQuery.getString(columnIndex3);
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                StringBuilder sb2 = new StringBuilder();
                                sQLiteDatabase = readableDatabase;
                                try {
                                    sb2.append("state: ");
                                    sb2.append(string);
                                    sb2.append(" ,cursor.message:");
                                    sb2.append(string2);
                                    sb2.append(" ,cursor.id:");
                                    sb2.append(cursorQuery.getString(columnIndex));
                                    sb2.append(" ,cursor.time:");
                                    sb2.append(cursorQuery.getString(columnIndex4));
                                    cursor2 = cursorQuery;
                                    try {
                                        ALog.m122468i("MessageService", sb2.toString(), new Object[0]);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor = cursor2;
                                        try {
                                            if (ALog.isPrintLog(ALog.Level.E)) {
                                                ALog.m122467e("MessageService", "getUnReportMsg, e: " + th, new Object[0]);
                                            }
                                            if (cursor != null) {
                                                try {
                                                    cursor.close();
                                                } catch (Throwable th5) {
                                                    if (ALog.isPrintLog(ALog.Level.E)) {
                                                        ALog.m122467e("MessageService", "getUnReportMsg close cursor or db, e: " + th5, new Object[0]);
                                                    }
                                                }
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            return arrayList;
                                        } finally {
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    cursor2 = cursorQuery;
                                    cursor = cursor2;
                                    if (ALog.isPrintLog(ALog.Level.E)) {
                                    }
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    return arrayList;
                                }
                            } else {
                                sQLiteDatabase = readableDatabase;
                                cursor2 = cursorQuery;
                            }
                            String str = TextUtils.equals("0", string) ? "4" : TextUtils.equals("2", string) ? "8" : TextUtils.equals("3", string) ? "9" : null;
                            new MsgDO();
                            if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(str)) {
                                MsgDO msgDOM158047b = m158047b(string2, str);
                                msgDOM158047b.messageSource = "cache";
                                arrayList.add(msgDOM158047b);
                            }
                            readableDatabase = sQLiteDatabase;
                            cursorQuery = cursor2;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        sQLiteDatabase = readableDatabase;
                    }
                }
                SQLiteDatabase sQLiteDatabase2 = readableDatabase;
                Cursor cursor3 = cursorQuery;
                if (cursor3 != null) {
                    try {
                        cursor3.close();
                    } catch (Throwable th8) {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.m122467e("MessageService", "getUnReportMsg close cursor or db, e: " + th8, new Object[0]);
                        }
                    }
                }
                sQLiteDatabase2.close();
            } catch (Throwable th9) {
                th = th9;
                sQLiteDatabase = readableDatabase;
                cursor = null;
            }
        } catch (Throwable th10) {
            th = th10;
            sQLiteDatabase = readableDatabase;
            cursor = null;
            arrayList = null;
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m158050a(String str, String str2) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m122468i("MessageService", "updateAccsMessage sqlite3--->[" + str + ",state=" + str2 + "]", new Object[0]);
        }
        SQLiteClosable sQLiteClosable = null;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SQLiteDatabase writableDatabase = this.f141262b.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                } else {
                    if (TextUtils.equals(str2, "1")) {
                        NBSSQLiteInstrumentation.execSQL(writableDatabase, "UPDATE accs_message set state = ? where id = ? and state = ?", new Object[]{str2, str, "0"});
                    } else {
                        NBSSQLiteInstrumentation.execSQL(writableDatabase, "UPDATE accs_message set state = ? where id = ?", new Object[]{str2, str});
                    }
                    writableDatabase.close();
                }
            }
        } catch (Throwable th2) {
            try {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.m122467e("MessageService", "updateAccsMessage error,e--->[" + th2 + "],ex=" + th2.getStackTrace().toString(), new Object[0]);
                }
                UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", C30255j.m122534b(f141260a), "updateAccsMessageFailed", th2.toString());
                if (0 != 0) {
                    sQLiteClosable.close();
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[Catch: all -> 0x00f5, TRY_ENTER, TryCatch #1 {all -> 0x00f5, blocks: (B:22:0x007e, B:23:0x0081, B:39:0x00ed, B:41:0x00f2), top: B:53:0x003c }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m158051a(String str, String str2, String str3) {
        Throwable th2;
        Cursor cursor;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m122468i("MessageService", "addAccsMessage sqlite3--->[" + str + ",message=" + str2 + ",state=" + str3 + "]", new Object[0]);
        }
        SQLiteDatabase sQLiteDatabase = null;
        Cursor cursorQuery = null;
        try {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    SQLiteDatabase writableDatabase = this.f141262b.getWritableDatabase();
                    if (writableDatabase == null) {
                        if (writableDatabase != null) {
                            try {
                                writableDatabase.close();
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        cursorQuery = NBSSQLiteInstrumentation.query(writableDatabase, "accs_message", new String[]{"count(1)"}, "id = ?", new String[]{str}, null, null, null);
                        if (cursorQuery == null || !cursorQuery.moveToFirst() || cursorQuery.getInt(0) <= 0) {
                            NBSSQLiteInstrumentation.execSQL(writableDatabase, "INSERT INTO accs_message VALUES(?,?,?,date('now'))", new Object[]{str, str3, str2});
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                        writableDatabase.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor = cursorQuery;
                        sQLiteDatabase = writableDatabase;
                        try {
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                ALog.m122467e("MessageService", "addAccsMessage error,e--->[" + th2 + "],ex=" + m158044a(th2), new Object[0]);
                            }
                            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", C30255j.m122534b(f141260a), "addAccsMessageFailed", th2.toString());
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th4) {
            th2 = th4;
            cursor = null;
        }
    }

    /* renamed from: a */
    private String m158044a(Throwable th2) {
        StringBuffer stringBuffer = new StringBuffer();
        StackTraceElement[] stackTrace = th2.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                stringBuffer.append(stackTraceElement.toString());
                stringBuffer.append("\n");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m158052a(String str, String str2, String str3, int i11) {
        m158045a(str, str2, str3, 1, -1L, -1, i11);
    }

    /* renamed from: a */
    private void m158045a(String str, String str2, String str3, int i11, long j11, int i12, int i13) {
        int iHashCode;
        String str4;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("add sqlite3--->[");
        sb2.append(str);
        sb2.append("]");
        ALog.m122465d("MessageService", sb2.toString(), new Object[0]);
        SQLiteClosable sQLiteClosable = null;
        try {
            String str5 = "";
            if (TextUtils.isEmpty(str2)) {
                str4 = "";
                iHashCode = -1;
            } else {
                iHashCode = str2.hashCode();
                str4 = str2;
            }
            if (!TextUtils.isEmpty(str3)) {
                str5 = str3;
            }
            if (f141261c.get(str) == null) {
                f141261c.put(str, Integer.valueOf(iHashCode));
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m122468i("MessageService", "addMessage,messageId=" + str + ", mCache size:" + f141261c.size(), new Object[0]);
                }
            }
            try {
                SQLiteDatabase writableDatabase = this.f141262b.getWritableDatabase();
                if (writableDatabase != null) {
                    NBSSQLiteInstrumentation.execSQL(writableDatabase, "INSERT INTO message VALUES(?,?,?,?,?,?,?,?,?,date('now'))", new Object[]{str, Integer.valueOf(i11), Integer.valueOf(iHashCode), 0, Long.valueOf(j11), Integer.valueOf(i12), str5, str4, Integer.valueOf(i13)});
                    try {
                        writableDatabase.close();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.m122467e("MessageService", "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", C30255j.m122534b(f141260a), "addMessageDBcloseFailed", th.toString());
                    }
                }
                if (writableDatabase != null) {
                    try {
                        writableDatabase.close();
                    } catch (Throwable th3) {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.m122467e("MessageService", "addMessage,db.close(),error,e--->[" + th3 + "]", new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", C30255j.m122534b(f141260a), "addMessageDBcloseFailed", th3.toString());
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.m122467e("MessageService", "addMessage error,e--->[" + th + "]", new Object[0]);
                    }
                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", C30255j.m122534b(f141260a), "addMessageFailed", th.toString());
                    if (0 != 0) {
                        try {
                            sQLiteClosable.close();
                        } catch (Throwable th5) {
                            th = th5;
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                ALog.m122467e("MessageService", "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                            }
                            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", C30255j.m122534b(f141260a), "addMessageDBcloseFailed", th.toString());
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* renamed from: b */
    private MsgDO m158047b(String str, String str2) {
        boolean z11;
        ALog.Level level = ALog.Level.I;
        if (ALog.isPrintLog(level)) {
            ALog.m122468i("MessageService", "msgRecevie,message--->[" + str + "],utdid=" + C30255j.m122534b(f141260a), new Object[0]);
        }
        String string = null;
        if (TextUtils.isEmpty(str)) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.dealMessage", C30255j.m122534b(f141260a), "message==null");
            if (ALog.isPrintLog(level)) {
                ALog.m122468i("MessageService", "handleMessage message==null,utdid=" + C30255j.m122534b(f141260a), new Object[0]);
            }
            return null;
        }
        MsgDO msgDO = new MsgDO();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            new Bundle();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                if (jSONObject != null) {
                    String string2 = jSONObject.getString("p");
                    String string3 = jSONObject.getString("i");
                    String string4 = jSONObject.getString("b");
                    long j11 = jSONObject.getLong(C39598f.f143720f);
                    if (!jSONObject.isNull(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND)) {
                        string = jSONObject.getString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
                    }
                    msgDO.msgIds = string3;
                    msgDO.extData = string;
                    msgDO.messageSource = "accs";
                    msgDO.type = "cache";
                    if (TextUtils.isEmpty(string4)) {
                        msgDO.errorCode = "11";
                    } else if (TextUtils.isEmpty(string2)) {
                        msgDO.errorCode = "12";
                    } else if (j11 == -1) {
                        msgDO.errorCode = "13";
                    } else if (!m158046a(f141260a, string2)) {
                        ALog.m122465d("MessageService", "ondata checkpackage is del,pack=" + string2, new Object[0]);
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.dealMessage", C30255j.m122534b(f141260a), "deletePack", string2);
                        msgDO.removePacks = string2;
                    } else {
                        String string5 = m158043a(j11, msgDO).getString(AgooConstants.MESSAGE_ENCRYPTED);
                        if (!f141260a.getPackageName().equals(string2)) {
                            z11 = true;
                        } else if (TextUtils.equals(Integer.toString(0), string5) || TextUtils.equals(Integer.toString(4), string5)) {
                            z11 = false;
                        } else {
                            msgDO.errorCode = "15";
                            ALog.m122467e("MessageService", "error encrypted: " + string5, new Object[0]);
                        }
                        msgDO.agooFlag = z11;
                        if (!TextUtils.isEmpty(str2)) {
                            msgDO.msgStatus = str2;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.m122467e("MessageService", "createMsg is error,e: " + th2, new Object[0]);
            }
        }
        return msgDO;
    }

    /* renamed from: a */
    public void m158048a() {
        SQLiteClosable sQLiteClosable = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.f141262b.getWritableDatabase();
                if (writableDatabase != null) {
                    NBSSQLiteInstrumentation.execSQL(writableDatabase, "delete from message where create_time< date('now','-7 day') and state=1");
                    NBSSQLiteInstrumentation.execSQL(writableDatabase, "delete from accs_message where create_time< date('now','-1 day') ");
                    writableDatabase.close();
                } else if (writableDatabase != null) {
                    try {
                        writableDatabase.close();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th2) {
            try {
                ALog.m122466e("MessageService", "deleteCacheMessage sql Throwable", th2, new Object[0]);
                if (0 != 0) {
                    sQLiteClosable.close();
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    try {
                        sQLiteClosable.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m158053a(String str) {
        SQLiteDatabase readableDatabase;
        boolean z11;
        Cursor cursorQuery = null;
        boolean z12 = false;
        try {
            boolean z13 = true;
            if (f141261c.get(str) != null) {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.m122467e("MessageService", "hasMessageDuplicate,msgid=" + str, new Object[0]);
                }
                z11 = true;
            } else {
                z11 = false;
            }
            try {
                readableDatabase = this.f141262b.getReadableDatabase();
                if (readableDatabase == null) {
                    if (readableDatabase != null) {
                        try {
                            readableDatabase.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return z11;
                }
                try {
                    cursorQuery = NBSSQLiteInstrumentation.query(readableDatabase, "message", new String[]{"count(1)"}, "id = ?", new String[]{str}, null, null, null);
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        z13 = z11;
                    } else if (cursorQuery.getInt(0) <= 0) {
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused2) {
                            return z13;
                        }
                    }
                    readableDatabase.close();
                    return z13;
                } catch (Throwable unused3) {
                    z12 = z11;
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused4) {
                            return z12;
                        }
                    }
                    if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                    return z12;
                }
            } catch (Throwable unused5) {
                readableDatabase = null;
            }
        } catch (Throwable unused6) {
            readableDatabase = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m158054a(String str, int i11) {
        SQLiteDatabase readableDatabase;
        boolean z11;
        Cursor cursorQuery = null;
        boolean z12 = false;
        try {
            Integer num = f141261c.get(str);
            boolean z13 = true;
            if (num == null || i11 != num.intValue()) {
                z11 = false;
            } else {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.m122467e("MessageService", "hasMessageDuplicate,msgid=" + str, new Object[0]);
                }
                z11 = true;
            }
            try {
                readableDatabase = this.f141262b.getReadableDatabase();
                if (readableDatabase == null) {
                    if (readableDatabase != null) {
                        try {
                            readableDatabase.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return z11;
                }
                try {
                    cursorQuery = NBSSQLiteInstrumentation.query(readableDatabase, "message", new String[]{"count(1)"}, "id = ? and body_code = ? and create_time < date('now', '-1 day')", new String[]{str, String.valueOf(i11)}, null, null, null);
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        z13 = z11;
                    } else if (cursorQuery.getInt(0) <= 0) {
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused2) {
                            return z13;
                        }
                    }
                    readableDatabase.close();
                    return z13;
                } catch (Throwable unused3) {
                    z12 = z11;
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused4) {
                            return z12;
                        }
                    }
                    if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                    return z12;
                }
            } catch (Throwable unused5) {
                readableDatabase = null;
            }
        } catch (Throwable unused6) {
            readableDatabase = null;
        }
    }

    /* renamed from: a */
    public static final boolean m158046a(Context context, String str) {
        return context.getPackageManager().getApplicationInfo(str, 0) != null;
    }

    /* renamed from: a */
    private static Bundle m158043a(long j11, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j11).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("");
                    sb2.append(Integer.parseInt("" + charArray[1] + charArray[2] + charArray[3] + charArray[4], 2));
                    bundle.putString(AgooConstants.MESSAGE_ENCRYPTED, sb2.toString());
                    if (charArray[6] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_REPORT, "1");
                        msgDO.reportStr = "1";
                    }
                    if (charArray[7] == '1') {
                        bundle.putString("notify", "1");
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_HAS_TEST, "1");
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_DUPLICATE, "1");
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt("popup", 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }
}
