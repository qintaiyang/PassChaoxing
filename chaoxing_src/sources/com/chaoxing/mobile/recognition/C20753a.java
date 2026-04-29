package com.chaoxing.mobile.recognition;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.ocr.model.ImageOcrResult;
import com.chaoxing.study.account.AccountManager;
import gq.C33380b;
import java.io.File;
import p521dq.C32638a;
import p719kl.C35319a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.recognition.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20753a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recognition.a$a */
    public class a implements Observer<ImageOcrResult> {

        /* renamed from: a */
        public final /* synthetic */ b f76231a;

        public a(final b val$listener) {
            this.f76231a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ImageOcrResult result) {
            if (result == null || !result.isSuccess()) {
                b bVar = this.f76231a;
                if (bVar != null) {
                    bVar.onResult(result.getMsg());
                    return;
                }
                return;
            }
            if (result.getData() == null || result.getData().getItemList().isEmpty()) {
                return;
            }
            String strM135243a = C33380b.m135243a(result.getData());
            b bVar2 = this.f76231a;
            if (bVar2 != null) {
                bVar2.onResult(strM135243a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recognition.a$b */
    public interface b {
        void onResult(String result);
    }

    /* renamed from: a */
    public static void m82110a(Context activity, LifecycleOwner owner, String filePath, final b listener) {
        C32638a.m132639a(activity, Uri.fromFile(new File(C35319a.m140660a(activity).getAbsolutePath()))).m132641b("1").m132642c(AccountManager.m97946E().m97969F().getPuid()).mo132640a().observe(owner, new a(listener));
    }
}
