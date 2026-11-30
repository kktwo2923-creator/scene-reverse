package a;

import android.util.Log;
import com.omarea.krscript.model.NodeInfoBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s61 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pn f539a;

    public /* synthetic */ s61(pn pnVar) {
        this.f539a = pnVar;
    }

    public void a(cz0 cz0Var) {
        pn pnVar = this.f539a;
        String index = cz0Var.b.getIndex();
        try {
            NodeInfoBase d = pn.d(index, (ArrayList) pnVar.b);
            if (d != null) {
                pn.a(pnVar, d, cz0Var);
                return;
            }
            Log.e("onItemClick", "找不到指定ID的项 index: " + index);
        } catch (Exception unused) {
        }
    }
}
