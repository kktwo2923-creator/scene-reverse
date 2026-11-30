package a;

import androidx.lifecycle.LifecycleCoroutineScopeImpl;

/* loaded from: classes.dex */
public final class gy0 extends om1 implements as0 {
    public /* synthetic */ Object g;
    public final /* synthetic */ LifecycleCoroutineScopeImpl h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy0(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, kz kzVar) {
        super(2, kzVar);
        this.h = lifecycleCoroutineScopeImpl;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        gy0 gy0Var = new gy0(this.h, kzVar);
        gy0Var.g = obj;
        return gy0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [a.ky0, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        l00 l00Var = (l00) this.g;
        ?? r0 = this.h;
        if (((androidx.lifecycle.a) ((LifecycleCoroutineScopeImpl) r0).c).d.compareTo(ey0.d) >= 0) {
            ((LifecycleCoroutineScopeImpl) r0).c.a(r0);
        } else {
            q30.j(l00Var.b(), null);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        gy0 gy0Var = (gy0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        gy0Var.e(ur1Var);
        return ur1Var;
    }
}
