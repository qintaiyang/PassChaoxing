package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.C32170ax;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.da */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31950da {

    /* renamed from: a */
    private static String f122262a = "/MiPushLog";

    /* renamed from: a */
    private int f122263a;

    /* renamed from: a */
    private boolean f122266a;

    /* renamed from: b */
    private String f122268b;

    /* renamed from: c */
    private String f122269c;

    /* renamed from: a */
    @SuppressLint({"SimpleDateFormat"})
    private final SimpleDateFormat f122264a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: b */
    private int f122267b = 2097152;

    /* renamed from: a */
    private ArrayList<File> f122265a = new ArrayList<>();

    /* renamed from: a */
    public C31950da m129138a(Date date, Date date2) {
        if (date.after(date2)) {
            this.f122268b = this.f122264a.format(date2);
            this.f122269c = this.f122264a.format(date);
            return this;
        }
        this.f122268b = this.f122264a.format(date);
        this.f122269c = this.f122264a.format(date2);
        return this;
    }

    /* renamed from: a */
    public void m129140a(int i11) {
        if (i11 != 0) {
            this.f122267b = i11;
        }
    }

    /* renamed from: a */
    public C31950da m129137a(File file) {
        if (file.exists()) {
            this.f122265a.add(file);
        }
        return this;
    }

    /* renamed from: a */
    private void m129135a(BufferedReader bufferedReader, BufferedWriter bufferedWriter, Pattern pattern) throws IOException {
        char[] cArr = new char[4096];
        int i11 = bufferedReader.read(cArr);
        boolean z11 = false;
        while (i11 != -1 && !z11) {
            String str = new String(cArr, 0, i11);
            Matcher matcher = pattern.matcher(str);
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i12 >= i11 || !matcher.find(i12)) {
                    break;
                }
                int iStart = matcher.start();
                String strSubstring = str.substring(iStart, this.f122268b.length() + iStart);
                if (!this.f122266a) {
                    if (strSubstring.compareTo(this.f122268b) >= 0) {
                        this.f122266a = true;
                        i13 = iStart;
                    }
                } else if (strSubstring.compareTo(this.f122269c) > 0) {
                    i11 = iStart;
                    z11 = true;
                    break;
                }
                int iIndexOf = str.indexOf(10, iStart);
                if (iIndexOf == -1) {
                    iIndexOf = this.f122268b.length();
                }
                i12 = iStart + iIndexOf;
            }
            if (this.f122266a) {
                int i14 = i11 - i13;
                this.f122263a += i14;
                if (z11) {
                    bufferedWriter.write(cArr, i13, i14);
                    return;
                } else {
                    bufferedWriter.write(cArr, i13, i14);
                    if (this.f122263a > this.f122267b) {
                        return;
                    }
                }
            }
            i11 = bufferedReader.read(cArr);
        }
    }

    /* renamed from: a */
    private void m129136a(File file) throws Throwable {
        BufferedReader bufferedReader;
        Pattern patternCompile = Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
        BufferedReader bufferedReader2 = null;
        try {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
                try {
                    bufferedWriter.write("model :" + C32098k.m130575a() + "; os :" + Build.VERSION.INCREMENTAL + "; uid :" + C32170ax.m130900a() + "; lng :" + Locale.getDefault().toString() + "; sdk :48; andver :" + Build.VERSION.SDK_INT + "\n");
                    this.f122263a = 0;
                    Iterator<File> it = this.f122265a.iterator();
                    while (it.hasNext()) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(it.next())));
                        try {
                            m129135a(bufferedReader, bufferedWriter, patternCompile);
                            bufferedReader.close();
                            bufferedReader2 = bufferedReader;
                        } catch (FileNotFoundException e11) {
                            e = e11;
                            bufferedReader2 = bufferedWriter;
                            AbstractC31818b.m128239c("LOG: filter error = " + e.getMessage());
                            C32217w.m131249a(bufferedReader2);
                            C32217w.m131249a(bufferedReader);
                            return;
                        } catch (IOException e12) {
                            e = e12;
                            bufferedReader2 = bufferedWriter;
                            AbstractC31818b.m128239c("LOG: filter error = " + e.getMessage());
                            C32217w.m131249a(bufferedReader2);
                            C32217w.m131249a(bufferedReader);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedWriter;
                            C32217w.m131249a(bufferedReader2);
                            C32217w.m131249a(bufferedReader);
                            throw th;
                        }
                    }
                    bufferedWriter.write(C31929cg.m128947a().m128970c());
                    C32217w.m131249a(bufferedWriter);
                    C32217w.m131249a(bufferedReader2);
                } catch (FileNotFoundException e13) {
                    e = e13;
                    bufferedReader = bufferedReader2;
                } catch (IOException e14) {
                    e = e14;
                    bufferedReader = bufferedReader2;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = bufferedReader2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (FileNotFoundException e15) {
            e = e15;
            bufferedReader = null;
        } catch (IOException e16) {
            e = e16;
            bufferedReader = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
        }
    }

    /* renamed from: a */
    public File m129139a(Context context, Date date, Date date2, File file) throws Throwable {
        File fileM129126a;
        if ("com.xiaomi.xmsf".equalsIgnoreCase(context.getPackageName())) {
            fileM129126a = C31948cz.m129126a(context);
            if (fileM129126a == null) {
                return null;
            }
            m129137a(new File(fileM129126a, "xmsf.log.1"));
            m129137a(new File(fileM129126a, "xmsf.log"));
        } else {
            File file2 = new File(context.getFilesDir() + f122262a);
            if (!C32216v.m131247a(file2)) {
                return null;
            }
            m129137a(new File(file2, "log0.txt"));
            m129137a(new File(file2, "log1.txt"));
            fileM129126a = file2;
        }
        if (!fileM129126a.isDirectory()) {
            return null;
        }
        File file3 = new File(file, date.getTime() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + date2.getTime() + ".zip");
        if (file3.exists()) {
            return null;
        }
        m129138a(date, date2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file4 = new File(file, "log.txt");
        m129136a(file4);
        AbstractC31818b.m128239c("LOG: filter cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (file4.exists()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C32217w.m131250a(file3, file4);
            AbstractC31818b.m128239c("LOG: zip cost = " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            file4.delete();
            if (file3.exists()) {
                return file3;
            }
        }
        return null;
    }
}
