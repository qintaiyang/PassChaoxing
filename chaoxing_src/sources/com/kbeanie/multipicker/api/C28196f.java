package com.kbeanie.multipicker.api;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.entity.ChosenFile;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28202b;
import com.kbeanie.multipicker.core.threads.C28205b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import ky.InterfaceC37274c;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28196f extends AbstractC28202b {

    /* renamed from: m */
    public static final String f106123m = "f";

    /* renamed from: k */
    public InterfaceC37274c f106124k;

    /* renamed from: l */
    public String f106125l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.api.f$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$errorMessage;

        public a(String str) {
            this.val$errorMessage = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28196f.this.f106124k.onError(this.val$errorMessage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C28196f(Activity activity) {
        super(activity, InterfaceC28199i.f106139e);
        this.f106125l = "*/*";
    }

    /* renamed from: s */
    public void m113384s() {
        this.f106168h = true;
    }

    private void onError(String str) {
        try {
            if (this.f106124k != null) {
                ((Activity) m113429c()).runOnUiThread(new a(str));
            }
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    private List<ChosenFile> m113382t(List<String> list) {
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

    /* renamed from: w */
    private void m113383w(List<String> list) {
        C28205b c28205b = new C28205b(m113429c(), m113382t(list), this.f106166f);
        c28205b.setFilePickerCallback(this.f106124k);
        c28205b.setRequestId(this.f106165e);
        c28205b.start();
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: i */
    public String mo113356i() throws PickerException {
        if (this.f106124k == null) {
            throw new PickerException("FilePickerCallback is null!!! Please set one");
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(this.f106125l);
        Bundle bundle = this.f106167g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.addFlags(1);
        intent.addCategory("android.intent.category.OPENABLE");
        m113435j(intent, this.f106164d);
        return null;
    }

    /* renamed from: u */
    public final void m113385u(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent != null) {
            if (intent.getDataString() != null) {
                String dataString = intent.getDataString();
                C37572d.m154496a(f106123m, "handleFileData: " + dataString);
                arrayList.add(dataString);
            } else if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                C37572d.m154496a(f106123m, "handleFileData: Multiple files with ClipData");
                for (int i11 = 0; i11 < clipData.getItemCount(); i11++) {
                    ClipData.Item itemAt = clipData.getItemAt(i11);
                    C37572d.m154496a(f106123m, "Item [" + i11 + "]: " + itemAt.getUri().toString());
                    arrayList.add(itemAt.getUri().toString());
                }
            }
            if (intent.hasExtra("uris")) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("uris");
                for (int i12 = 0; i12 < parcelableArrayListExtra.size(); i12++) {
                    arrayList.add(((Uri) parcelableArrayListExtra.get(i12)).toString());
                }
            }
            m113383w(arrayList);
        }
    }

    /* renamed from: x */
    public void m113387x(InterfaceC37274c interfaceC37274c) {
        this.f106124k = interfaceC37274c;
    }

    /* renamed from: y */
    public void m113388y(String str) {
        this.f106125l = str;
    }

    public C28196f(Fragment fragment) {
        super(fragment, InterfaceC28199i.f106139e);
        this.f106125l = "*/*";
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: q */
    public void mo113357q(Intent intent) {
        m113385u(intent);
    }

    /* renamed from: v */
    public void m113386v() {
        try {
            mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
            if (this.f106124k != null) {
                this.f106124k.onError(e11.getMessage());
            }
        }
    }

    public C28196f(android.app.Fragment fragment) {
        super(fragment, InterfaceC28199i.f106139e);
        this.f106125l = "*/*";
    }
}
