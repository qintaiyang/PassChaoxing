package com.umeng.message;

import android.app.Notification;
import android.content.Context;
import com.umeng.message.api.UPushAliasCallback;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.C31008ag;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class UTrack {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public interface ICallBack extends UPushAliasCallback {
    }

    @Deprecated
    public static UTrack getInstance(Context context) {
        return getInstance();
    }

    public abstract void addAlias(String str, String str2, UPushAliasCallback uPushAliasCallback);

    public abstract void deleteAlias(String str, String str2, UPushAliasCallback uPushAliasCallback);

    public abstract void setAlias(String str, String str2, UPushAliasCallback uPushAliasCallback);

    public abstract void trackInAppNotifyClick(UMessage uMessage);

    public abstract void trackInAppNotifyShow(UMessage uMessage);

    public void trackMfrPushMsgClick(UMessage uMessage) {
        trackMfrPushMsgClick(uMessage, -1);
    }

    public abstract void trackMfrPushMsgClick(UMessage uMessage, int i11);

    @Deprecated
    public void trackMiPushMsgClick(UMessage uMessage) {
        trackMfrPushMsgClick(uMessage, -1);
    }

    public abstract void trackMsgArrival(UMessage uMessage);

    public abstract void trackMsgClick(UMessage uMessage);

    public abstract void trackMsgDismissed(UMessage uMessage);

    public abstract void trackMsgRepost(UMessage uMessage, Notification notification);

    public void trackMsgShow(UMessage uMessage) {
        trackMsgShow(uMessage, null);
    }

    public abstract void trackMsgShow(UMessage uMessage, Notification notification);

    public static UTrack getInstance() {
        return C31008ag.f119731c;
    }
}
