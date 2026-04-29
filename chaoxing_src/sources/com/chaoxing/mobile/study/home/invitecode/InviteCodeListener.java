package com.chaoxing.mobile.study.home.invitecode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InviteCodeListener {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Reason {
        INVITE_LOADED,
        INVITE_ADD,
        INVITE_DELETE
    }

    /* renamed from: a */
    boolean mo83583a(String message);

    /* renamed from: b */
    void mo83584b(Reason reason);
}
