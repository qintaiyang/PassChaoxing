package com.kbeanie.multipicker.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.InterfaceC28199i;
import com.kbeanie.multipicker.api.entity.ChosenVideo;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.threads.C28207d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import ky.InterfaceC37278g;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.core.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28203c extends AbstractC28202b {

    /* renamed from: p */
    public static final String f106169p = "c";

    /* renamed from: k */
    public String f106170k;

    /* renamed from: l */
    public InterfaceC37278g f106171l;

    /* renamed from: m */
    public boolean f106172m;

    /* renamed from: n */
    public boolean f106173n;

    /* renamed from: o */
    public int f106174o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.core.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$errorMessage;

        public a(String str) {
            this.val$errorMessage = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC28203c.this.f106171l.onError(this.val$errorMessage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AbstractC28203c(Activity activity, int i11) {
        super(activity, i11);
        this.f106172m = true;
        this.f106173n = true;
        this.f106174o = 100;
    }

    private void onError(String str) {
        try {
            if (this.f106171l != null) {
                ((Activity) m113429c()).runOnUiThread(new a(str));
            }
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    private void m113441s(Intent intent) {
        C37572d.m154496a(f106169p, "handleCameraData: " + this.f106170k);
        String str = this.f106170k;
        if (str == null || str.isEmpty()) {
            throw new RuntimeException("Camera Path cannot be null. Re-initialize with correct path value.");
        }
        ArrayList arrayList = new ArrayList();
        File file = new File(this.f106170k);
        if (file.exists()) {
            arrayList.add(Uri.fromFile(file).toString());
        } else {
            arrayList.add(intent.getDataString());
        }
        m113447v(arrayList);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: t */
    private void m113442t(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent != null) {
            if (intent.getDataString() != null && m113434h() && intent.getClipData() == null) {
                String dataString = intent.getDataString();
                C37572d.m154496a(f106169p, "handleGalleryData: " + dataString);
                arrayList.add(dataString);
            } else if (m113434h() && intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                C37572d.m154496a(f106169p, "handleGalleryData: Multiple videos with ClipData");
                for (int i11 = 0; i11 < clipData.getItemCount(); i11++) {
                    ClipData.Item itemAt = clipData.getItemAt(i11);
                    C37572d.m154496a(f106169p, "Item [" + i11 + "]: " + itemAt.getUri().toString());
                    arrayList.add(itemAt.getUri().toString());
                }
            }
            if (intent.hasExtra("uris")) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("uris");
                for (int i12 = 0; i12 < parcelableArrayListExtra.size(); i12++) {
                    arrayList.add(((Uri) parcelableArrayListExtra.get(i12)).toString());
                }
            }
            m113447v(arrayList);
        }
    }

    /* renamed from: A */
    public void m113443A(boolean z11) {
        this.f106172m = z11;
    }

    /* renamed from: B */
    public String m113444B() throws PickerException {
        String strM113427a;
        Uri uriFromFile;
        if (Build.VERSION.SDK_INT >= 24) {
            strM113427a = m113432f("mp4", Environment.DIRECTORY_MOVIES);
            uriFromFile = FileProvider.getUriForFile(m113429c(), m113431e(), new File(strM113427a));
            C37572d.m154496a(f106169p, "takeVideoWithCamera: Temp Uri: " + uriFromFile.getPath());
        } else {
            strM113427a = m113427a("mp4", Environment.DIRECTORY_MOVIES);
            uriFromFile = Uri.fromFile(new File(strM113427a));
        }
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        intent.putExtra("output", uriFromFile);
        Bundle bundle = this.f106167g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        C37572d.m154496a(f106169p, "Temp Path for Camera capture: " + strM113427a);
        m113435j(intent, InterfaceC28199i.f106138d);
        return strM113427a;
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: i */
    public String mo113356i() throws PickerException {
        if (this.f106171l == null) {
            throw new PickerException("VideoPickerCallback null!!! Please set one");
        }
        int i11 = this.f106164d;
        if (i11 == 5333) {
            return m113446u();
        }
        if (i11 != 6444) {
            return null;
        }
        String strM113444B = m113444B();
        this.f106170k = strM113444B;
        return strM113444B;
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: q */
    public void mo113357q(Intent intent) {
        int i11 = this.f106164d;
        if (i11 == 6444) {
            m113441s(intent);
        } else if (i11 == 5333) {
            m113442t(intent);
        }
    }

    /* renamed from: r */
    public final List<ChosenVideo> m113445r(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            ChosenVideo chosenVideo = new ChosenVideo();
            chosenVideo.setQueryUri(str);
            chosenVideo.setDirectoryType(Environment.DIRECTORY_MOVIES);
            chosenVideo.setType("video");
            arrayList.add(chosenVideo);
        }
        return arrayList;
    }

    /* renamed from: u */
    public String m113446u() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("video/*");
        Bundle bundle = this.f106167g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.addFlags(1);
        m113435j(intent, InterfaceC28199i.f106137c);
        return null;
    }

    /* renamed from: v */
    public final void m113447v(List<String> list) {
        C28207d c28207d = new C28207d(m113429c(), m113445r(list), this.f106166f);
        c28207d.setRequestId(this.f106165e);
        c28207d.setShouldGeneratePreviewImages(this.f106172m);
        c28207d.setShouldGenerateMetadata(this.f106173n);
        c28207d.setThumbnailsImageQuality(this.f106174o);
        c28207d.setVideoPickerCallback(this.f106171l);
        c28207d.start();
    }

    /* renamed from: w */
    public void m113448w(String str) {
        this.f106170k = str;
    }

    /* renamed from: x */
    public void m113449x(int i11) {
        this.f106174o = i11;
    }

    /* renamed from: y */
    public void m113450y(InterfaceC37278g interfaceC37278g) {
        this.f106171l = interfaceC37278g;
    }

    /* renamed from: z */
    public void m113451z(boolean z11) {
        this.f106173n = z11;
    }

    public AbstractC28203c(Fragment fragment, int i11) {
        super(fragment, i11);
        this.f106172m = true;
        this.f106173n = true;
        this.f106174o = 100;
    }

    public AbstractC28203c(android.app.Fragment fragment, int i11) {
        super(fragment, i11);
        this.f106172m = true;
        this.f106173n = true;
        this.f106174o = 100;
    }
}
