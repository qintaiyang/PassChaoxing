package com.landicorp.robert.comm.control;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ICommDebug {
    public static final int COMM_DEBUG_ALL = -1;
    public static final int COMM_DEBUG_FILE_ALONE = 1;
    public static final int COMM_DEBUG_FILE_AND_STREAM = 5;
    public static final int COMM_DEBUG_LOG_ALONE = 2;
    public static final int COMM_DEBUG_LOG_AND_FILE = 3;
    public static final int COMM_DEBUG_LOG_AND_STREAM = 6;
    public static final int COMM_DEBUG_NONE = 0;
    public static final int COMM_DEBUG_STREAM_ALONE = 4;

    int getCurrentDebugLevel();

    String getCurrentDebugOutputDir();

    boolean setDebugLevel(int i11);

    boolean setDebugOutputDir(String str);
}
