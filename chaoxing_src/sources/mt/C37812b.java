package mt;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p501d1.C32365n;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37812b {

    /* renamed from: h */
    public static final String f139585h = "b";

    /* renamed from: i */
    public static final long f139586i = 1048576;

    /* renamed from: j */
    public static final String f139587j = "len";

    /* renamed from: k */
    public static final String f139588k = "offset";

    /* renamed from: l */
    public static final long f139589l = 52428800;

    /* renamed from: m */
    public static volatile C37812b f139590m;

    /* renamed from: a */
    public long f139591a;

    /* renamed from: b */
    public long f139592b;

    /* renamed from: c */
    public long f139593c;

    /* renamed from: d */
    public long f139594d;

    /* renamed from: e */
    public long f139595e;

    /* renamed from: f */
    public long f139596f;

    /* renamed from: g */
    public boolean f139597g;

    /* renamed from: f */
    public final JSONArray m155553f(RandomAccessFile sourceRaf, File sourceFile) throws Exception {
        long filePointer;
        int i11 = 5;
        byte[] bArr = new byte[5];
        sourceRaf.seek(sourceFile.length() - 5);
        while (true) {
            if (sourceRaf.read(bArr) <= 0) {
                filePointer = 0;
                break;
            }
            String str = new String(bArr);
            if (str.equalsIgnoreCase("SSCVT")) {
                filePointer = sourceRaf.getFilePointer();
                sourceRaf.seek(filePointer);
                break;
            }
            if (str.equalsIgnoreCase("SSCVE")) {
                sourceRaf.getFilePointer();
            }
            i11++;
            sourceRaf.seek(sourceFile.length() - i11);
        }
        byte[] bArr2 = new byte[(int) ((sourceFile.length() - 13) - filePointer)];
        sourceRaf.read(bArr2);
        String str2 = new String(C37811a.m155541f(bArr2));
        C6335d.m22919d().mo22907e("FileEnDe indexDe= ", str2);
        JSONArray jSONArray = new JSONArray(new JSONObject(str2).getString("index"));
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i12);
            if (i12 == 0) {
                this.f139591a = jSONObject.getLong(f139587j);
                this.f139594d = jSONObject.getLong("offset");
            } else if (i12 == 1) {
                this.f139592b = jSONObject.getLong(f139587j);
                this.f139595e = jSONObject.getLong("offset");
            } else if (i12 == 2) {
                this.f139593c = jSONObject.getLong(f139587j);
                this.f139596f = jSONObject.getLong("offset");
            }
        }
        return jSONArray;
    }

    /* renamed from: g */
    public static C37812b m155547g() {
        if (f139590m == null) {
            synchronized (C37812b.class) {
                try {
                    if (f139590m == null) {
                        f139590m = new C37812b();
                    }
                } finally {
                }
            }
        }
        return f139590m;
    }

    /* renamed from: b */
    public final JSONObject m155549b(long offset, long length) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("offset", offset);
        jSONObject.put(f139587j, length);
        return jSONObject;
    }

    /* renamed from: c */
    public String m155550c(Context context, String filePath) throws IOException {
        try {
            File file = new File(filePath);
            File file2 = new File(C39258a.m159705g(context, C39258a.f142641e, new String[0]).getDirectory(), C37816f.f139619l);
            File directory = C39258a.m159705g(context, C39258a.f142641e, new String[0]).getDirectory();
            if (!directory.exists()) {
                directory.mkdirs();
            }
            if (!file2.exists()) {
                file2.createNewFile();
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            if (m155553f(randomAccessFile, file).length() > 1) {
                randomAccessFile.seek(this.f139594d);
                long j11 = this.f139591a;
                byte[] bArr = new byte[(int) j11];
                long j12 = randomAccessFile.read(bArr, 0, (int) j11);
                byte[] bArrM155536a = C37811a.m155536a(bArr);
                randomAccessFile2.write(bArrM155536a);
                long length = bArrM155536a.length;
                long j13 = this.f139595e - j12;
                byte[] bArrM155548a = m155548a(j13);
                long length2 = bArrM155548a.length;
                if (j13 > length2) {
                    j13 = length2;
                }
                randomAccessFile2.seek(length);
                while (j12 < this.f139595e) {
                    long j14 = randomAccessFile.read(bArrM155548a, 0, (int) j13);
                    if (j14 <= 0) {
                        break;
                    }
                    randomAccessFile2.write(bArrM155548a);
                    j12 += j14;
                    length += j14;
                    j13 = this.f139595e - j12;
                    bArrM155548a = m155548a(j13);
                    long length3 = bArrM155548a.length;
                    randomAccessFile2.seek(length);
                    if (j13 > length3) {
                        j13 = length3;
                    }
                }
                byte[] bArr2 = new byte[(int) this.f139592b];
                long j15 = randomAccessFile.read(bArr2);
                byte[] bArrM155536a2 = C37811a.m155536a(bArr2);
                randomAccessFile2.seek(length);
                randomAccessFile2.write(bArrM155536a2);
                long j16 = j12 + j15;
                long length4 = length + bArrM155536a2.length;
                long j17 = this.f139596f - j16;
                byte[] bArrM155548a2 = m155548a(j17);
                long length5 = bArrM155548a2.length;
                if (j17 > length5) {
                    j17 = length5;
                }
                randomAccessFile2.seek(length4);
                while (j16 < this.f139596f) {
                    long j18 = randomAccessFile.read(bArrM155548a2, 0, (int) j17);
                    if (j18 <= 0) {
                        break;
                    }
                    randomAccessFile2.write(bArrM155548a2);
                    j16 += j18;
                    length4 += j18;
                    j17 = this.f139596f - j16;
                    bArrM155548a2 = m155548a(j17);
                    long length6 = bArrM155548a2.length;
                    randomAccessFile2.seek(length4);
                    if (j17 > length6) {
                        j17 = length6;
                    }
                }
                byte[] bArr3 = new byte[(int) this.f139593c];
                randomAccessFile.read(bArr3);
                byte[] bArrM155536a3 = C37811a.m155536a(bArr3);
                randomAccessFile2.seek(length4);
                randomAccessFile2.write(bArrM155536a3);
            } else {
                randomAccessFile.seek(this.f139594d);
                long j19 = this.f139591a;
                byte[] bArr4 = new byte[(int) j19];
                randomAccessFile.read(bArr4, 0, (int) j19);
                randomAccessFile2.write(C37811a.m155536a(bArr4));
            }
            randomAccessFile.close();
            randomAccessFile2.close();
            return file2.getAbsolutePath();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f139585h, (String) null, e11);
            return "";
        }
    }

    /* renamed from: e */
    public void m155552e(Context context, String filePath) throws IOException {
        long j11;
        try {
            File file = new File(filePath);
            String strSubstring = filePath.substring(filePath.lastIndexOf("/"));
            File file2 = new File(C39258a.m159705g(context, C39258a.f142641e, new String[0]).getDirectory(), strSubstring + ".tmp");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            if (file.length() > 2097152) {
                byte[] bArr = new byte[524288];
                long j12 = randomAccessFile.read(bArr, 0, 524288);
                byte[] bArrM155542g = C37811a.m155542g(bArr);
                randomAccessFile2.write(bArrM155542g);
                long j13 = j12;
                long length = bArrM155542g.length;
                this.f139591a = length;
                long length2 = (file.length() / 2) - 524288;
                long j14 = length2 - j13;
                byte[] bArrM155548a = m155548a(j14);
                long j15 = j14;
                long length3 = bArrM155548a.length;
                if (j15 > length3) {
                    j15 = length3;
                }
                randomAccessFile2.seek(length);
                while (true) {
                    long j16 = j15;
                    j11 = length3;
                    if (j13 >= length2) {
                        break;
                    }
                    long j17 = randomAccessFile.read(bArrM155548a, 0, (int) j16);
                    if (j17 <= 0) {
                        break;
                    }
                    randomAccessFile2.write(bArrM155548a);
                    j13 += j17;
                    length += j17;
                    long j18 = length2 - j13;
                    bArrM155548a = m155548a(j18);
                    j15 = j18;
                    length3 = bArrM155548a.length;
                    randomAccessFile2.seek(length);
                    if (j15 > length3) {
                        j15 = length3;
                    }
                }
                this.f139595e = length;
                byte[] bArr2 = new byte[1048576];
                long j19 = length;
                long j21 = randomAccessFile.read(bArr2, 0, 1048576);
                byte[] bArrM155542g2 = C37811a.m155542g(bArr2);
                randomAccessFile2.seek(this.f139595e);
                randomAccessFile2.write(bArrM155542g2);
                long j22 = j13 + j21;
                long length4 = j19 + bArrM155542g2.length;
                this.f139592b = bArrM155542g2.length;
                long length5 = file.length() - j11;
                long j23 = length5 - j22;
                byte[] bArrM155548a2 = m155548a(j23);
                long length6 = bArrM155548a2.length;
                if (j23 <= length6) {
                    length6 = j23;
                }
                randomAccessFile2.seek(length4);
                while (j22 < length5) {
                    long j24 = randomAccessFile.read(bArrM155548a2, 0, (int) length6);
                    if (j24 <= 0) {
                        break;
                    }
                    randomAccessFile2.write(bArrM155548a2);
                    j22 += j24;
                    length4 += j24;
                    long j25 = length5 - j22;
                    bArrM155548a2 = m155548a(j25);
                    length6 = bArrM155548a2.length;
                    randomAccessFile2.seek(length4);
                    if (j25 <= length6) {
                        length6 = j25;
                    }
                }
                this.f139596f = length4;
                randomAccessFile.read(bArr, 0, 524288);
                byte[] bArrM155542g3 = C37811a.m155542g(bArr);
                randomAccessFile2.seek(this.f139596f);
                randomAccessFile2.write(bArrM155542g3);
                long length7 = length4 + bArrM155542g3.length;
                this.f139593c = bArrM155542g3.length;
                JSONObject jSONObjectM155549b = m155549b(this.f139594d, this.f139591a);
                JSONObject jSONObjectM155549b2 = m155549b(this.f139595e, this.f139592b);
                JSONObject jSONObjectM155549b3 = m155549b(this.f139596f, this.f139593c);
                byte[] bytes = "SSCVT".getBytes();
                randomAccessFile2.seek(length7);
                randomAccessFile2.write(bytes);
                long length8 = length7 + bytes.length;
                randomAccessFile2.seek(length8);
                byte[] bArrM155545j = C37811a.m155545j(("{\"index\":[" + jSONObjectM155549b.toString() + "," + jSONObjectM155549b2.toString() + "," + jSONObjectM155549b3.toString() + "]}").getBytes());
                randomAccessFile2.write(bArrM155545j);
                randomAccessFile2.seek(length8 + ((long) bArrM155545j.length));
                randomAccessFile2.write("[type=0]SSCVE".getBytes());
            } else {
                int length9 = (int) file.length();
                byte[] bArr3 = new byte[length9];
                randomAccessFile.read(bArr3, 0, length9);
                byte[] bArrM155542g4 = C37811a.m155542g(bArr3);
                randomAccessFile2.write(bArrM155542g4);
                long length10 = bArrM155542g4.length;
                long length11 = bArrM155542g4.length;
                this.f139591a = length11;
                JSONObject jSONObjectM155549b4 = m155549b(this.f139594d, length11);
                byte[] bytes2 = "SSCVT".getBytes();
                randomAccessFile2.seek(length10);
                randomAccessFile2.write(bytes2);
                long length12 = length10 + bytes2.length;
                randomAccessFile2.seek(length12);
                byte[] bArrM155545j2 = C37811a.m155545j(("{\"index\":[" + jSONObjectM155549b4.toString() + "]}").getBytes());
                randomAccessFile2.write(bArrM155545j2);
                randomAccessFile2.seek(length12 + ((long) bArrM155545j2.length));
                randomAccessFile2.write("[type=0]SSCVE".getBytes());
            }
            file2.renameTo(file);
            randomAccessFile.close();
            randomAccessFile2.close();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f139585h, (String) null, e11);
        }
    }

    /* renamed from: h */
    public boolean m155554h(String filePath) throws IOException {
        File file = new File(filePath);
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                byte[] bArr = new byte[5];
                randomAccessFile.seek(file.length() - 5);
                randomAccessFile.read(bArr);
                this.f139597g = new String(bArr).equalsIgnoreCase("SSCVE");
                randomAccessFile.close();
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(f139585h, (String) null, e11);
                return this.f139597g;
            }
        }
        return this.f139597g;
    }

    /* renamed from: a */
    public final byte[] m155548a(long byteCount) {
        if (byteCount > 52428800) {
            long j11 = byteCount / 1048576;
            if (j11 > 100) {
                return new byte[C32365n.f125050T];
            }
            if (j11 > 10) {
                return new byte[10485760];
            }
            if (j11 > 5) {
                return new byte[5242880];
            }
            return null;
        }
        if (byteCount > C28841g.f108546e) {
            return new byte[1048576];
        }
        return new byte[524288];
    }

    /* renamed from: d */
    public void m155551d(String filePath) {
        if (!C26117w.m106867s(filePath)) {
            File file = new File(filePath);
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
