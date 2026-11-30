package a;

import android.os.Handler;
import com.omarea.Scene;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class lg1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg1(String str, kz kzVar) {
        super(2, kzVar);
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new lg1(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            fq fqVar = Scene.e;
            gh0 gh0Var = new gh0(nv1.u());
            if (!gh0.i) {
                gh0Var.e.addView(gh0Var.b, gh0Var.d);
                gh0.i = true;
                ArrayList arrayList = ge0.f180a;
                ge0.c(gh0Var.h);
                Handler handler = gh0Var.f;
                z9 z9Var = gh0Var.g;
                handler.removeCallbacks(z9Var);
                handler.postDelayed(z9Var, 3000L);
            }
            this.g = 1;
            if (q30.I(200L, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        ArrayList arrayList2 = ge0.f180a;
        ge0.a(ne0.x, sq.e2(new y61("json", this.h)));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((lg1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
