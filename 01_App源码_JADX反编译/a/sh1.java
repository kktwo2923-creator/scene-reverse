package a;

import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class sh1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ xg1 h;
    public final /* synthetic */ Runnable i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh1(xg1 xg1Var, Runnable runnable, kz kzVar) {
        super(2, kzVar);
        this.h = xg1Var;
        this.i = runnable;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new sh1(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            obj = this.h.r(null, this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            fq fqVar = Scene.e;
            nv1.M(this.i);
        } else {
            fq fqVar2 = Scene.e;
            String string = nv1.u().getString(R.string.license_no_response);
            xk1.z(string, "Scene.context.getString(…ring.license_no_response)");
            nv1.Y(string, 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((sh1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
