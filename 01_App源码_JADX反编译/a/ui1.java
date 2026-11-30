package a;

import android.text.Editable;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SearchInput;
import com.omarea.ui.SearchInputEditText;
import com.omarea.vtools.activities.ActivityAppActivities;
import com.omarea.vtools.activities.ActivityAppComponents;
import com.omarea.vtools.activities.ActivityAppConfig2;
import com.omarea.vtools.activities.ActivityAppContents;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final /* synthetic */ class ui1 implements TextView.OnEditorActionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f619a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ ui1(KeyEvent.Callback callback, int i) {
        this.f619a = i;
        this.b = callback;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2 = this.f619a;
        KeyEvent.Callback callback = this.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                SearchInput searchInput = (SearchInput) callback;
                int i3 = SearchInput.m;
                xk1.A(searchInput, "this$0");
                searchInput.c();
                SearchInputEditText searchInputEditText = searchInput.l;
                if (searchInputEditText == null) {
                    xk1.C1("editText");
                    throw null;
                }
                searchInputEditText.clearFocus();
                wr0 wr0Var = searchInput.h;
                if (wr0Var != null) {
                    SearchInputEditText searchInputEditText2 = searchInput.l;
                    if (searchInputEditText2 == null) {
                        xk1.C1("editText");
                        throw null;
                    }
                    wr0Var.i(searchInputEditText2.getText().toString());
                }
                return true;
            case 1:
                ActivityAppActivities activityAppActivities = (ActivityAppActivities) callback;
                ex0[] ex0VarArr = ActivityAppActivities.f;
                xk1.A(activityAppActivities, "this$0");
                if (i == 3 || i == 5 || i == 6) {
                    Editable text = activityAppActivities.q().getText();
                    xk1.z(text, "apps_search_box.text");
                    activityAppActivities.r(text);
                }
                return true;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityAppComponents activityAppComponents = (ActivityAppComponents) callback;
                ex0[] ex0VarArr2 = ActivityAppComponents.f;
                xk1.A(activityAppComponents, "this$0");
                if (i == 3 || i == 5 || i == 6) {
                    Editable text2 = activityAppComponents.q().getText();
                    xk1.z(text2, "apps_search_box.text");
                    String obj = text2.toString();
                    ListAdapter adapter = activityAppComponents.p().getAdapter();
                    xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.contents.AdapterComponents");
                    nj njVar = (nj) adapter;
                    xk1.A(obj, "text");
                    njVar.f = obj;
                    njVar.h = njVar.a(obj, njVar.d);
                    njVar.notifyDataSetChanged();
                }
                return true;
            case 3:
                ActivityAppConfig2 activityAppConfig2 = (ActivityAppConfig2) callback;
                ex0[] ex0VarArr3 = ActivityAppConfig2.s;
                xk1.A(activityAppConfig2, "this$0");
                if (i != 3 && i != 6) {
                    return false;
                }
                ActivityAppConfig2.u(activityAppConfig2);
                return true;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ActivityAppContents activityAppContents = (ActivityAppContents) callback;
                ex0[] ex0VarArr4 = ActivityAppContents.q;
                xk1.A(activityAppContents, "this$0");
                if (i == 3 || i == 5 || i == 6) {
                    String obj2 = activityAppContents.q().getText().toString();
                    xk1.A(obj2, "value");
                    if (!xk1.g(activityAppContents.p, obj2)) {
                        activityAppContents.p = obj2;
                        activityAppContents.s(activityAppContents.o, activityAppContents.p());
                    }
                }
                return true;
            case 5:
                ActivityAppXposedConfig activityAppXposedConfig = (ActivityAppXposedConfig) callback;
                ex0[] ex0VarArr5 = ActivityAppXposedConfig.o;
                xk1.A(activityAppXposedConfig, "this$0");
                if (i != 3 && i != 6) {
                    return false;
                }
                ActivityAppXposedConfig.r(activityAppXposedConfig);
                return true;
            default:
                ActivityProcess activityProcess = (ActivityProcess) callback;
                ex0[] ex0VarArr6 = ActivityProcess.x;
                xk1.A(activityProcess, "this$0");
                if (i != 3) {
                    return false;
                }
                String obj3 = textView.getText().toString();
                activityProcess.o = obj3;
                if (activityProcess.n) {
                    activityProcess.v().i(obj3);
                } else {
                    qk qkVar = activityProcess.m;
                    if (qkVar != null) {
                        xk1.A(obj3, "keywords");
                        qkVar.h = obj3;
                        qkVar.s();
                    }
                }
                return true;
        }
    }
}
