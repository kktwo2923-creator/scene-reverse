package a;

import android.content.Context;
import android.widget.EditText;
import android.widget.TextView;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class k71 implements j71 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f305a;
    public final /* synthetic */ ql b;
    public final /* synthetic */ EditText c;

    public k71(TextView textView, ql qlVar, EditText editText) {
        this.f305a = textView;
        this.b = qlVar;
        this.c = editText;
    }

    @Override // a.j71
    public final void a(String str) {
        EditText editText = this.c;
        TextView textView = this.f305a;
        if (str != null && str.length() != 0) {
            textView.setText(str);
            editText.setText(str);
            return;
        }
        int d = d();
        ql qlVar = this.b;
        if (d == 1) {
            textView.setText(((Context) qlVar.e).getString(R.string.kr_please_choose_folder));
        } else {
            textView.setText(((Context) qlVar.e).getString(R.string.kr_please_choose_file));
        }
        editText.setText("");
    }

    @Override // a.j71
    public final String b() {
        ql qlVar = this.b;
        if (((ActionParamInfo) qlVar.d).getMime().length() > 0) {
            return ((ActionParamInfo) qlVar.d).getMime();
        }
        return null;
    }

    @Override // a.j71
    public final String c() {
        ql qlVar = this.b;
        if (((ActionParamInfo) qlVar.d).getSuffix().length() > 0) {
            return ((ActionParamInfo) qlVar.d).getSuffix();
        }
        return null;
    }

    @Override // a.j71
    public final int d() {
        return xk1.g(((ActionParamInfo) this.b.d).getType(), "folder") ? 1 : 0;
    }
}
