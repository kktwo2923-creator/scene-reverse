package a;

import android.view.View;
import android.widget.AdapterView;
import com.omarea.vtools.activities.ActivityAddin;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class l3 implements AdapterView.OnItemClickListener {
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ex0[] ex0VarArr = ActivityAddin.f;
        Object item = adapterView.getAdapter().getItem(i);
        xk1.y(item, "null cannot be cast to non-null type java.util.HashMap<*, *>{ kotlin.collections.TypeAliasesKt.HashMap<*, *> }");
        Object obj = ((HashMap) item).get("Action");
        xk1.y(obj, "null cannot be cast to non-null type java.lang.Runnable");
        ((Runnable) obj).run();
    }
}
