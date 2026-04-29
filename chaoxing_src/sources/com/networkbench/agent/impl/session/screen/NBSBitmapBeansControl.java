package com.networkbench.agent.impl.session.screen;

import android.graphics.Point;
import android.text.TextUtils;
import android.view.WindowManager;
import com.networkbench.agent.impl.floatbtnmanager.C29357e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.AbstractRunnableC29687b;
import com.networkbench.agent.impl.util.p430b.C29688c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSBitmapBeansControl {
    private static final String TAG = "NBSAgent.NBSBitmapBeansControl";
    private static NBSBitmapBeansControl instance;
    NBSBitmapBeans bitmapBeans;
    boolean isRecordEnabled;
    private NBSBitmapBean lastBean;
    private NBSSessionConfig sessionConfig;
    String sessionID;
    volatile long sessionLastRecordTime;
    String video_ID;
    HashMap<String, NBSBitmapBeans> map = new HashMap<>();
    Point point = new Point();
    int sessionIdleTime = 600;

    public static NBSBitmapBeansControl getInstance() {
        if (instance == null) {
            synchronized (NBSBitmapBeansControl.class) {
                try {
                    if (instance == null) {
                        instance = new NBSBitmapBeansControl(C29705p.m119822v().m119954m());
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private boolean isSessionNew() {
        return this.sessionIdleTime != 0 && System.currentTimeMillis() - this.sessionLastRecordTime > ((long) (this.sessionIdleTime * 1000));
    }

    public void addBitmapBean(NBSBitmapBean nBSBitmapBean) {
        try {
            if (TextUtils.isEmpty(nBSBitmapBean.sessionId)) {
                this.bitmapBeans.addBitmapBean(nBSBitmapBean);
                return;
            }
            NBSBitmapBeans nBSBitmapBeans = this.map.get(nBSBitmapBean.sessionId);
            if (nBSBitmapBeans != null) {
                nBSBitmapBeans.addBitmapBean(nBSBitmapBean);
                saveData(nBSBitmapBeans);
            }
        } catch (Throwable unused) {
        }
    }

    public NBSBitmapBeans getBitmapBeans() {
        return this.bitmapBeans;
    }

    public NBSSessionConfig getSessionConfig() {
        return this.sessionConfig;
    }

    public String getSessionId() {
        String str = this.sessionID;
        return str == null ? "" : str;
    }

    public String getSessionIdRefresh() {
        Logger.debug(TAG, "getSessionIdRefresh happened currentSessionId:" + this.sessionID);
        if (isSessionNew()) {
            startNextSession(null);
            Logger.debug(TAG, "startNextSession newSessionId:" + this.sessionID);
        }
        this.sessionLastRecordTime = System.currentTimeMillis();
        String str = this.sessionID;
        return str == null ? "" : str;
    }

    public void saveData(NBSBitmapBeans nBSBitmapBeans) throws IOException {
        String str = C29357e.m118161a(C29705p.m119822v().m119833K()) + File.separator + "ReplayData";
        byte[] sendData = nBSBitmapBeans.getSendData(true);
        if (sendData == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(str);
                if (file.length() + sendData.length > getSessionConfig().replayCacheSize * 1048576) {
                    return;
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, nBSBitmapBeans.session_ID + System.currentTimeMillis()));
                try {
                    fileOutputStream2.write(sendData);
                    fileOutputStream2.flush();
                    this.map.remove(nBSBitmapBeans);
                    fileOutputStream2.close();
                } catch (Throwable unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable unused3) {
        }
    }

    public void setLastBean(NBSBitmapBean nBSBitmapBean) {
        this.lastBean = nBSBitmapBean;
    }

    public void setSessionIdleTime(int i11) {
        if (i11 == 0) {
            this.sessionIdleTime = i11;
        }
        if (i11 < 60) {
            return;
        }
        this.sessionIdleTime = i11;
    }

    public void startNextSession(String str) {
        NBSBitmapBean nBSBitmapBeanCopyNBSBitmapBean;
        final NBSBitmapBean nBSBitmapBean = this.lastBean;
        if (TextUtils.isEmpty(str)) {
            this.sessionID = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong()).toString();
        } else {
            this.sessionID = str;
        }
        if (nBSBitmapBean != null) {
            nBSBitmapBeanCopyNBSBitmapBean = nBSBitmapBean.copyNBSBitmapBean();
            nBSBitmapBeanCopyNBSBitmapBean.bitMapPath = C29357e.m118162a(this.sessionID);
        } else {
            nBSBitmapBeanCopyNBSBitmapBean = null;
        }
        final NBSBitmapBeans nBSBitmapBeans = this.bitmapBeans;
        C29688c.m119730a().m119733a(new AbstractRunnableC29687b("NBSBitmapBeansControl_startNextSession", TAG) { // from class: com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl.1
            @Override // com.networkbench.agent.impl.util.p430b.AbstractRunnableC29687b
            public void operation() throws IOException {
                if (nBSBitmapBean != null) {
                    C29357e.m118165a(new File(nBSBitmapBean.bitMapPath), NBSBitmapBeansControl.this.sessionID);
                }
                NBSBitmapBeansControl.this.saveData(nBSBitmapBeans);
            }
        });
        this.sessionLastRecordTime = System.currentTimeMillis();
        Point point = this.point;
        NBSBitmapBeans nBSBitmapBeans2 = new NBSBitmapBeans(point.x, point.y, this.sessionID, this.video_ID);
        this.bitmapBeans = nBSBitmapBeans2;
        this.map.put(this.sessionID, nBSBitmapBeans2);
        if (!C29705p.m119822v().m119954m() || nBSBitmapBeanCopyNBSBitmapBean == null) {
            return;
        }
        this.bitmapBeans.addBitmapBean(nBSBitmapBeanCopyNBSBitmapBean);
    }

    private NBSBitmapBeansControl(boolean z11) throws NullPointerException {
        this.isRecordEnabled = z11;
        initNBSBitmapBeansControl();
    }

    private void initNBSBitmapBeansControl() throws NullPointerException {
        NBSSessionConfig nBSSessionConfig = NBSSessionConfig.getInstance();
        this.sessionConfig = nBSSessionConfig;
        if (nBSSessionConfig == null) {
            Logger.error(TAG, "error get sessionConfig error");
            return;
        }
        setPointXy(this.point);
        this.sessionID = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong()).toString();
        this.video_ID = new UUID(C29682ag.m119599a().nextLong(), C29682ag.m119599a().nextLong()).toString();
        this.sessionLastRecordTime = System.currentTimeMillis();
        Point point = this.point;
        this.bitmapBeans = new NBSBitmapBeans(point.x, point.y, this.sessionID, this.video_ID);
        setSessionIdleTime(C29705p.m119822v().m119931h().m119805a());
        this.map.put(this.sessionID, this.bitmapBeans);
    }

    private void setPointXy(Point point) {
        ((WindowManager) C29705p.m119822v().m119833K().getSystemService("window")).getDefaultDisplay().getRealSize(point);
    }
}
