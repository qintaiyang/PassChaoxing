package com.toofifi.mobile.utils;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import java.io.File;
import java.util.LinkedHashMap;
import t20.C40137h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.utils.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC30696l implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f117366a;

    /* renamed from: a */
    final /* synthetic */ LinkedHashMap f117367a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30696l(Context context, LinkedHashMap linkedHashMap) {
        this.f117366a = context;
        this.f117367a = linkedHashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Cursor cursorQuery = this.f117366a.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "bucket_display_name", "_display_name", "datetaken", "_size"}, "(mime_type=? or mime_type=? or mime_type=? or mime_type=? ) and _size > 0", new String[]{"image/jpg", "image/png", "image/jpeg", "image/gif"}, "datetaken desc");
        Log.e("ThumbUtils", cursorQuery.getCount() + "");
        String string = this.f117366a.getText(C30454R.string.pic_all).toString();
        this.f117367a.put(string, new C40137h(string, string, cursorQuery.getCount()));
        while (cursorQuery.moveToNext()) {
            cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("bucket_display_name"));
            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("datetaken"));
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("_size"));
            File parentFile = new File(string2).getParentFile();
            if (parentFile != null) {
                String lowerCase = parentFile.getAbsolutePath().toLowerCase();
                if (!this.f117367a.containsKey(lowerCase)) {
                    this.f117367a.put(lowerCase, new C40137h(lowerCase, string3, 0));
                }
                C40137h.b bVar = new C40137h.b(string2, string2, string4, j11, i11);
                ((C40137h) this.f117367a.get(lowerCase)).f146292c.add(bVar);
                ((C40137h) this.f117367a.get(lowerCase)).f146295f++;
                ((C40137h) this.f117367a.get(string)).f146292c.add(bVar);
            }
        }
        cursorQuery.close();
        C30496d.m123640d().m123646g(InterfaceC40426f.f147483Z);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
