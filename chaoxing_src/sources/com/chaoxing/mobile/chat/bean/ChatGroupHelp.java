package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatGroupHelp implements Parcelable {
    public static final Parcelable.Creator<ChatGroupHelp> CREATOR = new C8567a();

    /* renamed from: id */
    private String f28136id;
    private List<String> listMember;
    private String members;
    private int membersSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatGroupHelp$a */
    public class C8567a implements Parcelable.Creator<ChatGroupHelp> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatGroupHelp createFromParcel(Parcel source) {
            return new ChatGroupHelp(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatGroupHelp[] newArray(int size) {
            return new ChatGroupHelp[size];
        }
    }

    public ChatGroupHelp() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatGroupHelp(Parcel in2) {
        this.f28136id = in2.readString();
        this.members = in2.readString();
        this.membersSize = in2.readInt();
        this.listMember = in2.createStringArrayList();
    }

    public String getId() {
        return this.f28136id;
    }

    public List<String> getListMember() {
        return this.listMember;
    }

    public String getMembers() {
        return this.members;
    }

    public int getMembersSize() {
        return this.membersSize;
    }

    public void setId(String id2) {
        this.f28136id = id2;
    }

    public void setListMember(List<String> listMember) {
        this.listMember = listMember;
        StringBuilder sb2 = new StringBuilder();
        if (listMember != null) {
            Iterator<String> it = listMember.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
        }
        this.members = sb2.toString();
    }

    public void setMembers(String members) {
        this.members = members;
        this.listMember = new ArrayList();
        if (TextUtils.isEmpty(members)) {
            return;
        }
        for (String str : members.split(",")) {
            if (!TextUtils.isEmpty(str)) {
                this.listMember.add(str);
            }
        }
    }

    public void setMembersSize(int membersSize) {
        this.membersSize = membersSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f28136id);
        dest.writeString(this.members);
        dest.writeInt(this.membersSize);
        dest.writeStringList(this.listMember);
    }
}
