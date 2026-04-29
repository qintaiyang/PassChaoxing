package com.kbeanie.multipicker.api;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.entity.ChosenFile;
import com.kbeanie.multipicker.api.entity.ChosenImage;
import com.kbeanie.multipicker.api.entity.ChosenVideo;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28202b;
import com.kbeanie.multipicker.core.threads.C28205b;
import com.kbeanie.multipicker.core.threads.C28206c;
import com.kbeanie.multipicker.core.threads.C28207d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import ky.InterfaceC37274c;
import ky.InterfaceC37275d;
import ky.InterfaceC37276e;
import ky.InterfaceC37278g;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28198h extends AbstractC28202b implements InterfaceC37274c, InterfaceC37275d, InterfaceC37278g {

    /* renamed from: s */
    public static final String f106126s = "h";

    /* renamed from: k */
    public InterfaceC37276e f106127k;

    /* renamed from: l */
    public boolean f106128l;

    /* renamed from: m */
    public boolean f106129m;

    /* renamed from: n */
    public boolean f106130n;

    /* renamed from: o */
    public List<ChosenImage> f106131o;

    /* renamed from: p */
    public List<ChosenVideo> f106132p;

    /* renamed from: q */
    public List<ChosenImage> f106133q;

    /* renamed from: r */
    public List<ChosenVideo> f106134r;

    public C28198h(Activity activity) {
        super(activity, InterfaceC28199i.f106142h);
        this.f106128l = true;
        this.f106129m = true;
        this.f106130n = true;
    }

    /* renamed from: r */
    public void m113393r() {
        this.f106168h = true;
    }

    @Override // ky.InterfaceC37275d
    /* renamed from: H2 */
    public void mo113391H2(List<ChosenImage> list) {
        this.f106133q = list;
        List<ChosenVideo> list2 = this.f106132p;
        if (list2 == null || list2.size() <= 0) {
            InterfaceC37276e interfaceC37276e = this.f106127k;
            if (interfaceC37276e != null) {
                interfaceC37276e.m153238y4(list, null);
                return;
            }
            return;
        }
        C28207d c28207d = new C28207d(m113429c(), this.f106132p, this.f106166f);
        c28207d.setRequestId(this.f106165e);
        c28207d.setShouldGenerateMetadata(this.f106129m);
        c28207d.setShouldGeneratePreviewImages(this.f106130n);
        c28207d.setVideoPickerCallback(this);
        c28207d.start();
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: i */
    public String mo113356i() throws PickerException {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        Bundle bundle = this.f106167g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.addFlags(1);
        m113435j(intent, InterfaceC28199i.f106142h);
        return null;
    }

    @Override // ky.InterfaceC37274c
    /* renamed from: l3 */
    public void mo113392l3(List<ChosenFile> list) {
        this.f106131o = new ArrayList();
        this.f106132p = new ArrayList();
        for (ChosenFile chosenFile : list) {
            if (chosenFile.getMimeType().contains("image")) {
                ChosenImage chosenImage = new ChosenImage();
                chosenImage.setQueryUri(Uri.fromFile(new File(chosenFile.getOriginalPath())).toString());
                chosenImage.setType("image");
                chosenImage.setDirectoryType(Environment.DIRECTORY_PICTURES);
                chosenImage.setDisplayName(chosenFile.getDisplayName());
                chosenImage.setExtension(chosenFile.getExtension());
                this.f106131o.add(chosenImage);
            } else if (chosenFile.getMimeType().contains("video")) {
                ChosenVideo chosenVideo = new ChosenVideo();
                chosenVideo.setQueryUri(Uri.fromFile(new File(chosenFile.getOriginalPath())).toString());
                chosenVideo.setType("video");
                chosenVideo.setDirectoryType(Environment.DIRECTORY_MOVIES);
                chosenVideo.setDisplayName(chosenFile.getDisplayName());
                chosenVideo.setExtension(chosenFile.getExtension());
                this.f106132p.add(chosenVideo);
            }
        }
        List<ChosenImage> list2 = this.f106131o;
        if (list2 != null && list2.size() > 0) {
            C28206c c28206c = new C28206c(m113429c(), this.f106131o, this.f106166f);
            c28206c.setImagePickerCallback(this);
            c28206c.setShouldGenerateMetadata(this.f106129m);
            c28206c.setShouldGenerateThumbnails(this.f106128l);
            c28206c.setRequestId(this.f106165e);
            c28206c.start();
            return;
        }
        List<ChosenVideo> list3 = this.f106132p;
        if (list3 == null || list3.size() <= 0) {
            return;
        }
        C28207d c28207d = new C28207d(m113429c(), this.f106132p, this.f106166f);
        c28207d.setRequestId(this.f106165e);
        c28207d.setShouldGenerateMetadata(this.f106129m);
        c28207d.setShouldGeneratePreviewImages(this.f106130n);
        c28207d.setVideoPickerCallback(this);
        c28207d.start();
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    @TargetApi(16)
    /* renamed from: q */
    public void mo113357q(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent != null) {
            if (intent.getDataString() != null && m113434h() && intent.getClipData() == null) {
                String dataString = intent.getDataString();
                C37572d.m154496a(f106126s, "submit: Uri: " + dataString);
                arrayList.add(dataString);
            } else if (m113434h() && intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                for (int i11 = 0; i11 < clipData.getItemCount(); i11++) {
                    ClipData.Item itemAt = clipData.getItemAt(i11);
                    C37572d.m154496a(f106126s, "Item [" + i11 + "]: " + itemAt.getUri().toString());
                    arrayList.add(itemAt.getUri().toString());
                }
            }
            if (intent.hasExtra("uris")) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("uris");
                for (int i12 = 0; i12 < parcelableArrayListExtra.size(); i12++) {
                    arrayList.add(((Uri) parcelableArrayListExtra.get(i12)).toString());
                }
            }
            if (arrayList.size() == 0 && intent.hasExtra("pick-result-data")) {
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("pick-result-data");
                for (int i13 = 0; i13 < parcelableArrayListExtra2.size(); i13++) {
                    arrayList.add(((Uri) parcelableArrayListExtra2.get(i13)).toString());
                }
            }
        }
        m113396u(arrayList);
    }

    /* renamed from: s */
    public final List<ChosenFile> m113394s(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            ChosenFile chosenFile = new ChosenFile();
            chosenFile.setQueryUri(str);
            chosenFile.setDirectoryType(Environment.DIRECTORY_DOCUMENTS);
            chosenFile.setType("file");
            arrayList.add(chosenFile);
        }
        return arrayList;
    }

    /* renamed from: u */
    public final void m113396u(List<String> list) {
        C28205b c28205b = new C28205b(m113429c(), m113394s(list), this.f106166f);
        c28205b.setFilePickerCallback(this);
        c28205b.setRequestId(this.f106165e);
        c28205b.start();
    }

    /* renamed from: v */
    public void m113397v(InterfaceC37276e interfaceC37276e) {
        this.f106127k = interfaceC37276e;
    }

    /* renamed from: w */
    public void m113398w(boolean z11) {
        this.f106129m = z11;
    }

    /* renamed from: x */
    public void m113399x(boolean z11) {
        this.f106130n = z11;
    }

    @Override // ky.InterfaceC37278g
    /* renamed from: x1 */
    public void mo113400x1(List<ChosenVideo> list) {
        this.f106134r = list;
        InterfaceC37276e interfaceC37276e = this.f106127k;
        if (interfaceC37276e != null) {
            interfaceC37276e.m153238y4(this.f106133q, list);
        }
    }

    /* renamed from: y */
    public void m113401y(boolean z11) {
        this.f106128l = z11;
    }

    /* renamed from: t */
    public void m113395t() {
        try {
            mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
        }
    }

    public C28198h(Fragment fragment) {
        super(fragment, InterfaceC28199i.f106142h);
        this.f106128l = true;
        this.f106129m = true;
        this.f106130n = true;
    }

    public C28198h(android.app.Fragment fragment) {
        super(fragment, InterfaceC28199i.f106142h);
        this.f106128l = true;
        this.f106129m = true;
        this.f106130n = true;
    }

    @Override // ky.InterfaceC37277f
    public void onError(String str) {
    }
}
