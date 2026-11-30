package a;

import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import com.omarea.krscript.model.ActionNode;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.krscript.model.KrScriptActionHandler;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.vtools.activities.ActivityActionPage;

/* loaded from: classes.dex */
public final class h3 implements KrScriptActionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityActionPage f205a;

    public h3(ActivityActionPage activityActionPage) {
        this.f205a = activityActionPage;
    }

    @Override // com.omarea.krscript.model.KrScriptActionHandler
    public final void addToFavorites(ClickableNode clickableNode, KrScriptActionHandler.AddToFavoritesHandler addToFavoritesHandler) {
        PageNode pageNode;
        xk1.A(clickableNode, "clickableNode");
        xk1.A(addToFavoritesHandler, "addToFavoritesHandler");
        boolean z = clickableNode instanceof PageNode;
        ActivityActionPage activityActionPage = this.f205a;
        if (z) {
            pageNode = (PageNode) clickableNode;
        } else {
            if (!(clickableNode instanceof RunnableNode)) {
                return;
            }
            pageNode = activityActionPage.h;
            if (pageNode == null) {
                xk1.C1("currentPageConfig");
                throw null;
            }
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(activityActionPage.getApplicationContext(), (Class<?>) ActivityActionPage.class));
        intent.addFlags(8388608);
        intent.addFlags(1073741824);
        if (clickableNode instanceof RunnableNode) {
            intent.putExtra("autoRunItemId", clickableNode.getKey());
        }
        intent.putExtra("page", pageNode);
        addToFavoritesHandler.onAddToFavorites(clickableNode, intent);
    }

    @Override // com.omarea.krscript.model.KrScriptActionHandler
    public final void onActionCompleted(RunnableNode runnableNode) {
        xk1.A(runnableNode, "runnableNode");
        boolean autoFinish = runnableNode.getAutoFinish();
        ActivityActionPage activityActionPage = this.f205a;
        if (autoFinish && activityActionPage.i.length() > 0 && xk1.g(runnableNode.getKey(), activityActionPage.i)) {
            activityActionPage.finishAndRemoveTask();
        } else if (runnableNode.getReloadPage()) {
            ex0[] ex0VarArr = ActivityActionPage.o;
            activityActionPage.getClass();
            q30.K0(q30.b(za0.b), null, new k3(activityActionPage, activityActionPage, null), 3);
        }
    }

    @Override // com.omarea.krscript.model.KrScriptActionHandler
    public final void onSubPageClick(PageNode pageNode) {
        xk1.A(pageNode, "pageNode");
        ActivityActionPage activityActionPage = this.f205a;
        activityActionPage.getClass();
        new sn(activityActionPage).C(pageNode, null);
    }

    @Override // com.omarea.krscript.model.KrScriptActionHandler
    public final boolean openFileChooser(j71 j71Var) {
        xk1.A(j71Var, "fileSelectedInterface");
        ex0[] ex0VarArr = ActivityActionPage.o;
        return this.f205a.q(j71Var);
    }

    @Override // com.omarea.krscript.model.KrScriptActionHandler
    public final boolean openParamsPage(ActionNode actionNode, View view, Runnable runnable) {
        return KrScriptActionHandler.DefaultImpls.openParamsPage(this, actionNode, view, runnable);
    }
}
