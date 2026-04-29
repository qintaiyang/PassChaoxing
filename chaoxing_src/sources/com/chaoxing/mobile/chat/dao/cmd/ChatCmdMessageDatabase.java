package com.chaoxing.mobile.chat.dao.cmd;

import android.content.Context;
import android.text.TextUtils;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import cf.InterfaceC3186a;
import com.chaoxing.core.C6759c;
import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {ChatCmdMessageBean.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class ChatCmdMessageDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f28187a = "chat-cmd-message";

    /* renamed from: b */
    public static ChatCmdMessageDatabase f28188b;

    /* renamed from: c */
    public static String f28189c;

    /* renamed from: h */
    public abstract InterfaceC3186a mo32531h();

    /* renamed from: g */
    public static ChatCmdMessageDatabase m32529g(Context context, String DATABASE_NAME) {
        if (context == null) {
            context = C6759c.m24570a();
        }
        return (ChatCmdMessageDatabase) Room.databaseBuilder(context, ChatCmdMessageDatabase.class, DATABASE_NAME).allowMainThreadQueries().build();
    }

    /* renamed from: i */
    public static ChatCmdMessageDatabase m32530i(Context context) {
        if (f28188b == null) {
            synchronized (ChatCmdMessageDatabase.class) {
                try {
                    String puid = AccountManager.m97946E().m97969F().getPuid();
                    if (f28188b == null || !TextUtils.equals(f28189c, puid)) {
                        f28189c = puid;
                        f28188b = m32529g(context, "chat-cmd-message_" + puid);
                    }
                } finally {
                }
            }
        }
        return f28188b;
    }
}
