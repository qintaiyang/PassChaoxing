package com.umeng.message.proguard;

import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31310z2 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        if (System.currentTimeMillis() - file.lastModified() > 86400000) {
            return true;
        }
        return false;
    }
}
