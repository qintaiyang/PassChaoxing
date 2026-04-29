package com.rongkecloud.chat.p437db.table;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface ChatTableChatsProperty {
    public static final String EXCOL_1 = "excol_1";
    public static final String EXCOL_2 = "excol_2";
    public static final String EXCOL_3 = "excol_3";
    public static final String EXCOL_4 = "excol_4";
    public static final String EXCOL_5 = "excol_5";
    public static final String KEY = "key";
    public static final String KEY_CHAT_SL = "key_chat_sl";
    public static final String TYPE = "type";
    public static final String VALUE = "value";
    public static final String TABLE_NAME = "rkcloud_chat_property";
    public static final String SQL_TABLE_DROP = String.format("DROP TABLE IF EXISTS %s;", TABLE_NAME);
    public static final String CHAT_ID = "chatid";
    public static final String TABLE_CREATE = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "(" + CHAT_ID + " TEXT NOT NULL,key TEXT NOT NULL,value TEXT DEFAULT '',type INTEGER DEFAULT 0,excol_1 TEXT DEFAULT '',excol_2 TEXT DEFAULT '',excol_3 TEXT DEFAULT '',excol_4 TEXT DEFAULT '',excol_5 TEXT DEFAULT '',PRIMARY KEY(" + CHAT_ID + ",key));";
}
