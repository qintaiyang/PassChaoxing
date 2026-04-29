package com.chaoxing.bookshelf.dao;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.chaoxing.core.dao.C6768h;
import com.chaoxing.core.dao.InterfaceC6764d;
import com.chaoxing.dao.InterfaceC6832e;
import com.chaoxing.document.Classify;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p584ft.AbstractC33148h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.dao.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6621k extends C6768h implements InterfaceC6832e {
    private static final InterfaceC6764d<Classify> mapper = new a();
    protected ContentResolver contentResolver;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.dao.k$a */
    public class a implements InterfaceC6764d<Classify> {
        @Override // com.chaoxing.core.dao.InterfaceC6764d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Classify mo4261a(Cursor cursor) throws SQLiteException {
            Classify classify = new Classify();
            classify.uuid = cursor.getString(0);
            classify.name = cursor.getString(1);
            return classify;
        }
    }

    @Override // com.chaoxing.dao.InterfaceC6832e
    public List<Classify> getCatalogs() {
        InterfaceC6764d<Classify> interfaceC6764d;
        Cursor cursorQuery = this.contentResolver.query(C6614d.f20481f, new String[]{"uuid", "name"}, null, null, "insertTime");
        return (cursorQuery == null || (interfaceC6764d = mapper) == null) ? new ArrayList() : query(cursorQuery, interfaceC6764d);
    }

    @Override // com.chaoxing.dao.InterfaceC6832e
    public String getUUID(String name, int type) {
        return null;
    }

    @Override // com.chaoxing.dao.InterfaceC6832e
    public boolean isExist(Classify classify) {
        return false;
    }

    public boolean delete(String uuid) {
        return this.contentResolver.delete(Uri.withAppendedPath(C6614d.f20482g, uuid), null, null) > 0;
    }

    @Override // com.chaoxing.dao.InterfaceC6832e
    public Classify get(String uuid) {
        InterfaceC6764d<Classify> interfaceC6764d;
        Cursor cursorQuery = this.contentResolver.query(C6614d.f20481f, new String[]{"uuid", "name"}, "uuid=?", new String[]{uuid}, null);
        if (cursorQuery == null || (interfaceC6764d = mapper) == null) {
            return null;
        }
        return (Classify) get(cursorQuery, interfaceC6764d);
    }

    @Override // com.chaoxing.dao.InterfaceC6832e
    public String getUUID(String name) {
        Cursor cursorQuery = this.contentResolver.query(C6614d.f20483h, new String[]{"uuid"}, "name=?", new String[]{name}, null);
        if (cursorQuery != null) {
            return queryForString(cursorQuery);
        }
        return null;
    }

    public boolean insert(Classify classify) {
        ContentValues contentValues = new ContentValues();
        classify.uuid = UUID.randomUUID().toString();
        contentValues.put("name", classify.name);
        contentValues.put("uuid", classify.uuid);
        long jCurrentTimeMillis = System.currentTimeMillis();
        contentValues.put("insertTime", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("updateTime", Long.valueOf(jCurrentTimeMillis));
        try {
            this.contentResolver.insert(C6614d.f20481f, contentValues);
            return true;
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public boolean insertIfNotExist(Classify classify) {
        if (isExist(classify.name)) {
            return false;
        }
        insert(classify);
        return true;
    }

    @Override // com.chaoxing.dao.InterfaceC6832e
    public boolean isExist(String name) {
        Cursor cursorQuery = this.contentResolver.query(C6614d.f20481f, new String[]{"_id"}, "name=?", new String[]{name}, null);
        if (cursorQuery != null) {
            return exist(cursorQuery);
        }
        return false;
    }

    public boolean update(String uuid, String name) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", name);
        return this.contentResolver.update(C6614d.f20481f, contentValues, "uuid=?", new String[]{uuid}) > 0;
    }

    public C6621k(@NonNull Context context) {
        this.contentResolver = context.getApplicationContext().getContentResolver();
    }

    @Override // com.chaoxing.dao.InterfaceC6832e
    public List<Classify> getCatalogs(int type) {
        return query(this.contentResolver.query(AbstractC33148h.f127419C, new String[]{"uuid", "name", "type"}, "type=?", new String[]{"" + type}, "insertTime"), mapper);
    }
}
