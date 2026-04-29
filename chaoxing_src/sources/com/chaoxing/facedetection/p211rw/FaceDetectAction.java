package com.chaoxing.facedetection.p211rw;

import androidx.annotation.StringRes;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum FaceDetectAction {
    Mouth(0, C6878R.string.face_action_mouth),
    ShakeHead(1, C6878R.string.face_action_shakeHead),
    Nod(2, C6878R.string.face_action_nod),
    Eye(3, C6878R.string.face_action_eye);

    private int action;
    private int desc;

    public int getAction() {
        return this.action;
    }

    @StringRes
    public int getDesc() {
        return this.desc;
    }

    FaceDetectAction(int i11, @StringRes int i12) {
        this.action = i11;
        this.desc = i12;
    }
}
