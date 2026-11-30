package a;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class um1 implements Runnable {
    public final View c;
    public final boolean d;
    public final /* synthetic */ SwipeDismissBehavior e;

    public um1(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.e = swipeDismissBehavior;
        this.c = view;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wr wrVar;
        SwipeDismissBehavior swipeDismissBehavior = this.e;
        wt1 wt1Var = swipeDismissBehavior.f794a;
        View view = this.c;
        if (wt1Var != null && wt1Var.g()) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.m(view, this);
        } else {
            if (!this.d || (wrVar = swipeDismissBehavior.b) == null) {
                return;
            }
            wrVar.a(view);
        }
    }
}
