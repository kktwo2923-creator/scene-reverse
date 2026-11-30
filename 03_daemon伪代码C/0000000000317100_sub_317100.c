// sub_317100 at 0x317100, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_317100()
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
    x1 = *(void*)(x26 + 8);
    x0 = sub_339a00(2, x1);
    x4 = stack_10;
    *(void*)(x4) = w0;
    *(void*)(x4 + 8) = x1;
    *(void*)(x4 + 16)[0] = x2; *(void*)(x4 + 16)[1] = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

