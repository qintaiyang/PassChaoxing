package com.kbeanie.multipicker.api;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.entity.ChosenAudio;
import com.kbeanie.multipicker.api.entity.ChosenFile;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28202b;
import com.kbeanie.multipicker.core.threads.C28204a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import ky.InterfaceC37272a;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28186a extends AbstractC28202b {

    /* renamed from: m */
    public static final String f106113m = "a";

    /* renamed from: k */
    public InterfaceC37272a f106114k;

    /* renamed from: l */
    public String f106115l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.kbeanie.multipicker.api.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$errorMessage;

        public a(String str) {
            this.val$errorMessage = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28186a.this.f106114k.onError(this.val$errorMessage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C28186a(Activity activity) {
        super(activity, InterfaceC28199i.f106141g);
        this.f106115l = "audio/*";
    }

    /* renamed from: s */
    public void m113358s() {
        this.f106168h = true;
    }

    private void onError(String str) {
        try {
            if (this.f106114k != null) {
                ((Activity) m113429c()).runOnUiThread(new a(str));
            }
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    private List<ChosenFile> m113355t(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            ChosenAudio chosenAudio = new ChosenAudio();
            chosenAudio.setQueryUri(str);
            chosenAudio.setDirectoryType(Environment.DIRECTORY_MUSIC);
            chosenAudio.setType("audio");
            arrayList.add(chosenAudio);
        }
        return arrayList;
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: i */
    public String mo113356i() throws PickerException {
        if (this.f106114k == null) {
            throw new PickerException("AudioPickerCallback is null!!! Please set one");
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(this.f106115l);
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
    public final void m113359u(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent != null) {
            if (intent.getDataString() != null) {
                String dataString = intent.getDataString();
                C37572d.m154496a(f106113m, "handleAudioData: " + dataString);
                arrayList.add(dataString);
            } else if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                C37572d.m154496a(f106113m, "handleAudioData: Multiple audios with ClipData");
                for (int i11 = 0; i11 < clipData.getItemCount(); i11++) {
                    ClipData.Item itemAt = clipData.getItemAt(i11);
                    C37572d.m154496a(f106113m, "Item [" + i11 + "]: " + itemAt.getUri().toString());
                    arrayList.add(itemAt.getUri().toString());
                }
            }
            if (intent.hasExtra("uris")) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("uris");
                for (int i12 = 0; i12 < parcelableArrayListExtra.size(); i12++) {
                    arrayList.add(((Uri) parcelableArrayListExtra.get(i12)).toString());
                }
            }
            m113361w(arrayList);
        }
    }

    /* renamed from: w */
    public final void m113361w(List<String> list) {
        C28204a c28204a = new C28204a(m113429c(), m113355t(list), this.f106166f);
        c28204a.setRequestId(this.f106165e);
        c28204a.setAudioPickerCallback(this.f106114k);
        c28204a.start();
    }

    /* renamed from: x */
    public void m113362x(InterfaceC37272a interfaceC37272a) {
        this.f106114k = interfaceC37272a;
    }

    /* renamed from: y */
    public void m113363y(String str) {
        this.f106115l = str;
    }

    public C28186a(Fragment fragment) {
        super(fragment, InterfaceC28199i.f106141g);
        this.f106115l = "audio/*";
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: q */
    public void mo113357q(Intent intent) {
        m113359u(intent);
    }

    /* renamed from: v */
    public void m113360v() {
        try {
            mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
            if (this.f106114k != null) {
                this.f106114k.onError(e11.getMessage());
            }
        }
    }

    public C28186a(android.app.Fragment fragment) {
        super(fragment, InterfaceC28199i.f106141g);
        this.f106115l = "audio/*";
    }
}
