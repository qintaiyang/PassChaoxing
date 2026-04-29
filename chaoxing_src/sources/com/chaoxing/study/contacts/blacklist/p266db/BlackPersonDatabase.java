package com.chaoxing.study.contacts.blacklist.p266db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import gs.InterfaceC33392a;
import gs.InterfaceC33402k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {BlackPersonEntity.class, BlackedPersonEntity.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class BlackPersonDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f90905a = "db_person_blacklist";

    /* renamed from: b */
    public static volatile BlackPersonDatabase f90906b;

    /* renamed from: g */
    public abstract InterfaceC33392a mo98288g();

    /* renamed from: h */
    public abstract InterfaceC33402k mo98289h();

    /* renamed from: j */
    public static BlackPersonDatabase m98287j(final Context context) {
        if (f90906b == null) {
            synchronized (BlackPersonDatabase.class) {
                try {
                    if (f90906b == null) {
                        f90906b = m98286i(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f90906b;
    }

    /* renamed from: i */
    public static BlackPersonDatabase m98286i(final Context appContext) {
        return (BlackPersonDatabase) Room.databaseBuilder(appContext, BlackPersonDatabase.class, "db_person_blacklist_" + AccountManager.m97946E().m97969F().getPuid()).build();
    }
}
