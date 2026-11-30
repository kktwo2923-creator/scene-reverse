package a;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final class qw1 implements Runnable {
    public final /* synthetic */ View c;
    public final /* synthetic */ sn d;
    public final /* synthetic */ ValueAnimator e;

    public qw1(View view, ww1 ww1Var, sn snVar, ValueAnimator valueAnimator) {
        this.c = view;
        this.d = snVar;
        this.e = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sw1.h(this.c, this.d);
        this.e.start();
    }
}
