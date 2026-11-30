package a;

import android.content.Intent;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFileSelector;
import java.io.File;

/* loaded from: classes.dex */
public final /* synthetic */ class z7 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityFileSelector d;

    public /* synthetic */ z7(ActivityFileSelector activityFileSelector, int i) {
        this.c = i;
        this.d = activityFileSelector;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        int i2 = R.string.file_select;
        final int i3 = 0;
        final ActivityFileSelector activityFileSelector = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc0 fc0Var = ActivityFileSelector.m;
                xk1.A(activityFileSelector, "this$0");
                al alVar = activityFileSelector.h;
                xk1.x(alVar);
                final String r = alVar.r();
                xk1.x(r);
                int i4 = w80.f674a;
                if (activityFileSelector.j == ActivityFileSelector.o) {
                    i2 = R.string.folder_select;
                }
                String string = activityFileSelector.getString(i2);
                xk1.z(string, "getString(if (mode == MO…lse R.string.file_select)");
                nv1.j(activityFileSelector, string, r, new Runnable() { // from class: a.a8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i3;
                        String str = r;
                        ActivityFileSelector activityFileSelector2 = activityFileSelector;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                fc0 fc0Var2 = ActivityFileSelector.m;
                                xk1.A(activityFileSelector2, "this$0");
                                xk1.A(str, "$file");
                                activityFileSelector2.setResult(-1, new Intent().putExtra("file", str));
                                activityFileSelector2.finish();
                                break;
                            default:
                                fc0 fc0Var3 = ActivityFileSelector.m;
                                xk1.A(activityFileSelector2, "this$0");
                                xk1.A(str, "$file");
                                activityFileSelector2.setResult(-1, new Intent().putExtra("file", str));
                                activityFileSelector2.finish();
                                break;
                        }
                    }
                }, null);
                break;
            case 1:
                fc0 fc0Var2 = ActivityFileSelector.m;
                xk1.A(activityFileSelector, "this$0");
                wj wjVar = activityFileSelector.g;
                xk1.x(wjVar);
                File file = wjVar.h;
                xk1.x(file);
                final String absolutePath = file.getAbsolutePath();
                xk1.z(absolutePath, "currentDir!!.absolutePath");
                int i5 = w80.f674a;
                if (activityFileSelector.j == ActivityFileSelector.o) {
                    i2 = R.string.folder_select;
                }
                String string2 = activityFileSelector.getString(i2);
                xk1.z(string2, "getString(if (mode == MO…lse R.string.file_select)");
                final int i6 = 1;
                nv1.j(activityFileSelector, string2, absolutePath, new Runnable() { // from class: a.a8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i52 = i6;
                        String str = absolutePath;
                        ActivityFileSelector activityFileSelector2 = activityFileSelector;
                        switch (i52) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                fc0 fc0Var22 = ActivityFileSelector.m;
                                xk1.A(activityFileSelector2, "this$0");
                                xk1.A(str, "$file");
                                activityFileSelector2.setResult(-1, new Intent().putExtra("file", str));
                                activityFileSelector2.finish();
                                break;
                            default:
                                fc0 fc0Var3 = ActivityFileSelector.m;
                                xk1.A(activityFileSelector2, "this$0");
                                xk1.A(str, "$file");
                                activityFileSelector2.setResult(-1, new Intent().putExtra("file", str));
                                activityFileSelector2.finish();
                                break;
                        }
                    }
                }, null);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                fc0 fc0Var3 = ActivityFileSelector.m;
                xk1.A(activityFileSelector, "this$0");
                zk0.a(activityFileSelector, new b8(activityFileSelector, 0));
                break;
            default:
                fc0 fc0Var4 = ActivityFileSelector.m;
                xk1.A(activityFileSelector, "this$0");
                activityFileSelector.finish();
                break;
        }
    }
}
