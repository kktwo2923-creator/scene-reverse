package a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.omarea.krscript.model.TextNode;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class gz0 extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextNode.TextRow f202a;
    public final /* synthetic */ jz0 b;

    public gz0(TextNode.TextRow textRow, jz0 jz0Var) {
        this.f202a = textRow;
        this.b = jz0Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        jz0 jz0Var = this.b;
        xk1.A(view, "widget");
        TextNode.TextRow textRow = this.f202a;
        if (textRow.getLink$krscript_release_mini().length() > 0) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(textRow.getLink$krscript_release_mini()));
                intent.addFlags(268435456);
                jz0Var.g.startActivity(intent);
            } catch (Exception unused) {
                Context context = jz0Var.g;
                dl1.r(context, R.string.kr_slice_activity_fail, context, 0);
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        xk1.A(textPaint, "ds");
        TextNode.TextRow textRow = this.f202a;
        textPaint.setColor(textRow.getColor$krscript_release_mini() != 1 ? textPaint.linkColor : textRow.getColor$krscript_release_mini());
        textPaint.setUnderlineText(textRow.getUnderline$krscript_release_mini());
    }
}
