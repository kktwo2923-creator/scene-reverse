// sub_3393f0 at 0x3393f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3393f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33941c:
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            sub_365130("", 0x1f);
            goto label_33941c;
        }
    }
}

