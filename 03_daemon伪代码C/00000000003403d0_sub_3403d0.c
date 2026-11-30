// sub_3403d0 at 0x3403d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3403d0()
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
    sub_32f120(*(void*)(x26 + 8));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

