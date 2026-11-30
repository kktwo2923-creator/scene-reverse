package com.omarea.vtools.activities;

import a.dl1;
import a.ex0;
import a.fd1;
import a.gu1;
import a.lx0;
import a.nv1;
import a.p5;
import a.sg0;
import a.va1;
import a.w80;
import a.wk1;
import a.xk1;
import a.yc0;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCustomCommand;
import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ActivityCustomCommand extends p5 {
    public static final /* synthetic */ ex0[] j;
    public final gu1 d = xk1.o(this, R.id.btn_confirm);
    public final gu1 e = xk1.o(this, R.id.btn_run);
    public final gu1 f = xk1.o(this, R.id.command_script);
    public final gu1 g = xk1.o(this, R.id.command_title);
    public String h;
    public String i;

    static {
        va1 va1Var = new va1(ActivityCustomCommand.class, "btn_confirm", "getBtn_confirm()Landroid/widget/Button;");
        fd1.f150a.getClass();
        j = new ex0[]{va1Var, new va1(ActivityCustomCommand.class, "btn_run", "getBtn_run()Landroid/widget/Button;"), new va1(ActivityCustomCommand.class, "command_script", "getCommand_script()Landroid/widget/EditText;"), new va1(ActivityCustomCommand.class, "command_title", "getCommand_title()Landroid/widget/EditText;")};
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        setContentView(R.layout.activity_custom_command);
        setBackArrow();
        Intent intent = getIntent();
        ex0[] ex0VarArr = j;
        final int i = 0;
        if (intent != null && (extras = intent.getExtras()) != null) {
            if (extras.containsKey("name")) {
                this.h = extras.getString("name");
                p().setText(this.h);
                p().setEnabled(false);
            }
            if (extras.containsKey("command")) {
                this.i = extras.getString("command");
                EditText editText = (EditText) this.f.a(ex0VarArr[2]);
                String str = this.i;
                xk1.x(str);
                lx0 lx0Var = lx0.f363a;
                editText.setText(lx0.d(str));
            }
        }
        final int i2 = 1;
        ((Button) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.g7
            public final /* synthetic */ ActivityCustomCommand d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String obj;
                int i3 = i;
                ActivityCustomCommand activityCustomCommand = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityCustomCommand.j;
                        xk1.A(activityCustomCommand, "this$0");
                        Editable text = activityCustomCommand.p().getText();
                        String obj2 = text != null ? text.toString() : null;
                        Editable text2 = ((EditText) activityCustomCommand.f.a(ActivityCustomCommand.j[2])).getText();
                        obj = text2 != null ? text2.toString() : null;
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("TEST-EXECUTOR");
                        runnableNode.setDesc("COMMAND >> " + obj2);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(9);
                        nt ntVar2 = new nt(10);
                        String valueOf = String.valueOf(obj);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, valueOf, null, false);
                        h.W(activityCustomCommand.getSupportFragmentManager(), "");
                        h.V(false);
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActivityCustomCommand.j;
                        xk1.A(activityCustomCommand, "this$0");
                        Editable text3 = activityCustomCommand.p().getText();
                        String obj3 = text3 != null ? text3.toString() : null;
                        Editable text4 = ((EditText) activityCustomCommand.f.a(ActivityCustomCommand.j[2])).getText();
                        obj = text4 != null ? text4.toString() : null;
                        if (obj3 != null && obj3.length() != 0) {
                            if (obj != null && obj.length() != 0) {
                                activityCustomCommand.q(obj3, obj, false);
                                break;
                            } else {
                                Toast.makeText(activityCustomCommand, activityCustomCommand.getString(R.string.task_command_content_empty), 0).show();
                                break;
                            }
                        } else {
                            Toast.makeText(activityCustomCommand, activityCustomCommand.getString(R.string.task_command_name_empty), 0).show();
                            break;
                        }
                        break;
                }
            }
        });
        ((Button) this.d.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener(this) { // from class: a.g7
            public final /* synthetic */ ActivityCustomCommand d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String obj;
                int i3 = i2;
                ActivityCustomCommand activityCustomCommand = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityCustomCommand.j;
                        xk1.A(activityCustomCommand, "this$0");
                        Editable text = activityCustomCommand.p().getText();
                        String obj2 = text != null ? text.toString() : null;
                        Editable text2 = ((EditText) activityCustomCommand.f.a(ActivityCustomCommand.j[2])).getText();
                        obj = text2 != null ? text2.toString() : null;
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("TEST-EXECUTOR");
                        runnableNode.setDesc("COMMAND >> " + obj2);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(9);
                        nt ntVar2 = new nt(10);
                        String valueOf = String.valueOf(obj);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, valueOf, null, false);
                        h.W(activityCustomCommand.getSupportFragmentManager(), "");
                        h.V(false);
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActivityCustomCommand.j;
                        xk1.A(activityCustomCommand, "this$0");
                        Editable text3 = activityCustomCommand.p().getText();
                        String obj3 = text3 != null ? text3.toString() : null;
                        Editable text4 = ((EditText) activityCustomCommand.f.a(ActivityCustomCommand.j[2])).getText();
                        obj = text4 != null ? text4.toString() : null;
                        if (obj3 != null && obj3.length() != 0) {
                            if (obj != null && obj.length() != 0) {
                                activityCustomCommand.q(obj3, obj, false);
                                break;
                            } else {
                                Toast.makeText(activityCustomCommand, activityCustomCommand.getString(R.string.task_command_content_empty), 0).show();
                                break;
                            }
                        } else {
                            Toast.makeText(activityCustomCommand, activityCustomCommand.getString(R.string.task_command_name_empty), 0).show();
                            break;
                        }
                        break;
                }
            }
        });
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_custom_command));
    }

    public final EditText p() {
        return (EditText) this.g.a(j[3]);
    }

    public final void q(String str, String str2, boolean z) {
        Pattern compile = Pattern.compile("\r\n");
        xk1.z(compile, "compile(pattern)");
        xk1.A(str2, "input");
        String replaceAll = compile.matcher(str2).replaceAll("\n");
        xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        Pattern compile2 = Pattern.compile("\r\t");
        xk1.z(compile2, "compile(pattern)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("\t");
        xk1.z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
        Charset defaultCharset = Charset.defaultCharset();
        xk1.z(defaultCharset, "defaultCharset()");
        byte[] bytes = replaceAll2.getBytes(defaultCharset);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        String i = dl1.i("custom-command/", URLEncoder.encode(str), ".sh");
        String str3 = sg0.f545a;
        String d = sg0.d(getContext(), i);
        if (!dl1.w(d) || z) {
            if (!sg0.i(this, i, bytes)) {
                Toast.makeText(this, getString(R.string.task_command_save_fail), 0).show();
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("path", d);
            setResult(-1, intent);
            finish();
            Toast.makeText(this, getString(R.string.task_command_save_ok), 0).show();
            return;
        }
        File file = new File(d);
        Charset defaultCharset2 = Charset.defaultCharset();
        xk1.z(defaultCharset2, "defaultCharset()");
        String e1 = xk1.e1(file, defaultCharset2);
        int i2 = w80.f674a;
        String string = getString(R.string.task_command_name_replace);
        xk1.z(string, "getString(R.string.task_command_name_replace)");
        nv1.l(this, string, wk1.f(getString(R.string.task_command_name_exist), "\n", e1), new yc0(this, str, str2, 16));
    }
}
