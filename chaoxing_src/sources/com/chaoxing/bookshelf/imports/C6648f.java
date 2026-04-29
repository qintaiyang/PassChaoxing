package com.chaoxing.bookshelf.imports;

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6648f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.f$a */
    public class a implements Comparator<File> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File f12, File f22) {
            boolean zIsDirectory = f12.isDirectory();
            boolean zIsDirectory2 = f22.isDirectory();
            if (zIsDirectory && !zIsDirectory2) {
                return -1;
            }
            if (!zIsDirectory && zIsDirectory2) {
                return 1;
            }
            return f22.getPath().compareToIgnoreCase(f12.getPath());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.f$b */
    public class b implements Comparator<File> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File f12, File f22) {
            boolean zIsDirectory = f12.isDirectory();
            boolean zIsDirectory2 = f22.isDirectory();
            if (zIsDirectory && !zIsDirectory2) {
                return -1;
            }
            if (!zIsDirectory && zIsDirectory2) {
                return 1;
            }
            return f12.getPath().compareToIgnoreCase(f22.getPath());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.f$c */
    public class c implements Comparator<File> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File f12, File f22) {
            try {
                boolean zIsDirectory = f12.isDirectory();
                boolean zIsDirectory2 = f22.isDirectory();
                if (zIsDirectory && !zIsDirectory2) {
                    return -1;
                }
                if (!zIsDirectory && zIsDirectory2) {
                    return 1;
                }
                if (f12.lastModified() > f22.lastModified()) {
                    return -1;
                }
                return f12.lastModified() < f22.lastModified() ? 1 : 0;
            } catch (Exception e11) {
                e11.printStackTrace();
                return 0;
            }
        }

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.f$d */
    public class d implements Comparator<File> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File f12, File f22) {
            try {
                boolean zIsDirectory = f12.isDirectory();
                boolean zIsDirectory2 = f22.isDirectory();
                if (zIsDirectory && !zIsDirectory2) {
                    return -1;
                }
                if ((zIsDirectory || !zIsDirectory2) && f12.lastModified() <= f22.lastModified()) {
                    return f12.lastModified() < f22.lastModified() ? -1 : 0;
                }
                return 1;
            } catch (Exception e11) {
                e11.printStackTrace();
                return 0;
            }
        }

        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.f$e */
    public class e implements Comparator<File> {
        public e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File f12, File f22) {
            boolean zIsDirectory = f12.isDirectory();
            boolean zIsDirectory2 = f22.isDirectory();
            if (zIsDirectory && !zIsDirectory2) {
                return -1;
            }
            if (!zIsDirectory && zIsDirectory2) {
                return 1;
            }
            if (zIsDirectory) {
                return f12.compareTo(f22);
            }
            String strM24128j = C6649g.m24128j(f12.getName());
            String strM24128j2 = C6649g.m24128j(f22.getName());
            if (strM24128j == null) {
                return -1;
            }
            if (strM24128j2 == null) {
                return 1;
            }
            return strM24128j2.compareTo(strM24128j);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.f$f */
    public class f implements Comparator<File> {
        public f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File f12, File f22) {
            boolean zIsDirectory = f12.isDirectory();
            boolean zIsDirectory2 = f22.isDirectory();
            if (zIsDirectory && !zIsDirectory2) {
                return -1;
            }
            if (!zIsDirectory && zIsDirectory2) {
                return 1;
            }
            if (zIsDirectory) {
                return f12.compareTo(f22);
            }
            String strM24128j = C6649g.m24128j(f12.getName());
            String strM24128j2 = C6649g.m24128j(f22.getName());
            if (strM24128j == null) {
                return -1;
            }
            if (strM24128j2 == null) {
                return 1;
            }
            return strM24128j.compareTo(strM24128j2);
        }
    }

    /* renamed from: a */
    public Comparator<File> m24115a() {
        return new a();
    }

    /* renamed from: b */
    public Comparator<File> m24116b() {
        return new b();
    }

    /* renamed from: c */
    public Comparator<File> m24117c() {
        return new c();
    }

    /* renamed from: d */
    public Comparator<File> m24118d() {
        return new d();
    }

    /* renamed from: e */
    public Comparator<File> m24119e() {
        return new e();
    }

    /* renamed from: f */
    public Comparator<File> m24120f() {
        return new f();
    }
}
