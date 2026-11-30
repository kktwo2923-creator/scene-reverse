package com.omarea.krscript.model;

import a.j71;
import a.xk1;
import android.content.Intent;
import android.view.View;

/* loaded from: classes.dex */
public interface KrScriptActionHandler {

    public interface AddToFavoritesHandler {
        void onAddToFavorites(ClickableNode clickableNode, Intent intent);
    }

    public static final class DefaultImpls {
        public static boolean openParamsPage(KrScriptActionHandler krScriptActionHandler, ActionNode actionNode, View view, Runnable runnable) {
            xk1.A(actionNode, "actionNode");
            xk1.A(view, "view");
            xk1.A(runnable, "onCompleted");
            return false;
        }
    }

    void addToFavorites(ClickableNode clickableNode, AddToFavoritesHandler addToFavoritesHandler);

    void onActionCompleted(RunnableNode runnableNode);

    void onSubPageClick(PageNode pageNode);

    boolean openFileChooser(j71 j71Var);

    boolean openParamsPage(ActionNode actionNode, View view, Runnable runnable);
}
