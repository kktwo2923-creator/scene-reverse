// sub_340340 at 0x340340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340340()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    if (x1 != 0) {
        sub_35a6f0();
    }
    sub_3435a0();
    sub_33c0c0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

