package top.zibin.luban;

import android.graphics.BitmapFactory;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
enum Checker {
    SINGLE;

    private static final String GIF = ".gif";
    private static final String JPEG = ".jpeg";
    private static final String JPG = ".jpg";
    private static final String PNG = ".png";
    private static final String TAG = "Luban";
    private static final String WEBP = ".webp";
    private static List<String> format;
    private final byte[] JPEG_SIGNATURE = {-1, InterfaceC3877j.a.f7813U, -1};

    private byte[] toByteArray(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                try {
                    int i11 = inputStream.read(bArr, 0, 4096);
                    if (i11 != -1) {
                        byteArrayOutputStream.write(bArr, 0, i11);
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                } finally {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (Exception unused3) {
                byte[] bArr2 = new byte[0];
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
                return bArr2;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getOrientation(InputStream inputStream) {
        return getOrientation(toByteArray(inputStream));
    }

    public boolean isJPG(InputStream inputStream) {
        return isJPG(toByteArray(inputStream));
    }

    public boolean needCompress(int i11, String str) {
        if (i11 <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i11 << 10));
    }

    static {
        ArrayList arrayList = new ArrayList();
        format = arrayList;
        arrayList.add(".jpg");
        format.add(JPEG);
        format.add(PNG);
        format.add(WEBP);
        format.add(GIF);
    }

    private int getOrientation(byte[] bArr) {
        int i11;
        if (bArr == null) {
            return 0;
        }
        int i12 = 0;
        while (i12 + 3 < bArr.length) {
            int i13 = i12 + 1;
            if ((bArr[i12] & 255) == 255) {
                int i14 = bArr[i13] & 255;
                if (i14 != 255) {
                    i13 = i12 + 2;
                    if (i14 != 216 && i14 != 1) {
                        if (i14 != 217 && i14 != 218) {
                            int iPack = pack(bArr, i13, 2, false);
                            if (iPack >= 2 && (i13 = i13 + iPack) <= bArr.length) {
                                if (i14 == 225 && iPack >= 8 && pack(bArr, i12 + 4, 4, false) == 1165519206 && pack(bArr, i12 + 8, 2, false) == 0) {
                                    i12 += 10;
                                    i11 = iPack - 8;
                                    break;
                                }
                            } else {
                                Log.e("Luban", "Invalid length");
                                return 0;
                            }
                        }
                    }
                }
                i12 = i13;
            }
            i12 = i13;
        }
        i11 = 0;
        if (i11 > 8) {
            int iPack2 = pack(bArr, i12, 4, false);
            if (iPack2 != 1229531648 && iPack2 != 1296891946) {
                Log.e("Luban", "Invalid byte order");
                return 0;
            }
            boolean z11 = iPack2 == 1229531648;
            int iPack3 = pack(bArr, i12 + 4, 4, z11) + 2;
            if (iPack3 < 10 || iPack3 > i11) {
                Log.e("Luban", "Invalid offset");
                return 0;
            }
            int i15 = i12 + iPack3;
            int i16 = i11 - iPack3;
            int iPack4 = pack(bArr, i15 - 2, 2, z11);
            while (true) {
                int i17 = iPack4 - 1;
                if (iPack4 <= 0 || i16 < 12) {
                    break;
                }
                if (pack(bArr, i15, 2, z11) == 274) {
                    int iPack5 = pack(bArr, i15 + 8, 2, z11);
                    if (iPack5 == 1) {
                        return 0;
                    }
                    if (iPack5 == 3) {
                        return 180;
                    }
                    if (iPack5 == 6) {
                        return 90;
                    }
                    if (iPack5 == 8) {
                        return 270;
                    }
                    Log.e("Luban", "Unsupported orientation");
                    return 0;
                }
                i15 += 12;
                i16 -= 12;
                iPack4 = i17;
            }
        }
        Log.e("Luban", "Orientation not found");
        return 0;
    }

    private boolean isJPG(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    private int pack(byte[] bArr, int i11, int i12, boolean z11) {
        int i13;
        if (z11) {
            i11 += i12 - 1;
            i13 = -1;
        } else {
            i13 = 1;
        }
        int i14 = 0;
        while (true) {
            int i15 = i12 - 1;
            if (i12 <= 0) {
                return i14;
            }
            i14 = (bArr[i11] & 255) | (i14 << 8);
            i11 += i13;
            i12 = i15;
        }
    }

    public String extSuffix(InterfaceC40333d interfaceC40333d) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeStream(interfaceC40333d.open(), null, options);
            return options.outMimeType.replace("image/", C3734b.f7400h);
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    Checker() {
    }
}
