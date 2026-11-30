package a;

import android.content.Intent;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.krscript.model.KrScriptActionHandler;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class z1 implements KrScriptActionHandler.AddToFavoritesHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f757a;

    public z1(c2 c2Var) {
        this.f757a = c2Var;
    }

    @Override // com.omarea.krscript.model.KrScriptActionHandler.AddToFavoritesHandler
    public final void onAddToFavorites(ClickableNode clickableNode, Intent intent) {
        xk1.A(clickableNode, "clickableNode");
        if (intent != null) {
            int i = w80.f674a;
            c2 c2Var = this.f757a;
            xm0 L = c2Var.L();
            String m = c2Var.m(R.string.kr_shortcut_create);
            xk1.z(m, "getString(R.string.kr_shortcut_create)");
            String m2 = c2Var.m(R.string.kr_shortcut_create_desc);
            xk1.z(m2, "getString(R.string.kr_shortcut_create_desc)");
            nv1.j(L, m, dl1.m(new Object[]{clickableNode.getTitle()}, 1, m2, "format(format, *args)"), new yc0(c2Var, intent, clickableNode, 1), null);
        }
    }
}
