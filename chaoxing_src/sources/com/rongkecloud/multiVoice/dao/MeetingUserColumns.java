package com.rongkecloud.multiVoice.dao;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface MeetingUserColumns {
    public static final String ACCOUNT = "account";
    public static final String EXCOL_3 = "excol_3";
    public static final String EXCOL_4 = "excol_4";
    public static final String EXCOL_5 = "excol_5";
    public static final String ROLE = "role";
    public static final String TABLE_NAME = "mutlimeeting_users";
    public static final String SQL_TABLE_DROP = String.format("DROP TABLE IF EXISTS %s;", TABLE_NAME);
    public static final String AUDIO_STATE = "audio_state";
    public static final String VIDEO_STATE = "video_state";
    public static final String SHARE_STATE = "share_state";
    public static final String SQL_TABLE_CREATE = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + "(account TEXT COLLATE NOCASE PRIMARY KEY," + AUDIO_STATE + " INTEGER DEFAULT 2,role INTEGER DEFAULT 2," + VIDEO_STATE + " INTEGER DEFAULT 2," + SHARE_STATE + " INTEGER DEFAULT 0,excol_3 TEXT,excol_4 TEXT,excol_5 TEXT);";
}
