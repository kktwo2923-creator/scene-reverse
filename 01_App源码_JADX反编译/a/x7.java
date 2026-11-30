package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class x7 extends om1 implements as0 {
    public vf0 g;
    public int h;
    public final /* synthetic */ ActivityFastShare i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(ActivityFastShare activityFastShare, kz kzVar) {
        super(2, kzVar);
        this.i = activityFastShare;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new x7(this.i, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0085 -> B:16:0x003d). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        x7 x7Var;
        m00 m00Var;
        x7 x7Var2;
        vf0 vf0Var;
        Object D;
        m00 m00Var2 = m00.c;
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    xk1.B1(obj);
                    m00Var = m00Var2;
                    x7Var2 = this;
                    vf0Var = (vf0) obj;
                    if (vf0Var != null) {
                    }
                    x7Var2.g = null;
                    x7Var2.h = 4;
                    if (q30.I(1000L, x7Var2) == m00Var) {
                    }
                } else if (i == 3) {
                    vf0 vf0Var2 = this.g;
                    xk1.B1(obj);
                    vf0Var = vf0Var2;
                    m00Var = m00Var2;
                    x7Var2 = this;
                    fq fqVar = Scene.e;
                    nv1.M(new vp(x7Var2.i, 23, vf0Var));
                    x7Var2.g = null;
                    x7Var2.h = 4;
                    if (q30.I(1000L, x7Var2) == m00Var) {
                        return m00Var;
                    }
                    x7Var = x7Var2;
                    m00Var2 = m00Var;
                    mz mzVar = mz.e;
                    x7Var.h = 2;
                    D = mzVar.D(x7Var);
                    if (D != m00Var2) {
                        return m00Var2;
                    }
                    m00 m00Var3 = m00Var2;
                    x7Var2 = x7Var;
                    obj = D;
                    m00Var = m00Var3;
                    vf0Var = (vf0) obj;
                    if (vf0Var != null) {
                        ActivityFastShare activityFastShare = x7Var2.i;
                        if (activityFastShare.N != null) {
                            j40 j40Var = za0.f763a;
                            y01 y01Var = a11.f10a;
                            w7 w7Var = new w7(activityFastShare, null);
                            x7Var2.g = vf0Var;
                            x7Var2.h = 3;
                            if (q30.L1(y01Var, w7Var, x7Var2) == m00Var) {
                                return m00Var;
                            }
                        }
                        fq fqVar2 = Scene.e;
                        nv1.M(new vp(x7Var2.i, 23, vf0Var));
                    }
                    x7Var2.g = null;
                    x7Var2.h = 4;
                    if (q30.I(1000L, x7Var2) == m00Var) {
                    }
                } else if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            xk1.B1(obj);
        } else {
            xk1.B1(obj);
            this.h = 1;
            if (q30.I(2000L, this) == m00Var2) {
                return m00Var2;
            }
        }
        x7Var = this;
        mz mzVar2 = mz.e;
        x7Var.h = 2;
        D = mzVar2.D(x7Var);
        if (D != m00Var2) {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((x7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
