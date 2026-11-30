package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClockFaceView c;

    public b(ClockFaceView clockFaceView) {
        this.c = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.c;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.u.f) - clockFaceView.C;
        if (height != clockFaceView.s) {
            clockFaceView.s = height;
            clockFaceView.g();
            int i = clockFaceView.s;
            ClockHandView clockHandView = clockFaceView.u;
            clockHandView.n = i;
            clockHandView.invalidate();
        }
        return true;
    }
}
