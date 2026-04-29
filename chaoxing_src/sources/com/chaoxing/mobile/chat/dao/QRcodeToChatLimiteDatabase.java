package com.chaoxing.mobile.chat.dao;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import bf.InterfaceC2952e;
import com.chaoxing.mobile.chat.bean.QRcodeToChatLimiteEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {QRcodeToChatLimiteEntity.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class QRcodeToChatLimiteDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f28182a = "qrCodeToChatLimite.db";

    /* renamed from: b */
    public static volatile QRcodeToChatLimiteDatabase f28183b;

    /* renamed from: i */
    public abstract InterfaceC2952e mo32521i();

    /* renamed from: g */
    public static QRcodeToChatLimiteDatabase m32519g(final Context appContext) {
        return (QRcodeToChatLimiteDatabase) Room.databaseBuilder(appContext, QRcodeToChatLimiteDatabase.class, f28182a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static QRcodeToChatLimiteDatabase m32520h(final Context context) {
        if (f28183b == null) {
            synchronized (QRcodeToChatLimiteDatabase.class) {
                try {
                    if (f28183b == null) {
                        f28183b = m32519g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f28183b;
    }
}
