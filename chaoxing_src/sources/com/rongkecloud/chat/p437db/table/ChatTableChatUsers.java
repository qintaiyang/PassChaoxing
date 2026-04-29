package com.rongkecloud.chat.p437db.table;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface ChatTableChatUsers {
    public static final String CHAT_ID = "chat_id";
    public static final String EXCOL_1 = "excol_1";
    public static final String EXCOL_2 = "excol_2";
    public static final String EXCOL_3 = "excol_3";
    public static final String TABLE_NAME = "rkcloud_chat_users";
    public static final String SQL_TABLE_DROP = String.format("DROP TABLE IF EXISTS %s;", TABLE_NAME);
    public static final String USER_ACCOUNT = "user_account";
    public static final String USER_NICKNAME = "user_nickname";
    public static final String TABLE_CREATE = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "(chat_id TEXT NOT NULL COLLATE NOCASE," + USER_ACCOUNT + " TEXT NOT NULL COLLATE NOCASE," + USER_NICKNAME + " TEXT DEFAULT '',excol_1 TEXT DEFAULT '',excol_2 TEXT DEFAULT '',excol_3 TEXT DEFAULT '',PRIMARY KEY(chat_id," + USER_ACCOUNT + "));";
}
