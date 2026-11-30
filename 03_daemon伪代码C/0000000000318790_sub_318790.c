// sub_318790 at 0x318790, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_318790()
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
    x1 = *(uint64_t*)0x6bba90;
    x2 = *(void*)(x26 + 8);
    stack_10 = x2;
    *(uint64_t*)0x6bbbf0 = x1;
    x1 = *(uint64_t*)0x6e60bc;
    if (w1 > 0) {
        x0 += 0x70;
        sub_3115d0();
        x2 = stack_10;
    }
    x1 = *(uint64_t*)0x6e6118;
    if (w1 > 0) {
        sub_311690();
        x2 = stack_10;
    }
    x1 += 0x600;
    *(uint64_t*)0x6e5600 = wzr;
    w1 = *(uint64_t*)0x6e5600;
    if (w1 != 1) {
        __asm("cset x1, eq");
    } else {
        x1 = 1;
    }
    x0 = sub_319370(*(uint64_t*)0x6bbb30, w1);
    x1 = stack_10;
    *(void*)(x1) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

