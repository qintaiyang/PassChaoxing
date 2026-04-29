package com.ndk.cxim;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMDefines implements Serializable {
    public static final int THUMBNAILHEIGHT = 200;
    public static final int THUMBNAILWIDTH = 200;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CXDevice {
        CXDevice_android,
        CXDevice_ios,
        CXDevice_web
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CXGroupStyle {
        GS_PrivateOnlyOwnerInvite,
        GS_PrivateMemberCanInvite,
        GS_PublicJoinNeedApproval,
        GS_PublicOpenJoin,
        GS_Default
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CXIMConversationType {
        CT_SINGLE,
        CT_GROUP,
        CT_CHATROOM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CXMessagetype {
        MT_Chat,
        MT_Notify,
        MT_cmd,
        MT_receipt,
        MT_groupOperate,
        MT_userabout
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SendMessageState {
        SENDMESSAGESTATE_SENDING,
        SENDMESSAGESTATE_SUCCESS,
        SENDMESSAGESTATE_FAILED,
        SENDMESSAGESTATE_READACK,
        SENDMESSAGESTATE_NOSEND,
        SENDMESSAGESTATE_NOSEND_READACK
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ndk.cxim.CXIMDefines$a */
    public static class C29084a {

        /* renamed from: a */
        public static final int f109555a = -1;

        /* renamed from: b */
        public static final int f109556b = 0;

        /* renamed from: c */
        public static final int f109557c = 1;

        /* renamed from: d */
        public static final int f109558d = 2;

        /* renamed from: e */
        public static final int f109559e = 3;

        /* renamed from: f */
        public static final int f109560f = 4;

        /* renamed from: g */
        public static final int f109561g = 5;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ndk.cxim.CXIMDefines$b */
    public static class C29085b {

        /* renamed from: a */
        public static final int f109562a = 0;

        /* renamed from: b */
        public static final int f109563b = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ndk.cxim.CXIMDefines$c */
    public static class C29086c {

        /* renamed from: a */
        public static final int f109564a = 0;

        /* renamed from: b */
        public static final int f109565b = 1;

        /* renamed from: c */
        public static final int f109566c = 2;

        /* renamed from: d */
        public static final int f109567d = 3;

        /* renamed from: e */
        public static final int f109568e = 4;

        /* renamed from: f */
        public static final int f109569f = 5;

        /* renamed from: g */
        public static final int f109570g = 6;
    }
}
