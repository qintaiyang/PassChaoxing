package com.umeng.logsdk;

import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.cache.IFileFilter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UploadFileFilterCodeLog implements IFileFilter {

    /* renamed from: a */
    private ULogConfigManager f119580a;

    /* renamed from: b */
    private C30989b f119581b;

    /* renamed from: c */
    private String f119582c;

    /* renamed from: e */
    private String f119584e;

    /* renamed from: g */
    private long f119586g;

    /* renamed from: h */
    private long f119587h;

    /* renamed from: d */
    private int f119583d = -1;

    /* renamed from: f */
    private int f119585f = -1;

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public void finish() {
        ULogConfigManager uLogConfigManager;
        Log.m104359i("UploadFileFilterCodeLog", "clear task.");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.m104359i("UploadFileFilterCodeLog", "taskEndTime is " + this.f119587h + ", current time is " + jCurrentTimeMillis);
        if (this.f119587h > jCurrentTimeMillis) {
            Log.m104359i("UploadFileFilterCodeLog", "future task. not remove.");
            uLogConfigManager = this.f119580a;
            if (uLogConfigManager != null) {
                uLogConfigManager.removeTask(this.f119581b);
            }
        } else {
            ULogConfigManager uLogConfigManager2 = this.f119580a;
            if (uLogConfigManager2 != null) {
                uLogConfigManager2.reMoveTaskFroSP(this.f119582c);
                uLogConfigManager = this.f119580a;
                uLogConfigManager.removeTask(this.f119581b);
            }
        }
        m126606a();
    }

    /* renamed from: a */
    private void m126606a() {
        Log.m104359i("UploadFileFilterCodeLog", "reset task.");
        this.f119581b = null;
        this.f119582c = null;
        this.f119583d = -1;
        this.f119584e = null;
        this.f119585f = -1;
        this.f119586g = 0L;
        this.f119587h = 0L;
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public boolean filter(File file) {
        StringBuilder sb2;
        String string;
        StringBuilder sb3;
        List<C30989b> taskList;
        if (this.f119581b == null) {
            ULogConfigManager uLogConfigManager = ULogManager.getULogConfigManager();
            this.f119580a = uLogConfigManager;
            if (uLogConfigManager != null && (taskList = uLogConfigManager.getTaskList()) != null && !taskList.isEmpty()) {
                int i11 = 0;
                while (true) {
                    if (i11 >= taskList.size()) {
                        break;
                    }
                    C30989b c30989b = taskList.get(i11);
                    this.f119581b = c30989b;
                    if (c30989b != null) {
                        int i12 = c30989b.f119606b;
                        this.f119583d = i12;
                        if (i12 == 0) {
                            this.f119582c = c30989b.f119605a;
                            this.f119584e = c30989b.f119608d;
                            this.f119585f = c30989b.f119607c;
                            this.f119586g = c30989b.f119609e;
                            this.f119587h = c30989b.f119610f;
                            break;
                        }
                        m126606a();
                    }
                    i11++;
                }
            }
        }
        if (this.f119581b != null && this.f119583d == 0) {
            Log.m104359i("UploadFileFilterCodeLog", this.f119582c + ", " + this.f119584e + ", " + this.f119585f + ", " + this.f119586g + ", " + this.f119587h);
            String name = file.getName();
            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
            if (logDtoCreateLogDtoByName == null) {
                CacheManager.getInstance().onChangeDtoError(file);
                return true;
            }
            long beginTime = logDtoCreateLogDtoByName.getBeginTime();
            logDtoCreateLogDtoByName.getEndTime();
            String did = logDtoCreateLogDtoByName.getDid();
            String uid = logDtoCreateLogDtoByName.getUid();
            if (beginTime >= this.f119586g && beginTime <= this.f119587h) {
                Log.m104359i("UploadFileFilterCodeLog", "task target type is " + this.f119585f);
                int i13 = this.f119585f;
                if (i13 == 1) {
                    if (TextUtils.isEmpty(this.f119584e) || TextUtils.isEmpty(did) || !this.f119584e.equals(did)) {
                        string = "taskTarget is " + this.f119584e + ", did is " + did;
                        Log.m104359i("UploadFileFilterCodeLog", string);
                    } else {
                        sb3 = new StringBuilder("task is ");
                    }
                } else if (i13 == 0) {
                    if (TextUtils.isEmpty(this.f119584e) || TextUtils.isEmpty(uid) || !this.f119584e.equals(uid)) {
                        sb2 = new StringBuilder("taskTarget is ");
                        sb2.append(this.f119584e);
                        sb2.append(", uid is ");
                        sb2.append(uid);
                    } else {
                        sb3 = new StringBuilder("task is ");
                    }
                }
                sb3.append(this.f119582c);
                sb3.append(", target is ");
                sb3.append(this.f119584e);
                sb3.append(", file time is ");
                sb3.append(beginTime);
                Log.m104359i("UploadFileFilterCodeLog", sb3.toString());
                return false;
            }
            sb2 = new StringBuilder("time is ");
            sb2.append(beginTime >= this.f119586g);
            sb2.append(", is ");
            sb2.append(beginTime <= this.f119587h);
            string = sb2.toString();
            Log.m104359i("UploadFileFilterCodeLog", string);
        }
        return true;
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public void finish(boolean z11, boolean z12) {
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public boolean hasTask() {
        List<C30989b> taskList;
        ULogConfigManager uLogConfigManager = ULogManager.getULogConfigManager();
        if (uLogConfigManager != null && (taskList = uLogConfigManager.getTaskList()) != null && !taskList.isEmpty()) {
            for (int i11 = 0; i11 < taskList.size(); i11++) {
                C30989b c30989b = taskList.get(i11);
                if (c30989b != null && c30989b.f119606b == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
