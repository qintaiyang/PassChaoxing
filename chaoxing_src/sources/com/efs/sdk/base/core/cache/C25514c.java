package com.efs.sdk.base.core.cache;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.cache.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25514c implements InterfaceC25515d {
    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final void mo104291a(String str) {
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final void mo104289a(LogDto logDto) {
        if (logDto.getData() == null) {
            return;
        }
        String fileName = FileUtil.getFileName(logDto);
        File file = new File(C25535a.m104379h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), fileName);
        FileUtil.write(file, logDto.getData());
        try {
            if (ControllerCenter.getGlobalEnvStruct().isEnablePaBackup() && "patrace".equals(logDto.getLogType())) {
                File file2 = new File(ControllerCenter.getGlobalEnvStruct().mAppContext.getApplicationInfo().dataDir + File.separator + "apm_backup_files", fileName);
                FileUtil.copy(file, file2);
                if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
                    Log.m104351d("efs.base", "backup patrace file to " + file2.getAbsolutePath());
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        C25530f.a.f97237a.f97235c.m104339b();
        C25530f.a.f97237a.f97235c.m104340c();
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final void mo104290a(File file) throws Throwable {
        FileUtil.move(file, C25535a.m104379h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()));
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC25515d
    /* renamed from: a */
    public final boolean mo104292a(File file, LogDto logDto) {
        if (!file.exists()) {
            return false;
        }
        logDto.setFile(file);
        logDto.setSendImediately(true);
        logDto.setLogBodyType(1);
        return true;
    }
}
