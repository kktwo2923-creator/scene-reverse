package a;

import android.content.pm.ActivityInfo;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class rh extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityInfo h;
    public final /* synthetic */ sh i;
    public final /* synthetic */ ph j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh(ActivityInfo activityInfo, sh shVar, ph phVar, String str, kz kzVar) {
        super(2, kzVar);
        this.h = activityInfo;
        this.i = shVar;
        this.j = phVar;
        this.k = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rh(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            Drawable loadIcon = this.h.loadIcon(this.i.h);
            ph phVar = this.j;
            ImageView imageView = phVar.d;
            xk1.x(imageView);
            if (loadIcon != null && xk1.g(phVar.f464a, this.k)) {
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                qh qhVar = new qh(imageView, loadIcon, null);
                this.g = 1;
                if (q30.L1(y01Var, qhVar, this) == m00Var) {
                    return m00Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((rh) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
