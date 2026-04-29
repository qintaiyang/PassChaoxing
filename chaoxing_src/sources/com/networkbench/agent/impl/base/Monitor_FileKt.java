package com.networkbench.agent.impl.base;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.C35492a;
import kotlin.p721io.C35493b;
import kotlin.p721io.C35629t;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36665e;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_FileKt {
    public static final int ZIP_FULL_PATH_NAME = 0;
    public static final int ZIP_LAST_PATH_NAME = -1;

    public static final void zipTo(@NotNull File zipTo, @NotNull File zipFile, int i11) {
        C35645f0.m144276p(zipTo, "$this$zipTo");
        C35645f0.m144276p(zipFile, "zipFile");
        if (zipTo.isFile()) {
            ArrayList arrayListM142557t = C35381h0.m142557t(zipTo);
            String absolutePath = zipFile.getAbsolutePath();
            C35645f0.m144275o(absolutePath, "zipFile.absolutePath");
            zipTo(arrayListM142557t, absolutePath, i11);
            return;
        }
        if (zipTo.isDirectory()) {
            ArrayList arrayList = new ArrayList();
            buildSrcFileList(zipTo, arrayList);
            String absolutePath2 = zipFile.getAbsolutePath();
            C35645f0.m144275o(absolutePath2, "zipFile.absolutePath");
            zipTo(arrayList, absolutePath2, i11);
        }
    }

    public static /* synthetic */ void zipTo$default(File file, File file2, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        zipTo(file, file2, i11);
    }

    @Nullable
    public static final String readFirstLine(@NotNull File readFirstLine) {
        C35645f0.m144276p(readFirstLine, "$this$readFirstLine");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(readFirstLine), C36665e.f136435b), 8192);
        try {
            String str = (String) SequencesKt___SequencesKt.m149436i1(C35629t.m144197i(bufferedReader));
            C35493b.m143717a(bufferedReader, null);
            return str;
        } finally {
        }
    }

    public static /* synthetic */ void zipTo$default(List list, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        zipTo((List<? extends File>) list, str, i11);
    }

    private static final void buildSrcFileList(File file, List<File> list) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            C35645f0.m144275o(file2, "file");
            if (file2.isDirectory()) {
                buildSrcFileList(file2, list);
            } else if (file2.isFile()) {
                list.add(file2);
            }
        }
    }

    public static final void zipTo(@NotNull List<? extends File> zipTo, @NotNull String zipFilePath, int i11) {
        ZipEntry zipEntry;
        C35645f0.m144276p(zipTo, "$this$zipTo");
        C35645f0.m144276p(zipFilePath, "zipFilePath");
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(zipFilePath));
        try {
            for (File file : zipTo) {
                String filePath = file.getAbsolutePath();
                if (i11 == -1) {
                    C35645f0.m144275o(filePath, "filePath");
                    int iM150152Y3 = C36680l0.m150152Y3(filePath, "/", 0, false, 6, null) + 1;
                    if (filePath == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring = filePath.substring(iM150152Y3);
                    C35645f0.m144275o(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    zipEntry = new ZipEntry(strSubstring);
                } else {
                    zipEntry = new ZipEntry(filePath);
                }
                zipOutputStream.putNextEntry(zipEntry);
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    C35492a.m143699l(fileInputStream, zipOutputStream, 0, 2, null);
                    C35493b.m143717a(fileInputStream, null);
                } finally {
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(zipOutputStream, null);
        } finally {
        }
    }
}
