package a;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.omarea.ui.apps.Games;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ps0 extends om1 implements as0 {
    public final /* synthetic */ Games g;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps0(Games games, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.g = games;
        this.h = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ps0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ta1 ta1Var;
        Games games = this.g;
        xk1.B1(obj);
        try {
            ta1Var = games.k;
        } catch (Exception unused) {
        }
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        Context context = games.getContext();
        xk1.y(context, "null cannot be cast to non-null type com.omarea.vtools.activities.ActivityBase");
        p5 p5Var = (p5) context;
        p50 p50Var = new p50(p5Var.getThemeMode().f553a, this.h, true, new os0(games, 0));
        p50Var.r0 = false;
        View view = p50Var.H;
        CompoundButton compoundButton = view != null ? (CompoundButton) view.findViewById(R.id.select_all) : null;
        if (compoundButton != null) {
            compoundButton.setVisibility(8);
        }
        p50Var.W(p5Var.getSupportFragmentManager(), "freeze-app-add");
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ps0 ps0Var = (ps0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ps0Var.e(ur1Var);
        return ur1Var;
    }
}
