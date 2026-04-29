package com.chaoxing.mobile.chat.dao;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import bf.InterfaceC2950c;
import com.chaoxing.mobile.chat.bean.MessageLimiteEntity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {MessageLimiteEntity.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class MessageLimiteDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f28178a = "messageLimite.db";

    /* renamed from: b */
    public static volatile MessageLimiteDatabase f28179b;

    /* renamed from: i */
    public abstract InterfaceC2950c mo32513i();

    /* renamed from: g */
    public static MessageLimiteDatabase m32511g(final Context appContext) {
        return (MessageLimiteDatabase) Room.databaseBuilder(appContext, MessageLimiteDatabase.class, f28178a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static MessageLimiteDatabase m32512h(final Context context) {
        if (f28179b == null) {
            synchronized (MessageLimiteDatabase.class) {
                try {
                    if (f28179b == null) {
                        f28179b = m32511g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f28179b;
    }
}
