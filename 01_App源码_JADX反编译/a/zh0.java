package a;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class zh0 extends om1 implements as0 {
    public final /* synthetic */ ed1 g;
    public final /* synthetic */ gi0 h;
    public final /* synthetic */ View i;
    public final /* synthetic */ Context j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh0(Context context, View view, gi0 gi0Var, kz kzVar, ed1 ed1Var) {
        super(2, kzVar);
        this.g = ed1Var;
        this.h = gi0Var;
        this.i = view;
        this.j = context;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        ed1 ed1Var = this.g;
        gi0 gi0Var = this.h;
        return new zh0(this.j, this.i, gi0Var, kzVar, ed1Var);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ((lr0) this.g.c).b();
        FrameLayout frameLayout = this.h.q;
        if (frameLayout != null) {
            Context context = this.j;
            Object obj2 = gz.f201a;
            frameLayout.setBackground(ez.b(context, R.drawable.fw_fps_watch_bg_on));
            frameLayout.setAlpha(0.6f);
        }
        View view = this.h.r;
        if (view != null) {
            view.setVisibility(0);
        }
        this.i.setEnabled(true);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        zh0 zh0Var = (zh0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        zh0Var.e(ur1Var);
        return ur1Var;
    }
}
