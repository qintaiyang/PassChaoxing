package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.route.BikingRouteLine;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import com.baidu.mapapi.search.route.TransitRouteLine;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RouteLine<T extends RouteStep> implements Parcelable {

    /* renamed from: a */
    private RouteNode f13470a;

    /* renamed from: b */
    private RouteNode f13471b;

    /* renamed from: c */
    private String f13472c;

    /* renamed from: d */
    private List<T> f13473d;

    /* renamed from: e */
    private int f13474e;

    /* renamed from: f */
    private int f13475f;

    /* renamed from: g */
    TYPE f13476g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TYPE {
        DRIVESTEP(0),
        TRANSITSTEP(1),
        WALKSTEP(2),
        BIKINGSTEP(3);


        /* renamed from: b */
        private int f13478b;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m14605a() {
            return this.f13478b;
        }

        TYPE(int i11) {
            this.f13478b = i11;
        }
    }

    public RouteLine() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteLine(Parcel parcel) {
        int i11 = parcel.readInt();
        this.f13470a = (RouteNode) parcel.readValue(RouteNode.class.getClassLoader());
        this.f13471b = (RouteNode) parcel.readValue(RouteNode.class.getClassLoader());
        this.f13472c = parcel.readString();
        if (i11 == 0) {
            this.f13473d = parcel.createTypedArrayList(DrivingRouteLine.DrivingStep.CREATOR);
        } else if (i11 == 1) {
            this.f13473d = parcel.createTypedArrayList(TransitRouteLine.TransitStep.CREATOR);
        } else if (i11 == 2) {
            this.f13473d = parcel.createTypedArrayList(WalkingRouteLine.WalkingStep.CREATOR);
        } else if (i11 == 3) {
            this.f13473d = parcel.createTypedArrayList(BikingRouteLine.BikingStep.CREATOR);
        }
        this.f13474e = parcel.readInt();
        this.f13475f = parcel.readInt();
    }

    public List<T> getAllStep() {
        return this.f13473d;
    }

    public int getDistance() {
        return this.f13474e;
    }

    public int getDuration() {
        return this.f13475f;
    }

    public RouteNode getStarting() {
        return this.f13470a;
    }

    public RouteNode getTerminal() {
        return this.f13471b;
    }

    public String getTitle() {
        return this.f13472c;
    }

    public TYPE getType() {
        return this.f13476g;
    }

    public void setDistance(int i11) {
        this.f13474e = i11;
    }

    public void setDuration(int i11) {
        this.f13475f = i11;
    }

    public void setStarting(RouteNode routeNode) {
        this.f13470a = routeNode;
    }

    public void setSteps(List<T> list) {
        this.f13473d = list;
    }

    public void setTerminal(RouteNode routeNode) {
        this.f13471b = routeNode;
    }

    public void setTitle(String str) {
        this.f13472c = str;
    }

    public void setType(TYPE type) {
        this.f13476g = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        TYPE type = this.f13476g;
        if (type != null) {
            parcel.writeInt(type.m14605a());
        } else {
            parcel.writeInt(10);
        }
        parcel.writeValue(this.f13470a);
        parcel.writeValue(this.f13471b);
        parcel.writeString(this.f13472c);
        if (this.f13476g != null) {
            parcel.writeTypedList(this.f13473d);
        }
        parcel.writeInt(this.f13474e);
        parcel.writeInt(this.f13475f);
    }
}
