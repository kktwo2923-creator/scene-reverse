// sub_36d1b0 at 0x36d1b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36d1b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 8);
    sub_309e80(x2, x0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

