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
import com.kbeanie.multipicker.api.entity.ChosenImage;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.threads.C28206c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import ky.InterfaceC37275d;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28201a extends AbstractC28202b {

    /* renamed from: r */
    public static final String f106151r = "a";

    /* renamed from: k */
    public String f106152k;

    /* renamed from: l */
    public boolean f106153l;

    /* renamed from: m */
    public boolean f106154m;

    /* renamed from: n */
    public int f106155n;

    /* renamed from: o */
    public int f106156o;

    /* renamed from: p */
    public int f106157p;

    /* renamed from: q */
    public InterfaceC37275d f106158q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.core.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$errorMessage;

        public a(String str) {
            this.val$errorMessage = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC28201a.this.f106158q.onError(this.val$errorMessage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AbstractC28201a(Activity activity, int i11) {
        super(activity, i11);
        this.f106153l = true;
        this.f106154m = true;
        this.f106155n = 100;
        this.f106156o = -1;
        this.f106157p = -1;
    }

    private void onError(String str) {
        try {
            if (this.f106158q != null) {
                ((Activity) m113429c()).runOnUiThread(new a(str));
            }
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: A */
    public void m113414A(boolean z11) {
        this.f106154m = z11;
    }

    /* renamed from: B */
    public void m113415B(boolean z11) {
        this.f106153l = z11;
    }

    /* renamed from: C */
    public String m113416C() throws PickerException {
        String strM113432f;
        Uri uriForFile;
        if (Build.VERSION.SDK_INT >= 24 || this.f106166f == 400) {
            strM113432f = m113432f("jpeg", Environment.DIRECTORY_PICTURES);
            uriForFile = FileProvider.getUriForFile(m113429c(), m113431e(), new File(strM113432f));
            C37572d.m154496a(f106151r, "takeVideoWithCamera: Temp Uri: " + uriForFile.getPath());
        } else {
            strM113432f = m113427a("jpeg", Environment.DIRECTORY_PICTURES);
            uriForFile = Uri.fromFile(new File(strM113432f));
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriForFile);
        Bundle bundle = this.f106167g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        C37572d.m154496a(f106151r, "Temp Path for Camera capture: " + strM113432f);
        m113435j(intent, 4222);
        return strM113432f;
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: i */
    public String mo113356i() throws PickerException {
        if (this.f106158q == null) {
            throw new PickerException("ImagePickerCallback is null!!! Please set one.");
        }
        int i11 = this.f106164d;
        if (i11 == 3111) {
            return m113421v();
        }
        if (i11 != 4222) {
            return null;
        }
        String strM113416C = m113416C();
        this.f106152k = strM113416C;
        return strM113416C;
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: q */
    public void mo113357q(Intent intent) {
        int i11 = this.f106164d;
        if (i11 == 4222) {
            m113419t(intent);
        } else if (i11 == 3111) {
            m113420u(intent);
        }
    }

    /* renamed from: r */
    public void m113417r(int i11, int i12) {
        if (i11 <= 0 || i12 <= 0) {
            return;
        }
        this.f106156o = i11;
        this.f106157p = i12;
    }

    /* renamed from: s */
    public final List<ChosenImage> m113418s(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            ChosenImage chosenImage = new ChosenImage();
            chosenImage.setQueryUri(str);
            chosenImage.setDirectoryType(Environment.DIRECTORY_PICTURES);
            chosenImage.setType("image");
            arrayList.add(chosenImage);
        }
        return arrayList;
    }

    /* renamed from: t */
    public final void m113419t(Intent intent) {
        C37572d.m154496a(f106151r, "handleCameraData: " + this.f106152k);
        String str = this.f106152k;
        if (str == null || str.isEmpty()) {
            throw new RuntimeException("Camera Path cannot be null. Re-initialize with correct path value.");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Uri.fromFile(new File(this.f106152k)).toString());
        m113422w(arrayList);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: u */
    public final void m113420u(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent != null) {
            if (intent.getDataString() != null && m113434h() && intent.getClipData() == null) {
                String dataString = intent.getDataString();
                C37572d.m154496a(f106151r, "handleGalleryData: " + dataString);
                arrayList.add(dataString);
            } else if (m113434h() && intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                C37572d.m154496a(f106151r, "handleGalleryData: Multiple images with ClipData");
                for (int i11 = 0; i11 < clipData.getItemCount(); i11++) {
                    ClipData.Item itemAt = clipData.getItemAt(i11);
                    C37572d.m154496a(f106151r, "Item [" + i11 + "]: " + itemAt.getUri().toString());
                    arrayList.add(itemAt.getUri().toString());
                }
            }
            if (intent.hasExtra("uris")) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("uris");
                for (int i12 = 0; i12 < parcelableArrayListExtra.size(); i12++) {
                    arrayList.add(((Uri) parcelableArrayListExtra.get(i12)).toString());
                }
            }
            m113422w(arrayList);
        }
    }

    /* renamed from: v */
    public String m113421v() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        intent.addFlags(64);
        intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
        intent.setType("image/*");
        Bundle bundle = this.f106167g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.addFlags(1);
        m113435j(intent, InterfaceC28199i.f106135a);
        return null;
    }

    /* renamed from: w */
    public final void m113422w(List<String> list) {
        int i11;
        C28206c c28206c = new C28206c(m113429c(), m113418s(list), this.f106166f);
        int i12 = this.f106156o;
        if (i12 != -1 && (i11 = this.f106157p) != -1) {
            c28206c.setOutputImageDimensions(i12, i11);
        }
        c28206c.setRequestId(this.f106165e);
        c28206c.setShouldGenerateThumbnails(this.f106153l);
        c28206c.setShouldGenerateMetadata(this.f106154m);
        c28206c.setOutputImageQuality(this.f106155n);
        c28206c.setImagePickerCallback(this.f106158q);
        c28206c.start();
    }

    /* renamed from: x */
    public void m113423x(String str) {
        this.f106152k = str;
    }

    /* renamed from: y */
    public void m113424y(InterfaceC37275d interfaceC37275d) {
        this.f106158q = interfaceC37275d;
    }

    /* renamed from: z */
    public void m113425z(int i11) {
        this.f106155n = i11;
    }

    public AbstractC28201a(Fragment fragment, int i11) {
        super(fragment, i11);
        this.f106153l = true;
        this.f106154m = true;
        this.f106155n = 100;
        this.f106156o = -1;
        this.f106157p = -1;
    }

    public AbstractC28201a(android.app.Fragment fragment, int i11) {
        super(fragment, i11);
        this.f106153l = true;
        this.f106154m = true;
        this.f106155n = 100;
        this.f106156o = -1;
        this.f106157p = -1;
    }
}
