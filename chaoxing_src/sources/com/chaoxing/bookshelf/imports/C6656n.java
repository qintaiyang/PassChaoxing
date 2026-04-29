package com.chaoxing.bookshelf.imports;

import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6656n implements FileFilter {

    /* renamed from: a */
    public long f20690a = 52428800;

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (file.isFile() && file.length() < this.f20690a) {
            if (C6644b.m24094c(file) || C6644b.m24097f(file) || C6644b.m24095d(file)) {
                return true;
            }
            if (C6644b.m24098g(file) && file.length() > 51200) {
                return true;
            }
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        return false;
    }
}
