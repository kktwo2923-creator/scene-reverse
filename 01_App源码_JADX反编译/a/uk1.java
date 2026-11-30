package a;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class uk1 extends yv0 {
    public final bw0 d;
    public final tk1 e;
    public final boolean f;

    public uk1(ii iiVar, tk1 tk1Var) {
        this.f752a = -1;
        this.d = iiVar;
        this.e = tk1Var;
        this.f = true;
    }

    @Override // a.yv0
    public final void a(RecyclerView recyclerView, vc1 vc1Var) {
        xk1.A(recyclerView, "recyclerView");
        xk1.A(vc1Var, "viewHolder");
        View view = vc1Var.f642a;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = qt1.f501a;
            et1.s(view, floatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        ((cw0) vc1Var).f642a.setAlpha(1.0f);
    }

    @Override // a.yv0
    public final int d(RecyclerView recyclerView, vc1 vc1Var) {
        xk1.A(recyclerView, "recyclerView");
        xk1.A(vc1Var, "viewHolder");
        return 995391;
    }
}
