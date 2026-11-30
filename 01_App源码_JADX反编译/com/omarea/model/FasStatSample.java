package com.omarea.model;

import a.jw0;
import a.t30;
import a.xk1;

/* loaded from: classes.dex */
public final class FasStatSample {
    public static final Companion Companion = new Companion(null);
    private FasAction action = FasAction.None;
    private int downDelay;
    private int frameTime;
    private int freqChanged;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(t30 t30Var) {
            this();
        }

        public final FasStatSample fromJson(jw0 jw0Var) {
            xk1.A(jw0Var, "json");
            FasStatSample fasStatSample = new FasStatSample();
            Double E1 = xk1.E1(jw0Var.f295a.get("ft"));
            fasStatSample.setFrameTime((int) (E1 != null ? E1.doubleValue() : Double.NaN));
            fasStatSample.setAction(FasAction.Companion.fromInt(jw0Var.k("action", 0)));
            fasStatSample.setDownDelay(jw0Var.k("down_delay", 0));
            fasStatSample.setFreqChanged(jw0Var.k("freq_changed", 0));
            return fasStatSample;
        }
    }

    public final FasAction getAction() {
        return this.action;
    }

    public final int getDownDelay() {
        return this.downDelay;
    }

    public final int getFrameTime() {
        return this.frameTime;
    }

    public final int getFreqChanged() {
        return this.freqChanged;
    }

    public final void setAction(FasAction fasAction) {
        xk1.A(fasAction, "<set-?>");
        this.action = fasAction;
    }

    public final void setDownDelay(int i) {
        this.downDelay = i;
    }

    public final void setFrameTime(int i) {
        this.frameTime = i;
    }

    public final void setFreqChanged(int i) {
        this.freqChanged = i;
    }
}
