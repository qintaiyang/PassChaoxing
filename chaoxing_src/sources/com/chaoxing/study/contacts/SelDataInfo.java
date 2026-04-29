package com.chaoxing.study.contacts;

import android.os.Parcelable;
import com.chaoxing.mobile.notify.bean.SelReceiverInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelDataInfo extends ArrayList<SelReceiverInfo> {
    public void addItem(Parcelable obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof SelReceiverInfo) {
            addItem((SelReceiverInfo) obj);
        } else {
            addItem(new SelReceiverInfo(obj));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int indexOf(Object o11) {
        return o11 instanceof SelReceiverInfo ? super.indexOf(o11) : o11 instanceof Parcelable ? super.indexOf(new SelReceiverInfo((Parcelable) o11)) : super.indexOf(o11);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object o11) {
        return o11 instanceof SelReceiverInfo ? super.remove(o11) : o11 instanceof Parcelable ? super.remove(new SelReceiverInfo((Parcelable) o11)) : super.remove(o11);
    }

    public void addItem(SelReceiverInfo selReceiverInfo) {
        if (selReceiverInfo == null || contains(selReceiverInfo)) {
            return;
        }
        add(selReceiverInfo);
    }
}
