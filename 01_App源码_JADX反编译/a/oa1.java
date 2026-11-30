package a;

import android.view.Choreographer;

/* loaded from: classes.dex */
public abstract class oa1 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new na1(0, runnable));
    }
}
