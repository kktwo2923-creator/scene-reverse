package a;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class l40 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f339a = 0;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public l40(p40 p40Var, ViewGroup viewGroup, View view, n40 n40Var) {
        this.e = p40Var;
        this.b = viewGroup;
        this.c = view;
        this.d = n40Var;
    }

    public l40(ViewGroup viewGroup, tm0 tm0Var, go0 go0Var, iu iuVar) {
        this.b = viewGroup;
        this.c = tm0Var;
        this.d = go0Var;
        this.e = iuVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i = this.f339a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                viewGroup.post(new ym0(1, this));
                break;
            default:
                viewGroup.post(new ym0(0, this));
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
