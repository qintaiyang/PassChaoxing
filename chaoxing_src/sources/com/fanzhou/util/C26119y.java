package com.fanzhou.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.Process;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5573e;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.chat.util.C10021j;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.secrets.Keys;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.google.gson.JsonSyntaxException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import l30.C37317b;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.apache.http.NameValuePair;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.HttpHostConnectException;
import p1135yv.C41774a;
import p1135yv.C41783j;
import p1144z3.InterfaceC41863p;
import p620ha.C33617e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26119y {

    /* renamed from: a */
    public static final String f100252a = "4faa8662c59590c6f43ae9fe5b002b42";

    /* renamed from: b */
    public static final String f100253b = "Z(AfY@XS";

    /* renamed from: c */
    public static final String f100254c = "L(AfY@DE";

    /* renamed from: d */
    public static final String f100255d = "de2ffb63dea8a76f056756e174f68bad";

    /* renamed from: e */
    public static boolean f100256e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.y$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f100257a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.util.y$a$a, reason: collision with other inner class name */
        public class RunnableC42202a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$loadedImage;

            public RunnableC42202a(final Bitmap val$loadedImage) {
                this.val$loadedImage = val$loadedImage;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26119y.m106935m0(this.val$loadedImage, a.this.f100257a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$imagePath) {
            this.f100257a = val$imagePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, final Bitmap loadedImage) {
            if (C26117w.m106865q(this.f100257a) || new File(this.f100257a).exists()) {
                return;
            }
            new Thread(new RunnableC42202a(loadedImage)).start();
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
            if (C26117w.m106865q(this.f100257a)) {
                return;
            }
            File file = new File(this.f100257a);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.y$b */
    public class b implements InterfaceC5575g<Bitmap> {

        /* renamed from: a */
        public final /* synthetic */ Context f100258a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5575g f100259b;

        public b(final Context val$appContext, final InterfaceC5575g val$listener) {
            this.f100258a = val$appContext;
            this.f100259b = val$listener;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(Bitmap resource, Object model, InterfaceC41863p<Bitmap> target, DataSource dataSource, boolean isFirstResource) {
            InterfaceC5575g interfaceC5575g = this.f100259b;
            if (interfaceC5575g == null) {
                return false;
            }
            interfaceC5575g.mo18348a(resource, model, target, dataSource, isFirstResource);
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<Bitmap> target, boolean isFirstResource) {
            if (e11 != null && e11.getMessage() != null && e11.getMessage().contains("File unsuitable for memory mapping")) {
                C26119y.m106914c(this.f100258a);
            }
            InterfaceC5575g interfaceC5575g = this.f100259b;
            if (interfaceC5575g == null) {
                return false;
            }
            interfaceC5575g.mo18349c(e11, model, target, isFirstResource);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.y$c */
    public class c implements InterfaceC5575g<Bitmap> {

        /* renamed from: a */
        public final /* synthetic */ Context f100260a;

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(Bitmap resource, Object model, InterfaceC41863p<Bitmap> target, DataSource dataSource, boolean isFirstResource) {
            return false;
        }

        public c(final Context val$appContext) {
            this.f100260a = val$appContext;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<Bitmap> target, boolean isFirstResource) {
            if (e11 == null || e11.getMessage() == null || !e11.getMessage().contains("File unsuitable for memory mapping")) {
                return false;
            }
            C26119y.m106914c(this.f100260a);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.util.y$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public d(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                file = new File(this.val$context.getCacheDir(), "image_manager_disk_cache");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (!file.exists()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.length() == 0) {
                    try {
                        file2.delete();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e0 */
    public static boolean m106919e0(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return activity.isDestroyed() || activity.isFinishing();
    }

    /* renamed from: l0 */
    public static boolean m106933l0(Bitmap bitmap, String filePath, Bitmap.CompressFormat format, int quality) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null || C26117w.m106865q(filePath)) {
            return false;
        }
        File file = new File(filePath);
        if (quality <= 0 || quality > 100) {
            quality = 100;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.getAbsoluteFile().exists()) {
            parentFile.mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(format, quality, fileOutputStream);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e12) {
                e12.printStackTrace();
                return true;
            }
        } catch (Exception e13) {
            e = e13;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: n0 */
    public static boolean m106937n0(Bitmap bitmap, String filePath, int quality) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null || C26117w.m106865q(filePath) || filePath.startsWith("file://")) {
            return false;
        }
        File file = new File(filePath);
        if (quality <= 0 || quality > 100) {
            quality = 100;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.getAbsoluteFile().exists()) {
            parentFile.mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                file.createNewFile();
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, quality, fileOutputStream);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e12) {
                e12.printStackTrace();
                return true;
            }
        } catch (Exception e13) {
            e = e13;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: p */
    public static void m106940p(Context context, String imageUrl, ImageView ivImage) {
        m106948t(context, imageUrl, ivImage, 0, 0, 0, 0, true);
    }

    /* renamed from: q */
    public static void m106942q(Context context, String imageUrl, ImageView ivImage, int placeholder) {
        m106948t(context, imageUrl, ivImage, placeholder, placeholder, 0, 0, true);
    }

    /* renamed from: q0 */
    public static void m106943q0(C25836a imageLoader, ImageView ivImage, String imageUrl) {
        m106945r0(imageLoader, ivImage, imageUrl, 0);
    }

    /* renamed from: r */
    public static void m106944r(Context context, String imageUrl, ImageView ivImage, int placeholder, final int error) {
        m106948t(context, imageUrl, ivImage, placeholder, error, 0, 0, true);
    }

    /* renamed from: r0 */
    public static void m106945r0(C25836a imageLoader, ImageView ivImage, String imageUrl, int defaultImage) {
        m106947s0(imageLoader, ivImage, imageUrl, defaultImage, 0);
    }

    /* renamed from: s */
    public static void m106946s(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height) {
        m106948t(context, imageUrl, ivImage, placeholder, error, width, height, true);
    }

    /* renamed from: s0 */
    public static void m106947s0(C25836a imageLoader, ImageView ivImage, String imageUrl, int defaultImage, int background) {
        m106949t0(imageLoader, ivImage, imageUrl, defaultImage, background, true);
    }

    /* renamed from: v0 */
    public static boolean m106953v0(InputStream zipStream, String outputDirectory) throws IOException {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(zipStream);
            File file = new File(outputDirectory);
            if (!file.exists()) {
                file.mkdir();
            }
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name != null && name.indexOf("../") < 0) {
                    if (nextEntry.isDirectory()) {
                        new File(outputDirectory + File.separator + name.substring(0, name.length() - 1)).mkdir();
                    } else {
                        File file2 = new File(outputDirectory + File.separator + name);
                        file2.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = zipInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i11);
                        }
                        fileOutputStream.close();
                    }
                    nextEntry = zipInputStream.getNextEntry();
                }
            }
            zipInputStream.close();
            return true;
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return false;
        } catch (IOException e12) {
            e12.printStackTrace();
            return false;
        }
    }

    /* renamed from: w */
    public static void m106954w(Context context, String imageUrl, ImageView ivImage) {
        m106884A(context, imageUrl, ivImage, 0, 0, 0, 0, true);
    }

    /* renamed from: x */
    public static void m106955x(Context context, String imageUrl, ImageView ivImage, int placeholder) {
        m106884A(context, imageUrl, ivImage, placeholder, placeholder, 0, 0, true);
    }

    /* renamed from: y */
    public static void m106956y(Context context, String imageUrl, ImageView ivImage, int placeholder, final int error) {
        m106884A(context, imageUrl, ivImage, placeholder, error, 0, 0, true);
    }

    /* renamed from: z */
    public static void m106957z(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height) {
        m106884A(context, imageUrl, ivImage, placeholder, error, width, height, true);
    }

    /* renamed from: A */
    public static void m106884A(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height, boolean cache) {
        C5576h c5576hMo18332v0 = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18257A(error).mo18337y(error).mo18332v0(Integer.MIN_VALUE);
        if (width > 0 && height > 0) {
            c5576hMo18332v0.mo18334w0(width, height);
        }
        if (!cache) {
            c5576hMo18332v0.mo18325s(AbstractC5467h.f16002b).mo18272H0(true);
        }
        m106952v(context, imageUrl, ivImage, c5576hMo18332v0);
    }

    /* renamed from: B */
    public static String m106885B(String data) {
        return m106886C(Keys.INF_ENC_KEY_5b002b42, data);
    }

    /* renamed from: D */
    public static String m106887D(String baseParm) {
        return m106888E(Keys.INF_ENC_KEY_5b002b42, baseParm);
    }

    /* renamed from: E */
    public static String m106888E(String key, String baseParm) throws NoSuchAlgorithmException {
        return baseParm + "&inf_enc=" + C26104j.m106658d(baseParm + "&DESKey=" + key);
    }

    /* renamed from: F */
    public static ActivityManager.RunningTaskInfo m106889F(Context context, String packageName) {
        for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) context.getSystemService("activity")).getRunningTasks(100)) {
            if (runningTaskInfo.topActivity.getPackageName().equals(packageName)) {
                return runningTaskInfo;
            }
        }
        return null;
    }

    /* renamed from: I */
    public static C5576h m106892I(int placeholder, int error) {
        return C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(placeholder).mo18337y(error).mo18332v0(Integer.MIN_VALUE);
    }

    /* renamed from: J */
    public static String m106893J(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
        Throwable th2;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, selection, selectionArgs, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: K */
    public static String m106894K(Context context, Exception e11) {
        return context == null ? "" : e11 == null ? context.getString(C25727R.string.exception_unknown) : UnknownHostException.class.isInstance(e11) ? !m106927i0(context) ? context.getString(C25727R.string.exception_unknown_host) : context.getString(C25727R.string.exception_loading_failed) : SocketTimeoutException.class.isInstance(e11) ? context.getString(C25727R.string.exception_connect_timeout) : HttpHostConnectException.class.isInstance(e11) ? context.getString(C25727R.string.exception_http_host_connect) : ConnectTimeoutException.class.isInstance(e11) ? context.getString(C25727R.string.exception_connect_timeout) : JsonSyntaxException.class.isInstance(e11) ? context.getString(C25727R.string.exception_json_syntax) : IllegalStateException.class.isInstance(e11) ? context.getString(C25727R.string.exception_illegal_state) : NetworkException.class.isInstance(e11) ? e11.getMessage() : context.getString(C25727R.string.exception_loading_failed);
    }

    /* renamed from: L */
    public static String m106895L(Context context, Exception e11) {
        return context == null ? "" : e11 == null ? context.getString(C25727R.string.exception_unknown) : (UnknownHostException.class.isInstance(e11) || HttpHostConnectException.class.isInstance(e11)) ? !m106927i0(context) ? context.getString(C25727R.string.message_no_network) : context.getString(C25727R.string.exception_network_error) : (SocketTimeoutException.class.isInstance(e11) || ConnectTimeoutException.class.isInstance(e11)) ? context.getString(C25727R.string.exception_http_timeout) : JsonSyntaxException.class.isInstance(e11) ? context.getString(C25727R.string.exception_data_json_error) : IllegalStateException.class.isInstance(e11) ? context.getString(C25727R.string.exception_illegal_state) : NullPointerException.class.isInstance(e11) ? context.getString(C25727R.string.exception_null_pointer) : NetworkException.class.isInstance(e11) ? e11.getMessage() : context.getString(C25727R.string.exception_data_get_error);
    }

    /* renamed from: O */
    public static String m106898O(InputStream is2) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is2));
        while (true) {
            try {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        stringBuffer.append(line);
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                        is2.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    throw th2;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
                bufferedReader.close();
            }
        }
        bufferedReader.close();
        is2.close();
        return stringBuffer.toString();
    }

    /* renamed from: P */
    public static String m106899P(String token, List<NameValuePair> params) {
        if (params == null) {
            throw new NullPointerException("param is null ... ");
        }
        if (params.isEmpty()) {
            throw new IllegalStateException("params has no element ... ");
        }
        String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("token=");
        sb2.append(token);
        sb2.append("&_time=");
        sb2.append(System.currentTimeMillis());
        sb2.append("&_c_0_=");
        sb2.append(strReplace);
        for (int i11 = 0; i11 < params.size(); i11++) {
            NameValuePair nameValuePair = params.get(i11);
            String value = nameValuePair.getValue();
            sb2.append("&");
            sb2.append(nameValuePair.getName());
            sb2.append("=");
            if (value != null) {
                try {
                    sb2.append(URLEncoder.encode(value.toString(), "UTF-8"));
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: Q */
    public static String m106900Q(List<NameValuePair> params) {
        return m106899P(Keys.INF_ENC_TOKEN_5b002b42, params);
    }

    /* renamed from: R */
    public static <T> String m106901R(String[] names, T[] values) {
        if (names == null || values == null) {
            throw new NullPointerException("param is null ... ");
        }
        if (names.length <= 0 || values.length <= 0) {
            throw new IllegalStateException("params has no element ... ");
        }
        if (names.length != values.length) {
            throw new IllegalStateException("params length is not equal ... ");
        }
        String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("token=");
        sb2.append(Keys.INF_ENC_TOKEN_5b002b42);
        sb2.append("&_time=");
        sb2.append(System.currentTimeMillis());
        sb2.append("&_c_0_=");
        sb2.append(strReplace);
        for (int i11 = 0; i11 < names.length; i11++) {
            T t11 = values[i11];
            if (t11 != null) {
                try {
                    sb2.append("&");
                    sb2.append(names[i11]);
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(t11.toString(), "UTF-8").replaceAll("\\+", "%20"));
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: S */
    public static String m106902S() {
        return "token=" + Keys.INF_ENC_TOKEN_5b002b42 + "&_time=" + System.currentTimeMillis();
    }

    /* renamed from: a0 */
    public static void m106911a0(Context context, View focusView) {
        if (context == null || focusView == null) {
            return;
        }
        ((InputMethodManager) context.getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(focusView.getWindowToken(), 0);
    }

    /* renamed from: b */
    public static String m106912b(byte[] src) {
        if (src == null || src.length <= 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("");
        for (byte b11 : src) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString().toUpperCase();
    }

    /* renamed from: b0 */
    public static boolean m106913b0(Context context, String packageName) throws SecurityException {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(100);
        if (runningTasks.size() <= 0) {
            return false;
        }
        Iterator<ActivityManager.RunningTaskInfo> it = runningTasks.iterator();
        while (it.hasNext()) {
            if (it.next().baseActivity.getPackageName().equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static void m106914c(Context context) {
        if (f100256e) {
            return;
        }
        f100256e = true;
        new Thread(new d(context)).start();
    }

    /* renamed from: c0 */
    public static boolean m106915c0(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* renamed from: d */
    public static String m106916d(long timeMillis) {
        if (timeMillis <= 0) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - timeMillis;
        if (jCurrentTimeMillis <= 60000) {
            return C6759c.m24570a().getString(C25727R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < 3600000) {
            return (jCurrentTimeMillis / 60000) + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis >= 86400000) {
            return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(timeMillis)).toString()) ? new SimpleDateFormat(C17202j.f61500e).format(new Date(timeMillis)).toString() : new SimpleDateFormat(C37317b.f137893b).format(new Date(timeMillis)).toString();
        }
        return (jCurrentTimeMillis / 3600000) + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_hoursago);
    }

    /* renamed from: d0 */
    public static boolean m106917d0(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* renamed from: e */
    public static String m106918e(long timeMillis) {
        if (timeMillis <= 0) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - timeMillis;
        if (jCurrentTimeMillis <= 60000) {
            return C6759c.m24570a().getString(C25727R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < 3600000) {
            return (jCurrentTimeMillis / 60000) + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis >= 86400000) {
            return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(timeMillis)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(timeMillis)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(timeMillis)).toString();
        }
        return (jCurrentTimeMillis / 3600000) + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_hoursago);
    }

    /* renamed from: f */
    public static String m106920f(long timeMillis) {
        if (timeMillis <= 0) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - timeMillis;
        if (jCurrentTimeMillis <= 60000) {
            return C6759c.m24570a().getString(C25727R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < 3600000) {
            long j11 = jCurrentTimeMillis / 60000;
            if (j11 == 1) {
                return j11 + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_minutesago1);
            }
            return j11 + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis >= 86400000) {
            return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(timeMillis)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(timeMillis)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(timeMillis)).toString();
        }
        long j12 = jCurrentTimeMillis / 3600000;
        if (j12 == 1) {
            return j12 + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_hoursago1);
        }
        return j12 + C6759c.m24570a().getString(C25727R.string.pcenter_replyme_hoursago);
    }

    /* renamed from: f0 */
    public static boolean m106921f0(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* renamed from: h */
    public static String m106924h(String imageUrl, String size) {
        if (!C26117w.m106867s(imageUrl) && !C26117w.m106867s(size)) {
            try {
                Uri uri = Uri.parse(imageUrl);
                String queryParameter = uri.getQueryParameter("psize");
                if (!C26117w.m106867s(queryParameter) && !size.equals(queryParameter)) {
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Uri.Builder builderAuthority = new Uri.Builder().scheme(uri.getScheme()).path(uri.getPath()).authority(uri.getAuthority());
                    for (String str : queryParameterNames) {
                        if ("psize".equals(str)) {
                            builderAuthority.appendQueryParameter(str, size);
                        } else {
                            builderAuthority.appendQueryParameter(str, uri.getQueryParameter(str));
                        }
                    }
                    return builderAuthority.toString();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return imageUrl;
    }

    /* renamed from: h0 */
    public static boolean m106925h0(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* renamed from: i */
    public static String m106926i(String imageUrl) {
        return m106924h(imageUrl, "120_120c");
    }

    /* renamed from: i0 */
    public static boolean m106927i0(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* renamed from: j */
    public static void m106928j(String path) {
        if (path == null || path.trim().length() == 0) {
            return;
        }
        File file = new File(path);
        if (file.exists() && file.isFile()) {
            file.delete();
            return;
        }
        if (file.exists() && file.isDirectory()) {
            for (String str : file.list()) {
                m106928j(path + File.separator + str);
            }
            if (file.exists() && file.list().length == 0) {
                file.delete();
            }
        }
    }

    /* renamed from: j0 */
    public static String m106929j0(String data) {
        return m106886C(Keys.INF_ENC_KEY_74f68bad, data);
    }

    /* renamed from: k */
    public static byte[] m106930k(String desKey, String data) throws Exception {
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(C10021j.f33519d).generateSecret(new DESKeySpec(desKey.getBytes("UTF-8")));
        Cipher cipher = Cipher.getInstance(C10021j.f33519d);
        cipher.init(2, secretKeyGenerateSecret);
        return cipher.doFinal(data.getBytes("UTF-8"));
    }

    /* renamed from: l */
    public static byte[] m106932l(String desKey, byte[] data) throws Exception {
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(C10021j.f33519d).generateSecret(new DESKeySpec(desKey.getBytes("UTF-8")));
        Cipher cipher = Cipher.getInstance(C10021j.f33519d);
        cipher.init(2, secretKeyGenerateSecret);
        return cipher.doFinal(data);
    }

    /* renamed from: m0 */
    public static boolean m106935m0(Bitmap bitmap, String filePath) {
        return m106937n0(bitmap, filePath, 100);
    }

    /* renamed from: o0 */
    public static void m106939o0(Context context, Bitmap bitmap) {
        m106941p0(context, bitmap, "图片保存成功", "图片保存失败");
    }

    /* renamed from: p0 */
    public static void m106941p0(Context context, Bitmap bitmap, String toastSuccess, String toastFailed) {
        if (bitmap == null || bitmap.isRecycled()) {
            C6518a.m23606k(context, toastFailed).m23623s();
        } else {
            C33617e.m135919n(context, bitmap);
            C6518a.m23606k(context, toastSuccess).m23623s();
        }
    }

    /* renamed from: t */
    public static void m106948t(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height, boolean cache) {
        C5576h c5576hMo18337y = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(placeholder).mo18257A(error).mo18337y(error);
        if (width > 0 && height > 0) {
            c5576hMo18337y.mo18334w0(width, height);
        }
        if (!cache) {
            c5576hMo18337y.mo18325s(AbstractC5467h.f16002b).mo18272H0(true);
        }
        m106952v(context, imageUrl, ivImage, c5576hMo18337y);
    }

    /* renamed from: t0 */
    public static void m106949t0(C25836a imageLoader, ImageView ivImage, String imageUrl, int defaultImage, int background, boolean cache) {
        if (defaultImage != 0) {
            ivImage.setImageResource(defaultImage);
        }
        if (background != 0) {
            ivImage.setBackgroundResource(background);
        }
        if (C26117w.m106865q(imageUrl)) {
            return;
        }
        String strM4697f = imageUrl.startsWith("file://") ? imageUrl : C3030c.m4697f(imageUrl);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            imageUrl = Uri.fromFile(new File(strM4697f)).toString();
        }
        String str = imageUrl;
        ivImage.setTag(str);
        imageLoader.m105600d(str, ivImage, C41774a.m168994l(cache), new a(strM4697f), null);
    }

    /* renamed from: u */
    public static void m106950u(Context context, String imageUrl, ImageView ivImage, int placeholder, int error, int width, int height, boolean cache, InterfaceC5575g listener) {
        C5576h c5576hMo18337y = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(placeholder).mo18257A(error).mo18337y(error);
        if (width > 0 && height > 0) {
            c5576hMo18337y.mo18334w0(width, height);
        }
        if (!cache) {
            c5576hMo18337y.mo18325s(AbstractC5467h.f16002b).mo18272H0(true);
        }
        if (context == null || ivImage == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        if (!(ivImage.getTag() instanceof InterfaceC5573e)) {
            ivImage.setTag(null);
        }
        try {
            ComponentCallbacks2C5403c.m17354E(context).mo17582U(c5576hMo18337y).mo17592t().load(imageUrl).mo17550o1(new b(context.getApplicationContext(), listener)).m17547m1(ivImage);
        } catch (Exception e11) {
            e11.printStackTrace();
            if (listener != null) {
                listener.mo18349c(null, null, null, false);
            }
        }
    }

    /* renamed from: u0 */
    public static void m106951u0(Context context, View focusView) {
        if (context == null || focusView == null) {
            return;
        }
        ((InputMethodManager) context.getApplicationContext().getSystemService("input_method")).showSoftInput(focusView, 2);
    }

    /* renamed from: v */
    public static void m106952v(Context context, String imageUrl, ImageView ivImage, C5576h requestOptions) {
        if (context == null || ivImage == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        if (!(ivImage.getTag() instanceof InterfaceC5573e)) {
            ivImage.setTag(null);
        }
        try {
            ComponentCallbacks2C5403c.m17354E(context).mo17582U(requestOptions).mo17592t().load(imageUrl).mo17550o1(new c(context.getApplicationContext())).m17547m1(ivImage);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: C */
    public static String m106886C(String key, String data) {
        try {
            return m106912b(m106936n(key, data));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: G */
    public static ComponentName m106890G(Context context, String packageName) {
        ActivityManager.RunningTaskInfo runningTaskInfoM106889F = m106889F(context, packageName);
        if (runningTaskInfoM106889F != null) {
            return runningTaskInfoM106889F.topActivity;
        }
        return null;
    }

    /* renamed from: H */
    public static C5576h m106891H(int placeholder) {
        return m106892I(placeholder, placeholder);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: M */
    public static String m106896M(final Context context, final Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (m106917d0(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                }
            } else {
                if (m106915c0(uri)) {
                    return m106893J(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                }
                if (m106925h0(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                    String str = strArrSplit2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return m106893J(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                if (m106921f0(uri)) {
                    return uri.getLastPathSegment();
                }
                return m106893J(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    /* renamed from: N */
    public static String m106897N(Context context) {
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == iMyPid) {
                return next.processName;
            }
            continue;
        }
        return null;
    }

    /* renamed from: T */
    public static String m106903T(String token, String key, List<NameValuePair> params) {
        return m106888E(key, m106899P(token, params));
    }

    /* renamed from: U */
    public static String m106904U(List<NameValuePair> params) {
        return m106887D(m106900Q(params));
    }

    /* renamed from: V */
    public static String m106905V(String[] names, Object[] values) {
        return m106887D(m106901R(names, values));
    }

    /* renamed from: W */
    public static String m106906W(String[] names, String[] values) {
        return m106887D(m106901R(names, values));
    }

    /* renamed from: X */
    public static String m106907X() {
        return m106887D(m106902S());
    }

    /* renamed from: Y */
    public static String m106908Y(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e11) {
            e11.printStackTrace();
            return "0.0.0.0";
        }
    }

    /* renamed from: Z */
    public static byte[] m106909Z(String hexString) {
        if (C26117w.m106867s(hexString)) {
            return null;
        }
        byte[] bArr = new byte[hexString.length() / 2];
        for (int i11 = 0; i11 < hexString.length(); i11 += 2) {
            bArr[i11 / 2] = (byte) Integer.parseInt("" + hexString.charAt(i11) + hexString.charAt(i11 + 1), 16);
        }
        return bArr;
    }

    /* renamed from: g */
    public static void m106922g(File oldFile, File newFile) {
        try {
            InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157779n(newFile));
            try {
                InterfaceC38198g1 interfaceC38198g1M157785t = C38239s0.m157785t(oldFile);
                try {
                    interfaceC38226mM157769d.mo157239X(interfaceC38198g1M157785t);
                    interfaceC38226mM157769d.flush();
                    if (interfaceC38198g1M157785t != null) {
                        interfaceC38198g1M157785t.close();
                    }
                    interfaceC38226mM157769d.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g0 */
    public static boolean m106923g0(Context context) {
        String strM106897N = m106897N(context);
        if (strM106897N != null && strM106897N.equalsIgnoreCase(context.getPackageName())) {
            return true;
        }
        return false;
    }

    /* renamed from: k0 */
    public static boolean m106931k0(File src, File target) {
        try {
            InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157779n(target));
            try {
                InterfaceC38198g1 interfaceC38198g1M157785t = C38239s0.m157785t(src);
                try {
                    interfaceC38226mM157769d.mo157239X(interfaceC38198g1M157785t);
                    interfaceC38226mM157769d.flush();
                    if (interfaceC38198g1M157785t != null) {
                        interfaceC38198g1M157785t.close();
                    }
                    interfaceC38226mM157769d.close();
                    return false;
                } finally {
                }
            } finally {
            }
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: m */
    public static String m106934m(String desKey, String data) {
        try {
            return new String(m106932l(desKey, m106909Z(data)));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: n */
    public static byte[] m106936n(String desKey, String data) throws Exception {
        if (!C26117w.m106865q(desKey) && !C26117w.m106865q(data)) {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(C10021j.f33519d).generateSecret(new DESKeySpec(desKey.getBytes("UTF-8")));
            Cipher cipher = Cipher.getInstance(C10021j.f33519d);
            cipher.init(1, secretKeyGenerateSecret);
            return cipher.doFinal(data.getBytes("UTF-8"));
        }
        return null;
    }

    /* renamed from: o */
    public static String m106938o(String data) {
        try {
            return new String(m106932l(Keys.INF_ENC_KEY_74f68bad, m106909Z(data)));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
