package a;

import android.transition.Transition;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xp0 implements Transition.TransitionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f721a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ zp0 g;

    public xp0(zp0 zp0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.g = zp0Var;
        this.f721a = obj;
        this.b = arrayList;
        this.c = obj2;
        this.d = arrayList2;
        this.e = obj3;
        this.f = arrayList3;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        zp0 zp0Var = this.g;
        Object obj = this.f721a;
        if (obj != null) {
            zp0Var.v(obj, this.b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            zp0Var.v(obj2, this.d, null);
        }
        Object obj3 = this.e;
        if (obj3 != null) {
            zp0Var.v(obj3, this.f, null);
        }
    }
}
