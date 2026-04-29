package com.chaoxing.core.dao;

import android.database.Cursor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC6762b<T> implements InterfaceC6764d<T> {
    /* renamed from: h */
    public String m24593h(Cursor cursor, String col) {
        try {
            int columnIndex = cursor.getColumnIndex(col);
            if (columnIndex < 0) {
                return null;
            }
            return cursor.getString(columnIndex);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public byte[] m24587b(Cursor cursor, String col) {
        return cursor.getBlob(cursor.getColumnIndex(col));
    }

    /* renamed from: c */
    public Double m24588c(Cursor cursor, String col) {
        return Double.valueOf(cursor.getDouble(cursor.getColumnIndex(col)));
    }

    /* renamed from: d */
    public float m24589d(Cursor cursor, String col) {
        if (cursor.getColumnIndex(col) < 0) {
            return 0.0f;
        }
        return cursor.getFloat(cursor.getColumnIndex(col));
    }

    /* renamed from: e */
    public int m24590e(Cursor cursor, String col) {
        if (cursor.getColumnIndex(col) < 0) {
            return 0;
        }
        return cursor.getInt(cursor.getColumnIndex(col));
    }

    /* renamed from: f */
    public long m24591f(Cursor cursor, String col) {
        if (cursor.getColumnIndex(col) < 0) {
            return 0L;
        }
        return cursor.getLong(cursor.getColumnIndex(col));
    }

    /* renamed from: g */
    public short m24592g(Cursor cursor, String col) {
        return cursor.getShort(cursor.getColumnIndex(col));
    }
}
