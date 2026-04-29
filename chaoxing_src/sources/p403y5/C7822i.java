package p403y5;

import a5.b;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.android.log.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p363u5.AbstractC7384m;
import p413z5.C7906a;
import p413z5.C7908c;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y5.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7822i {

    /* renamed from: c */
    public static final int f24272c = 10000;

    /* renamed from: d */
    public static final int f24273d = 15;

    /* renamed from: e */
    public static final int f24274e = 20;

    /* renamed from: a */
    public final Map<String, C7908c> f24275a = new HashMap();

    /* renamed from: b */
    public C7908c f24276b;

    /* renamed from: c */
    public final List<C7908c> m25832c(List<AbstractC7384m> messageList) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC7384m> it = messageList.iterator();
        while (it.hasNext()) {
            C7908c c7908c = this.f24275a.get(it.next().m24700j());
            if (c7908c != null) {
                arrayList.add(c7908c);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: d */
    public void m25833d() {
        this.f24275a.clear();
        C7820g.m25825a(new File(C7820g.m25826b(b.f().g(), C7820g.f24270b)));
    }

    /* renamed from: e */
    public void m25834e(View view, AbstractC7384m message) {
        if (view == null) {
            return;
        }
        C7908c c7908c = new C7908c(message.m24700j(), message.m24692f());
        c7908c.f24701c = view.getMeasuredWidth();
        c7908c.f24702d = view.getMeasuredHeight();
        if (this.f24275a.containsKey(message.m24700j())) {
            return;
        }
        d.d().u().d("shotter::", "shot msg:" + message.m24700j());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-657672);
        view.draw(canvas);
        C7819f.m25820j(bitmapCreateBitmap, new File(C7820g.m25826b(view.getContext().getApplicationContext(), C7820g.f24270b), C7820g.m25829e(message.m24700j())));
        this.f24275a.put(message.m24700j(), c7908c);
    }

    /* renamed from: f */
    public void m25835f(View view) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-657672);
            view.draw(canvas);
            C7819f.m25820j(bitmapCreateBitmap, new File(C7820g.m25826b(view.getContext().getApplicationContext(), C7820g.f24270b), C7820g.m25829e("share_tag")));
            C7908c c7908c = new C7908c("share_tag", System.currentTimeMillis());
            this.f24276b = c7908c;
            c7908c.f24701c = bitmapCreateBitmap.getWidth();
            this.f24276b.f24702d = bitmapCreateBitmap.getHeight();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ File m25830a(File file, AiCallData aiCallData) {
        if (aiCallData.isSuccess() && aiCallData.getData() == Boolean.TRUE) {
            return file;
        }
        return null;
    }

    /* renamed from: b */
    public LiveData<File> m25831b(Context context, List<AbstractC7384m> messageList) {
        List<C7908c> listM25832c = m25832c(messageList);
        if (listM25832c.isEmpty()) {
            d.d().u().d("shotter::", "shot failed, no message shot");
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        Context applicationContext = context.getApplicationContext();
        int iM15540a = (int) C5133d.m15540a(applicationContext, 15.0f);
        int iM15540a2 = (int) C5133d.m15540a(applicationContext, 20.0f);
        ArrayList arrayList = new ArrayList();
        int i9 = 10000 - iM15540a2;
        Iterator<C7908c> it = listM25832c.iterator();
        int iMax = 0;
        int i10 = 0;
        while (true) {
            if (it.hasNext()) {
                C7908c next = it.next();
                iMax = Math.max(iMax, next.f24701c);
                int i11 = next.f24702d;
                i10 += i11 + iM15540a2;
                if (i10 < i9) {
                    arrayList.add(next);
                } else if (i9 - ((i10 - i11) - iM15540a2) > 0) {
                    arrayList.add(next);
                }
            } else {
                i9 = i10;
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(listM25832c.get(0));
        }
        C7908c c7908c = this.f24276b;
        if (c7908c != null) {
            arrayList.add(c7908c);
            i9 = i9 + iM15540a2 + this.f24276b.f24702d + (iM15540a2 * 2);
        }
        C7906a c7906a = new C7906a(iMax + (iM15540a * 2), i9);
        c7906a.m26124e(iM15540a);
        c7906a.m26125f(iM15540a2);
        final File file = new File(C7820g.m25826b(applicationContext, null), C7820g.m25827c());
        return Transformations.map(C7819f.m25816f(context, arrayList, c7906a, file), new l() { // from class: y5.h
            public final Object invoke(Object obj) {
                return C7822i.m25830a(file, (AiCallData) obj);
            }
        });
    }
}
