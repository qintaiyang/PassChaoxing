package com.chaoxing.android.util;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.FileInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6511a {
    /* JADX WARN: Removed duplicated region for block: B:60:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    @Nullable
    @WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m23588a(@NonNull Context context, @NonNull Uri uri) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                if (statSize > 0) {
                    int i11 = (int) statSize;
                    byte[] bArr = new byte[i11];
                    fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        try {
                            fileInputStream.read(bArr, 0, i11);
                            byte[] bArrEncode = Base64.encode(bArr, 0);
                            try {
                                fileInputStream.close();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                            return bArrEncode;
                        } catch (Exception e13) {
                            e = e13;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            }
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            throw th;
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th;
                        } catch (Exception e16) {
                            e16.printStackTrace();
                            throw th;
                        }
                    }
                }
            } catch (Exception e17) {
                e = e17;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (fileInputStream2 != null) {
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                }
            }
        } catch (Exception e18) {
            e = e18;
            parcelFileDescriptorOpenFileDescriptor = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        try {
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (Exception e19) {
            e19.printStackTrace();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    @Nullable
    @WorkerThread
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m23589b(@NonNull Context context, @NonNull Uri uri) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                if (statSize > 0) {
                    int i11 = (int) statSize;
                    byte[] bArr = new byte[i11];
                    fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        try {
                            fileInputStream.read(bArr, 0, i11);
                            String strEncodeToString = Base64.encodeToString(bArr, 0);
                            try {
                                fileInputStream.close();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                            return strEncodeToString;
                        } catch (Exception e13) {
                            e = e13;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            }
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            throw th;
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th;
                        } catch (Exception e16) {
                            e16.printStackTrace();
                            throw th;
                        }
                    }
                }
            } catch (Exception e17) {
                e = e17;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (fileInputStream2 != null) {
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                }
            }
        } catch (Exception e18) {
            e = e18;
            parcelFileDescriptorOpenFileDescriptor = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        try {
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (Exception e19) {
            e19.printStackTrace();
        }
        return null;
    }
}
