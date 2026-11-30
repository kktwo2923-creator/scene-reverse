package a;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class hp implements View.OnClickListener {
    public final /* synthetic */ int c = 1;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;

    public hp(u80 u80Var, gu guVar, SwitchOptionItemView switchOptionItemView, SwitchOptionItemView switchOptionItemView2) {
        this.d = u80Var;
        this.e = guVar;
        this.f = switchOptionItemView;
        this.g = switchOptionItemView2;
    }

    public hp(View view, String str) {
        this.d = view;
        this.e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        int i = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (((Method) this.f) == null) {
                    View view2 = (View) obj2;
                    Context context = view2.getContext();
                    while (context != null) {
                        try {
                            if (!context.isRestricted() && (method = context.getClass().getMethod((String) obj, View.class)) != null) {
                                this.f = method;
                                this.g = context;
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                        context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                    }
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    throw new IllegalStateException("Could not find method " + ((String) obj) + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + view2.getClass() + str);
                }
                try {
                    ((Method) this.f).invoke((Context) this.g, view);
                    return;
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
                } catch (InvocationTargetException e2) {
                    throw new IllegalStateException("Could not execute method for android:onClick", e2);
                }
            default:
                ((u80) obj2).a();
                ((gu) ((fu) obj)).j(new xe1(((SwitchOptionItemView) this.f).i, ((SwitchOptionItemView) this.g).i));
                return;
        }
    }
}
