package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import be.C2947a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.util.C6511a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.exam.collect.C12178b;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.mobile.webapp.jsprotocal.course.C22984e;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.theartofdev.edmodo.cropper.CropImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1063wv.C41244e;
import p20.C38876c;
import p620ha.C33617e;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHOOSE_IMAGE")
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC22938h extends AbstractC22898a implements View.OnClickListener {

    /* renamed from: C0 */
    public static final int f84691C0 = 8;

    /* renamed from: P */
    public static final int f84692P = 65361;

    /* renamed from: P0 */
    public static final int f84693P0 = 9;

    /* renamed from: Q */
    public static final int f84694Q = 65362;

    /* renamed from: R */
    public static int f84695R = 65364;

    /* renamed from: S */
    public static int f84696S = 65365;

    /* renamed from: T */
    public static int f84697T = 65366;

    /* renamed from: U */
    public static final int f84698U = 65367;

    /* renamed from: V */
    public static int f84699V = 65368;

    /* renamed from: V0 */
    public static final int f84700V0 = 10;

    /* renamed from: W */
    public static final int f84701W = 0;

    /* renamed from: W0 */
    public static final int f84702W0 = 11;

    /* renamed from: X */
    public static final int f84703X = 2;

    /* renamed from: X0 */
    public static final int f84704X0 = 850;

    /* renamed from: Y */
    public static final int f84705Y = 3;

    /* renamed from: Z */
    public static final int f84706Z = 4;

    /* renamed from: a0 */
    public static final int f84707a0 = 5;

    /* renamed from: b0 */
    public static final int f84708b0 = 6;

    /* renamed from: c0 */
    public static final int f84709c0 = 7;

    /* renamed from: A */
    public long f84710A;

    /* renamed from: B */
    public String f84711B;

    /* renamed from: C */
    public String f84712C;

    /* renamed from: D */
    public String f84713D;

    /* renamed from: E */
    public MirrorConfig f84714E;

    /* renamed from: F */
    public Handler f84715F;

    /* renamed from: G */
    public int f84716G;

    /* renamed from: H */
    public int f84717H;

    /* renamed from: I */
    public int f84718I;

    /* renamed from: J */
    public int f84719J;

    /* renamed from: K */
    public int f84720K;

    /* renamed from: L */
    public int f84721L;

    /* renamed from: M */
    public boolean f84722M;

    /* renamed from: N */
    public int f84723N;

    /* renamed from: O */
    public int f84724O;

    /* renamed from: k */
    public C40279a f84725k;

    /* renamed from: l */
    public File f84726l;

    /* renamed from: m */
    public List<Uri> f84727m;

    /* renamed from: n */
    public int f84728n;

    /* renamed from: o */
    public Animation f84729o;

    /* renamed from: p */
    public Animation f84730p;

    /* renamed from: q */
    public boolean f84731q;

    /* renamed from: r */
    public boolean f84732r;

    /* renamed from: s */
    public int f84733s;

    /* renamed from: t */
    public C23017d f84734t;

    /* renamed from: u */
    public int f84735u;

    /* renamed from: v */
    public int f84736v;

    /* renamed from: w */
    public int f84737w;

    /* renamed from: x */
    public double f84738x;

    /* renamed from: y */
    public boolean f84739y;

    /* renamed from: z */
    public int f84740z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.h$a */
    public class a implements C40279a.h {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
        @Override // tf.C40279a.h
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo26404a(String item) {
            int i11;
            if (C26117w.m106852d(item, ViewOnClickListenerC22938h.this.f84530a.getResources().getString(C8207R.string.choose_camera))) {
                if (ViewOnClickListenerC22938h.this.f84736v != 0) {
                    i11 = ViewOnClickListenerC22938h.this.f84736v == 1 ? 258 : ViewOnClickListenerC22938h.this.f84736v == 2 ? 260 : 257;
                }
                ViewOnClickListenerC22938h.this.f84734t.m92396m(ViewOnClickListenerC22938h.this.m91910k(), ViewOnClickListenerC22938h.this.f84716G, ViewOnClickListenerC22938h.this.f84728n, ViewOnClickListenerC22938h.this.f84733s, ViewOnClickListenerC22938h.this.f84723N, ViewOnClickListenerC22938h.this.f84724O, i11, ViewOnClickListenerC22938h.this.f84717H, ViewOnClickListenerC22938h.this.f84718I, ViewOnClickListenerC22938h.this.f84719J, ViewOnClickListenerC22938h.this.f84738x, ViewOnClickListenerC22938h.this.f84720K, ViewOnClickListenerC22938h.this.f84721L, 65367);
            } else if (C26117w.m106852d(item, ViewOnClickListenerC22938h.this.f84530a.getResources().getString(C8207R.string.choose_pick))) {
                ViewOnClickListenerC22938h.this.m92141m0();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.h$b */
    public class b extends AnimationAnimationListenerC23400a {
        public b() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
            ViewOnClickListenerC22938h.this.f84725k.m163563m();
            ViewOnClickListenerC22938h.this.f84731q = false;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ViewOnClickListenerC22938h.this.f84731q = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.h$c */
    public class c implements InterfaceC40499d<Object> {
        public c() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object object) {
            ViewOnClickListenerC22938h.this.f84533d.m106547q();
            ViewOnClickListenerC22938h.this.f84727m.clear();
            ViewOnClickListenerC22938h.this.f84722M = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ViewOnClickListenerC22938h.this.f84533d.m106547q();
            ViewOnClickListenerC22938h.this.f84727m.clear();
            ViewOnClickListenerC22938h.this.f84722M = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.h$d */
    public class d implements InterfaceC40498c<Object> {
        public d() {
        }

        /* renamed from: a */
        public List<String> m92148a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = ViewOnClickListenerC22938h.this.f84727m.iterator();
            while (it.hasNext()) {
                try {
                    JSONObject jSONObjectM92138h0 = ViewOnClickListenerC22938h.this.m92138h0((Uri) it.next());
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObjectM92138h0);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("files", jSONArray);
                    jSONObjectM92138h0.put("result", 1);
                    ViewOnClickListenerC22938h.this.m92139k0(jSONObject.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM92148a = m92148a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM92148a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.h$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$data;

        public e(final String val$data) {
            this.val$data = val$data;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewOnClickListenerC22938h.this.m91917r(C23017d.f84930c, this.val$data);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: j0 */
    public static int m92133j0(String path) {
        try {
            int attributeInt = new ExifInterface(path).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: i0 */
    private List<String> m92132i0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f84530a.getResources().getString(C8207R.string.choose_camera));
        arrayList.add(this.f84530a.getResources().getString(C8207R.string.choose_pick));
        return arrayList;
    }

    /* renamed from: q0 */
    public static File m92135q0(Context context, int angle, Bitmap bitmap) throws IOException {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        File directory = C39258a.m159705g(context, "image", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file = new File(directory, new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Exception e11) {
            e11.printStackTrace();
            return file;
        }
    }

    /* renamed from: t0 */
    private void m92136t0(boolean show) {
        if (show && !this.f84725k.m163568r()) {
            this.f84725k.m163576z(this.f84536g);
        } else {
            if (show || !this.f84725k.m163568r() || this.f84731q) {
                return;
            }
            this.f84730p.setAnimationListener(new b());
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65361) {
            if (resultCode != -1) {
                if (resultCode == 0) {
                    C2947a.m4223g(C22984e.f84846m).postValue("102");
                    return;
                }
                return;
            }
            File file = this.f84726l;
            if (file == null) {
                return;
            }
            if (this.f84732r && this.f84739y) {
                C15916q.m61440f(m91910k(), Uri.fromFile(this.f84726l).toString(), 1, 1, 203);
                return;
            }
            int iM92133j0 = m92133j0(file.getPath());
            if (iM92133j0 != 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 2;
                Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(this.f84726l.getPath(), options);
                this.f84727m.add(Uri.fromFile(m92135q0(m91909j(), iM92133j0, bitmapDecodeFile)));
                bitmapDecodeFile.recycle();
            } else {
                Uri uriFromFile = Uri.fromFile(this.f84726l);
                this.f84727m.add(uriFromFile);
                if (this.f84718I == 1 && this.f84735u == 10) {
                    C33617e.m135921p(m91909j(), uriFromFile);
                }
            }
        } else if (requestCode == 65362) {
            if (resultCode != -1 || data == null) {
                if (resultCode == 0) {
                    C2947a.m4223g(C22984e.f84846m).postValue("102");
                    return;
                }
                return;
            } else {
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                if (albumResultM27595e == null || albumResultM27595e.getSelectedList() == null) {
                    return;
                }
                this.f84722M = albumResultM27595e.isChooseOriginal();
                this.f84727m.addAll(albumResultM27595e.getSelectedList());
            }
        } else if (requestCode == 203) {
            CropImage.ActivityResult activityResultM123342c = CropImage.m123342c(data);
            if (resultCode != -1) {
                C2947a.m4223g(C22984e.f84846m).postValue("102");
                return;
            }
            this.f84727m.add(activityResultM123342c.getUri());
        } else {
            if (requestCode == f84695R) {
                if (resultCode != -1 || data == null) {
                    if (resultCode == 0) {
                        m92143r0();
                        return;
                    }
                    return;
                } else {
                    Uri data2 = data.getData();
                    int i11 = this.f84735u;
                    if (i11 == 4) {
                        m92146w0(data2);
                        return;
                    } else {
                        this.f84734t.m92378L(this.f84530a, this.f84714E, data2, i11, this.f84710A, this);
                        return;
                    }
                }
            }
            if (requestCode == f84696S) {
                if (resultCode != -1 || data == null) {
                    m92143r0();
                    return;
                }
                Uri uri = Uri.parse(data.getStringExtra("video_uri"));
                int i12 = this.f84735u;
                if (i12 == 4) {
                    m92146w0(uri);
                    return;
                } else {
                    this.f84734t.m92378L(this.f84530a, this.f84714E, uri, i12, this.f84710A, this);
                    return;
                }
            }
            if (requestCode == f84697T) {
                if (resultCode != -1 || data == null) {
                    C2947a.m4223g(C22984e.f84846m).postValue("102");
                    return;
                }
                this.f84734t.m92404u(data.getStringExtra("images"), this.f84735u, this);
                this.f84727m.clear();
                this.f84722M = false;
                return;
            }
            if (requestCode == f84699V) {
                if (resultCode != -1 || data == null) {
                    if (resultCode == 0) {
                        C2947a.m4223g(C22984e.f84846m).postValue("102");
                        return;
                    }
                    return;
                }
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("data");
                if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                    return;
                }
                this.f84734t.m92374H(parcelableArrayListExtra, this.f84735u, this);
                this.f84727m.clear();
                this.f84722M = false;
                return;
            }
            if (requestCode != 65367) {
                return;
            }
            if (resultCode != -1 || data == null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("result", 0);
                    m91917r(C23017d.f84930c, jSONObject.toString());
                    return;
                } catch (JSONException e11) {
                    throw new RuntimeException(e11);
                }
            }
            JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
            if (jCameraResult == null) {
                return;
            }
            if (jCameraResult.getOptMode() == 1) {
                List<Uri> imageUris = jCameraResult.getImageUris();
                if (imageUris == null || imageUris.isEmpty()) {
                    return;
                } else {
                    this.f84727m.addAll(imageUris);
                }
            } else {
                Uri videoUri = jCameraResult.getVideoUri();
                int i13 = this.f84735u;
                if (i13 != 8) {
                    this.f84734t.m92380N(this.f84530a, this.f84714E, videoUri, i13, this.f84710A, this, this.f84712C, this.f84711B);
                    return;
                }
                this.f84727m.add(videoUri);
            }
        }
        int i14 = this.f84735u;
        if (i14 == 3 || i14 == 5 || i14 == 6 || i14 == 7) {
            this.f84734t.m92405v(m91910k(), this.f84714E, this.f84722M ? 1.0d : this.f84738x, this.f84727m, f84697T, this.f84711B, this.f84712C);
            return;
        }
        if (i14 == 4) {
            m92145v0();
            return;
        }
        if (i14 == 10 || i14 == 8 || i14 == 9 || i14 == 11) {
            m92147x0();
        } else {
            m92144u0();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            C12178b.m46969d().m46970a(C23365x.m93659c().m93663e(m91910k()), "choose_image");
            this.f84727m.clear();
            this.f84722M = false;
            if (value != null) {
                JSONObject jSONObject = new JSONObject(value);
                this.f84732r = jSONObject.optBoolean("singleImage");
                int iOptInt = jSONObject.optInt("camera", -1);
                this.f84735u = iOptInt;
                if (iOptInt == -1) {
                    this.f84735u = jSONObject.optInt("camare", -1);
                }
                this.f84717H = jSONObject.optInt("cameraQuality", 2);
                this.f84718I = jSONObject.optInt("saveGallery", 1);
                this.f84719J = jSONObject.optInt("saveVideoGallery", 1);
                this.f84738x = jSONObject.optDouble("compressQuality", -1.0d);
                this.f84716G = jSONObject.optInt("showIdCard", 0);
                this.f84739y = jSONObject.optBoolean("allowsEditing", true);
                this.f84728n = jSONObject.optInt("maxImageCount", this.f84728n);
                this.f84740z = jSONObject.optInt("maxSideWidth", 850);
                this.f84710A = jSONObject.optLong("maxVideoSize");
                this.f84720K = jSONObject.optInt("maxVideoDuration", 0);
                this.f84721L = jSONObject.optInt("clickRecord", 0);
                this.f84733s = jSONObject.optInt("isCropCover", 0);
                this.f84723N = jSONObject.optInt(C41240a.f149743f, -1);
                this.f84724O = jSONObject.optInt(C41240a.f149744g, -1);
                this.f84714E = new MirrorConfig(jSONObject.optString("fid"), jSONObject.optInt("isMirror", 0), jSONObject.optString("mirrorConfig", ""));
                this.f84711B = jSONObject.optString("uploadParams");
                this.f84712C = jSONObject.optString("uploadConfig");
                this.f84737w = jSONObject.optInt("albumShowType", 0);
                int i11 = this.f84735u;
                if (i11 == 10) {
                    m92142p0();
                    return;
                }
                if (i11 == 0 || i11 == 5) {
                    this.f84734t.m92396m(m91910k(), this.f84735u == 0 ? 0 : this.f84716G, this.f84728n, this.f84733s, this.f84723N, this.f84724O, 257, this.f84717H, this.f84718I, this.f84719J, this.f84738x, this.f84720K, this.f84721L, 65367);
                    return;
                }
                if (i11 == 9) {
                    this.f84734t.m92395l(m91910k(), this.f84728n, 260, this.f84717H, this.f84718I, this.f84719J, this.f84738x, 65367);
                    return;
                }
                if (i11 == 2) {
                    C23017d.m92360W(m91910k(), f84695R, f84696S);
                    return;
                }
                if (i11 == 4) {
                    int iOptInt2 = jSONObject.optInt("thirdDataType");
                    if (iOptInt2 == 0) {
                        m92142p0();
                        return;
                    } else if (iOptInt2 == 1) {
                        m92137g0();
                        return;
                    } else {
                        if (iOptInt2 == 2) {
                            C23017d.m92360W(m91910k(), f84695R, f84696S);
                            return;
                        }
                        return;
                    }
                }
                if (i11 == 6) {
                    m92141m0();
                    return;
                }
                if (i11 == 11) {
                    m92141m0();
                    return;
                } else if (i11 == 7) {
                    this.f84734t.m92396m(m91910k(), 0, this.f84728n, this.f84733s, this.f84723N, this.f84724O, 260, this.f84717H, this.f84718I, this.f84719J, this.f84738x, this.f84720K, this.f84721L, 65367);
                    return;
                } else if (i11 == 8) {
                    this.f84736v = jSONObject.optInt("captureType", -1);
                    m92137g0();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m92137g0();
    }

    /* renamed from: k0 */
    public final void m92139k0(String data) {
        this.f84715F.post(new e(data));
    }

    /* renamed from: l0 */
    public void m92140l0() {
        C40279a c40279a = new C40279a();
        this.f84725k = c40279a;
        c40279a.m163559i(this.f84530a, m92132i0());
        this.f84725k.m163574x(new a());
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: m0 */
    public final void m92141m0() {
        CropConfig cropConfigCreate = CropConfig.create(this.f84739y);
        int i11 = this.f84723N;
        if (i11 < 0) {
            i11 = 1;
        }
        CropConfig aspectRatioX = cropConfigCreate.setAspectRatioX(i11);
        int i12 = this.f84724O;
        if (i12 < 0) {
            i12 = 1;
        }
        AlbumSelector.m27593c().m27604g(this.f84732r ? 1 : this.f84728n).m27605h(true ^ this.f84732r).m27598a(aspectRatioX.setAspectRatioY(i12)).m27603f(this.f84727m).m27601d(this.f84737w).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(m91910k(), 65362);
    }

    /* renamed from: p0 */
    public final void m92142p0() {
        new C38876c((FragmentActivity) m91909j()).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.g
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ViewOnClickListenerC22938h.m92107G(this.f84682a, (Boolean) obj);
            }
        });
    }

    /* renamed from: r0 */
    public final void m92143r0() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", -1);
            jSONObject.put("camera", this.f84735u);
            m91917r(C23017d.f84930c, jSONObject.toString());
            C2947a.m4223g(C22984e.f84846m).postValue("102");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u0 */
    public final void m92144u0() {
        this.f84533d.m106529L(this.f84530a.getString(C8207R.string.common_please_wait));
        C40496a.m164887c().mo31222a(new d()).mo31204a(m91910k(), new c());
    }

    /* renamed from: v0 */
    public final void m92145v0() {
        this.f84533d.m106529L(this.f84530a.getString(C8207R.string.common_please_wait));
        List<Uri> list = this.f84727m;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f84734t.m92369C(this.f84530a, this.f84727m, this);
        this.f84727m.clear();
        this.f84722M = false;
    }

    /* renamed from: w0 */
    public final void m92146w0(Uri uri) {
        this.f84734t.m92375I(this.f84530a, uri, this);
    }

    /* renamed from: x0 */
    public final void m92147x0() {
        this.f84734t.m92400q(m91910k(), this.f84714E, this.f84722M ? 1.0d : this.f84738x, this.f84727m, f84699V, this.f84711B, this.f84712C);
    }

    public ViewOnClickListenerC22938h(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84727m = new ArrayList();
        this.f84728n = 9;
        this.f84731q = false;
        this.f84732r = false;
        this.f84733s = 0;
        this.f84737w = 0;
        this.f84738x = -1.0d;
        this.f84740z = 850;
        this.f84715F = new Handler();
        this.f84717H = 2;
        this.f84718I = 1;
        this.f84719J = 1;
        this.f84722M = false;
        this.f84723N = -1;
        this.f84724O = -1;
        this.f84728n = activity.getResources().getInteger(C8207R.integer.img_choose_maxSize);
        this.f84729o = AnimationUtils.loadAnimation(this.f84530a, C8207R.anim.slide_in_bottom);
        this.f84730p = AnimationUtils.loadAnimation(this.f84530a, C8207R.anim.slide_out_bottom);
        m92140l0();
        this.f84734t = new C23017d();
    }

    /* renamed from: G */
    public static /* synthetic */ void m92107G(ViewOnClickListenerC22938h viewOnClickListenerC22938h, Boolean bool) {
        viewOnClickListenerC22938h.getClass();
        if (bool.booleanValue()) {
            viewOnClickListenerC22938h.m92134o0();
        } else {
            C6518a.m23605j(viewOnClickListenerC22938h.m91909j(), C25727R.string.fz_permission_camera).m23623s();
        }
    }

    /* renamed from: o0 */
    private void m92134o0() {
        File file = new File(C15916q.m61442h(), System.currentTimeMillis() + C19747o.f72588d);
        this.f84726l = file;
        if (!file.getParentFile().exists()) {
            this.f84726l.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this.f84530a, C0112b.m560a() + ".appFileProvider", this.f84726l);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        m91910k().startActivityForResult(intent, 65361);
    }

    /* renamed from: g0 */
    public final void m92137g0() {
        m91913n();
        m92136t0(true);
    }

    /* renamed from: h0 */
    public final JSONObject m92138h0(Uri imageItem) {
        Context applicationContext = m91909j().getApplicationContext();
        JSONObject jSONObject = new JSONObject();
        try {
            String name = "";
            File file = new File(C41244e.m166805g(applicationContext, imageItem, this.f84738x, this.f84740z));
            if (file.exists()) {
                name = file.getName();
            }
            String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
            jSONObject.put("name", name);
            jSONObject.put("type", MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring));
            jSONObject.put("data", C6511a.m23589b(applicationContext, imageItem));
            if (file.exists()) {
                file.delete();
            }
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.choose_canncel || v11.getId() == C8207R.id.rlMain) {
            m92136t0(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
