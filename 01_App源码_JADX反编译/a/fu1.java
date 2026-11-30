package a;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class fu1 extends re1 implements as0 {
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(View view, kz kzVar) {
        super(kzVar);
        this.g = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        fu1 fu1Var = new fu1(this.g, kzVar);
        fu1Var.f = obj;
        return fu1Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.e;
        View view = this.g;
        if (i == 0) {
            xk1.B1(obj);
            tj1 tj1Var = (tj1) this.f;
            this.f = tj1Var;
            this.e = 1;
            tj1Var.b(view, this);
            return m00Var;
        }
        if (i == 1) {
            tj1 tj1Var2 = (tj1) this.f;
            xk1.B1(obj);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                xk1.A(viewGroup, "<this>");
                yt1 yt1Var = new yt1(3, new zt1(viewGroup, null));
                this.f = null;
                this.e = 2;
                if (tj1Var2.c(yt1Var, this) == m00Var) {
                    return m00Var;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((fu1) a((tj1) obj, (kz) obj2)).e(ur1.f627a);
    }
}
