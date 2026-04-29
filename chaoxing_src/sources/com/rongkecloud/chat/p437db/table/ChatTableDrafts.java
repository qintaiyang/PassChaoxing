package com.rongkecloud.chat.p437db.table;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface ChatTableDrafts {
    public static final String CHAT_ID = "chat_id";
    public static final String CONTENT = "content";
    public static final String CREATED_TIME = "created_time";
    public static final String EXTENSION = "extension";
    public static final String TABLE_NAME = "rkcloud_chat_drafts";
    public static final String SQL_TABLE_DROP = String.format("DROP TABLE IF EXISTS %s;", TABLE_NAME);
    public static final String TABLE_CREATE = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "(chat_id TEXT COLLATE NOCASE PRIMARY KEY,content TEXT DEFAULT '',extension TEXT DEFAULT '',created_time INTEGER DEFAULT 0);";
}
