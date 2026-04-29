package p921rh;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.feedback.FeedbackMessage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rh.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C39571d {

    /* renamed from: a */
    public C39568a f143608a;

    /* JADX WARN: Removed duplicated region for block: B:28:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FeedbackMessage m160539b(int id2) throws Throwable {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            SQLiteDatabase readableDatabase = this.f143608a.getReadableDatabase();
            String[] strArr = C39569b.a.f143601n;
            String[] strArr2 = {id2 + ""};
            cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_feedback", strArr, "id = ? ", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "tb_feedback", strArr, "id = ? ", strArr2, null, null, null);
        } catch (Exception e11) {
            exc = e11;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
        } catch (Exception e12) {
            cursor = cursorQuery;
            exc = e12;
            try {
                exc.printStackTrace();
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th4) {
                th2 = th4;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th2;
                }
                cursor2.close();
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            cursor2 = cursorQuery;
            th2 = th;
            if (cursor2 != null) {
            }
        }
        if (!cursorQuery.moveToNext()) {
            cursorQuery.close();
            return null;
        }
        FeedbackMessage feedbackMessage = new FeedbackMessage();
        feedbackMessage.set_id(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")));
        feedbackMessage.setId(cursorQuery.getInt(cursorQuery.getColumnIndex("id")));
        feedbackMessage.setMessageType(cursorQuery.getInt(cursorQuery.getColumnIndex("message_type")));
        feedbackMessage.setMediaType(cursorQuery.getInt(cursorQuery.getColumnIndex(C39569b.a.f143591d)));
        feedbackMessage.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("content")));
        feedbackMessage.setImageUrl(cursorQuery.getString(cursorQuery.getColumnIndex(C39569b.a.f143593f)));
        feedbackMessage.setImageName(cursorQuery.getString(cursorQuery.getColumnIndex("image_name")));
        feedbackMessage.setOwner(cursorQuery.getString(cursorQuery.getColumnIndex("owner")));
        feedbackMessage.setSchoolId(cursorQuery.getString(cursorQuery.getColumnIndex(C39569b.a.f143596i)));
        feedbackMessage.setTime(cursorQuery.getLong(cursorQuery.getColumnIndex("time")));
        feedbackMessage.setState(cursorQuery.getInt(cursorQuery.getColumnIndex("state")));
        feedbackMessage.setSign(cursorQuery.getInt(cursorQuery.getColumnIndex("sign")));
        feedbackMessage.setInfo(cursorQuery.getString(cursorQuery.getColumnIndex(C39569b.a.f143600m)));
        cursorQuery.close();
        return feedbackMessage;
    }

    /* renamed from: c */
    public int m160540c(FeedbackMessage feedbackMessage) {
        if (feedbackMessage == null) {
            return 0;
        }
        if (feedbackMessage.getId() > 0 && m160539b(feedbackMessage.getId()) != null) {
            return 0;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(feedbackMessage.getId()));
        contentValues.put("message_type", Integer.valueOf(feedbackMessage.getMessageType()));
        contentValues.put(C39569b.a.f143591d, Integer.valueOf(feedbackMessage.getMediaType()));
        contentValues.put("content", feedbackMessage.getContent());
        contentValues.put(C39569b.a.f143593f, feedbackMessage.getImageUrl());
        contentValues.put("image_name", feedbackMessage.getImageName());
        contentValues.put("owner", feedbackMessage.getOwner());
        contentValues.put(C39569b.a.f143596i, feedbackMessage.getSchoolId());
        contentValues.put("time", Long.valueOf(feedbackMessage.getTime()));
        contentValues.put("state", Integer.valueOf(feedbackMessage.getState()));
        contentValues.put("sign", Integer.valueOf(feedbackMessage.getSign()));
        contentValues.put(C39569b.a.f143600m, feedbackMessage.getInfo());
        SQLiteDatabase writableDatabase = this.f143608a.getWritableDatabase();
        return (int) (!C0264s.m968a(writableDatabase) ? writableDatabase.insert("tb_feedback", "id", contentValues) : NBSSQLiteInstrumentation.insert(writableDatabase, "tb_feedback", "id", contentValues));
    }

    /* renamed from: a */
    public List<FeedbackMessage> m160538a(String schoolId, String owner) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.f143608a.getReadableDatabase();
                String[] strArr = C39569b.a.f143601n;
                String[] strArr2 = {schoolId + "", owner};
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("tb_feedback", strArr, "school_id = ? AND owner = ? OR id = -1 ", strArr2, null, null, "_id ASC") : NBSSQLiteInstrumentation.query(readableDatabase, "tb_feedback", strArr, "school_id = ? AND owner = ? OR id = -1 ", strArr2, null, null, "_id ASC");
                while (cursorQuery.moveToNext()) {
                    FeedbackMessage feedbackMessage = new FeedbackMessage();
                    feedbackMessage.set_id(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")));
                    feedbackMessage.setId(cursorQuery.getInt(cursorQuery.getColumnIndex("id")));
                    feedbackMessage.setMessageType(cursorQuery.getInt(cursorQuery.getColumnIndex("message_type")));
                    feedbackMessage.setMediaType(cursorQuery.getInt(cursorQuery.getColumnIndex(C39569b.a.f143591d)));
                    feedbackMessage.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("content")));
                    feedbackMessage.setImageUrl(cursorQuery.getString(cursorQuery.getColumnIndex(C39569b.a.f143593f)));
                    feedbackMessage.setImageName(cursorQuery.getString(cursorQuery.getColumnIndex("image_name")));
                    feedbackMessage.setOwner(cursorQuery.getString(cursorQuery.getColumnIndex("owner")));
                    feedbackMessage.setSchoolId(cursorQuery.getString(cursorQuery.getColumnIndex(C39569b.a.f143596i)));
                    feedbackMessage.setTime(cursorQuery.getLong(cursorQuery.getColumnIndex("time")));
                    feedbackMessage.setState(cursorQuery.getInt(cursorQuery.getColumnIndex("state")));
                    feedbackMessage.setSign(cursorQuery.getInt(cursorQuery.getColumnIndex("sign")));
                    feedbackMessage.setInfo(cursorQuery.getString(cursorQuery.getColumnIndex(C39569b.a.f143600m)));
                    arrayList.add(feedbackMessage);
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

    /* renamed from: d */
    public int m160541d(FeedbackMessage feedbackMessage) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(feedbackMessage.getId()));
        contentValues.put("message_type", Integer.valueOf(feedbackMessage.getMessageType()));
        contentValues.put(C39569b.a.f143591d, Integer.valueOf(feedbackMessage.getMediaType()));
        contentValues.put("content", feedbackMessage.getContent());
        contentValues.put(C39569b.a.f143593f, feedbackMessage.getImageUrl());
        contentValues.put("image_name", feedbackMessage.getImageName());
        contentValues.put("owner", feedbackMessage.getOwner());
        contentValues.put(C39569b.a.f143596i, feedbackMessage.getSchoolId());
        contentValues.put("time", Long.valueOf(feedbackMessage.getTime()));
        contentValues.put("state", Integer.valueOf(feedbackMessage.getState()));
        contentValues.put("sign", Integer.valueOf(feedbackMessage.getSign()));
        contentValues.put(C39569b.a.f143600m, feedbackMessage.getInfo());
        SQLiteDatabase writableDatabase = this.f143608a.getWritableDatabase();
        String[] strArr = {feedbackMessage.get_id() + ""};
        return !C0264s.m968a(writableDatabase) ? writableDatabase.update("tb_feedback", contentValues, "_id = ?", strArr) : NBSSQLiteInstrumentation.update(writableDatabase, "tb_feedback", contentValues, "_id = ?", strArr);
    }

    public C39571d(Context context) {
        this.f143608a = new C39568a(context);
    }
}
