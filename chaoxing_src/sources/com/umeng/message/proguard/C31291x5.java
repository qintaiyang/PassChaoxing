package com.umeng.message.proguard;

import com.liulishuo.okdownload.core.download.C28841g;
import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31291x5 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        if (file.isDirectory() || file.length() > C28841g.f108546e) {
            return false;
        }
        String name = file.getName();
        if (!name.endsWith(".log") && !name.endsWith(".bak")) {
            return false;
        }
        return true;
    }
}
