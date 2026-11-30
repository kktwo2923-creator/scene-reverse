// sub_33fff0 at 0x33fff0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33fff0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_340024:
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            x2 = *(void*)(x26 + 8);
            x27 = *(void*)(x2);
            sub_365130("", 12);
            goto label_340024;
        }
    }
}

