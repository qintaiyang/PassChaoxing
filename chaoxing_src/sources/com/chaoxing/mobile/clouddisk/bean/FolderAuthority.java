package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FolderAuthority implements Parcelable {
    public static final Parcelable.Creator<FolderAuthority> CREATOR = new C10329a();
    private int create;
    private int delete;
    private int download;
    private int edit;
    private int forward;
    private int move;
    private int open;
    private int rename;
    private int role;
    private String roleStr;
    private int save;
    private int upload;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.FolderAuthority$a */
    public class C10329a implements Parcelable.Creator<FolderAuthority> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FolderAuthority createFromParcel(Parcel in2) {
            return new FolderAuthority(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FolderAuthority[] newArray(int size) {
            return new FolderAuthority[size];
        }
    }

    public FolderAuthority() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FolderAuthority(Parcel in2) {
        this.create = in2.readInt();
        this.delete = in2.readInt();
        this.download = in2.readInt();
        this.edit = in2.readInt();
        this.forward = in2.readInt();
        this.move = in2.readInt();
        this.open = in2.readInt();
        this.rename = in2.readInt();
        this.role = in2.readInt();
        this.roleStr = in2.readString();
        this.save = in2.readInt();
        this.upload = in2.readInt();
    }

    public int getCreate() {
        return this.create;
    }

    public int getDelete() {
        return this.delete;
    }

    public int getDownload() {
        return this.download;
    }

    public int getEdit() {
        return this.edit;
    }

    public int getForward() {
        return this.forward;
    }

    public int getMove() {
        return this.move;
    }

    public int getOpen() {
        return this.open;
    }

    public int getRename() {
        return this.rename;
    }

    public int getRole() {
        return this.role;
    }

    public String getRoleStr() {
        return this.roleStr;
    }

    public int getSave() {
        return this.save;
    }

    public int getUpload() {
        return this.upload;
    }

    public void setCreate(int create) {
        this.create = create;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public void setDownload(int download) {
        this.download = download;
    }

    public void setEdit(int edit) {
        this.edit = edit;
    }

    public void setForward(int forward) {
        this.forward = forward;
    }

    public void setMove(int move) {
        this.move = move;
    }

    public void setOpen(int open) {
        this.open = open;
    }

    public void setRename(int rename) {
        this.rename = rename;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setRoleStr(String roleStr) {
        this.roleStr = roleStr;
    }

    public void setSave(int save) {
        this.save = save;
    }

    public void setUpload(int upload) {
        this.upload = upload;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.create);
        dest.writeInt(this.delete);
        dest.writeInt(this.download);
        dest.writeInt(this.edit);
        dest.writeInt(this.forward);
        dest.writeInt(this.move);
        dest.writeInt(this.open);
        dest.writeInt(this.rename);
        dest.writeInt(this.role);
        dest.writeString(this.roleStr);
        dest.writeInt(this.save);
        dest.writeInt(this.upload);
    }
}
