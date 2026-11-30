package com.omarea.model;

import a.xk1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class FastStatData {
    private ArrayList<FasStatSample> samples = new ArrayList<>();
    private double targetFPS;

    public final ArrayList<FasStatSample> getSamples() {
        return this.samples;
    }

    public final double getTargetFPS() {
        return this.targetFPS;
    }

    public final void setSamples(ArrayList<FasStatSample> arrayList) {
        xk1.A(arrayList, "<set-?>");
        this.samples = arrayList;
    }

    public final void setTargetFPS(double d) {
        this.targetFPS = d;
    }
}
