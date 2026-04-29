package com.chaoxing.core.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.dao.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6768h {
    public <T> void query(List<T> l11, Cursor cursor, final InterfaceC6764d<T> mapper) throws SQLiteException {
        while (cursor.moveToNext()) {
            try {
                l11.add(mapper.mo4261a(cursor));
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        }
        cursor.close();
    }

    public boolean exist(Cursor cursor) throws SQLiteException {
        try {
            boolean zMoveToNext = cursor.moveToNext();
            cursor.close();
            return zMoveToNext;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public <T> T get(Cursor cursor, final InterfaceC6764d<T> mapper) throws SQLiteException {
        try {
            if (cursor.moveToNext()) {
                T tMo4261a = mapper.mo4261a(cursor);
                cursor.close();
                return tMo4261a;
            }
            cursor.close();
            return null;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public float queryForFloat(Cursor cursor) throws SQLiteException {
        try {
            if (cursor.moveToNext()) {
                float f11 = cursor.getFloat(0);
                cursor.close();
                return f11;
            }
            cursor.close();
            return 0.0f;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public int queryForInt(Cursor cursor) throws SQLiteException {
        try {
            if (cursor.moveToNext()) {
                int i11 = cursor.getInt(0);
                cursor.close();
                return i11;
            }
            cursor.close();
            return 0;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public long queryForLong(Cursor cursor) throws SQLiteException {
        try {
            if (cursor.moveToNext()) {
                long j11 = cursor.getLong(0);
                cursor.close();
                return j11;
            }
            cursor.close();
            return 0L;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public short queryForShort(Cursor cursor) throws SQLiteException {
        try {
            if (cursor.moveToNext()) {
                short s11 = cursor.getShort(0);
                cursor.close();
                return s11;
            }
            cursor.close();
            return (short) 0;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public String queryForString(Cursor cursor) throws SQLiteException {
        try {
            if (cursor.moveToNext()) {
                String string = cursor.getString(0);
                cursor.close();
                return string;
            }
            cursor.close();
            return null;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public <T> List<T> query(Cursor cursor, final InterfaceC6764d<T> mapper) throws SQLiteException {
        ArrayList arrayList = new ArrayList();
        query(arrayList, cursor, mapper);
        return arrayList;
    }

    public void query(Cursor cursor, InterfaceC6763c handler) throws SQLiteException {
        while (cursor.moveToNext()) {
            try {
                handler.m24594a(cursor);
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        }
        cursor.close();
    }

    public <T> T query(Cursor cursor, final InterfaceC6765e<T> extractor) throws SQLiteException {
        try {
            return extractor.m24595a(cursor);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
