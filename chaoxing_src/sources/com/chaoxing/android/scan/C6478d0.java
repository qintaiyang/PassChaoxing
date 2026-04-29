package com.chaoxing.android.scan;

import android.hardware.Camera;
import android.util.Size;
import androidx.annotation.NonNull;
import ba.C2934b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.scan.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6478d0 {

    /* renamed from: a */
    public static final Size f20006a = new Size(720, 720);

    /* renamed from: b */
    public static final Size f20007b = new Size(1920, 1080);

    /* renamed from: c */
    public static final Comparator<Camera.Size> f20008c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.d0$a */
    public class a implements Comparator<Camera.Size> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Camera.Size size, Camera.Size size2) {
            return Long.compare(size.width * size.height, size2.width * size2.height);
        }
    }

    /* renamed from: a */
    public static Camera.Size m23585a(@NonNull List<Camera.Size> list, Size size) {
        String str;
        Iterator<Camera.Size> it = list.iterator();
        while (it.hasNext()) {
            Camera.Size next = it.next();
            if (next.width < next.height) {
                it.remove();
            }
        }
        ArrayList<Camera.Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, f20008c);
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str2 = "";
            if (!it2.hasNext()) {
                break;
            }
            Camera.Size size2 = (Camera.Size) it2.next();
            sb2.append(size2.width);
            sb2.append("x");
            sb2.append(size2.height);
            if (it2.hasNext()) {
                str2 = ", ";
            }
            sb2.append(str2);
        }
        C2934b.m4126j().m4162i(C6475c.f19994a).m4154a("sorted supported picture size: " + ((Object) sb2));
        StringBuilder sb3 = new StringBuilder();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Camera.Size size3 = (Camera.Size) it3.next();
            int i11 = size3.width * size3.height;
            Size size4 = f20006a;
            if (i11 >= size4.getWidth() * size4.getHeight()) {
                int i12 = size3.width * size3.height;
                Size size5 = f20007b;
                if (i12 <= size5.getWidth() * size5.getHeight()) {
                    sb3.append(size3.width);
                    sb3.append("x");
                    sb3.append(size3.height);
                    if (!it3.hasNext()) {
                        str = "";
                    } else {
                        str = ", ";
                    }
                    sb3.append(str);
                }
            }
            it3.remove();
        }
        C2934b.f fVarM4162i = C2934b.m4126j().m4162i(C6475c.f19994a);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("interval supported picture size（");
        Size size6 = f20006a;
        sb4.append(size6.getWidth());
        sb4.append("x");
        sb4.append(size6.getHeight());
        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        Size size7 = f20007b;
        sb4.append(size7.getWidth());
        sb4.append("x");
        sb4.append(size7.getHeight());
        sb4.append("）: ");
        sb4.append((Object) sb3);
        fVarM4162i.m4154a(sb4.toString());
        C2934b.m4126j().m4162i(C6475c.f19994a).m4154a("preview view size: " + size.getWidth() + "x" + size.getHeight());
        float fMax = ((float) Math.max(size.getWidth(), size.getHeight())) / ((float) Math.min(size.getWidth(), size.getHeight()));
        Camera.Size size8 = null;
        for (Camera.Size size9 : arrayList) {
            if (Math.abs(fMax - (size9.width / size9.height)) < Float.POSITIVE_INFINITY) {
                size8 = size9;
            }
        }
        if (size8 == null) {
            size8 = list.get(list.size() - 1);
        }
        C2934b.m4126j().m4162i(C6475c.f19994a).m4154a("optimal picture size: " + size8.width + "x" + size8.height);
        return size8;
    }

    /* renamed from: b */
    public static Camera.Size m23586b(@NonNull List<Camera.Size> list, Size size) {
        String str;
        Iterator<Camera.Size> it = list.iterator();
        while (it.hasNext()) {
            Camera.Size next = it.next();
            if (next.width < next.height) {
                it.remove();
            }
        }
        ArrayList<Camera.Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, f20008c);
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str2 = "";
            if (!it2.hasNext()) {
                break;
            }
            Camera.Size size2 = (Camera.Size) it2.next();
            sb2.append(size2.width);
            sb2.append("x");
            sb2.append(size2.height);
            if (it2.hasNext()) {
                str2 = ", ";
            }
            sb2.append(str2);
        }
        C2934b.m4126j().m4162i(C6475c.f19994a).m4154a("sorted supported preview size list: " + ((Object) sb2));
        StringBuilder sb3 = new StringBuilder();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Camera.Size size3 = (Camera.Size) it3.next();
            int i11 = size3.width * size3.height;
            Size size4 = f20006a;
            if (i11 >= size4.getWidth() * size4.getHeight()) {
                int i12 = size3.width * size3.height;
                Size size5 = f20007b;
                if (i12 <= size5.getWidth() * size5.getHeight()) {
                    sb3.append(size3.width);
                    sb3.append("x");
                    sb3.append(size3.height);
                    if (!it3.hasNext()) {
                        str = "";
                    } else {
                        str = ", ";
                    }
                    sb3.append(str);
                }
            }
            it3.remove();
        }
        C2934b.f fVarM4162i = C2934b.m4126j().m4162i(C6475c.f19994a);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("interval supported preview size（");
        Size size6 = f20006a;
        sb4.append(size6.getWidth());
        sb4.append("x");
        sb4.append(size6.getHeight());
        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        Size size7 = f20007b;
        sb4.append(size7.getWidth());
        sb4.append("x");
        sb4.append(size7.getHeight());
        sb4.append("）: ");
        sb4.append((Object) sb3);
        fVarM4162i.m4154a(sb4.toString());
        C2934b.m4126j().m4162i(C6475c.f19994a).m4154a("expect size: " + size.getWidth() + "x" + size.getHeight());
        float fMax = ((float) Math.max(size.getWidth(), size.getHeight())) / ((float) Math.min(size.getWidth(), size.getHeight()));
        Camera.Size size8 = null;
        for (Camera.Size size9 : arrayList) {
            if (Math.abs(fMax - (size9.width / size9.height)) < Float.POSITIVE_INFINITY) {
                size8 = size9;
            }
        }
        if (size8 == null) {
            size8 = list.get(list.size() - 1);
        }
        C2934b.m4126j().m4162i(C6475c.f19994a).m4154a("optimal preview size: " + size8.width + "x" + size8.height);
        return size8;
    }
}
