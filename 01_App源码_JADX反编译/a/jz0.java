package a;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import com.omarea.krscript.model.TextNode;
import com.omarea.vtools.R;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class jz0 extends kz0 {
    public final Context g;
    public final TextView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz0(Context context, int i, TextNode textNode) {
        super(context, i, textNode);
        xk1.A(context, "context");
        this.g = context;
        TextView textView = (TextView) this.c.findViewById(R.id.kr_rows);
        this.h = textView;
        if (textNode.getRows().size() <= 0 || textView == null) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setVisibility(0);
        Iterator<TextNode.TextRow> it = textNode.getRows().iterator();
        while (it.hasNext()) {
            TextNode.TextRow next = it.next();
            if (next.getBreakRow$krscript_release_mini() || next.getAlign$krscript_release_mini() != Layout.Alignment.ALIGN_NORMAL) {
                this.h.append("\n");
            }
            String text$krscript_release_mini = next.getText$krscript_release_mini();
            int length = text$krscript_release_mini.length();
            SpannableString spannableString = new SpannableString(text$krscript_release_mini);
            if (next.getUnderline$krscript_release_mini()) {
                spannableString.setSpan(new UnderlineSpan(), 0, length, 33);
            }
            if (next.getLink$krscript_release_mini().length() > 0) {
                spannableString.setSpan(new gz0(next, this), 0, length, 33);
            }
            if (next.getActivity$krscript_release_mini().length() > 0) {
                spannableString.setSpan(new hz0(next, this), 0, length, 33);
            }
            if (next.getOnClickScript$krscript_release_mini().length() > 0) {
                spannableString.setSpan(new iz0(this, next, textNode), 0, length, 33);
            }
            if (next.getColor$krscript_release_mini() != -1) {
                spannableString.setSpan(new ForegroundColorSpan(next.getColor$krscript_release_mini()), 0, length, 33);
            }
            if (next.getBgColor$krscript_release_mini() != -1) {
                spannableString.setSpan(new BackgroundColorSpan(next.getBgColor$krscript_release_mini()), 0, length, 33);
            }
            if (next.getBold$krscript_release_mini() && next.getItalic$krscript_release_mini()) {
                spannableString.setSpan(new StyleSpan(3), 0, length, 33);
            } else if (next.getBold$krscript_release_mini()) {
                spannableString.setSpan(new StyleSpan(1), 0, length, 33);
            } else if (next.getItalic$krscript_release_mini()) {
                spannableString.setSpan(new StyleSpan(2), 0, length, 33);
            }
            if (next.getSize$krscript_release_mini() != -1) {
                spannableString.setSpan(new AbsoluteSizeSpan(next.getSize$krscript_release_mini(), true), 0, length, 33);
            }
            spannableString.setSpan(new AlignmentSpan.Standard(next.getAlign$krscript_release_mini()), 0, length, 33);
            this.h.append(spannableString);
        }
        this.h.setOnLongClickListener(new fz0());
    }
}
