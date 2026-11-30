package com.omarea.model;

import a.c41;
import a.xk1;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class MagiskModuleUnofficial extends c41 implements Serializable {
    private long uploadTime;
    private String downloadUrl = "";
    private String detailUrl = "";
    private String detailContent = "";
    private String uid = "";

    public final String getDetailContent() {
        return this.detailContent;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getUid() {
        return this.uid;
    }

    public final long getUploadTime() {
        return this.uploadTime;
    }

    public final void setDetailContent(String str) {
        xk1.A(str, "<set-?>");
        this.detailContent = str;
    }

    public final void setDetailUrl(String str) {
        xk1.A(str, "<set-?>");
        this.detailUrl = str;
    }

    public final void setDownloadUrl(String str) {
        xk1.A(str, "<set-?>");
        this.downloadUrl = str;
    }

    public final void setUid(String str) {
        xk1.A(str, "<set-?>");
        this.uid = str;
    }

    public final void setUploadTime(long j) {
        this.uploadTime = j;
    }
}
