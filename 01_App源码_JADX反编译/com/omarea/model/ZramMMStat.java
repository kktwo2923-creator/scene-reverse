package com.omarea.model;

import a.xk1;

/* loaded from: classes.dex */
public final class ZramMMStat {
    private boolean abnormal;
    private int totalReadKB;
    private int totalWriteKB;
    private String origDataSize = "";
    private String comprDataSize = "";
    private String memUsed = "";
    private String memLimit = "";
    private String memUsedMax = "";

    public final boolean getAbnormal() {
        return this.abnormal;
    }

    public final String getComprDataSize() {
        return this.comprDataSize;
    }

    public final String getMemLimit() {
        return this.memLimit;
    }

    public final String getMemUsed() {
        return this.memUsed;
    }

    public final String getMemUsedMax() {
        return this.memUsedMax;
    }

    public final String getOrigDataSize() {
        return this.origDataSize;
    }

    public final int getTotalReadKB() {
        return this.totalReadKB;
    }

    public final int getTotalWriteKB() {
        return this.totalWriteKB;
    }

    public final void setAbnormal(boolean z) {
        this.abnormal = z;
    }

    public final void setComprDataSize(String str) {
        xk1.A(str, "<set-?>");
        this.comprDataSize = str;
    }

    public final void setMemLimit(String str) {
        xk1.A(str, "<set-?>");
        this.memLimit = str;
    }

    public final void setMemUsed(String str) {
        xk1.A(str, "<set-?>");
        this.memUsed = str;
    }

    public final void setMemUsedMax(String str) {
        xk1.A(str, "<set-?>");
        this.memUsedMax = str;
    }

    public final void setOrigDataSize(String str) {
        xk1.A(str, "<set-?>");
        this.origDataSize = str;
    }

    public final void setTotalReadKB(int i) {
        this.totalReadKB = i;
    }

    public final void setTotalWriteKB(int i) {
        this.totalWriteKB = i;
    }
}
