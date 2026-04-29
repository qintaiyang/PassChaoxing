package com.rongkecloud.p435av;

import android.view.SurfaceView;
import com.rongkecloud.p435av.entity.VideoQuality;
import com.rongkecloud.p435av.impl.RKCloudAVManagerImpl;
import com.rongkecloud.p435av.interfaces.RKCloudAVNewCallCallBack;
import com.rongkecloud.p435av.interfaces.RKCloudAVStateCallBack;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class RKCloudAVManager {
    public abstract void answer();

    public abstract boolean delAllCallLog();

    public abstract boolean delCallLogByAccount(String str);

    public abstract boolean delCallLogById(long j11);

    public abstract void dial(String str, boolean z11, RKCloudAVStateCallBack rKCloudAVStateCallBack);

    public abstract RKCloudAVCallInfo getAVCallInfo();

    public abstract List<RKCloudAVCallLog> getAllCallLogs();

    public abstract String getInCallRing();

    public abstract SurfaceView getLocalRenderer();

    public abstract String getOutCallRing();

    public abstract SurfaceView getRemoteRenderer();

    public abstract void hangup();

    public abstract void initVideoInfo();

    public abstract void mute(boolean z11);

    public abstract void setCamera(int i11);

    public abstract boolean setInCallRing(String str);

    public abstract void setNewCallCallBack(RKCloudAVNewCallCallBack rKCloudAVNewCallCallBack);

    public abstract void setOrientation(boolean z11);

    public abstract boolean setOutCallRing(String str);

    public abstract void setRKCloudAVStateCallBack(RKCloudAVStateCallBack rKCloudAVStateCallBack);

    public abstract void setVideoQuality(VideoQuality videoQuality);

    public abstract void startVideo();

    public abstract void stopVideo();

    public static RKCloudAVManager getInstance() {
        return RKCloudAVManagerImpl.getInstance();
    }
}
