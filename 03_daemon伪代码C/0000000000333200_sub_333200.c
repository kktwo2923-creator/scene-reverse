// sub_333200 at 0x333200, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333200()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_333248:
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            sub_333010("", 0x16);
            x27 += 0xe00;
            x2 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
            if (x2 == 0) {
label_33323c:
                sub_364d90(x2);
                goto label_333248;
            } else {
                x2 = *(void*)(x2 + 8);
                goto label_33323c;
            }
        }
    }
}

