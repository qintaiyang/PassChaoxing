package com.efs.sdk.base.core.cache;

import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p281b.HandlerC25494c;
import com.efs.sdk.base.core.util.FileUtil;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.cache.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25517f implements IFileFilter {
    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final void finish() {
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final boolean hasTask() {
        return false;
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final void finish(boolean z11, boolean z12) {
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public final boolean filter(File file) {
        LogDto logDtoCreateLogDtoByName;
        String name = file.getName();
        if (!TextUtils.isEmpty(name) && name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) {
            logDtoCreateLogDtoByName = FileUtil.createCodeLogDtoByName(name);
        } else {
            logDtoCreateLogDtoByName = FileUtil.createLogDtoByName(name);
        }
        if (logDtoCreateLogDtoByName == null) {
            CacheManager.getInstance().onChangeDtoError(file);
            return true;
        }
        if (!"wa".equals(logDtoCreateLogDtoByName.getLogType()) && !HandlerC25494c.m104260a().m104266a(logDtoCreateLogDtoByName.getLogType(), file.length())) {
            return true;
        }
        return false;
    }
}
