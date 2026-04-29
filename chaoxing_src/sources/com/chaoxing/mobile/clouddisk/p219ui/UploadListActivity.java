package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.MediaMetadata;
import com.chaoxing.android.media.composer.C6431e;
import com.chaoxing.android.media.composer.C6438l;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10364o;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.FileListAdapter;
import com.chaoxing.mobile.clouddisk.UploadFile;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.bean.MoocFileCrcResponse;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.clouddisk.upload.C10811f;
import com.chaoxing.mobile.clouddisk.upload.C10818m;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p510da.C32512d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p878q9.C39258a;
import p878q9.C39260c;
import p878q9.C39261d;
import p961t9.C40262a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UploadListActivity extends BaseActivity {

    /* renamed from: E */
    public static final String f36204E = "UploadListActivity";

    /* renamed from: F */
    public static final int f36205F = 0;

    /* renamed from: G */
    public static final int f36206G = 11;

    /* renamed from: H */
    public static final int f36207H = 2;

    /* renamed from: I */
    public static final int f36208I = 3;

    /* renamed from: J */
    public static final int f36209J = 41;

    /* renamed from: a */
    public CToolbar f36214a;

    /* renamed from: b */
    public RecyclerView f36215b;

    /* renamed from: e */
    public FileListAdapter f36218e;

    /* renamed from: f */
    public long f36219f;

    /* renamed from: g */
    public long f36220g;

    /* renamed from: h */
    public String f36221h;

    /* renamed from: i */
    public int f36222i;

    /* renamed from: j */
    public UploadFile f36223j;

    /* renamed from: l */
    public int f36225l;

    /* renamed from: o */
    public String f36228o;

    /* renamed from: p */
    public String f36229p;

    /* renamed from: r */
    public InterfaceC39530d<String> f36231r;

    /* renamed from: s */
    public String f36232s;

    /* renamed from: t */
    public Map<String, String> f36233t;

    /* renamed from: u */
    public Map<String, String> f36234u;

    /* renamed from: v */
    public MirrorConfig f36235v;

    /* renamed from: y */
    public String f36238y;

    /* renamed from: c */
    public List<UploadFile> f36216c = new ArrayList();

    /* renamed from: d */
    public List<Uri> f36217d = new ArrayList();

    /* renamed from: k */
    public Runnable f36224k = new RunnableC10753i0(this, null);

    /* renamed from: m */
    public ArrayList<CloudDiskFile1> f36226m = new ArrayList<>();

    /* renamed from: n */
    public JSONArray f36227n = new JSONArray();

    /* renamed from: q */
    public int f36230q = CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal();

    /* renamed from: w */
    public boolean f36236w = true;

    /* renamed from: x */
    public int f36237x = -1;

    /* renamed from: z */
    public CToolbar.InterfaceC8173c f36239z = new C10747f0();

    /* renamed from: A */
    public FileListAdapter.InterfaceC10287g f36210A = new C10749g0();

    /* renamed from: B */
    public FileListAdapter.InterfaceC10286f f36211B = new C10751h0();

    /* renamed from: C */
    public int f36212C = 0;

    /* renamed from: D */
    public Runnable f36213D = new RunnableC10769y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$a */
    public class C10736a implements C6438l.c {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f36240a;

        public C10736a(final UploadFile val$uploadFile) {
            this.f36240a = val$uploadFile;
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: c */
        public void mo23415c(@Nullable Exception exception) throws IOException {
            UploadListActivity.this.f36223j = this.f36240a;
            UploadListActivity.this.f36219f = 0L;
            UploadListActivity.this.f36220g = (int) this.f36240a.getFile().length();
            UploadListActivity.this.f36218e.m39265o(UploadListActivity.this.f36223j);
            UploadListActivity.this.f36223j.setUpload(0);
            UploadListActivity.this.m41009z6(this.f36240a);
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: b */
        public void mo23414b(@NonNull File outputFile) throws IOException {
            UriFile uriFileMo22839b = UriFile.factory().mo22839b(outputFile);
            UploadFile uploadFile = new UploadFile();
            uploadFile.setFile(uriFileMo22839b);
            UploadListActivity.this.f36223j = this.f36240a;
            UploadListActivity.this.f36219f = 0L;
            UploadListActivity.this.f36220g = (int) uploadFile.getFile().length();
            UploadListActivity.this.f36218e.m39265o(UploadListActivity.this.f36223j);
            UploadListActivity.this.f36223j.setUpload(0);
            UploadListActivity.this.m41009z6(uploadFile);
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: a */
        public void mo23413a(long timeUs) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onProgress(double progress) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onCanceled() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$a0 */
    public class DialogInterfaceOnClickListenerC10737a0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f36242a;

        public DialogInterfaceOnClickListenerC10737a0(final CustomerDialog val$dialog) {
            this.f36242a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f36242a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$b */
    public class C10738b implements Observer<C32518b<MoocFileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f36244a;

        /* renamed from: b */
        public final /* synthetic */ String f36245b;

        public C10738b(final UploadFile val$file, final String val$crc) {
            this.f36244a = val$file;
            this.f36245b = val$crc;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<MoocFileCrcResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    MoocFileCrcResponse moocFileCrcResponse = apiResponse.f125855c;
                    if (moocFileCrcResponse != null) {
                        UploadListActivity.this.m41006n6(this.f36244a, moocFileCrcResponse.isExist(), this.f36245b, apiResponse.f125855c.getData());
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6335d.m22919d().m23008u().mo22909i(UploadListActivity.f36204E, "loadFileCrcFromCs::response error==" + apiResponse.f125854b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$b0 */
    public class C10739b0 implements Observer<CallData<List<UriFile>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f36247a;

        public C10739b0(final MediatorLiveData val$liveData) {
            this.f36247a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<List<UriFile>> callData) {
            this.f36247a.postValue(callData != null ? callData.getData() : null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$c */
    public class C10740c extends AbstractC33340c<MoocFileCrcResponse> {
        public C10740c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public MoocFileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22909i(UploadListActivity.f36204E, "loadFileCrcFromCs::response==" + strString);
            return (MoocFileCrcResponse) C0133a.m637b(strString, MoocFileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$c0 */
    public class C10741c0 implements InterfaceC40731c<List<UriFile>> {

        /* renamed from: a */
        public final /* synthetic */ List f36250a;

        public C10741c0(final List val$uriFiles) {
            this.f36250a = val$uriFiles;
        }

        /* renamed from: a */
        public List<UriFile> m41013a() throws Throwable {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (UriFile uriFile : this.f36250a) {
                if ("gif".equals(C39260c.m159710c(uriFile.getName()))) {
                    arrayList.add(uriFile);
                } else if (C39260c.m159716i(C39260c.m159710c(uriFile.getName())) && UploadListActivity.this.m41000c6()) {
                    try {
                        File file = new File(UploadListActivity.this.f36238y, C39261d.m159734k(C39260c.m159710c(uriFile.getName())));
                        Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(UploadListActivity.this.getContentResolver().openFileDescriptor(uriFile.getUri(), "r").getFileDescriptor());
                        String absolutePath = file.getAbsolutePath();
                        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                        if (UploadListActivity.this.f36237x > 0) {
                            i11 = UploadListActivity.this.f36237x;
                        } else {
                            i11 = 70;
                        }
                        C26119y.m106933l0(bitmapDecodeFileDescriptor, absolutePath, compressFormat, i11);
                        arrayList.add(UriFile.factory().mo22839b(file));
                    } catch (FileNotFoundException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    arrayList.add(uriFile);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ List<UriFile> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<UriFile> listM41013a = m41013a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM41013a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$d */
    public class C10742d implements Observer<C32518b<FileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f36252a;

        /* renamed from: b */
        public final /* synthetic */ String f36253b;

        public C10742d(final UploadFile val$file, final String val$crc) {
            this.f36252a = val$file;
            this.f36253b = val$crc;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FileCrcResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    FileCrcResponse fileCrcResponse = apiResponse.f125855c;
                    if (fileCrcResponse != null) {
                        UploadListActivity.this.m41005m6(this.f36252a, fileCrcResponse.isExist(), this.f36253b);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6335d.m22919d().m23008u().mo22909i(UploadListActivity.f36204E, "loadFileCrc::response error==" + apiResponse.f125854b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$d0 */
    public class DialogInterfaceOnClickListenerC10743d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10743d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            UploadListActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$e */
    public class C10744e extends AbstractC33340c<FileCrcResponse> {
        public C10744e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            C6335d.m22919d().m23008u().mo22909i(UploadListActivity.f36204E, "loadFileCrc::response==" + strString);
            return (FileCrcResponse) C0133a.m637b(strString, FileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$e0 */
    public class DialogInterfaceOnClickListenerC10745e0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10745e0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            UploadListActivity.this.m40984K5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$f */
    public class C10746f implements InterfaceC10812g {
        public C10746f() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            UploadListActivity.this.m41007p6(bytesWritten, contentLength);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$f0 */
    public class C10747f0 implements CToolbar.InterfaceC8173c {
        public C10747f0() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == UploadListActivity.this.f36214a.getLeftAction()) {
                UploadListActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$g */
    public class C10748g implements InterfaceC39534f<String> {
        public C10748g() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                UploadListActivity.this.m40998a6(response);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$g0 */
    public class C10749g0 implements FileListAdapter.InterfaceC10287g {
        public C10749g0() {
        }

        @Override // com.chaoxing.mobile.clouddisk.FileListAdapter.InterfaceC10287g
        /* renamed from: a */
        public String mo39272a(UploadFile file) {
            if (UploadListActivity.this.f36221h == null) {
                return "";
            }
            return UploadListActivity.this.f36221h + "/s";
        }

        @Override // com.chaoxing.mobile.clouddisk.FileListAdapter.InterfaceC10287g
        /* renamed from: b */
        public String mo39273b(UploadFile file) {
            String strM41364a;
            String strM41364a2;
            long j11 = UploadListActivity.this.f36219f;
            long j12 = UploadListActivity.this.f36220g;
            if (UploadListActivity.this.f36220g == 0) {
                strM41364a2 = C10849w.m41364a(file.getFile().length());
                strM41364a = "0";
            } else {
                strM41364a = C10849w.m41364a(j11);
                strM41364a2 = C10849w.m41364a(j12);
            }
            return strM41364a + "/" + strM41364a2;
        }

        @Override // com.chaoxing.mobile.clouddisk.FileListAdapter.InterfaceC10287g
        /* renamed from: c */
        public int mo39274c(UploadFile file) {
            long j11 = UploadListActivity.this.f36219f;
            long j12 = UploadListActivity.this.f36220g;
            if (j12 == 0) {
                return 0;
            }
            return (int) (((j11 * 1.0d) / j12) * 100.0d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$h */
    public class C10750h implements InterfaceC10812g {
        public C10750h() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            UploadListActivity.this.m41007p6(bytesWritten, contentLength);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$h0 */
    public class C10751h0 implements FileListAdapter.InterfaceC10286f {
        public C10751h0() {
        }

        @Override // com.chaoxing.mobile.clouddisk.FileListAdapter.InterfaceC10286f
        /* renamed from: a */
        public void mo39269a(UploadFile file) {
            UploadListActivity.this.f36216c.remove(file);
            UploadListActivity.this.m40985O5();
            UploadListActivity.this.m40984K5();
            UploadListActivity.this.f36218e.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.clouddisk.FileListAdapter.InterfaceC10286f
        /* renamed from: b */
        public void mo39270b(UploadFile file) {
        }

        @Override // com.chaoxing.mobile.clouddisk.FileListAdapter.InterfaceC10286f
        /* renamed from: c */
        public void mo39271c(UploadFile file) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$i */
    public class C10752i implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f36264a;

        public C10752i(final UploadFile val$file) {
            this.f36264a = val$file;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                UploadListActivity.this.m40994X5(response, this.f36264a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$i0 */
    public class RunnableC10753i0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC10753i0() {
        }

        public /* synthetic */ RunnableC10753i0(UploadListActivity uploadListActivity, C10755k c10755k) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (UploadListActivity.this.f36218e != null) {
                UploadListActivity.this.f36218e.notifyDataSetChanged();
            }
            UploadListActivity.m40974x5(UploadListActivity.this);
            UploadListActivity.this.getWeakHandler().postDelayed(this, 1000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$j */
    public class C10754j implements InterfaceC10812g {
        public C10754j() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            UploadListActivity.this.m41007p6(bytesWritten, contentLength);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$k */
    public class C10755k extends C2815a<Map<String, String>> {
        public C10755k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$l */
    public class C10756l implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f36268a;

        public C10756l(final UploadFile val$file) {
            this.f36268a = val$file;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                UploadListActivity.this.m40994X5(response, this.f36268a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$m */
    public class C10757m implements InterfaceC10812g {
        public C10757m() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            UploadListActivity.this.m41007p6(bytesWritten, contentLength);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$n */
    public class C10758n implements InterfaceC39534f<String> {
        public C10758n() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                UploadListActivity.this.m40998a6(response);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$o */
    public class C10759o implements InterfaceC10812g {
        public C10759o() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            UploadListActivity.this.m41007p6(bytesWritten, contentLength);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$p */
    public class C10760p implements InterfaceC39534f<String> {
        public C10760p() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                UploadListActivity.this.m40998a6(response);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$q */
    public class C10761q implements Observer<C32518b<CloudUploadResponse>> {

        /* renamed from: a */
        public final /* synthetic */ UploadFile f36274a;

        public C10761q(final UploadFile val$file) {
            this.f36274a = val$file;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            CloudUploadResponse cloudUploadResponse;
            if (apiResponse.m132376g() && (cloudUploadResponse = apiResponse.f125855c) != null) {
                UploadListActivity.this.m40995Y5(this.f36274a, cloudUploadResponse);
            } else if (apiResponse.m132373d()) {
                this.f36274a.setUpload(2);
                UploadListActivity.this.m40960o6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$r */
    public class C10762r implements Observer<C32518b<CloudUploadResponse>> {
        public C10762r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudUploadResponse cloudUploadResponse = apiResponse.f125855c;
                    if (cloudUploadResponse != null) {
                        UploadListActivity.this.m40996Z5(cloudUploadResponse);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$s */
    public class C10763s extends AbstractC33340c<CloudUploadResponse> {
        public C10763s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C0133a.m637b(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$t */
    public class C10764t implements Observer<C32518b<CloudUploadResponse>> {
        public C10764t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudUploadResponse cloudUploadResponse = apiResponse.f125855c;
                    if (cloudUploadResponse != null) {
                        UploadListActivity.this.m40996Z5(cloudUploadResponse);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$u */
    public class C10765u extends AbstractC33340c<CloudUploadResponse> {
        public C10765u() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C0133a.m637b(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$v */
    public class C10766v extends C2815a<Map<String, String>> {
        public C10766v() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$w */
    public class C10767w implements Observer<C32518b<CloudUploadResponse>> {
        public C10767w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudUploadResponse cloudUploadResponse = apiResponse.f125855c;
                    if (cloudUploadResponse != null) {
                        UploadListActivity.this.m40996Z5(cloudUploadResponse);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    UploadListActivity.this.f36223j.setUpload(2);
                    UploadListActivity.this.m40960o6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$x */
    public class C10768x extends AbstractC33340c<CloudUploadResponse> {
        public C10768x() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUploadResponse) C0133a.m637b(responseBody.string(), CloudUploadResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$y */
    public class RunnableC10769y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10769y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UploadListActivity.this.setResult(-1);
            UploadListActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.UploadListActivity$z */
    public class DialogInterfaceOnClickListenerC10770z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f36283a;

        public DialogInterfaceOnClickListenerC10770z(final CustomerDialog val$dialog) {
            this.f36283a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            UploadListActivity.this.m40985O5();
            UploadListActivity.this.finish();
            this.f36283a.dismiss();
        }
    }

    /* renamed from: r6 */
    public static void m40963r6(Fragment fragment, List<Uri> list, MirrorConfig mMirrorConfig, int requestCode) {
        m40965s6(fragment, list, mMirrorConfig, null, null, requestCode);
    }

    /* renamed from: x6 */
    public static void m40975x6(Fragment fragment, List<Uri> list, MirrorConfig mirrorConfig, int requestCode) {
        m40973w6(fragment, mirrorConfig, list, null, null, requestCode);
    }

    /* renamed from: K5 */
    public final void m40984K5() {
        this.f36222i = 0;
        getWeakHandler().postDelayed(this.f36224k, 1000L);
        for (UploadFile uploadFile : this.f36216c) {
            if (uploadFile.getUpload() == 0) {
                this.f36223j = uploadFile;
                this.f36219f = 0L;
                this.f36220g = (int) uploadFile.getFile().length();
                this.f36218e.m39265o(this.f36223j);
                if (this.f36225l != 41) {
                    m41009z6(this.f36223j);
                    return;
                }
                String strM159710c = C39260c.m159710c(uploadFile.getFile().getName());
                if (C33960f.m137137m(strM159710c) && "mp4".equals(strM159710c.toLowerCase())) {
                    m40986P5(uploadFile);
                    return;
                } else {
                    m41009z6(this.f36223j);
                    return;
                }
            }
        }
    }

    /* renamed from: U5 */
    public final long[] m40989U5(UriFile file) {
        long[] jArr = new long[2];
        if (file == null) {
            return jArr;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            NBSBitmapFactoryInstrumentation.decodeStream(getContentResolver().openInputStream(file.getUri()), null, options);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        jArr[0] = options.outWidth;
        jArr[1] = options.outHeight;
        return jArr;
    }

    /* renamed from: m6 */
    public final void m41005m6(UploadFile file, boolean exist, String crc) {
        m41006n6(file, exist, crc, null);
    }

    /* renamed from: L5 */
    private boolean m40945L5() {
        Iterator<UploadFile> it = this.f36216c.iterator();
        while (it.hasNext()) {
            if (it.next().getUpload() == 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d6 */
    private boolean m40950d6() {
        return this.f36230q != CloudFragment.CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f36214a = cToolbar;
        cToolbar.setOnActionClickListener(this.f36239z);
        this.f36214a.getTitleView().setText(getResources().getString(C8207R.string.upload_title));
        this.f36215b = (RecyclerView) findViewById(C8207R.id.lv_file);
        this.f36218e = new FileListAdapter(this, this.f36216c);
        this.f36215b.setHasFixedSize(true);
        this.f36215b.setLayoutManager(new LinearLayoutManager(this));
        this.f36215b.setAdapter(this.f36218e);
        this.f36218e.notifyDataSetChanged();
        this.f36218e.m39267q(this.f36211B);
        this.f36218e.m39268r(this.f36210A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o6 */
    public void m40960o6() {
        for (UploadFile uploadFile : this.f36216c) {
            if (Objects.equals(this.f36223j.getFile().getUri(), uploadFile.getFile().getUri())) {
                uploadFile.setUpload(this.f36223j.getUpload());
            }
        }
        getWeakHandler().removeCallbacks(this.f36224k);
        if (m41008y6()) {
            return;
        }
        m40984K5();
    }

    /* renamed from: q6 */
    public static void m40962q6(Fragment fragment, List<Uri> list, double compressQuality, MirrorConfig mirrorConfig, String uploadParams, String uploadConfig, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) UploadListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectFile", (ArrayList) list);
        bundle.putInt("mode", 41);
        bundle.putString("uploadParams", uploadParams);
        bundle.putString("uploadConfig", uploadConfig);
        bundle.putParcelable("mirrorConfig", mirrorConfig);
        if (compressQuality == -1.0d || compressQuality > 1.0d) {
            bundle.putBoolean("compressImage", false);
            bundle.putInt("compressQualityInt", 100);
        } else {
            bundle.putBoolean("compressImage", true);
            bundle.putInt("compressQualityInt", (int) (compressQuality * 100.0d));
        }
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: s6 */
    public static void m40965s6(Fragment fragment, List<Uri> list, MirrorConfig mirrorConfig, String uploadParams, String uploadConfig, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) UploadListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectFile", (ArrayList) list);
        bundle.putInt("mode", 41);
        bundle.putString("uploadParams", uploadParams);
        bundle.putString("uploadConfig", uploadConfig);
        bundle.putParcelable("mirrorConfig", mirrorConfig);
        bundle.putBoolean("compressImage", true);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: t6 */
    public static void m40967t6(Fragment fragment, List<Uri> list, MirrorConfig mMirrorConfig, boolean compressImage, int requestCode) {
        m40962q6(fragment, list, compressImage ? -1.0d : 1.0d, mMirrorConfig, null, null, requestCode);
    }

    /* renamed from: u6 */
    public static void m40969u6(Context context, MirrorConfig mirror, List<Uri> selectedImg, String uploadParams, String uploadConfig, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) UploadListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectFile", (ArrayList) selectedImg);
        bundle.putInt("mode", 11);
        bundle.putString("uploadParams", uploadParams);
        bundle.putString("uploadConfig", uploadConfig);
        bundle.putBoolean("compressImage", true);
        bundle.putParcelable("mirrorConfig", mirror);
        intent.putExtras(bundle);
        ((Activity) context).startActivityForResult(intent, requestCode);
    }

    /* renamed from: v6 */
    public static void m40971v6(Fragment fragment, MirrorConfig mirror, double compressQuality, List<Uri> selectedImg, String uploadParams, String uploadConfig, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) UploadListActivity.class);
        Bundle bundle = new Bundle();
        if (compressQuality == -1.0d || compressQuality > 1.0d) {
            bundle.putBoolean("compressImage", false);
            bundle.putInt("compressQualityInt", 100);
        } else {
            bundle.putBoolean("compressImage", true);
            bundle.putInt("compressQualityInt", (int) (compressQuality * 100.0d));
        }
        bundle.putParcelableArrayList("selectFile", (ArrayList) selectedImg);
        bundle.putInt("mode", 11);
        bundle.putString("uploadParams", uploadParams);
        bundle.putString("uploadConfig", uploadConfig);
        bundle.putParcelable("mirrorConfig", mirror);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: w6 */
    public static void m40973w6(Fragment fragment, MirrorConfig mirror, List<Uri> selectedImg, String uploadParams, String uploadConfig, int requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) UploadListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectFile", (ArrayList) selectedImg);
        bundle.putInt("mode", 11);
        bundle.putString("uploadParams", uploadParams);
        bundle.putString("uploadConfig", uploadConfig);
        bundle.putParcelable("mirrorConfig", mirror);
        bundle.putBoolean("compressImage", true);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: x5 */
    public static /* synthetic */ int m40974x5(UploadListActivity uploadListActivity) {
        int i11 = uploadListActivity.f36222i;
        uploadListActivity.f36222i = i11 + 1;
        return i11;
    }

    /* renamed from: A6 */
    public final void m40978A6(UploadFile file, boolean exist, String crc) {
        C10818m c10818m;
        this.f36212C++;
        if (exist) {
            m40990V5(crc, file);
            return;
        }
        if (C10355f0.m39519z0(file.getFile().getName())) {
            try {
                file.setDuration((long) Math.ceil(MediaMetadata.extract(this, file.getFile().getUri()).duration / 1000.0d));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        try {
            c10818m = new C10818m(file.getFile(), new C10754j());
        } catch (Exception e12) {
            e12.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            return;
        }
        InterfaceC39530d<String> interfaceC39530dM140523O = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140523O(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getFile().getName(), c10818m).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build(), this.f36233t);
        this.f36231r = interfaceC39530dM140523O;
        interfaceC39530dM140523O.mo160392i(new C10756l(file));
    }

    /* renamed from: B6 */
    public final void m40979B6(UploadFile file, boolean exist, String crc, CloudDiskFile1 cloudDiskFile1) {
        C10818m c10818m;
        this.f36212C++;
        if (exist) {
            m40992W5(file, cloudDiskFile1);
            return;
        }
        String str = this.f36234u.get("uploadUrl");
        if (C33960f.m137127c(str)) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.upload_url_error)).m23623s();
            return;
        }
        C10811f.m41167b(new HashMap(), "puid", AccountManager.m97946E().m97969F().getPuid());
        try {
            c10818m = new C10818m(file.getFile(), new C10750h());
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            return;
        }
        MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getFile().getName(), c10818m).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        C33346i c33346iM132429a = C32535s.m132429a();
        try {
            Map<String, String> map = this.f36234u;
            if (map != null && !map.isEmpty() && this.f36234u.containsKey("isYunPan") && Integer.parseInt(this.f36234u.get("isYunPan")) == 1) {
                if (this.f36234u.containsKey("isMirror")) {
                    c33346iM132429a.m135166a(new C35308d(this.f36234u.get("fid"), Integer.parseInt(this.f36234u.get("isMirror"))));
                } else {
                    c33346iM132429a.m135166a(new C35308d());
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        InterfaceC39530d<String> interfaceC39530dM140600s0 = ((InterfaceC35306b) c33346iM132429a.m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140600s0(str, builderAddFormDataPart.build(), this.f36233t);
        this.f36231r = interfaceC39530dM140600s0;
        interfaceC39530dM140600s0.mo160392i(new C10752i(file));
    }

    /* renamed from: C6 */
    public final void m40980C6(UploadFile file, boolean exist, String crc) {
        C10818m c10818m;
        this.f36212C++;
        if (exist) {
            m40991W4(crc, file);
            return;
        }
        try {
            c10818m = new C10818m(file.getFile(), new C10759o());
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            return;
        }
        InterfaceC39530d<String> interfaceC39530dM140550b = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140550b(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getFile().getName(), c10818m).addFormDataPart("fldid", this.f36228o).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build());
        this.f36231r = interfaceC39530dM140550b;
        interfaceC39530dM140550b.mo160392i(new C10760p());
    }

    /* renamed from: D6 */
    public final void m40981D6(UploadFile file, boolean exist, String crc) {
        C10818m c10818m;
        this.f36212C++;
        if (exist) {
            m40993X4(crc, file);
            return;
        }
        try {
            c10818m = new C10818m(file.getFile(), new C10757m());
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            return;
        }
        InterfaceC39530d<String> interfaceC39530dM140592p = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140592p(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getFile().getName(), c10818m).addFormDataPart("fldid", this.f36228o).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).addFormDataPart("shareid", this.f36229p).build());
        this.f36231r = interfaceC39530dM140592p;
        interfaceC39530dM140592p.mo160392i(new C10758n());
    }

    /* renamed from: E6 */
    public final void m40982E6(UploadFile file, boolean exist, String crc) {
        C10818m c10818m;
        this.f36212C++;
        InterfaceC39530d<String> interfaceC39530d = this.f36231r;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
        }
        if (exist) {
            m40997a5(crc, file);
            return;
        }
        try {
            c10818m = new C10818m(file.getFile(), new C10746f());
        } catch (Exception e11) {
            e11.printStackTrace();
            c10818m = null;
        }
        if (c10818m == null) {
            return;
        }
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        if (file != null) {
            type.addFormDataPart("file", file.getFile().getName(), c10818m);
        }
        String str = this.f36228o;
        if (str != null) {
            type.addFormDataPart("fldid", str);
        }
        if (AccountManager.m97946E().m97969F().getPuid() != null) {
            type.addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        }
        String str2 = this.f36232s;
        if (str2 != null) {
            type.addFormDataPart("fid", str2);
        }
        InterfaceC39530d<String> interfaceC39530dM140535U = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140535U(type.build());
        this.f36231r = interfaceC39530dM140535U;
        interfaceC39530dM140535U.mo160392i(new C10748g());
    }

    /* renamed from: J5 */
    public final LiveData<List<UriFile>> m40983J5(List<UriFile> uriFiles) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (uriFiles == null || uriFiles.isEmpty()) {
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        mediatorLiveData.addSource(C40729a.m165576b(new C10741c0(uriFiles)).execute(), new C10739b0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: O5 */
    public final void m40985O5() {
        InterfaceC39530d<String> interfaceC39530d = this.f36231r;
        if (interfaceC39530d != null) {
            if (!interfaceC39530d.isCanceled()) {
                this.f36231r.cancel();
            }
            this.f36231r = null;
        }
        if (this.f36224k != null) {
            getWeakHandler().removeCallbacks(this.f36224k);
        }
    }

    /* renamed from: R5 */
    public final long m40987R5() {
        List<UploadFile> list = this.f36216c;
        if (list != null && !list.isEmpty()) {
            Iterator<UploadFile> it = this.f36216c.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += it.next().getFile().length();
            }
            if (length > C28841g.f108546e) {
                return length;
            }
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: T5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m40988T5(UploadFile file) throws IOException {
        String strM39293b;
        InputStream inputStreamOpenInputStream;
        try {
            inputStreamOpenInputStream = getContentResolver().openInputStream(file.getFile().getUri());
            strM39293b = C10295a.m39293b(inputStreamOpenInputStream);
        } catch (Exception e11) {
            e = e11;
            strM39293b = "";
        }
        try {
            inputStreamOpenInputStream.close();
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
            if (!C26117w.m106865q(strM39293b)) {
            }
        }
        return !C26117w.m106865q(strM39293b) ? "" : strM39293b;
    }

    /* renamed from: V5 */
    public final void m40990V5(String crc, UploadFile file) {
        try {
            InterfaceC39530d<String> interfaceC39530d = this.f36231r;
            if (interfaceC39530d == null || !interfaceC39530d.isCanceled()) {
                ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140545Z(AccountManager.m97946E().m97969F().getPuid(), file.getFile().length(), file.getFile().getName(), System.currentTimeMillis(), crc).observe(this, new C10761q(file));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: X5 */
    public final void m40994X5(C39533e0<String> response, UploadFile file) {
        try {
            if (C26117w.m106865q(response.m160413a())) {
                return;
            }
            JSONObject jSONObject = new JSONObject(response.m160413a());
            C6335d.m22919d().m23008u().mo22909i(f36204E, "handleCenterUpload::response==" + jSONObject.toString());
            boolean zOptBoolean = jSONObject.optBoolean("result");
            jSONObject.optString("newCode");
            if (zOptBoolean) {
                this.f36223j.setUpload(1);
                CloudDiskFile1 cloudDiskFile1M39494n = C10355f0.m39494n(file.getFile(), response.m160413a(), AccountManager.m97946E().m97969F());
                cloudDiskFile1M39494n.setIsMirror(this.f36235v.getIsMirror());
                cloudDiskFile1M39494n.setDuration(file.getDuration());
                cloudDiskFile1M39494n.setWidth(file.getWidth());
                cloudDiskFile1M39494n.setHeight(file.getHeight());
                if (this.f36235v.getIsMirror() == 1) {
                    cloudDiskFile1M39494n.setFid(this.f36235v.getFid());
                    cloudDiskFile1M39494n.setMirrorConfig(C2987b.m4488i(this.f36235v.getFid()));
                }
                if (this.f36225l == 11) {
                    long[] jArrM40989U5 = m40989U5(file.getFile());
                    String strOptString = jSONObject.optString("objectId");
                    if (C33960f.m137127c(strOptString)) {
                        strOptString = cloudDiskFile1M39494n.getObjectId();
                    }
                    String strOptString2 = jSONObject.optString("resid");
                    JSONObject jSONObject2 = new JSONObject();
                    String name = file.getFile().getName();
                    jSONObject2.put("name", name);
                    jSONObject2.put("objectid", strOptString);
                    jSONObject2.put("width", jArrM40989U5[0]);
                    jSONObject2.put("height", jArrM40989U5[1]);
                    jSONObject2.put("resid", strOptString2);
                    jSONObject2.put("type", name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length()));
                    jSONObject2.put("size", file.getFile().length());
                    jSONObject2.put("isMirror", this.f36235v.getIsMirror());
                    jSONObject2.put("imageUrl", cloudDiskFile1M39494n.getPreviewUrl());
                    if (this.f36235v.getIsMirror() == 1) {
                        jSONObject2.put("fid", this.f36235v.getFid());
                        jSONObject2.put("mirrorConfig", C2987b.m4488i(this.f36235v.getFid()));
                    }
                    this.f36227n.put(jSONObject2);
                    this.f36226m.add(cloudDiskFile1M39494n);
                } else {
                    if (C10355f0.m39466Y(cloudDiskFile1M39494n)) {
                        long[] jArrM40989U52 = m40989U5(file.getFile());
                        cloudDiskFile1M39494n.setDuration(file.getDuration());
                        cloudDiskFile1M39494n.setWidth(jArrM40989U52[0]);
                        cloudDiskFile1M39494n.setHeight(jArrM40989U52[1]);
                    }
                    this.f36226m.add(cloudDiskFile1M39494n);
                }
            } else if ("0".equals(AccountManager.m97946E().m97969F().getFid())) {
                this.f36223j.setUpload(2);
                String strOptString3 = jSONObject.optString("msg");
                m40985O5();
                C6518a.m23606k(this, strOptString3).m23623s();
                getWeakHandler().postDelayed(this.f36213D, 3000L);
                return;
            }
            m40960o6();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Z5 */
    public final void m40996Z5(CloudUploadResponse data) {
        try {
            InterfaceC39530d<String> interfaceC39530d = this.f36231r;
            if (interfaceC39530d == null || !interfaceC39530d.isCanceled()) {
                if (data.getResult()) {
                    this.f36223j.setUpload(1);
                    CloudDiskFile1 data2 = data.getData();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("objectId", data2.getObjectId());
                    data2.setParentPath(jSONObject.toString());
                    data2.setIsMirror(this.f36235v.getIsMirror());
                    if (this.f36235v.getIsMirror() == 1) {
                        data2.setFid(this.f36235v.getFid());
                        data2.setMirrorConfig(C2987b.m4488i(this.f36235v.getFid()));
                    }
                    this.f36226m.add(data2);
                } else {
                    this.f36223j.setUpload(2);
                    if (data.getCode() == -4) {
                        m40985O5();
                        C6518a.m23606k(this, data.getMsg()).m23623s();
                        getWeakHandler().postDelayed(this.f36213D, 3000L);
                        return;
                    }
                }
                m40960o6();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a6 */
    public final void m40998a6(C39533e0<String> data) {
        try {
            InterfaceC39530d<String> interfaceC39530d = this.f36231r;
            if (interfaceC39530d == null || !interfaceC39530d.isCanceled()) {
                JSONObject jSONObject = new JSONObject(data.m160413a());
                C6335d.m22919d().m23008u().mo22909i(f36204E, "handleUpload::response==" + jSONObject.toString());
                boolean zOptBoolean = jSONObject.optBoolean("result");
                String strOptString = jSONObject.optString("newCode");
                boolean z11 = strOptString != null && strOptString.equals("200007");
                if (zOptBoolean) {
                    this.f36223j.setUpload(1);
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(jSONObject.optJSONObject("data").toString(), CloudDiskFile1.class);
                    cloudDiskFile1.setIsMirror(this.f36235v.getIsMirror());
                    if (this.f36235v.getIsMirror() == 1) {
                        cloudDiskFile1.setFid(this.f36235v.getFid());
                        cloudDiskFile1.setMirrorConfig(C2987b.m4488i(this.f36235v.getFid()));
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
                    cloudDiskFile1.setIsMirror(this.f36235v.getIsMirror());
                    if (this.f36235v.getIsMirror() == 1) {
                        cloudDiskFile1.setFid(this.f36235v.getFid());
                        cloudDiskFile1.setMirrorConfig(C2987b.m4488i(this.f36235v.getFid()));
                    }
                    cloudDiskFile1.setParentPath(jSONObject2.toString());
                    this.f36226m.add(cloudDiskFile1);
                } else {
                    this.f36223j.setUpload(2);
                    if (z11) {
                        String strOptString2 = jSONObject.optString("msg");
                        m40985O5();
                        C6518a.m23606k(this, strOptString2).m23623s();
                        getWeakHandler().postDelayed(this.f36213D, 3000L);
                        return;
                    }
                }
                m40960o6();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b6 */
    public final void m40999b6() {
        List<Uri> list = this.f36217d;
        if (list == null || list.isEmpty()) {
            return;
        }
        UriFile.factory().mo22841d().mo22829b(this, this.f36217d).observe(this, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UploadListActivity.m40946T4(this.f36299a, (List) obj);
            }
        });
    }

    /* renamed from: c6 */
    public final boolean m41000c6() {
        return this.f36236w && this.f36237x < 100;
    }

    /* renamed from: e6 */
    public final boolean m41001e6() {
        int i11 = this.f36225l;
        return i11 == 11 || i11 == 2 || i11 == 41;
    }

    /* renamed from: g6 */
    public final void m41002g6(UploadFile file) throws IOException {
        String str = this.f36234u.get("uploadCrcUrl");
        C6335d.m22919d().m23008u().mo22909i(f36204E, "loadFileCrcFromCs::uploadCrcUrl==" + str);
        String strM40988T5 = m40988T5(file);
        if (C33960f.m137127c(str)) {
            m41006n6(file, false, strM40988T5, null);
            return;
        }
        C33346i c33346iM132429a = C32535s.m132429a();
        try {
            Map<String, String> map = this.f36234u;
            if (map != null && !map.isEmpty() && this.f36234u.containsKey("isYunPan") && Integer.parseInt(this.f36234u.get("isYunPan")) == 1) {
                if (this.f36234u.containsKey("isMirror")) {
                    c33346iM132429a.m135166a(new C35308d(this.f36234u.get("fid"), Integer.parseInt(this.f36234u.get("isMirror"))));
                } else {
                    c33346iM132429a.m135166a(new C35308d());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        ((InterfaceC35306b) c33346iM132429a.m135176k(new C10740c()).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140552b1(str, AccountManager.m97946E().m97969F().getPuid(), strM40988T5).observe(this, new C10738b(file, strM40988T5));
    }

    /* renamed from: j6 */
    public final void m41004j6() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.cancel_batch_upload));
        customerDialog.m24869N(getResources().getString(C8207R.string.exit), new DialogInterfaceOnClickListenerC10770z(customerDialog));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC10737a0(customerDialog));
        customerDialog.show();
    }

    /* renamed from: p6 */
    public final void m41007p6(long transfer, long total) {
        InterfaceC39530d<String> interfaceC39530d = this.f36231r;
        if (interfaceC39530d == null || !interfaceC39530d.isCanceled()) {
            this.f36219f = transfer;
            this.f36220g = total;
            if (this.f36222i > 0) {
                this.f36221h = C10849w.m41364a(transfer / r4);
            } else {
                this.f36221h = "0";
            }
        }
    }

    /* renamed from: y6 */
    public final boolean m41008y6() {
        if (this.f36225l == 11) {
            List<UploadFile> list = this.f36216c;
            if (list == null || list.size() != this.f36212C) {
                return false;
            }
            Intent intent = new Intent();
            intent.putExtra("images", this.f36227n.toString());
            intent.putParcelableArrayListExtra("data", this.f36226m);
            setResult(-1, intent);
            finish();
            return true;
        }
        List<UploadFile> list2 = this.f36216c;
        if (list2 == null || list2.size() != this.f36212C) {
            return false;
        }
        Intent intent2 = new Intent();
        if (this.f36225l == 0) {
            intent2.putParcelableArrayListExtra("data", this.f36226m);
        } else {
            intent2.putExtra("data", this.f36226m);
        }
        setResult(-1, intent2);
        finish();
        return true;
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m40946T4(final UploadListActivity uploadListActivity, List list) {
        uploadListActivity.getClass();
        if (list.isEmpty()) {
            return;
        }
        uploadListActivity.m40983J5(list).observe(uploadListActivity, new Observer() { // from class: com.chaoxing.mobile.clouddisk.ui.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UploadListActivity.m40947U4(this.f36297a, (List) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085 A[SYNTHETIC] */
    /* renamed from: U4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m40947U4(UploadListActivity uploadListActivity, List list) {
        UriFile uriFile;
        int iOrdinal;
        AlbumItem.MEDIATYPE mediatype;
        uploadListActivity.getClass();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext() && (uriFile = (UriFile) it.next()) != null) {
                UploadFile uploadFile = new UploadFile();
                uploadFile.setFile(uriFile);
                if (C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                    mediatype = AlbumItem.MEDIATYPE.TYPE_VIDEO;
                } else if (C39260c.m159716i(C39260c.m159710c(uriFile.getName()))) {
                    mediatype = AlbumItem.MEDIATYPE.TYPE_PICTURE;
                } else {
                    iOrdinal = 0;
                    uploadFile.setMediaType(iOrdinal);
                    MediaMetadata mediaMetadataExtract = MediaMetadata.extract(uploadListActivity, uriFile.getUri());
                    if (!C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                        uploadFile.setDuration((long) Math.ceil(mediaMetadataExtract.duration / 1000.0d));
                        uploadFile.setWidth(mediaMetadataExtract.videoWidth);
                        uploadFile.setHeight(mediaMetadataExtract.videoHeight);
                    }
                    uploadFile.setUpload(0);
                    uploadListActivity.f36216c.add(uploadFile);
                    uploadListActivity.f36218e.notifyDataSetChanged();
                }
                iOrdinal = mediatype.ordinal();
                uploadFile.setMediaType(iOrdinal);
                MediaMetadata mediaMetadataExtract2 = MediaMetadata.extract(uploadListActivity, uriFile.getUri());
                if (!C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                }
                uploadFile.setUpload(0);
                uploadListActivity.f36216c.add(uploadFile);
                uploadListActivity.f36218e.notifyDataSetChanged();
            }
            uploadListActivity.m40957k6();
        }
    }

    /* renamed from: k6 */
    private void m40957k6() {
        if (!C33960f.m137142r(this) && C33960f.m137136l(this)) {
            if (m40987R5() > C28841g.f108546e) {
                new CustomerDialog(this).m24858C(String.format(getString(C8207R.string.cloud_upload_consumption_flow), C10849w.m41364a(m40987R5()))).m24867L(C7662R.string.record_upload, new DialogInterfaceOnClickListenerC10745e0()).m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC10743d0()).show();
                return;
            } else {
                m40984K5();
                return;
            }
        }
        m40984K5();
    }

    /* renamed from: P5 */
    public final void m40986P5(UploadFile uploadFile) {
        Uri uri = uploadFile.getFile().getUri();
        C6431e.m23384c(this).m23370d(uri).m23407f(new File(((C10364o) C32512d.m132358b(C10364o.class)).m132348b().m132352b("video_transcoding"), C39261d.m159734k("mp4"))).m23402a(540).m23405d(new C10736a(uploadFile)).m23410i();
    }

    /* renamed from: W4 */
    public final void m40991W4(String crc, UploadFile file) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135176k(new C10768x()).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140593p0(AccountManager.m97946E().m97969F().getPuid(), file.getFile().length(), file.getFile().getName(), file.getFile().getName(), System.currentTimeMillis(), crc, this.f36228o).observe(this, new C10767w());
    }

    /* renamed from: W5 */
    public final void m40992W5(UploadFile file, CloudDiskFile1 cloudDiskFile1) {
        try {
            C6335d.m22919d().m23008u().mo22909i(f36204E, "handleCenterExistFileMooc::response error==" + C40262a.m163454g(cloudDiskFile1));
            if (cloudDiskFile1 != null) {
                this.f36223j.setUpload(1);
                cloudDiskFile1.setIsMirror(this.f36235v.getIsMirror());
                if (this.f36235v.getIsMirror() == 1) {
                    cloudDiskFile1.setFid(this.f36235v.getFid());
                    cloudDiskFile1.setMirrorConfig(C2987b.m4488i(this.f36235v.getFid()));
                }
                if (this.f36225l == 11) {
                    long[] jArrM40989U5 = m40989U5(file.getFile());
                    JSONObject jSONObject = new JSONObject();
                    String name = file.getFile().getName();
                    jSONObject.put("name", name);
                    jSONObject.put("objectid", cloudDiskFile1.getObjectId());
                    jSONObject.put("width", jArrM40989U5[0]);
                    jSONObject.put("height", jArrM40989U5[1]);
                    String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
                    jSONObject.put("imageUrl", cloudDiskFile1.getPreviewUrl());
                    jSONObject.put("type", strSubstring);
                    jSONObject.put("size", file.getFile().length());
                    jSONObject.put("isMirror", this.f36235v.getIsMirror());
                    if (this.f36235v.getIsMirror() == 1) {
                        jSONObject.put("fid", this.f36235v.getFid());
                        jSONObject.put("mirrorConfig", C2987b.m4488i(this.f36235v.getFid()));
                    }
                    this.f36227n.put(jSONObject);
                    this.f36226m.add(cloudDiskFile1);
                } else {
                    cloudDiskFile1.setDuration(file.getDuration());
                    if (C10355f0.m39466Y(cloudDiskFile1)) {
                        long[] jArrM40989U52 = m40989U5(file.getFile());
                        cloudDiskFile1.setWidth(jArrM40989U52[0]);
                        cloudDiskFile1.setHeight(jArrM40989U52[1]);
                    }
                    this.f36226m.add(cloudDiskFile1);
                }
            } else {
                this.f36223j.setUpload(2);
            }
            m40960o6();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: X4 */
    public final void m40993X4(String crc, UploadFile file) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135176k(new C10765u()).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140596q0(AccountManager.m97946E().m97969F().getPuid(), this.f36229p, crc, file.getFile().length(), file.getFile().getName(), this.f36228o).observe(this, new C10764t());
    }

    /* renamed from: Y5 */
    public final void m40995Y5(UploadFile file, CloudUploadResponse data) {
        try {
            C6335d.m22919d().m23008u().mo22909i(f36204E, "handleCopyFile::response error==" + C40262a.m163454g(data));
            if (data.getResult()) {
                this.f36223j.setUpload(1);
                if (this.f36225l == 11) {
                    long[] jArrM40989U5 = m40989U5(file.getFile());
                    JSONObject jSONObject = new JSONObject();
                    String name = file.getFile().getName();
                    jSONObject.put("name", name);
                    jSONObject.put("objectid", data.getData().getObjectId());
                    jSONObject.put("width", jArrM40989U5[0]);
                    jSONObject.put("height", jArrM40989U5[1]);
                    jSONObject.put("resid", data.getData().getResid());
                    jSONObject.put("type", name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length()));
                    jSONObject.put("size", file.getFile().length());
                    jSONObject.put("isMirror", this.f36235v.getIsMirror());
                    jSONObject.put("imageUrl", data.getData().getPreviewUrl());
                    if (this.f36235v.getIsMirror() == 1) {
                        jSONObject.put("fid", this.f36235v.getFid());
                        jSONObject.put("mirrorConfig", C2987b.m4488i(this.f36235v.getFid()));
                    }
                    this.f36227n.put(jSONObject);
                    CloudDiskFile1 data2 = data.getData();
                    data2.setIsMirror(this.f36235v.getIsMirror());
                    if (this.f36235v.getIsMirror() == 1) {
                        data2.setFid(this.f36235v.getFid());
                        data2.setMirrorConfig(C2987b.m4488i(this.f36235v.getFid()));
                    }
                    this.f36226m.add(data2);
                } else {
                    CloudDiskFile1 data3 = data.getData();
                    data3.setDuration(file.getDuration());
                    data3.setWidth(file.getWidth());
                    data3.setHeight(file.getHeight());
                    if (C10355f0.m39466Y(data3)) {
                        long[] jArrM40989U52 = m40989U5(file.getFile());
                        data3.setWidth(jArrM40989U52[0]);
                        data3.setHeight(jArrM40989U52[1]);
                    }
                    data3.setIsMirror(this.f36235v.getIsMirror());
                    if (this.f36235v.getIsMirror() == 1) {
                        data3.setFid(this.f36235v.getFid());
                        data3.setMirrorConfig(C2987b.m4488i(this.f36235v.getFid()));
                    }
                    this.f36226m.add(data3);
                }
            } else {
                this.f36223j.setUpload(2);
                if ("0".equals(AccountManager.m97946E().m97969F().getFid())) {
                    m40985O5();
                    C6518a.m23606k(this, data.getMsg()).m23623s();
                    getWeakHandler().postDelayed(this.f36213D, 3000L);
                    return;
                }
            }
            m40960o6();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a5 */
    public final void m40997a5(String crc, UploadFile file) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135176k(new C10763s()).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140519M(AccountManager.m97946E().m97969F().getPuid(), "SAREP_PUBLIC", file.getFile().length(), file.getFile().getName(), System.currentTimeMillis(), crc, this.f36228o, this.f36232s).observe(this, new C10762r());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i6 */
    public final void m41003i6(UploadFile file) throws IOException {
        String strM40988T5 = m40988T5(file);
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m135176k(new C10744e()).m135168c(C2987b.m4497r(this.f36235v.getFid(), this.f36235v.getIsMirror(), this.f36235v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), strM40988T5).observe(this, new C10742d(file, strM40988T5));
    }

    /* renamed from: n6 */
    public final void m41006n6(UploadFile file, boolean exist, String crc, CloudDiskFile1 cloudDiskFile1) {
        if (!m40950d6()) {
            m40982E6(file, exist, crc);
            return;
        }
        if (m41001e6()) {
            if (this.f36234u.isEmpty()) {
                m40978A6(file, exist, crc);
                return;
            } else {
                m40979B6(file, exist, crc, cloudDiskFile1);
                return;
            }
        }
        if (this.f36225l == 3) {
            m40981D6(file, exist, crc);
        } else {
            m40980C6(file, exist, crc);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!m40945L5()) {
            m41004j6();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_upload_list);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f36217d = extras.getParcelableArrayList("selectFile");
            this.f36225l = extras.getInt("mode", 0);
            this.f36228o = extras.getString("folderId", "0");
            this.f36232s = extras.getString("fid");
            this.f36235v = (MirrorConfig) extras.getParcelable("mirrorConfig");
            this.f36236w = extras.getBoolean("compressImage", true);
            this.f36237x = extras.getInt("compressQualityInt", 70);
            if (this.f36235v == null) {
                this.f36235v = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
            }
            this.f36229p = extras.getString("shareId");
            this.f36230q = extras.getInt(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
            this.f36232s = extras.getString("fid");
            String string = extras.getString("uploadParams");
            String string2 = extras.getString("uploadConfig");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C39258a.m159704f(this).getDirectory().getAbsolutePath());
            String str = File.separator;
            sb2.append(str);
            sb2.append("cloud");
            sb2.append(str);
            sb2.append("images");
            sb2.append(str);
            this.f36238y = sb2.toString();
            if (C33960f.m137137m(string)) {
                this.f36233t = (Map) C0133a.m638c(string, new C10755k().m2969g());
            }
            if (this.f36233t == null) {
                this.f36233t = new HashMap();
            }
            if (C33960f.m137137m(string2)) {
                this.f36234u = (Map) C0133a.m638c(string2, new C10766v().m2969g());
            }
            if (this.f36234u == null) {
                this.f36234u = new HashMap();
            }
        }
        initView();
        m40999b6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: z6 */
    public final void m41009z6(final UploadFile file) throws IOException {
        if (file.getFile().length() > 2097152000) {
            file.setUpload(3);
            this.f36218e.notifyItemChanged(this.f36216c.indexOf(file));
            m40960o6();
            return;
        }
        if (this.f36234u.isEmpty()) {
            m41003i6(file);
        } else {
            m41002g6(file);
        }
    }
}
